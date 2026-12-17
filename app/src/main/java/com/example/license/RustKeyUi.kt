package com.example.license

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Rect
import android.graphics.RectF
import android.graphics.Typeface
import android.os.Build
import android.text.InputFilter
import android.text.InputType
import android.text.Layout
import android.text.StaticLayout
import android.text.TextPaint
import android.text.TextWatcher
import android.text.Editable
import android.view.Choreographer
import android.view.Gravity
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.view.WindowInsets
import android.view.inputmethod.EditorInfo
import android.view.inputmethod.InputMethodManager
import android.widget.EditText
import android.widget.FrameLayout
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.nio.ByteBuffer
import java.nio.ByteOrder

/**
 * Ponte JNI para libkey_ui.so (crate Rust `key_ui`): telas de KEY e de verificação.
 * O Rust decide layout, animação, etapas e progresso; rede, criptografia e licença ficam no Kotlin.
 */
internal object RustKeyUi {
    const val SCENE_BOOT = 0
    const val SCENE_KEY = 1
    const val SCENE_VERIFY = 2

    const val FLAG_LOOKING_UP = 1
    const val FLAG_HAS_TEXT = 2
    const val FLAG_FOCUSED = 4
    const val FLAG_PRESSED = 8

    /** Número de etapas reais da verificação (igual a STEP_COUNT no Rust). */
    const val STEP_COUNT = 6

    /** true somente se a biblioteca carrega e uma instância é criada; senão o app usa a tela Compose. */
    val available: Boolean by lazy {
        try {
            System.loadLibrary("key_ui")
            val handle = nativeCreate()
            if (handle != 0L) nativeDestroy(handle)
            handle != 0L
        } catch (_: Throwable) {
            false
        }
    }

    @JvmStatic external fun nativeCreate(): Long
    @JvmStatic external fun nativeDestroy(handle: Long)
    @JvmStatic external fun nativeSetTheme(handle: Long, colors: IntArray)
    @JvmStatic external fun nativeSetState(handle: Long, scene: Int, step: Int, flags: Int, message: String)
    /**
     * Quadro do Rust dentro da área útil medida: `widthDp`/`heightDp` são a largura e a
     * altura VISÍVEIS (sem barra de status, barra de navegação e teclado) e `topInsetDp` é
     * o topo dessa área na view. O nome JNI não muda (não há sobrecarga): só a assinatura
     * ganha um parâmetro. A classe inteira tem keep no proguard-rules.pro, então o R8 não
     * renomeia nem remove este método.
     */
    @JvmStatic external fun nativeFrame(handle: Long, nowMs: Long, widthDp: Float, heightDp: Float, topInsetDp: Float): ByteArray?
}

/**
 * Superfície das duas telas. Desenha os comandos do Rust em um Canvas e hospeda os dois controles
 * que precisam ser do Android: o campo de texto (teclado, IME, seleção) e a área de toque do botão.
 * Tudo roda na thread principal, que é a única que chama o Rust.
 */
internal class RustKeyView(context: Context) : FrameLayout(context), Choreographer.FrameCallback {
    var onKeyChanged: (String) -> Unit = {}
    var onSubmit: () -> Unit = {}

    private val density = resources.displayMetrics.density
    private var handle = 0L
    private var frameQueued = false
    private var frame: ByteArray? = null

    private var theme: IntArray? = null
    private var scene = RustKeyUi.SCENE_BOOT
    private var step = 0
    private var lookingUp = false
    private var pressed = false
    private var focused = false
    private var message = ""
    private var syncing = false

    private var inputRect = RectF()
    private var actionRect = RectF()

    /**
     * Área útil do último quadro, em dp, medida por [usableRectDp]: a caixa de erro é
     * travada dentro dela em [onDraw]. Só é usada junto com o `frame` do mesmo quadro,
     * calculado com os mesmos valores em [doFrame].
     */
    private var usableTopDp = 0f
    private var usableBottomDp = 0f

