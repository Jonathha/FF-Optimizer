package com.example.ui.zayon;

import com.example.ui.zayon.nav.NavBarView;

/*
 * Reconstructed from ORIGINAIS/Zayon_v1.0.6(14)_src/smali/zg0.smali (JADX has
 * no standalone file: it inlined this class into NavBarView).
 *
 * Smali: constructor (NavTabHolder p1, int p2, int p3, int p4) stores i = p1, j = p2,
 * k = p3, h = p4. h(float): packed-switch on h; case 0 blends j -> k with
 * hd.n and sets NavTabHolder.e and the GradientDrawable colour; any other value blends
 * the same way into NavTabHolder.f, the ImageView colour filter and the TextView text
 * colour. Names preserved.
 */
public final /* synthetic */ class NavTabColorTween implements FloatTweenCallback {
    public final /* synthetic */ int h;
    public final /* synthetic */ NavTabHolder i;
    public final /* synthetic */ int j;
    public final /* synthetic */ int k;

    public /* synthetic */ NavTabColorTween(NavTabHolder ah0Var, int i, int i2, int i3) {
        this.h = i3;
        this.i = ah0Var;
        this.j = i;
        this.k = i2;
    }

    @Override // defpackage.FloatTweenCallback
    public final void h(float f) {
        int i = this.h;
        int i2 = this.k;
        int i3 = this.j;
        NavTabHolder ah0Var = this.i;
        switch (i) {
            case 0:
                int i4 = NavBarView.s;
                int iN = hd.n(f, i3, i2);
                ah0Var.e = iN;
                ah0Var.d.setColor(iN);
                break;
            default:
                int i5 = NavBarView.s;
                int iN2 = hd.n(f, i3, i2);
                ah0Var.f = iN2;
                ah0Var.b.setColorFilter(iN2);
                ah0Var.c.setTextColor(iN2);
                break;
        }
    }
}
