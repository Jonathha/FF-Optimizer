package com.example.ui.viewmodel

import android.app.Application
import com.example.data.system.DeviceDiagnostics
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.withContext

/** Encerramento da otimização: resumo, diagnósticos e falhas. */
abstract class MainOptimizeFinishBase(application: Application) : MainOptimizeRunBase(application) {

    protected suspend fun finishOptimization(successes: Int, errors: Int) {
        val summary = if (errors == 0) {
            "Otimização concluída com sucesso! ($successes ajustes aplicados)"
        } else {
            "Otimização finalizada: $successes aplicados com sucesso, $errors falhas registradas no histórico."
        }

        refreshTweaksList()
        val context = getApplication<Application>()
        // Leituras de diagnóstico fora da thread principal.
        val ram = withContext(Dispatchers.IO) { DeviceDiagnostics.readRam(context) }
        val thermals = withContext(Dispatchers.IO) { DeviceDiagnostics.readThermals(context) }
        val battery = withContext(Dispatchers.IO) { DeviceDiagnostics.readBatteryPercent(context) }
        val storage = withContext(Dispatchers.IO) { DeviceDiagnostics.readStorage() }

        _uiState.update {
            it.copy(
                isOptimizing = false,
                currentProgressText = null,
                lastOptimizationSummary = summary,
                lastOptimizationOk = errors == 0,
                optimizeProgress = 1f,
                ramDiagnostic = ram,
                thermalDiagnostic = thermals,
                batteryPercent = battery,
                storageDiagnostic = storage
            )
        }
    }

    protected fun failOptimization(e: Exception) {
        _uiState.update {
            it.copy(
                isOptimizing = false,
                currentProgressText = null,
                lastOptimizationSummary = "Falha: ${e.message ?: e.javaClass.simpleName}",
                lastOptimizationOk = false
            )
        }
    }
}
