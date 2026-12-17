package com.example.data.system

import android.app.ActivityManager
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.BatteryManager
import android.os.Build
import android.os.Environment
import android.os.StatFs
import android.os.PowerManager
import java.util.Locale

data class RamDiagnostic(
    val totalBytes: Long,
    val availableBytes: Long,
    val usedBytes: Long,
    val usedPercentage: Int,
    val isLowMemory: Boolean,
    val formattedSummary: String
)

data class StorageDiagnostic(
    val usedPercentage: Int,
    val summary: String
)

data class ThermalDiagnostic(
    val batteryTempCelsius: Float?,
    val thermalStatusText: String?,
    val isSevereOrCritical: Boolean,
    val formattedSummary: String
)

data class BatteryDetails(
    val temperature: String?,
    val voltage: String?,
    val current: String?,
    val chargeTime: String?
)

data class DeviceSpec(
    val brand: String,
    val model: String,
    val androidVersion: String,
    val apiLevel: Int,
    val hardware: String
)

object DeviceDiagnostics {

    fun readRam(context: Context): RamDiagnostic? {
        return try {
            val actManager = context.getSystemService(Context.ACTIVITY_SERVICE) as? ActivityManager
                ?: return null
            val memInfo = ActivityManager.MemoryInfo()
            actManager.getMemoryInfo(memInfo)

            val total = memInfo.totalMem
            val avail = memInfo.availMem
            val used = total - avail
            val percent = if (total > 0) ((used * 100) / total).toInt() else 0

            val totalGb = total.toDouble() / (1024 * 1024 * 1024)
            val usedGb = used.toDouble() / (1024 * 1024 * 1024)

            RamDiagnostic(
                totalBytes = total,
                availableBytes = avail,
                usedBytes = used,
                usedPercentage = percent,
                isLowMemory = memInfo.lowMemory,
                formattedSummary = String.format(Locale.US, "%.1f GB / %.1f GB (%d%%)", usedGb, totalGb, percent)
            )
        } catch (_: Exception) {
            null
        }
    }

    fun readThermals(context: Context): ThermalDiagnostic {
        var tempCelsius: Float? = null
        try {
            val intent = context.registerReceiver(null, IntentFilter(Intent.ACTION_BATTERY_CHANGED))
            val rawTemp = intent?.getIntExtra(BatteryManager.EXTRA_TEMPERATURE, -1) ?: -1
            if (rawTemp > 0) {
                tempCelsius = rawTemp / 10.0f
            }
        } catch (_: Exception) {
        }

        var statusText: String? = null
        var isSevere = false
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            try {
                val powerManager = context.getSystemService(Context.POWER_SERVICE) as? PowerManager
                val status = powerManager?.currentThermalStatus
                if (status != null) {
                    when (status) {
                        PowerManager.THERMAL_STATUS_NONE -> statusText = "Normal"
                        PowerManager.THERMAL_STATUS_LIGHT -> statusText = "Leve"
                        PowerManager.THERMAL_STATUS_MODERATE -> statusText = "Moderado"
                        PowerManager.THERMAL_STATUS_SEVERE -> {
                            statusText = "Severo"
                            isSevere = true
                        }
                        PowerManager.THERMAL_STATUS_CRITICAL -> {
                            statusText = "Crítico"
                            isSevere = true
                        }
                        PowerManager.THERMAL_STATUS_EMERGENCY -> {
                            statusText = "Emergência"
                            isSevere = true
                        }
                        PowerManager.THERMAL_STATUS_SHUTDOWN -> {
                            statusText = "Desligamento"
                            isSevere = true
                        }
                    }
                }
            } catch (_: Exception) {
            }
        }

        val summary = when {
            tempCelsius != null && statusText != null -> String.format(Locale.US, "%.1f°C (%s)", tempCelsius, statusText)
            tempCelsius != null -> String.format(Locale.US, "%.1f°C", tempCelsius)
            statusText != null -> statusText
            else -> "Não disponível no sensor"
        }

        return ThermalDiagnostic(
            batteryTempCelsius = tempCelsius,
            thermalStatusText = statusText,
            isSevereOrCritical = isSevere,
            formattedSummary = summary
        )
    }

    fun readStorage(): StorageDiagnostic? {
        return try {
            val stat = StatFs(Environment.getDataDirectory().path)
            val total = stat.totalBytes
            val used = total - stat.availableBytes
            if (total <= 0) return null
            val gb = 1024.0 * 1024.0 * 1024.0
            StorageDiagnostic(
                usedPercentage = ((used * 100) / total).toInt(),
                summary = String.format(Locale.US, "%.0f / %.0f GB", used / gb, total / gb)
            )
        } catch (_: Exception) {
            null
        }
    }

    fun readBatteryPercent(context: Context): Int? {
        return try {
            val intent = context.registerReceiver(null, IntentFilter(Intent.ACTION_BATTERY_CHANGED))
            val level = intent?.getIntExtra(BatteryManager.EXTRA_LEVEL, -1) ?: -1
            val scale = intent?.getIntExtra(BatteryManager.EXTRA_SCALE, -1) ?: -1
            if (level >= 0 && scale > 0) (level * 100) / scale else null
        } catch (_: Exception) {
            null
        }
    }

    /** Detalhes da bateria da página de Bateria do Game Space (só leitura, sem shell). */
    fun readBatteryDetails(context: Context): BatteryDetails {
        var temperature: String? = null
        var voltage: String? = null
        try {
            val intent = context.registerReceiver(null, IntentFilter(Intent.ACTION_BATTERY_CHANGED))
            val rawTemp = intent?.getIntExtra(BatteryManager.EXTRA_TEMPERATURE, -1) ?: -1
            if (rawTemp > 0) temperature = String.format(Locale.US, "%.1f °C", rawTemp / 10.0)
            val rawVoltage = intent?.getIntExtra(BatteryManager.EXTRA_VOLTAGE, -1) ?: -1
            if (rawVoltage > 0) voltage = String.format(Locale.US, "%.2f V", rawVoltage / 1000.0)
        } catch (_: Exception) {
        }
        var current: String? = null
        var chargeTime: String? = null
        try {
            val batteryManager = context.getSystemService(Context.BATTERY_SERVICE) as? BatteryManager
            if (batteryManager != null) {
                val currentNow = batteryManager.getIntProperty(BatteryManager.BATTERY_PROPERTY_CURRENT_NOW)
                if (currentNow != Int.MIN_VALUE && currentNow != 0) {
                    current = String.format(Locale.US, "%d mA", currentNow / 1000)
                }
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                    val remaining = batteryManager.computeChargeTimeRemaining()
                    if (remaining > 0) {
                        val minutes = remaining / 60_000
                        chargeTime = if (minutes >= 60) {
                            String.format(Locale.US, "%dh %02dmin", minutes / 60, minutes % 60)
                        } else {
                            "$minutes min"
                        }
                    }
                }
            }
        } catch (_: Exception) {
        }
        return BatteryDetails(temperature, voltage, current, chargeTime)
    }

    fun readDeviceSpec(): DeviceSpec {
        return DeviceSpec(
            brand = Build.BRAND.replaceFirstChar { it.uppercase() },
            model = Build.MODEL,
            androidVersion = "Android ${Build.VERSION.RELEASE}",
            apiLevel = Build.VERSION.SDK_INT,
            hardware = Build.HARDWARE
        )
    }
}
