package com.example.ui.zayon;

import com.example.R;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.PathInterpolator;
import java.text.NumberFormat;
import java.util.Locale;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/qt0.smali */
public final class qt0 extends View {
    public static final int[] U = {15, 30, 60, 90, 120, 180};
    public final String A;
    public final String B;
    public final String C;
    public final String D;
    public final String E;
    public final String F;
    public final String[] G;
    public final float[] H;
    public final float[] I;
    public final float[] J;
    public final float[] K;
    public final int[] L;
    public final int[] M;
    public int N;
    public int O;
    public int P;
    public float Q;
    public float R;
    public boolean S;
    public final float T;
    public final OverlayTheme h;
    public final st0 i;
    public final hu3 j;
    public final boolean k;
    public final float l;
    public final float m;
    public int n;
    public boolean o;
    public final long p;
    public final PathInterpolator q;
    public final Paint r;
    public final Paint s;
    public final Paint t;
    public final Paint u;
    public final Paint v;
    public final Paint w;
    public final Paint x;
    public final Paint y;
    public final String z;

    public qt0(OverlayTheme ck0Var, il0 il0Var, boolean z, hu3 hu3Var) {
        super(ck0Var.a);
        String str;
        this.p = SystemClock.uptimeMillis();
        this.q = new PathInterpolator(0.32f, 0.72f, 0.0f, 1.0f);
        this.G = new String[6];
        this.H = new float[24];
        this.I = new float[24];
        this.J = new float[24];
        this.K = new float[24];
        this.L = new int[24];
        this.M = new int[24];
        this.O = 0;
        this.h = ck0Var;
        this.j = hu3Var;
        this.k = z;
        Context context = ck0Var.a;
        st0 st0Var = new st0(context);
        this.i = st0Var;
        float fMin = Math.min(ck0Var.b, Math.min(ck0Var.f, ck0Var.g) / 342.0f);
        this.l = fMin;
        this.m = ck0Var.i / fMin;
        this.T = ViewConfiguration.get(context).getScaledTouchSlop() / fMin;
        this.n = il0Var.i;
        this.o = il0Var.h;
        Typeface typeface = ck0Var.l;
        int i = st0Var.r;
        this.r = st0.g(typeface, 15.0f, i);
        Typeface typeface2 = ck0Var.o;
        this.s = st0.g(typeface2, 11.5f, st0Var.q);
        this.t = st0.g(ck0Var.p, 24.0f, i);
        Typeface typeface3 = ck0Var.j;
        this.u = st0.g(typeface3, 11.5f, st0Var.s);
        this.v = st0.g(typeface2, 12.5f, st0Var.t);
        this.w = st0.g(typeface3, 12.5f, i);
        this.x = st0.g(ck0Var.k, 13.0f, i);
        this.y = st0.g(typeface, 13.5f, st0Var.H);
        this.z = context.getString(com.example.R.string.rest_limit_title);
        this.A = context.getString(com.example.R.string.rest_unit_hour);
        this.B = context.getString(com.example.R.string.rest_unit_min);
        this.C = context.getString(com.example.R.string.rest_repeat);
        this.D = context.getString(com.example.R.string.rest_save);
        this.E = context.getString(com.example.R.string.rest_cancel);
        this.F = context.getString(com.example.R.string.rest_turn_off);
        for (int i2 = 0; i2 < 6; i2++) {
            String[] strArr = this.G;
            int i3 = U[i2];
            if (i3 < 60) {
                str = i3 + context.getString(com.example.R.string.rest_dur_min_short);
            } else {
                NumberFormat numberInstance = NumberFormat.getNumberInstance(context.getResources().getConfiguration().getLocales().get(0));
                numberInstance.setMaximumFractionDigits(1);
                str = numberInstance.format(((double) i3) / 60.0d) + context.getString(com.example.R.string.rest_dur_hour_short);
            }
            strArr[i2] = str;
        }
    }

