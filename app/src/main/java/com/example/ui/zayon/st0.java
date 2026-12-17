package com.example.ui.zayon;

import com.example.R;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.Typeface;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/st0.smali */
public final class st0 {
    public final int A;
    public final int B;
    public final int C;
    public final int D;
    public final int E;
    public final int F;
    public final int G;
    public final int H;
    public final int I;
    public final int J;
    public final int K;
    public final int L;
    public final int M;
    public final int N;
    public final int O;
    public final int P;
    public final Paint Q = new Paint(1);
    public final Paint R;
    public final Paint S;
    public final Path T;
    public final Path U;
    public final Matrix V;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;
    public final int n;
    public final int o;
    public final int p;
    public final int q;
    public final int r;
    public final int s;
    public final int t;
    public final int u;
    public final int v;
    public final int w;
    public final int x;
    public final int y;
    public final int z;

    public st0(Context context) {
        Paint paint = new Paint(1);
        this.R = paint;
        this.S = new Paint(1);
        this.T = new Path();
        this.U = new Path();
        this.V = new Matrix();
        this.a = HueShiftContextWrapper.a(context, com.example.R.color.zy_rest_frost);
        this.b = HueShiftContextWrapper.a(context, com.example.R.color.zy_rest_glass_0);
        this.c = HueShiftContextWrapper.a(context, com.example.R.color.zy_rest_glass_1);
        this.d = HueShiftContextWrapper.a(context, com.example.R.color.zy_rest_glass_2);
        this.e = HueShiftContextWrapper.a(context, com.example.R.color.zy_rest_pill_0);
        this.f = HueShiftContextWrapper.a(context, com.example.R.color.zy_rest_pill_1);
        this.g = HueShiftContextWrapper.a(context, com.example.R.color.zy_rest_sheen_white);
        this.h = HueShiftContextWrapper.a(context, com.example.R.color.zy_rest_sheen_blue);
        this.i = HueShiftContextWrapper.a(context, com.example.R.color.zy_rest_shadow_50);
        this.j = HueShiftContextWrapper.a(context, com.example.R.color.zy_rest_shadow_45);
        this.k = HueShiftContextWrapper.a(context, com.example.R.color.zy_rest_line_14);
        this.l = HueShiftContextWrapper.a(context, com.example.R.color.zy_rest_line_16);
        this.m = HueShiftContextWrapper.a(context, com.example.R.color.zy_rest_line_18);
        this.n = HueShiftContextWrapper.a(context, com.example.R.color.zy_rest_line_20);
        this.o = HueShiftContextWrapper.a(context, com.example.R.color.zy_rest_line_35);
        this.p = HueShiftContextWrapper.a(context, com.example.R.color.zy_rest_accent);
        this.q = HueShiftContextWrapper.a(context, com.example.R.color.zy_rest_ice);
        this.r = HueShiftContextWrapper.a(context, com.example.R.color.zy_rest_text);
        this.s = HueShiftContextWrapper.a(context, com.example.R.color.zy_rest_text_55);
        this.t = HueShiftContextWrapper.a(context, com.example.R.color.zy_rest_text_70);
        this.u = HueShiftContextWrapper.a(context, com.example.R.color.zy_rest_w05);
        this.v = HueShiftContextWrapper.a(context, com.example.R.color.zy_rest_w06);
        this.w = HueShiftContextWrapper.a(context, com.example.R.color.zy_rest_w08);
        this.x = HueShiftContextWrapper.a(context, com.example.R.color.zy_rest_w16);
        this.y = HueShiftContextWrapper.a(context, com.example.R.color.zy_rest_w24);
        this.z = HueShiftContextWrapper.a(context, com.example.R.color.zy_rest_w26);
        this.A = HueShiftContextWrapper.a(context, com.example.R.color.zy_rest_white);
        this.B = HueShiftContextWrapper.a(context, com.example.R.color.zy_rest_sel_0);
        this.C = HueShiftContextWrapper.a(context, com.example.R.color.zy_rest_sel_1);
        this.D = HueShiftContextWrapper.a(context, com.example.R.color.zy_rest_switch_0);
        this.E = HueShiftContextWrapper.a(context, com.example.R.color.zy_rest_switch_1);
        this.F = HueShiftContextWrapper.a(context, com.example.R.color.zy_rest_knob_shadow);
        this.G = HueShiftContextWrapper.a(context, com.example.R.color.zy_rest_primary_1);
        this.H = HueShiftContextWrapper.a(context, com.example.R.color.zy_rest_ink);
        this.I = HueShiftContextWrapper.a(context, com.example.R.color.zy_rest_primary_shadow);
        this.J = HueShiftContextWrapper.a(context, com.example.R.color.zy_rest_danger_bg);
        this.K = HueShiftContextWrapper.a(context, com.example.R.color.zy_rest_danger_text);
        this.L = HueShiftContextWrapper.a(context, com.example.R.color.zy_rest_scrim);
        this.M = HueShiftContextWrapper.a(context, com.example.R.color.zy_rest_toast_bg);
        this.N = HueShiftContextWrapper.a(context, com.example.R.color.zy_rest_gold_0);
        this.O = HueShiftContextWrapper.a(context, com.example.R.color.zy_rest_gold_1);
        this.P = HueShiftContextWrapper.a(context, com.example.R.color.zy_rest_coffee);
        paint.setStyle(Paint.Style.STROKE);
    }

