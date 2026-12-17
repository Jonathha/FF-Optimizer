package com.example.ui.viewmodel

import android.app.Application
import com.zayon.optimize.overlay.OverlayLauncher
import kotlinx.coroutines.flow.update

abstract class MainOverlayBase(application: Application) : MainNavBase(application) {

    /** Ativa/desativa o painel flutuante. A permissão de sobreposição é tratada na UI. */
    fun setOverlayEnabled(enabled: Boolean) {
        val context = getApplication<Application>().applicationContext
        OverlayLauncher.setEnabled(context, enabled)
        _uiState.update { it.copy(overlayEnabled = enabled) }
        if (enabled) OverlayLauncher.start(context) else OverlayLauncher.stop(context)
    }

    /** Reconcilia o estado salvo (ex.: painel fechado pela notificação ou permissão revogada). */
    fun syncOverlayState() {
        val context = getApplication<Application>().applicationContext
        var enabled = OverlayLauncher.isEnabled(context)
        if (enabled && !android.provider.Settings.canDrawOverlays(context)) {
            OverlayLauncher.setEnabled(context, false)
            enabled = false
        }
        if (_uiState.value.overlayEnabled != enabled) {
            _uiState.update { it.copy(overlayEnabled = enabled) }
        }
    }
}
