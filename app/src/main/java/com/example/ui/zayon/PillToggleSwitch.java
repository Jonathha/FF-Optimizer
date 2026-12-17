package com.example.ui.zayon;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import com.example.R;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/d31.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/d31.smali
 */
public final class PillToggleSwitch extends View {
    public final float h;
    public final float i;
    public final Paint j;
    public final RectF k;
    public final int l;
    public final int m;
    public final int n;
    public final int o;
    public final int p;
    public final int q;
    public boolean r;
    public boolean s;
    public float t;
    public float u;
    public ValueAnimator v;
    public ValueAnimator w;

    public PillToggleSwitch(Context context, float f) {
        super(context);
        this.j = new Paint(1);
        this.k = new RectF();
        float f2 = context.getResources().getDisplayMetrics().density;
        this.h = f2;
        this.i = f * f2;
        this.l = context.getColor(com.example.R.color.zy_accent_fill);
        this.m = context.getColor(com.example.R.color.zy_white_12);
        this.n = context.getColor(com.example.R.color.zy_white_06);
        this.o = context.getColor(com.example.R.color.zy_on_accent);
        this.p = context.getColor(com.example.R.color.zy_text_dim);
        this.q = context.getColor(com.example.R.color.zy_tx_knob_lock);
    }

    public final void a(boolean z, boolean z2, boolean z3) {
        boolean z4 = z == this.r && z2 == this.s;
        this.r = z;
        this.s = z2;
        float f = (!z || z2) ? 0.0f : 1.0f;
        if (!z3) {
            ValueAnimator valueAnimator = this.v;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimator2 = this.w;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.t = z ? 1.0f : 0.0f;
            this.u = f;
            invalidate();
            return;
        }
        if (z4) {
            return;
        }
        ValueAnimator valueAnimator3 = this.v;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.t, z ? 1.0f : 0.0f);
        this.v = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(320L);
        this.v.setInterpolator(AnimInterpolators.b);
        this.v.addUpdateListener(anim -> {
            this.t = ((Float) anim.getAnimatedValue()).floatValue();
            invalidate();
        });
        this.v.start();

        ValueAnimator valueAnimator4 = this.w;
        if (valueAnimator4 != null) {
            valueAnimator4.cancel();
        }
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(this.u, f);
        this.w = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.setDuration(250L);
        this.w.setInterpolator(AnimInterpolators.h);
        this.w.addUpdateListener(anim -> {
            this.u = ((Float) anim.getAnimatedValue()).floatValue();
            invalidate();
        });
        this.w.start();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.v;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.w;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        float f = this.h * 3.0f;
        int iN = this.s ? this.n : hd.n(this.u, this.m, this.l);
        Paint paint = this.j;
        paint.setColor(iN);
        RectF rectF = this.k;
        rectF.set(0.0f, 0.0f, width, height);
        float f2 = height / 2.0f;
        canvas.drawRoundRect(rectF, f2, f2, paint);
        float f3 = this.i;
        float f4 = (((width - f3) - (f * 2.0f)) * this.t) + f;
        int iN2 = this.s ? this.q : hd.n(this.u, this.p, this.o);
        paint.setColor(iN2);
        canvas.drawCircle((f3 / 2.0f) + f4, f2, f3 / 2.0f, paint);
    }
}
