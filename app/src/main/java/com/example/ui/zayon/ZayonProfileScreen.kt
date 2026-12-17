package com.example.ui.zayon

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.os.Build
import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.R
import com.example.ui.navigation.AppScreen
import com.example.ui.viewmodel.MainUiState

/**
 * Perfil nativo do Zayon, hospedado em Compose via AndroidView.
 *
 * O layout (fragment_profile.xml) e as views (ZyBox, BarView, BottomFadeView,
 * EllipseGlowView, PhoneGlyphView) são os originais do Zayon, copiados.
 * O controlador (ProfileFragment.java) NÃO foi copiado: ele depende do
 * MainActivity do Zayon, de ZyCore nativo (playerId/levelInfo/plan) e de
 * PrivilegeManager/NetworkCallback — nada disso existe no FF. O binder abaixo
 * reproduz os campos legíveis de ProfileFragment.E()/N()/O()/P()/R()/S(),
 * com as fontes de dados do FF:
 *   - ID do jogador: impressão digital do aparelho (ver ZayonPlayerId);
 *     toque copia para a área de transferência (como no Zayon);
 *   - versão/modelo/Android/ABI: mesmos campos Build do Zayon;
 *   - plano: não existe plano no FF — o chip mostra "KEY" e o detalhe mostra
 *     o saldo de créditos do servidor;
 *   - nível/pontuação: ZyCore.levelInfo() não existe no FF — mostram "—"
 *     (pendente: o servidor de licenças não tem conceito de nível);
 *   - RAM/armazenamento: diagnósticos reais do FF (MainUiState);
 *   - CPU: o FF não mede % de CPU — mostra "—" (pendente);
 *   - ping: média real do LogsViewModel, alvo 1.1.1.1 (PingSampler.HOST);
 *   - acesso/sessão: estado real do Shizuku; o botão de parear pede a
 *     autorização do Shizuku (fluxo do FF, equivalente ao Pusat do Zayon);
 *   - selo "comprar premium": billing do Zayon, inexistente no FF — oculto;
 *   - WhatsApp/TikTok: mesmos canais do app (open_channel do bundle v11).
 */
