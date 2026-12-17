package com.example.license

import android.content.Context
import android.util.Base64
import com.example.BuildConfig
import org.bouncycastle.jce.provider.BouncyCastleProvider
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader
import java.net.HttpURLConnection
import java.net.URL
import java.nio.charset.StandardCharsets
import java.security.KeyFactory
import java.security.KeyPair
import java.security.KeyStore
import java.security.MessageDigest
import java.security.PrivateKey
import java.security.Signature
import java.security.spec.X509EncodedKeySpec
import java.text.SimpleDateFormat
import java.util.Locale
import java.util.TimeZone

object LicenseClient {
    private const val DEVICE_KEY_ALIAS = "ffoptimizer_license_device_v1"
    private const val API_TIMEOUT_MS = 12_000

    private const val OFFLINE_MARKER = "__offline__"
    private const val OFFLINE_MESSAGE = "Sem conexão com a internet."
    private const val LOOKUP_TIMEOUT_MESSAGE = "O servidor demorou para responder. Tente novamente."
    private const val LOOKUP_SERVER_ERROR_MESSAGE = "O servidor está com instabilidade no momento. Tente novamente em instantes."
    private const val LOOKUP_UNEXPECTED_MESSAGE = "Resposta inesperada do servidor. Tente novamente em instantes."

    data class ActivationResult(
        val success: Boolean,
        val message: String,
        val offline: Boolean = false,
        val rejected: Boolean = false
    )

    /**
     * Resultado da consulta de existência da KEY. Não autoriza nada: apenas decide se vale iniciar a
     * verificação completa, que continua sendo a única fonte de autorização. Só [Status.Exists] segue
     * para ela; [Status.Unavailable] (timeout, erro do servidor ou resposta inesperada) traz a própria
     * mensagem e interrompe o fluxo.
     */
    data class KeyLookup(val status: Status, val message: String = "") {
        enum class Status { Exists, NotFound, Offline, Failed, Unavailable }
    }

    private fun isNetworkError(error: Throwable): Boolean =
        error is java.net.UnknownHostException ||
            error is java.net.ConnectException ||
            error is java.net.SocketTimeoutException ||
            error is java.net.SocketException

    /** Valida só localmente (assinatura, dispositivo, validade e chave) o grant salvo, sem rede. */
    fun hasValidCachedGrant(context: Context): Boolean {
        val key = LicenseStorage.readLicenseKey(context) ?: return false
        val grant = LicenseStorage.readSignedGrant(context)?.takeIf { it.isNotBlank() } ?: return false
        if (verifyGrantError(context, grant) != null) return false
        return runCatching { decodePayload(grant).optString("key") == key }.getOrDefault(false)
    }

    /** Consulta somente se a KEY existe no banco do Worker (POST /api/keys/exists). */
    fun keyExists(licenseKey: String): KeyLookup {
        val cleanKey = licenseKey.trim().uppercase()
        if (cleanKey.isBlank() || cleanKey.length > 100) {
            return KeyLookup(KeyLookup.Status.Failed, "Informe uma chave válida.")
        }
        var httpStatus = 0
        return try {
            val response = postJson("/api/keys/exists", JSONObject().put("key", cleanKey)) { httpStatus = it }
            when {
                response.optBoolean("success") && response.has("exists") ->
                    if (response.optBoolean("exists")) KeyLookup(KeyLookup.Status.Exists)
                    else KeyLookup(KeyLookup.Status.NotFound, "Chave não encontrada. Confira os caracteres e tente novamente.")
                response.has("success") && !response.optBoolean("success") ->
                    KeyLookup(
                        KeyLookup.Status.Failed,
                        response.optString("message").takeIf { it.isNotBlank() }
                            ?: "Não foi possível consultar a chave agora. Tente novamente."
                    )
                else -> KeyLookup(KeyLookup.Status.Unavailable, unavailableMessage(httpStatus))
            }
        } catch (error: Exception) {
            when {
                error is java.net.SocketTimeoutException ->
                    KeyLookup(KeyLookup.Status.Unavailable, LOOKUP_TIMEOUT_MESSAGE)
                isNetworkError(error) -> KeyLookup(KeyLookup.Status.Offline, OFFLINE_MESSAGE)
                else -> KeyLookup(KeyLookup.Status.Unavailable, unavailableMessage(httpStatus))
            }
        }
    }

