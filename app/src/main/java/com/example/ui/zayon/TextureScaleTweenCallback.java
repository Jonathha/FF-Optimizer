package com.example.ui.zayon;

import android.view.View;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/m31.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/m31.smali
 */
public final /* synthetic */ class TextureScaleTweenCallback implements FloatTweenCallback {
    public final /* synthetic */ int h;
    public final /* synthetic */ TextureSheet i;

    public /* synthetic */ TextureScaleTweenCallback(TextureSheet q31Var, int i) {
        this.h = i;
        this.i = q31Var;
    }

    @Override // defpackage.FloatTweenCallback
    public void h(float f) {
        View view = this.i.p;
        view.setScaleX(f);
        view.setScaleY(f);
    }
}
