package com.example.ui.zayon;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import com.example.R;
import java.util.function.Consumer;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/jg0.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/jg0.smali
 */
public final class SteppedSliderView extends View {
    public static final PathInterpolator K = new PathInterpolator(0.32f, 0.72f, 0.0f, 1.0f);
    public static final PathInterpolator L = new PathInterpolator(0.34f, 1.3f, 0.64f, 1.0f);
    public ValueAnimator A;
    public int[] B;
    public float C;
    public float D;
    public float E;
    public String F;
    public String G;
    public final Paint H;
    public final Paint I;
    public final ColorMatrix J;
    public final float h;
    public final float i;
    public final int j;
    public final Paint k;
    public final Paint l;
    public final RectF m;
    public final int n;
    public final int o;
    public final int p;
    public final int q;
    public final int r;
    public final int s;
    public TextureScaleTweenCallback t;
    public int u;
    public int v;
    public float w;
    public float x;
    public ValueAnimator y;
    public ValueAnimator z;

    public SteppedSliderView(Context context, int i, float f) {
        super(context);
        this.k = new Paint(1);
        Paint paint = new Paint(1);
        this.l = paint;
        this.m = new RectF();
        this.v = -1;
        this.E = 1.0f;
        this.F = "";
        this.G = "";
        this.H = new Paint(1);
        this.I = new Paint(1);
        this.J = new ColorMatrix();
        float f2 = context.getResources().getDisplayMetrics().density;
        this.h = f2;
        this.j = Math.max(2, i);
        this.i = f * f2;
        this.n = context.getColor(com.example.R.color.zy_white_10);
        this.o = context.getColor(com.example.R.color.zy_accent_fill);
        this.p = context.getColor(com.example.R.color.zy_white_25);
        this.q = context.getColor(com.example.R.color.zy_tx_thumb);
        this.r = context.getColor(com.example.R.color.zy_accent_25);
        this.s = context.getColor(com.example.R.color.zy_black_50);
        setLayerType(1, null);
        paint.setMaskFilter(new BlurMaskFilter((f2 * 8.0f) / 2.0f, BlurMaskFilter.Blur.NORMAL));
    }

    public final void a() {
        if (this.B == null) {
            return;
        }
        float f = this.E;
        ColorMatrix colorMatrix = this.J;
        colorMatrix.setSaturation(f);
        this.H.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
    }

    public final ValueAnimator b(ValueAnimator valueAnimator, float f, float f2, Interpolator interpolator, Consumer<Float> consumer) {
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setInterpolator(interpolator);
        valueAnimatorOfFloat.addUpdateListener(anim -> {
            consumer.accept((Float) anim.getAnimatedValue());
            invalidate();
        });
        valueAnimatorOfFloat.start();
        return valueAnimatorOfFloat;
    }

