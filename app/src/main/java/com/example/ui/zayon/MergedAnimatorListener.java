package com.example.ui.zayon;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.example.ui.zayon.gamespace.GameEntry;

public final class MergedAnimatorListener extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public boolean b;
    public final /* synthetic */ Object c;

    public MergedAnimatorListener(GameLaunchSheet gameLaunchSheet) {
        this.a = 1;
        this.c = gameLaunchSheet;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        if (this.a == 1) {
            this.b = true;
        } else {
            super.onAnimationCancel(animator);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (this.a == 1) {
            if (!this.b) {
                GameLaunchSheet gameLaunchSheet = (GameLaunchSheet) this.c;
                if (gameLaunchSheet.O) {
                    gameLaunchSheet.N = true;
                    gameLaunchSheet.O = false;
                    gameLaunchSheet.Q = 1.0f;
                    gameLaunchSheet.a(false);
                    boolean z = gameLaunchSheet.P;
                    GameEntry f00Var = gameLaunchSheet.R;
                    gameLaunchSheet.removeCallbacks(gameLaunchSheet.a0);
                    gameLaunchSheet.removeCallbacks(gameLaunchSheet.b0);
                    MergedRunnable mergedRunnable = new MergedRunnable(3, gameLaunchSheet, f00Var, z);
                    gameLaunchSheet.a0 = mergedRunnable;
                    gameLaunchSheet.b0 = new GameLaunchSheetRunnable(gameLaunchSheet, 0);
                    gameLaunchSheet.postDelayed(mergedRunnable, 800L);
                    gameLaunchSheet.postDelayed(gameLaunchSheet.b0, 2600L);
                }
            }
        }
    }
}
