package com.example.data.gfx

import android.content.Context
import com.example.data.database.TweakDao
import com.example.data.database.TweakHistoryEntity
import com.example.data.shizuku.ShizukuManager
import com.example.data.tweaks.ExecutionResult
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.Locale
import kotlin.math.roundToInt

/**
 * Controles de gráficos do GUARLY remoto, executados nativamente pelo FF Optimizer
 * via shell privilegiado (Shizuku). Nada aqui copia código do GUARLY: os comandos
 * são os comandos reais do Android (`wm`, `settings`, `setprop`) e cada ação
 * guarda o valor original para restaurar depois, no mesmo padrão dos tweaks.
 *
 * Limites honestos, verificados na investigação:
 * - Resolução é global (tela inteira), não por jogo: o GUARLY aplica por jogo
 *   com watchdog próprio, cujo comando exato vive no `libzycore.so` e não foi
 *   confirmado no código recuperado. Aqui a resolução muda na hora e volta com
 *   `restore_graphics` (ou ao escolher 100%).
 * - Limite de FPS é o teto da taxa de atualização da tela (`min/peak_refresh_rate`),
 *   o mesmo mecanismo do tweak de taxa de atualização. Não há override por jogo
 *   confirmado no código recuperado.
 * - MSAA usa `debug.egl.force_msaa` (citado no C++ reconstruído do GUARLY) e só
 *   vale para jogos abertos depois da mudança.
 * - Driver "game" usa a lista `updatable_driver_production_opt_in_apps` (a mesma
 *   que o GUARLY consulta). Não há comando verificado para o modo Vulkan, por
 *   isso só existem `default` e `game`.
 * - Saturação e modo de cor não têm executor verificado no código recuperado
 *   (o efeito vive no nativo) e não foram inventados: não existem aqui.
 */
data class GfxState(
    val resolutionPercent: Int? = null,
    val fpsLimit: Int? = null,
    val msaa: Boolean = false,
    val driver: String = "default"
)

