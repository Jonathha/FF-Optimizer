package com.example.data.logs

import android.content.Context
import com.example.data.freefire.FreeFireDetector
import com.example.data.shizuku.ShizukuManager
import com.example.data.shizuku.ShizukuStatus

enum class ActiveState { FOREGROUND, RUNNING }
enum class ActiveSource { SHIZUKU, NONE }

data class ActiveApp(
    val packageName: String,
    val label: String,
    val state: ActiveState,
    val activeForMs: Long?,
    val memoryKb: Long?,
    val processCount: Int
)

data class ActiveAppsSnapshot(
    val apps: List<ActiveApp> = emptyList(),
    val source: ActiveSource = ActiveSource.NONE
)

/**
 * Monitora exclusivamente os pacotes alvo do Free Fire e o app em primeiro plano via Shizuku.
 * Não consulta lista de aplicativos instalados nem utiliza PACKAGE_USAGE_STATS.
 */
class ActiveAppsCollector(
    private val appContext: Context,
    private val shizuku: ShizukuManager
) {
    data class ForegroundResult(val canDetect: Boolean, val packageName: String?)
    data class KillResult(val stopped: Boolean, val message: String)

    fun collect(): ActiveAppsSnapshot {
        val shizukuReady = shizuku.queryCurrentStatus() == ShizukuStatus.CONNECTED
        if (shizukuReady) {
            collectViaShizuku()?.let { return ActiveAppsSnapshot(it, ActiveSource.SHIZUKU) }
        }
        return ActiveAppsSnapshot(emptyList(), ActiveSource.NONE)
    }

    /** App em primeiro plano agora (usado pelo painel flutuante via Shizuku). */
    fun foreground(): ForegroundResult {
        if (shizuku.queryCurrentStatus() == ShizukuStatus.CONNECTED) {
            val res = shizuku.execute(
                "dumpsys activity activities | grep -E 'topResumedActivity|ResumedActivity' | head -4",
                FOREGROUND_CMD_TIMEOUT_MS
            )
            parseTopResumedPackage(res.stdout)?.let { return ForegroundResult(true, it) }
        }
        return ForegroundResult(false, null)
    }

    /**
     * Encerra um pacote via `am force-stop`. Antes só os pacotes do Free Fire;
     * agora qualquer app de terceiros, porque a página de Desempenho do GUARLY
     * remoto encerra apps pesados. O próprio app, o Shizuku e apps de sistema
     * continuam protegidos. A coleta de apps ativos (`collect`) não muda:
     * continua monitorando só os pacotes do Free Fire.
     */
    fun kill(packageName: String): KillResult {
        if (!PACKAGE_REGEX.matches(packageName)) {
            return KillResult(false, "Nome de pacote inválido.")
        }
        if (packageName == appContext.packageName || packageName == SHIZUKU_PKG) {
            return KillResult(false, "Este app não pode ser encerrado por aqui.")
        }
        if (isSystemPackage(packageName)) {
            return KillResult(false, "Apps do sistema não podem ser encerrados por aqui.")
        }
        if (shizuku.queryCurrentStatus() != ShizukuStatus.CONNECTED) {
            return KillResult(false, "Encerrar o app exige o Shizuku conectado e autorizado.")
        }
        val cmd = shizuku.execute("am force-stop $packageName")
        if (!cmd.isSuccess) {
            val reason = cmd.stderr.ifBlank { cmd.stdout }.ifBlank { "código ${cmd.exitCode}" }
            return KillResult(false, "O sistema recusou o comando: $reason")
        }
        Thread.sleep(700)
        val still = isPackageRunning(packageName)
        return when (still) {
            false -> KillResult(true, "App encerrado.")
            true -> KillResult(false, "O comando foi aceito, mas o processo voltou a executar.")
            null -> KillResult(false, "Comando enviado, mas não foi possível confirmar o resultado.")
        }
    }

    private fun isSystemPackage(packageName: String): Boolean {
        return try {
            val info = appContext.packageManager.getApplicationInfo(packageName, 0)
            (info.flags and android.content.pm.ApplicationInfo.FLAG_SYSTEM) != 0
        } catch (_: Exception) {
            true // Pacote desconhecido: não arrisca encerrar.
        }
    }

    private fun isPackageRunning(packageName: String): Boolean? {
        val res = shizuku.execute("ps -A -o NAME")
        if (res.stdout.isBlank()) return null
        return res.stdout.lineSequence()
            .map { it.trim().substringBefore(':') }
            .any { it == packageName }
    }

    private data class Proc(var rssKb: Long, var uptimeMs: Long, var count: Int)

    private fun collectViaShizuku(): List<ActiveApp>? {
        val res = shizuku.execute(
            "ps -A -o PID,RSS,ETIME,NAME; echo $TOP_MARK; " +
                "dumpsys activity activities | grep -E 'topResumedActivity|mResumedActivity|ResumedActivity' | head -4"
        )
        if (res.stdout.isBlank()) return null
        val markAt = res.stdout.indexOf(TOP_MARK)
        val psPart = if (markAt >= 0) res.stdout.substring(0, markAt) else res.stdout
        val topPart = if (markAt >= 0) res.stdout.substring(markAt + TOP_MARK.length) else ""
        val top = parseTopResumedPackage(topPart)
        val procs = parseTargetProcesses(psPart)
        return procs.asSequence()
            .map { (pkg, p) ->
                ActiveApp(
                    packageName = pkg,
                    label = TARGET_PACKAGES[pkg] ?: pkg,
                    state = if (pkg == top) ActiveState.FOREGROUND else ActiveState.RUNNING,
                    activeForMs = p.uptimeMs.takeIf { it > 0 },
                    memoryKb = p.rssKb.takeIf { it > 0 },
                    processCount = p.count
                )
            }
            .sortedWith(
                compareBy<ActiveApp> { it.state != ActiveState.FOREGROUND }
                    .thenByDescending { it.memoryKb ?: 0L }
            )
            .toList()
    }

    companion object {
        private const val SHIZUKU_PKG = "moe.shizuku.privileged.api"
        private const val TOP_MARK = "__TOP__"
        private const val FOREGROUND_CMD_TIMEOUT_MS = 5_000L
        private val WHITESPACE = Regex("\\s+")
        private val PACKAGE_REGEX = Regex("^[A-Za-z][A-Za-z0-9_]*(\\.[A-Za-z0-9_]+)+$")
        private val TOP_REGEX = Regex("\\bu\\d+\\s+([A-Za-z0-9_.]+)/")

        internal val TARGET_PACKAGES = mapOf(
            FreeFireDetector.PKG_FREE_FIRE_STANDARD to "Free Fire",
            FreeFireDetector.PKG_FREE_FIRE_MAX to "Free Fire MAX"
        )

        internal fun parseTopResumedPackage(output: String): String? =
            TOP_REGEX.find(output)?.groupValues?.get(1)

        private fun parseTargetProcesses(psOutput: String): Map<String, Proc> {
            val map = HashMap<String, Proc>()
            for (line in psOutput.lineSequence()) {
                val parts = line.trim().split(WHITESPACE)
                if (parts.size < 4 || parts[0].toLongOrNull() == null) continue
                val pkg = parts[3].substringBefore(':')
                if (pkg !in TARGET_PACKAGES) continue
                val rss = parts[1].toLongOrNull() ?: 0L
                val up = parseElapsed(parts[2])
                val proc = map.getOrPut(pkg) { Proc(0, 0, 0) }
                proc.rssKb += rss
                proc.count += 1
                if (up > proc.uptimeMs) proc.uptimeMs = up
            }
            return map
        }

        /** ETIME do ps: [[DD-]HH:]MM:SS. */
        internal fun parseElapsed(raw: String): Long {
            var days = 0L
            var rest = raw
            if (rest.contains('-')) {
                days = rest.substringBefore('-').toLongOrNull() ?: 0L
                rest = rest.substringAfter('-')
            }
            val nums = rest.split(':').map { it.toLongOrNull() ?: 0L }
            val secs = when (nums.size) {
                3 -> nums[0] * 3600 + nums[1] * 60 + nums[2]
                2 -> nums[0] * 60 + nums[1]
                else -> nums.firstOrNull() ?: 0L
            }
            return (days * 86400 + secs) * 1000
        }
    }
}