@Composable
fun ZayonProfileScreen(
    uiState: MainUiState,
    pingAverage: String?,
    onNavigate: (AppScreen) -> Unit,
    onRequestShizuku: () -> Unit,
    onOpenChannel: (String) -> Unit,
    onContentViewReady: ((View) -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    AndroidView(
        modifier = modifier.fillMaxSize(),
        factory = { ctx ->
            LayoutInflater.from(ctx).inflate(R.layout.fragment_profile, null, false).apply {
                background = RootBackgroundDrawable(ctx)
                val content = findViewById<View>(R.id.profile_content)
                val fade = findViewById<View>(R.id.profile_fade)
                if (content != null && fade != null) {
                    val baseBottom = content.paddingBottom
                    val baseFadeH = fade.layoutParams.height
                    ViewCompat.setOnApplyWindowInsetsListener(content) { v, insets ->
                        val navBottom = insets.getInsets(WindowInsetsCompat.Type.navigationBars()).bottom
                        v.setPadding(v.paddingLeft, v.paddingTop, v.paddingRight, baseBottom + navBottom)
                        val lp = fade.layoutParams
                        val nextH = baseFadeH + navBottom
                        if (lp.height != nextH) {
                            lp.height = nextH
                            fade.layoutParams = lp
                        }
                        insets
                    }
                    ViewCompat.requestApplyInsets(content)
                }
                val pressTouch = createPressTouchListener()
                findViewById<View>(R.id.profile_pair)?.setOnTouchListener(pressTouch)
                findViewById<View>(R.id.profile_settings)?.setOnTouchListener(pressTouch)
                onContentViewReady?.invoke(this)
            }
        },
        update = { root ->
            bindProfile(
                context = context,
                root = root,
                uiState = uiState,
                pingAverage = pingAverage,
                onNavigate = onNavigate,
                onRequestShizuku = onRequestShizuku,
                onOpenChannel = onOpenChannel
            )
        }
    )
}

private fun bindProfile(
    context: Context,
    root: View,
    uiState: MainUiState,
    pingAverage: String?,
    onNavigate: (AppScreen) -> Unit,
    onRequestShizuku: () -> Unit,
    onOpenChannel: (String) -> Unit
) {
    // Versão: "V" + versionName + "-" + versionCode (ProfileFragment.E()).
    try {
        val info = context.packageManager.getPackageInfo(context.packageName, 0)
        val versionCode = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            info.longVersionCode
        } else {
            @Suppress("DEPRECATION")
            info.versionCode.toLong()
        }
        root.findViewById<TextView>(R.id.profile_version)?.text =
            "V" + info.versionName + "-" + versionCode
    } catch (_: Exception) {
    }
    root.findViewById<TextView>(R.id.profile_device_model)?.text = Build.MODEL
    root.findViewById<TextView>(R.id.profile_device_version)?.text =
        "Android " + Build.VERSION.RELEASE
    val abis = Build.SUPPORTED_ABIS
    root.findViewById<TextView>(R.id.profile_device_abi)?.text =
        if (abis.isNullOrEmpty()) "" else abis[0]

    // ID do jogador (ProfileFragment.R()).
    val fingerprint = ZayonPlayerId.deviceFingerprint(context)
    val playerIdView = root.findViewById<TextView>(R.id.profile_player_id)
    playerIdView?.text = fingerprint.ifEmpty { "––––––––" }
    playerIdView?.setOnClickListener {
        if (fingerprint.isNotEmpty()) {
            val clipboard =
                context.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
            clipboard?.setPrimaryClip(ClipData.newPlainText("player_id", fingerprint))
            Toast.makeText(
                context,
                context.getString(R.string.hm_player_id_copied, fingerprint),
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    // Plano -> KEY + saldo de créditos do servidor.
    root.findViewById<TextView>(R.id.profile_plan_text)?.text = "KEY"
    root.findViewById<TextView>(R.id.profile_plan_sub)?.text = uiState.creditBalanceDetail
    // Selo de compra premium (billing do Zayon): inexistente no FF.
    root.findViewById<View>(R.id.profile_badge)?.visibility = View.GONE

    // Nível/pontuação dependem de ZyCore.levelInfo(): sem equivalente no FF.
    root.findViewById<TextView>(R.id.profile_level)?.text = "–"
    root.findViewById<TextView>(R.id.profile_score)?.text = "–"
    root.findViewById<com.example.ui.zayon.BarView>(R.id.profile_score_bar)?.setFraction(0f)

    // Monitor em tempo real: RAM e armazenamento reais; CPU não medida no FF.
    val ram = uiState.ramDiagnostic
    root.findViewById<TextView>(R.id.profile_ram_value)?.text =
        ram?.usedPercentage?.toString() ?: "–"
    root.findViewById<com.example.ui.zayon.BarView>(R.id.profile_ram_bar)?.setFraction(
        if (ram != null) ram.usedPercentage / 100f else 0f
    )
    root.findViewById<TextView>(R.id.profile_cpu_value)?.text = "–"
    root.findViewById<com.example.ui.zayon.BarView>(R.id.profile_cpu_bar)?.setFraction(0f)
    val storage = uiState.storageDiagnostic
    root.findViewById<TextView>(R.id.profile_storage_value)?.text =
        storage?.usedPercentage?.toString() ?: "–"
    root.findViewById<com.example.ui.zayon.BarView>(R.id.profile_storage_bar)?.setFraction(
        if (storage != null) storage.usedPercentage / 100f else 0f
    )

    // Ping real (alvo 1.1.1.1, PingSampler.HOST).
    root.findViewById<TextView>(R.id.profile_ping_host)?.text = "1.1.1.1"
    root.findViewById<TextView>(R.id.profile_ping_value)?.text = pingAverage ?: "—"

    // Acesso/sessão -> Shizuku (o "Pusat" do Zayon é o centro de pareamento ADB/Shizuku).
    root.findViewById<TextView>(R.id.profile_access_sub)?.text = uiState.shizukuStatus.label
    root.findViewById<TextView>(R.id.profile_session)?.text = uiState.shizukuStatus.label
    root.findViewById<View>(R.id.profile_pair)?.setOnClickListener { onRequestShizuku() }

    root.findViewById<View>(R.id.profile_settings)?.setOnClickListener {
        onNavigate(AppScreen.SETTINGS)
    }
    root.findViewById<View>(R.id.profile_whatsapp)?.setOnClickListener {
        onOpenChannel("whatsapp")
    }
    root.findViewById<View>(R.id.profile_tiktok)?.setOnClickListener {
        onOpenChannel("tiktok")
    }
}

@SuppressLint("ClickableViewAccessibility")
private fun createPressTouchListener(): View.OnTouchListener {
    return View.OnTouchListener { view, event ->
        when (event.actionMasked) {
            MotionEvent.ACTION_DOWN -> {
                view.animate().scaleX(0.9f).scaleY(0.9f)
                    .setDuration(150L)
                    .setInterpolator(AnimInterpolators.h)
                    .start()
            }
            MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                view.animate().scaleX(1.0f).scaleY(1.0f)
                    .setDuration(150L)
                    .setInterpolator(AnimInterpolators.h)
                    .start()
            }
        }
        false
    }
}