    public static String a(Context context, int i) {
        int i2 = i / 60;
        int i3 = i % 60;
        String string = context.getString(com.example.R.string.rest_dur_hour_short);
        String string2 = context.getString(com.example.R.string.rest_dur_min_short);
        if (i2 > 0 && i3 > 0) {
            return i2 + string + " " + i3 + string2;
        }
        if (i2 > 0) {
            return i2 + string;
        }
        return i3 + string2;
    }

    public static LinearGradient c(float f, float f2, float f3, float f4, int[] iArr, float[] fArr) {
        double radians = Math.toRadians(160.0d);
        float fSin = (float) Math.sin(radians);
        float f5 = (float) (-Math.cos(radians));
        float fAbs = Math.abs((f4 - f2) * f5) + Math.abs((f3 - f) * fSin);
        float f6 = (f + f3) / 2.0f;
        float f7 = (f2 + f4) / 2.0f;
        float f8 = (fSin * fAbs) / 2.0f;
        float f9 = (f5 * fAbs) / 2.0f;
        return new LinearGradient(f6 - f8, f7 - f9, f6 + f8, f7 + f9, iArr, fArr, Shader.TileMode.CLAMP);
    }

    public static Paint g(Typeface typeface, float f, int i) {
        Paint paint = new Paint(129);
        paint.setTypeface(typeface);
        paint.setTextSize(f);
        paint.setLetterSpacing(0.0f);
        paint.setColor(i);
        return paint;
    }

    public static void h(Canvas canvas, Paint paint, boolean z, String str, float f, float f2) {
        OverlayTheme.d(canvas, paint, str, f, OverlayTheme.c(paint, z, pj.d(paint, z, 2.0f, f2)));
    }

    public final void b(Canvas canvas, float f, float f2, float f3, float f4, int[] iArr, float[] fArr, int i, float f5, float f6, int i2, int i3, float f7, float f8) {
        Path path;
        e(f, 14.0f, f2, f3, f4, f5, f6, i, canvas);
        Paint paint = this.Q;
        paint.setShader(null);
        paint.setColor(this.a);
        canvas.drawRoundRect(f, 14.0f, f2, f3, f4, f4, paint);
        paint.setColor(this.A);
        paint.setShader(c(f, 14.0f, f2, f3, iArr, fArr));
        canvas.drawRoundRect(f, 14.0f, f2, f3, f4, f4, paint);
        paint.setShader(null);
        Path path2 = this.T;
        if (f7 > 0.0f) {
            canvas.save();
            path2.reset();
            path2.addRoundRect(f, 14.0f, f2, f3, f4, f4, Path.Direction.CW);
            path = path2;
            canvas.clipPath(path);
            float f9 = f2 - f;
            float f10 = f8 * (f3 - 14.0f);
            f((0.15f * f9) + f, 14.0f, 0.9f * f9, f10, f, f2, f3, this.g, canvas);
            f(f2, f3, f7 * f9, f10, f, f2, f3, this.h, canvas);
            canvas.restore();
        } else {
            path = path2;
        }
        canvas.save();
        path.reset();
        Path.Direction direction = Path.Direction.CW;
        Path path3 = path;
        path3.addRoundRect(f, 14.0f, f2, f3, f4, f4, direction);
        canvas.clipPath(path3);
        Path path4 = this.U;
        path4.reset();
        path4.addRoundRect(f, 15.0f, f2, f3 + 1.0f, f4, f4, direction);
        canvas.clipOutPath(path4);
        paint.setColor(i2);
        canvas.drawRect(f, 14.0f, f2, 14.0f + f4 + 1.0f, paint);
        canvas.restore();
        d(canvas, f, 14.0f, f2, f3, f4, i3);
    }

    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5, int i) {
        Paint paint = this.R;
        paint.setColor(i);
        paint.setStrokeWidth(1.0f);
        float fMax = Math.max(0.0f, f5 - 0.5f);
        canvas.drawRoundRect(f + 0.5f, f2 + 0.5f, f3 - 0.5f, f4 - 0.5f, fMax, fMax, paint);
    }

    public final void e(float f, float f2, float f3, float f4, float f5, float f6, float f7, int i, Canvas canvas) {
        if (OverlayTheme.g()) {
            canvas.save();
            Path path = this.T;
            path.reset();
            path.addRoundRect(f, f2, f3, f4, f5, f5, Path.Direction.CW);
            canvas.clipOutPath(path);
            Paint paint = this.S;
            paint.setColor(i);
            paint.setShadowLayer(Math.max(0.01f, ((f7 / 2.0f) - 0.5f) / 0.57735f), 0.0f, f6, i);
            canvas.drawRoundRect(f, f2, f3, f4, f5, f5, paint);
            paint.clearShadowLayer();
            canvas.restore();
        }
    }

    public final void f(float f, float f2, float f3, float f4, float f5, float f6, float f7, int i, Canvas canvas) {
        RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, 1.0f, new int[]{i, 16777215 & i}, new float[]{0.0f, 0.7f}, Shader.TileMode.CLAMP);
        Matrix matrix = this.V;
        matrix.setScale(f3, f4);
        matrix.postTranslate(f, f2);
        radialGradient.setLocalMatrix(matrix);
        int i2 = this.A;
        Paint paint = this.Q;
        paint.setColor(i2);
        paint.setShader(radialGradient);
        canvas.drawRect(f5, 14.0f, f6, f7, paint);
        paint.setShader(null);
    }
}
