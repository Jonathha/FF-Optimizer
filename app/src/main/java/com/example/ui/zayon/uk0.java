package com.example.ui.zayon;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/uk0.smali */
public final class uk0 extends AnimatorListenerAdapter {
    public final /* synthetic */ OverlayPanelView a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ OverlayPanelController d;

    public uk0(OverlayPanelController dl0Var, OverlayPanelView dm0Var, boolean z, Runnable runnable) {
        this.a = dm0Var;
        this.b = z;
        this.c = runnable;
        this.d = dl0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.d.M(this.a);
        OverlayPanelController dl0Var = this.d;
        if (dl0Var.z == this.a) {
            dl0Var.z = null;
            dl0Var.g0(false);
        }
        OverlayPanelController dl0Var2 = this.d;
        dl0Var2.B = false;
        if (this.b) {
            dl0Var2.c.accept("user_off");
            return;
        }
        Runnable runnable = this.c;
        if (runnable != null) {
            runnable.run();
            return;
        }
        if (dl0Var2.M) {
            return;
        }
        OverlayPanelController dl0Var3 = this.d;
        if (dl0Var3.f) {
            dl0Var3.w.setVisibility(0);
            OverlayPanelController.R(this.d.x, true);
            OverlayPanelController dl0Var4 = this.d;
            dl0Var4.f0(dl0Var4.w, dl0Var4.x);
        }
    }
}