    public final void c(int i, boolean z) {
        int i3 = this.j - 1;
        int iMax = Math.max(0, Math.min(i3, i));
        this.u = iMax;
        float f = iMax;
        float f2 = f / i3;
        float f3 = (f * this.D) + this.C;
        ValueAnimator valueAnimator = this.y;
        if (!z) {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimator2 = this.z;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            ValueAnimator valueAnimator3 = this.A;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
            }
            this.x = f2;
            this.w = f2;
            this.E = f3;
            a();
            invalidate();
            return;
        }
        this.y = b(valueAnimator, this.w, f2, K, f4 -> this.w = f4);
        this.z = b(this.z, this.x, f2, L, f4 -> this.x = f4);
        if (this.B != null) {
            float f4 = this.E;
            if (f3 != f4) {
                this.A = b(this.A, f4, f3, AnimInterpolators.h, f5 -> {
                    this.E = f5;
                    a();
                });
            }
        }
    }

    public final void d(int i) {
        if (this.B == null || i <= 0) {
            return;
        }
        float f = i;
        this.H.setShader(new LinearGradient(f * 0.1f, 0.0f, f * 0.9f, 0.0f, this.B, (float[]) null, Shader.TileMode.CLAMP));
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.z;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        ValueAnimator valueAnimator3 = this.A;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float width = getWidth();
        float f = 0.1f * width;
        float f2 = width * 0.9f;
        int[] iArr = this.B;
        Paint paint = this.l;
        float f3 = 15.0f;
        Paint paint2 = this.k;
        float f4 = 2.0f;
        RectF rectF = this.m;
        float f5 = this.h;
        if (iArr == null) {
            float f6 = 13.0f * f5;
            paint2.setColor(this.n);
            float f7 = (f5 * 4.0f) + f6;
            rectF.set(f, f6, f2, f7);
            canvas.drawRoundRect(rectF, f5 * 2.0f, f5 * 2.0f, paint2);
            float f8 = f2 - f;
            float f9 = (this.w * f8) + f;
            int i = this.o;
            if (f9 > f) {
                paint.setColor((16777215 & i) | Integer.MIN_VALUE);
                rectF.set(f, f6, f9, f7);
                canvas.drawRoundRect(rectF, f5 * 2.0f, f5 * 2.0f, paint);
                paint2.setColor(i);
                canvas.drawRoundRect(rectF, f5 * 2.0f, f5 * 2.0f, paint2);
            }
            float f10 = this.i / 2.0f;
            int i2 = 0;
            while (true) {
                int i3 = this.j;
                if (i2 >= i3) {
                    break;
                }
                float f11 = ((i2 * f8) / (i3 - 1.0f)) + f;
                paint2.setColor(i2 <= this.u ? i : this.p);
                float f12 = f3;
                float f13 = f4;
                rectF.set(f11 - f10, (f5 * f3) - f10, f11 + f10, (f5 * f12) + f10);
                canvas.drawRoundRect(rectF, f5 * f13, f5 * f13, paint2);
                i2++;
                f3 = f12;
                f4 = f13;
            }
        } else {
            rectF.set(f, 12.0f * f5, f2, 18.0f * f5);
            canvas.drawRoundRect(rectF, f5 * 3.0f, 3.0f * f5, this.H);
            Paint paint3 = this.I;
            Paint.FontMetrics fontMetrics = paint3.getFontMetrics();
            float f14 = (f5 * 15.0f) - ((fontMetrics.ascent + fontMetrics.descent) / 2.0f);
            paint3.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText(this.F, f - (f5 * 14.0f), f14, paint3);
            paint3.setTextAlign(Paint.Align.LEFT);
            canvas.drawText(this.G, (14.0f * f5) + f2, f14, paint3);
        }
        float f15 = f3;
        float f16 = ((f2 - f) * this.x) + f;
        paint.setColor(this.s);
        rectF.set(f16 - (f5 * 11.0f), 6.0f * f5, (f5 * 11.0f) + f16, 28.0f * f5);
        canvas.drawRoundRect(rectF, f5 * 7.0f, f5 * 7.0f, paint);
        paint2.setColor(this.r);
        rectF.set(f16 - (f5 * f15), 0.0f, (f5 * f15) + f16, 30.0f * f5);
        canvas.drawRoundRect(rectF, f5 * 11.0f, f5 * 11.0f, paint2);
        paint2.setColor(this.q);
        rectF.set(f16 - (f5 * 11.0f), f5 * 4.0f, (11.0f * f5) + f16, 26.0f * f5);
        canvas.drawRoundRect(rectF, f5 * 7.0f, f5 * 7.0f, paint2);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        d(i);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        TextureScaleTweenCallback m31Var;
        int i;
        int i2;
        if (isEnabled()) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
                this.v = -1;
            }
            if (actionMasked == 0 || actionMasked == 2) {
                float x = motionEvent.getX() / Math.max(1, getWidth());
                int i3 = this.j - 1;
                int iMax = Math.max(0, Math.min(i3, Math.round(((x - 0.1f) / 0.8f) * i3)));
                if (iMax != this.u && iMax != this.v && (m31Var = this.t) != null) {
                    this.v = iMax;
                    switch (m31Var.h) {
                        case 2:
                            TextureSheet q31Var = m31Var.i;
                            if (q31Var.h() && !q31Var.Q0 && (i = (iMax * 5) + 50) != q31Var.z0) {
                                q31Var.z0 = i;
                                q31Var.n(true);
                            }
                            break;
                        default:
                            TextureSheet q31Var2 = m31Var.i;
                            if (q31Var2.h() && !q31Var2.Q0 && (i2 = iMax + 8) != q31Var2.A0) {
                                q31Var2.A0 = i2;
                                q31Var2.n(true);
                            }
                            break;
                    }
                }
            }
            return true;
        }
        return false;
    }
}
