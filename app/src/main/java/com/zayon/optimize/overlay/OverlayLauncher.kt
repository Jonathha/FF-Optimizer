package com.zayon.optimize.overlay

import android.content.Context
import android.content.Intent
import android.os.Build

/**
 * Ponto de entrada do FF Optimizer para o overlay original do Zayon ([OverlayService]).
 * Usa os mesmos extras do Zayon (jv4.g): PACKAGE inicia o painel aguardando o jogo; sem PACKAGE o painel abre direto.
 * A flag "ativado" mantém o mesmo arquivo/chave de preferências usados anteriormente pelo app.
 */
object OverlayLauncher {
    private const val EXTRA_PACKAGE = "com.zayon.optimize.overlay.PACKAGE"
    private const val FILE = "overlay_prefs"
    private const val KEY_ENABLED = "enabled"

    fun isEnabled(context: Context): Boolean =
        context.applicationContext.getSharedPreferences(FILE, Context.MODE_PRIVATE).getBoolean(KEY_ENABLED, false)

    fun setEnabled(context: Context, enabled: Boolean) {
        context.applicationContext.getSharedPreferences(FILE, Context.MODE_PRIVATE)
            .edit().putBoolean(KEY_ENABLED, enabled).apply()
    }

    fun start(context: Context, packageName: String? = null) {
        val intent = Intent(context, OverlayService::class.java).apply {
            if (packageName != null) putExtra(EXTRA_PACKAGE, packageName)
        }
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) context.startForegroundService(intent)
            else context.startService(intent)
        } catch (_: IllegalStateException) {
        } catch (_: SecurityException) {
        }
    }

    fun stop(context: Context) {
        context.stopService(Intent(context, OverlayService::class.java))
    }
}
