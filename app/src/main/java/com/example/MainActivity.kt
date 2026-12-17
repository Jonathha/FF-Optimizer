package com.example

import android.Manifest
import android.app.Activity
import android.os.Build
import android.os.Bundle
import android.view.View
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import android.content.Intent
import android.net.Uri
import android.provider.Settings
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.snapshotFlow
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.compose.ui.layout.layout
import androidx.core.view.WindowCompat
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.repeatOnLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.shizuku.ShizukuStatus
import com.example.ui.components.OverlayDialogState
import com.example.ui.components.OverlayPermissionDialog
import com.example.ui.navigation.AppScreen
import com.example.ui.navigation.backTarget
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.viewmodel.LogsViewModel
import com.example.ui.viewmodel.MainViewModel

class MainActivity : ComponentActivity() {
    private var zayonNavigateToProfile: (() -> Unit)? = null
    private var zayonRequestOverlayPermission: (() -> Unit)? = null

    private fun terminateSilently() {
        finishAndRemoveTask()
        android.os.Process.killProcess(android.os.Process.myPid())
    }

    fun attachZayonBridges(
        onNavigateToProfile: () -> Unit,
        onRequestOverlayPermission: () -> Unit
    ) {
        zayonNavigateToProfile = onNavigateToProfile
        zayonRequestOverlayPermission = onRequestOverlayPermission
    }

    fun detachZayonBridges() {
        zayonNavigateToProfile = null
        zayonRequestOverlayPermission = null
    }

    fun navigateToProfile() {
        runOnUiThread { zayonNavigateToProfile?.invoke() }
    }

    fun requestGameSpaceOverlayPermission() {
        runOnUiThread {
            val handler = zayonRequestOverlayPermission
            if (handler != null) {
                handler.invoke()
            } else {
                startActivity(
                    Intent(
                        Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                        Uri.parse("package:$packageName")
                    )
                )
            }
        }
    }

    fun showZayonToast(message: String) {
        runOnUiThread {
            android.widget.Toast.makeText(this, message, android.widget.Toast.LENGTH_SHORT).show()
        }
    }

    override fun onResume() {
        super.onResume()
        if (!com.example.security.IntegrityGuard.isTrusted(this)) terminateSilently()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (!com.example.security.IntegrityGuard.isTrusted(this)) {
            terminateSilently()
            return
        }
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                com.example.license.LicenseGate {
                    MainApp()
                }
            }
        }
    }
}

