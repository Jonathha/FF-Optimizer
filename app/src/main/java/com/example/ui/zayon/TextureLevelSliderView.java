package com.example.ui.zayon;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.example.R;
import java.util.function.Consumer;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/a31.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/a31.smali
 */
public final class TextureLevelSliderView extends View {
    public static final PathInterpolator y = new PathInterpolator(0.32f, 0.72f, 0.0f, 1.0f);
    public static final PathInterpolator z = new PathInterpolator(0.34f, 1.3f, 0.64f, 1.0f);
    public final float h;
    public final Paint i;
    public final Paint j;
    public final RectF k;
    public final int l;
    public final int m;
    public final int n;
    public final int o;
    public final int p;
    public final int q;
    public TextureScaleTweenCallback r;
    public int s;
    public int t;
    public float u;
    public float v;
    public ValueAnimator w;
    public ValueAnimator x;

    public TextureLevelSliderView(Context context) {
        super(context);
        this.i = new Paint(1);
        Paint paint = new Paint(1);
        this.j = paint;
        this.k = new RectF();
        this.t = -1;
        float f = context.getResources().getDisplayMetrics().density;
        this.h = f;
        this.l = context.getColor(com.example.R.color.zy_white_10);
        this.m = context.getColor(com.example.R.color.zy_accent_fill);
        this.n = context.getColor(com.example.R.color.zy_white_25);
        this.o = context.getColor(com.example.R.color.zy_tx_thumb);
        this.p = context.getColor(com.example.R.color.zy_accent_25);
        this.q = context.getColor(com.example.R.color.zy_black_50);
        setLayerType(1, null);
        paint.setMaskFilter(new BlurMaskFilter((f * 8.0f) / 2.0f, BlurMaskFilter.Blur.NORMAL));
    }

    public final ValueAnimator a(ValueAnimator valueAnimator, float f, float f2, PathInterpolator pathInterpolator, Consumer<Float> consumer) {
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setInterpolator(pathInterpolator);
        valueAnimatorOfFloat.addUpdateListener(anim -> {
            consumer.accept((Float) anim.getAnimatedValue());
            invalidate();
        });
        valueAnimatorOfFloat.start();
        return valueAnimatorOfFloat;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.w;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.x;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float width = getWidth();
        float f = 0.1f * width;
        float f2 = width * 0.9f;
        float f3 = this.h;
        float f4 = 13.0f * f3;
        Paint paint = this.i;
        paint.setColor(this.l);
        float f5 = (f3 * 4.0f) + f4;
        RectF rectF = this.k;
        rectF.set(f, f4, f2, f5);
        canvas.drawRoundRect(rectF, f3 * 2.0f, f3 * 2.0f, paint);
        float f6 = f2 - f;
        float f7 = (this.u * f6) + f;
        int i2 = this.m;
        Paint paint2 = this.j;
        if (f7 > f) {
            paint2.setColor((16777215 & i2) | Integer.MIN_VALUE);
            rectF.set(f, f4, f7, f5);
            canvas.drawRoundRect(rectF, f3 * 2.0f, f3 * 2.0f, paint2);
            paint.setColor(i2);
            canvas.drawRoundRect(rectF, f3 * 2.0f, f3 * 2.0f, paint);
        }
        for (int i3 = 0; i3 < 5; i3++) {
            float f8 = ((i3 * f6) / 4.0f) + f;
            paint.setColor(i3 <= this.s ? i2 : this.n);
            rectF.set(f8 - (f3 * 4.0f), 11.0f * f3, (f3 * 4.0f) + f8, 19.0f * f3);
            canvas.drawRoundRect(rectF, f3 * 2.0f, f3 * 2.0f, paint);
        }
        float f9 = (f6 * this.v) + f;
        paint2.setColor(this.q);
        rectF.set(f9 - (f3 * 11.0f), 6.0f * f3, (f3 * 11.0f) + f9, 28.0f * f3);
        canvas.drawRoundRect(rectF, f3 * 7.0f, f3 * 7.0f, paint2);
        paint.setColor(this.p);
        rectF.set(f9 - (f3 * 15.0f), 0.0f, (15.0f * f3) + f9, 30.0f * f3);
        canvas.drawRoundRect(rectF, f3 * 11.0f, f3 * 11.0f, paint);
        paint.setColor(this.o);
        rectF.set(f9 - (f3 * 11.0f), 4.0f * f3, (11.0f * f3) + f9, 26.0f * f3);
        canvas.drawRoundRect(rectF, f3 * 7.0f, f3 * 7.0f, paint);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        TextureScaleTweenCallback m31Var;
        if (!isEnabled()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            getParent().requestDisallowInterceptTouchEvent(true);
            this.t = -1;
        }
        if (actionMasked == 0 || actionMasked == 2) {
            int iMax = Math.max(0, Math.min(4, Math.round((((motionEvent.getX() / Math.max(1, getWidth())) - 0.1f) / 0.8f) * 4.0f)));
            if (iMax != this.s && iMax != this.t && (m31Var = this.r) != null) {
                this.t = iMax;
                m31Var.i.k(iMax);
            }
        }
        return true;
    }
}
