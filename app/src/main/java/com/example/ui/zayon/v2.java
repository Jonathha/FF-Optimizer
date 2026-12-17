package com.example.ui.zayon;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.WindowManager;
import com.example.ui.zayon.gamespace.GameSpaceActivity;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/v2.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/v2.smali
 *
 * AnimatorListenerAdapter dispatcher (covers SplashOverlayView case 5, GameLaunchSheet case 4, etc.).
 * Numeric ID com.example.R.id.home_logo replaced by com.example.R.id.home_logo. Name preserved.
 */
public final class v2 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ v2(KeyEvent.Callback callback, int i) {
        this.a = i;
        this.b = callback;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i = this.a;
        KeyEvent.Callback callback = this.b;
        switch (i) {
            case 1:
                GameSpaceActivity gameSpaceActivity = (GameSpaceActivity) callback;
                gameSpaceActivity.L.setLayerType(0, null);
                gameSpaceActivity.L.setVisibility(8);
                gameSpaceActivity.H();
                break;
            case 2:
                ((OverlayLogoEffectView) callback).i.h.D();
                break;
            case 3:
                b4 b4Var = ((s80) callback).j;
                if (b4Var != null) {
                    try {
                        ((WindowManager) b4Var.i).removeView(((s80[]) b4Var.j)[0]);
                    } catch (IllegalArgumentException unused) {
                        return;
                    }
                }
                break;
            case 4:
                GameLaunchSheet gameLaunchSheet = (GameLaunchSheet) callback;
                if (!gameLaunchSheet.M) {
                    gameLaunchSheet.k.setVisibility(4);
                }
                break;
        }
    }
}
