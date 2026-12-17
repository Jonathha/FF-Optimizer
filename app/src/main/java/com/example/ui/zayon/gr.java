package com.example.ui.zayon;

import com.example.R;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.view.MotionEvent;
import android.view.View;
import com.zayon.optimize.core.ZyCore;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/gr.smali */
public final class gr extends View {
    public static final int[] t0 = {100, 220, 100, 500};
    public static final int[] u0 = {1, 4, 5, 10};
    public final int A;
    public float B;
    public float C;
    public float D;
    public float E;
    public boolean F;
    public boolean G;
    public final boolean H;
    public final RectF I;
    public final Paint J;
    public final Paint K;
    public final Paint L;
    public final Paint M;
    public final Paint N;
    public final Paint O;
    public final Path P;
    public final Paint Q;
    public final Paint R;
    public final Paint S;
    public final Paint T;
    public final Paint U;
    public final Paint V;
    public final Paint W;
    public final Paint a0;
    public final int b0;
    public final int c0;
    public final int d0;
    public final int e0;
    public final int f0;
    public final int g0;
    public final int[] h;
    public final int h0;
    public final OverlayTheme i;
    public final int i0;
    public final hu3 j;
    public final int j0;
    public final boolean k;
    public final int k0;
    public final c1 l;
    public final int l0;
    public boolean m;
    public int m0;
    public final y4 n;
    public int n0;
    public final float o;
    public float o0;
    public final float p;
    public float p0;
    public final float q;
    public float q0;
    public final float r;
    public float r0;
    public final int[] s;
    public boolean s0;
    public final String t;
    public final String u;
    public final String[] v;
    public final String w;
    public final String x;
    public final String y;
    public final OverlayControlConfig z;

