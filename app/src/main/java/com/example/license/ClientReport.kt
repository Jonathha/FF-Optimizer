package com.example.license

import android.content.Context
import android.os.Build
import android.util.Base64
import com.example.BuildConfig
import com.example.security.IntegrityGuard
import com.example.security.SignatureVerifier
import org.bouncycastle.jce.provider.BouncyCastleProvider
import org.json.JSONObject
import java.nio.charset.StandardCharsets
import java.security.KeyFactory
import java.security.MessageDigest
import java.security.SecureRandom
import java.security.spec.MGF1ParameterSpec
import java.security.spec.X509EncodedKeySpec
import javax.crypto.Cipher
import javax.crypto.spec.GCMParameterSpec
import javax.crypto.spec.OAEPParameterSpec
import javax.crypto.spec.PSource
import javax.crypto.spec.SecretKeySpec

/**
 * Relatório de identidade/integridade do APK, cifrado para o Worker.
 *
 * Cada relatório usa uma chave AES-256 e um IV novos (AES-256-GCM), com o desafio do servidor como AAD.
 * A chave AES é protegida com RSA-OAEP (SHA-256, MGF1 SHA-256) usando a chave pública embutida no APK.
 * Só o Worker, que guarda a chave privada, consegue ler o conteúdo.
 *
 * Isto protege o conteúdo no canal; não prova que o APK diz a verdade. A prova de integridade
 * continua vindo da atestação de hardware e da assinatura do dispositivo. O campo `guard` leva o resultado
 * local das verificações de instrumentação: o Worker recusa quando ele indica falha, mas um processo
 * controlado por quem instrumenta pode omiti-lo ou mentir, então ele nunca substitui a validação do
 * servidor (hash/certificado oficiais e atestação).
 */
internal object ClientReport {
    const val PURPOSE_ACTIVATE = "license-activate"
    const val PURPOSE_UPDATE = "app-update"

    private const val REPORT_VERSION = 1
    private const val AES_KEY_BYTES = 32
    private const val GCM_IV_BYTES = 12
    private const val GCM_TAG_BITS = 128
    private val random = SecureRandom()

    fun build(
        context: Context,
        purpose: String,
        licenseKey: String,
        challengeId: String,
        nonce: String,
        devicePublicKey: String
    ): JSONObject {
        val evidence = IntegrityGuard.evaluate(context)
        val plain = JSONObject()
            .put("purpose", purpose)
            .put("challengeId", challengeId)
            .put("nonce", nonce)
            .put("publicKey", devicePublicKey)
            .put("keyDigest", sha256Hex(licenseKey.trim().uppercase()))
            .put("timestamp", System.currentTimeMillis())
            .put("packageName", context.packageName)
            .put("apkSha256", LicenseClient.apkSha256(context))
            .put("releaseCertSha256", SignatureVerifier.certificateSha256(context).orEmpty())
            .put("appVersionCode", BuildConfig.VERSION_CODE)
            .put("appVersionName", BuildConfig.VERSION_NAME)
            .put("androidVersion", Build.VERSION.RELEASE.orEmpty().ifBlank { Build.VERSION.SDK_INT.toString() })
            .put("deviceName", "${Build.MANUFACTURER} ${Build.MODEL}".trim().take(100).ifBlank { "Android" })
            .put(
                "guard",
                JSONObject()
                    .put("v", 1)
                    .put("ok", evidence.trusted)
                    .put("flags", evidence.nativeFlags)
                    .put("hooked", evidence.hooked)
            )
            .put("net", NetworkSignals.collect(context))

        val aesKey = ByteArray(AES_KEY_BYTES).also(random::nextBytes)
        val iv = ByteArray(GCM_IV_BYTES).also(random::nextBytes)
        try {
            val gcm = Cipher.getInstance("AES/GCM/NoPadding")
            gcm.init(Cipher.ENCRYPT_MODE, SecretKeySpec(aesKey, "AES"), GCMParameterSpec(GCM_TAG_BITS, iv))
            gcm.updateAAD("REPORT-V1\n$challengeId".toByteArray(StandardCharsets.UTF_8))
            val ciphertext = gcm.doFinal(plain.toString().toByteArray(StandardCharsets.UTF_8))

            // BouncyCastle evita a diferença de MGF1 do provedor padrão do Android em versões antigas.
            val provider = BouncyCastleProvider()
            val rsa = Cipher.getInstance("RSA/ECB/OAEPPadding", provider)
            rsa.init(
                Cipher.ENCRYPT_MODE,
                reportPublicKey(provider),
                OAEPParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, PSource.PSpecified.DEFAULT)
            )
            val wrappedKey = rsa.doFinal(aesKey)

            return JSONObject()
                .put("v", REPORT_VERSION)
                .put("k", Base64.encodeToString(wrappedKey, Base64.NO_WRAP))
                .put("iv", Base64.encodeToString(iv, Base64.NO_WRAP))
                .put("c", Base64.encodeToString(ciphertext, Base64.NO_WRAP))
        } finally {
            aesKey.fill(0)
        }
    }

    private fun reportPublicKey(provider: BouncyCastleProvider): java.security.PublicKey {
        val body = BuildConfig.REPORT_PUBLIC_KEY.replace(Regex("\\s"), "")
        check(body.isNotEmpty()) { "A chave pública do relatório não foi configurada neste APK." }
        val der = Base64.decode(body, Base64.DEFAULT)
        return KeyFactory.getInstance("RSA", provider).generatePublic(X509EncodedKeySpec(der))
    }

    private fun sha256Hex(text: String): String =
        MessageDigest.getInstance("SHA-256")
            .digest(text.toByteArray(StandardCharsets.UTF_8))
            .joinToString("") { "%02x".format(it) }
}