    private val renderer = KeyUiRenderer(density)

    private val field = EditText(context).apply {
        background = null
        setPadding(0, 0, 0, 0)
        gravity = Gravity.CENTER_VERTICAL
        setSingleLine(true)
        textSize = 16f
        hint = "Chave de licença"
        inputType = InputType.TYPE_CLASS_TEXT or
            InputType.TYPE_TEXT_FLAG_CAP_CHARACTERS or
            InputType.TYPE_TEXT_FLAG_NO_SUGGESTIONS
        imeOptions = EditorInfo.IME_ACTION_DONE or EditorInfo.IME_FLAG_NO_EXTRACT_UI
        importantForAutofill = IMPORTANT_FOR_AUTOFILL_NO
        filters = arrayOf(InputFilter.AllCaps(), InputFilter.LengthFilter(100))
        visibility = INVISIBLE
    }

    private val action = View(context).apply {
        isClickable = true
        contentDescription = "Continuar"
        visibility = INVISIBLE
    }

    init {
        setWillNotDraw(false)
        addView(field, LayoutParams(1, 1))
        addView(action, LayoutParams(1, 1))

        field.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) = Unit
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) = Unit
            override fun afterTextChanged(s: Editable?) {
                if (!syncing) onKeyChanged(s?.toString().orEmpty())
                pushState()
            }
        })
        // Tocar no campo pode abrir o teclado sem mudar o tamanho da view nem o foco
        // (campo já focado): remede o quadro com a área útil nova, para a caixa de erro
        // não ficar sob o teclado. Não consome o toque (retorna false).
        field.setOnTouchListener { _, _ ->
            requestFrame()
            false
        }
        field.setOnFocusChangeListener { _, hasFocus ->
            focused = hasFocus
            pushState()
        }
        field.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                submit()
                true
            } else {
                false
            }
        }
        action.setOnTouchListener { _, event ->
            when (event.actionMasked) {
                MotionEvent.ACTION_DOWN -> setPressedState(true)
                MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> setPressedState(false)
            }
            false
        }
        action.setOnClickListener { submit() }
    }

    private fun submit() {
        hideKeyboard()
        onSubmit()
    }

    private fun setPressedState(value: Boolean) {
        if (pressed != value) {
            pressed = value
            pushState()
        }
    }

    /** Aplica os fatos vindos do Android. Só reenvia ao Rust o que mudou. */
    fun bind(scene: Int, step: Int, lookingUp: Boolean, message: String, colors: IntArray, key: String) {
        var dirty = false
        if (theme == null || !theme.contentEquals(colors)) {
            theme = colors
            if (handle != 0L) RustKeyUi.nativeSetTheme(handle, colors)
            dirty = true
        }
        if (this.scene != scene || this.step != step || this.lookingUp != lookingUp || this.message != message) {
            this.scene = scene
            this.step = step
            this.lookingUp = lookingUp
            this.message = message
            dirty = true
        }
        applyFieldColors(colors)
        if (field.text.toString() != key) {
            syncing = true
            field.setText(key)
            field.setSelection(field.text.length)
            syncing = false
            dirty = true
        }
        if (dirty) pushState()
    }

    private fun applyFieldColors(colors: IntArray) {
        if (colors.size < 3) return
        field.setTextColor(colors[1])
        field.setHintTextColor((colors[2] and 0x00FFFFFF) or (0x99 shl 24))
    }

    private fun pushState() {
        ensureHandle()
        if (handle == 0L) return
        var flags = 0
        if (lookingUp) flags = flags or RustKeyUi.FLAG_LOOKING_UP
        if (field.text.isNotBlank()) flags = flags or RustKeyUi.FLAG_HAS_TEXT
        if (focused) flags = flags or RustKeyUi.FLAG_FOCUSED
        if (pressed) flags = flags or RustKeyUi.FLAG_PRESSED
        RustKeyUi.nativeSetState(handle, scene, step, flags, message)
        requestFrame()
    }

    private fun ensureHandle() {
        if (handle != 0L) return
        handle = RustKeyUi.nativeCreate()
        if (handle != 0L) theme?.let { RustKeyUi.nativeSetTheme(handle, it) }
    }

    private fun requestFrame() {
        if (frameQueued || !isAttachedToWindow) return
        frameQueued = true
        Choreographer.getInstance().postFrameCallback(this)
    }

    override fun doFrame(frameTimeNanos: Long) {
        frameQueued = false
        if (handle == 0L) return
        val wDp = width / density
        // Altura ÚTIL medida neste quadro (não a altura bruta da view): sem barra de status,
        // barra de navegação e teclado. Era aqui que a cadeia quebrava — o Rust recebia a
        // altura da janela e desenhava a caixa de erro sob o teclado ou sob a barra de
        // navegação (edge-to-edge), fora da tela no aparelho real.
        val (topInsetDp, usableHDp) = usableRectDp()
        if (wDp <= 0f || usableHDp <= 0f) return
        val bytes = RustKeyUi.nativeFrame(handle, frameTimeNanos / 1_000_000L, wDp, usableHDp, topInsetDp) ?: return
        usableTopDp = topInsetDp
        usableBottomDp = topInsetDp + usableHDp
        frame = bytes
        applyHeader(bytes)
        invalidate()
        if (bytes[2].toInt() and FLAG_ANIMATING != 0) requestFrame()
    }

    /**
     * Área útil real desta view, em dp: `(topo, altura)`.
     *
     * Mede a sobreposição de cada oclusor com ESTA view (barra de status/recorte em cima;
     * teclado e barra de navegação embaixo), em coordenadas da janela. Se a janela já
     * encolheu para o teclado (`adjustResize`) ou o `imePadding` já encolheu a view, a
     * sobreposição é zero — sem dupla contagem. A trava extra é o retângulo visível da
     * janela (`getWindowVisibleDisplayFrame`): o resultado é a interseção das duas
     * medições, ou seja, o pior caso (a menor área) das duas. Sem insets (view sem
     * janela), volta a altura bruta da view, como antes.
     */
    private fun usableRectDp(): Pair<Float, Float> {
        val viewHpx = height
        if (viewHpx <= 0) return 0f to 1f
        val insets = ViewCompat.getRootWindowInsets(this)
        val rootLoc = IntArray(2)
        rootView?.getLocationOnScreen(rootLoc)
        val windowTopPx = rootLoc[1]
        val windowHPx = rootView?.height ?: viewHpx
        val loc = IntArray(2)
        getLocationOnScreen(loc)
        val viewTopInWindowPx = loc[1] - windowTopPx
        val viewBottomInWindowPx = viewTopInWindowPx + viewHpx
        val statusPx = insets?.getInsets(WindowInsetsCompat.Type.statusBars())?.top ?: 0
        val cutoutPx = insets?.getInsets(WindowInsetsCompat.Type.displayCutout())?.top ?: 0
        val imePx = insets?.getInsets(WindowInsetsCompat.Type.ime())?.bottom ?: 0
        val navPx = insets?.getInsets(WindowInsetsCompat.Type.navigationBars())?.bottom ?: 0
        val topPx = maxOf(statusPx, cutoutPx).let { (it - viewTopInWindowPx).coerceAtLeast(0) }
        val imeOverlapPx = (viewBottomInWindowPx - (windowHPx - imePx)).coerceAtLeast(0)
        val navOverlapPx = (viewBottomInWindowPx - (windowHPx - navPx)).coerceAtLeast(0)
        var topPx2 = topPx
        var bottomPx = maxOf(imeOverlapPx, navOverlapPx)
        val visible = Rect()
        getWindowVisibleDisplayFrame(visible)
        if (!visible.isEmpty) {
            val visibleTopInViewPx = (visible.top - loc[1]).coerceIn(0, viewHpx)
            val visibleBottomInViewPx = (visible.bottom - loc[1]).coerceIn(0, viewHpx)
            topPx2 = maxOf(topPx2, visibleTopInViewPx).coerceIn(0, viewHpx)
            bottomPx = maxOf(bottomPx, viewHpx - visibleBottomInViewPx).coerceIn(0, viewHpx)
        }
        val usableHPx = (viewHpx - topPx2 - bottomPx).coerceAtLeast(1)
        return (topPx2 / density) to (usableHPx / density)
    }

    override fun onApplyWindowInsets(insets: WindowInsets): WindowInsets {
        // O teclado pode abrir/fechar sem mudar o tamanho da view (quando a janela não
        // encolhe para ele): os insets mudam e o quadro precisa ser refeito com a área
        // útil nova. Não consome os insets.
        requestFrame()
        return super.onApplyWindowInsets(insets)
    }

    private fun applyHeader(bytes: ByteArray) {
        if (bytes.size < HEADER_LEN || bytes[0] != MAGIC || bytes[1] != VERSION) return
        val buf = ByteBuffer.wrap(bytes).order(ByteOrder.LITTLE_ENDIAN)
        val flags = bytes[2].toInt()
        val newInput = RectF(buf.getFloat(4), buf.getFloat(8), buf.getFloat(4) + buf.getFloat(12), buf.getFloat(8) + buf.getFloat(16))
        val inputDy = buf.getFloat(20)
        val inputAlpha = buf.getFloat(24)
        val newAction = RectF(buf.getFloat(28), buf.getFloat(32), buf.getFloat(28) + buf.getFloat(36), buf.getFloat(32) + buf.getFloat(40))
        val actionDy = buf.getFloat(44)
        val actionAlpha = buf.getFloat(48)

        if (newInput != inputRect || newAction != actionRect) {
            inputRect = newInput
            actionRect = newAction
            requestLayout()
        }
        field.translationY = inputDy * density
        field.alpha = inputAlpha
        action.translationY = actionDy * density
        action.alpha = actionAlpha

        val inputVisible = flags and FLAG_INPUT_VISIBLE != 0
        val actionVisible = flags and FLAG_ACTION_VISIBLE != 0
        if (!inputVisible && field.visibility == VISIBLE) {
            field.clearFocus()
            hideKeyboard()
        }
        field.visibility = if (inputVisible) VISIBLE else INVISIBLE
        action.visibility = if (actionVisible) VISIBLE else INVISIBLE
        action.isEnabled = flags and FLAG_ACTION_ENABLED != 0
        field.isEnabled = !lookingUp
    }

    private fun hideKeyboard() {
        val imm = context.getSystemService(InputMethodManager::class.java)
        imm?.hideSoftInputFromWindow(field.windowToken, 0)
    }

    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        setMeasuredDimension(
            MeasureSpec.getSize(widthMeasureSpec),
            MeasureSpec.getSize(heightMeasureSpec)
        )
        measureExact(field, inputRect)
        measureExact(action, actionRect)
    }

    private fun measureExact(child: View, rect: RectF) {
        child.measure(
            MeasureSpec.makeMeasureSpec((rect.width() * density).toInt().coerceAtLeast(1), MeasureSpec.EXACTLY),
            MeasureSpec.makeMeasureSpec((rect.height() * density).toInt().coerceAtLeast(1), MeasureSpec.EXACTLY)
        )
    }

    override fun onLayout(changed: Boolean, l: Int, t: Int, r: Int, b: Int) {
        layoutAt(field, inputRect)
        layoutAt(action, actionRect)
    }

    private fun layoutAt(child: View, rect: RectF) {
        val x = (rect.left * density).toInt()
        val y = (rect.top * density).toInt()
        child.layout(x, y, x + child.measuredWidth, y + child.measuredHeight)
    }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        requestFrame()
    }

    override fun onDraw(canvas: Canvas) {
        frame?.let {
            val viewBottomDp = (height / density).coerceAtLeast(1f)
            val safeTopDp = usableTopDp.coerceIn(0f, viewBottomDp)
            val safeBottomDp = (if (usableBottomDp > 0f) minOf(usableBottomDp, viewBottomDp) else viewBottomDp)
                .coerceAtLeast(safeTopDp)
            renderer.draw(canvas, it, safeTopDp, safeBottomDp)
        }
    }

    override fun onAttachedToWindow() {
        super.onAttachedToWindow()
        ensureHandle()
        pushState()
    }

    override fun onDetachedFromWindow() {
        Choreographer.getInstance().removeFrameCallback(this)
        frameQueued = false
        if (handle != 0L) {
            RustKeyUi.nativeDestroy(handle)
            handle = 0L
        }
        super.onDetachedFromWindow()
    }

    private companion object {
        const val MAGIC: Byte = 0xA7.toByte()
        const val VERSION: Byte = 1
        const val HEADER_LEN = 56
        const val FLAG_ANIMATING = 1
        const val FLAG_INPUT_VISIBLE = 2
        const val FLAG_ACTION_VISIBLE = 4
        const val FLAG_ACTION_ENABLED = 8
    }
}