    /* JADX WARN: Illegal instructions before constructor call */
    public gr(OverlayTheme ck0Var, OverlayControlConfig fl0Var, boolean z, hu3 hu3Var) {
        super(ck0Var.a);
        Context context = ck0Var.a;
        int i;
        int[] iArr;
        Typeface typeface = ck0Var.j;
        Typeface typeface2 = ck0Var.p;
        this.I = new RectF();
        this.J = new Paint(1);
        Paint paint = new Paint(1);
        this.K = paint;
        this.L = new Paint(1);
        this.M = new Paint(1);
        this.N = new Paint(1);
        Paint paint2 = new Paint(1);
        this.O = paint2;
        this.P = new Path();
        this.m0 = 0;
        this.i = ck0Var;
        this.j = hu3Var;
        this.k = z;
        this.l = z ? null : new c1(ck0Var);
        this.n = new y4(8, hu3Var);
        float f = ck0Var.b;
        this.o = f;
        float f2 = ck0Var.f / f;
        this.p = f2;
        float f3 = ck0Var.g / f;
        this.q = f3;
        OverlayControlConfig fl0VarA = fl0Var.a();
        int i2 = fl0VarA.a;
        this.z = fl0VarA;
        boolean z2 = i2 == 1;
        boolean z3 = i2 == 2;
        this.H = z3;
        int i3 = ZyCore.premium() ? 100 : 35;
        this.A = i3;
        if (fl0VarA.c > i3) {
            fl0VarA.c = i3;
        }
        if (z3) {
            iArr = new int[]{1, 2};
            i = 2;
        } else {
            i = 2;
            iArr = z2 ? new int[]{0, 1, 2, 3} : new int[]{0, 1, 2};
        }
        this.s = iArr;
        this.h = new int[]{1, i2 == i ? 10 : 80, 0, 0};
        float length = (iArr.length * 55.0f) + 48.0f + 23.0f;
        this.r = length;
        this.t = context.getString(z3 ? com.example.R.string.tp_drag_title_fire : z2 ? com.example.R.string.tp_drag_title_stable : com.example.R.string.tp_drag_title_drag);
        this.u = z2 ? "STABLE" : "DRAG";
        this.v = new String[]{"", context.getString(com.example.R.string.tp_drag_label_size), context.getString(com.example.R.string.tp_drag_label_opacity), context.getString(com.example.R.string.tp_drag_label_delay)};
        this.w = context.getString(com.example.R.string.tp_drag_max_free);
        this.x = context.getString(com.example.R.string.tp_drag_move_hint);
        this.y = context.getString(com.example.R.string.tp_drag_saved);
        this.B = fr.b(ck0Var, fl0VarA);
        this.C = fr.c(ck0Var, fl0VarA);
        float f4 = 20.0f;
        if (z3) {
            f4 = 20.0f + (ck0Var.h / f);
        } else if (this.B <= f2 / 2.0f) {
            f4 = ((f2 - 8.0f) - 12.0f) - 280.0f;
        }
        this.D = f4;
        this.E = b((f3 - length) / 2.0f, 8.0f, (f3 - 8.0f) - length);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setStyle(style);
        paint2.setStrokeWidth(1.0f);
        paint2.setPathEffect(new DashPathEffect(new float[]{4.0f, 4.0f}, 0.0f));
        int iD = d(com.example.R.color.zy_accent);
        this.b0 = iD;
        int iD2 = d(com.example.R.color.zy_text_hi);
        this.c0 = iD2;
        int iD3 = d(com.example.R.color.zy_mc_dim);
        this.d0 = iD3;
        this.e0 = d(com.example.R.color.zy_mc_fill);
        int iD4 = d(com.example.R.color.zy_on_accent);
        this.f0 = iD4;
        this.g0 = d(com.example.R.color.zy_ov_hex);
        this.h0 = d(com.example.R.color.zy_accent_16);
        this.i0 = d(com.example.R.color.zy_accent_25);
        this.j0 = d(com.example.R.color.zy_accent_45);
        this.k0 = d(com.example.R.color.zy_accent_50);
        this.l0 = OverlayTheme.a(iD2, 0.4f);
        this.Q = OverlayTheme.l(typeface2, 10.0f, 0.22f, iD3, 1.0f);
        this.R = OverlayTheme.l(typeface2, 11.0f, 0.16f, iD2, 1.0f);
        this.S = OverlayTheme.l(typeface2, 16.0f, 0.0f, iD, 1.0f);
        this.T = OverlayTheme.l(typeface, 11.0f, 0.0f, iD2, 1.0f);
        this.U = OverlayTheme.l(typeface2, 12.0f, 0.0f, iD, 1.0f);
        this.V = OverlayTheme.l(typeface, 8.5f, 0.0f, iD3, 1.0f);
        this.W = OverlayTheme.l(typeface2, 10.0f, 0.18f, iD4, 1.0f);
        this.a0 = OverlayTheme.l(typeface2, 8.0f, 0.16f, ck0Var.e0, 1.0f);
    }

