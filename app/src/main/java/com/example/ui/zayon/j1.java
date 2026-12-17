package com.example.ui.zayon;

import android.widget.LinearLayout;

/*
 * Reconstructed from:
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/j1.smali
 *
 * LinearLayout alpha/translationY tween callback used by g1 (m1 show animation)
 * and AccessRestrictionDialog (cases 2, 3). Implements FloatTweenCallback (z5).
 * Name preserved.
 */
public final /* synthetic */ class j1 implements FloatTweenCallback {
    public final /* synthetic */ int h;
    public final /* synthetic */ LinearLayout i;

    public /* synthetic */ j1(LinearLayout linearLayout, int i) {
        this.h = i;
        this.i = linearLayout;
    }

    @Override // defpackage.FloatTweenCallback
    public final void h(float f) {
        int i = this.h;
        LinearLayout linearLayout = this.i;
        switch (i) {
            case 0:
                linearLayout.setAlpha(f);
                break;
            case 1:
                linearLayout.setTranslationY(f);
                break;
            case 2:
                linearLayout.setAlpha(f);
                break;
            default:
                linearLayout.setTranslationY(f);
                break;
        }
    }
}