/** Executa a lista de comandos de desenho do Rust (formato em `draw.rs`). Medidas em dp. */
private class KeyUiRenderer(private val density: Float) {
    private val fill = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
    private val stroke = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
    }
    private val textPaint = TextPaint(Paint.ANTI_ALIAS_FLAG)
    private val rect = RectF()
    private var boxCache: Triple<String, Int, StaticLayout>? = null

    private val regular: Typeface = Typeface.DEFAULT
    private val medium: Typeface = Typeface.create("sans-serif-medium", Typeface.NORMAL)
    private val semibold: Typeface =
        if (Build.VERSION.SDK_INT >= 28) Typeface.create(Typeface.DEFAULT, 600, false)
        else Typeface.create("sans-serif-medium", Typeface.BOLD)

    fun draw(canvas: Canvas, bytes: ByteArray, usableTopDp: Float, usableBottomDp: Float) {
        if (bytes.size < 56) return
        val buf = ByteBuffer.wrap(bytes).order(ByteOrder.LITTLE_ENDIAN)
        val count = buf.getShort(52).toInt() and 0xFFFF
        buf.position(56)
        canvas.save()
        canvas.scale(density, density)
        try {
            for (i in 0 until count) {
                when (buf.get().toInt()) {
                    1 -> {
                        buf.readRect()
                        fill.color = buf.int
                        canvas.drawRect(rect, fill)
                    }
                    2 -> {
                        buf.readRect()
                        val r = buf.float
                        fill.color = buf.int
                        canvas.drawRoundRect(rect, r, r, fill)
                    }
                    3 -> {
                        buf.readRect()
                        val r = buf.float
                        stroke.strokeWidth = buf.float
                        stroke.color = buf.int
                        canvas.drawRoundRect(rect, r, r, stroke)
                    }
                    4 -> {
                        val cx = buf.float; val cy = buf.float; val r = buf.float
                        fill.color = buf.int
                        canvas.drawCircle(cx, cy, r, fill)
                    }
                    5 -> {
                        val cx = buf.float; val cy = buf.float; val r = buf.float
                        stroke.strokeWidth = buf.float
                        stroke.color = buf.int
                        canvas.drawCircle(cx, cy, r, stroke)
                    }
                    6 -> {
                        val cx = buf.float; val cy = buf.float; val r = buf.float
                        val start = buf.float; val sweep = buf.float
                        stroke.strokeWidth = buf.float
                        stroke.color = buf.int
                        rect.set(cx - r, cy - r, cx + r, cy + r)
                        canvas.drawArc(rect, start, sweep, false, stroke)
                    }
                    7 -> {
                        val x1 = buf.float; val y1 = buf.float; val x2 = buf.float; val y2 = buf.float
                        stroke.strokeWidth = buf.float
                        stroke.color = buf.int
                        canvas.drawLine(x1, y1, x2, y2, stroke)
                    }
                    8 -> drawText(canvas, buf)
                    9 -> drawTextBox(canvas, buf, usableTopDp, usableBottomDp)
                    else -> return
                }
            }
        } finally {
            canvas.restore()
        }
    }

    private fun ByteBuffer.readRect() {
        val x = float; val y = float; val w = float; val h = float
        rect.set(x, y, x + w, y + h)
    }

    private fun ByteBuffer.readString(): String {
        val len = short.toInt() and 0xFFFF
        val data = ByteArray(len)
        get(data)
        return String(data, Charsets.UTF_8)
    }

    private fun drawText(canvas: Canvas, buf: ByteBuffer) {
        val x = buf.float; val y = buf.float; val size = buf.float; val spacing = buf.float
        val weight = buf.get().toInt(); val align = buf.get().toInt()
        val color = buf.int
        val text = buf.readString()
        textPaint.reset()
        textPaint.isAntiAlias = true
        textPaint.textSize = size
        textPaint.color = color
        textPaint.letterSpacing = spacing
        textPaint.typeface = when (weight) { 1 -> medium; 2 -> semibold; else -> regular }
        textPaint.textAlign = if (align == 1) Paint.Align.CENTER else Paint.Align.LEFT
        val metrics = textPaint.fontMetrics
        canvas.drawText(text, x, y - (metrics.ascent + metrics.descent) / 2f, textPaint)
    }

    private fun drawTextBox(canvas: Canvas, buf: ByteBuffer, usableTopDp: Float, usableBottomDp: Float) {
        val x = buf.float; val y = buf.float; val w = buf.float; val size = buf.float
        val radius = buf.float; val padH = buf.float; val padV = buf.float
        val color = buf.int; val bg = buf.int
        val text = buf.readString()
        textPaint.reset()
        textPaint.isAntiAlias = true
        textPaint.textSize = size * density
        textPaint.color = color
        textPaint.typeface = regular
        val innerPx = ((w - 2 * padH) * density).toInt().coerceAtLeast(1)
        val layout = boxCache?.takeIf { it.first == text && it.second == innerPx }?.third
            ?: StaticLayout.Builder.obtain(text, 0, text.length, textPaint, innerPx)
                .setAlignment(Layout.Alignment.ALIGN_CENTER)
                .build()
                .also { boxCache = Triple(text, innerPx, it) }
        val boxH = layout.height / density + 2 * padV
        // Trava final com a altura real da caixa, medida pelo StaticLayout, dentro da
        // ÁREA ÚTIL medida (não da altura bruta da view): a caixa inteira fica visível
        // mesmo que o Rust tenha subestimado a quebra de linha pelos glifos, e nunca
        // encosta na borda inferior — mesma margem de 16 dp do Rust (`error_box_y`).
        // Antes a trava usava a altura bruta da view, ou seja, travava na borda errada:
        // com o teclado aberto ela deixava a caixa sob a barra de navegação.
        val clampedY = y.coerceIn(usableTopDp, (usableBottomDp - boxH - ERROR_BOTTOM_MARGIN_DP).coerceAtLeast(usableTopDp))
        rect.set(x, clampedY, x + w, clampedY + boxH)
        fill.color = bg
        canvas.drawRoundRect(rect, radius, radius, fill)
        canvas.save()
        canvas.translate(x + padH, clampedY + padV)
        canvas.scale(1f / density, 1f / density)
        layout.draw(canvas)
        canvas.restore()
    }

    private companion object {
        /** Margem de segurança inferior da caixa de erro (dp) — igual a `ERROR_BOTTOM_MARGIN_DP` no Rust. */
        const val ERROR_BOTTOM_MARGIN_DP = 16f
    }
}