@Composable
fun MainApp(
    viewModel: MainViewModel = viewModel(),
    logsViewModel: LogsViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val activeAppsState by logsViewModel.apps.collectAsStateWithLifecycle()
    val pingState by logsViewModel.ping.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val zyCoreReady = remember(context.applicationContext) {
        if (!com.example.security.IntegrityGuard.isTrusted(context)) {
            false
        } else {
            com.zayon.optimize.core.ZyCore.start(context.applicationContext)
            true
        }
    }
    if (!zyCoreReady) return
    val activeAppsJson = remember(activeAppsState.snapshot) {
        org.json.JSONArray().apply {
            activeAppsState.snapshot.apps.forEach { app ->
                val memoryLabel = app.memoryKb?.let { kb ->
                    if (kb >= 1024) "${kb / 1024} MB" else "${kb} KB"
                } ?: "RAM indisponível"
                put(
                    org.json.JSONObject()
                        .put("packageName", app.packageName)
                        .put("label", app.label)
                        .put("stateLabel", if (app.state.name == "FOREGROUND") "Em primeiro plano" else "Em execução")
                        .put("memoryLabel", memoryLabel)
                )
            }
        }.toString()
    }
    val historyJson = remember(uiState.historyList) {
        org.json.JSONArray().apply {
            uiState.historyList.take(50).forEach { entry ->
                put(
                    org.json.JSONObject()
                        .put("timestamp", entry.timestamp)
                        .put("actionName", entry.actionName)
                        .put("target", entry.target)
                        .put("status", entry.status)
                        .put("outputMessage", entry.outputMessage.take(240))
                )
            }
        }.toString()
    }
    val tweaksJson = remember(uiState.tweaks, uiState.appliedTweakIds, uiState.busyTweakIds) {
        org.json.JSONArray().apply {
            uiState.tweaks.forEach { tweak ->
                put(
                    org.json.JSONObject()
                        .put("id", tweak.id)
                        .put("title", tweak.title)
                        .put("description", tweak.description)
                        .put("category", tweak.category.title)
                        .put("isSupported", tweak.isSupported)
                        .put("unsupportedReason", tweak.unsupportedReason.orEmpty())
                        .put("isApplied", tweak.id in uiState.appliedTweakIds)
                        .put("isBusy", tweak.id in uiState.busyTweakIds)
                        .put("isReversible", tweak.isReversible)
                )
            }
        }.toString()
    }
    val freeFireJson = remember(uiState.freeFirePackages, uiState.selectedPackage) {
        org.json.JSONArray().apply {
            uiState.freeFirePackages.filter { it.isInstalled }.forEach { pkg ->
                put(
                    org.json.JSONObject()
                        .put("packageName", pkg.packageName)
                        .put("appName", pkg.appName)
                        .put("versionName", pkg.versionName)
                        .put("versionCode", pkg.versionCode)
                        .put("isMax", pkg.isMax)
                        .put("selected", pkg.packageName == uiState.selectedPackage)
                )
            }
        }.toString()
    }
    // Biblioteca de jogos do GUARLY remoto: o JSON é remontado sempre que um
    // jogo entra ou sai da biblioteca.
    val gameLibrary = remember(context) { com.example.data.games.GameLibrary(context) }
    var gamesRefreshKey by remember { mutableStateOf(0) }
    val gamesJson = remember(gamesRefreshKey) { gameLibrary.gamesJson() }
    val lifecycleOwner = LocalLifecycleOwner.current
    var pendingOverlay by rememberSaveable { mutableStateOf(false) }
    var pendingBrightness by rememberSaveable { mutableStateOf(false) }
    var overlayDialog by rememberSaveable { mutableStateOf(OverlayDialogState.NONE) }

    // Etapas opcionais depois de ativar o painel: brilho (configurações do Android) e, por fim, FPS (Shizuku).
    fun requestOptionalAccess() {
        if (!Settings.System.canWrite(context)) {
            pendingBrightness = true
            context.startActivity(
                Intent(
                    Settings.ACTION_MANAGE_WRITE_SETTINGS,
                    Uri.parse("package:${context.packageName}")
                ).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            )
        } else {
            viewModel.requestShizukuPermission()
        }
    }

    // Ao voltar da tela de permissão, conclui a ativação; também reconcilia o estado salvo.
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                if (pendingOverlay) {
                    // Só ativa se a permissão foi realmente concedida; a espera termina em qualquer caso.
                    pendingOverlay = false
                    if (Settings.canDrawOverlays(context)) {
                        viewModel.setOverlayEnabled(true)
                        requestOptionalAccess()
                    } else {
                        viewModel.syncOverlayState()
                    }
                } else if (pendingBrightness) {
                    // Voltou da tela de brilho (concedido ou não): segue para o pedido do FPS.
                    pendingBrightness = false
                    viewModel.syncOverlayState()
                    viewModel.requestShizukuPermission()
                } else {
                    viewModel.syncOverlayState()
                }
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    // Coleta de ping só com o app em primeiro plano; cancela ao sair de STARTED.
    LaunchedEffect(lifecycleOwner) {
        lifecycleOwner.lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
            launch { logsViewModel.runPingSampler() }
        }
    }

    fun needsNotifications() = Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
        ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) !=
        PackageManager.PERMISSION_GRANTED

    // Última etapa: sobreposição. Só ativa o painel quando a permissão já está concedida.
    val requestOverlayAccess: () -> Unit = {
        if (Settings.canDrawOverlays(context)) {
            viewModel.setOverlayEnabled(true)
            requestOptionalAccess()
        } else {
            pendingOverlay = true
            context.startActivity(
                Intent(
                    Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:${context.packageName}")
                ).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            )
        }
    }

    val notificationLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) requestOverlayAccess() else overlayDialog = OverlayDialogState.NOTIFICATIONS_DENIED
    }

    val onOverlayToggle: (Boolean) -> Unit = { enable ->
        when {
            !enable -> {
                pendingOverlay = false
                viewModel.setOverlayEnabled(false)
            }
            needsNotifications() || !Settings.canDrawOverlays(context) ||
                !Settings.System.canWrite(context) || uiState.shizukuStatus == ShizukuStatus.NO_PERMISSION ->
                overlayDialog = OverlayDialogState.ASK
            else -> viewModel.setOverlayEnabled(true)
        }
    }

    val hostActivity = context as? MainActivity
    val currentOnNavigateToProfile by rememberUpdatedState { viewModel.navigateTo(AppScreen.PROFILE) }
    val currentOnRequestOverlayPermission by rememberUpdatedState {
        if (needsNotifications() || !Settings.canDrawOverlays(context) ||
            !Settings.System.canWrite(context) || uiState.shizukuStatus == ShizukuStatus.NO_PERMISSION) {
            overlayDialog = OverlayDialogState.ASK
        } else {
            requestOverlayAccess()
        }
    }
    DisposableEffect(hostActivity) {
        hostActivity?.attachZayonBridges(
            onNavigateToProfile = { currentOnNavigateToProfile() },
            onRequestOverlayPermission = { currentOnRequestOverlayPermission() }
        )
        onDispose { hostActivity?.detachZayonBridges() }
    }

    OverlayPermissionDialog(
        state = overlayDialog,
        needsNotifications = needsNotifications(),
        needsOverlay = !Settings.canDrawOverlays(context),
        needsBrightness = !Settings.System.canWrite(context),
        fpsStatus = uiState.shizukuStatus,
        onContinue = {
            overlayDialog = OverlayDialogState.NONE
            if (needsNotifications()) {
                notificationLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            } else {
                requestOverlayAccess()
            }
        },
        onOpenNotificationSettings = {
            overlayDialog = OverlayDialogState.NONE
            context.startActivity(
                Intent(Settings.ACTION_APP_NOTIFICATION_SETTINGS)
                    .putExtra(Settings.EXTRA_APP_PACKAGE, context.packageName)
                    .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            )
        },
        onDismiss = { overlayDialog = OverlayDialogState.NONE }
    )

    // Trata o botão Voltar do sistema para retornar à tela inicial se estiver em outra tela
    BackHandler(enabled = uiState.currentScreen != AppScreen.HOME) {
        viewModel.navigateTo(uiState.currentScreen.backTarget())
    }

    val current = uiState.currentScreen
    val isNativeZayon = current == AppScreen.HOME || current == AppScreen.PROFILE
    val hostView = LocalView.current
    val darkTheme = isSystemInDarkTheme()
    SideEffect {
        if (!hostView.isInEditMode) {
            (hostView.context as? Activity)?.window?.let { window ->
                val controller = WindowCompat.getInsetsController(window, hostView)
                controller.isAppearanceLightStatusBars = !isNativeZayon && !darkTheme
                controller.isAppearanceLightNavigationBars = !isNativeZayon && !darkTheme
            }
        }
    }
    var homeBackdropView by remember { mutableStateOf<View?>(null) }
    var profileBackdropView by remember { mutableStateOf<View?>(null) }

    Box(modifier = Modifier.fillMaxSize()) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Consulta o estado do jogo via Shizuku apenas enquanto a tela de monitoramento está aberta.
            LaunchedEffect(lifecycleOwner, current) {
                if (current == AppScreen.LOGS_APPS) {
                    lifecycleOwner.lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
                        logsViewModel.pollActiveApps()
                    }
                }
            }
            val currentState = rememberUpdatedState(current)
            // Estado sem currentScreen (igualdade estrutural): trocar de aba não recompõe as telas que recebem o uiState.
            val tabState by remember { derivedStateOf { uiState.copy(currentScreen = AppScreen.HOME) } }
            val mainTabs = listOf(AppScreen.HOME, AppScreen.FREE_FIRE, AppScreen.TWEAKS, AppScreen.HISTORY)

            // Abas principais ficam vivas depois de compostas: trocar de aba só mostra/esconde, sem recompor do zero.
            var composedTabs by remember { mutableStateOf(setOf(AppScreen.HOME)) }
            LaunchedEffect(Unit) {
                // Pré-compõe as demais abas em segundo plano, uma por vez, mas só depois que os dados da Home
                // chegaram e os anéis terminaram de animar (600 ms), para não competir com a animação de entrada.
                // Teto de 2 s: se a leitura da RAM falhar, a pré-composição segue mesmo assim.
                withTimeoutOrNull(2_000) { snapshotFlow { uiState.ramDiagnostic != null }.first { it } }
                delay(700)
                for (tab in mainTabs) {
                    composedTabs = composedTabs + tab
                    delay(250)
                }
            }
            LaunchedEffect(current) {
                if (current in mainTabs) composedTabs = composedTabs + current
            }

            for (tab in AppScreen.entries) {
                if (tab !in composedTabs && tab != current) continue
                key(tab) {
                    // Aba oculta é medida mas só é posicionada quando atual: não desenha nem recebe toque.
                    // A troca de aba só invalida o posicionamento, sem remedir nem recompor.
                    val visibilityModifier = remember(tab) {
                        Modifier.layout { measurable, constraints ->
                            val placeable = measurable.measure(constraints)
                            layout(placeable.width, placeable.height) {
                                if (currentState.value == tab) placeable.place(0, 0)
                            }
                        }
                    }
                    Box(modifier = Modifier.fillMaxSize().then(visibilityModifier)) {
                        // Telas nativas portadas do Zayon: home e perfil.
                        if (tab == AppScreen.HOME) {
                            com.example.ui.zayon.ZayonHomeScreen(
                                uiState = uiState,
                                gameLibrary = gameLibrary,
                                gamesRefreshKey = gamesRefreshKey,
                                onGamesChanged = { gamesRefreshKey++ },
                                onNavigate = { viewModel.navigateTo(it) },
                                onOpenGameSpace = {
                                    val activity = hostActivity
                                    if (activity != null) {
                                        com.example.ui.zayon.gamespace.GameSpaceActivity.E(
                                            activity,
                                            gameLibrary.heroPackage()
                                                ?: gameLibrary.libraryPackages().lastOrNull()
                                        )
                                    } else {
                                        viewModel.navigateTo(AppScreen.FREE_FIRE)
                                    }
                                },
                                onRefreshCredits = { viewModel.refreshCredits() },
                                onContentViewReady = { homeBackdropView = it }
                            )
                        } else if (tab == AppScreen.PROFILE) {
                            com.example.ui.zayon.ZayonProfileScreen(
                                uiState = uiState,
                                pingAverage = pingState.stats.avgMs?.let { "%.1f".format(it) },
                                onNavigate = { viewModel.navigateTo(it) },
                                onRequestShizuku = { viewModel.requestShizukuPermission() },
                                onOpenChannel = { channel ->
                                    val url = when (channel) {
                                        "whatsapp" -> "https://www.whatsapp.com/channel/0029VbEF49DDDmFMzN9S0K1H"
                                        "tiktok" -> "https://www.tiktok.com/@yoonsoxit"
                                        else -> null
                                    }
                                    url?.let {
                                        context.startActivity(
                                            Intent(Intent.ACTION_VIEW, Uri.parse(it))
                                                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                                        )
                                    }
                                },
                                onContentViewReady = { profileBackdropView = it }
                            )
                        }
                    }
                }
            }
        }
        // Barra de navegação flutuante do Zayon, sobreposta às abas nativas (HOME/PROFILE).
        if (isNativeZayon) {
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .navigationBarsPadding()
                    .padding(bottom = 24.dp)
            ) {
                com.example.ui.zayon.ZayonNavBar(
                    currentScreen = current,
                    onNavigate = { viewModel.navigateTo(it) },
                    onOpenGameLab = {
                        context.startActivity(
                            Intent(context, com.example.ui.gamelab.TouchTestActivity::class.java)
                                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                        )
                    },
                    backdropSource = if (current == AppScreen.PROFILE) profileBackdropView else homeBackdropView
                )
            }
        }
    }
}
