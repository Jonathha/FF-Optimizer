package com.example.ui.viewmodel

import android.app.Application
import com.example.license.CreditsClient
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/** Fluxo do botão "Otimizar" da Home. */
abstract class MainOptimizeBase(application: Application) : MainOptimizeFinishBase(application) {
    fun optimizeNow() {
        if (_uiState.value.isOptimizing) return
        viewModelScope.launch {
            markOptimizeStart()
            try {
                if (!ensureShizukuConnected()) return@launch
                val targetPkg = _uiState.value.selectedPackage
                val context = getApplication<Application>().applicationContext
                val credit = withContext(Dispatchers.IO) {
                    CreditsClient.consume(context, CreditsClient.ACTION_OPTIMIZE, targetPkg)
                }
                applyCreditResult(credit)
                if (!credit.ok) {
                    _uiState.update {
                        it.copy(
                            isOptimizing = false,
                            currentProgressText = null,
                            lastOptimizationSummary = credit.message,
                            lastOptimizationOk = false
                        )
                    }
                    return@launch
                }
                // Lista montada agora com o pacote escolhido: a copiada em `tweaks` pode estar defasada.
                val (successes, errors) = applySupportedTweaks(targetPkg)
                finishOptimization(successes, errors)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                failOptimization(e)
            } finally {
                // Garante que o botão nunca fique preso em "Otimizando…".
                if (_uiState.value.isOptimizing) {
                    _uiState.update { it.copy(isOptimizing = false, currentProgressText = null) }
                }
            }
        }
    }
}