    public static float b(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f3, f));
    }

    public static boolean h(float f, float f2, float f3, float f4, float f5, float f6) {
        return f >= f3 && f <= f3 + f5 && f2 >= f4 && f2 <= f4 + f6;
    }

    public static float i(Paint paint, float f) {
        return OverlayTheme.c(paint, true, pj.d(paint, true, 2.0f, f));
    }

    public static int j(float f, float f2, Canvas canvas, boolean z) {
        int iSave = canvas.save();
        if (z) {
            canvas.scale(0.96f, 0.96f, f, f2);
        }
        return iSave;
    }

    public final Path a(float f, float f2, float f3, float f4, float f5) {
        Path path = this.P;
        path.reset();
        path.moveTo(f + f5, f2);
        float f6 = f3 + f;
        path.lineTo(f6, f2);
        float f7 = f4 + f2;
        path.lineTo(f6, f7 - f5);
        path.lineTo(f6 - f5, f7);
        path.lineTo(f, f7);
        path.lineTo(f, f2 + f5);
        path.close();
        return path;
    }

    public final void c() {
        float f = this.z.d / 2.0f;
        float f2 = f + 8.0f;
        this.B = b(this.B, f2, (this.p - 8.0f) - f);
        this.C = b(this.C, f2, (this.q - 8.0f) - f);
    }

    public final int d(int i) {
        return HueShiftContextWrapper.a(getContext(), i);
    }

    public final void e(Canvas canvas, float f, float f2, String str, boolean z) {
        float f3 = f + 13.0f;
        int iJ = j(f3, f2, canvas, z);
        float f4 = f2 - 13.0f;
        Path path = this.P;
        path.reset();
        float f5 = 6.5f + f;
        float f6 = f4 + 0.75f;
        path.moveTo(f5, f6);
        float f7 = 19.5f + f;
        path.lineTo(f7, f6);
        float f8 = 13.0f + f4;
        path.lineTo(f + 25.25f, f8);
        float f9 = f4 + 25.25f;
        path.lineTo(f7, f9);
        path.lineTo(f5, f9);
        path.lineTo(f + 0.75f, f8);
        path.close();
        int i = this.e0;
        Paint paint = this.J;
        paint.setColor(i);
        canvas.drawPath(path, paint);
        g(canvas, str, f3, f2, 16.0f, this.c0);
        canvas.restoreToCount(iJ);
    }

    public final int f(float f, float f2) {
        float f3 = this.D;
        float f4 = this.E;
        if (!h(f, f2, f3, f4, 280.0f, this.r)) {
            float f5 = f - this.B;
            float f6 = f2 - this.C;
            float fMax = Math.max(24.0f, this.z.d / 2.0f);
            return (f6 * f6) + (f5 * f5) <= fMax * fMax ? 6 : 0;
        }
        float f7 = ((280.0f + f3) - 14.0f) - 26.0f;
        float f8 = (f7 - 6.0f) - 26.0f;
        float f9 = f4 + 10.0f;
        if (h(f, f2, f8, f9, 26.0f, 30.0f)) {
            return 1;
        }
        if (h(f, f2, f7, f9, 26.0f, 30.0f)) {
            return 2;
        }
        float f10 = f;
        if (h(f10, f2, f3, f4, (f8 - f3) - 4.0f, 42.0f)) {
            return 7;
        }
        float f11 = f3 + 14.0f;
        int i = 0;
        while (true) {
            int[] iArr = this.s;
            if (i >= iArr.length) {
                return 0;
            }
            float f12 = (i * 55.0f) + 48.0f + f4 + 32.0f;
            this.n0 = iArr[i];
            float f13 = f12 - 17.0f;
            float f14 = f10;
            if (h(f14, f2, f11 - 4.0f, f13, 34.0f, 34.0f)) {
                return 3;
            }
            if (h(f14, f2, (252.0f + f11) - 30.0f, f13, 34.0f, 34.0f)) {
                return 4;
            }
            if (h(f14, f2, f11 + 32.0f, f12 - 14.0f, 188.0f, 28.0f)) {
                return 5;
            }
            i++;
            f10 = f14;
        }
    }

    public final void g(Canvas canvas, String str, float f, float f2, float f3, int i) {
        Paint paint = this.M;
        paint.setColor(i);
        OverlayTheme.i(canvas, str, f, f2, f3, paint);
    }

    public final void k(int i, int i2) {
        int iMax = Math.max(this.h[i], Math.min(i == 0 ? this.A : t0[i], i2));
        OverlayControlConfig fl0Var = this.z;
        if (i == 0) {
            fl0Var.c = iMax;
        } else if (i == 1) {
            fl0Var.d = iMax;
        } else if (i == 2) {
            fl0Var.e = iMax;
        } else {
            fl0Var.f = iMax;
        }
        if (i == 1) {
            c();
        }
        invalidate();
    }

    public final void l(int i, float f) {
        float f2 = this.D + 14.0f + 32.0f;
        int[] iArr = this.h;
        k(i, Math.round((b((f - f2) / 188.0f, 0.0f, 1.0f) * (t0[i] - iArr[i])) + iArr[i]));
    }

    public final int m(int i) {
        OverlayControlConfig fl0Var = this.z;
        if (i == 0) {
            return fl0Var.c;
        }
        if (i == 1) {
            return fl0Var.d;
        }
        return i == 2 ? fl0Var.e : fl0Var.f;
    }

    public final String n(int i) {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(m(i));
        if (i == 1) {
            str = "dp";
        } else {
            str = i == 3 ? "ms" : "%";
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.n);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint;
        float f;
        Paint paint2;
        float f2;
        Paint paint3;
        int i;
        gr grVar = this;
        canvas.save();
        float f3 = grVar.o;
        canvas.scale(f3, f3);
        boolean z = grVar.s0 && grVar.m0 == 6;
        float f4 = grVar.q;
        int i2 = grVar.i0;
        float f5 = grVar.p;
        Paint paint4 = grVar.O;
        if (z) {
            paint4.setColor(i2);
            canvas.drawRect(8.5f, 8.5f, (f5 - 8.0f) - 0.5f, (f4 - 8.0f) - 0.5f, paint4);
        }
        int i3 = grVar.c0;
        boolean z2 = grVar.H;
        if (z || z2) {
            paint4.setColor(z ? grVar.l0 : OverlayTheme.a(i3, 0.2f));
            float f6 = grVar.B;
            canvas.drawLine(f6, 0.0f, f6, grVar.q, paint4);
            float f7 = grVar.C;
            canvas.drawLine(0.0f, f7, grVar.p, f7, paint4);
        }
        int iSaveLayerAlpha = grVar.k ? -1 : canvas.saveLayerAlpha(0.0f, 0.0f, grVar.p, grVar.q, 89);
        OverlayControlConfig fl0Var = grVar.z;
        float f8 = (fl0Var.d / 2.0f) + 2.0f;
        float f9 = grVar.B;
        float f10 = grVar.C;
        int i4 = iSaveLayerAlpha;
        int iSaveLayerAlpha2 = canvas.saveLayerAlpha(f9 - f8, f10 - f8, f9 + f8, f10 + f8, Math.round((fl0Var.e / 100.0f) * 0.3f * 255.0f));
        int i5 = fl0Var.a;
        float f11 = grVar.B;
        float f12 = grVar.C;
        float f13 = fl0Var.d;
        int i6 = grVar.g0;
        Paint paint5 = grVar.L;
        int i7 = grVar.b0;
        Paint paint6 = grVar.J;
        Canvas canvas2 = canvas;
        fr.d(canvas2, i5, f11, f12, f13, i7, i6, paint6, paint5);
        canvas2.restoreToCount(iSaveLayerAlpha2);
        int i8 = fl0Var.e;
        int i9 = grVar.k0;
        if (i8 < 20) {
            paint4.setColor(i9);
            canvas2.drawCircle(grVar.B, grVar.C, (fl0Var.d / 2.0f) - 1.0f, paint4);
        }
        float f14 = grVar.D;
        float f15 = grVar.E;
        String str = grVar.x;
        Paint paint7 = grVar.V;
        Paint paint8 = grVar.N;
        int i10 = grVar.h0;
        String[] strArr = grVar.v;
        Paint paint9 = grVar.T;
        int[] iArr = grVar.s;
        int i11 = grVar.e0;
        String str2 = grVar.t;
        Paint paint10 = grVar.R;
        int i12 = grVar.b0;
        int i13 = grVar.g0;
        int i14 = i10;
        float f16 = grVar.r;
        int[] iArr2 = grVar.h;
        Paint paint11 = grVar.U;
        int[] iArr3 = t0;
        float f17 = 4.0f;
        Paint paint12 = grVar.K;
        if (z2) {
            float f18 = f14 + 280.0f;
            Paint paint13 = paint11;
            RectF rectF = grVar.I;
            rectF.set(f14, f15, f18, f16 + f15);
            paint6.setColor(OverlayTheme.a(i13, 0.94f));
            canvas2.drawRoundRect(rectF, 18.0f, 18.0f, paint6);
            rectF.inset(0.5f, 0.5f);
            paint12.setColor(i2);
            paint12.setStrokeWidth(1.0f);
            canvas2.drawRoundRect(rectF, 17.5f, 17.5f, paint12);
            paint6.setColor(OverlayTheme.a(i3, 0.25f));
            float f19 = 140.0f + f14;
            float f20 = 9.0f;
            rectF.set(f19 - 16.0f, f15 + 5.0f, f19 + 16.0f, f15 + 9.0f);
            canvas2.drawRoundRect(rectF, 2.0f, 2.0f, paint6);
            float f21 = f15 + 14.0f + 11.0f;
            OverlayTheme.d(canvas2, paint10, str2, f14 + 16.0f, i(paint10, f21));
            float f22 = (f18 - 14.0f) - 26.0f;
            float f23 = ((f22 - 6.0f) - 26.0f) + 13.0f;
            int iJ = j(f23, f21, canvas2, grVar.m0 == 1);
            paint6.setColor(i11);
            canvas2.drawCircle(f23, f21, 13.0f, paint6);
            int i15 = i11;
            int[] iArr4 = iArr;
            grVar.g(canvas2, "close", f23, f21, 15.0f, grVar.c0);
            canvas2.restoreToCount(iJ);
            float f24 = f22 + 13.0f;
            int iJ2 = j(f24, f21, canvas2, grVar.m0 == 2);
            paint6.setColor(i12);
            canvas2.drawCircle(f24, f21, 13.0f, paint6);
            grVar.g(canvas2, "check", f24, f21, 15.0f, grVar.f0);
            canvas2.restoreToCount(iJ2);
            float f25 = f14 + 14.0f;
            int i16 = 0;
            while (i16 < iArr4.length) {
                int i17 = iArr4[i16];
                float f26 = (i16 * 55.0f) + f15 + 48.0f;
                float f27 = f26 + 7.5f;
                String strN = grVar.n(i17);
                float f28 = f25;
                int i18 = i16;
                int[] iArr5 = iArr4;
                OverlayTheme.d(canvas2, paint9, strArr[i17], f28 + 2.0f, OverlayTheme.c(paint9, false, pj.d(paint9, false, 2.0f, f27)));
                float f29 = f28 + 252.0f;
                Paint paint14 = paint13;
                OverlayTheme.d(canvas2, paint14, strN, (f29 - 2.0f) - paint14.measureText(strN), i(paint14, f27));
                float f30 = f26 + 15.0f + f17 + 13.0f;
                float f31 = f28 + 13.0f;
                int iJ3 = j(f31, f30, canvas2, grVar.m0 == 3 && grVar.n0 == i17);
                paint6.setColor(i15);
                canvas2.drawCircle(f31, f30, 13.0f, paint6);
                paint13 = paint14;
                int i19 = i15;
                grVar.g(canvas2, "remove", f31, f30, 15.0f, grVar.c0);
                canvas2.restoreToCount(iJ3);
                float f32 = f28 + 32.0f;
                int iM = grVar.m(i17);
                int i20 = iArr2[i17];
                float fB = b((iM - i20) / (iArr3[i17] - i20), 0.0f, 1.0f);
                float f33 = f30 - 2.0f;
                float f34 = f30 + 2.0f;
                rectF.set(f32, f33, f32 + 188.0f, f34);
                paint6.setColor(i14);
                canvas2.drawRoundRect(rectF, 2.0f, 2.0f, paint6);
                float f35 = (fB * 188.0f) + f32;
                rectF.set(f32, f33, f35, f34);
                paint6.setColor(i12);
                canvas2.drawRoundRect(rectF, 2.0f, 2.0f, paint6);
                paint8.setColor(i3);
                paint8.setShadowLayer(f17, 0.0f, 1.0f, OverlayTheme.a(-16777216, 0.45f));
                float f36 = f20;
                canvas2.drawCircle(f35, f30, f36, paint8);
                paint8.clearShadowLayer();
                float f37 = f29 - 13.0f;
                int iJ4 = j(f37, f30, canvas2, grVar.m0 == 4 && grVar.n0 == i17);
                paint6.setColor(i19);
                canvas2.drawCircle(f37, f30, 13.0f, paint6);
                grVar.g(canvas2, "add", f37, f30, 15.0f, grVar.c0);
                canvas2.restoreToCount(iJ4);
                f20 = f36;
                i15 = i19;
                f25 = f28;
                iArr4 = iArr5;
                f17 = 4.0f;
                i16 = i18 + 1;
            }
            OverlayTheme.d(canvas2, paint7, str, f25 + 2.0f, OverlayTheme.c(paint7, false, ((iArr4.length * 55.0f) + (f15 + 48.0f)) - 2.0f));
            paint = paint6;
            f = 2.0f;
        } else {
            Paint paint15 = paint11;
            int[] iArr6 = iArr;
            paint6.setColor(OverlayTheme.a(i13, 0.92f));
            OverlayControlConfig fl0Var2 = fl0Var;
            canvas.drawPath(grVar.a(f14, f15, 280.0f, grVar.r, 12.0f), paint6);
            paint12.setColor(grVar.j0);
            paint12.setStrokeWidth(1.0f);
            canvas.drawPath(grVar.a(f14 + 0.5f, f15 + 0.5f, 279.0f, f16 - 1.0f, 12.0f), paint12);
            float f38 = f15 + 14.0f;
            float f39 = f38 + 11.0f;
            grVar.g(canvas, "drag_indicator", f14 + 22.0f, f39, 16.0f, grVar.d0);
            Paint paint16 = grVar.Q;
            OverlayTheme.d(canvas, paint16, str2, f14 + 34.0f, i(paint16, f39));
            float f40 = ((f14 + 280.0f) - 14.0f) - 26.0f;
            float f41 = (f40 - 6.0f) - 26.0f;
            float f42 = f41 + 13.0f;
            int iJ5 = j(f42, f39, canvas, grVar.m0 == 1);
            paint6.setColor(i11);
            canvas.drawPath(grVar.a(f41, f38, 26.0f, 22.0f, 5.0f), paint6);
            grVar.g(canvas, "close", f42, f39, 16.0f, grVar.c0);
            canvas.restoreToCount(iJ5);
            float f43 = f40 + 13.0f;
            int iJ6 = j(f43, f39, canvas, grVar.m0 == 2);
            paint6.setColor(i12);
            canvas.drawPath(grVar.a(f40, f38, 26.0f, 22.0f, 5.0f), paint6);
            canvas2 = canvas;
            grVar.g(canvas2, "check", f43, f39, 16.0f, grVar.f0);
            canvas2.restoreToCount(iJ6);
            float f44 = f14 + 14.0f;
            int i21 = 0;
            while (i21 < iArr6.length) {
                int i22 = iArr6[i21];
                float f45 = (i21 * 55.0f) + f15 + 48.0f;
                float f46 = f45 + 7.5f;
                String strN2 = grVar.n(i22);
                OverlayTheme ck0Var = grVar.i;
                int i23 = i21;
                Path path = grVar.P;
                int[] iArr7 = iArr6;
                int i24 = grVar.A;
                if (i22 == 0) {
                    OverlayTheme.d(canvas2, paint10, grVar.u, f44, i(paint10, f46));
                    Paint paint17 = grVar.S;
                    float fMeasureText = (f44 + 252.0f) - paint17.measureText(strN2);
                    OverlayTheme.d(canvas2, paint17, strN2, fMeasureText, i(paint17, f46));
                    if (i24 < iArr3[0] && fl0Var2.c >= i24) {
                        Paint paint18 = grVar.a0;
                        String str3 = grVar.w;
                        float fMeasureText2 = paint18.measureText(str3) + 10.0f;
                        float f47 = (fMeasureText - 6.0f) - fMeasureText2;
                        float f48 = f46 - 6.0f;
                        path.reset();
                        path.moveTo(f47 + 4.0f, f48);
                        float f49 = f47 + fMeasureText2;
                        path.lineTo(f49, f48);
                        float f50 = f48 + 12.0f;
                        path.lineTo(f49 - 4.0f, f50);
                        path.lineTo(f47, f50);
                        path.close();
                        paint6.setColor(ck0Var.J);
                        canvas2.drawPath(path, paint6);
                        OverlayTheme.d(canvas2, paint18, str3, f47 + 5.0f, i(paint18, f46));
                    }
                    paint2 = paint15;
                } else {
                    fl0Var2 = fl0Var2;
                    OverlayTheme.d(canvas2, paint9, strArr[i22], f44, OverlayTheme.c(paint9, false, pj.d(paint9, false, 2.0f, f46)));
                    paint2 = paint15;
                    OverlayTheme.d(canvas2, paint2, strN2, (f44 + 252.0f) - paint2.measureText(strN2), i(paint2, f46));
                }
                float f51 = f45 + 15.0f + 4.0f + 13.0f;
                grVar.e(canvas2, f44, f51, "remove", grVar.m0 == 3 && grVar.n0 == i22);
                gr grVar2 = grVar;
                if (i22 != 0 || i24 >= (i = iArr3[i22])) {
                    f2 = 1.0f;
                } else {
                    int i25 = iArr2[i22];
                    f2 = (i24 - i25) / (i - i25);
                }
                float f52 = f44 + 32.0f;
                int iM2 = grVar2.m(i22);
                int i26 = iArr2[i22];
                float fB2 = b((iM2 - i26) / (iArr3[i22] - i26), 0.0f, 1.0f);
                float f53 = f44;
                float f54 = f51 - 4.0f;
                path.reset();
                path.moveTo(f52 + 4.0f, f54);
                float f55 = f52 + 188.0f;
                path.lineTo(f55, f54);
                float f56 = f2;
                float f57 = f54 + 8.0f;
                path.lineTo(f55 - 4.0f, f57);
                path.lineTo(f52, f57);
                path.close();
                int i27 = i14;
                paint6.setColor(i27);
                canvas2.drawPath(path, paint6);
                canvas2.save();
                canvas2.clipPath(path);
                if (f56 < 1.0f) {
                    paint6.setColor(OverlayTheme.a(ck0Var.J, 0.38f));
                    paint3 = paint6;
                    canvas2.drawRect((188.0f * f56) + f52, f54, f55, f57, paint3);
                } else {
                    paint3 = paint6;
                }
                paint3.setColor(i12);
                float f58 = (fB2 * 188.0f) + f52;
                canvas.drawRect(f52, f54, f58, f57, paint3);
                Paint paint19 = paint3;
                canvas.restore();
                canvas.save();
                canvas.rotate(45.0f, f58, f51);
                paint8.setColor(i12);
                paint8.setShadowLayer(5.0f, 0.0f, 0.0f, i9);
                canvas.drawRect(f58 - 6.0f, f51 - 6.0f, f58 + 6.0f, f51 + 6.0f, paint8);
                paint8.clearShadowLayer();
                Paint paint20 = paint12;
                paint20.setColor(grVar2.f0);
                paint20.setStrokeWidth(2.0f);
                canvas.drawRect(f58 - 5.0f, f51 - 5.0f, f58 + 5.0f, f51 + 5.0f, paint20);
                canvas.restore();
                float f59 = (f53 + 252.0f) - 26.0f;
                canvas2 = canvas;
                grVar = grVar2;
                grVar.e(canvas2, f59, f51, "add", grVar2.m0 == 4 && grVar2.n0 == i22);
                i21 = i23 + 1;
                f44 = f53;
                paint15 = paint2;
                i14 = i27;
                paint6 = paint19;
                iArr6 = iArr7;
                paint12 = paint12;
                paint10 = paint10;
                fl0Var2 = fl0Var2;
            }
            int[] iArr8 = iArr6;
            paint = paint6;
            f = 2.0f;
            OverlayTheme.d(canvas2, paint7, str, f44, OverlayTheme.c(paint7, false, ((iArr8.length * 55.0f) + (f15 + 48.0f)) - 2.0f));
        }
        if (i4 >= 0) {
            canvas2.restoreToCount(i4);
            grVar.l.b(f5 / f, f4 / f, canvas2, grVar.m);
        }
        if (grVar.F) {
            Paint paint21 = grVar.W;
            String str4 = grVar.y;
            float fMeasureText3 = paint21.measureText(str4) + 28.0f;
            float f60 = (f5 / 2.0f) - (fMeasureText3 / 2.0f);
            paint.setColor(i12);
            float f61 = f60 + fMeasureText3;
            Canvas canvas3 = canvas2;
            canvas3.drawRect(f60, 14.0f, f61, 40.5f, paint);
            canvas2 = canvas3;
            OverlayTheme.d(canvas2, paint21, str4, f60 + 14.0f, OverlayTheme.c(paint21, true, 21.0f));
        }
        canvas2.restore();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.G) {
            float x = motionEvent.getX();
            float f = this.o;
            float f2 = x / f;
            float y = motionEvent.getY() / f;
            boolean z = this.k;
            float f3 = this.q;
            float f4 = this.p;
            hu3 hu3Var = this.j;
            int i = 0;
            if (z) {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    this.s0 = false;
                    int iF = f(f2, y);
                    this.m0 = iF;
                    this.o0 = f2;
                    this.p0 = y;
                    this.q0 = iF == 7 ? this.D : this.B;
                    this.r0 = iF == 7 ? this.E : this.C;
                    if (iF == 5) {
                        l(this.n0, f2);
                    }
                    invalidate();
                    return true;
                }
                if (actionMasked == 1) {
                    int i2 = this.m0;
                    int i3 = this.n0;
                    this.m0 = 0;
                    this.s0 = false;
                    if ((i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4) && f(f2, y) == i2 && this.n0 == i3) {
                        if (i2 == 1) {
                            this.G = true;
                            hu3Var.u();
                            return true;
                        }
                        if (i2 != 2) {
                            int iM = m(i3);
                            int[] iArr = u0;
                            k(i3, iM + (i2 == 4 ? iArr[i3] : -iArr[i3]));
                        } else if (!this.G) {
                            this.F = true;
                            this.G = true;
                            float f5 = this.B;
                            OverlayControlConfig fl0Var = this.z;
                            fl0Var.g = f5;
                            fl0Var.h = this.C;
                            OverlayControlConfig fl0VarA = fl0Var.a();
                            OverlayPanelController dl0Var = (OverlayPanelController) hu3Var.i;
                            dl0Var.k.V(fl0VarA);
                            fr frVar = dl0Var.r0[fl0VarA.a];
                            if (frVar != null) {
                                frVar.g(dl0Var.Z(fl0VarA));
                            }
                            dl0Var.J(fl0VarA);
                            invalidate();
                            postDelayed(this.n, 700L);
                        }
                    }
                    invalidate();
                    return true;
                }
                if (actionMasked == 2) {
                    int i4 = this.m0;
                    if (i4 == 5) {
                        l(this.n0, f2);
                        return true;
                    }
                    if (i4 == 6 || i4 == 7) {
                        float f6 = f2 - this.o0;
                        float f7 = y - this.p0;
                        if (!this.s0 && Math.hypot(f6, f7) > 3.0d) {
                            this.s0 = true;
                        }
                        if (this.s0) {
                            int i5 = this.m0;
                            float f8 = this.q0;
                            if (i5 == 7) {
                                this.D = Math.round(b(f8 + f6, 8.0f, (f4 - 8.0f) - 280.0f));
                                this.E = Math.round(b(this.r0 + f7, 8.0f, (f3 - 8.0f) - this.r));
                            } else {
                                this.B = Math.round(f8 + f6);
                                this.C = Math.round(this.r0 + f7);
                                c();
                            }
                            invalidate();
                        }
                    }
                } else if (actionMasked == 3) {
                    this.m0 = 0;
                    this.s0 = false;
                    invalidate();
                    return true;
                }
            } else {
                int actionMasked2 = motionEvent.getActionMasked();
                boolean zC = c1.c(f2, y, f4 / 2.0f, f3 / 2.0f);
                if (actionMasked2 == 0) {
                    this.m = zC;
                    if (!zC && f(f2, y) == 1) {
                        i = 1;
                    }
                    this.m0 = i;
                    if (!this.m && i == 0) {
                        OverlayPanelController dl0Var2 = (OverlayPanelController) hu3Var.i;
                        dl0Var2.X(2, dl0Var2.a.getString(com.example.R.string.hd_need_access));
                    }
                    invalidate();
                    return true;
                }
                if (actionMasked2 == 1) {
                    boolean z2 = this.m;
                    boolean z3 = this.m0 == 1;
                    this.m = false;
                    this.m0 = 0;
                    invalidate();
                    if (z2 && zC) {
                        ((OverlayPanelController) hu3Var.i).G();
                        return true;
                    }
                    if (z3 && f(f2, y) == 1) {
                        this.G = true;
                        hu3Var.u();
                        return true;
                    }
                } else if (actionMasked2 == 3) {
                    this.m = false;
                    this.m0 = 0;
                    invalidate();
                    return true;
                }
            }
        }
        return true;
    }
}
