package com.example.ui.zayon;

import com.example.ui.zayon.ZyBox;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/n40.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/n40.smali
 *
 * No decompilation error found. Both a(int) and h(float) switch cases checked
 * against Smali. Name preserved.
 */
public final /* synthetic */ class ZyBoxAnimationCallback implements FloatTweenCallback, IntColorCallback {
    public final /* synthetic */ int h;
    public final /* synthetic */ ZyBox i;

    public /* synthetic */ ZyBoxAnimationCallback(ZyBox zyBox, int i) {
        this.h = i;
        this.i = zyBox;
    }

    @Override // defpackage.IntColorCallback
    public void a(int i) {
        this.i.setBg(i);
    }

    @Override // defpackage.FloatTweenCallback
    public void h(float f) {
        int i = this.h;
        ZyBox zyBox = this.i;
        switch (i) {
            case 0:
            case 1:
            case 2:
            default:
                zyBox.setShadowMix(f);
                break;
            case 3:
                zyBox.setTranslationX(f);
                break;
            case 4:
                zyBox.setAlpha(f);
                break;
        }
    }
}
