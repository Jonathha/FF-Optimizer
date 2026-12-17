package com.example.ui.viewmodel

import android.app.Application
import android.content.Context
import android.hardware.display.DisplayManager
import android.view.Display
import androidx.lifecycle.viewModelScope
import com.example.data.freefire.FreeFireDetector
import com.example.data.system.DeviceDiagnostics
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

abstract class MainDeviceBase(application: Application) : MainRestoreBase(application) {

    fun refreshAll() {
        viewModelScope.launch(Dispatchers.IO) {
            val context = getApplication<Application>().applicationContext
            val ram = DeviceDiagnostics.readRam(context)
            val thermals = DeviceDiagnostics.readThermals(context)
            val spec = DeviceDiagnostics.readDeviceSpec()
            val packages = FreeFireDetector.detectInstalledPackages(context)
            val primaryPkg = packages.firstOrNull { it.isInstalled }?.packageName
            val shizuku = shizukuManager.queryCurrentStatus()
            val storage = DeviceDiagnostics.readStorage()
            val battery = DeviceDiagnostics.readBatteryPercent(context)
            val batteryDetails = DeviceDiagnostics.readBatteryDetails(context)
            val gfx = gfxExecutor.readState()
            val fps = try {
                val displayManager = context.getSystemService(Context.DISPLAY_SERVICE) as? DisplayManager
                val display = displayManager?.getDisplay(Display.DEFAULT_DISPLAY)
                display?.refreshRate?.let { rate ->
                    if (rate > 0f) "${rate.toInt()} Hz" else null
                }
            } catch (_: Exception) {
                null
            }

            _uiState.update {
                it.copy(
                    storageDiagnostic = storage,
                    batteryPercent = battery,
                    batteryTemp = batteryDetails.temperature,
                    batteryVoltage = batteryDetails.voltage,
                    batteryCurrent = batteryDetails.current,
                    batteryChargeTime = batteryDetails.chargeTime,
                    fps = fps,
                    gfxResolution = gfx.resolutionPercent,
                    gfxFpsLimit = gfx.fpsLimit,
                    gfxMsaa = gfx.msaa,
                    gfxDriver = gfx.driver,
                    ramDiagnostic = ram,
                    thermalDiagnostic = thermals,
                    deviceSpec = spec,
                    freeFirePackages = packages,
                    selectedPackage = primaryPkg,
                    shizukuStatus = shizuku
                )
            }

            refreshTweaksList()
            refreshCredits()
        }
    }
}
