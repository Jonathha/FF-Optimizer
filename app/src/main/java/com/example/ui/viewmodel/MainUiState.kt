package com.example.ui.viewmodel

import com.example.data.database.TweakHistoryEntity
import com.example.data.freefire.FreeFirePackage
import com.example.data.shizuku.ShizukuStatus
import com.example.data.system.DeviceSpec
import com.example.data.system.RamDiagnostic
import com.example.data.system.StorageDiagnostic
import com.example.data.system.ThermalDiagnostic
import com.example.data.tweaks.TweakItem
import com.example.ui.navigation.AppScreen

data class MainUiState(
    val currentScreen: AppScreen = AppScreen.HOME,
    val shizukuStatus: ShizukuStatus = ShizukuStatus.DISCONNECTED,
    val ramDiagnostic: RamDiagnostic? = null,
    val thermalDiagnostic: ThermalDiagnostic? = null,
    val deviceSpec: DeviceSpec = DeviceSpec("", "", "", 0, ""),
    val freeFirePackages: List<FreeFirePackage> = emptyList(),
    val selectedPackage: String? = null,
    val tweaks: List<TweakItem> = emptyList(),
    val isOptimizing: Boolean = false,
    val currentProgressText: String? = null,
    val lastOptimizationSummary: String? = null,
    val optimizeProgress: Float = 0f,
    val optimizeStep: Int = 0,
    val optimizeTotal: Int = 0,
    val lastOptimizationOk: Boolean = true,
    val historyList: List<TweakHistoryEntity> = emptyList(),
    val appliedTweakIds: Set<String> = emptySet(),
    val busyTweakIds: Set<String> = emptySet(),
    val storageDiagnostic: StorageDiagnostic? = null,
    val batteryPercent: Int? = null,
    // Detalhes da bateria e FPS da página de Bateria/Desempenho do Game Space.
    val batteryTemp: String? = null,
    val batteryVoltage: String? = null,
    val batteryCurrent: String? = null,
    val batteryChargeTime: String? = null,
    val fps: String? = null,
    // Estado atual dos controles de gráficos do GUARLY remoto.
    val gfxResolution: Int? = null,
    val gfxFpsLimit: Int? = null,
    val gfxMsaa: Boolean = false,
    val gfxDriver: String = "default",
    val overlayEnabled: Boolean = false,
    val creditBalance: String = "Sincronizando...",
    val creditBalanceDetail: String = "Consultando servidor..."
)
