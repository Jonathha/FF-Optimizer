package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.viewModelScope
import com.example.data.shizuku.ShizukuStatus
import com.example.data.tweaks.TweakCatalog
import com.example.license.CreditsClient
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext

abstract class MainTweakActionsBase(application: Application) : MainBusyBase(application) {
    private suspend fun verifyShizukuAndConsume(tweakId: String): Boolean {
        val status = withContext(Dispatchers.IO) { shizukuManager.queryCurrentStatus() }
        if (status != ShizukuStatus.CONNECTED) {
            _uiState.update {
                it.copy(
                    lastOptimizationSummary = "Falha: Shizuku não está conectado com autorização concedida.",
                    lastOptimizationOk = false
                )
            }
            if (status == ShizukuStatus.NO_PERMISSION) shizukuManager.requestPermission()
            return false
        }
        val context = getApplication<Application>().applicationContext
        val credit = withContext(Dispatchers.IO) {
            CreditsClient.consume(context, CreditsClient.ACTION_TWEAK_APPLY, tweakId)
        }
        applyCreditResult(credit)
        if (!credit.ok) {
            _uiState.update {
                it.copy(
                    lastOptimizationSummary = credit.message,
                    lastOptimizationOk = false
                )
            }
            return false
        }
        return true
    }

    fun toggleTweak(tweakId: String) {
        if (!markBusy(listOf(tweakId))) return
        viewModelScope.launch {
            try {
                tweakMutex.withLock {
                    val isApplied = _uiState.value.appliedTweakIds.contains(tweakId)
                    val targetPkg = _uiState.value.selectedPackage
                    val result = if (isApplied) {
                        tweakExecutor.restoreTweak(tweakId, targetPkg)
                    } else if (verifyShizukuAndConsume(tweakId)) {
                        val maxHz = if (tweakId == TweakCatalog.ID_REFRESH_RATE) maxDisplayRefreshRate() else null
                        tweakExecutor.applyTweak(tweakId, targetPkg, maxHz)
                    } else {
                        null
                    }
                    if (result != null && !result.isSuccess) {
                        _uiState.update {
                            it.copy(
                                lastOptimizationSummary = result.message,
                                lastOptimizationOk = false
                            )
                        }
                    }
                }
                reloadTweaks()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        lastOptimizationSummary = e.message ?: "Falha ao aplicar o ajuste.",
                        lastOptimizationOk = false
                    )
                }
            } finally {
                clearBusy(listOf(tweakId))
            }
        }
    }

    /** Aplica o ajuste sem alternar: usado por botões que só aplicam (ex.: Compilar/Recompilar). */
    fun applyTweak(tweakId: String) {
        if (!markBusy(listOf(tweakId))) return
        viewModelScope.launch {
            try {
                tweakMutex.withLock {
                    if (verifyShizukuAndConsume(tweakId)) {
                        val maxHz = if (tweakId == TweakCatalog.ID_REFRESH_RATE) maxDisplayRefreshRate() else null
                        val result = tweakExecutor.applyTweak(tweakId, _uiState.value.selectedPackage, maxHz)
                        if (!result.isSuccess) {
                            _uiState.update {
                                it.copy(
                                    lastOptimizationSummary = result.message,
                                    lastOptimizationOk = false
                                )
                            }
                        }
                    }
                }
                reloadTweaks()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        lastOptimizationSummary = e.message ?: "Falha ao aplicar o ajuste.",
                        lastOptimizationOk = false
                    )
                }
            } finally {
                clearBusy(listOf(tweakId))
            }
        }
    }
}
