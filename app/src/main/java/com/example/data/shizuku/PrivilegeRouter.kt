package com.example.data.shizuku

import android.content.Context
import com.example.ui.zayon.RootShellBackend

/**
 * Roteador mínimo de execução privilegiada: Root > Shizuku. A perna ADB
 * está AUSENTE — não é o PrivilegeManager da origem (ele continua pendente
 * da lib ADB; ver decisão abaixo).
 *
 * Contratos preservados da origem (APP-Guarly PrivilegeManager.java):
 * - Ordem de seleção de n(): Root (confirmado) > Shizuku (conectado) > ADB.
 * - Fallback de l(): cada comando tenta os backends disponíveis em ordem;
 *   um backend que devolve -1 (sessão/timeout) cai para o próximo.
 * - Nome do backend ativo de a(): "Root" / "Shizuku" / null.
 * - Confirmação de root de n1 caso 2: b("id -u") tem de devolver exit 0
 *   e stdout "0" antes de o Root ser considerado disponível.
 * - Opt-in de root de PrivilegeManager.<init> + r1 caso 0: SharedPreferences
 *   "zayon_access" / "root_ok".
 *
 * Perna Shizuku: delega 1:1 para o ShizukuManager/ShizukuProcessHelper que o
 * FF já tem — NÃO duplica o ShizukuShellBackend da origem. Erros,
 * timeouts e o CommandResult chegam ao chamador exatamente como antes.
 *
 * Perna Root: RootShellBackend (sessão "su" persistente). INERTE até
 * decisão de produto + UI de opt-in: nada no FF escreve "root_ok" hoje,
 * então isRootAvailable() é sempre falso e todo comando vai para o
 * Shizuku, com comportamento idêntico ao anterior. Ativar o caminho "su"
 * sem essa decisão está fora do escopo desta frente.
 *
 * Limites honestos (não simulados):
 * - A perna Root ignora [timeoutMs]: RootShellBackend.b() tem timeout
 *   interno fixo de 30 s. Um comando longo via Root devolve -1 aos 30 s e
 *   cai para o Shizuku com o timeout pedido (mais lento, resultado certo).
 * - A perna Root descarta o stderr (RootShellBackend.b() só devolve
 *   stdout); o CommandResult sai com stderr vazio e isSuccess = exit == 0.
 * - API bloqueante como ShizukuManager.execute(): chamar fora da main
 *   thread (o probe de root dispara um processo "su").
 */
class PrivilegeRouter(
    context: Context,
    private val shizukuManager: ShizukuManager
) {
    private val appContext = context.applicationContext
    private val rootBackend = RootShellBackend()

    @Volatile
    private var rootProbeDone = false

    @Volatile
    private var rootConfirmed = false

    /** Nome do backend que atenderia um comando agora ("Root" / "Shizuku"), ou null. */
    fun activeBackend(): String? {
        if (isRootAvailable()) return "Root"
        if (shizukuManager.queryCurrentStatus() == ShizukuStatus.CONNECTED) return "Shizuku"
        return null
    }

    /** true quando há pelo menos um backend disponível (PrivilegeManager.d()). */
    fun isAvailable(): Boolean = activeBackend() != null

    /**
     * Executa um comando one-shot e devolve o CommandResult.
     * Mesma assinatura e semântica de ShizukuManager.execute(): os
     * consumidores atuais (TweakExecutor) não mudam de comportamento
     * enquanto a perna Root estiver inerte.
     */
    fun execute(
        command: String,
        timeoutMs: Long = ShizukuProcessHelper.DEFAULT_TIMEOUT_MS
    ): CommandResult {
        if (isRootAvailable()) {
            val rootResult = runRoot(command)
            if (rootResult.exitCode != -1) return rootResult
            // Root falhou (-1: sessão/timeout): cai para o Shizuku, como l().
        }
        return shizukuManager.execute(command, timeoutMs)
    }

    private fun runRoot(command: String): CommandResult {
        return try {
            val result = rootBackend.b(command)
            CommandResult(
                exitCode = result.b,
                stdout = result.a ?: "",
                stderr = "",
                isSuccess = result.b == 0
            )
        } catch (e: Exception) {
            CommandResult(
                exitCode = -1,
                stdout = "",
                stderr = "Falha ao executar via Root: ${e.message}",
                isSuccess = false
            )
        }
    }

    private fun isRootAvailable(): Boolean {
        if (!rootOptIn()) return false
        if (!RootShellBackend.g()) return false
        if (!rootProbeDone) {
            rootConfirmed = confirmRoot()
            rootProbeDone = true
        }
        return rootConfirmed
    }

    /** Opt-in explícito do usuário (origem: "zayon_access" / "root_ok"). */
    private fun rootOptIn(): Boolean =
        appContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .getBoolean(KEY_ROOT_OK, false)

    /** Probe de root da origem (n1 caso 2): "id -u" tem de devolver "0". */
    private fun confirmRoot(): Boolean {
        return try {
            val result = rootBackend.b("id -u")
            result.b == 0 && (result.a ?: "").trim() == "0"
        } catch (_: Exception) {
            false
        }
    }

    companion object {
        const val PREFS = "zayon_access"
        const val KEY_ROOT_OK = "root_ok"
    }
}
