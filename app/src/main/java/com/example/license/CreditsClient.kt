package com.example.license

import android.content.Context
import android.util.Base64
import com.example.BuildConfig
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import java.nio.charset.StandardCharsets
import java.security.KeyPair
import java.security.Signature

/**
 * Cliente autenticado de créditos do servidor (/api/credits).
 * O saldo real fica armazenado e validado exclusivamente no D1 pelo Worker;
 * o aplicativo nunca calcula ou altera créditos localmente.
 */
object CreditsClient {
    const val ACTION_OPTIMIZE = "optimize"
    const val ACTION_TWEAK_APPLY = "tweak_apply"

    private const val PREFS = "credits_server_cache"
    private const val KEY_BALANCE = "balance"
    private const val KEY_MAX_BALANCE = "max_balance"
    private const val KEY_DISPLAY = "display_balance"
    private const val KEY_UPDATED_AT = "updated_at"

    data class Result(
        val ok: Boolean,
        val balance: Int?,
        val maxBalance: Int?,
        val displayBalance: String,
        val message: String,
        val insufficientCredits: Boolean = false,
        val fromCache: Boolean = false
    )

    internal fun formatDisplayBalance(balance: Int): String =
        if (balance >= 99) "99+" else balance.coerceAtLeast(0).toString()

    internal fun parseServerResponse(
        status: Int,
        json: JSONObject,
        isConsume: Boolean
    ): Result {
        val hasBalance = json.has("balance") && !json.isNull("balance")
        val balance = if (hasBalance) json.optInt("balance", -1).takeIf { it >= 0 } else null
        val maxBalance = json.optInt("maxBalance", 300).takeIf { it > 0 }
        val display = json.optString("displayBalance").ifBlank {
            balance?.let(::formatDisplayBalance).orEmpty()
        }
        val code = json.optString("code")
        val msg = json.optString("message")

        if (status in 200..299 && json.optBoolean("success", false) && balance != null && display.isNotBlank()) {
            return Result(
                ok = true,
                balance = balance,
                maxBalance = maxBalance,
                displayBalance = display,
                message = msg.ifBlank {
                    if (isConsume) "Crédito consumido no servidor." else "Saldo sincronizado com o servidor."
                }
            )
        }

        val insufficient = status == 402 || code == "INSUFFICIENT_CREDITS"
        return Result(
            ok = false,
            balance = balance,
            maxBalance = maxBalance,
            displayBalance = display.ifBlank { "Indisponível" },
            message = msg.ifBlank {
                if (insufficient) "Créditos insuficientes para executar esta operação."
                else "Não foi possível validar o saldo no servidor (HTTP $status)."
            },
            insufficientCredits = insufficient
        )
    }

    fun readCached(context: Context): Result? {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        if (!prefs.contains(KEY_BALANCE)) return null
        val balance = prefs.getInt(KEY_BALANCE, -1)
        if (balance < 0) return null
        val maxBalance = prefs.getInt(KEY_MAX_BALANCE, 300)
        val display = prefs.getString(KEY_DISPLAY, null)?.takeIf { it.isNotBlank() }
            ?: formatDisplayBalance(balance)
        return Result(
            ok = true,
            balance = balance,
            maxBalance = maxBalance,
            displayBalance = display,
            message = "Último saldo confirmado pelo servidor.",
            fromCache = true
        )
    }

    private fun saveCache(context: Context, result: Result) {
        val bal = result.balance ?: return
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit()
            .putInt(KEY_BALANCE, bal)
            .putInt(KEY_MAX_BALANCE, result.maxBalance ?: 300)
            .putString(KEY_DISPLAY, result.displayBalance)
            .putLong(KEY_UPDATED_AT, System.currentTimeMillis())
            .apply()
    }

    fun fetchBalance(context: Context): Result =
        executeSignedRequest(context, "/api/credits/balance", JSONObject(), isConsume = false)

    fun consume(context: Context, action: String, target: String? = null): Result {
        val extra = JSONObject().put("action", action)
        if (!target.isNullOrBlank()) extra.put("target", target.take(120))
        return executeSignedRequest(context, "/api/credits/consume", extra, isConsume = true)
    }

