package com.example.ui.zayon;

import com.example.R;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.view.View;
import java.util.Arrays;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/wf0.smali */
public final class wf0 extends View {
    public static final String[] J = {"r_memory", "r_view_in_ar", "r_memory_alt", "r_battery_5_bar", "r_device_thermostat", "r_speed", "r_schedule"};
    public final int[] A;
    public String B;
    public final String[] C;
    public final float[] D;
    public final float[] E;
    public final float[] F;
    public final int[] G;
    public final int[] H;
    public final ValueAnimator[] I;
    public final OverlayTheme h;
    public float i;
    public final Paint j;
    public final Paint k;
    public final Paint l;
    public final RectF m;
    public final Typeface n;
    public final Typeface o;
    public Paint p;
    public Paint q;
    public final int r;
    public final int s;
    public final int t;
    public final int u;
    public final int v;
    public final int w;
    public float x;
    public float y;
    public final boolean[] z;

    public wf0(OverlayTheme ck0Var) {
        super(ck0Var.a);
        this.j = new Paint(1);
        Paint paint = new Paint(1);
        this.k = paint;
        Paint paint2 = new Paint(1);
        this.l = paint2;
        this.m = new RectF();
        this.x = 1.0f;
        this.z = new boolean[7];
        int[] iArr = new int[7];
        this.A = iArr;
        this.B = "";
        this.C = new String[7];
        this.D = new float[7];
        this.E = new float[7];
        this.F = new float[7];
        int[] iArr2 = new int[7];
        this.G = iArr2;
        int[] iArr3 = new int[7];
        this.H = iArr3;
        this.I = new ValueAnimator[7];
        this.h = ck0Var;
        paint.setStyle(Paint.Style.STROKE);
        this.r = c(com.example.R.color.zy_mon_capsule);
        this.s = c(com.example.R.color.zy_mon_line);
        this.t = c(com.example.R.color.zy_mon_sep);
        int iC = c(com.example.R.color.zy_mon_value);
        this.u = iC;
        this.v = c(com.example.R.color.zy_mon_warn);
        this.w = c(com.example.R.color.zy_mon_hot);
        paint2.setColor(c(com.example.R.color.zy_mon_icon));
        Typeface typefaceA = FontResourcesCompat.a(getContext(), com.example.R.font.geist_medium);
        this.n = typefaceA == null ? Typeface.DEFAULT : typefaceA;
        Typeface typefaceA2 = FontResourcesCompat.a(getContext(), com.example.R.font.geist_semibold);
        this.o = typefaceA2 == null ? Typeface.DEFAULT : typefaceA2;
        Arrays.fill(iArr, -1);
        Arrays.fill(iArr2, iC);
        Arrays.fill(iArr3, iC);
        e(ck0Var.e);
    }

    public static void b(Canvas canvas, Paint paint, boolean z, String str, float f, float f2) {
        OverlayTheme.d(canvas, paint, str, f, OverlayTheme.c(paint, z, pj.d(paint, z, 2.0f, f2)));
    }

    public final float a(float[] fArr) {
        float f = 28.0f;
        int i = 0;
        for (int i2 = 0; i2 < 7; i2++) {
            if (this.z[i2]) {
                i++;
                f = fArr[i2] + 21.0f + 2.0f + this.F[i2] + f;
            }
        }
        return i > 1 ? ((i - 1) * 25.0f) + f : f;
    }

    public final int c(int i) {
        int color = getContext().getColor(i);
        return (color & 16777215) | (Math.min(255, Math.round(Color.alpha(color) / 0.8f)) << 24);
    }

    public final void d(int i) {
        String strValueOf = "—";
        if (i != 6) {
            int i2 = this.A[i];
            if (i2 >= 0) {
                strValueOf = String.valueOf(i2);
            }
        } else if (!this.B.isEmpty()) {
            strValueOf = this.B;
        }
        String[] strArr = this.C;
        strArr[i] = strValueOf;
        float fMeasureText = this.p.measureText(strArr[i]) / this.i;
        float[] fArr = this.D;
        fArr[i] = fMeasureText;
        float[] fArr2 = this.E;
        fArr2[i] = Math.max(fArr2[i], fArr[i]);
    }

