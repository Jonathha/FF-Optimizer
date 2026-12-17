package com.example.ui.zayon;

import com.example.R;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Typeface;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/e40.smali */
public final class e40 extends View {
    public static final PathInterpolator k0 = new PathInterpolator(0.2f, 0.0f, 0.0f, 1.0f);
    public final Paint A;
    public final Paint B;
    public final Paint C;
    public final Paint D;
    public final Paint E;
    public final Paint F;
    public final Paint G;
    public final Paint H;
    public final int I;
    public final int J;
    public final int K;
    public final int L;
    public final int M;
    public final int N;
    public final int O;
    public final int P;
    public final int Q;
    public final int R;
    public final int S;
    public final int T;
    public final int U;
    public final String V;
    public final String W;
    public final String a0;
    public final String b0;
    public final String c0;
    public final String d0;
    public final String e0;
    public final String f0;
    public final String g0;
    public final nk0 h;
    public final String h0;
    public final boolean i;
    public int i0;
    public final HeatMonitorConfig j;
    public int j0;
    public final float k;
    public final float l;
    public final float m;
    public final float n;
    public final ArrayList o;
    public float p;
    public float q;
    public ValueAnimator r;
    public boolean s;
    public final Paint t;
    public final Paint u;
    public final Paint v;
    public final Paint w;
    public final Path x;
    public final Paint y;
    public final Paint z;

    /* JADX WARN: Illegal instructions before constructor call */
    public e40(OverlayTheme ck0Var, HeatMonitorConfig gl0Var, float f, boolean z, nk0 nk0Var) {
        super(ck0Var.a);
        Typeface typeface = ck0Var.j;
        Typeface typeface2 = ck0Var.p;
        ArrayList arrayList = new ArrayList();
        this.o = arrayList;
        this.t = new Paint(1);
        Paint paint = new Paint(1);
        this.u = paint;
        this.v = new Paint(1);
        this.w = new Paint(1);
        this.x = new Path();
        this.i0 = 0;
        this.h = nk0Var;
        this.i = z;
        HeatMonitorConfig gl0VarA = gl0Var.a();
        this.j = gl0VarA;
        this.p = f;
        this.q = gl0VarA.d ? 1.0f : 0.0f;
        float f2 = ck0Var.b;
        this.k = f2;
        this.l = ck0Var.f / f2;
        this.m = ck0Var.g / f2;
        paint.setStyle(Paint.Style.STROKE);
        int iC = c(com.example.R.color.zy_accent);
        this.I = iC;
        int iC2 = c(com.example.R.color.zy_text_hi);
        this.J = iC2;
        int iC3 = c(com.example.R.color.zy_mc_dim);
        this.K = iC3;
        this.L = c(com.example.R.color.zy_mc_fill);
        this.M = c(com.example.R.color.zy_on_accent);
        this.N = c(com.example.R.color.zy_ov_hex);
        this.O = c(com.example.R.color.zy_accent_16);
        this.P = c(com.example.R.color.zy_accent_45);
        int iC4 = c(com.example.R.color.zy_heat_warm);
        this.Q = iC4;
        this.R = c(com.example.R.color.zy_mc_danger);
        this.S = c(com.example.R.color.zy_mc_scrim);
        this.T = c(com.example.R.color.zy_heat_toggle_off);
        this.U = ck0Var.F;
        this.y = OverlayTheme.l(typeface2, 12.0f, 0.2f, iC2, 1.0f);
        this.z = OverlayTheme.l(typeface2, 34.0f, 0.02f, iC, 1.0f);
        this.A = OverlayTheme.l(typeface2, 13.0f, 0.0f, iC, 1.0f);
        this.B = OverlayTheme.l(typeface2, 9.5f, 0.18f, iC, 1.0f);
        this.C = OverlayTheme.l(typeface, 9.5f, 0.0f, iC3, 1.0f);
        this.D = OverlayTheme.l(typeface, 11.0f, 0.0f, iC2, 1.0f);
        this.E = OverlayTheme.l(typeface2, 12.0f, 0.0f, iC4, 1.0f);
        this.F = OverlayTheme.l(ck0Var.k, 11.0f, 0.0f, iC2, 1.0f);
        this.G = OverlayTheme.l(typeface, 9.0f, 0.0f, iC3, 1.0f);
        this.H = OverlayTheme.l(typeface, 9.5f, 0.0f, iC3, 1.0f);
        this.V = g(com.example.R.string.fx_heat_header);
        this.W = g(com.example.R.string.fx_heat_warm_limit);
        this.a0 = g(com.example.R.string.fx_heat_hot_limit);
        this.b0 = g(com.example.R.string.fx_heat_ram_title);
        this.c0 = g(com.example.R.string.fx_heat_ram_sub);
        this.d0 = g(com.example.R.string.fx_heat_ram_need);
        this.e0 = g(com.example.R.string.fx_heat_now);
        this.f0 = g(com.example.R.string.fx_heat_status_normal);
        this.g0 = g(com.example.R.string.fx_heat_status_warm);
        this.h0 = g(com.example.R.string.fx_heat_status_hot);
        String strG = g(com.example.R.string.fx_heat_explain);
        StringBuilder sb = new StringBuilder();
        for (String str : strG.split(" ")) {
            String str2 = sb.length() == 0 ? str : ((Object) sb) + " " + str;
            if (sb.length() <= 0 || this.H.measureText(str2) <= 268.0f) {
                sb.setLength(0);
                sb.append(str2);
            } else {
                arrayList.add(sb.toString());
                sb.setLength(0);
                sb.append(str);
            }
        }
        if (sb.length() > 0) {
            arrayList.add(sb.toString());
        }
        this.n = Math.max(306.0f, (this.o.size() * 9.5f * 1.4f) + 268.0f + 14.0f);
    }

