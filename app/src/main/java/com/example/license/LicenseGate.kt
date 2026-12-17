package com.example.license

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.VpnKey
import androidx.compose.material.icons.rounded.WifiOff
import androidx.compose.material3.Icon
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

private enum class GatePhase { Checking, Activating, Offline, Form }

private fun isOnline(context: Context): Boolean {
    val cm = context.getSystemService(ConnectivityManager::class.java) ?: return true
    val caps = cm.getNetworkCapabilities(cm.activeNetwork ?: return false) ?: return false
    return caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
}

/** Etapas concluídas da verificação (índice da etapa em andamento) a partir dos marcos reais de activate(). */
private fun verifyStepFor(progress: Int): Int = when {
    progress < 8 -> 0   // conferindo a assinatura do servidor
    progress < 45 -> 1  // identidade do dispositivo (chave, desafio, prova)
    progress < 54 -> 2  // atestação e integridade do aplicativo
    progress < 72 -> 3  // validação da licença no servidor
    else -> 4           // autorização assinada
}

@Composable
fun LicenseGate(content: @Composable () -> Unit) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val keyboard = LocalSoftwareKeyboardController.current
    var authorized by remember { mutableStateOf(false) }
    var checking by remember { mutableStateOf(true) }
    var activating by remember { mutableStateOf(false) }
    var offline by remember { mutableStateOf(false) }
    var retrying by remember { mutableStateOf(false) }
    var lookingUp by remember { mutableStateOf(false) }
    var restoring by remember { mutableStateOf(false) }
    var verifyStep by remember { mutableStateOf(0) }
    var retryRequests by remember { mutableStateOf(0) }
    var licenseKey by rememberSaveable { mutableStateOf("") }
    var message by remember { mutableStateOf("") }
    var progress by remember { mutableStateOf(0) }
    var progressMessage by remember { mutableStateOf("Preparando ativação segura") }
    val animatedProgress by animateIntAsState(
        targetValue = progress,
        animationSpec = tween(450, easing = LinearOutSlowInEasing),
        label = "activation-progress"
    )

    fun activate() {
        if (activating || lookingUp || licenseKey.isBlank()) return
        keyboard?.hide()
        if (!isOnline(context)) {
            message = ""
            offline = true
            return
        }
        message = ""
        // A mesma KEY consultada é a que segue para a verificação completa, mesmo que o campo mude.
        val enteredKey = licenseKey.trim()
        lookingUp = true
        scope.launch {
            try {
                // Consulta inicial: só informa se a KEY existe. Não autoriza nada; a verificação completa
                // (e a revalidação da KEY no Worker) continua obrigatória.
                val lookup = try {
                    withContext(Dispatchers.IO) { LicenseClient.keyExists(enteredKey) }
                } finally {
                    lookingUp = false
                }
                when (lookup.status) {
                    LicenseClient.KeyLookup.Status.Exists -> Unit
                    // Só uma KEY existente segue para a verificação completa; timeout, erro do servidor
                    // e resposta inesperada (Unavailable) param aqui com a própria mensagem.
                    LicenseClient.KeyLookup.Status.NotFound,
                    LicenseClient.KeyLookup.Status.Failed,
                    LicenseClient.KeyLookup.Status.Unavailable -> {
                        message = lookup.message.ifBlank { "Não foi possível consultar a chave agora. Tente novamente." }
                        return@launch
                    }
                    LicenseClient.KeyLookup.Status.Offline -> {
                        message = ""
                        offline = true
                        return@launch
                    }
                }
                activating = true
                verifyStep = 0
                progress = 4
                progressMessage = "Preparando ativação segura"
                val result = withContext(Dispatchers.IO) {
                    LicenseClient.activate(context, enteredKey) { value, stage ->
                        progress = maxOf(progress, value.coerceIn(0, 100))
                        progressMessage = stage
                        verifyStep = maxOf(verifyStep, verifyStepFor(value))
                    }
                }
                if (result.success) {
                    progress = maxOf(progress, 92)
                    progressMessage = "Verificando a integridade da instalação"
                    verifyStep = maxOf(verifyStep, 5)
                    val update = withContext(Dispatchers.IO) {
                        AppUpdateClient.checkLocalAccess(context)
                    }
                    if (update.allowed) {
                        progress = 100
                        progressMessage = "Tudo pronto"
                        verifyStep = RustKeyUi.STEP_COUNT
                        delay(350)
                        authorized = true
                        message = ""
                    } else {
                        message = update.message
                    }
                } else if (result.offline) {
                    message = ""
                    offline = true
                } else {
                    message = result.message
                }
            } finally {
                activating = false
            }
        }
    }

    suspend fun validateSaved() {
        val savedKey = withContext(Dispatchers.IO) { LicenseStorage.readLicenseKey(context) }
        if (savedKey == null) {
            authorized = false
            offline = false
            return
        }
        if (!isOnline(context)) {
            authorized = false
            offline = true
            return
        }
        restoring = true
        verifyStep = 0
        try {
            val restoreResult = withContext(Dispatchers.IO) {
                LicenseClient.restoreResult(context) { value, _ ->
                    verifyStep = maxOf(verifyStep, verifyStepFor(value))
                }
            }
            if (restoreResult.success) {
                verifyStep = maxOf(verifyStep, 5)
                val update = withContext(Dispatchers.IO) { AppUpdateClient.checkLocalAccess(context) }
                if (update.allowed) {
                    verifyStep = RustKeyUi.STEP_COUNT
                    delay(350)
                }
                offline = false
                authorized = update.allowed
                message = if (update.allowed) "" else update.message
            } else if (restoreResult.offline) {
                authorized = false
                offline = true
            } else {
                authorized = false
                offline = false
                licenseKey = savedKey
                message = restoreResult.message
            }
        } finally {
            restoring = false
        }
    }

    LaunchedEffect(Unit) {
        // Nada é liberado por um grant salvo localmente: sem o Worker confirmar a KEY e a integridade
        // do APK (validateSaved), as interfaces permanecem bloqueadas na tela de KEY.
        validateSaved()
        checking = false
    }

    LaunchedEffect(Unit) {
        snapshotFlow { retryRequests }.collect { requests ->
            if (requests == 0 || !offline || retrying) return@collect
            retrying = true
            try {
                delay(500)
                val hasSavedKey = withContext(Dispatchers.IO) { LicenseStorage.readLicenseKey(context) } != null
                if (hasSavedKey) {
                    validateSaved()
                } else if (isOnline(context)) {
                    offline = false
                    if (licenseKey.isNotBlank()) activate()
                }
            } finally {
                retrying = false
            }
        }
    }

    LaunchedEffect(offline) {
        var wait = 1500L
        while (offline) {
            delay(wait)
            if (offline && !retrying && isOnline(context)) {
                retryRequests++
                wait = 6000L
            } else {
                wait = 1500L
            }
        }
    }

    LaunchedEffect(authorized) {
        if (authorized) {
            while (true) {
                delay(5 * 60 * 1000L)
                val stillValid = withContext(Dispatchers.IO) {
                    if (!com.example.security.IntegrityGuard.isTrusted(context)) {
                        LicenseClient.ActivationResult(false, "")
                    } else {
                        LicenseClient.refreshResult(context)
                    }
                }
                if (!stillValid.success) {
                    authorized = false
                    if (stillValid.offline) {
                        offline = true
                    } else {
                        message = "A licença ou a integridade da instalação não pôde ser confirmada. Faça a validação novamente."
                    }
                    break
                }
                val update = withContext(Dispatchers.IO) { AppUpdateClient.checkLocalAccess(context) }
                if (!update.allowed) {
                    authorized = false
                    message = update.message
                    break
                }
            }
        }
    }

    // Reavaliação local durante toda a sessão, com intervalo imprevisível (15–45 s): não deixa uma janela
    // fixa para instrumentar entre as checagens. Falhou: a interface é desmontada e uma nova validação com
    // o Worker passa a ser obrigatória. O refresh de licença a cada 5 min continua no efeito acima.
    LaunchedEffect(authorized) {
        if (!authorized) return@LaunchedEffect
        while (true) {
            delay(15_000L + kotlin.random.Random.nextLong(30_000L))
            val trusted = withContext(Dispatchers.Default) {
                com.example.security.IntegrityGuard.isTrusted(context)
            }
            if (!trusted) {
                authorized = false
                message = "A integridade da instalação não pôde ser confirmada. Faça a validação novamente."
                break
            }
        }
    }

    if (authorized) {
        content()
        return
    }

    if (RustKeyUi.available && !offline) {
        val colors = MaterialTheme.colorScheme
        val themeColors = intArrayOf(
            colors.background.toArgb(),
            colors.onBackground.toArgb(),
            colors.onSurfaceVariant.toArgb(),
            colors.primary.toArgb(),
            colors.onPrimary.toArgb(),
            colors.error.toArgb(),
            colors.outline.toArgb(),
            colors.surfaceVariant.toArgb()
        )
        val rustScene = when {
            activating || restoring -> RustKeyUi.SCENE_VERIFY
            checking -> RustKeyUi.SCENE_BOOT
            else -> RustKeyUi.SCENE_KEY
        }
        Box(Modifier.fillMaxSize().background(colors.background)) {
            AndroidView(
                factory = { ctx -> RustKeyView(ctx) },
                modifier = Modifier.fillMaxSize().imePadding(),
                update = { view ->
                    view.onKeyChanged = { value ->
                        licenseKey = value.uppercase().take(100)
                        if (message.isNotEmpty()) message = ""
                    }
                    view.onSubmit = { activate() }
                    view.bind(rustScene, verifyStep, lookingUp, message, themeColors, licenseKey)
                }
            )
        }
        return
    }

    val phase = when {
        offline -> GatePhase.Offline
        checking -> GatePhase.Checking
        activating -> GatePhase.Activating
        else -> GatePhase.Form
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background,
        contentColor = MaterialTheme.colorScheme.onBackground
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .imePadding()
                .padding(horizontal = 28.dp, vertical = 24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Crossfade(
                targetState = phase,
                animationSpec = tween(280),
                label = "license-gate-phase"
            ) { current ->
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    if (current == GatePhase.Offline) {
                        OfflineNotice(retrying = retrying, onRetry = { retryRequests++ })
                    } else {
                        Text(
                            text = "Ativação",
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onBackground,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(Modifier.height(10.dp))
                        Text(
                            text = if (current == GatePhase.Checking) "Verificando licença e atualizações..." else
                                "Informe sua chave de licença para liberar o aplicativo.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                        Spacer(Modifier.height(22.dp))
                        when (current) {
                            GatePhase.Checking -> CircularProgressIndicator()
                            GatePhase.Activating -> {
                                CircularProgressIndicator(
                                    progress = animatedProgress / 100f,
                                    modifier = Modifier.padding(4.dp),
                                    strokeWidth = 4.dp
                                )
                                Spacer(Modifier.height(14.dp))
                                Text(
                                    text = "$animatedProgress%",
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Spacer(Modifier.height(6.dp))
                                Text(
                                    text = progressMessage,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    textAlign = TextAlign.Center
                                )
                                Spacer(Modifier.height(6.dp))
                                Text(
                                    text = "Não feche o aplicativo durante a validação.",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            else -> {
                                OutlinedTextField(
                                    value = licenseKey,
                                    onValueChange = {
                                        licenseKey = it.uppercase().take(100)
                                        if (message.isNotEmpty()) message = ""
                                    },
                                    modifier = Modifier.fillMaxWidth(),
                                    label = { Text("Chave de licença") },
                                    leadingIcon = { Icon(Icons.Rounded.VpnKey, contentDescription = null) },
                                    singleLine = true,
                                    readOnly = lookingUp,
                                    isError = message.isNotBlank(),
                                    shape = RoundedCornerShape(14.dp),
                                    keyboardOptions = KeyboardOptions(
                                        capitalization = KeyboardCapitalization.Characters,
                                        imeAction = ImeAction.Done
                                    ),
                                    keyboardActions = KeyboardActions(onDone = { activate() })
                                )
                                Spacer(Modifier.height(12.dp))
                                Button(
                                    onClick = { activate() },
                                    enabled = licenseKey.isNotBlank() && !lookingUp,
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(52.dp)
                                ) {
                                    if (lookingUp) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                                        ) {
                                            CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                                            Text("Consultando chave…", fontWeight = FontWeight.SemiBold)
                                        }
                                    } else {
                                        Text("Ativar licença", fontWeight = FontWeight.SemiBold)
                                    }
                                }
                            }
                        }
                        AnimatedVisibility(
                            visible = message.isNotBlank() && current != GatePhase.Checking,
                            enter = fadeIn(tween(220)) + expandVertically(tween(220)),
                            exit = fadeOut(tween(160)) + shrinkVertically(tween(160))
                        ) {
                            Column {
                                Spacer(Modifier.height(14.dp))
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = MaterialTheme.colorScheme.error.copy(alpha = 0.10f)
                                ) {
                                    Text(
                                        text = message,
                                        color = MaterialTheme.colorScheme.error,
                                        style = MaterialTheme.typography.bodyMedium,
                                        textAlign = TextAlign.Center,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = 14.dp, vertical = 10.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun OfflineNotice(retrying: Boolean, onRetry: () -> Unit) {
    val primary = MaterialTheme.colorScheme.primary
    val pulse = rememberInfiniteTransition(label = "offline-pulse")
    val ringScale by pulse.animateFloat(
        initialValue = 0.8f,
        targetValue = 1.55f,
        animationSpec = infiniteRepeatable(tween(2000, easing = LinearOutSlowInEasing), RepeatMode.Restart),
        label = "offline-ring-scale"
    )
    val ringAlpha by pulse.animateFloat(
        initialValue = 0.38f,
        targetValue = 0f,
        animationSpec = infiniteRepeatable(tween(2000, easing = LinearOutSlowInEasing), RepeatMode.Restart),
        label = "offline-ring-alpha"
    )
    val waitingAlpha by pulse.animateFloat(
        initialValue = 0.45f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(900), RepeatMode.Reverse),
        label = "offline-waiting-alpha"
    )

    Box(contentAlignment = Alignment.Center, modifier = Modifier.size(132.dp)) {
        Box(
            modifier = Modifier
                .size(88.dp)
                .scale(ringScale)
                .alpha(ringAlpha)
                .background(primary, CircleShape)
        )
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(88.dp)
                .background(MaterialTheme.colorScheme.primaryContainer, CircleShape)
        ) {
            Icon(
                imageVector = Icons.Rounded.WifiOff,
                contentDescription = null,
                tint = primary,
                modifier = Modifier.size(40.dp)
            )
        }
    }
    Spacer(Modifier.height(20.dp))
    Text(
        text = "Sem conexão",
        style = MaterialTheme.typography.headlineSmall,
        color = MaterialTheme.colorScheme.onBackground,
        fontWeight = FontWeight.SemiBold
    )
    Spacer(Modifier.height(8.dp))
    Text(
        text = "Conecte-se ao Wi‑Fi ou aos dados móveis para validar sua licença e abrir o app.",
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        textAlign = TextAlign.Center
    )
    Spacer(Modifier.height(14.dp))
    Text(
        text = if (retrying) "Verificando conexão..." else "Continuo sozinho assim que a rede voltar",
        style = MaterialTheme.typography.labelMedium,
        color = MaterialTheme.colorScheme.secondary,
        modifier = Modifier.alpha(if (retrying) 1f else waitingAlpha)
    )
    Spacer(Modifier.height(22.dp))
    Button(
        onClick = onRetry,
        enabled = !retrying,
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier
            .fillMaxWidth()
            .height(52.dp)
    ) {
        if (retrying) {
            CircularProgressIndicator(
                modifier = Modifier.size(20.dp),
                strokeWidth = 2.dp,
                color = MaterialTheme.colorScheme.onPrimary
            )
        } else {
            Text("Tentar novamente", fontWeight = FontWeight.SemiBold)
        }
    }
}
