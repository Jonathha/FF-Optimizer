package com.example.security

import android.content.Context
import android.content.pm.ApplicationInfo
import android.os.Debug
import java.io.File
import java.lang.reflect.Modifier

/**
 * Sinais de depuração e de hook no lado Java. Caminho independente do nativo: não compartilha
 * leitura de /proc nem código, então um bypass precisa tratar as duas camadas.
 */
object DebugDetector {
    fun isDebugging(context: Context): Boolean {
        val appIsDebuggable = context.applicationInfo.flags and
            ApplicationInfo.FLAG_DEBUGGABLE != 0

        return appIsDebuggable ||
            Debug.isDebuggerConnected() ||
            Debug.waitingForDebugger() ||
            tracerPid() > 0
    }

    /** TracerPid do processo lido pelo Java. 0 quando não há tracer ou o arquivo não pôde ser lido. */
    fun tracerPid(): Int = runCatching {
        File("/proc/self/status").useLines { lines ->
            lines.firstOrNull { it.startsWith("TracerPid:") }
                ?.substringAfter(':')?.trim()?.toIntOrNull()
        }
    }.getOrNull() ?: 0

    /**
     * Frida (Java.use) e Xposed substituem métodos Java convertendo-os em métodos nativos. Nenhuma das
     * classes de guarda tem método nativo próprio além dos JNI declarados (nativeX), então qualquer outro
     * método marcado como nativo indica hook. Heurística: hooks que não alteram o modificador não aparecem
     * aqui, e quem hookeia a própria reflexão também a engana.
     */
    fun hookStatus(): Boolean? = runCatching {
        val guarded = listOf(
            IntegrityGuard::class.java,
            DebugDetector::class.java,
            SignatureVerifier::class.java,
            NativeGuard::class.java
        )
        guarded.any { type ->
            type.declaredMethods.any { method ->
                Modifier.isNative(method.modifiers) && !method.name.startsWith("native")
            }
        }
    }.getOrNull()

    /** Compatibilidade com chamadas antigas: falha de inspeção continua sendo fail-closed. */
    fun hasHookedGuardMethods(): Boolean = hookStatus() ?: true
}
