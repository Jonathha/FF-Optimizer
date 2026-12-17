package com.example.data.games

import android.app.AppOpsManager
import android.app.usage.UsageStatsManager
import android.content.Context
import android.content.Intent
import android.content.pm.ApplicationInfo
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.drawable.AdaptiveIconDrawable
import android.os.Process
import android.provider.Settings
import com.example.R
import java.text.Collator

/**
 * Tempo de jogo real via UsageStats — porte do algoritmo de vx2.A()/B() do Zayon
 * (APP-Guarly defpackage/vx2.java, PARTIAL mas com o papel A()/B() reconstruído):
 *   - A(): lista os apps lançáveis + tempo em primeiro plano agregado
 *     (UsageStatsManager.queryAndAggregateUsageStats + getTotalTimeInForeground),
 *     com checagem prévia via AppOpsManager ("android:get_usage_stats").
 *   - B(): renderiza o ícone do app num Bitmap, com o overscan de 25% para
 *     AdaptiveIconDrawable.
 * Nada aqui é estimado ou inventado: sem a permissão PACKAGE_USAGE_STATS o
 * tempo volta nulo e a UI mostra indisponível, com o fluxo para conceder.
 */
object PlaytimeCollector {

    data class PlaytimeEntry(
        val packageName: String,
        val label: String,
        /** Minutos em primeiro plano desde sempre; nulo quando o acesso ao uso não foi concedido. */
        val playtimeMinutes: Long?,
        /** Mesmo critério do Zayon (vx2.A): categoria indefinida ou flag de jogo. */
        val isGameCandidate: Boolean
    )

    fun hasUsageAccess(context: Context): Boolean {
        val appOps = context.getSystemService(Context.APP_OPS_SERVICE) as? AppOpsManager
            ?: return false
        return appOps.checkOpNoThrow(
            AppOpsManager.OPSTR_GET_USAGE_STATS,
            Process.myUid(),
            context.packageName
        ) == AppOpsManager.MODE_ALLOWED
    }

    /** Intent do fluxo de concessão (tela de Acesso a dados de uso do sistema). */
    fun usageAccessIntent(): Intent =
        Intent(Settings.ACTION_USAGE_ACCESS_SETTINGS).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)

    /** Minutos em primeiro plano do pacote; nulo sem acesso ou sem registro. */
    fun playtimeMinutes(context: Context, packageName: String): Long? {
        if (!hasUsageAccess(context)) return null
        val usageStatsManager =
            context.getSystemService(Context.USAGE_STATS_SERVICE) as? UsageStatsManager
                ?: return null
        val stats = try {
            usageStatsManager.queryAndAggregateUsageStats(0L, System.currentTimeMillis())
        } catch (_: RuntimeException) {
            null
        } ?: return null
        return stats[packageName]?.totalTimeInForeground?.div(60000)
    }

    fun formatPlaytime(context: Context, minutes: Long): String {
        val hours = minutes / 60
        val rest = minutes % 60
        return if (hours > 0) {
            context.getString(R.string.hm_playtime_hm, hours, rest)
        } else {
            context.getString(R.string.hm_playtime_m, rest)
        }
    }

    /** Apps lançáveis do aparelho com tempo de jogo, ordenados por nome (Collator), como vx2.A(). */
    fun listLaunchableWithPlaytime(context: Context): List<PlaytimeEntry> {
        val pm: PackageManager = context.packageManager
        val intent = Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER)
        val activities = try {
            pm.queryIntentActivities(intent, 0)
        } catch (_: Exception) {
            emptyList()
        }
        val usageStatsManager =
            context.getSystemService(Context.USAGE_STATS_SERVICE) as? UsageStatsManager
        val usageStats = if (hasUsageAccess(context) && usageStatsManager != null) {
            try {
                usageStatsManager.queryAndAggregateUsageStats(0L, System.currentTimeMillis())
            } catch (_: RuntimeException) {
                null
            }
        } else {
            null
        }
        val seen = HashSet<String>()
        val entries = ArrayList<PlaytimeEntry>()
        for (info in activities) {
            val appInfo: ApplicationInfo = info.activityInfo?.applicationInfo ?: continue
            val pkg = appInfo.packageName
            if (pkg == context.packageName || !seen.add(pkg)) continue
            val label = try {
                info.loadLabel(pm)?.toString()?.trim()
            } catch (_: Exception) {
                null
            } ?: pkg
            val minutes = usageStats?.get(pkg)?.totalTimeInForeground?.div(60000)
            val isGameCandidate = appInfo.category == ApplicationInfo.CATEGORY_UNDEFINED ||
                (appInfo.flags and ApplicationInfo.FLAG_IS_GAME) != 0
            entries.add(PlaytimeEntry(pkg, label, minutes, isGameCandidate))
        }
        val collator = Collator.getInstance()
        return entries.sortedWith { a, b -> collator.compare(a.label, b.label) }
    }

    /** Renderiza o ícone do pacote num Bitmap quadrado, como vx2.B(). */
    fun renderIcon(context: Context, packageName: String, sizePx: Int): Bitmap? {
        val pm: PackageManager = context.packageManager
        val icon = try {
            pm.getApplicationIcon(packageName)
        } catch (_: PackageManager.NameNotFoundException) {
            try {
                pm.defaultActivityIcon
            } catch (_: Exception) {
                return null
            }
        } ?: return null
        val bitmap = Bitmap.createBitmap(sizePx, sizePx, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)
        if (icon is AdaptiveIconDrawable) {
            val overscan = Math.round(sizePx * 0.25f)
            icon.background?.let {
                it.setBounds(-overscan, -overscan, sizePx + overscan, sizePx + overscan)
                it.draw(canvas)
            }
            icon.foreground?.let {
                it.setBounds(-overscan, -overscan, sizePx + overscan, sizePx + overscan)
                it.draw(canvas)
            }
        } else {
            icon.setBounds(0, 0, sizePx, sizePx)
            icon.draw(canvas)
        }
        return bitmap
    }
}
