package com.example.ui.zayon;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.SystemClock;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.example.R;
import com.zayon.optimize.core.ZyCore;
import java.util.Locale;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/fm0.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/fm0.smali
 *
 * Full recovery of f(...) and onDraw(Canvas) directly from fm0.smali,
 * with all resource IDs resolved to com.example.R.string.* / com.example.R.drawable.*.
 */
public final class TouchSensitivityPanelView extends View {
    public static final float[] j1 = {0.0f, 70.0f, 30.0f, 44.0f, 430.0f, 12.0f, 476.0f, 0.0f, 684.0f, 0.0f, 730.0f, 12.0f, 1130.0f, 44.0f, 1160.0f, 70.0f};
    public static final float[] k1 = {1160.0f, 1130.0f, 730.0f, 684.0f, 476.0f, 430.0f, 30.0f, 0.0f};
    public static final float[] l1 = {180.0f, 210.0f, 244.0f, 256.0f, 256.0f, 244.0f, 210.0f, 180.0f};
    public static final float[] m1 = {340.0f, 370.0f, 404.0f, 420.0f, 420.0f, 404.0f, 370.0f, 340.0f};
    public static final float[] n1 = {0.0f, 0.7f, 0.88f, 1.0f};
    public static final PathInterpolator o1 = new PathInterpolator(0.3f, 1.5f, 0.5f, 1.0f);
    public static final PathInterpolator p1 = new PathInterpolator(0.3f, 1.3f, 0.5f, 1.0f);
    public static final float[] q1 = {0.0f, 0.0f, 50.0f, 0.0f};
    public static final float[] r1 = {50.0f, 100.0f, 50.0f, 100.0f};

    public final FloatValueTween A;
    public final String A0;
    public final FloatValueTween B;
    public final String B0;
    public final FloatValueTween C;
    public final String C0;
    public final FloatValueTween D;
    public final String D0;
    public final FloatValueTween E;
    public final String E0;
    public final FloatValueTween F;
    public final String F0;
    public final FloatValueTween[] G;
    public final String G0;
    public final Paint H;
    public final String H0;
    public final Paint I;
    public final String I0;
    public final Paint J;
    public final String J0;
    public final Paint K;
    public final String K0;
    public final Path L;
    public final String L0;
    public Paint M;
    public final String M0;
    public Paint N;
    public final String N0;
    public Paint O;
    public final String[] O0;
    public Paint P;
    public final Paint[] P0;
    public Paint Q;
    public final float[] Q0;
    public Paint R;
    public String R0;
    public Paint S;
    public String S0;
    public Paint T;
    public int T0;
    public Paint U;
    public int U0;
    public Paint V;
    public float V0;
    public Paint W;
    public float W0;
    public final float[] X0;
    public final String[] Y0;
    public final Path Z0;
    public Paint a0;
    public final RectF a1;
    public Paint b0;
    public final RectF b1;
    public Paint c0;
    public final RectF c1;
    public Paint d0;
    public final RectF d1;
    public Paint e0;
    public final ColorMatrix e1;
    public Paint f0;
    public final Paint f1;
    public TextPaint g0;
    public int g1;
    public final float h;
    public StaticLayout h0;
    public int h1;
    public final OverlayPanelView i;
    public float i0;
    public boolean i1;
    public final OverlayTheme j;
    public Bitmap j0;
    public final w20 k;
    public Paint k0;
    public final boolean l;
    public Paint l0;
    public TouchSensitivityState m;
    public Paint m0;
    public TouchSensitivityState n;
    public Paint n0;
    public boolean o;
    public Paint o0;
    public final float[] p;
    public Paint p0;
    public final long q;
    public Paint q0;
    public float r;
    public final String r0;
    public float s;
    public final String s0;
    public float t;
    public final String t0;
    public float u;
    public final String u0;
    public float v;
    public final String v0;
    public float w;
    public final String w0;
    public final FloatValueTween x;
    public final String x0;
    public final FloatValueTween y;
    public final String y0;
    public final FloatValueTween z;
    public final String z0;

