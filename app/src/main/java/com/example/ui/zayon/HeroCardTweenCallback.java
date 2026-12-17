package com.example.ui.zayon;

import com.example.ui.zayon.home.HeroCardView;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/i40.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/i40.smali
 *
 * Checked against Smali (JADX has no divergence). Used by HomeActionRunnable (cases 0, 1) and
 * e1 (case 2 / default) for HeroCardView b0/c0 float property animations.
 * Shared helpers stay by reference (HeroCardView, FloatTweenCallback). Name preserved.
 */
public final /* synthetic */ class HeroCardTweenCallback implements FloatTweenCallback {
    public final /* synthetic */ int h;
    public final /* synthetic */ HeroCardView i;

    public /* synthetic */ HeroCardTweenCallback(HeroCardView heroCardView, int i) {
        this.h = i;
        this.i = heroCardView;
    }

    @Override // defpackage.FloatTweenCallback
    public final void h(float f) {
        int i = this.h;
        HeroCardView heroCardView = this.i;
        switch (i) {
            case 0:
                int i2 = HeroCardView.o0;
                heroCardView.b0 = f;
                heroCardView.invalidate();
                return;
            case 1:
                int i3 = HeroCardView.o0;
                heroCardView.c0 = f;
                heroCardView.invalidate();
                return;
            default:
                int i4 = HeroCardView.o0;
                heroCardView.b0 = f;
                heroCardView.invalidate();
                return;
        }
    }
}
