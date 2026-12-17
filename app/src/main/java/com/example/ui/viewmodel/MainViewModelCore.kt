package com.example.ui.viewmodel

import android.app.Application
import android.hardware.display.DisplayManager
import android.view.Display
import androidx.lifecycle.AndroidViewModel
import com.example.data.database.AppDatabase
import com.example.data.gfx.GfxExecutor
import com.example.data.shizuku.PrivilegeRouter
import com.example.data.shizuku.ShizukuManager
import com.example.data.tweaks.TweakExecutor
import com.zayon.optimize.overlay.OverlayLauncher
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.sync.Mutex

/** Camada base do MainViewModel: dependências e estado compartilhado. */
abstract class MainViewModelCore(application: Application) : AndroidViewModel(application) {

    protected val shizukuManager = ShizukuManager(application.applicationContext)
    protected val privilegeRouter = PrivilegeRouter(application.applicationContext, shizukuManager)
    private val database = AppDatabase.getInstance(application.applicationContext)
    protected val tweakDao = database.tweakDao()
    protected val tweakExecutor = TweakExecutor(privilegeRouter, tweakDao, application.packageName)
    protected val gfxExecutor = GfxExecutor(shizukuManager, tweakDao, application.applicationContext)

    // Serializa a execução de comandos Shizuku: evita vários processos shell em paralelo.
    protected val tweakMutex = Mutex()
    @Volatile protected var refreshJob: Job? = null

    protected val _uiState = MutableStateFlow(
        MainUiState(overlayEnabled = OverlayLauncher.isEnabled(application.applicationContext))
    )
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

    protected fun maxDisplayRefreshRate(): Float? = runCatching {
        val dm = getApplication<Application>().applicationContext.getSystemService(DisplayManager::class.java)
        dm?.getDisplay(Display.DEFAULT_DISPLAY)?.supportedModes?.maxOfOrNull { it.refreshRate }
    }.getOrNull()
}
