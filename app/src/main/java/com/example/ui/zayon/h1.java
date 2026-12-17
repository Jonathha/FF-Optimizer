package com.example.ui.zayon;

import android.app.Dialog;
import android.widget.LinearLayout;

/*
 * Reconstructed from:
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/h1.smali
 *
 * Dismiss tween callback for m1 Privilege Prompt Dialog (lambda inlined by JADX).
 * Implements FloatTweenCallback (z5 in Smali). Name preserved.
 */
public final /* synthetic */ class h1 implements FloatTweenCallback {
    public final /* synthetic */ m1 h;
    public final /* synthetic */ float i;
    public final /* synthetic */ float j;
    public final /* synthetic */ Runnable k;

    public /* synthetic */ h1(m1 m1Var, float f, float f2, Runnable runnable) {
        this.h = m1Var;
        this.i = f;
        this.j = f2;
        this.k = runnable;
    }

    @Override // defpackage.FloatTweenCallback
    public final void h(float f) {
        m1 m1Var = this.h;
        Dialog dialog = m1Var.c;
        float f2 = 1.0f - (0.05f * f);
        LinearLayout linearLayout = m1Var.e;
        linearLayout.setScaleX(f2);
        linearLayout.setScaleY(f2);
        float f3 = 1.0f - f;
        linearLayout.setAlpha(this.i * f3);
        m1Var.d.setAlpha(this.j * f3);
        if (f >= 1.0f) {
            if (dialog.isShowing()) {
                dialog.dismiss();
            }
            Runnable runnable = this.k;
            if (runnable != null) {
                runnable.run();
            }
        }
    }
}