    private fun unavailableMessage(httpStatus: Int): String =
        if (httpStatus >= 500) LOOKUP_SERVER_ERROR_MESSAGE else LOOKUP_UNEXPECTED_MESSAGE

    fun restoreResult(context: Context, onProgress: (Int, String) -> Unit = { _, _ -> }): ActivationResult {
        val key = LicenseStorage.readLicenseKey(context)
            ?: return ActivationResult(false, "Nenhuma chave de licença foi salva neste dispositivo.")
        // A cached grant proves a previous authorization, not the current server status.
        // Revalidate on every cold start so revoked licenses cannot be restored offline.
        val result = activate(context, key, onProgress)
        if (result.rejected) LicenseStorage.clearGrant(context)
        return result
    }

    fun restore(context: Context): Boolean = restoreResult(context).success

    fun refresh(context: Context): Boolean = refreshResult(context).success

    fun refreshResult(context: Context): ActivationResult {
        val key = LicenseStorage.readLicenseKey(context)
            ?: return ActivationResult(false, "Nenhuma chave de licença foi salva neste dispositivo.")
        val cachedGrant = LicenseStorage.readSignedGrant(context)
        if (!cachedGrant.isNullOrBlank() && verifyGrantError(context, cachedGrant) == null) {
            val payload = decodePayload(cachedGrant)
            if (payload.optString("key") == key &&
                payload.optLong("refreshAfter", 0L) > System.currentTimeMillis()) {
                return ActivationResult(true, "")
            }
        }
        val result = activate(context, key)
        if (result.rejected) LicenseStorage.clearGrant(context)
        return result
    }

    fun activate(
        context: Context,
        licenseKey: String,
        onProgress: (Int, String) -> Unit = { _, _ -> }
    ): ActivationResult {
        val cleanKey = licenseKey.trim().uppercase()
        if (cleanKey.isBlank() || cleanKey.length > 100) return ActivationResult(false, "Informe uma chave válida.")
        var sessionIdentity: DeviceAttestation.Identity? = null
        return try {
            onProgress(5, "Conferindo a configuração criptográfica do servidor")
            val signingError = verifyWorkerSigningKey()
            if (signingError == OFFLINE_MARKER) return ActivationResult(false, OFFLINE_MESSAGE, offline = true)
            if (signingError != null) return ActivationResult(false, signingError)
            onProgress(8, "Preparando identidade segura do dispositivo")
            val identity = DeviceAttestation.identity()
            val pair = identity.keyPair
            val publicKey = Base64.encodeToString(pair.public.encoded, Base64.URL_SAFE or Base64.NO_WRAP or Base64.NO_PADDING)
            onProgress(22, "Solicitando desafio de segurança")
            val challenge = postJson("/api/keys/challenge", JSONObject().put("publicKey", publicKey))
            if (!challenge.optBoolean("success")) {
                return ActivationResult(false, challenge.optString("message", "Não foi possível iniciar a ativação."))
            }

            onProgress(36, "Confirmando identidade criptográfica")
            val challengeId = challenge.getString("challengeId")
            val nonce = challenge.getString("nonce")
            val session = DeviceAttestation.sessionIdentity(nonce).also { sessionIdentity = it }
            val sessionPublicKey = Base64.encodeToString(
                session.keyPair.public.encoded, Base64.URL_SAFE or Base64.NO_WRAP or Base64.NO_PADDING
            )
            val message = "LICENSE-PROOF-V1\n$challengeId\n$nonce\n$sessionPublicKey"
            val signer = Signature.getInstance("SHA256withECDSA")
            signer.initSign(session.keyPair.private)
            signer.update(message.toByteArray(StandardCharsets.UTF_8))
            val proofSignature = derToP1363(signer.sign())
            val identityMessage = "LICENSE-IDENTITY-BIND-V1\n$challengeId\n$nonce\n$sessionPublicKey"
            val identitySigner = Signature.getInstance("SHA256withECDSA")
            identitySigner.initSign(pair.private)
            identitySigner.update(identityMessage.toByteArray(StandardCharsets.UTF_8))
            val identityProof = derToP1363(identitySigner.sign())

            onProgress(45, "Atestando hardware e integridade do aplicativo")
            val report = ClientReport.build(
                context, ClientReport.PURPOSE_ACTIVATE, cleanKey, challengeId, nonce, sessionPublicKey
            )
            val requestBody = JSONObject()
                .put("key", cleanKey)
                .put("publicKey", sessionPublicKey)
                .put("identityPublicKey", publicKey)
                .put("identityProofSignature", Base64.encodeToString(identityProof, Base64.URL_SAFE or Base64.NO_WRAP or Base64.NO_PADDING))
                .put("challengeId", challengeId)
                .put("proofSignature", Base64.encodeToString(proofSignature, Base64.URL_SAFE or Base64.NO_WRAP or Base64.NO_PADDING))
                .put("attestationChain", session.chain)
                .put("identityAttestationChain", identity.chain)
                .put("report", report)

            // Prova de continuidade da identidade antiga. O Worker só migra o HWID
            // se ele já estiver registrado nesta mesma KEY; ela não substitui a nova atestação.
            getExistingLegacyDeviceKeyPair()?.let { legacyPair ->
                val legacyPublicKey = Base64.encodeToString(
                    legacyPair.public.encoded,
                    Base64.URL_SAFE or Base64.NO_WRAP or Base64.NO_PADDING
                )
                val legacyMessage = "LICENSE-LEGACY-MIGRATION-V1\n$challengeId\n$nonce\n$legacyPublicKey\n$sessionPublicKey"
                val legacySigner = Signature.getInstance("SHA256withECDSA")
                legacySigner.initSign(legacyPair.private)
                legacySigner.update(legacyMessage.toByteArray(StandardCharsets.UTF_8))
                requestBody
                    .put("legacyPublicKey", legacyPublicKey)
                    .put(
                        "legacyProofSignature",
                        Base64.encodeToString(derToP1363(legacySigner.sign()), Base64.URL_SAFE or Base64.NO_WRAP or Base64.NO_PADDING)
                    )
            }

            onProgress(54, "Validando licença e registrando dispositivo")
            val response = postJson("/api/keys/verify", requestBody)
            onProgress(72, "Conferindo autorização assinada pelo servidor")
            val signedToken = response.optString("signedToken")
            if (!response.optBoolean("valid") || signedToken.isBlank()) {
                return ActivationResult(
                    false,
                    response.optString("message").takeIf { it.isNotBlank() }
                        ?: "O servidor não confirmou a licença. Nenhuma autorização foi salva.",
                    rejected = response.has("valid") && !response.optBoolean("valid")
                )
            }
            val verificationError = verifyGrantError(context, signedToken)
            if (verificationError != null) return ActivationResult(false, verificationError)
            onProgress(91, "Salvando autorização neste dispositivo")
            LicenseStorage.save(context, cleanKey, signedToken)
            ActivationResult(true, response.optString("message", "Licença ativada com sucesso."))
        } catch (error: Exception) {
            if (isNetworkError(error)) ActivationResult(false, OFFLINE_MESSAGE, offline = true)
            else ActivationResult(false, error.message ?: "Falha de comunicação com o servidor.")
        } finally {
            sessionIdentity?.let(DeviceAttestation::deleteSession)
        }
    }

