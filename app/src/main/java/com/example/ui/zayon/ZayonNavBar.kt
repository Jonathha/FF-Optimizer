package com.example.ui.zayon

import android.view.LayoutInflater
import android.view.View
import android.widget.FrameLayout
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import com.example.R
import com.example.ui.navigation.AppScreen
import com.example.ui.zayon.nav.NavBarView

/**
 * Barra de navegação inferior flutuante do Zayon (NavBarView original, copiada).
 *
 * O layout (zayon_nav_bar.xml) preserva wrap_content e centralização horizontal,
 * exatamente como no activity_main.xml do Zayon, sem esticar a pílula pela largura toda.
 * A seleção usa NavBarView.a(tag, animate) apenas quando a aba muda.
 */
@Composable
fun ZayonNavBar(
    currentScreen: AppScreen,
    onNavigate: (AppScreen) -> Unit,
    onOpenGameLab: () -> Unit,
    backdropSource: View? = null,
    modifier: Modifier = Modifier
) {
    val currentTag = when (currentScreen) {
        AppScreen.PROFILE -> "profile"
        else -> "home"
    }
    val latestOnNavigate by rememberUpdatedState(onNavigate)
    val latestOnOpenGameLab by rememberUpdatedState(onOpenGameLab)
    val state = remember { NavBarHolder() }

    AndroidView(
        modifier = modifier.wrapContentSize(),
        factory = { context ->
            val inflated = LayoutInflater.from(context)
                .inflate(R.layout.zayon_nav_bar, FrameLayout(context), false) as NavBarView
            inflated.findViewById<View>(R.id.nav_profile)?.setOnClickListener {
                latestOnNavigate(AppScreen.PROFILE)
            }
            inflated.findViewById<View>(R.id.nav_home)?.setOnClickListener {
                latestOnNavigate(AppScreen.HOME)
            }
            inflated.findViewById<View>(R.id.nav_game)?.setOnClickListener {
                latestOnOpenGameLab()
            }
            // Primeira seleção sem animação, como no Zayon (MainActivity:398).
            inflated.a(currentTag, false)
            state.lastTag = currentTag
            if (backdropSource != null) {
                inflated.setBackdropSource(backdropSource)
                state.lastBackdropSource = backdropSource
            }
            inflated
        },
        update = { navBar ->
            if (state.lastTag != currentTag) {
                navBar.a(currentTag, true)
                state.lastTag = currentTag
            }
            if (backdropSource !== state.lastBackdropSource) {
                navBar.setBackdropSource(backdropSource)
                state.lastBackdropSource = backdropSource
            }
        }
    )
}

private class NavBarHolder {
    var lastTag: String? = null
    var lastBackdropSource: View? = null
}
