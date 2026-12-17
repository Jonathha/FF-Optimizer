package com.example.ui.zayon

import android.animation.ValueAnimator
import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.content.Intent
import android.graphics.Bitmap
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.example.R
import com.example.data.games.GameLibrary
import com.example.data.games.PlaytimeCollector
import com.example.license.CreditsClient
import com.example.ui.navigation.AppScreen
import com.example.ui.viewmodel.MainUiState
import com.example.ui.zayon.gamespace.GameEntry
import com.example.ui.zayon.home.HeroCardView
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Home nativa do Zayon, hospedada em Compose via AndroidView.
 *
 * O layout (fragment_home.xml) e as views (HeroCardView, BarView, GameIconView,
 * ZyBox) são os originais do Zayon, copiados. O controlador (HomeFragment.java)
 * NÃO foi copiado: a Home em Compose usa o binder abaixo com as fontes de dados
 * do FF e integra o GameLaunchSheet nativo e a abertura do GameSpaceActivity
 * (enquanto GameIslandSheet e TokenBalanceSheet seguem substituídos por
 * ZayonGamePickerDialog e CreditsClient):
 *   - biblioteca: GameLibrary do FF (mesmo esquema, + chave "hero"; o hero
 *     padrão é o último da lista, como c90 faz quando "hero" é nulo);
 *   - barra de Token: créditos KEY do servidor (CreditsClient), NÃO tokens
 *     do Zayon (ZyCore.balance()/economy());
 *   - tempo jogado: UsageStats real (PlaytimeCollector, algoritmo de vx2.A());
 *     sem a permissão, mostra "—" e oferece o fluxo de concessão;
 *   - abrir jogo: abre o GameLaunchSheet (segurar para jogar, integrado via
 *     AndroidView com BackHandler), com fallback para lançamento direto caso
 *     a sheet ou a Activity não estejam disponíveis;
 *   - card Game Space: aciona onOpenGameSpace (em MainActivity, abre
 *     GameSpaceActivity.E(...) com o jogo hero/último da biblioteca, mantendo
 *     fallback para FREE_FIRE se a Activity hospedeira não estiver disponível).
 */