class GfxExecutor(
    private val shizukuManager: ShizukuManager,
    private val tweakDao: TweakDao,
    context: Context
) {
    private val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

    companion object {
        private const val PREFS = "ff_gfx_state"
        private const val KEY_BACKUP_RESOLUTION = "backup_resolution"
        private const val KEY_CURRENT_RESOLUTION = "current_resolution"
        private const val KEY_BACKUP_FPS = "backup_fps"
        private const val KEY_CURRENT_FPS = "current_fps"
        private const val KEY_MSAA = "msaa"
        private const val KEY_DRIVER = "driver"
        private const val KEY_BACKUP_DRIVER = "backup_driver"
    }

    fun readState(): GfxState {
        val resolution = prefs.getInt(KEY_CURRENT_RESOLUTION, -1).takeIf { it > 0 }
        val fps = prefs.getInt(KEY_CURRENT_FPS, -1).takeIf { it >= 0 }
        return GfxState(
            resolutionPercent = resolution,
            fpsLimit = fps,
            msaa = prefs.getBoolean(KEY_MSAA, false),
            driver = prefs.getString(KEY_DRIVER, "default") ?: "default"
        )
    }

    suspend fun setResolution(percent: Int): ExecutionResult = withContext(Dispatchers.IO) {
        val timestamp = System.currentTimeMillis()
        if (percent !in 50..100) {
            return@withContext log("Resolução da tela", "Sistema", false, "Resolução inválida: $percent%.", timestamp)
        }
        if (percent == 100) {
            val res = shizukuManager.execute("wm size reset && wm density reset")
            if (res.isSuccess) prefs.edit().remove(KEY_CURRENT_RESOLUTION).apply()
            return@withContext log(
                "Resolução da tela", "Sistema", res.isSuccess,
                if (res.isSuccess) "Resolução original restaurada." else "Falha: ${res.stderr.ifBlank { res.stdout }}",
                timestamp
            )
        }
        val size = currentSize() ?: return@withContext log(
            "Resolução da tela", "Sistema", false,
            "Não foi possível ler o tamanho atual da tela.", timestamp
        )
        val (physicalW, physicalH, physicalDpi) = size
        if (!prefs.contains(KEY_BACKUP_RESOLUTION)) {
            prefs.edit().putString(KEY_BACKUP_RESOLUTION, "$physicalW" + "x$physicalH,$physicalDpi").apply()
        }
        val newW = (physicalW * percent / 100f).roundToInt().coerceAtLeast(1)
        val newH = (physicalH * percent / 100f).roundToInt().coerceAtLeast(1)
        val newDpi = (physicalDpi * percent / 100f).roundToInt().coerceAtLeast(1)
        val res = shizukuManager.execute("wm size ${newW}x$newH && wm density $newDpi")
        if (res.isSuccess) prefs.edit().putInt(KEY_CURRENT_RESOLUTION, percent).apply()
        log(
            "Resolução da tela", "Sistema", res.isSuccess,
            if (res.isSuccess) "Resolução ajustada para $percent% (${newW}x$newH)." else "Falha: ${res.stderr.ifBlank { res.stdout }}",
            timestamp
        )
    }

    suspend fun setFpsLimit(fps: Int): ExecutionResult = withContext(Dispatchers.IO) {
        val timestamp = System.currentTimeMillis()
        if (fps !in setOf(0, 30, 60, 90, 120)) {
            return@withContext log("Limite de FPS", "Sistema", false, "Limite de FPS inválido: $fps.", timestamp)
        }
        if (fps == 0) {
            val backup = prefs.getString(KEY_BACKUP_FPS, null)?.split(",")
            val peak = backup?.getOrNull(0)?.ifBlank { "null" } ?: "null"
            val min = backup?.getOrNull(1)?.ifBlank { "null" } ?: "null"
            val peakCmd = if (peak == "null") "settings delete system peak_refresh_rate" else "settings put system peak_refresh_rate $peak"
            val minCmd = if (min == "null") "settings delete system min_refresh_rate" else "settings put system min_refresh_rate $min"
            val res = shizukuManager.execute("$peakCmd && $minCmd")
            if (res.isSuccess) prefs.edit().remove(KEY_CURRENT_FPS).apply()
            return@withContext log(
                "Limite de FPS", "Sistema", res.isSuccess,
                if (res.isSuccess) "Limite de FPS removido (taxa original restaurada)." else "Falha: ${res.stderr.ifBlank { res.stdout }}",
                timestamp
            )
        }
        val origPeak = shizukuManager.execute("settings get system peak_refresh_rate").stdout.trim()
        val origMin = shizukuManager.execute("settings get system min_refresh_rate").stdout.trim()
        if (!prefs.contains(KEY_BACKUP_FPS)) {
            prefs.edit().putString(KEY_BACKUP_FPS, "$origPeak,$origMin").apply()
        }
        val rate = String.format(Locale.US, "%.1f", fps.toFloat())
        val res = shizukuManager.execute(
            "settings put system min_refresh_rate $rate && settings put system peak_refresh_rate $rate"
        )
        if (res.isSuccess) prefs.edit().putInt(KEY_CURRENT_FPS, fps).apply()
        log(
            "Limite de FPS", "Sistema", res.isSuccess,
            if (res.isSuccess) "Taxa de atualização limitada a $fps FPS." else "Falha: ${res.stderr.ifBlank { res.stdout }}",
            timestamp
        )
    }

    suspend fun setMsaa(enabled: Boolean): ExecutionResult = withContext(Dispatchers.IO) {
        val timestamp = System.currentTimeMillis()
        val res = shizukuManager.execute("setprop debug.egl.force_msaa ${if (enabled) "true" else "false"}")
        if (res.isSuccess) prefs.edit().putBoolean(KEY_MSAA, enabled).apply()
        log(
            "Anti-aliasing (MSAA)", "Sistema", res.isSuccess,
            if (res.isSuccess) {
                if (enabled) "MSAA ativado. Feche e abra o jogo para valer." else "MSAA desativado."
            } else {
                "Falha: ${res.stderr.ifBlank { res.stdout }}"
            },
            timestamp
        )
    }

    suspend fun setDriver(mode: String, targetPackage: String?): ExecutionResult = withContext(Dispatchers.IO) {
        val timestamp = System.currentTimeMillis()
        if (mode !in setOf("default", "game")) {
            return@withContext log("Driver de gráficos", "Sistema", false, "Driver inválido: $mode.", timestamp)
        }
        if (targetPackage.isNullOrBlank()) {
            return@withContext log(
                "Driver de gráficos", "Nenhum", false,
                "Selecione um jogo antes de trocar o driver.", timestamp
            )
        }
        val current = shizukuManager.execute("settings get global updatable_driver_production_opt_in_apps").stdout.trim()
        val list = current.split(",").map { it.trim() }.filter { it.isNotEmpty() && it != "null" }.toMutableList()
        if (!prefs.contains(KEY_BACKUP_DRIVER)) {
            prefs.edit().putString(KEY_BACKUP_DRIVER, current).apply()
        }
        val updated = if (mode == "game") {
            if (targetPackage !in list) list.add(targetPackage)
            list
        } else {
            list.filter { it != targetPackage }
        }
        val cmd = if (updated.isEmpty()) {
            "settings delete global updatable_driver_production_opt_in_apps"
        } else {
            "settings put global updatable_driver_production_opt_in_apps ${updated.joinToString(",")}"
        }
        val res = shizukuManager.execute(cmd)
        if (res.isSuccess) prefs.edit().putString(KEY_DRIVER, mode).apply()
        log(
            "Driver de gráficos", targetPackage, res.isSuccess,
            if (res.isSuccess) {
                if (mode == "game") "Game Driver ativado para o jogo. Vale a partir da próxima abertura." else "Driver padrão restaurado para o jogo."
            } else {
                "Falha: ${res.stderr.ifBlank { res.stdout }}"
            },
            timestamp
        )
    }

    suspend fun restoreGraphics(targetPackage: String?): ExecutionResult = withContext(Dispatchers.IO) {
        val timestamp = System.currentTimeMillis()
        val failures = ArrayList<String>()
        if (prefs.contains(KEY_CURRENT_RESOLUTION)) {
            val res = shizukuManager.execute("wm size reset && wm density reset")
            if (res.isSuccess) prefs.edit().remove(KEY_CURRENT_RESOLUTION).apply()
            else failures.add("resolução")
        }
        if (prefs.contains(KEY_CURRENT_FPS)) {
            val backup = prefs.getString(KEY_BACKUP_FPS, null)?.split(",")
            val peak = backup?.getOrNull(0)?.ifBlank { "null" } ?: "null"
            val min = backup?.getOrNull(1)?.ifBlank { "null" } ?: "null"
            val peakCmd = if (peak == "null") "settings delete system peak_refresh_rate" else "settings put system peak_refresh_rate $peak"
            val minCmd = if (min == "null") "settings delete system min_refresh_rate" else "settings put system min_refresh_rate $min"
            val res = shizukuManager.execute("$peakCmd && $minCmd")
            if (res.isSuccess) prefs.edit().remove(KEY_CURRENT_FPS).apply()
            else failures.add("FPS")
        }
        if (prefs.getBoolean(KEY_MSAA, false)) {
            val res = shizukuManager.execute("setprop debug.egl.force_msaa false")
            if (res.isSuccess) prefs.edit().putBoolean(KEY_MSAA, false).apply()
            else failures.add("MSAA")
        }
        if ((prefs.getString(KEY_DRIVER, "default") ?: "default") == "game" && !targetPackage.isNullOrBlank()) {
            val result = setDriver("default", targetPackage)
            if (!result.isSuccess) failures.add("driver")
        }
        val success = failures.isEmpty()
        log(
            "Restaurar gráficos", targetPackage ?: "Sistema", success,
            if (success) "Gráficos restaurados para o padrão." else "Falha ao restaurar: ${failures.joinToString(", ")}.",
            timestamp
        )
    }

    /** Tamanho físico atual (largura, altura, dpi) ou null se não der para ler. */
    private fun currentSize(): Triple<Int, Int, Int>? {
        val sizeOut = shizukuManager.execute("wm size").stdout
        val densityOut = shizukuManager.execute("wm density").stdout
        val physical = Regex("Physical size: (\\d+)x(\\d+)").find(sizeOut)
            ?: return null
        val physicalDpi = Regex("Physical density: (\\d+)").find(densityOut)
            ?.groupValues?.getOrNull(1)?.toIntOrNull() ?: return null
        return Triple(physical.groupValues[1].toInt(), physical.groupValues[2].toInt(), physicalDpi)
    }

    private suspend fun log(
        actionName: String,
        target: String,
        isSuccess: Boolean,
        message: String,
        timestamp: Long
    ): ExecutionResult {
        tweakDao.insertHistory(
            TweakHistoryEntity(
                timestamp = timestamp,
                actionName = actionName,
                target = target,
                status = if (isSuccess) "SUCESSO" else "FALHA",
                outputMessage = message,
                isRestore = false
            )
        )
        return ExecutionResult(actionName, isSuccess, message)
    }
}
