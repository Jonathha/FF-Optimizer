package com.example.ui.gamelab

import androidx.activity.ComponentActivity
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

/** Existing FF chooser for Guarly's original local Game Lab tests. */
class TouchTestActivity : ComponentActivity() {

    companion object {
        const val MODE_GRID = 0
        const val MODE_GHOST = 1
        const val MODE_MULTI = 2
        const val MODE_SAMPLING = 3
        const val MODE_JITTER = 4

        private const val PREFS = "ff_touch_test"

        fun lastResult(context: Context, mode: Int): String? {
            val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            if (!prefs.getBoolean("mode_${mode}_has", false)) return null
            val score = prefs.getInt("mode_${mode}_score", 0)
            val ok = prefs.getBoolean("mode_${mode}_ok", false)
            val detail = prefs.getString("mode_${mode}_detail", "") ?: ""
            return "Último: $score/100 (${if (ok) "OK" else "abaixo"}) $detail"
        }
    }

    private lateinit var menu: ScrollView
    private lateinit var resultsView: TextView
    private val perModeResult = mutableMapOf<Int, TextView>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        title = "Game Lab — Teste de toque"

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            layoutParams = ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
            )
        }

        resultsView = TextView(this).apply {
            textSize = 16f
            setPadding(32, 32, 32, 16)
        }
        menu = ScrollView(this).apply {
            addView(LinearLayout(this@TouchTestActivity).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(32, 16, 32, 32)
                addView(resultsView)
                val modes = listOf(
                    MODE_GRID to "Grade de toque (66 células)",
                    MODE_GHOST to "Toque fantasma (16 s)",
                    MODE_MULTI to "Multi-toque (dedos simultâneos)",
                    MODE_SAMPLING to "Taxa de amostragem (Hz)",
                    MODE_JITTER to "Estabilidade (jitter)"
                )
                for ((mode, label) in modes) {
                    addView(Button(this@TouchTestActivity).apply {
                        text = label
                        setOnClickListener { startTest(mode) }
                    })
                    addView(TextView(this@TouchTestActivity).apply {
                        perModeResult[mode] = this
                        setPadding(8, 4, 8, 24)
                    })
                }
            })
        }
        root.addView(menu, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f
        ))
        setContentView(root)

        refreshResults()
    }

    override fun onResume() {
        super.onResume()
        refreshResults()
    }

    private fun refreshResults() {
        perModeResult.forEach { (mode, row) ->
            row.text = lastResult(this, mode) ?: "Ainda não testado."
        }
        val lines = (0..4).map { mode ->
            val name = when (mode) {
                MODE_GRID -> "Grade"
                MODE_GHOST -> "Fantasma"
                MODE_MULTI -> "Multi-toque"
                MODE_SAMPLING -> "Amostragem"
                else -> "Jitter"
            }
            "$name: ${lastResult(this, mode) ?: "sem teste"}"
        }
        resultsView.text = "Toque na tela para medir. Os resultados ficam salvos neste aparelho.\n\n" +
            lines.joinToString("\n")
    }

    private fun startTest(mode: Int) {
        startActivity(Intent(this, com.zayon.optimize.ui.gamelab.TouchTestActivity::class.java)
            .putExtra("test", mode))
    }
}