    public TouchSensitivityPanelView(OverlayPanelView dm0Var, TouchSensitivityState jl0Var, float[] fArr, boolean z, w20 w20Var) {
        super(dm0Var.getContext());
        this.h = ZyCore.premium() ? 5.0f : 2.5f;
        this.q = SystemClock.uptimeMillis();
        this.s = 1.0f;
        this.t = 1.0f;
        this.u = 1.0f;
        this.v = 1.0f;
        this.G = new FloatValueTween[4];
        this.H = new Paint(1);
        Paint paint = new Paint(1);
        this.I = paint;
        this.J = new Paint(1);
        this.K = new Paint(1);
        this.L = new Path();
        new RectF();
        this.i0 = -1.0f;
        this.P0 = new Paint[]{new Paint(1), new Paint(1)};
        this.Q0 = new float[]{-1.0f, -1.0f};
        this.T0 = -1;
        this.U0 = -1;
        this.X0 = new float[2];
        this.Y0 = new String[2];
        this.Z0 = new Path();
        this.a1 = new RectF();
        this.b1 = new RectF();
        this.c1 = new RectF();
        this.d1 = new RectF();
        this.e1 = new ColorMatrix();
        this.f1 = new Paint(3);
        int i = 0;
        this.g1 = 0;
        this.h1 = -1;
        this.i = dm0Var;
        this.j = dm0Var.s;
        this.k = w20Var;
        this.l = z;
        this.m = jl0Var;
        this.p = fArr;
        this.n = jl0Var.a();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.MITER);
        this.x = t(this.n.a ? 1.0f : 0.0f);
        this.y = t(this.n.a ? 1.0f : 0.0f);
        this.z = t(this.n.b ? 1.0f : 0.0f);
        this.A = t(this.n.b ? 1.0f : 0.0f);
        this.B = t(q1[this.n.c]);
        this.C = t(r1[this.n.c]);
        this.D = t(this.n.c == 3 ? 1.0f : 0.0f);
        this.E = t(this.n.a ? 1.0f : 0.35f);
        this.F = t(0.0f);
        while (true) {
            FloatValueTween[] xkVarArr = this.G;
            if (i >= xkVarArr.length) {
                this.r0 = this.j.a.getString(com.example.R.string.tp_sensi_title);
                this.s0 = this.j.a.getString(com.example.R.string.tp_sensi_back);
                this.t0 = this.j.a.getString(com.example.R.string.tp_sensi_feature);
                this.u0 = this.j.a.getString(com.example.R.string.tp_sensi_heading);
                this.v0 = this.j.a.getString(com.example.R.string.tp_sensi_desc);
                this.w0 = this.j.a.getString(com.example.R.string.tp_sensi_row_enable_title);
                this.x0 = this.j.a.getString(com.example.R.string.tp_sensi_row_enable_sub);
                this.y0 = this.j.a.getString(com.example.R.string.tp_sensi_row_accel_title);
                this.z0 = this.j.a.getString(com.example.R.string.tp_sensi_row_accel_sub);
                this.A0 = this.j.a.getString(com.example.R.string.tp_sensi_game_default);
                this.B0 = this.j.a.getString(com.example.R.string.tp_sensi_cancel);
                this.C0 = this.j.a.getString(com.example.R.string.tp_sensi_save);
                this.D0 = this.j.a.getString(com.example.R.string.tp_sensi_saved);
                this.E0 = this.j.a.getString(com.example.R.string.tp_sensi_axis_y);
                this.F0 = this.j.a.getString(com.example.R.string.tp_sensi_axis_x);
                this.G0 = this.j.a.getString(com.example.R.string.tp_sensi_max_free);
                this.H0 = this.j.a.getString(com.example.R.string.tp_sensi_fire_title);
                this.I0 = this.j.a.getString(com.example.R.string.tp_sensi_fire_sub);
                this.J0 = this.j.a.getString(com.example.R.string.tp_access_title);
                this.K0 = this.j.a.getString(com.example.R.string.tp_access_sub);
                this.L0 = this.j.a.getString(com.example.R.string.tp_access_btn);
                this.M0 = this.j.a.getString(com.example.R.string.tp_sensi_summary);
                this.N0 = this.j.a.getString(com.example.R.string.tp_sensi_area);
                this.O0 = new String[]{
                    this.j.a.getString(com.example.R.string.tp_sensi_zone_left),
                    this.j.a.getString(com.example.R.string.tp_sensi_zone_all),
                    this.j.a.getString(com.example.R.string.tp_sensi_zone_right),
                    this.j.a.getString(com.example.R.string.tp_sensi_zone_focus)
                };
                return;
            }
            xkVarArr[i] = t(this.n.c == i ? 1.0f : 0.0f);
            i++;
        }
    }

    public final void a(float f) {
        Path path = this.L;
        path.reset();
        float[] fArr = j1;
        path.moveTo(m(fArr[0]), n(fArr[1]));
        for (int i = 2; i < 16; i += 2) {
            path.lineTo(m(fArr[i]), n(fArr[i + 1]));
        }
        for (int i2 = 0; i2 < 8; i2++) {
            float fM = m(k1[i2]);
            float f2 = l1[i2];
            path.lineTo(fM, n(((m1[i2] - f2) * f) + f2));
        }
        path.close();
    }

    public final void b(Canvas canvas, float f, float f2, float f3, float f4, float f5, int i) {
        c(f, f2, f3, f4, f5);
        Paint paint = this.J;
        paint.setColor(i);
        canvas.drawPath(this.L, paint);
    }

    public final void c(float f, float f2, float f3, float f4, float f5) {
        Path path = this.L;
        path.reset();
        path.moveTo(m(f + f5), n(f2));
        float f6 = f3 + f;
        path.lineTo(m(f6), n(f2));
        float f7 = f4 + f2;
        path.lineTo(m(f6), n(f7 - f5));
        path.lineTo(m(f6 - f5), n(f7));
        path.lineTo(m(f), n(f7));
        path.lineTo(m(f), n(f2 + f5));
        path.close();
    }

    public final void d(Canvas canvas, float f, float f2) {
        OverlayTheme ck0Var = this.j;
        float f3 = ck0Var.c * 2.5f;
        canvas.save();
        canvas.rotate(45.0f, f, f2);
        int i = ck0Var.q;
        Paint paint = this.J;
        paint.setColor(i);
        canvas.drawRect(f - f3, f2 - f3, f + f3, f2 + f3, paint);
        canvas.restore();
    }

    public final void e(float f, boolean z) {
        p((td1.e((f - m(802.0f)) / (this.j.c * 248.0f)) * 4.0f) + 1.0f, z);
    }

    public final void f(float f, float f2, Canvas canvas, String str, String str2, boolean z, boolean z2) {
        int idx = !"Y".equals(str) ? 1 : 0;
        OverlayTheme ck0Var = this.j;
        float f3 = ck0Var.c;
        int i = ck0Var.z;
        int i2 = ck0Var.q;
        int i3 = ck0Var.J;
        float f4 = this.h;
        boolean z3 = f2 >= f4;
        float f5 = f + 13.0f;
        float fMeasure = (14.0f * f3) + this.W.measureText(str);
        float f6 = (17.0f * f3) / 2.0f;
        Paint paint = this.J;
        paint.setColor(i2);
        float fN = n(f5);
        canvas.drawRect(m(744.0f), fN - f6, m(744.0f) + fMeasure, fN + f6, paint);
        OverlayTheme.d(canvas, this.W, str, (7.0f * f3) + m(744.0f), OverlayTheme.c(this.W, true, pj.d(this.W, true, 2.0f, n(f5))));
        OverlayTheme.d(canvas, this.a0, str2, m(744.0f) + fMeasure + (f3 * 10.0f), OverlayTheme.c(this.a0, false, pj.d(this.a0, false, 2.0f, n(f5))));
        String[] strArr = this.Y0;
        float[] fArr = this.X0;
        if (strArr[idx] == null || fArr[idx] != f2) {
            fArr[idx] = f2;
            strArr[idx] = String.format(Locale.US, "%.2f", Float.valueOf(f2));
        }
        String str3 = strArr[idx];
        this.b0.setColor(z3 ? i3 : ck0Var.t);
        float fM = m(1108.0f) - this.b0.measureText(str3);
        OverlayTheme.d(canvas, this.b0, str3, fM, pj.c(this.b0, 0.79f, n(f)));
        if (z3) {
            String str4 = this.G0;
            float f7 = (f3 * 12.0f) + this.c0.measureText(str4);
            float f8 = 16.5f * f3;
            float f9 = (fM - (f3 * 8.0f)) - f7;
            float fN2 = n(f5) - (f8 / 2.0f);
            Path path = this.L;
            path.reset();
            float f10 = 5.0f * f3;
            path.moveTo(f9 + f10, fN2);
            float f11 = f7 + f9;
            path.lineTo(f11, fN2);
            float f12 = f8 + fN2;
            path.lineTo(f11 - f10, f12);
            path.lineTo(f9, f12);
            path.close();
            paint.setColor(i3);
            canvas.drawPath(path, paint);
            OverlayTheme.d(canvas, this.c0, str4, (6.0f * f3) + f9, OverlayTheme.c(this.c0, true, (f3 * 2.0f) + fN2));
        }
        float f13 = f + 26.0f + 8.0f;
        g(canvas, 744.0f, f13, "remove", z);
        g(canvas, 1064.0f, f13, "add", z2);
        float f14 = f13 + 4.0f;
        float fTan = ((float) Math.tan(Math.toRadians(30.0d))) * 3.0f;
        float f15 = f14 + 12.0f;
        l(canvas, 802.0f, f15, 248.0f, fTan, ck0Var.U, null);
        float f16 = (((f4 - 1.0f) / 4.0f) * 248.0f) + 802.0f;
        l(canvas, f16, f15, 1050.0f - f16, fTan, ck0Var.c0, null);
        float f17 = ((f2 - 1.0f) / 4.0f) * 248.0f;
        if (f17 > 0.0f) {
            if (OverlayTheme.g()) {
                l(canvas, 802.0f, f15, f17, fTan, 0, this.n0);
            }
            float[] fArr2 = this.Q0;
            Paint[] paintArr = this.P0;
            if (fArr2[idx] != f17) {
                fArr2[idx] = f17;
                paintArr[idx].setShader(new LinearGradient(m(802.0f), 0.0f, m(f17 + 802.0f), 0.0f, ck0Var.p0, ck0Var.q, Shader.TileMode.CLAMP));
            }
            l(canvas, 802.0f, f15, f17, fTan, 0, paintArr[idx]);
        }
        float f18 = f14 + 15.0f;
        canvas.save();
        canvas.rotate(45.0f, m(f16), n(f18));
        paint.setColor(ck0Var.d0);
        canvas.drawRect(m(f16 - 9.5f), n(f18 - 9.5f), m(f16 + 9.5f), n(f18 + 9.5f), paint);
        paint.setColor(i);
        canvas.drawRect(m(f16 - 8.0f), n(f18 - 8.0f), m(f16 + 8.0f), n(f18 + 8.0f), paint);
        canvas.restore();
        Paint paint2 = this.K;
        paint2.setColor(i3);
        OverlayTheme.i(canvas, "lock", m(f16), n(f18), f3 * 10.0f, paint2);
        float f19 = 802.0f + f17;
        canvas.save();
        canvas.rotate(45.0f, m(f19), n(f18));
        if (OverlayTheme.g()) {
            canvas.drawRect(m(f19 - 9.0f), n(f18 - 9.0f), m(f19 + 9.0f), n(f18 + 9.0f), this.o0);
        }
        paint.setColor(i2);
        canvas.drawRect(m(f19 - 13.5f), n(f18 - 13.5f), m(f19 + 13.5f), n(f18 + 13.5f), paint);
        paint.setColor(i);
        canvas.drawRect(m(f19 - 12.0f), n(f18 - 12.0f), m(f19 + 12.0f), n(f18 + 12.0f), paint);
        paint.setColor(ck0Var.r);
        canvas.drawRect(m(f19 - 9.0f), n(f18 - 9.0f), m(f19 + 9.0f), n(f18 + 9.0f), paint);
        canvas.restore();
    }

    public final void g(Canvas canvas, float f, float f2, String str, boolean z) {
        OverlayTheme ck0Var = this.j;
        float f3 = ck0Var.c;
        float f4 = z ? 0.88f : 1.0f;
        canvas.save();
        float f5 = f + 22.0f;
        float f6 = 19.0f + f2;
        canvas.scale(f4, f4, m(f5), n(f6));
        int i = ck0Var.W;
        Paint paint = this.J;
        paint.setColor(i);
        Path path = this.L;
        OverlayTheme.h(path, m(f), n(f2), 44.0f * f3, 38.0f * f3);
        canvas.drawPath(path, paint);
        paint.setColor(ck0Var.z);
        OverlayTheme.h(path, m(f + 1.5f), n(f2 + 1.5f), 41.0f * f3, 35.0f * f3);
        canvas.drawPath(path, paint);
        int i2 = ck0Var.r;
        Paint paint2 = this.K;
        paint2.setColor(i2);
        OverlayTheme.i(canvas, str, m(f5), n(f6), f3 * 22.0f, paint2);
        canvas.restore();
    }

    public final void h(Canvas canvas, float[] fArr) {
        OverlayTheme ck0Var = this.j;
        float f = ck0Var.c;
        k(fArr);
        boolean zG = OverlayTheme.g();
        Path path = this.L;
        if (zG) {
            canvas.drawPath(path, this.k0);
        }
        int i = ck0Var.r;
        Paint paint = this.I;
        paint.setColor(i);
        paint.setStrokeWidth(f * 2.5f);
        canvas.drawPath(path, paint);
    }

    public final int i(float f, float f2) {
        OverlayPanelView dm0Var = this.i;
        if (f >= dm0Var.a(1206.0f) && f <= dm0Var.a(1252.0f) && f2 >= dm0Var.b(14.0f) && f2 <= dm0Var.b(54.0f)) {
            return 14;
        }
        if (j(f, f2, 52.0f, 62.0f, (this.N.measureText(this.s0) / this.j.c) + 24.0f, 20.0f)) {
            return 1;
        }
        boolean z = this.l;
        if (!z && j(f, f2, 390.0f, 160.0f, 380.0f, 104.0f)) {
            return 15;
        }
        if (!z) {
            return 0;
        }
        StaticLayout staticLayout = this.h0;
        float lineCount = (staticLayout == null ? 0.0f : staticLayout.getLineCount() * 13.0f * 1.45f) + 144.0f + 12.0f;
        if (j(f, f2, 52.0f, lineCount, 366.0f, 61.1f)) {
            return 2;
        }
        if (j(f, f2, 52.0f, lineCount + 73.1f, 366.0f, 61.1f)) {
            return 3;
        }
        if (this.n.a && j(f, f2, 452.0f, 182.0f, 256.0f, 32.0f)) {
            return 4;
        }
        if (j(f, f2, 459.0f, 251.75f, 110.0f, 44.0f)) {
            return 5;
        }
        if (j(f, f2, 581.0f, 251.75f, 120.0f, 44.0f)) {
            return 6;
        }
        if (j(f, f2, 744.0f, 104.0f, 44.0f, 38.0f)) {
            return 7;
        }
        if (j(f, f2, 1064.0f, 104.0f, 44.0f, 38.0f)) {
            return 8;
        }
        if (j(f, f2, 802.0f, 108.0f, 248.0f, 30.0f)) {
            return 9;
        }
        if (j(f, f2, 744.0f, 194.0f, 44.0f, 38.0f)) {
            return 10;
        }
        if (j(f, f2, 1064.0f, 194.0f, 44.0f, 38.0f)) {
            return 11;
        }
        if (j(f, f2, 802.0f, 198.0f, 248.0f, 30.0f)) {
            return 12;
        }
        return j(f, f2, 744.0f, 246.0f, 364.0f, 61.1f) ? 13 : 0;
    }

    public final boolean j(float f, float f2, float f3, float f4, float f5, float f6) {
        float f7 = f2 - (this.w * this.j.c);
        return f >= m(f3) && f <= m(f3 + f5) && f7 >= n(f4) && f7 <= n(f4 + f6);
    }

    public final void k(float[] fArr) {
        Path path = this.L;
        path.reset();
        path.moveTo(m(fArr[0]), n(fArr[1]));
        for (int i = 2; i < fArr.length; i += 2) {
            path.lineTo(m(fArr[i]), n(fArr[i + 1]));
        }
    }

    public final void l(Canvas canvas, float f, float f2, float f3, float f4, int i, Paint paint) {
        Path path = this.L;
        path.reset();
        path.moveTo(m(f + f4), n(f2));
        float f5 = f3 + f;
        path.lineTo(m(f5 + f4), n(f2));
        float f6 = f2 + 6.0f;
        path.lineTo(m(f5 - f4), n(f6));
        path.lineTo(m(f - f4), n(f6));
        path.close();
        if (paint != null) {
            canvas.drawPath(path, paint);
            return;
        }
        Paint paint2 = this.J;
        paint2.setColor(i);
        canvas.drawPath(path, paint2);
    }

    public final float m(float f) {
        return this.i.a(f + 60.0f);
    }

    public final float n(float f) {
        return this.i.b(f + 10.0f);
    }

    public final void o() {
        OverlayTheme ck0Var = this.j;
        float f = ck0Var.c;
        this.M = OverlayTheme.l(ck0Var.o, 14.0f, 0.26f, ck0Var.r, f);
        this.N = OverlayTheme.l(ck0Var.o, 11.0f, 0.22f, ck0Var.q, f);
        this.O = OverlayTheme.l(ck0Var.o, 11.0f, 0.3f, ck0Var.q, f);
        this.P = OverlayTheme.l(ck0Var.m, 20.0f, 0.02f, ck0Var.r, f);
        this.Q = OverlayTheme.l(ck0Var.l, 15.0f, 0.0f, ck0Var.r, f);
        this.R = OverlayTheme.l(ck0Var.j, 12.0f, 0.0f, ck0Var.Q, f);
        this.S = OverlayTheme.l(ck0Var.p, 10.0f, 0.16f, ck0Var.y, f);
        this.T = OverlayTheme.l(ck0Var.l, 12.0f, 0.08f, ck0Var.w, f);
        this.U = OverlayTheme.l(ck0Var.o, 11.0f, 0.16f, ck0Var.v, f);
        this.V = OverlayTheme.l(ck0Var.m, 14.0f, 0.2f, ck0Var.r, f);
        this.W = OverlayTheme.l(ck0Var.p, 12.0f, 0.0f, ck0Var.y, f);
        this.a0 = OverlayTheme.l(ck0Var.l, 15.0f, 0.03f, ck0Var.r, f);
        this.b0 = OverlayTheme.l(ck0Var.p, 26.0f, 0.0f, ck0Var.t, f);
        this.c0 = OverlayTheme.l(ck0Var.p, 10.0f, 0.16f, ck0Var.e0, f);
        this.d0 = OverlayTheme.l(ck0Var.p, 13.0f, 0.2f, ck0Var.F, f);
        this.e0 = OverlayTheme.l(ck0Var.j, 12.0f, 0.0f, ck0Var.v, f);
        this.f0 = OverlayTheme.l(ck0Var.p, 11.0f, 0.18f, ck0Var.y, f);
        TextPaint textPaint = new TextPaint(OverlayTheme.l(ck0Var.j, 13.0f, 0.0f, ck0Var.Q, f));
        this.g0 = textPaint;
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        float textSize = (this.g0.getTextSize() * 1.45f) - (fontMetrics.descent - fontMetrics.ascent);
        String str = this.v0;
        this.h0 = StaticLayout.Builder.obtain(str, 0, str.length(), this.g0, Math.round(366.0f * f))
                .setAlignment(Layout.Alignment.ALIGN_NORMAL)
                .setLineSpacing(textSize, 1.0f)
                .setIncludePad(false)
                .build();
        this.i0 = -1.0f;
        if (this.j0 == null) {
            int iRound = Math.round(244.0f * f);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeResource(getResources(), com.example.R.drawable.sensi_preview, options);
            int i = 1;
            while (true) {
                int i2 = i * 2;
                if (options.outWidth / i2 < iRound * 2) {
                    break;
                }
                i = i2;
            }
            BitmapFactory.Options options2 = new BitmapFactory.Options();
            options2.inSampleSize = i;
            this.j0 = BitmapFactory.decodeResource(getResources(), com.example.R.drawable.sensi_preview, options2);
        }
        int i3 = ck0Var.q;
        Paint paintF = OverlayTheme.f(i3, 4.0f * f);
        this.k0 = paintF;
        paintF.setStyle(Paint.Style.STROKE);
        this.k0.setStrokeJoin(Paint.Join.MITER);
        this.k0.setStrokeWidth(2.5f * f);
        this.l0 = OverlayTheme.f(ck0Var.X, 30.0f * f);
        float f2 = 10.0f * f;
        this.m0 = OverlayTheme.f(i3, f2);
        this.n0 = OverlayTheme.f(ck0Var.r0, f2);
        this.o0 = OverlayTheme.f(i3, f * 14.0f);
        this.q0 = OverlayTheme.l(ck0Var.m, 14.0f, 0.18f, ck0Var.y, f);
        float fM = m(452.0f);
        float fN = n(52.0f);
        float fM2 = m(708.0f);
        float fN2 = n(172.0f);
        RectF rectF = this.a1;
        rectF.set(fM, fN, fM2, fN2);
        this.b1.set(rectF.left - f, rectF.top - f, rectF.right + f, rectF.bottom + f);
        float fM3 = m(458.0f);
        float fN3 = n(58.0f);
        float fM4 = m(702.0f);
        float fN4 = n(166.0f);
        RectF rectF2 = this.c1;
        rectF2.set(fM3, fN3, fM4, fN4);
        Path path = this.Z0;
        path.reset();
        float f3 = f * 13.0f;
        path.addRoundRect(rectF2, f3, f3, Path.Direction.CW);
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        float fSin = (float) Math.sin(Math.toRadians(135.0d));
        float f4 = (float) (-Math.cos(Math.toRadians(135.0d)));
        float fAbs = Math.abs(fHeight * f4) + Math.abs(fWidth * fSin);
        Paint paint = new Paint(1);
        this.p0 = paint;
        float f5 = (fSin * fAbs) / 2.0f;
        float f6 = (f4 * fAbs) / 2.0f;
        paint.setShader(new LinearGradient(rectF.centerX() - f5, rectF.centerY() - f6, rectF.centerX() + f5, rectF.centerY() + f6, ck0Var.Y, ck0Var.Z, Shader.TileMode.CLAMP));
        float[] fArr = this.Q0;
        fArr[1] = -1.0f;
        fArr[0] = -1.0f;
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.M == null) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        Path path = this.L;
        OverlayTheme ck0Var = this.j;
        if (this.t > 0.0f) {
            Paint paint = this.H;
            if (this.i0 != 420.0f) {
                this.i0 = 420.0f;
                paint.setShader(new LinearGradient(0.0f, n(0.0f), 0.0f, n(420.0f), ck0Var.f0, n1, Shader.TileMode.CLAMP));
            }
            float f = this.s;
            if (f != 1.0f) {
                ColorMatrix colorMatrix = this.e1;
                colorMatrix.setScale(f, f, f, 1.0f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
            } else {
                paint.setColorFilter(null);
            }
            paint.setAlpha(Math.round(td1.e(this.t) * 255.0f));
            a(this.r);
            canvas.drawPath(path, paint);
            paint.setAlpha(255);
        }

        Paint paintStroke = this.I;
        Paint paintFill = this.J;
        float f2 = this.u;
        if (f2 > 0.0f) {
            float fScale = ck0Var.c;
            int iAccent = ck0Var.q;
            int iAlpha = Math.round(td1.e(f2) * 255.0f);
            int iSave = iAlpha < 255 ? canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), iAlpha) : canvas.save();
            a(1.0f);
            paintStroke.setColor(iAccent);
            paintStroke.setStrokeWidth(fScale * 1.5f);
            paintStroke.setMaskFilter(null);
            canvas.drawPath(path, paintStroke);
            h(canvas, new float[]{430.0f, 12.0f, 476.0f, 0.0f, 684.0f, 0.0f, 730.0f, 12.0f});
            h(canvas, new float[]{430.0f, 404.0f, 476.0f, 420.0f, 684.0f, 420.0f, 730.0f, 404.0f});
            paintStroke.setColor(ck0Var.n0);
            paintStroke.setStrokeWidth(fScale);
            k(new float[]{150.0f, 46.0f, 434.0f, 23.0f, 480.0f, 11.0f, 680.0f, 11.0f, 726.0f, 23.0f, 1010.0f, 46.0f});
            canvas.drawPath(path, paintStroke);
            k(new float[]{150.0f, 374.0f, 434.0f, 398.0f, 480.0f, 409.0f, 680.0f, 409.0f, 726.0f, 398.0f, 1010.0f, 374.0f});
            canvas.drawPath(path, paintStroke);
            paintStroke.setColor(ck0Var.j0);
            canvas.drawLine(m(440.0f), n(70.0f), m(440.0f), n(330.0f), paintStroke);
            canvas.drawLine(m(720.0f), n(70.0f), m(720.0f), n(330.0f), paintStroke);
            k(new float[]{0.0f, 180.0f, 8.0f, 188.0f, 8.0f, 216.0f, 0.0f, 224.0f});
            path.close();
            paintFill.setColor(iAccent);
            canvas.drawPath(path, paintFill);
            canvas.restoreToCount(iSave);
        }

        float f3 = this.v;
        if (f3 > 0.0f) {
            int iAlpha2 = Math.round(td1.e(f3) * 255.0f);
            boolean z = this.l;
            if (!z) {
                iAlpha2 = Math.round(iAlpha2 * 0.35f);
            }
            int iSave2 = iAlpha2 < 255 ? canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), iAlpha2) : canvas.save();
            canvas.translate(0.0f, this.w * ck0Var.c);

            float f4 = ck0Var.c;
            String strTitle = this.r0;
            float fTitleSpan = (f4 * 34.0f) + this.M.measureText(strTitle);
            float fTitleLeft = m(580.0f) - (fTitleSpan / 2.0f);
            float fTitleTop = n(20.0f);
            float fTitleMidY = (OverlayTheme.k(this.M, true) / 2.0f) + fTitleTop;
            float fDiamondHalf = 2.5f * f4;
            d(canvas, fTitleLeft + fDiamondHalf, fTitleMidY);
            OverlayTheme.d(canvas, this.M, strTitle, (f4 * 17.0f) + fTitleLeft, OverlayTheme.c(this.M, true, fTitleTop));
            d(canvas, (fTitleLeft + fTitleSpan) - fDiamondHalf, fTitleMidY);

            float fScale2 = ck0Var.c;
            int iAccent2 = ck0Var.q;
            int iWarn = ck0Var.F;
            int iTextDark = ck0Var.y;
            Paint paintIcon = this.K;
            paintIcon.setColor(iAccent2);
            OverlayTheme.i(canvas, "chevron_left", m(62.0f), n(72.0f), fScale2 * 20.0f, paintIcon);
            OverlayTheme.d(canvas, this.N, this.s0, m(76.0f), OverlayTheme.c(this.N, true, pj.d(this.N, true, 2.0f, n(72.0f))));
            paintFill.setColor(iAccent2);
            OverlayTheme.h(path, m(52.0f), n(94.0f), 44.0f * fScale2, 38.0f * fScale2);
            canvas.drawPath(path, paintFill);
            paintIcon.setColor(iTextDark);
            OverlayTheme.i(canvas, "swipe", m(74.0f), n(113.0f), 22.0f * fScale2, paintIcon);
            OverlayTheme.d(canvas, this.O, this.t0, m(110.0f), OverlayTheme.c(this.O, true, n(94.125f)));
            OverlayTheme.d(canvas, this.P, this.u0, m(110.0f), n(127.715f));

            if (this.h0 != null) {
                canvas.save();
                canvas.translate(m(52.0f), (0.9750006f * fScale2) + n(144.0f));
                this.h0.draw(canvas);
                canvas.restore();
            }
            float fDescHeight = this.h0 == null ? 0.0f : this.h0.getLineCount() * 13.0f * 1.45f;
            float fRowY = fDescHeight + 144.0f + 12.0f;
            r(canvas, 52.0f, 366.0f, fRowY, "public", this.w0, this.x0, this.x.b, this.y.b);
            r(canvas, 52.0f, 366.0f, fRowY + 61.1f + 12.0f, "speed", this.y0, this.z0, this.z.b, this.A.b);

            float fScale3 = ck0Var.c;
            int iWhite = ck0Var.r;
            float fCenterAlpha = td1.e(this.E.b);
            int iSave3 = fCenterAlpha < 1.0f
                    ? canvas.saveLayerAlpha(m(400.0f), n(10.0f), m(760.0f), n(230.0f), Math.round(fCenterAlpha * 255.0f))
                    : canvas.save();
            float fPreviewScale = ck0Var.c;
            int iZoneFill = ck0Var.T;
            RectF rectFOuter = this.a1;
            if (OverlayTheme.g()) {
                canvas.save();
                canvas.translate(0.0f, fPreviewScale * 10.0f);
                float fShadowRadius = fPreviewScale * 18.0f;
                canvas.drawRoundRect(rectFOuter, fShadowRadius, fShadowRadius, this.l0);
                canvas.restore();
            }
            paintFill.setColor(ck0Var.V);
            float fBorderRadius = 19.0f * fPreviewScale;
            canvas.drawRoundRect(this.b1, fBorderRadius, fBorderRadius, paintFill);
            float fOuterRadius = fPreviewScale * 18.0f;
            canvas.drawRoundRect(rectFOuter, fOuterRadius, fOuterRadius, this.p0);

            canvas.save();
            canvas.clipPath(this.Z0);
            paintFill.setColor(ck0Var.a0);
            RectF rectFInner = this.c1;
            canvas.drawRect(rectFInner, paintFill);
            if (this.j0 != null) {
                float fMax = Math.max(rectFInner.width() / this.j0.getWidth(), rectFInner.height() / this.j0.getHeight());
                float fHalfW = (this.j0.getWidth() * fMax) / 2.0f;
                float fHalfH = (this.j0.getHeight() * fMax) / 2.0f;
                RectF rectFBitmap = this.d1;
                rectFBitmap.set(rectFInner.centerX() - fHalfW, rectFInner.centerY() - fHalfH, rectFInner.centerX() + fHalfW, rectFInner.centerY() + fHalfH);
                canvas.drawBitmap(this.j0, (android.graphics.Rect) null, rectFBitmap, this.f1);
            }

            float fZoneLeft = ((rectFInner.width() * this.B.b) / 100.0f) + rectFInner.left;
            float fZoneWidth = (rectFInner.width() * this.C.b) / 100.0f;
            float fFocus = td1.e(this.D.b);
            float fBoxAlpha = 1.0f - fFocus;
            paintFill.setColor(OverlayTheme.a(iZoneFill, (Color.alpha(iZoneFill) / 255.0f) * fBoxAlpha));
            canvas.drawRect(fZoneLeft, rectFInner.top, fZoneLeft + fZoneWidth, rectFInner.bottom, paintFill);
            paintStroke.setColor(OverlayTheme.a(iAccent2, fBoxAlpha));
            paintStroke.setStrokeWidth(fPreviewScale * 1.5f);
            float fHalfStroke = fPreviewScale * 0.75f;
            canvas.drawRect(fZoneLeft + fHalfStroke, rectFInner.top + fHalfStroke, (fZoneLeft + fZoneWidth) - fHalfStroke, rectFInner.bottom - fHalfStroke, paintStroke);

            float fFireX = (rectFInner.width() * this.p[0]) + rectFInner.left;
            float fFireY = (rectFInner.height() * this.p[1]) + rectFInner.top;
            float fFireRadius = Math.max(fPreviewScale * 5.0f, rectFInner.height() * this.p[2]);
            if (fFocus > 0.0f) {
                paintFill.setColor(OverlayTheme.a(iZoneFill, (Color.alpha(iZoneFill) / 255.0f) * fFocus));
                canvas.drawCircle(fFireX, fFireY, fFireRadius, paintFill);
                paintStroke.setColor(OverlayTheme.a(iAccent2, fFocus));
                canvas.drawCircle(fFireX, fFireY, fFireRadius - fHalfStroke, paintStroke);
            }

            String[] strZones = this.O0;
            if (this.S0 == null || this.U0 != this.n.c) {
                this.U0 = this.n.c;
                Locale locale = Locale.US;
                this.S0 = String.format(locale, this.N0, strZones[this.n.c].toUpperCase(locale));
            }
            String strBadge = this.n.a ? this.S0 : this.A0;
            float fBadgeW = (fPreviewScale * 14.0f) + this.S.measureText(strBadge);
            float fBadgeH = 16.5f * fPreviewScale;
            paintFill.setColor(iAccent2);
            float fBadgeMargin = fPreviewScale * 8.0f;
            float fBadgeX = fZoneLeft + fBadgeMargin;
            float fBadgeY = rectFInner.top + fBadgeMargin;
            canvas.drawRect(fBadgeX, fBadgeY, fBadgeX + fBadgeW, fBadgeY + fBadgeH, paintFill);
            OverlayTheme.d(canvas, this.S, strBadge, (15.0f * fPreviewScale) + fZoneLeft, OverlayTheme.c(this.S, true, (fPreviewScale * 10.0f) + rectFInner.top));

            float fZoneHalfW = fZoneWidth / 2.0f;
            float fDotX = ((fFireX - (fZoneLeft + fZoneHalfW)) * fFocus) + fZoneLeft + fZoneHalfW;
            float fDotY = ((fFireY - rectFInner.centerY()) * fFocus) + rectFInner.centerY();
            float fPulseT = OverlayPanelView.d0.getInterpolation(((jUptimeMillis - this.q) % 1600L) / 1600.0f);
            float fPulseScale = (1.7f * fPulseT) + 0.5f;
            paintStroke.setColor(OverlayTheme.a(iWhite, 1.0f - fPulseT));
            paintStroke.setStrokeWidth(fPreviewScale * 2.0f * fPulseScale);
            canvas.drawCircle(fDotX, fDotY, 9.0f * fPreviewScale * fPulseScale, paintStroke);
            if (OverlayTheme.g()) {
                canvas.drawCircle(fDotX, fDotY, fPreviewScale * 4.0f, this.m0);
            }
            paintFill.setColor(iWhite);
            canvas.drawCircle(fDotX, fDotY, fPreviewScale * 4.0f, paintFill);

            float fCamX = (fPreviewScale * 13.0f) + rectFInner.left;
            float fCamY = rectFInner.centerY();
            paintFill.setColor(ck0Var.b0);
            canvas.drawCircle(fCamX, fCamY, 5.5f * fPreviewScale, paintFill);
            paintFill.setColor(Color.BLACK);
            canvas.drawCircle(fCamX, fCamY, fPreviewScale * 4.0f, paintFill);
            canvas.restore();

            FloatValueTween[] xkZones = this.G;
            float fTabW = (256.0f - ((xkZones.length - 1) * 6.0f)) / xkZones.length;
            for (int iTab = 0; iTab < xkZones.length; iTab++) {
                float fTabX = ((fTabW + 6.0f) * iTab) + 452.0f;
                float fTabAnim = td1.e(xkZones[iTab].b);
                path.reset();
                path.moveTo(m(fTabX + 10.0f), n(182.0f));
                path.lineTo(m(fTabX + fTabW), n(182.0f));
                path.lineTo(m((fTabX + fTabW) - 10.0f), n(214.0f));
                path.lineTo(m(fTabX), n(214.0f));
                path.close();
                paintFill.setColor(hd.n(fTabAnim, ck0Var.S, iAccent2));
                canvas.drawPath(path, paintFill);
                this.T.setColor(this.n.c == iTab ? iTextDark : ck0Var.w);
                String strZone = strZones[iTab];
                float fTabTextW = this.T.measureText(strZone);
                OverlayTheme.d(canvas, this.T, strZone, m((fTabW / 2.0f) + fTabX) - (fTabTextW / 2.0f), OverlayTheme.c(this.T, false, pj.d(this.T, false, 2.0f, n(198.0f))));
            }
            canvas.restoreToCount(iSave3);

            int iZoneIdx = this.n.c;
            float fCurY = this.n.e[iZoneIdx];
            float fCurX = this.n.d[iZoneIdx];
            if (this.R0 == null || this.T0 != iZoneIdx || this.V0 != fCurY || this.W0 != fCurX) {
                this.T0 = iZoneIdx;
                this.V0 = fCurY;
                this.W0 = fCurX;
                Locale locale = Locale.US;
                this.R0 = String.format(locale, this.M0, strZones[iZoneIdx].toUpperCase(locale), String.format(locale, "%.2f", Float.valueOf(fCurY)), String.format(locale, "%.2f", Float.valueOf(fCurX)));
            }
            OverlayTheme.d(canvas, this.U, this.R0, m(580.0f) - (this.U.measureText(this.R0) / 2.0f), OverlayTheme.c(this.U, true, n(226.0f)));

            int iPressed = this.g1;
            float fCancelScale = iPressed == 5 ? 0.96f : 1.0f;
            float fSaveScale = iPressed == 6 ? 0.96f : 1.0f;

            canvas.save();
            canvas.scale(fCancelScale, fCancelScale, m(514.0f), n(273.75f));
            b(canvas, 459.0f, 251.75f, 110.0f, 44.0f, 12.0f, iAccent2);
            c(460.5f, 253.25f, 107.0f, 41.0f, 11.0f);
            paintFill.setColor(ck0Var.z);
            canvas.drawPath(path, paintFill);
            this.V.setColor(iWhite);
            float fCancelW = this.V.measureText(this.B0);
            OverlayTheme.d(canvas, this.V, this.B0, m(514.0f) - (fCancelW / 2.0f), OverlayTheme.c(this.V, false, pj.d(this.V, false, 2.0f, n(273.75f))));
            canvas.restore();

            canvas.save();
            canvas.scale(fSaveScale, fSaveScale, m(641.0f), n(273.75f));
            b(canvas, 581.0f, 251.75f, 120.0f, 44.0f, 12.0f, hd.n(td1.e(this.F.b), iAccent2, iWhite));
            String strSave = this.o ? this.D0 : this.C0;
            float fSaveTotalW = this.q0.measureText(strSave);
            if (!this.o) {
                fSaveTotalW += (fScale3 * 20.0f) + (fScale3 * 8.0f);
            }
            float fSaveX = m(641.0f) - (fSaveTotalW / 2.0f);
            if (!this.o) {
                paintIcon.setColor(iTextDark);
                OverlayTheme.i(canvas, "save", (fScale3 * 10.0f) + fSaveX, n(273.75f), fScale3 * 20.0f, paintIcon);
                fSaveX += 28.0f * fScale3;
            }
            OverlayTheme.d(canvas, this.q0, strSave, fSaveX, OverlayTheme.c(this.q0, false, pj.d(this.q0, false, 2.0f, n(273.75f))));
            canvas.restore();

            f(70.0f, this.n.e[this.n.c], canvas, "Y", this.E0, this.g1 == 7, this.g1 == 8);
            f(160.0f, this.n.d[this.n.c], canvas, "X", this.F0, this.g1 == 10, this.g1 == 11);

            float fFireBtnScale = this.g1 == 13 ? 0.98f : 1.0f;
            canvas.save();
            canvas.scale(fFireBtnScale, fFireBtnScale, m(926.0f), n(276.5f));
            r(canvas, 744.0f, 364.0f, 246.0f, "ads_click", this.H0, this.I0, -1.0f, 0.0f);
            canvas.restore();

            float fCloseScale = ck0Var.c;
            float fCloseX = this.i.a(1229.0f);
            float fCloseY = this.i.b(34.0f);
            float fHexW = 46.0f * fCloseScale;
            float fHexH = 40.0f * fCloseScale;
            float fHexInset = fCloseScale * 1.5f;
            canvas.save();
            canvas.rotate(this.g1 == 14 ? 90.0f : 0.0f, fCloseX, fCloseY);
            paintFill.setColor(iWarn);
            float fHexL = fCloseX - (fHexW / 2.0f);
            float fHexT = fCloseY - (fHexH / 2.0f);
            OverlayTheme.h(path, fHexL, fHexT, fHexW, fHexH);
            canvas.drawPath(path, paintFill);
            paintFill.setColor(ck0Var.H);
            float fHexInset2 = fHexInset * 2.0f;
            OverlayTheme.h(path, fHexL + fHexInset, fHexT + fHexInset, fHexW - fHexInset2, fHexH - fHexInset2);
            canvas.drawPath(path, paintFill);
            paintIcon.setColor(iWarn);
            OverlayTheme.j(canvas, "close", fCloseX, fCloseY, fCloseScale * 20.0f, paintIcon, 20.0f);
            canvas.restore();

            canvas.restoreToCount(iSave2);

            if (!z && this.v > 0.0f) {
                float fWarnScale = ck0Var.c;
                b(canvas, 390.0f, 160.0f, 380.0f, 104.0f, 14.0f, ck0Var.z);
                paintStroke.setColor(iWarn);
                paintStroke.setStrokeWidth(fWarnScale * 1.5f);
                paintStroke.setMaskFilter(null);
                c(390.75f, 160.75f, 378.5f, 102.5f, 13.25f);
                canvas.drawPath(path, paintStroke);
                paintIcon.setColor(iWarn);
                OverlayTheme.i(canvas, "warning", m(418.0f), n(180.0f), fWarnScale * 20.0f, paintIcon);
                OverlayTheme.d(canvas, this.d0, this.J0, m(436.0f), OverlayTheme.c(this.d0, true, n(172.0f)));
                OverlayTheme.d(canvas, this.e0, this.K0, m(436.0f), OverlayTheme.c(this.e0, false, n(191.25f)));
                float fBtnW = (24.0f * fWarnScale) + this.f0.measureText(this.L0);
                float fBtnH = 26.0f * fWarnScale;
                float fBtnL = m(756.0f) - fBtnW;
                float fBtnT = n(250.0f) - fBtnH;
                paintFill.setColor(iWarn);
                RectF rectFBtn = new RectF(fBtnL, fBtnT, fBtnW + fBtnL, fBtnT + fBtnH);
                float fBtnR = fWarnScale * 6.0f;
                canvas.drawRoundRect(rectFBtn, fBtnR, fBtnR, paintFill);
                OverlayTheme.d(canvas, this.f0, this.L0, (fWarnScale * 12.0f) + fBtnL, pj.c(this.f0, 0.79f, pj.d(this.f0, true, 2.0f, (fBtnH / 2.0f) + fBtnT)));
            }
        }
        postInvalidateDelayed(33L - (SystemClock.uptimeMillis() % 33L));
    }

    public final void p(float f, boolean z) {
        float fMax = Math.max(1.0f, Math.min(this.h, Math.round(f * 100.0f) / 100.0f));
        TouchSensitivityState jl0Var = this.n;
        if (z) {
            jl0Var.e[jl0Var.c] = fMax;
        } else {
            jl0Var.d[jl0Var.c] = fMax;
        }
        invalidate();
    }

    public final void q(int i) {
        TouchSensitivityState jl0Var = this.n;
        if (i == jl0Var.c) {
            return;
        }
        jl0Var.c = i;
        float f = q1[i];
        FloatValueTween xkVar = this.B;
        PathInterpolator pathInterpolator = p1;
        xkVar.c(f, 400L, pathInterpolator);
        this.C.c(r1[i], 400L, pathInterpolator);
        this.D.c(i == 3 ? 1.0f : 0.0f, 300L, AnimInterpolators.h);
        int i2 = 0;
        while (true) {
            FloatValueTween[] xkVarArr = this.G;
            if (i2 >= xkVarArr.length) {
                return;
            }
            xkVarArr[i2].c(i2 == i ? 1.0f : 0.0f, 200L, AnimInterpolators.h);
            i2++;
        }
    }

    public final void r(Canvas canvas, float f, float f2, float f3, String str, String str2, String str3, float f4, float f5) {
        OverlayTheme ck0Var = this.j;
        float f6 = ck0Var.c;
        b(canvas, f, f3, f2, 61.1f, 12.0f, ck0Var.R);
        int i = ck0Var.q;
        Paint paint = this.K;
        paint.setColor(i);
        float f7 = f3 + 30.55f;
        float f8 = f6 * 22.0f;
        OverlayTheme.i(canvas, str, m(f + 29.0f), n(f7), f8, paint);
        float f9 = f + 54.0f;
        float f10 = f3 + 12.0f;
        OverlayTheme.d(canvas, this.Q, str2, m(f9), OverlayTheme.c(this.Q, false, n(f10)));
        OverlayTheme.d(canvas, this.R, str3, m(f9), OverlayTheme.c(this.R, false, n(f10 + 19.5f + 2.0f)));
        if (f4 < 0.0f) {
            paint.setColor(i);
            OverlayTheme.i(canvas, "chevron_right", m(((f + f2) - 18.0f) - 11.0f), n(f7), f8, paint);
            return;
        }
        float f11 = ((f + f2) - 18.0f) - 58.0f;
        float f12 = f3 + 17.55f;
        Path path = this.L;
        path.reset();
        float f13 = 9.0f + f11;
        path.moveTo(m(f13), n(f12));
        path.lineTo(m(58.0f + f11), n(f12));
        float f14 = 26.0f + f12;
        path.lineTo(m(49.0f + f11), n(f14));
        path.lineTo(m(f11), n(f14));
        path.close();
        int iN = hd.n(td1.e(f5), ck0Var.U, i);
        Paint paint2 = this.J;
        paint2.setColor(iN);
        canvas.drawPath(path, paint2);
        float f15 = (25.0f * f4) + f13 + 8.0f;
        float f16 = f12 + 5.0f + 8.0f;
        canvas.save();
        canvas.rotate(45.0f, m(f15), n(f16));
        paint2.setColor(hd.n(td1.e(f5), ck0Var.v, ck0Var.y));
        canvas.drawRect(m(f15 - 8.0f), n(f16 - 8.0f), m(f15 + 8.0f), n(f16 + 8.0f), paint2);
        canvas.restore();
    }

    public final int s(float f) {
        FloatValueTween[] xkVarArr = this.G;
        float length = (256.0f - ((xkVarArr.length - 1) * 6.0f)) / xkVarArr.length;
        for (int i = 0; i < xkVarArr.length; i++) {
            float f2 = ((length + 6.0f) * i) + 452.0f;
            if (f >= m(f2) && f <= m(f2 + length + 6.0f)) {
                return i;
            }
        }
        return -1;
    }

    public final FloatValueTween t(float f) {
        return new FloatValueTween(f, new i1(14, this));
    }
}