    private fun verifyWorkerSigningKey(): String? {
        val base = BuildConfig.LICENSE_API_BASE_URL.trimEnd('/')
        if (base.isBlank()) return "URL do serviço de licenças não configurada."
        val connection = (URL("$base/api/system/signing-check").openConnection() as HttpURLConnection).apply {
            requestMethod = "GET"
            connectTimeout = API_TIMEOUT_MS
            readTimeout = API_TIMEOUT_MS
            setRequestProperty("Accept", "application/json")
        }
        return try {
            val status = connection.responseCode
            if (status == 404) return "Worker desatualizado: falta o endpoint de conferência da assinatura Ed25519. Atualize o Worker antes de ativar a licença."
            val stream = if (status in 200..299) connection.inputStream else connection.errorStream
            val responseText = stream?.bufferedReader()?.use { it.readText() }.orEmpty()
            if (status !in 200..299) {
                return "Não foi possível conferir a chave de assinatura do Worker (HTTP $status). Tente novamente mais tarde."
            }
            val token = JSONObject(responseText).optString("signedToken")
            val parts = token.split(".")
            if (parts.size != 2) return "O Worker retornou uma prova de assinatura inválida."
            val payloadBytes = Base64.decode(parts[0], Base64.URL_SAFE or Base64.NO_WRAP or Base64.NO_PADDING)
            val signatureBytes = Base64.decode(parts[1], Base64.URL_SAFE or Base64.NO_WRAP or Base64.NO_PADDING)
            val pem = BuildConfig.LICENSE_SIGNING_PUBLIC_KEY
                .replace("\\n", "\n")
                .replace("-----BEGIN PUBLIC KEY-----", "")
                .replace("-----END PUBLIC KEY-----", "")
                .replace(Regex("\\s"), "")
            if (pem.isBlank()) return "A chave pública Ed25519 não está configurada neste APK."
            val decoded = Base64.decode(pem, Base64.DEFAULT)
            val x509 = if (decoded.size == 32) {
                byteArrayOf(
                    0x30, 0x2a, 0x30, 0x05, 0x06, 0x03,
                    0x2b, 0x65, 0x70, 0x03, 0x21, 0x00
                ) + decoded
            } else {
                if (decoded.size != 44) return "A chave pública Ed25519 deste APK tem tamanho inválido."
                decoded
            }
            val key = KeyFactory.getInstance("Ed25519", BouncyCastleProvider())
                .generatePublic(X509EncodedKeySpec(x509))
            val verifier = Signature.getInstance("Ed25519", BouncyCastleProvider())
            verifier.initVerify(key)
            verifier.update(payloadBytes)
            if (!verifier.verify(signatureBytes)) {
                return "A chave pública deste APK NÃO corresponde à chave privada do Worker. A ativação foi interrompida antes de cadastrar o dispositivo. O administrador precisa alinhar LICENSE_SIGNING_PUBLIC_KEY com KEY_SIGNING_SECRET."
            }
            val payload = JSONObject(String(payloadBytes, StandardCharsets.UTF_8))
            if (payload.optString("purpose") != "license-signing-self-check-v1") {
                return "A prova de assinatura do Worker não corresponde ao protocolo esperado."
            }
            null
        } catch (error: Exception) {
            if (isNetworkError(error)) OFFLINE_MARKER
            else "Falha ao conferir a assinatura do Worker: ${error.message ?: "erro criptográfico"}."
        } finally {
            connection.disconnect()
        }
    }

