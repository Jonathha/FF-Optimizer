package com.example.ui.viewmodel

import android.app.Application
import com.example.data.shizuku.ShizukuStatus
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.withContext

/** Início da otimização: estado inicial e verificação do Shizuku. */
abstract class MainOptimizeStartBase(application: Application) : MainGameBase(application) {

    protected fun markOptimizeStart() {
        _uiState.update {
            it.copy(
                isOptimizing = true,
                currentProgressText = "Iniciando otimização…",
                lastOptimizationSummary = null,
                optimizeProgress = 0f,
                optimizeStep = 0,
                optimizeTotal = 0
            )
        }
    }

    /** Retorna false (já atualizando o estado) se o Shizuku não estiver conectado com autorização. */
    protected suspend fun ensureShizukuConnected(): Boolean {
        // Consulta ao binder do Shizuku fora da thread principal.
        val status = withContext(Dispatchers.IO) { shizukuManager.queryCurrentStatus() }
        if (status != ShizukuStatus.CONNECTED) {
            _uiState.update {
                it.copy(
                    isOptimizing = false,
                    currentProgressText = null,
                    lastOptimizationSummary = "Falha: Shizuku não está conectado com autorização concedida.",
                    lastOptimizationOk = false
                )
            }
            // Falta só a autorização: abre o pedido do Shizuku em vez de deixar o usuário procurar.
            if (status == ShizukuStatus.NO_PERMISSION) shizukuManager.requestPermission()
            return false
        }
        return true
    }
}