@Composable
fun ZayonHomeScreen(
    uiState: MainUiState,
    gameLibrary: GameLibrary,
    gamesRefreshKey: Int,
    onGamesChanged: () -> Unit,
    onNavigate: (AppScreen) -> Unit,
    onOpenGameSpace: () -> Unit = { onNavigate(AppScreen.FREE_FIRE) },
    onRefreshCredits: () -> Unit,
    onContentViewReady: ((View) -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var showPicker by remember { mutableStateOf(false) }
    val homeController = remember { HomeAnimController() }
    var launchSheet by remember { mutableStateOf<GameLaunchSheet?>(null) }
    var sheetOpen by remember { mutableStateOf(false) }

    val libraryRows by produceState(
        initialValue = emptyList<LibraryRow>(),
        key1 = gamesRefreshKey
    ) {
        value = withContext(Dispatchers.IO) {
            loadLibraryRows(context, gameLibrary)
        }
    }
    val heroPackage = gameLibrary.heroPackage()
        ?: libraryRows.lastOrNull()?.packageName
    val heroRow = libraryRows.firstOrNull { it.packageName == heroPackage }
    val restRows = libraryRows.filter { it.packageName != heroPackage }.reversed()

    BackHandler(enabled = sheetOpen) {
        launchSheet?.b()
    }

    Box(modifier = modifier.fillMaxSize()) {
        AndroidView(
            modifier = Modifier.fillMaxSize(),
            factory = { ctx ->
                LayoutInflater.from(ctx).inflate(R.layout.fragment_home, null, false).apply {
                    // Fundo original da home (HomeFragment.E()).
                    background = RootBackgroundDrawable(ctx)
                    val homeContent = findViewById<View>(R.id.home_content)
                    if (homeContent != null) {
                        val baseBottom = homeContent.paddingBottom
                        ViewCompat.setOnApplyWindowInsetsListener(homeContent) { v, insets ->
                            val navBottom = insets.getInsets(WindowInsetsCompat.Type.navigationBars()).bottom
                            v.setPadding(v.paddingLeft, v.paddingTop, v.paddingRight, baseBottom + navBottom)
                            insets
                        }
                        ViewCompat.requestApplyInsets(homeContent)
                    }
                    findViewById<LinearLayout>(R.id.home_rest_list)?.clipChildren = false
                    homeController.attach(ctx, this) { showPicker = true }
                    onContentViewReady?.invoke(this)
                }
            },
            update = { root ->
                bindHome(
                    context = context,
                    root = root,
                    uiState = uiState,
                    libraryRows = libraryRows,
                    heroRow = heroRow,
                    restRows = restRows,
                    homeController = homeController,
                    onAddGame = { homeController.triggerAddPulse { showPicker = true } },
                    onLaunchGame = { row ->
                        val sheet = launchSheet
                        if (sheet != null && context.findActivity() != null) {
                            sheet.show(GameEntry(row.packageName, row.label, row.playtimeText, true))
                        } else {
                            launchGame(context, row.packageName)
                        }
                    },
                    onOpenGameSpace = onOpenGameSpace,
                    onRefreshCredits = onRefreshCredits
                )
            }
        )

        AndroidView(
            modifier = Modifier.fillMaxSize(),
            factory = { ctx ->
                val sheetCtx = ctx.findActivity() ?: ctx
                GameLaunchSheet(sheetCtx).apply {
                    setOnSheetVisibilityListener { open -> sheetOpen = open }
                    launchSheet = this
                }
            }
        )
    }

    if (showPicker) {
        ZayonGamePickerDialog(
            gameLibrary = gameLibrary,
            onGamesChanged = onGamesChanged,
            onDismiss = { showPicker = false }
        )
    }
}

private tailrec fun Context.findActivity(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.findActivity()
    else -> null
}

private data class LibraryRow(
    val packageName: String,
    val label: String,
    val playtimeText: String,
    val icon: Bitmap?
)

private fun loadLibraryRows(context: Context, gameLibrary: GameLibrary): List<LibraryRow> {
    val density = context.resources.displayMetrics.density
    val iconPx = (48 * density).toInt()
    val playtime = PlaytimeCollector.listLaunchableWithPlaytime(context)
        .associateBy { it.packageName }
    val hasUsageAccess = PlaytimeCollector.hasUsageAccess(context)
    return gameLibrary.libraryPackages().mapNotNull { pkg ->
        val entry = playtime[pkg] ?: return@mapNotNull run {
            // Pacote na biblioteca mas não mais lançável: mantém na lista sem tempo.
            LibraryRow(pkg, pkg, "—", null)
        }
        val timeText = when {
            !hasUsageAccess -> "—"
            entry.playtimeMinutes == null -> PlaytimeCollector.formatPlaytime(context, 0)
            else -> PlaytimeCollector.formatPlaytime(context, entry.playtimeMinutes)
        }
        LibraryRow(
            packageName = pkg,
            label = entry.label,
            playtimeText = timeText,
            icon = PlaytimeCollector.renderIcon(context, pkg, iconPx)
        )
    }
}

private fun launchGame(context: Context, packageName: String) {
    val intent = context.packageManager.getLaunchIntentForPackage(packageName)
    if (intent != null) {
        context.startActivity(intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
    } else {
        Toast.makeText(context, "Não foi possível abrir este app", Toast.LENGTH_SHORT).show()
    }
}

private fun bindHome(
    context: Context,
    root: View,
    uiState: MainUiState,
    libraryRows: List<LibraryRow>,
    heroRow: LibraryRow?,
    restRows: List<LibraryRow>,
    homeController: HomeAnimController,
    onAddGame: () -> Unit,
    onLaunchGame: (LibraryRow) -> Unit,
    onOpenGameSpace: () -> Unit,
    onRefreshCredits: () -> Unit
) {
    // Versão do app (HomeFragment.E()).
    try {
        val info = context.packageManager.getPackageInfo(context.packageName, 0)
        root.findViewById<TextView>(R.id.home_version)?.text = "v" + info.versionName
    } catch (_: Exception) {
    }
    // ID do jogador: impressão digital do aparelho (ver ZayonPlayerId).
    val fingerprint = cachedFingerprint(context)
    root.findViewById<TextView>(R.id.home_player_id)?.text =
        fingerprint.take(12).ifEmpty { "––––––––" }

    // Barra de Token -> créditos KEY (HomeFragment.Q(), sem ZyCore).
    bindTokenBar(context, root, uiState, onRefreshCredits)

    // Biblioteca (HomeFragment.O()).
    root.findViewById<TextView>(R.id.home_lib_count)?.text =
        context.getString(R.string.hm_lib_count, libraryRows.size)
    val hasGames = libraryRows.isNotEmpty()
    root.findViewById<View>(R.id.home_empty)?.visibility =
        if (hasGames) View.GONE else View.VISIBLE
    val heroView = root.findViewById<HeroCardView>(R.id.home_hero)
    heroView?.visibility = if (hasGames) View.VISIBLE else View.GONE
    if (heroRow != null && heroView != null) {
        val accent = context.getColor(R.color.zy_game_default)
        heroView.g(heroRow.label, heroRow.playtimeText, heroRow.icon, accent)
        homeController.onHeroBound(heroView, heroRow.packageName)
        root.findViewById<View>(R.id.hero_main)?.setOnClickListener {
            onLaunchGame(heroRow)
        }
    } else {
        homeController.onHeroCleared()
    }
    val restLabel = root.findViewById<View>(R.id.home_rest_label)
    val restCard = root.findViewById<View>(R.id.home_rest_card)
    val restList = root.findViewById<LinearLayout>(R.id.home_rest_list)
    restLabel?.visibility = if (restRows.isEmpty()) View.GONE else View.VISIBLE
    restCard?.visibility = if (restRows.isEmpty()) View.GONE else View.VISIBLE
    restList?.let { list ->
        list.removeAllViews()
        val dividerColor = context.getColor(R.color.zy_white_06)
        val density = context.resources.displayMetrics.density
        restRows.forEachIndexed { index, row ->
            if (index > 0) {
                val divider = View(context)
                divider.setBackgroundColor(dividerColor)
                list.addView(
                    divider,
                    LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        maxOf(1, Math.round(density))
                    )
                )
            }
            val item = LayoutInflater.from(context)
                .inflate(R.layout.item_home_game, list, false)
            item.findViewById<TextView>(R.id.row_name)?.text = row.label
            item.findViewById<TextView>(R.id.row_time)?.text = row.playtimeText
            val iconView = item.findViewById<com.example.ui.zayon.GameIconView>(R.id.row_icon)
            if (row.icon != null) {
                iconView?.b(row.icon, context.getColor(R.color.zy_game_default))
            }
            item.setOnClickListener { onLaunchGame(row) }
            list.addView(item)
        }
    }

    root.findViewById<View>(R.id.home_add_pill)?.setOnClickListener { onAddGame() }
    root.findViewById<View>(R.id.home_gs_card)?.setOnClickListener { onOpenGameSpace() }
}

private class HomeAnimController {
    private var addBox: ZyBox? = null
    private var addRing: View? = null
    private var pressed = false
    private var openingPicker = false
    private var shadowAnim: ValueAnimator? = null
    private var lastHeroPkg: String? = null

    @SuppressLint("ClickableViewAccessibility")
    fun attach(context: Context, root: View, onOpenPicker: () -> Unit) {
        val density = context.resources.displayMetrics.density
        val box = root.findViewById<ZyBox>(R.id.home_add_game)
        val ring = root.findViewById<View>(R.id.home_add_ring)
        addBox = box
        addRing = ring
        if (box != null && ring != null) {
            box.setShadowsB(
                BoxShadow(0f, 0f, density * 6f, context.getColor(R.color.zy_glow_15)),
                BoxShadow(8f * density, 30f * density, 0f, context.getColor(R.color.zy_glow_55))
            )
            box.addOnLayoutChangeListener { _, left, top, right, bottom, _, _, _, _ ->
                val lp = ring.layoutParams
                val w = right - left
                val h = bottom - top
                if (lp.width != w || lp.height != h) {
                    lp.width = w
                    lp.height = h
                    ring.layoutParams = lp
                }
            }
            box.setOnTouchListener { _, event ->
                when (event.actionMasked) {
                    MotionEvent.ACTION_DOWN -> setAddPressed(true)
                    MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                        if (pressed && !openingPicker) {
                            setAddPressed(false)
                        }
                    }
                }
                false
            }
            box.setOnClickListener {
                triggerAddPulse(onOpenPicker)
            }
        }
    }

    private fun setAddPressed(z: Boolean) {
        val box = addBox ?: return
        if (pressed == z) return
        pressed = z
        box.animate()
            .scaleX(if (z) 0.93f else 1.0f)
            .scaleY(if (z) 0.93f else 1.0f)
            .setDuration(180L)
            .setInterpolator(AnimInterpolators.a)
            .start()
        hd.d(shadowAnim)
        shadowAnim = hd.t(
            box.shadowMix,
            if (z) 1.0f else 0.0f,
            250L,
            0L,
            AnimInterpolators.h,
            FloatTweenCallback { f -> box.shadowMix = f }
        )
    }

    fun triggerAddPulse(onOpenPicker: () -> Unit) {
        val box = addBox
        val ring = addRing
        if (box == null || ring == null) {
            onOpenPicker()
            return
        }
        if (openingPicker) return
        openingPicker = true
        setAddPressed(true)
        ring.animate().cancel()
        ring.alpha = 0.8f
        ring.scaleX = 1.0f
        ring.scaleY = 1.0f
        ring.postOnAnimation {
            val anim = ValueAnimator.ofFloat(0.0f, 1.0f)
            anim.duration = 600L
            anim.interpolator = AnimInterpolators.g
            anim.addUpdateListener(x5(13, ring))
            anim.start()
            ring.animate().alpha(0.0f).setDuration(600L).setInterpolator(AnimInterpolators.h).start()
        }
        ring.postDelayed({
            ring.animate().cancel()
            ring.alpha = 0.0f
            ring.scaleX = 1.0f
            ring.scaleY = 1.0f
            openingPicker = false
            setAddPressed(false)
        }, 750L)
        box.postDelayed({ onOpenPicker() }, 160L)
    }

    fun onHeroBound(heroCard: HeroCardView, pkg: String) {
        if (lastHeroPkg == pkg) return
        lastHeroPkg = pkg
        heroCard.h()
        heroCard.j0.alpha = 0.0f
        heroCard.j0.translationY = heroCard.Q * 12.0f
        heroCard.k0.alpha = 0.0f
        heroCard.k0.scaleX = 1.35f
        heroCard.k0.scaleY = 1.35f
        heroCard.k0.rotation = 18.0f
        heroCard.b0 = 0.0f
        heroCard.c0 = -1.2f
        heroCard.invalidate()
        heroCard.postOnAnimation {
            heroCard.j0.animate().alpha(1.0f).setDuration(350L).setStartDelay(80L)
                .setInterpolator(AnimInterpolators.h).start()
            val textY = ValueAnimator.ofFloat(heroCard.j0.translationY, 0.0f)
            textY.duration = 450L
            textY.startDelay = 80L
            textY.interpolator = AnimInterpolators.a
            textY.addUpdateListener(x5(12, heroCard))
            textY.start()
            heroCard.j0.setTag(R.id.hero_text, textY)

            heroCard.k0.animate().alpha(1.0f).setDuration(250L).setStartDelay(0L)
                .setInterpolator(AnimInterpolators.h).start()
            val startScale = heroCard.k0.scaleX
            val startRot = heroCard.k0.rotation
            val iconAnim = ValueAnimator.ofFloat(0.0f, 1.0f)
            iconAnim.duration = 600L
            iconAnim.interpolator = AnimInterpolators.b
            iconAnim.addUpdateListener { va ->
                val f = va.animatedValue as Float
                val s = startScale + (1.0f - startScale) * f
                heroCard.k0.scaleX = s
                heroCard.k0.scaleY = s
                heroCard.k0.rotation = startRot + (6.0f - startRot) * f
            }
            iconAnim.start()
            heroCard.k0.setTag(R.id.hero_icon, iconAnim)

            heroCard.m0 = hd.t(heroCard.b0, 0.9f, 500L, 0L, AnimInterpolators.h) { f ->
                heroCard.b0 = f
                heroCard.invalidate()
            }
            heroCard.n0 = hd.t(heroCard.c0, 2.6f, 800L, 0L, AnimInterpolators.a) { f ->
                heroCard.c0 = f
                heroCard.invalidate()
            }
        }
    }

    fun onHeroCleared() {
        lastHeroPkg = null
    }
}

