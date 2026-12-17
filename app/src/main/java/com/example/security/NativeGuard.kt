package com.example.security

import java.security.SecureRandom

/**
 * Ponte JNI para as verificações nativas (registradas dinamicamente em JNI_OnLoad).
 *
 * O nativo não devolve um boolean: devolve um cookie que depende de um nonce novo a cada chamada e de uma
 * semente aleatória do processo entregue em [nativeInit]. Forçar o retorno para "verdadeiro" ou repetir um
 * valor capturado não confere; quem hookeia precisa reproduzir a conta a cada chamada. Isso eleva o custo,
 * mas não é prova absoluta: código no próprio processo ainda pode trocar quem consome o resultado. Por isso
 * o Worker segue como autoridade final da autorização.
 */
internal object NativeGuard {
    const val FLAG_UNAVAILABLE = -1

    class Result(val trusted: Boolean, val flags: Int, val forged: Boolean)

    private val random = SecureRandom()
    private val seed: Long = random.nextLong()

    private val libraryLoaded: Boolean = runCatching {
        System.loadLibrary("integrity_guard")
    }.isSuccess

    // Falha fechada: sem biblioteca ou sem inicialização, nada é considerado confiável.
    private val initialized: Boolean = libraryLoaded && runCatching { nativeInit(seed) }.isSuccess

    /** Avalia o ambiente. Duas chamadas com nonces distintos: um retorno fixo forjado não confere nas duas. */
    fun evaluate(signatureValid: Boolean): Result {
        if (!initialized) return Result(false, FLAG_UNAVAILABLE, false)
        var trusted = signatureValid
        var forged = false
        repeat(2) {
            val nonce = random.nextLong()
            val cookie = runCatching { nativeEvaluate(nonce, signatureValid) }.getOrNull()
            when (cookie) {
                null -> trusted = false
                expectedCookie(seed, nonce, 1L) -> Unit
                expectedCookie(seed, nonce, 0L) -> trusted = false
                else -> { trusted = false; forged = true }
            }
        }
        val flags = runCatching { nativeFlags() }.getOrDefault(FLAG_UNAVAILABLE)
        return Result(trusted, flags, forged)
    }

    fun isTrusted(signatureValid: Boolean): Boolean = evaluate(signatureValid).trusted

    // Mesma conta de integrity_guard.cpp (cookie): SplitMix64 sobre semente, nonce e veredito.
    private val MIX_A = 0xBF58476D1CE4E5B9UL.toLong()
    private val MIX_B = 0x94D049BB133111EBUL.toLong()
    private val SEED_SALT = 0x9E3779B97F4A7C15UL.toLong()
    private val OK_SALT = 0xD1B54A32D192ED03UL.toLong()

    private fun fmix(value: Long): Long {
        var z = value
        z = (z xor (z ushr 30)) * MIX_A
        z = (z xor (z ushr 27)) * MIX_B
        return z xor (z ushr 31)
    }

    internal fun expectedCookie(seed: Long, nonce: Long, ok: Long): Long {
        var h = fmix(seed xor SEED_SALT)
        h = fmix(h xor nonce)
        return fmix(h xor (ok + OK_SALT))
    }

    private external fun nativeInit(seed: Long)
    private external fun nativeEvaluate(nonce: Long, signatureValid: Boolean): Long
    private external fun nativeFlags(): Int
}
