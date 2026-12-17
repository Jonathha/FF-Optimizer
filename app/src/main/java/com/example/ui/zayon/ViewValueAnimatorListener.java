package com.example.ui.zayon;

import android.animation.ValueAnimator;
import android.view.View;
import com.example.ui.zayon.gamespace.TempRangeView;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/gg0.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/gg0.smali
 */
public final /* synthetic */ class ViewValueAnimatorListener implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ View d;

    public /* synthetic */ ViewValueAnimatorListener(View view, float f, float f2, int i) {
        this.a = i;
        this.d = view;
        this.b = f;
        this.c = f2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.a;
        float f = this.c;
        float f2 = this.b;
        View view = this.d;
        switch (i) {
            case 0:
                ResolutionPreviewView hg0Var = (ResolutionPreviewView) view;
                hg0Var.getClass();
                hg0Var.r = (((Float) valueAnimator.getAnimatedValue()).floatValue() * (f - f2)) + f2;
                hg0Var.c();
                break;
            case 1:
                TempRangeView tempRangeView = (TempRangeView) view;
                int i2 = TempRangeView.C;
                tempRangeView.getClass();
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tempRangeView.t = pj.w(tempRangeView.w, f2, fFloatValue, f2);
                tempRangeView.u = pj.w(tempRangeView.x, f, fFloatValue, f);
                tempRangeView.invalidate();
                break;
            default:
                TexturePreviewView b31Var = (TexturePreviewView) view;
                b31Var.getClass();
                b31Var.n = (((Float) valueAnimator.getAnimatedValue()).floatValue() * (f - f2)) + f2;
                b31Var.e();
                break;
        }
    }
}