private val fingerprintCache = mutableMapOf<String, String>()

private fun cachedFingerprint(context: Context): String {
    val key = context.packageName
    return fingerprintCache.getOrPut(key) { ZayonPlayerId.deviceFingerprint(context) }
}

private fun bindTokenBar(
    context: Context,
    root: View,
    uiState: MainUiState,
    onRefreshCredits: () -> Unit
) {
    val valueView = root.findViewById<TextView>(R.id.home_token_value)
    val maxView = root.findViewById<TextView>(R.id.home_token_max)
    val labelView = root.findViewById<TextView>(R.id.home_token_label)
    val barView = root.findViewById<com.example.ui.zayon.BarView>(R.id.home_token_bar)
    // Sem plano premium/billing no FF: o selo premium do Zayon fica oculto.
    root.findViewById<View>(R.id.home_token_premium)?.visibility = View.GONE

    val cached = try {
        CreditsClient.readCached(context)
    } catch (_: Exception) {
        null
    }
    val balance = cached?.balance
    val maxBalance = cached?.maxBalance
    if (balance == null) {
        valueView?.text = uiState.creditBalance
        maxView?.text = "—"
        labelView?.text = context.getString(R.string.hm_token_checking)
        barView?.setFraction(0f)
    } else {
        valueView?.text = balance.toString()
        maxView?.text = if (maxBalance != null) "/ $maxBalance" else "—"
        labelView?.text = context.getString(R.string.hm_token_label)
        val fraction = if (maxBalance != null && maxBalance > 0) {
            (balance.toFloat() / maxBalance.toFloat()).coerceIn(0f, 1f)
        } else {
            0f
        }
        barView?.setFraction(fraction)
    }
    // Toque no "+" ou na linha do saldo atualiza os créditos (HomeFragment.N()).
    root.findViewById<View>(R.id.home_token_add)?.setOnClickListener { onRefreshCredits() }
    (labelView?.parent as? View)?.setOnClickListener { onRefreshCredits() }
}

