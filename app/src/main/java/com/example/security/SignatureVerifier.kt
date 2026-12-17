package com.example.security

import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import com.example.BuildConfig
import java.security.MessageDigest

/**
 * Confere a identidade do certificado que assinou o APK instalado.
 * A impressão digital é pública; a chave privada nunca é incluída no código.
 */
object SignatureVerifier {
    private fun installedSigners(context: Context): List<ByteArray> {
        val packageManager = context.packageManager
        return try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                packageManager.getPackageInfo(
                    context.packageName,
                    PackageManager.GET_SIGNING_CERTIFICATES
                ).signingInfo?.apkContentsSigners?.map { it.toByteArray() }
            } else {
                @Suppress("DEPRECATION")
                packageManager.getPackageInfo(
                    context.packageName,
                    PackageManager.GET_SIGNATURES
                ).signatures?.map { it.toByteArray() }
            }.orEmpty()
        } catch (_: PackageManager.NameNotFoundException) {
            emptyList()
        } catch (_: SecurityException) {
            emptyList()
        }
    }

    private fun fingerprint(certificate: ByteArray): String =
        MessageDigest.getInstance("SHA-256")
            .digest(certificate)
            .joinToString("") { byte -> "%02X".format(byte) }

    /** Fingerprint do certificado efetivamente instalado, enviado ao Worker para conferência. */
    fun certificateSha256(context: Context): String? =
        installedSigners(context).firstOrNull()?.let(::fingerprint)

    fun isValid(context: Context): Boolean {
        val expected = BuildConfig.RELEASE_CERT_SHA256
            .replace(":", "")
            .filterNot(Char::isWhitespace)
            .uppercase()

        if (!expected.matches(Regex("[A-F0-9]{64}"))) return false

        return installedSigners(context).any { fingerprint(it) == expected }
    }
}
