package com.example.ui.zayon;

import android.view.View;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/qc0.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/qc0.smali
 *
 * PARTIAL, on purpose. In the Smali, ViewPropertyTweenCallback implements FloatTweenCallback and dj0
 * (OnApplyWindowInsetsListener). Only FloatTweenCallback.h(float) used for view property
 * animations (including HomeFragment's GameLaunchSheet scrim fade case 2) is rebuilt (checked
 * against the Smali). The dj0 WindowInsetsCompat branch (g(View, WindowInsetsCompat)) is
 * omitted because dj0/WindowInsetsCompat/InsetsCompat are not reconstructed. Name preserved.
 */
public final /* synthetic */ class ViewPropertyTweenCallback implements FloatTweenCallback {
    public final /* synthetic */ int h;
    public final /* synthetic */ View i;

    public /* synthetic */ ViewPropertyTweenCallback(View view, int i) {
        this.h = i;
        this.i = view;
    }

    @Override // defpackage.FloatTweenCallback
    public void h(float f) {
        int i = this.h;
        View view = this.i;
        switch (i) {
            case 0:
                view.setAlpha(f);
                break;
            case 1:
                view.setTranslationY(f);
                break;
            case 2:
                view.setAlpha(f);
                break;
            case 3:
                view.setAlpha(f);
                float f2 = (0.08f * f) + 0.92f;
                view.setScaleX(f2);
                view.setScaleY(f2);
                break;
            default:
                view.setTranslationX(f);
                break;
        }
    }
}
