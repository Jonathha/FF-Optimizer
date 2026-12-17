package com.example.ui.zayon

import android.content.Context
import android.util.Base64
import com.example.license.DeviceAttestation
import java.security.MessageDigest

/**
 * Identificador do aparelho usado como "ID do jogador" nas telas portadas do Zayon.
 * É exatamente o deviceId que o LicenseClient já calcula para a licença KEY
 * (SHA-256 da chave pública de atestação, Base64 URL-safe) — só que o método lá
 * é privado; aqui ele é exposto para exibição. Não é um ID do Zayon (ZyCore.playerId
 * é nativo e não existe no FF) e não é inventado: é a identidade real do aparelho
 * no servidor de licenças.
 */
object ZayonPlayerId {
    fun deviceFingerprint(context: Context): String {
        return try {
            val publicKey = DeviceAttestation.identity().keyPair.public.encoded
            val digest = MessageDigest.getInstance("SHA-256").digest(publicKey)
            Base64.encodeToString(digest, Base64.URL_SAFE or Base64.NO_WRAP or Base64.NO_PADDING)
        } catch (_: Exception) {
            ""
        }
    }
}
