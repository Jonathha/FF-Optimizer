package com.example.license

import android.content.Context

/**
 * Verificação de acesso. A interface é toda local; não há mais download de pacote remoto.
 * Mantém a exigência de licença salva e de integridade da instalação.
 */
object AppUpdateClient {
    data class Result(val allowed: Boolean, val message: String)

    fun checkLocalAccess(context: Context): Result {
        LicenseStorage.readLicenseKey(context)
            ?: return Result(false, "Licença não encontrada.")
        if (!com.example.security.IntegrityGuard.isTrusted(context)) {
            return Result(false, "Integridade da instalação não confirmada.")
        }
        return Result(true, "")
    }
}
