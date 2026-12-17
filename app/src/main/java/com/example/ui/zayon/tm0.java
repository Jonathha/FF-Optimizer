package com.example.ui.zayon;

import android.view.View;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/tm0.smali */
public final /* synthetic */ class tm0 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ um0 i;

    public /* synthetic */ tm0(um0 um0Var, int i) {
        this.h = i;
        this.i = um0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        int i2 = 0;
        um0 um0Var = this.i;
        switch (i) {
            case 0:
                PermissionPromptOverlay vm0Var = um0Var.h;
                int i3 = 1;
                vm0Var.u.setRunning(true);
                View view = vm0Var.i;
                hd.t(view.getAlpha(), 1.0f, 400L, 0L, AnimInterpolators.h, new ViewPropertyTweenCallback(view, i2));
                View view2 = vm0Var.j;
                hd.t(view2.getTranslationY(), 0.0f, 500L, 0L, AnimInterpolators.a, new ViewPropertyTweenCallback(view2, i3));
                PermissionPromptOverlay.d(vm0Var.k, 180L);
                PermissionPromptOverlay.d(vm0Var.l, 260L);
                PermissionPromptOverlay.d(vm0Var.m, 340L);
                vm0Var.postDelayed(new tm0(um0Var, i3), 640L);
                break;
            default:
                um0Var.h.C = false;
                break;
        }
    }
}
