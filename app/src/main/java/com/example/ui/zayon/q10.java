package com.example.ui.zayon;

import android.widget.TextView;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/q10.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/q10.smali
 *
 * No decompilation error found: h(float) switch (0 -> setAlpha, 1 ->
 * setTranslationY, default -> setAlpha) and a(int) -> setTextColor were
 * checked against the packed-switch in the Smali. Names preserved.
 */
public final /* synthetic */ class q10 implements FloatTweenCallback, IntColorCallback {
    public final /* synthetic */ int h;
    public final /* synthetic */ TextView i;

    public /* synthetic */ q10(TextView textView, int i) {
        this.h = i;
        this.i = textView;
    }

    @Override // defpackage.IntColorCallback
    public void a(int i) {
        this.i.setTextColor(i);
    }

    @Override // defpackage.FloatTweenCallback
    public void h(float f) {
        int i = this.h;
        TextView textView = this.i;
        switch (i) {
            case 0:
                textView.setAlpha(f);
                break;
            case 1:
                textView.setTranslationY(f);
                break;
            default:
                textView.setAlpha(f);
                break;
        }
    }
}
