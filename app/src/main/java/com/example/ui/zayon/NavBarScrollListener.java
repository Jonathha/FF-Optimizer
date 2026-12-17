package com.example.ui.zayon;

import android.view.ViewTreeObserver;

import com.example.ui.zayon.nav.NavBarView;

/*
 * Reconstructed from ORIGINAIS/Zayon_v1.0.6(14)_src/smali/xg0.smali (JADX has
 * no standalone file: it inlined this class into NavBarView).
 *
 * Smali: onScrollChanged() reads NavBarView.s, then invalidates the NavBarView
 * held in "h" when its field "o" (backdrop live) is true. Names preserved.
 */
public final /* synthetic */ class NavBarScrollListener implements ViewTreeObserver.OnScrollChangedListener {
    public final /* synthetic */ NavBarView h;

    public /* synthetic */ NavBarScrollListener(NavBarView navBarView) {
        this.h = navBarView;
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        int i = NavBarView.s;
        NavBarView navBarView = this.h;
        if (navBarView.o) {
            navBarView.invalidate();
        }
    }
}
