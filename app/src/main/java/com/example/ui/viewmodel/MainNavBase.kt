package com.example.ui.viewmodel

import android.app.Application
import com.example.ui.navigation.AppScreen
import kotlinx.coroutines.flow.update

abstract class MainNavBase(application: Application) : MainDeviceBase(application) {

    fun navigateTo(screen: AppScreen) {
        _uiState.update { it.copy(currentScreen = screen) }
    }

    fun requestShizukuPermission() {
        shizukuManager.requestPermission()
    }

    fun selectFreeFirePackage(packageName: String) {
        _uiState.update { it.copy(selectedPackage = packageName) }
        refreshTweaksList()
    }
}