    private fun executeSignedRequest(
        context: Context,
        path: String,
        extra: JSONObject,
        isConsume: Boolean
    ): Result {
        val licenseKey = LicenseStorage.readLicenseKey(context)
            ?: return Result(false, null, null, "Sem licença", "Ative uma chave válida primeiro.")
        if (!com.example.security.IntegrityGuard.isTrusted(context)) {
            return Result(false, null, null, "Bloqueado", "Integridade da instalação não confirmada.")
        }
        return try {
            val identity = DeviceAttestation.identity()
            val pair = identity.keyPair
            val publicKey = Base64.encodeToString(
                pair.public.encoded,
                Base64.URL_SAFE or Base64.NO_WRAP or Base64.NO_PADDING
            )
            val challenge = postJson(
                "/api/credits/challenge",
                JSONObject().put("publicKey", publicKey)
            )
            if (challenge.first !in 200..299) {
                val msg = challenge.second.optString("message", "Falha ao obter desafio de créditos.")
                return fallbackOrError(context, isConsume, msg)
            }
            val nonce = challenge.second.getString("nonce")
            val challengeId = challenge.second.getString("challengeId")
            val session = DeviceAttestation.sessionIdentity(nonce)
            try {
                val sessionPublicKey = Base64.encodeToString(
                    session.keyPair.public.encoded,
                    Base64.URL_SAFE or Base64.NO_WRAP or Base64.NO_PADDING
                )
                val body = JSONObject()
                    .put("key", licenseKey)
                    .put("publicKey", sessionPublicKey)
                    .put("identityPublicKey", publicKey)
                    .put("identityProofSignature", createIdentityProof(pair, challengeId, nonce, sessionPublicKey))
                    .put("challengeId", challengeId)
                    .put("proofSignature", createProof(session.keyPair, challengeId, nonce, sessionPublicKey))
                    .put("attestationChain", session.chain)
                    .put("identityAttestationChain", identity.chain)
                    .put(
                        "report",
                        ClientReport.build(
                            context,
                            ClientReport.PURPOSE_UPDATE,
                            licenseKey,
                            challengeId,
                            nonce,
                            sessionPublicKey
                        )
                    )
                val keys = extra.keys()
                while (keys.hasNext()) {
                    val key = keys.next()
                    body.put(key, extra.get(key))
                }
                val response = postJson(path, body)
                val parsed = parseServerResponse(response.first, response.second, isConsume)
                if (parsed.balance != null) saveCache(context, parsed)
                parsed
            } finally {
                DeviceAttestation.deleteSession(session)
            }
        } catch (error: Exception) {
            fallbackOrError(
                context,
                isConsume,
                error.message ?: "Sem conexão com o servidor de créditos."
            )
        }
    }

    private fun fallbackOrError(context: Context, isConsume: Boolean, errorMessage: String): Result {
        if (!isConsume) {
            readCached(context)?.let { cached ->
                return cached.copy(message = "Offline — último saldo verificado (${cached.balance}/${cached.maxBalance ?: 300})")
            }
        }
        return Result(
            ok = false,
            balance = null,
            maxBalance = null,
            displayBalance = "Indisponível",
            message = errorMessage
        )
    }

    private fun createProof(pair: KeyPair, id: String, nonce: String, publicKey: String): String {
        val message = "LICENSE-PROOF-V1\n$id\n$nonce\n$publicKey"
        val signer = Signature.getInstance("SHA256withECDSA")
        signer.initSign(pair.private)
        signer.update(message.toByteArray(StandardCharsets.UTF_8))
        return Base64.encodeToString(derToP1363(signer.sign()), Base64.URL_SAFE or Base64.NO_WRAP or Base64.NO_PADDING)
    }

    private fun createIdentityProof(pair: KeyPair, id: String, nonce: String, sessionPublicKey: String): String {
        val message = "LICENSE-IDENTITY-BIND-V1\n$id\n$nonce\n$sessionPublicKey"
        val signer = Signature.getInstance("SHA256withECDSA")
        signer.initSign(pair.private)
        signer.update(message.toByteArray(StandardCharsets.UTF_8))
        return Base64.encodeToString(derToP1363(signer.sign()), Base64.URL_SAFE or Base64.NO_WRAP or Base64.NO_PADDING)
    }

    private fun postJson(path: String, body: JSONObject): Pair<Int, JSONObject> {
        val base = BuildConfig.LICENSE_API_BASE_URL.trimEnd('/')
        if (base.isBlank()) throw IllegalStateException("URL do Worker não configurada.")
        val connection = (URL(base + path).openConnection() as HttpURLConnection).apply {
            connectTimeout = 15_000
            readTimeout = 30_000
            requestMethod = "POST"
            doOutput = true
            setRequestProperty("Content-Type", "application/json")
            setRequestProperty("Accept", "application/json")
        }
        return try {
            connection.outputStream.use { it.write(body.toString().toByteArray(StandardCharsets.UTF_8)) }
            val status = connection.responseCode
            val stream = if (status in 200..299) connection.inputStream else connection.errorStream
            val text = stream?.bufferedReader()?.use { it.readText() }.orEmpty()
            status to runCatching { JSONObject(text) }.getOrDefault(JSONObject())
        } finally {
            connection.disconnect()
        }
    }

    private fun derToP1363(der: ByteArray): ByteArray {
        if (der.size == 64) return der
        var offset = 0
        require(der[offset++].toInt() == 0x30)
        val sequenceLength = der[offset++].toInt() and 0xff
        require(sequenceLength == der.size - offset)
        fun readInteger(): ByteArray {
            require(der[offset++].toInt() == 0x02)
            val length = der[offset++].toInt() and 0xff
            val value = der.copyOfRange(offset, offset + length)
            offset += length
            return value.dropWhile { it == 0.toByte() }.toByteArray()
        }
        val r = readInteger()
        val s = readInteger()
        require(r.size <= 32 && s.size <= 32)
        return ByteArray(64).also {
            System.arraycopy(r, 0, it, 32 - r.size, r.size)
            System.arraycopy(s, 0, it, 64 - s.size, s.size)
        }
    }
}
