package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.withLock

abstract class MainRestoreBase(application: Application) : MainTweakActionsBase(application) {

    fun restoreTweak(tweakId: String) {
        if (!markBusy(listOf(tweakId))) return
        viewModelScope.launch {
            try {
                tweakMutex.withLock {
                    val targetPkg = _uiState.value.selectedPackage
                    val result = tweakExecutor.restoreTweak(tweakId, targetPkg)
                    if (!result.isSuccess) {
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
                        lastOptimizationSummary = e.message ?: "Falha ao restaurar o ajuste.",
                        lastOptimizationOk = false
                    )
                }
            } finally {
                clearBusy(listOf(tweakId))
            }
        }
    }

    fun restoreAllTweaks() {
        val state = _uiState.value
        val ids = (state.appliedTweakIds - state.busyTweakIds).toList()
        if (ids.isEmpty() || !markBusy(ids)) return
        viewModelScope.launch {
            try {
                tweakMutex.withLock {
                    val targetPkg = _uiState.value.selectedPackage
                    var firstFailure: String? = null
                    for (id in ids) {
                        val result = tweakExecutor.restoreTweak(id, targetPkg)
                        if (!result.isSuccess && firstFailure == null) {
                            firstFailure = result.message
                        }
                    }
                    if (firstFailure != null) {
                        _uiState.update {
                            it.copy(
                                lastOptimizationSummary = firstFailure,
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
                        lastOptimizationSummary = e.message ?: "Falha ao restaurar os ajustes.",
                        lastOptimizationOk = false
                    )
                }
            } finally {
                clearBusy(ids)
            }
        }
    }
}
