package com.example.data.games

import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import org.json.JSONArray
import org.json.JSONObject

/**
 * Biblioteca de jogos do GUARLY remoto: até 10 pacotes escolhidos pelo usuário,
 * persistidos localmente. A descoberta usa a mesma consulta do GUARLY
 * (todos os apps lançáveis, sem filtro de categoria de jogo e sem
 * PACKAGE_USAGE_STATS: tempo de uso não é coletado aqui).
 */
class GameLibrary(private val context: Context) {
    companion object {
        const val MAX_GAMES = 10
        private const val PREFS = "ff_game_library"
        private const val KEY_LIB = "lib"
        /**
         * Jogo em destaque (hero) da home do Zayon. O esquema do Zayon usa a mesma
         * chave "hero" em "zayon_library" (c90.java, papel h == 0); aqui ela vive
         * no SharedPreferences do FF, ao lado de "lib".
         */
        private const val KEY_HERO = "hero"
    }

    data class LibraryGame(val packageName: String, val label: String, val inLibrary: Boolean)

    private fun prefs() = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

    fun libraryPackages(): LinkedHashSet<String> {
        val raw = prefs().getString(KEY_LIB, "") ?: ""
        return raw.split(",").map { it.trim() }.filter { it.isNotEmpty() }
            .toCollection(LinkedHashSet())
    }

    private fun saveLibrary(packages: Collection<String>) {
        prefs().edit().putString(KEY_LIB, packages.joinToString(",")).apply()
    }

    fun isLaunchable(packageName: String): Boolean {
        return try {
            context.packageManager.getLaunchIntentForPackage(packageName) != null
        } catch (_: Exception) {
            false
        }
    }

    /** Adiciona um pacote à biblioteca. Falso se a biblioteca estiver cheia ou o pacote não for lançável. */
    fun addGame(packageName: String): Boolean {
        val lib = libraryPackages()
        if (packageName in lib) return true
        if (lib.size >= MAX_GAMES) return false
        if (!isLaunchable(packageName)) return false
        lib.add(packageName)
        saveLibrary(lib)
        return true
    }

    fun removeGame(packageName: String): Boolean {
        val lib = libraryPackages()
        if (!lib.remove(packageName)) return false
        saveLibrary(lib)
        if (heroPackage() == packageName) clearHero()
        return true
    }

    /** Pacote em destaque na home; nulo quando nenhum foi escolhido. */
    fun heroPackage(): String? {
        return prefs().getString(KEY_HERO, null)?.takeIf { it.isNotEmpty() }
    }

    /** Define o destaque. Falso se o pacote não estiver na biblioteca. */
    fun setHeroPackage(packageName: String): Boolean {
        if (packageName !in libraryPackages()) return false
        prefs().edit().putString(KEY_HERO, packageName).apply()
        return true
    }

    fun clearHero() {
        prefs().edit().remove(KEY_HERO).apply()
    }

    /** Todos os apps lançáveis do aparelho, com a marcação de quem está na biblioteca. */
    fun listGames(): List<LibraryGame> {
        val lib = libraryPackages()
        val pm: PackageManager = context.packageManager
        val intent = Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER)
        val activities = try {
            pm.queryIntentActivities(intent, 0)
        } catch (_: Exception) {
            emptyList()
        }
        val seen = HashSet<String>()
        val games = ArrayList<LibraryGame>()
        for (info in activities) {
            val pkg = info.activityInfo?.packageName ?: continue
            if (pkg == context.packageName || !seen.add(pkg)) continue
            val label = try {
                info.loadLabel(pm)?.toString()
            } catch (_: Exception) {
                null
            } ?: pkg
            games.add(LibraryGame(pkg, label, pkg in lib))
        }
        // Biblioteca primeiro (na ordem salva), depois o restante em ordem alfabética.
        val libOrder = lib.toList()
        return games.sortedWith(
            compareBy<LibraryGame> { it.packageName !in lib }
                .thenBy { libOrder.indexOf(it.packageName).takeIf { index -> index >= 0 } ?: Int.MAX_VALUE }
                .thenBy { it.label.lowercase() }
        )
    }

    /** JSON consumido pelo nó `games_list`: [{packageName, label, inLibrary}]. */
    fun gamesJson(): String {
        return JSONArray().apply {
            listGames().forEach { game ->
                put(
                    JSONObject()
                        .put("packageName", game.packageName)
                        .put("label", game.label)
                        .put("inLibrary", game.inLibrary)
                )
            }
        }.toString()
    }
}
