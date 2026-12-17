package com.example.ui.zayon;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/*
 * Copied from APP-Guarly defpackage/n20.java (ORIGINAIS/Zayon_v1.0.6(14)_src/smali/n20.smali).
 */
public final class n20 extends ViewOutlineProvider {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ n20(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), 8.0f * ((q20) obj).d);
                break;
            default:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ((qm0) obj).d * 6.0f);
                break;
        }
    }
}