    public final void e(float f) {
        this.i = f;
        OverlayTheme ck0Var = this.h;
        ck0Var.getClass();
        Paint paintL = OverlayTheme.l(this.o, 15.0f, 0.0f, this.u, f);
        this.p = paintL;
        paintL.setFontFeatureSettings("tnum");
        int iC = c(com.example.R.color.zy_mon_unit);
        float f2 = this.i;
        ck0Var.getClass();
        this.q = OverlayTheme.l(this.n, 11.0f, 0.0f, iC, f2);
        Paint.FontMetrics fontMetrics = this.p.getFontMetrics();
        this.y = (-(fontMetrics.ascent + fontMetrics.descent)) / 2.0f;
        for (int i = 0; i < 7; i++) {
            this.F[i] = this.q.measureText(a91.k[i]) / this.i;
            this.E[i] = 0.0f;
            d(i);
        }
        invalidate();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x003c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0042  */
    /* JADX WARN: Code duplicated, block: B:28:0x0044  */
    public final boolean f(int[] iArr, String str) {
        boolean[] zArr;
        char c;
        int i = 0;
        boolean z = false;
        while (true) {
            int[] iArr2 = this.A;
            int length = iArr2.length;
            zArr = this.z;
            if (i >= length) {
                break;
            }
            int i2 = iArr2[i];
            int i3 = iArr[i];
            if (i2 != i3) {
                if (zArr[i]) {
                    z = true;
                }
                iArr2[i] = i3;
                d(i);
                int i4 = iArr2[i];
                int i5 = 2;
                int i6 = this.u;
                if (i4 >= 0 && i != 6) {
                    if (i == 0 || i == 1) {
                        if (i4 >= 98) {
                            c = 2;
                        } else if (i4 >= 85) {
                            c = 1;
                        } else {
                            c = 0;
                        }
                    } else if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i4 < 30) {
                                    c = 2;
                                } else if (i4 < 55) {
                                    c = 1;
                                } else {
                                    c = 0;
                                }
                            } else if (i4 >= 45) {
                                c = 2;
                            } else if (i4 >= 42) {
                                c = 1;
                            } else {
                                c = 0;
                            }
                        } else if (i4 <= 15) {
                            c = 2;
                        } else if (i4 <= 25) {
                            c = 1;
                        } else {
                            c = 0;
                        }
                    } else if (i4 >= 90) {
                        c = 2;
                    } else if (i4 >= 75) {
                        c = 1;
                    } else {
                        c = 0;
                    }
                    if (c == 2) {
                        i6 = this.w;
                    } else if (c == 1) {
                        i6 = this.v;
                    }
                }
                int i7 = i6;
                int[] iArr3 = this.H;
                if (i7 != iArr3[i]) {
                    iArr3[i] = i7;
                    ValueAnimator[] valueAnimatorArr = this.I;
                    hd.d(valueAnimatorArr[i]);
                    valueAnimatorArr[i] = null;
                    boolean z2 = zArr[i];
                    int[] iArr4 = this.G;
                    if (z2 && isAttachedToWindow()) {
                        valueAnimatorArr[i] = hd.g(iArr4[i], i7, 300L, AnimInterpolators.h, new r40(this, i, i5));
                    } else {
                        iArr4[i] = i7;
                    }
                }
            }
            i++;
        }
        if (!str.equals(this.B)) {
            if (zArr[6]) {
                z = true;
            }
            this.B = str;
            d(6);
        }
        if (z) {
            invalidate();
        }
        return z;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        int i = 0;
        while (true) {
            ValueAnimator[] valueAnimatorArr = this.I;
            if (i >= valueAnimatorArr.length) {
                super.onDetachedFromWindow();
                return;
            }
            hd.d(valueAnimatorArr[i]);
            valueAnimatorArr[i] = null;
            this.G[i] = this.H[i];
            i++;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int iSave;
        float f;
        Canvas canvas2 = canvas;
        float[] fArr = this.D;
        float fA = a(fArr);
        float f2 = this.i;
        float f3 = fA * f2;
        float f4 = 36.0f * f2;
        float f5 = f2 * 18.0f;
        if (this.x < 1.0f) {
            iSave = canvas2.save();
            canvas2.clipRect(0.0f, 0.0f, this.x * f3, getHeight());
        } else {
            iSave = -1;
        }
        int i = iSave;
        RectF rectF = this.m;
        rectF.set(0.0f, 0.0f, f3, f4);
        int i2 = this.r;
        Paint paint = this.j;
        paint.setColor(i2);
        canvas2.drawRoundRect(rectF, f5, f5, paint);
        float f6 = this.i * 0.5f;
        float f7 = f6 / 2.0f;
        rectF.inset(f7, f7);
        int i3 = this.s;
        Paint paint2 = this.k;
        paint2.setColor(i3);
        paint2.setStrokeWidth(f6);
        float f8 = f5 - f7;
        canvas2.drawRoundRect(rectF, f8, f8, paint2);
        float f9 = f4 / 2.0f;
        float f10 = f9 + this.y;
        boolean z = true;
        float f11 = 14.0f;
        int i4 = 0;
        while (i4 < 7) {
            if (this.z[i4]) {
                if (!z) {
                    float f12 = f11 + 12.0f;
                    paint.setColor(this.t);
                    float f13 = this.i;
                    canvas2.drawRect(f12 * f13, f9 - (f13 * 7.0f), (f12 + 1.0f) * f13, (f13 * 7.0f) + f9, paint);
                    f11 = f12 + 13.0f;
                }
                float f14 = f11;
                String str = J[i4];
                float f15 = this.i;
                f = f9;
                canvas2 = canvas;
                OverlayTheme.i(canvas2, str, (8.0f + f14) * f15, f, f15 * 16.0f, this.l);
                float f16 = f14 + 21.0f;
                this.p.setColor(this.G[i4]);
                OverlayTheme.d(canvas2, this.p, this.C[i4], this.i * f16, f10);
                float f17 = fArr[i4] + 2.0f + f16;
                String[] strArr = a91.k;
                if (!strArr[i4].isEmpty()) {
                    OverlayTheme.d(canvas2, this.q, strArr[i4], this.i * f17, f10);
                }
                f11 = f17 + this.F[i4];
                z = false;
            } else {
                paint = paint;
                f = f9;
            }
            i4++;
            f9 = f;
            paint = paint;
        }
        if (i >= 0) {
            canvas2.restoreToCount(i);
        }
    }
}