    public static boolean f(float f, float f2, float f3, float f4, float f5, float f6) {
        return f >= f3 && f <= f3 + f5 && f2 >= f4 && f2 <= f4 + f6;
    }

    public final Path a(float f, float f2, float f3, float f4, float f5) {
        Path path = this.x;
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

    public final void b() {
        HeatMonitorConfig gl0VarA = this.j.a();
        nk0 nk0Var = this.h;
        nk0Var.getClass();
        gl0VarA.c = true;
        OverlayPanelController dl0Var = nk0Var.a;
        dl0Var.k.Y(gl0VarA);
        HeatMonitor d40Var = dl0Var.w0;
        boolean z = d40Var.e.c;
        HeatMonitorConfig gl0VarA2 = gl0VarA.a();
        d40Var.e = gl0VarA2;
        if (!z && gl0VarA2.c) {
            d40Var.k = 0;
        }
        d40Var.c();
    }

    public final int c(int i) {
        return HueShiftContextWrapper.a(getContext(), i);
    }

    public final void d(Canvas canvas, float f, float f2, String str, boolean z) {
        float f3 = 13.0f + f;
        int iSave = canvas.save();
        if (z) {
            canvas.scale(0.96f, 0.96f, f3, f2);
        }
        float f4 = f2 - 12.0f;
        Path path = this.x;
        path.reset();
        float f5 = 6.5f + f;
        path.moveTo(f5, f4);
        float f6 = 19.5f + f;
        path.lineTo(f6, f4);
        float f7 = 12.0f + f4;
        path.lineTo(26.0f + f, f7);
        float f8 = f4 + 24.0f;
        path.lineTo(f6, f8);
        path.lineTo(f5, f8);
        path.lineTo(f, f7);
        path.close();
        int i = this.L;
        Paint paint = this.t;
        paint.setColor(i);
        canvas.drawPath(path, paint);
        Paint paint2 = this.v;
        paint2.setColor(this.J);
        OverlayTheme.i(canvas, str, f3, f2, 16.0f, paint2);
        canvas.restoreToCount(iSave);
    }

    public final int e(float f, float f2) {
        float f3 = (this.l - 300.0f) / 2.0f;
        float fMax = Math.max(4.0f, (this.m - this.n) / 2.0f);
        float f4 = f3 + 16.0f;
        if (!f(f, f2, f3, fMax, 300.0f, this.n)) {
            return 6;
        }
        float f5 = 268.0f + f4;
        if (f(f, f2, (f5 - 24.0f) - 6.0f, (fMax + 14.0f) - 6.0f, 36.0f, 36.0f)) {
            return 1;
        }
        for (int i = 0; i < 2; i++) {
            float f6 = (i * 50.0f) + 122.0f + fMax + 28.0f;
            this.j0 = i;
            float f7 = f6 - 16.0f;
            if (f(f, f2, f4 - 4.0f, f7, 34.0f, 32.0f)) {
                return 2;
            }
            if (f(f, f2, f5 - 30.0f, f7, 34.0f, 32.0f)) {
                return 3;
            }
            if (f(f, f2, f4 + 32.0f, f6 - 14.0f, 204.0f, 28.0f)) {
                return 4;
            }
        }
        return f(f, f2, f4, fMax + 222.0f, 268.0f, 36.0f) ? 5 : 0;
    }

    public final String g(int i) {
        return getContext().getString(i);
    }

    public final void h(int i, float f) {
        int i2 = i == 0 ? 36 : 40;
        int iRound = Math.round((Math.max(0.0f, Math.min(1.0f, (f - ((((this.l - 300.0f) / 2.0f) + 16.0f) + 32.0f)) / 204.0f)) * ((i == 0 ? 46 : 50) - i2)) + i2);
        HeatMonitorConfig gl0Var = this.j;
        if (i == 0) {
            gl0Var.getClass();
            int iMax = Math.max(36, Math.min(46, iRound));
            gl0Var.a = iMax;
            int i3 = iMax + 2;
            if (gl0Var.b < i3) {
                gl0Var.b = i3;
            }
        } else {
            gl0Var.b(iRound);
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        String str;
        float f;
        int iSaveLayerAlpha;
        int i2;
        String str2;
        canvas.save();
        float f2 = this.k;
        canvas.scale(f2, f2);
        int i3 = this.S;
        Paint paint = this.t;
        paint.setColor(i3);
        canvas.drawRect(0.0f, 0.0f, this.l, this.m, paint);
        float f3 = (this.l - 300.0f) / 2.0f;
        float f4 = this.m;
        float f5 = this.n;
        float fMax = Math.max(4.0f, (f4 - f5) / 2.0f);
        float f6 = f3 + 16.0f;
        paint.setColor(OverlayTheme.a(this.N, 0.94f));
        canvas.drawPath(a(f3, fMax, 300.0f, this.n, 14.0f), paint);
        int i4 = this.P;
        Paint paint2 = this.u;
        paint2.setColor(i4);
        paint2.setStrokeWidth(1.0f);
        canvas.drawPath(a(f3 + 0.5f, fMax + 0.5f, 299.0f, f5 - 1.0f, 14.0f), paint2);
        float f7 = fMax + 14.0f + 12.0f;
        float f8 = f6 + 10.0f;
        Paint paint3 = this.v;
        int i5 = this.I;
        paint3.setColor(i5);
        OverlayTheme.i(canvas, "device_thermostat", f8, f7, 20.0f, paint3);
        Paint paint4 = this.y;
        OverlayTheme.d(canvas, paint4, this.V, f6 + 28.0f, OverlayTheme.c(paint4, true, pj.d(paint4, true, 2.0f, f7)));
        float f9 = f6 + 268.0f;
        float f10 = f9 - 24.0f;
        boolean z = this.i0 == 1;
        float f11 = f10 + 12.0f;
        int iSave = canvas.save();
        if (z) {
            canvas.scale(0.96f, 0.96f, f11, f7);
        }
        int i6 = this.L;
        paint.setColor(i6);
        canvas.drawPath(a(f10, f7 - 12.0f, 24.0f, 24.0f, 5.0f), paint);
        int i7 = this.J;
        paint3.setColor(i7);
        OverlayTheme.i(canvas, "close", f11, f7, 16.0f, paint3);
        canvas.restoreToCount(iSave);
        float f12 = fMax + 48.0f;
        float f13 = this.p;
        HeatMonitorConfig gl0Var = this.j;
        float f14 = gl0Var.b;
        int i8 = this.R;
        int i9 = this.Q;
        if (f13 >= f14) {
            i = i8;
        } else {
            i = f13 >= ((float) gl0Var.a) ? i9 : i5;
        }
        String str3 = String.format(Locale.US, "%.1f", Float.valueOf(f13));
        Paint paint5 = this.z;
        paint5.setColor(i);
        Paint paint6 = this.A;
        paint6.setColor(i);
        OverlayTheme.d(canvas, paint5, str3, f6, OverlayTheme.c(paint5, true, f12 - 4.25f));
        float fMeasureText = paint5.measureText(str3) + f6;
        OverlayTheme.d(canvas, paint6, "°C", fMeasureText, OverlayTheme.c(paint6, true, (f12 + 3.0f) - 1.625f));
        float fMeasureText2 = paint6.measureText("°C") + fMeasureText + 10.0f;
        float f15 = this.p;
        if (f15 >= gl0Var.b) {
            str = this.h0;
        } else {
            str = f15 >= ((float) gl0Var.a) ? this.g0 : this.f0;
        }
        Paint paint7 = this.B;
        float fMeasureText3 = paint7.measureText(str) + 16.0f;
        float f16 = f12 + 34.0f;
        float f17 = (f16 - 2.0f) - 9.5f;
        float f18 = (f17 - 4.0f) - 18.0f;
        String str4 = str;
        paint.setColor(OverlayTheme.a(i, i == i5 ? 0.14f : 0.16f));
        String str5 = "°C";
        canvas.drawPath(a(fMeasureText2, f18, fMeasureText3, 18.0f, 4.0f), paint);
        paint7.setColor(i);
        OverlayTheme.d(canvas, paint7, str4, fMeasureText2 + 8.0f, OverlayTheme.c(paint7, true, pj.d(paint7, true, 2.0f, f18 + 9.0f)));
        String str6 = this.e0;
        Paint paint8 = this.C;
        OverlayTheme.d(canvas, paint8, str6, fMeasureText2, OverlayTheme.c(paint8, false, f17));
        float f19 = f16 + 8.0f + 4.0f;
        Path path = this.x;
        path.reset();
        path.moveTo(f6 + 3.0f, f19);
        path.lineTo(f9, f19);
        float f20 = f19 + 6.0f;
        path.lineTo(f9 - 3.0f, f20);
        path.lineTo(f6, f20);
        path.close();
        int iSave2 = canvas.save();
        canvas.clipPath(path);
        float fMax2 = Math.max(0.0f, Math.min(1.0f, (gl0Var.a - 30.0f) / 20.0f)) * 268.0f;
        float fMax3 = Math.max(0.0f, Math.min(1.0f, (gl0Var.b - 30.0f) / 20.0f)) * 268.0f;
        paint.setColor(OverlayTheme.a(i5, 0.5f));
        float f21 = fMax2 + f6;
        e40 e40Var = this;
        canvas.drawRect(f6, f19, f21, f20, paint);
        paint.setColor(OverlayTheme.a(i9, 0.6f));
        float f22 = f6 + fMax3;
        canvas.drawRect(f21, f19, f22, f20, paint);
        paint.setColor(OverlayTheme.a(i8, 0.65f));
        canvas.drawRect(f22, f19, f9, f20, paint);
        canvas.restoreToCount(iSave2);
        float fMax4 = (Math.max(0.0f, Math.min(1.0f, (e40Var.p - 30.0f) / 20.0f)) * 268.0f) + f6;
        float f23 = f19 + 3.0f;
        int iSave3 = canvas.save();
        canvas.rotate(45.0f, fMax4, f23);
        paint.setColor(i7);
        canvas.drawRect(fMax4 - 5.0f, f23 - 5.0f, fMax4 + 5.0f, f23 + 5.0f, paint);
        int i10 = e40Var.M;
        paint2.setColor(i10);
        paint2.setStrokeWidth(2.0f);
        Paint paint9 = paint;
        Paint paint10 = paint2;
        Canvas canvas2 = canvas;
        canvas2.drawRect(fMax4 - 4.0f, f23 - 4.0f, fMax4 + 4.0f, f23 + 4.0f, paint10);
        canvas2.restoreToCount(iSave3);
        int i11 = 0;
        while (i11 < 2) {
            float f24 = (i11 * 50.0f) + fMax + 122.0f;
            int i12 = i11 == 0 ? gl0Var.a : gl0Var.b;
            int i13 = i11 == 0 ? 36 : 40;
            int i14 = i11 == 0 ? 46 : 50;
            if (i11 != 0) {
                i2 = i8;
            }
            if (i11 == 0) {
                i2 = i9;
                str2 = e40Var.W;
            } else {
                i2 = i9;
                str2 = e40Var.a0;
            }
            float f25 = f24 - 1.0f;
            Paint paint11 = e40Var.D;
            Paint paint12 = paint10;
            OverlayTheme.d(canvas2, paint11, str2, f6, OverlayTheme.c(paint11, false, f25));
            StringBuilder sb = new StringBuilder();
            sb.append(i12);
            String str7 = str5;
            sb.append(str7);
            String string = sb.toString();
            Paint paint13 = e40Var.E;
            paint13.setColor(i2);
            int i15 = i12;
            HeatMonitorConfig gl0Var2 = gl0Var;
            OverlayTheme.d(canvas2, paint13, string, f9 - paint13.measureText(string), OverlayTheme.c(paint13, true, f24 - 2.0f));
            float f26 = f24 + 28.0f;
            int i16 = i2;
            Canvas canvas3 = canvas2;
            e40 e40Var2 = e40Var;
            float f27 = f6;
            e40Var2.d(canvas3, f27, f26, "remove", e40Var.i0 == 2 && e40Var.j0 == i11);
            float f28 = f27 + 32.0f;
            float fMax5 = Math.max(0.0f, Math.min(1.0f, (i15 - i13) / (i14 - i13)));
            float f29 = f26 - 3.0f;
            path.reset();
            path.moveTo(f28 + 3.0f, f29);
            float f30 = f28 + 204.0f;
            path.lineTo(f30, f29);
            float f31 = f29 + 6.0f;
            path.lineTo(f30 - 3.0f, f31);
            path.lineTo(f28, f31);
            path.close();
            int i17 = e40Var2.O;
            Paint paint14 = paint9;
            paint14.setColor(i17);
            canvas3.drawPath(path, paint14);
            canvas3.save();
            canvas3.clipPath(path);
            paint14.setColor(i16);
            float f32 = (204.0f * fMax5) + f28;
            Path path2 = path;
            canvas3.drawRect(f28, f29, f32, f31, paint14);
            canvas3.restore();
            canvas3.save();
            canvas3.rotate(45.0f, f32, f26);
            Paint paint15 = this.w;
            paint15.setColor(i16);
            paint15.setShadowLayer(5.0f, 0.0f, 0.0f, OverlayTheme.a(i16, 0.5f));
            canvas3.drawRect(f32 - 5.5f, f26 - 5.5f, f32 + 5.5f, f26 + 5.5f, paint15);
            paint15.clearShadowLayer();
            paint12.setColor(i10);
            paint12.setStrokeWidth(2.0f);
            canvas.drawRect(f32 - 4.5f, f26 - 4.5f, f32 + 4.5f, f26 + 4.5f, paint12);
            canvas.restore();
            d(canvas, f9 - 26.0f, f26, "add", this.i0 == 3 && this.j0 == i11);
            i11++;
            paint9 = paint14;
            str5 = str7;
            f6 = f27;
            paint10 = paint12;
            e40Var = this;
            canvas2 = canvas;
            path = path2;
            gl0Var = gl0Var2;
        }
        Canvas canvas4 = canvas2;
        e40 e40Var3 = e40Var;
        float f33 = f6;
        Paint paint16 = paint9;
        float f34 = fMax + 222.0f;
        boolean z2 = e40Var3.i0 == 5;
        float f35 = f33 + 134.0f;
        float f36 = f34 + 18.0f;
        int iSave4 = canvas4.save();
        if (z2) {
            canvas4.scale(0.96f, 0.96f, f35, f36);
        }
        paint16.setColor(i6);
        canvas4.drawPath(e40Var3.a(f33, f34, 268.0f, 36.0f, 6.0f), paint16);
        boolean z3 = e40Var3.i;
        if (z3) {
            iSaveLayerAlpha = -1;
            f = f9;
        } else {
            f = f9;
            iSaveLayerAlpha = canvas4.saveLayerAlpha(f33, f34, f, f34 + 36.0f, 89);
        }
        Paint paint17 = e40Var3.F;
        OverlayTheme.d(canvas4, paint17, e40Var3.b0, f8, OverlayTheme.c(paint17, false, f34 + 6.0f));
        Paint paint18 = e40Var3.G;
        if (z3) {
            OverlayTheme.d(canvas4, paint18, e40Var3.c0, f8, OverlayTheme.c(paint18, false, f34 + 22.0f));
        }
        float f37 = (f - 10.0f) - 36.0f;
        float f38 = f34 + 8.0f;
        paint16.setColor(hd.n(e40Var3.q, e40Var3.T, i5));
        int i18 = iSaveLayerAlpha;
        canvas4.drawPath(e40Var3.a(f37, f38, 36.0f, 20.0f, 5.0f), paint16);
        float f39 = e40Var3.q;
        int i19 = e40Var3.K;
        paint16.setColor(hd.n(f39, i19, i10));
        canvas4.drawPath(e40Var3.a(f37 + 3.0f + (e40Var3.q * 16.0f), f38 + 3.0f, 14.0f, 14.0f, 3.0f), paint16);
        if (i18 >= 0) {
            canvas4.restoreToCount(i18);
            paint18.setColor(e40Var3.U);
            OverlayTheme.d(canvas4, paint18, e40Var3.d0, f8, OverlayTheme.c(paint18, false, f34 + 22.0f));
            paint18.setColor(i19);
        }
        canvas4.restoreToCount(iSave4);
        int i20 = 0;
        while (true) {
            ArrayList arrayList = e40Var3.o;
            if (i20 >= arrayList.size()) {
                canvas4.restore();
                return;
            }
            String str8 = (String) arrayList.get(i20);
            float f40 = (i20 * 9.5f * 1.4f) + fMax + 268.0f;
            Paint paint19 = e40Var3.H;
            OverlayTheme.d(canvas4, paint19, str8, f33, OverlayTheme.c(paint19, false, f40));
            i20++;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.s) {
            float x = motionEvent.getX();
            float f = this.k;
            float f2 = x / f;
            float y = motionEvent.getY() / f;
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                int iE = e(f2, y);
                this.i0 = iE;
                if (iE == 4) {
                    h(this.j0, f2);
                }
                invalidate();
                return true;
            }
            if (actionMasked == 1) {
                int i = this.i0;
                int i2 = this.j0;
                this.i0 = 0;
                invalidate();
                if (i == 4) {
                    b();
                    return true;
                }
                if (i != 0 && e(f2, y) == i && ((i != 2 && i != 3) || this.j0 == i2)) {
                    nk0 nk0Var = this.h;
                    if (i == 1 || i == 6) {
                        this.s = true;
                        nk0Var.a.j();
                    } else {
                        HeatMonitorConfig gl0Var = this.j;
                        if (i == 2 || i == 3) {
                            int i3 = (i2 == 0 ? gl0Var.a : gl0Var.b) + (i == 3 ? 1 : -1);
                            if (i2 == 0) {
                                gl0Var.getClass();
                                int iMax = Math.max(36, Math.min(46, i3));
                                gl0Var.a = iMax;
                                int i4 = iMax + 2;
                                if (gl0Var.b < i4) {
                                    gl0Var.b = i4;
                                }
                            } else {
                                gl0Var.b(i3);
                            }
                            invalidate();
                            b();
                            return true;
                        }
                        if (i == 5) {
                            if (!this.i) {
                                this.s = true;
                                nk0Var.a.G();
                                return true;
                            }
                            gl0Var.d = !gl0Var.d;
                            b();
                            ValueAnimator valueAnimator = this.r;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.q, gl0Var.d ? 1.0f : 0.0f);
                            this.r = valueAnimatorOfFloat;
                            valueAnimatorOfFloat.setDuration(120L);
                            this.r.setInterpolator(k0);
                            this.r.addUpdateListener(new x5(10, this));
                            this.r.start();
                            return true;
                        }
                    }
                }
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    this.i0 = 0;
                    invalidate();
                    return true;
                }
            } else if (this.i0 == 4) {
                h(this.j0, f2);
                return true;
            }
        }
        return true;
    }
}
