package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.viewModelScope
import com.example.data.shizuku.ShizukuStatus
import com.example.license.CreditsClient
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext

class MainViewModel(application: Application) : MainOptimizeBase(application) {

    init {
        shizukuManager.initialize()

        viewModelScope.launch {
            shizukuManager.status.collect { status ->
                _uiState.update { it.copy(shizukuStatus = status) }
                refreshTweaksList()
            }
        }

        viewModelScope.launch {
            tweakDao.getAllHistory().collect { history ->
                _uiState.update { it.copy(historyList = history) }
            }
        }

        refreshAll()
    }

    override fun onCleared() {
        super.onCleared()
        shizukuManager.cleanup()
    }

    // -----------------------------------------------------------------------------------------
    // Controles de gráficos do GUARLY remoto (ações `set_*` do bundle).
    // Mesmo modelo dos tweaks: Shizuku conectado primeiro, depois um crédito
    // `tweak_apply` por aplicação. Restaurar não consome crédito.
    // -----------------------------------------------------------------------------------------

    private suspend fun verifyShizukuAndConsumeGfx(target: String): Boolean {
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
            CreditsClient.consume(context, CreditsClient.ACTION_TWEAK_APPLY, target)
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

    private fun refreshGfxState() {
        val state = gfxExecutor.readState()
        _uiState.update {
            it.copy(
                gfxResolution = state.resolutionPercent,
                gfxFpsLimit = state.fpsLimit,
                gfxMsaa = state.msaa,
                gfxDriver = state.driver
            )
        }
    }

    private fun runGfx(target: String, block: suspend () -> com.example.data.tweaks.ExecutionResult) {
        viewModelScope.launch {
            try {
                tweakMutex.withLock {
                    if (verifyShizukuAndConsumeGfx(target)) {
                        val result = block()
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
                refreshGfxState()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        lastOptimizationSummary = e.message ?: "Falha ao aplicar o ajuste de gráficos.",
                        lastOptimizationOk = false
                    )
                }
            }
        }
    }

    fun applyResolution(percent: Int) {
        runGfx("gfx_resolution") { gfxExecutor.setResolution(percent) }
    }

    fun applyFpsLimit(fps: Int) {
        runGfx("gfx_fps_limit") { gfxExecutor.setFpsLimit(fps) }
    }

    fun applyMsaa(enabled: Boolean) {
        runGfx("gfx_msaa") { gfxExecutor.setMsaa(enabled) }
    }

    fun applyGraphicsDriver(mode: String) {
        runGfx("gfx_driver") { gfxExecutor.setDriver(mode, _uiState.value.selectedPackage) }
    }

    fun restoreGraphics() {
        viewModelScope.launch {
            try {
                tweakMutex.withLock {
                    val result = gfxExecutor.restoreGraphics(_uiState.value.selectedPackage)
                    if (!result.isSuccess) {
                        _uiState.update {
                            it.copy(
                                lastOptimizationSummary = result.message,
                                lastOptimizationOk = false
                            )
                        }
                    }
                }
                refreshGfxState()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        lastOptimizationSummary = e.message ?: "Falha ao restaurar os gráficos.",
                        lastOptimizationOk = false
                    )
                }
            }
        }
    }
}