    internal fun apkSha256(context: Context): String {
        val apk = java.io.File(context.applicationInfo.sourceDir)
        val digest = MessageDigest.getInstance("SHA-256")
        apk.inputStream().buffered().use { input ->
            val buffer = ByteArray(32 * 1024)
            while (true) {
                val count = input.read(buffer)
                if (count < 0) break
                digest.update(buffer, 0, count)
            }
        }
        return digest.digest().joinToString("") { "%02x".format(it) }
    }

    private fun getOrCreateDeviceKeyPair(): KeyPair = DeviceAttestation.identity().keyPair

    private fun getExistingLegacyDeviceKeyPair(): KeyPair? {
        val store = KeyStore.getInstance("AndroidKeyStore").apply { load(null) }
        if (!store.containsAlias(DEVICE_KEY_ALIAS)) return null
        val certificate = store.getCertificate(DEVICE_KEY_ALIAS) ?: return null
        val privateKey = store.getKey(DEVICE_KEY_ALIAS, null) as? PrivateKey ?: return null
        return KeyPair(certificate.publicKey, privateKey)
    }

    private fun deviceId(context: Context): String {
        val publicKey = getOrCreateDeviceKeyPair().public.encoded
        val digest = MessageDigest.getInstance("SHA-256").digest(publicKey)
        return Base64.encodeToString(digest, Base64.URL_SAFE or Base64.NO_WRAP or Base64.NO_PADDING)
    }

