package com.example.ui.zayon;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;
import android.view.View;
import android.view.animation.PathInterpolator;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/tt0.smali */
public final class tt0 extends View {
    public final st0 h;
    public final float i;
    public final String j;
    public final Paint k;
    public final float l;
    public final float m;
    public final long n;
    public final PathInterpolator o;
    public final ik0 p;

    public tt0(OverlayTheme ck0Var, String str, OverlayDnsFailureCallback ek0Var) {
        super(ck0Var.a);
        this.n = SystemClock.uptimeMillis();
        this.o = new PathInterpolator(0.0f, 0.0f, 0.58f, 1.0f);
        st0 st0Var = new st0(ck0Var.a);
        this.h = st0Var;
        this.i = ck0Var.b;
        this.j = str;
        Paint paintG = st0.g(ck0Var.j, 13.0f, st0Var.r);
        this.k = paintG;
        this.l = paintG.measureText(str) + 28.0f;
        this.m = OverlayTheme.k(paintG, false) + 16.0f;
        this.p = new ik0(this, 19, ek0Var);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        postDelayed(this.p, 2000L);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.p);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float interpolation = this.o.getInterpolation(Math.min(1.0f, (SystemClock.uptimeMillis() - this.n) / 200.0f));
        canvas.save();
        float f = this.i;
        canvas.scale(f, f);
        float f2 = this.m;
        int iSaveLayerAlpha = canvas.saveLayerAlpha(0.0f, 0.0f, this.l, f2 + 14.0f, Math.round(255.0f * interpolation));
        canvas.translate(0.0f, (1.0f - interpolation) * 14.0f);
        st0 st0Var = this.h;
        Paint paint = st0Var.Q;
        paint.setColor(st0Var.M);
        canvas.drawRoundRect(0.0f, 0.0f, this.l, this.m, 16.0f, 16.0f, paint);
        st0Var.d(canvas, 0.0f, 0.0f, this.l, this.m, 16.0f, st0Var.n);
        st0.h(canvas, this.k, false, this.j, 14.0f, f2 / 2.0f);
        canvas.restoreToCount(iSaveLayerAlpha);
        canvas.restore();
        if (interpolation < 1.0f) {
            postInvalidateOnAnimation();
        }
    }
}
