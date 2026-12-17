package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.viewModelScope
import com.example.license.CreditsClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

abstract class MainBusyBase(application: Application) : MainTweakListBase(application) {
    /** Marca o ajuste como ocupado; retorna false se já houver uma operação em andamento para ele. */
    protected fun markBusy(ids: Collection<String>): Boolean {
        var added = false
        _uiState.update { state ->
            added = ids.none { it in state.busyTweakIds }
            if (added) state.copy(busyTweakIds = state.busyTweakIds + ids) else state
        }
        return added
    }

    protected fun clearBusy(ids: Collection<String>) {
        _uiState.update { it.copy(busyTweakIds = it.busyTweakIds - ids.toSet()) }
    }

    protected fun applyCreditResult(result: CreditsClient.Result) {
        val detail = if (result.balance != null && result.maxBalance != null) {
            if (result.fromCache) {
                result.message
            } else {
                "Saldo real no servidor: ${result.balance} / ${result.maxBalance} créditos"
            }
        } else {
            result.message
        }
        _uiState.update {
            it.copy(
                creditBalance = result.displayBalance,
                creditBalanceDetail = detail
            )
        }
    }

    fun refreshCredits() {
        viewModelScope.launch(Dispatchers.IO) {
            val context = getApplication<Application>().applicationContext
            val cached = CreditsClient.readCached(context)
            if (cached != null) {
                applyCreditResult(cached)
            }
            val live = CreditsClient.fetchBalance(context)
            applyCreditResult(live)
        }
    }
}
