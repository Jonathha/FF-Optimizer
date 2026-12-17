package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.viewModelScope
import com.example.data.freefire.FreeFireDetector
import com.zayon.optimize.overlay.OverlayLauncher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

abstract class MainGameBase(application: Application) : MainOverlayBase(application) {

    fun clearHistory() {
        viewModelScope.launch(Dispatchers.IO) {
            tweakDao.clearHistory()
        }
    }

    fun launchFreeFire(): Boolean {
        val context = getApplication<Application>().applicationContext
        val targetPkg = _uiState.value.selectedPackage
            ?: _uiState.value.freeFirePackages.firstOrNull { it.isInstalled }?.packageName
            ?: return false
        if (_uiState.value.overlayEnabled && android.provider.Settings.canDrawOverlays(context)) {
            OverlayLauncher.start(context, targetPkg)
        }
        return FreeFireDetector.launchGame(context, targetPkg)
    }
}