    public final int a(float f, float f2) {
        for (int i = this.N - 1; i >= 0; i--) {
            if (f >= this.H[i] && f <= this.J[i] && f2 >= this.I[i] && f2 <= this.K[i]) {
                this.P = this.M[i];
                return this.L[i];
            }
        }
        return 0;
    }

    public final void b(int i, int i2, float f, float f2, float f3, float f4) {
        int i3 = this.N;
        if (i3 >= 24) {
            return;
        }
        this.H[i3] = f;
        this.I[i3] = f2;
        this.J[i3] = f3;
        this.K[i3] = f4;
        this.L[i3] = i;
        this.M[i3] = i2;
        this.N = i3 + 1;
    }

    public final void c(Canvas canvas, float f, float f2, String str, boolean z) {
        st0 st0Var = this.i;
        Paint paint = st0Var.Q;
        Paint paint2 = st0Var.Q;
        paint.setColor(st0Var.w);
        if (!z) {
            paint2.setAlpha(Math.round(paint2.getAlpha() * 0.35f));
        }
        canvas.drawCircle(f, f2, 17.0f, paint2);
        paint2.setColor(st0Var.r);
        if (!z) {
            paint2.setAlpha(Math.round(89.25f));
        }
        OverlayTheme.i(canvas, str, f, f2, 18.0f, paint2);
    }

    public final void d(int i) {
        this.n = Math.max(0, Math.min(720, i));
    }

