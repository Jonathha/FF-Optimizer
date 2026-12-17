package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.viewModelScope
import com.example.data.shizuku.ShizukuStatus
import com.example.data.tweaks.TweakCatalog
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

abstract class MainTweakListBase(application: Application) : MainViewModelCore(application) {

    protected fun refreshTweaksList() {
        refreshJob?.cancel()
        refreshJob = viewModelScope.launch { reloadTweaks() }
    }

    protected suspend fun reloadTweaks() = withContext(Dispatchers.IO) {
        val isShizukuActive = _uiState.value.shizukuStatus == ShizukuStatus.CONNECTED
        val targetPkg = _uiState.value.selectedPackage
        val available = TweakCatalog.getAvailableTweaks(targetPkg, isShizukuActive)
        val backups = tweakDao.getAllBackups().map { it.tweakKey }.toSet()

        _uiState.update {
            it.copy(
                tweaks = available,
                appliedTweakIds = backups
            )
        }
    }
}
