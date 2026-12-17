package com.example.license

import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import android.util.Base64
import org.json.JSONArray
import java.security.KeyPair
import java.security.KeyPairGenerator
import java.security.KeyStore
import java.security.MessageDigest
import java.security.PrivateKey
import java.security.spec.ECGenParameterSpec

/** Identidade estável e chaves de sessão atestadas pelo Android Keystore. */
object DeviceAttestation {
    private const val ALIAS = "ffoptimizer_license_device_attested_v2"
    private val CHALLENGE = sha256("FF-OPTIMIZER-DEVICE-ATTESTATION-V2".toByteArray())

    data class Identity(val keyPair: KeyPair, val chain: JSONArray, val temporaryAlias: String? = null)

    /** Identidade estável usada para vincular a licença ao mesmo dispositivo. */
    fun identity(): Identity = loadOrCreate(ALIAS, CHALLENGE, temporary = false)

    /**
     * Chave descartável cuja atestação é vinculada ao nonce recém-emitido pelo Worker.
     * A chave estável assina o vínculo entre sua identidade e esta chave de sessão.
     */
    fun sessionIdentity(nonce: String): Identity {
        require(nonce.matches(Regex("[a-f0-9]{64}"))) { "Desafio de sessão inválido." }
        val challenge = sha256("FF-OPTIMIZER-SESSION-ATTESTATION-V1\n$nonce".toByteArray())
        val aliasSuffix = sha256(nonce.toByteArray()).joinToString("") { "%02x".format(it) }.take(24)
        val alias = "ffoptimizer_session_$aliasSuffix"
        return loadOrCreate(alias, challenge, temporary = true)
    }

    fun deleteSession(identity: Identity) {
        identity.temporaryAlias?.let { alias ->
            runCatching { KeyStore.getInstance("AndroidKeyStore").apply { load(null); deleteEntry(alias) } }
        }
    }

    private fun loadOrCreate(alias: String, challenge: ByteArray, temporary: Boolean): Identity {
        val store = KeyStore.getInstance("AndroidKeyStore").apply { load(null) }
        if (temporary && store.containsAlias(alias)) store.deleteEntry(alias)
        if (!store.containsAlias(alias)) {
            KeyPairGenerator.getInstance(KeyProperties.KEY_ALGORITHM_EC, "AndroidKeyStore").apply {
                initialize(
                    KeyGenParameterSpec.Builder(alias, KeyProperties.PURPOSE_SIGN)
                        .setAlgorithmParameterSpec(ECGenParameterSpec("secp256r1"))
                        .setDigests(KeyProperties.DIGEST_SHA256)
                        .setAttestationChallenge(challenge)
                        .build()
                )
            }.generateKeyPair()
        }
        val certificate = store.getCertificate(alias)
            ?: throw IllegalStateException("Identidade atestada do dispositivo indisponível.")
        val privateKey = store.getKey(alias, null) as? PrivateKey
            ?: throw IllegalStateException("Chave privada atestada do dispositivo indisponível.")
        val certificates = store.getCertificateChain(alias)
        if (certificates == null || certificates.size < 2) {
            throw IllegalStateException("Este dispositivo não oferece atestação de hardware.")
        }
        if (!certificate.publicKey.encoded.contentEquals(certificates[0].publicKey.encoded)) {
            throw IllegalStateException("A cadeia de atestação não corresponde à identidade do dispositivo.")
        }
        val chain = JSONArray().apply {
            certificates.forEach { put(Base64.encodeToString(it.encoded, Base64.NO_WRAP)) }
        }
        return Identity(KeyPair(certificate.publicKey, privateKey), chain, if (temporary) alias else null)
    }

    private fun sha256(value: ByteArray): ByteArray = MessageDigest.getInstance("SHA-256").digest(value)
}
