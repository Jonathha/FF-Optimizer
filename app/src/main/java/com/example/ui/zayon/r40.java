package com.example.ui.zayon;

import android.view.View;
import com.example.ui.zayon.ZyBox;
import com.example.ui.zayon.modemain.ChevronsView;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/r40.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/r40.smali
 *
 * PARTIAL, on purpose. R8-merged listener implementing dh0, FloatTweenCallback and IntColorCallback. Rebuilt
 * for HomeFragment's scroll listener constructor r40(View, int) (h = 0), GameLaunchSheet's chevron
 * alpha animation case 1 in h(float), and MainActivity.y()'s PermissionPromptOverlay border/icon
 * color animation default case in h(float). Cases targeting unreconstructed
 * wf0/TextureSegmentedTabHelper in a(int) remain omitted. Name preserved.
 */
public final /* synthetic */ class r40 implements dh0, FloatTweenCallback, IntColorCallback {
    public final /* synthetic */ int h;
    public final /* synthetic */ int i;
    public final /* synthetic */ Object j;

    public /* synthetic */ r40(View view, int i) {
        this.h = 0;
        this.i = i;
        this.j = view;
    }

    public /* synthetic */ r40(Object obj, int i, int i2) {
        this.h = i2;
        this.j = obj;
        this.i = i;
    }

    @Override // defpackage.IntColorCallback
    public void a(int i) {
    }

    @Override // defpackage.FloatTweenCallback
    public void h(float f) {
        int i = this.h;
        int i2 = this.i;
        Object obj = this.j;
        switch (i) {
            case 1:
                ChevronsView chevronsView = ((GameLaunchSheet) obj).E;
                chevronsView.j[i2] = f;
                chevronsView.invalidate();
                break;
            default:
                PermissionPromptOverlay vm0Var = (PermissionPromptOverlay) obj;
                ZyBox zyBox = vm0Var.o;
                int i3 = vm0Var.v;
                zyBox.setBorderColor(hd.n(f, i2, i3));
                vm0Var.q.setColorFilter(hd.n(f, vm0Var.x, i3));
                break;
        }
    }
}