    private fun verifyGrantError(context: Context, token: String): String? {
        return try {
            val parts = token.split(".")
            if (parts.size != 2) return "O servidor retornou um token de autorização malformado."
            val payloadBytes = Base64.decode(parts[0], Base64.URL_SAFE or Base64.NO_WRAP or Base64.NO_PADDING)
            val signatureBytes = Base64.decode(parts[1], Base64.URL_SAFE or Base64.NO_WRAP or Base64.NO_PADDING)
            val pem = BuildConfig.LICENSE_SIGNING_PUBLIC_KEY
                .replace("\\n", "\n")
                .replace("-----BEGIN PUBLIC KEY-----", "")
                .replace("-----END PUBLIC KEY-----", "")
                .replace(Regex("\\s"), "")
            if (pem.isBlank()) return "A chave pública de assinatura não foi configurada neste APK."
            val decodedPublicKey = Base64.decode(pem, Base64.DEFAULT)
            val x509PublicKey = if (decodedPublicKey.size == 32) {
                byteArrayOf(
                    0x30, 0x2a, 0x30, 0x05, 0x06, 0x03,
                    0x2b, 0x65, 0x70, 0x03, 0x21, 0x00
                ) + decodedPublicKey
            } else {
                if (decodedPublicKey.size != 44) {
                    return "A chave pública Ed25519 deste APK possui tamanho inválido."
                }
                decodedPublicKey
            }
            val provider = BouncyCastleProvider()
            val verificationKey = KeyFactory.getInstance("Ed25519", provider)
                .generatePublic(X509EncodedKeySpec(x509PublicKey))
            val verifier = Signature.getInstance("Ed25519", provider)
            verifier.initVerify(verificationKey)
            verifier.update(payloadBytes)
            if (!verifier.verify(signatureBytes)) {
                return "O servidor aceitou a chave e registrou o dispositivo, mas a assinatura de autorização não corresponde à chave pública deste APK. O administrador precisa conferir a configuração Ed25519 do Worker."
            }

            val payload = JSONObject(String(payloadBytes, StandardCharsets.UTF_8))
            if (payload.optInt("version") != 2 || !payload.optBoolean("authorized")) {
                return "O servidor assinou uma autorização em formato incompatível com este APK."
            }
            if (payload.optString("deviceId") != deviceId(context)) {
                return "A autorização recebida pertence a outro dispositivo. Nenhum acesso foi liberado."
            }
            if (!grantNotExpired(token)) {
                return "A autorização recebida já expirou ou contém uma data de validade inválida."
            }
            null
        } catch (error: Exception) {
            "Não foi possível verificar a autorização assinada pelo servidor: ${error.message ?: "erro criptográfico"}."
        }
    }

    private fun grantNotExpired(token: String): Boolean = runCatching {
        val expiry = decodePayload(token).optString("expiresAt")
        if (expiry.isBlank()) return@runCatching false
        val parser = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US).apply {
            timeZone = TimeZone.getTimeZone("UTC")
        }
        (parser.parse(expiry)?.time ?: 0L) > System.currentTimeMillis()
    }.getOrDefault(false)

    private fun decodePayload(token: String): JSONObject {
        val bytes = Base64.decode(token.substringBefore("."), Base64.URL_SAFE or Base64.NO_WRAP or Base64.NO_PADDING)
        return JSONObject(String(bytes, StandardCharsets.UTF_8))
    }

    private fun postJson(path: String, body: JSONObject, onStatus: ((Int) -> Unit)? = null): JSONObject {
        val base = BuildConfig.LICENSE_API_BASE_URL.trimEnd('/')
        if (base.isBlank()) throw IllegalStateException("URL do serviço de licenças não configurada.")
        val connection = (URL("$base$path").openConnection() as HttpURLConnection).apply {
            requestMethod = "POST"
            connectTimeout = API_TIMEOUT_MS
            readTimeout = API_TIMEOUT_MS
            doOutput = true
            setRequestProperty("Content-Type", "application/json")
            setRequestProperty("Accept", "application/json")
        }
        try {
            connection.outputStream.use { it.write(body.toString().toByteArray(StandardCharsets.UTF_8)) }
            val status = connection.responseCode
            onStatus?.invoke(status)
            val stream = if (status in 200..299) connection.inputStream else connection.errorStream
            val text = BufferedReader(InputStreamReader(stream, StandardCharsets.UTF_8)).use { it.readText() }
            return JSONObject(text)
        } finally {
            connection.disconnect()
        }
    }

    private fun derToP1363(der: ByteArray): ByteArray {
        if (der.size == 64) return der
        var offset = 0
        require(der[offset++].toInt() == 0x30) { "Assinatura ECDSA inválida." }
        val sequenceLength = der[offset++].toInt() and 0xff
        require(sequenceLength == der.size - offset) { "Assinatura ECDSA inválida." }
        fun readInteger(): ByteArray {
            require(der[offset++].toInt() == 0x02) { "Assinatura ECDSA inválida." }
            val length = der[offset++].toInt() and 0xff
            val value = der.copyOfRange(offset, offset + length)
            offset += length
            return value.dropWhile { it == 0.toByte() }.toByteArray()
        }
        val r = readInteger()
        val s = readInteger()
        require(r.size <= 32 && s.size <= 32) { "Assinatura ECDSA inválida." }
        return ByteArray(64).also {
            System.arraycopy(r, 0, it, 32 - r.size, r.size)
            System.arraycopy(s, 0, it, 64 - s.size, s.size)
        }
    }
}
