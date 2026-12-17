package com.example.ui.viewmodel

import android.app.Application
import com.example.data.tweaks.TweakCatalog
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.sync.withLock

/** Execução dos ajustes durante a otimização. */
abstract class MainOptimizeRunBase(application: Application) : MainOptimizeStartBase(application) {

    private suspend fun applyForOptimize(tweakId: String, targetPkg: String?): Boolean {
        val result = try {
            val maxHz = if (tweakId == TweakCatalog.ID_REFRESH_RATE) maxDisplayRefreshRate() else null
            tweakMutex.withLock { tweakExecutor.applyTweak(tweakId, targetPkg, maxHz) }
        } catch (e: CancellationException) {
            throw e
        } catch (_: Exception) {
            null
        }
        return result?.isSuccess == true
    }

    /** Aplica os ajustes suportados e devolve (sucessos, falhas). */
    protected suspend fun applySupportedTweaks(targetPkg: String?): Pair<Int, Int> {
        val supportedTweaks = TweakCatalog.getAvailableTweaks(targetPkg, true).filter { it.isSupported }
        var successes = 0
        var errors = 0
        val total = supportedTweaks.size
        _uiState.update { it.copy(optimizeTotal = total) }

        for ((index, tweak) in supportedTweaks.withIndex()) {
            _uiState.update {
                it.copy(
                    currentProgressText = "Aplicando: ${tweak.title}…",
                    optimizeStep = index + 1,
                    optimizeProgress = index / total.toFloat()
                )
            }
            if (applyForOptimize(tweak.id, targetPkg)) successes++ else errors++
            _uiState.update { it.copy(optimizeProgress = (index + 1) / total.toFloat()) }
            // Respiro entre ajustes para o sistema não engasgar com comandos em sequência.
            delay(100)
        }
        return Pair(successes, errors)
    }
}