/** Seletor de jogos da biblioteca — equivalente funcional do GameIslandSheet do Zayon. */
@Composable
private fun ZayonGamePickerDialog(
    gameLibrary: GameLibrary,
    onGamesChanged: () -> Unit,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    var pickerRefresh by remember { mutableStateOf(0) }
    val allApps by produceState(
        initialValue = emptyList<PlaytimeCollector.PlaytimeEntry>(),
        key1 = pickerRefresh
    ) {
        value = withContext(Dispatchers.IO) {
            PlaytimeCollector.listLaunchableWithPlaytime(context)
        }
    }
    val library = remember(pickerRefresh) { gameLibrary.libraryPackages() }
    val hero = remember(pickerRefresh) { gameLibrary.heroPackage() }
    val hasUsageAccess = remember { PlaytimeCollector.hasUsageAccess(context) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(text = context.getString(R.string.hm_add_game)) },
        text = {
            Column {
                if (!hasUsageAccess) {
                    TextButton(onClick = { context.startActivity(PlaytimeCollector.usageAccessIntent()) }) {
                        Text(text = "Permitir acesso ao uso (tempo de jogo)")
                    }
                }
                LazyColumn {
                    items(allApps, key = { it.packageName }) { app ->
                        val inLibrary = app.packageName in library
                        val isHero = app.packageName == hero
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(modifier = Modifier.weight(1f)) {
                                val icon = remember(app.packageName) {
                                    PlaytimeCollector.renderIcon(
                                        context,
                                        app.packageName,
                                        (40 * context.resources.displayMetrics.density).toInt()
                                    )
                                }
                                if (icon != null) {
                                    Image(
                                        bitmap = icon.asImageBitmap(),
                                        contentDescription = null,
                                        modifier = Modifier.size(40.dp).padding(end = 8.dp)
                                    )
                                }
                                Column {
                                    Text(text = app.label)
                                    Text(
                                        text = when {
                                            !hasUsageAccess -> "—"
                                            app.playtimeMinutes == null -> "0min"
                                            else -> PlaytimeCollector.formatPlaytime(
                                                context,
                                                app.playtimeMinutes
                                            )
                                        }
                                    )
                                }
                            }
                            Row {
                                if (inLibrary) {
                                    TextButton(onClick = {
                                        if (gameLibrary.setHeroPackage(app.packageName)) {
                                            onGamesChanged()
                                            pickerRefresh++
                                        }
                                    }) {
                                        Text(text = if (isHero) "★ Hero" else "Hero")
                                    }
                                    TextButton(onClick = {
                                        if (gameLibrary.removeGame(app.packageName)) {
                                            onGamesChanged()
                                            pickerRefresh++
                                        }
                                    }) {
                                        Text(text = "Remover")
                                    }
                                } else {
                                    TextButton(onClick = {
                                        if (gameLibrary.addGame(app.packageName)) {
                                            onGamesChanged()
                                            pickerRefresh++
                                        } else {
                                            Toast.makeText(
                                                context,
                                                "Biblioteca cheia (máx. 10)",
                                                Toast.LENGTH_SHORT
                                            ).show()
                                        }
                                    }) {
                                        Text(text = "Adicionar")
                                    }
                                }
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            Button(onClick = onDismiss) { Text(text = "Concluir") }
        }
    )
}
