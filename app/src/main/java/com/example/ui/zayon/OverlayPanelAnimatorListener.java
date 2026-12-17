package com.example.ui.zayon;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/cm0.smali */
public final class OverlayPanelAnimatorListener extends AnimatorListenerAdapter {
    public final /* synthetic */ OverlayPanelAnimator a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Runnable c;

    public OverlayPanelAnimatorListener(long j, OverlayPanelAnimator am0Var, Runnable runnable) {
        this.a = am0Var;
        this.b = j;
        this.c = runnable;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.a.a(this.b);
        this.c.run();
    }
}
