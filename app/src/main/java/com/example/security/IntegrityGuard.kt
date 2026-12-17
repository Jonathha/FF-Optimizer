package com.example.security

import android.content.Context
import com.example.BuildConfig

/**
 * Validação em camadas executada antes de inicializar a interface e reavaliada durante a sessão.
 * Debug builds continuam disponíveis para desenvolvimento.
 *
 * O resultado local nunca autoriza nada sozinho: o Worker confere atestação de hardware, certificado e
 * SHA-256 do APK. Esta classe impede o uso local quando algo está errado e entrega evidências ao Worker.
 */
object IntegrityGuard {
    /** Resumo que segue (cifrado) no relatório ao Worker. */
    class Evidence(val trusted: Boolean, val nativeFlags: Int, val hooked: Boolean)

    @Volatile
    private var compromised = false

    fun isTrusted(context: Context): Boolean =
        runCatching { evaluate(context).trusted }.getOrDefault(false)

    fun evaluate(context: Context): Evidence {
        if (BuildConfig.DEBUG) return Evidence(true, 0, false)

        val signatureValid = SignatureVerifier.isValid(context)
        val debugging = DebugDetector.isDebugging(context)
        val hookStatus = DebugDetector.hookStatus()
        val hooked = hookStatus == true
        val hookUnavailable = hookStatus == null
        val environmentFlags = VirtualizationDetector.flags(context)
        val environmentUnavailable =
            environmentFlags and VirtualizationDetector.FLAG_CHECK_UNAVAILABLE != 0
        // Artefato de root não trava o app localmente: o bit segue no relatório e o Worker decide por KEY
        // (permissão do admin). Os demais indícios de ambiente continuam bloqueando.
        val environmentViolation = environmentFlags and
            (VirtualizationDetector.FLAG_CHECK_UNAVAILABLE or VirtualizationDetector.ROOT_ARTIFACT).inv() != 0

        // A camada nativa repete a decisão de integridade e verifica sinais de instrumentação.
        // Falha fechada se a biblioteca não puder ser carregada.
        val native = NativeGuard.evaluate(signatureValid)

        // Só evidências conclusivas ficam travadas durante o processo.
        // Falhas de inspeção continuam bloqueando a autorização, mas permitem nova tentativa.
        if (hooked || native.forged) compromised = true

        val checksAvailable = !hookUnavailable && !environmentUnavailable
        val trusted = signatureValid && !debugging && !compromised && !hooked &&
            !environmentViolation && checksAvailable && native.trusted
        val nativeFlags = if (native.flags == NativeGuard.FLAG_UNAVAILABLE) 1 shl 15 else native.flags
        val unavailableFlag = if (hookUnavailable) VirtualizationDetector.FLAG_CHECK_UNAVAILABLE else 0
        return Evidence(
            trusted,
            nativeFlags or environmentFlags or unavailableFlag,
            hooked || compromised
        )
    }
}
