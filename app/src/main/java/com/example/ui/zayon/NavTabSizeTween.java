package com.example.ui.zayon;

import com.example.ui.zayon.nav.NavBarView;

/*
 * Reconstructed from ORIGINAIS/Zayon_v1.0.6(14)_src/smali/wg0.smali (JADX has
 * no standalone file: it inlined this class into NavBarView).
 *
 * Smali: constructor (NavTabHolder p1, float p2..p5) stores h = p1, i = p2, j = p3,
 * k = p4, l = p5. h(float p): width = pj.w(j, i, p, i), margin =
 * pj.w(l, k, p, k), then NavBarView.b(NavTabHolder, width, margin). Names preserved.
 */
public final /* synthetic */ class NavTabSizeTween implements FloatTweenCallback {
    public final /* synthetic */ NavTabHolder h;
    public final /* synthetic */ float i;
    public final /* synthetic */ float j;
    public final /* synthetic */ float k;
    public final /* synthetic */ float l;

    public /* synthetic */ NavTabSizeTween(NavTabHolder ah0Var, float f, float f2, float f3, float f4) {
        this.h = ah0Var;
        this.i = f;
        this.j = f2;
        this.k = f3;
        this.l = f4;
    }

    @Override // defpackage.FloatTweenCallback
    public final void h(float f) {
        float fW = pj.w(this.j, this.i, f, this.i);
        float fW2 = pj.w(this.l, this.k, f, this.k);
        NavBarView.b(this.h, fW, fW2);
    }
}