    public final void e(Canvas canvas, float f, float f2, String str, String str2, boolean z, boolean z2, int i, int i2) {
        qt0 qt0Var;
        st0 st0Var = this.i;
        st0Var.Q.setColor(st0Var.v);
        float f3 = f + 220.0f;
        float f4 = f2 + 44.0f;
        canvas.drawRoundRect(f, f2, f3, f4, 14.0f, 14.0f, st0Var.Q);
        st0Var.d(canvas, f, f2, f3, f4, 14.0f, st0Var.k);
        float f5 = f2 + 22.0f;
        float f6 = f + 5.0f;
        c(canvas, f6 + 17.0f, f5, "remove", z);
        float f7 = f3 - 5.0f;
        c(canvas, f7 - 17.0f, f5, "add", z2);
        if (z) {
            b(i, 0, f, f2, f6 + 34.0f, f4);
        }
        if (z2) {
            qt0Var = this;
            qt0Var.b(i2, 0, f7 - 34.0f, f2, f3, f4);
        } else {
            qt0Var = this;
        }
        Paint paint = qt0Var.t;
        float fMeasureText = paint.measureText(str);
        Paint paint2 = qt0Var.u;
        float fMeasureText2 = ((((220.0f - fMeasureText) - 5.0f) - paint2.measureText(str2)) / 2.0f) + f;
        float f8 = (f5 - 12.0f) + 18.960001f;
        OverlayTheme.d(canvas, paint, str, fMeasureText2, f8);
        OverlayTheme.d(canvas, paint2, str2, fMeasureText2 + fMeasureText + 5.0f, f8);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        st0 st0Var;
        float f;
        float f2;
        float f3;
        float f4;
        boolean z = false;
        this.N = 0;
        float width = getWidth();
        float f5 = this.l;
        float f6 = width / f5;
        float height = getHeight() / f5;
        canvas.save();
        canvas.scale(f5, f5);
        st0 st0Var2 = this.i;
        Paint paint = st0Var2.Q;
        int i2 = st0Var2.r;
        int i3 = st0Var2.w;
        int i4 = st0Var2.A;
        paint.setColor(i4);
        Paint paint2 = st0Var2.Q;
        float f7 = 0.4f * f6;
        int i5 = st0Var2.L;
        int i6 = i4;
        paint2.setShader(new LinearGradient(f7, 0.0f, f6, 0.0f, i5 & 16777215, i5, Shader.TileMode.CLAMP));
        canvas.drawRect(f7, 0.0f, f6, height, paint2);
        paint2.setShader(null);
        b(2, 0, 0.0f, 0.0f, f6, height);
        float interpolation = this.q.getInterpolation(Math.min(1.0f, (SystemClock.uptimeMillis() - this.p) / 260.0f));
        int iSave = canvas.save();
        float f8 = (f6 - 14.0f) - this.m;
        float f9 = f8 - 248.0f;
        float f10 = height - 14.0f;
        if (interpolation < 1.0f) {
            canvas.translate((1.0f - interpolation) * 18.0f, 0.0f);
            canvas.saveLayerAlpha(f9 - 60.0f, -46.0f, f8 + 60.0f, f10 + 80.0f, Math.round(interpolation * 255.0f));
        }
        st0Var2.b(canvas, f9, f8, f10, 24.0f, new int[]{st0Var2.b, st0Var2.c, st0Var2.d}, new float[]{0.0f, 0.5f, 1.0f}, st0Var2.i, 20.0f, 50.0f, st0Var2.z, st0Var2.l, 0.8f, 0.35f);
        st0 st0Var3 = st0Var2;
        b(1, 0, f9, 14.0f, f8, f10);
        float f11 = f9 + 14.0f;
        Paint paint3 = this.r;
        float fK = OverlayTheme.k(paint3, false);
        Paint paint4 = this.s;
        boolean z2 = true;
        float fK2 = OverlayTheme.k(paint4, true) + fK;
        float fMax = Math.max(30.0f, fK2);
        float fMax2 = Math.max(4.0f, Math.min(10.0f, ((f10 - 14.0f) - ((((((fMax + 12.0f) + 94.0f) + 70.0f) + 36.0f) + 40.0f) + 12.0f)) / 4.0f));
        float f12 = (fMax / 2.0f) + 26.0f;
        paint2.setColor(st0Var3.p);
        float f13 = f11 + 10.0f;
        OverlayTheme.i(canvas, "timer_fill", f13, f12, 20.0f, paint2);
        float f14 = f12 - (fK2 / 2.0f);
        float f15 = f11 + 28.0f;
        OverlayTheme.d(canvas, paint3, this.z, f15, OverlayTheme.c(paint3, false, f14));
        OverlayTheme.d(canvas, paint4, st0.a(this.h.a, this.n), f15, OverlayTheme.c(paint4, true, f14 + fK));
        float f16 = f11 + 220.0f;
        float f17 = f16 - 15.0f;
        paint2.setColor(i3);
        canvas.drawCircle(f17, f12, 15.0f, paint2);
        paint2.setColor(i2);
        OverlayTheme.i(canvas, "close", f17, f12, 17.0f, paint2);
        b(3, 0, f17 - 15.0f, f12 - 15.0f, f17 + 15.0f, f12 + 15.0f);
        float f18 = fMax + fMax2 + 26.0f;
        int i7 = this.n / 60;
        Paint paint5 = paint2;
        e(canvas, f11, f18, String.valueOf(i7), this.A, i7 > 0, i7 < 12, 4, 5);
        float f19 = f18 + 50.0f;
        e(canvas, f11, f19, String.format(Locale.US, "%02d", Integer.valueOf(this.n % 60)), this.B, this.n > 0, true, 6, 7);
        float f20 = fMax2 + 44.0f + f19;
        int i8 = 0;
        while (i8 < 6) {
            float f21 = ((i8 % 3) * 75.333336f) + f11;
            float f22 = ((i8 / 3) * 38.0f) + f20;
            boolean z3 = U[i8] == this.n ? z2 : z;
            if (z3) {
                i = i6;
                paint5.setColor(i);
                paint5.setShader(new LinearGradient(0.0f, f22, 0.0f, f22 + 32.0f, st0Var3.B, st0Var3.C, Shader.TileMode.CLAMP));
            } else {
                i = i6;
                paint5.setColor(st0Var3.v);
            }
            float f23 = f21 + 69.333336f;
            float f24 = f22 + 32.0f;
            int i9 = i;
            Paint paint6 = paint5;
            int i10 = i8;
            canvas.drawRoundRect(f21, f22, f23, f24, 16.0f, 16.0f, paint6);
            paint6.setShader(null);
            if (z3) {
                st0Var = st0Var3;
                st0Var.d(canvas, f21, f22, f23, f24, 16.0f, st0Var3.o);
                f = f21;
                f2 = f22;
                f3 = f23;
                f4 = f24;
            } else {
                st0Var = st0Var3;
                f = f21;
                f2 = f22;
                f3 = f23;
                f4 = f24;
            }
            int i11 = z3 ? i9 : st0Var.t;
            Paint paint7 = this.v;
            paint7.setColor(i11);
            String str = this.G[i10];
            st0 st0Var4 = st0Var;
            st0.h(canvas, paint7, true, str, ((69.333336f - paint7.measureText(str)) / 2.0f) + f, f2 + 16.0f);
            b(8, i10, f, f2, f3, f4);
            i8 = i10 + 1;
            i6 = i9;
            z2 = true;
            paint5 = paint6;
            st0Var3 = st0Var4;
            z = false;
        }
        st0 st0Var5 = st0Var3;
        Paint paint8 = paint5;
        int i12 = i6;
        float f25 = 70.0f + fMax2 + f20;
        paint8.setColor(st0Var5.u);
        float f26 = f25 + 36.0f;
        canvas.drawRoundRect(f11, f25, f16, f26, 14.0f, 14.0f, paint8);
        st0.h(canvas, this.w, false, this.C, f13, f25 + 18.0f);
        float f27 = (f16 - 6.0f) - 40.0f;
        float f28 = f25 + 6.0f;
        if (this.o) {
            paint8.setColor(i12);
            paint8.setShader(new LinearGradient(f27, 0.0f, f27 + 40.0f, 0.0f, st0Var5.D, st0Var5.E, Shader.TileMode.CLAMP));
        } else {
            paint8.setColor(st0Var5.x);
        }
        float f29 = f27 + 40.0f;
        canvas.drawRoundRect(f27, f28, f29, f28 + 24.0f, 12.0f, 12.0f, paint8);
        paint8.setShader(null);
        float f30 = this.o ? (f29 - 3.0f) - 9.0f : f27 + 3.0f + 9.0f;
        float f31 = f30;
        st0Var5.e(f30 - 9.0f, f28 + 3.0f, f31 + 9.0f, f28 + 21.0f, 9.0f, 1.0f, 3.0f, st0Var5.F, canvas);
        paint8.setColor(i12);
        canvas.drawCircle(f31, f28 + 12.0f, 9.0f, paint8);
        b(9, 0, f11, f25, f16, f26);
        float f32 = (f10 - 12.0f) - 40.0f;
        boolean z4 = this.k;
        String str2 = z4 ? this.F : this.E;
        int i13 = z4 ? st0Var5.K : i2;
        Paint paint9 = this.x;
        paint9.setColor(i13);
        float fMeasureText = (z4 ? 24.0f : 28.0f) + paint9.measureText(str2);
        paint8.setColor(z4 ? st0Var5.J : i3);
        float f33 = f11 + fMeasureText;
        float f34 = f32 + 40.0f;
        canvas.drawRoundRect(f11, f32, f33, f34, 20.0f, 20.0f, paint8);
        st0.h(canvas, paint9, false, str2, ((fMeasureText - paint9.measureText(str2)) / 2.0f) + f11, f32 + 20.0f);
        b(10, 0, f11, f32, f33, f34);
        float f35 = f33 + 6.0f;
        boolean z5 = this.n >= 5;
        int iSaveLayerAlpha = canvas.saveLayerAlpha(f35 - 20.0f, f32 - 20.0f, f16 + 20.0f, f32 + 70.0f, z5 ? 255 : 102);
        st0Var5.e(f35, f32, f16, f34, 20.0f, 6.0f, 18.0f, st0Var5.I, canvas);
        paint8.setColor(i12);
        paint8.setShader(new LinearGradient(0.0f, f32, 0.0f, f34, st0Var5.A, st0Var5.G, Shader.TileMode.CLAMP));
        canvas.drawRoundRect(f35, f32, f16, f34, 20.0f, 20.0f, paint8);
        paint8.setShader(null);
        Paint paint10 = this.y;
        String str3 = this.D;
        st0.h(canvas, paint10, false, str3, ((f35 + f16) - paint10.measureText(str3)) / 2.0f, (f32 + f34) / 2.0f);
        canvas.restoreToCount(iSaveLayerAlpha);
        if (z5) {
            b(11, 0, f35, f32, f16, f34);
        }
        canvas.restoreToCount(iSave);
        canvas.restore();
        if (interpolation < 1.0f) {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        float x = motionEvent.getX();
        float f = this.l;
        float f2 = x / f;
        float y = motionEvent.getY() / f;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.Q = f2;
            this.R = y;
            this.S = false;
            this.O = a(f2, y);
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                float fAbs = Math.abs(f2 - this.Q);
                float f3 = this.T;
                if (fAbs > f3 || Math.abs(y - this.R) > f3) {
                    this.S = true;
                    return true;
                }
            } else if (actionMasked == 3) {
                this.O = 0;
                return true;
            }
            return true;
        }
        if (!this.S && (i = this.O) != 0) {
            int i2 = this.P;
            if (a(f2, y) == i && this.P == i2) {
                hu3 hu3Var = this.j;
                switch (i) {
                    case 2:
                    case 3:
                        ((OverlayPanelController) hu3Var.i).o();
                        break;
                    case 4:
                        d(this.n - 60);
                        invalidate();
                        break;
                    case 5:
                        int i3 = this.n;
                        if (i3 / 60 < 12) {
                            i3 += 60;
                        }
                        d(i3);
                        invalidate();
                        break;
                    case 6:
                        d(this.n - 5);
                        invalidate();
                        break;
                    case 7:
                        d(this.n + 5);
                        invalidate();
                        break;
                    case 8:
                        d(U[i2]);
                        invalidate();
                        break;
                    case 9:
                        this.o = !this.o;
                        invalidate();
                        break;
                    case 10:
                        if (!this.k) {
                            ((OverlayPanelController) hu3Var.i).o();
                        } else {
                            OverlayPanelController dl0Var = (OverlayPanelController) hu3Var.i;
                            dl0Var.c0();
                            dl0Var.o();
                            dl0Var.W(dl0Var.a.getString(com.example.R.string.rest_toast_off));
                        }
                        break;
                    case 11:
                        int i4 = this.n;
                        if (i4 >= 5) {
                            boolean z = this.o;
                            il0 il0Var = (il0) hu3Var.h;
                            il0Var.i = i4;
                            il0Var.h = z;
                            OverlayPanelController dl0Var2 = (OverlayPanelController) hu3Var.i;
                            ((SharedPreferences) dl0Var2.k.i).edit().putInt("rest_min", il0Var.i).putBoolean("rest_repeat", il0Var.h).apply();
                            dl0Var2.D0 = true;
                            dl0Var2.E0 = z;
                            dl0Var2.F0 = false;
                            dl0Var2.G0 = SystemClock.elapsedRealtime();
                            dl0Var2.O();
                            Handler handler = dl0Var2.l;
                            dk0 dk0Var = dl0Var2.H0;
                            handler.removeCallbacks(dk0Var);
                            handler.postDelayed(dk0Var, ((long) i4) * 60000);
                            dl0Var2.o();
                            Context context = dl0Var2.a;
                            dl0Var2.W(context.getString(com.example.R.string.rest_toast_set, st0.a(context, i4)));
                        }
                        break;
                }
            }
        }
        this.O = 0;
        return true;
    }
}
