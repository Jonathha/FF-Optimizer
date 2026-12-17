package com.example.security

import android.app.Application
import android.content.Context
import android.os.Build
import android.os.Process
import java.io.File

/** Detecta inconsistências estruturais de containers e sinais fortes de root. */
internal object VirtualizationDetector {
    private const val PACKAGE_IDENTITY = 1 shl 16
    private const val PROCESS_UID = 1 shl 17
    private const val UID_PACKAGES = 1 shl 18
    private const val PACKAGE_METADATA = 1 shl 19
    private const val PRIVATE_PATH = 1 shl 20
    private const val APK_PATH = 1 shl 21
    private const val PROCESS_NAME = 1 shl 22
    internal const val ROOT_ARTIFACT = 1 shl 23
    internal const val FLAG_CHECK_UNAVAILABLE = 1 shl 24

    /** Bits separados dos indicadores nativos (bits 0–12) para auditoria no Worker. */
    fun flags(context: Context): Int = runCatching {
        var flags = 0
        val packageName = context.packageName
        val app = context.applicationInfo
        val installed = context.packageManager.getApplicationInfo(packageName, 0)
        if (app.packageName != packageName || installed.packageName != packageName) flags = flags or PACKAGE_IDENTITY
        if (app.uid != Process.myUid() || installed.uid != Process.myUid()) flags = flags or PROCESS_UID
        if (context.packageManager.getPackagesForUid(Process.myUid())?.contains(packageName) != true) {
            flags = flags or UID_PACKAGES
        }
        if (app.sourceDir != installed.sourceDir || app.dataDir != installed.dataDir ||
            app.nativeLibraryDir != installed.nativeLibraryDir) flags = flags or PACKAGE_METADATA

        val data = File(app.dataDir).canonicalFile
        val files = File(context.filesDir.path).canonicalFile
        val cache = File(context.cacheDir.path).canonicalFile
        if (!isChild(data, files) || !isChild(data, cache) || !validDataPath(data.path, packageName)) {
            flags = flags or PRIVATE_PATH
        }
        val apk = File(app.sourceDir).canonicalFile
        if (!apk.isFile || !validApkPath(apk.path)) flags = flags or APK_PATH
        if (Build.VERSION.SDK_INT >= 28) {
            val processName = Application.getProcessName()
            if (processName.isNullOrBlank() ||
                !(processName == packageName || processName.startsWith("$packageName:"))) {
                flags = flags or PROCESS_NAME
            }
        }
        if (hasStrongRootArtifacts()) flags = flags or ROOT_ARTIFACT
        flags
    }.getOrDefault(FLAG_CHECK_UNAVAILABLE)

    private fun isChild(parent: File, child: File): Boolean {
        val prefix = parent.path.trimEnd(File.separatorChar) + File.separator
        return child.path.startsWith(prefix)
    }

    private fun validDataPath(path: String, packageName: String): Boolean {
        val pkg = Regex.escape(packageName)
        return Regex("^/data/(?:user(?:_de)?/\\d+|data)/$pkg$").matches(path) ||
            Regex("^/mnt/expand/[^/]+/user/\\d+/$pkg$").matches(path)
    }

    private fun validApkPath(path: String): Boolean =
        path.startsWith("/data/app/") || path.startsWith("/mnt/expand/") ||
            path.startsWith("/mnt/asec/")

    private fun hasStrongRootArtifacts(): Boolean = listOf(
        "/system/bin/su", "/system/xbin/su", "/sbin/su", "/vendor/bin/su",
        "/product/bin/su", "/system/xbin/daemonsu", "/system/app/Superuser.apk",
        "/data/adb/magisk", "/data/adb/ksu", "/data/adb/ap", "/sbin/.magisk"
    ).any { File(it).exists() }
}
