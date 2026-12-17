package com.example.ui.zayon;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.view.animation.PathInterpolator;
import com.example.ui.zayon.gamespace.GameSpaceActivity;
import com.example.ui.zayon.gamespace.GameEntry;
import com.example.ui.zayon.gamespace.GsCardModel;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/l10.smali */
public final /* synthetic */ class l10 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ GameSpaceActivity i;
    public final /* synthetic */ GsCardModel j;
    public final /* synthetic */ int k;

    public /* synthetic */ l10(GameSpaceActivity gameSpaceActivity, GsCardModel p30Var, int i) {
        this.h = 1;
        this.i = gameSpaceActivity;
        this.j = p30Var;
        this.k = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        int i2 = 2;
        GsCardModel p30Var = this.j;
        int i3 = this.k;
        GameSpaceActivity gameSpaceActivity = this.i;
        switch (i) {
            case 0:
                boolean z = GameSpaceActivity.V0;
                gameSpaceActivity.M.postOnAnimation(new l10(gameSpaceActivity, i3, p30Var, i2));
                break;
            case 1:
                boolean z2 = GameSpaceActivity.V0;
                GameEntry f00Var = p30Var.a;
                String str = f00Var.b;
                if (str == null) {
                    str = "";
                }
                gameSpaceActivity.S = str;
                gameSpaceActivity.v();
                FloatValueTween xkVar = gameSpaceActivity.c0;
                PathInterpolator pathInterpolator = AnimInterpolators.h;
                xkVar.c(1.0f, 160L, pathInterpolator);
                gameSpaceActivity.d0.c(0.0f, 250L, AnimInterpolators.a);
                gameSpaceActivity.Z = i3;
                gameSpaceActivity.N.setImage((Bitmap) gameSpaceActivity.a0.get(f00Var.a));
                gameSpaceActivity.b0.c(1.0f, 450L, pathInterpolator);
                break;
            default:
                boolean z3 = GameSpaceActivity.V0;
                if (gameSpaceActivity.Y == i3 && !gameSpaceActivity.v0) {
                    p30Var.b();
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    p30Var.o = valueAnimatorOfFloat;
                    valueAnimatorOfFloat.setDuration(850L);
                    p30Var.o.setInterpolator(AnimInterpolators.a);
                    p30Var.o.addUpdateListener(new x5(9, p30Var));
                    p30Var.o.start();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ l10(GameSpaceActivity gameSpaceActivity, int i, GsCardModel p30Var, int i2) {
        this.h = i2;
        this.i = gameSpaceActivity;
        this.k = i;
        this.j = p30Var;
    }
}
