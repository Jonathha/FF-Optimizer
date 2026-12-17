package com.example.ui.zayon;

import com.example.R;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewPropertyAnimator;
import android.widget.OverScroller;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/nk.smali */
public final class nk extends View {
    public static final /* synthetic */ int a1 = 0;
    public final Paint A;
    public final int A0;
    public final Paint B;
    public LinearGradient B0;
    public final Paint C;
    public LinearGradient C0;
    public final Paint D;
    public int D0;
    public final Paint E;
    public float E0;
    public final Paint F;
    public float F0;
    public final Paint G;
    public long G0;
    public final Paint H;
    public boolean H0;
    public final String I;
    public final float[] I0;
    public final String J;
    public float J0;
    public final String K;
    public float K0;
    public final String L;
    public float L0;
    public final String M;
    public final OverScroller M0;
    public final String N;
    public final OverScroller N0;
    public final String O;
    public float O0;
    public final String P;
    public float P0;
    public final String Q;
    public final int Q0;
    public final String R;
    public VelocityTracker R0;
    public final String S;
    public int S0;
    public final String T;
    public int T0;
    public final String U;
    public float U0;
    public final float V;
    public float V0;
    public final float W;
    public float W0;
    public boolean X0;
    public boolean Y0;
    public final s1 Z0;
    public final int[] a0;
    public final int b0;
    public final int c0;
    public final int d0;
    public final int e0;
    public final int f0;
    public final int g0;
    public final float h;
    public final int h0;
    public final ok i;
    public final int i0;
    public final nk0 j;
    public final int j0;
    public final qk k;
    public final int k0;
    public Bitmap l;
    public final int l0;
    public final Paint m;
    public final int m0;
    public final Paint n;
    public final int n0;
    public final Paint o;
    public final int o0;
    public final Paint p;
    public final int p0;
    public final Paint q;
    public final int q0;
    public final Paint r;
    public final int r0;
    public final Paint s;
    public final int s0;
    public final Paint t;
    public final int t0;
    public final Paint u;
    public final int u0;
    public final Paint v;
    public final int v0;
    public final Path w;
    public final int w0;
    public final RectF x;
    public final int x0;
    public final Rect y;
    public final int y0;
    public final Paint z;
    public final int z0;

    public nk(OverlayTheme ck0Var, ok okVar, nk0 nk0Var) {
        super(ck0Var.a);
        this.k = new qk();
        this.m = new Paint(1);
        Paint paint = new Paint(1);
        this.n = paint;
        this.o = new Paint(1);
        Paint paint2 = new Paint(1);
        this.p = paint2;
        Paint paint3 = new Paint(3);
        this.q = paint3;
        this.r = new Paint(1);
        this.s = new Paint(1);
        this.t = new Paint(1);
        this.u = new Paint(1);
        this.w = new Path();
        this.x = new RectF();
        this.y = new Rect();
        this.G0 = -1L;
        this.I0 = new float[3];
        this.L0 = 1.0f;
        this.S0 = 0;
        this.T0 = -1;
        this.Z0 = new s1(5, this);
        float f = ck0Var.e;
        this.h = f;
        this.i = okVar;
        this.j = nk0Var;
        paint.setStyle(Paint.Style.STROKE);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setScale(0.8f, 0.8f, 0.8f, 1.0f);
        paint3.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        Context context = ck0Var.a;
        this.M0 = new OverScroller(context);
        this.N0 = new OverScroller(context);
        this.Q0 = ViewConfiguration.get(context).getScaledTouchSlop();
        int iF = f(com.example.R.color.zy_accent);
        this.b0 = iF;
        this.c0 = f(com.example.R.color.zy_accent_08);
        this.d0 = f(com.example.R.color.zy_accent_14);
        this.e0 = f(com.example.R.color.zy_accent_16);
        this.f0 = f(com.example.R.color.zy_accent_25);
        this.g0 = f(com.example.R.color.zy_accent_30);
        this.h0 = f(com.example.R.color.zy_accent_50);
        this.i0 = f(com.example.R.color.zy_white_06);
        this.j0 = f(com.example.R.color.zy_white_10);
        this.k0 = f(com.example.R.color.zy_white_12);
        this.l0 = f(com.example.R.color.zy_white_14);
        this.m0 = f(com.example.R.color.zy_white_20);
        this.n0 = f(com.example.R.color.zy_ov_hex);
        int iF2 = f(com.example.R.color.zy_text_hi);
        this.o0 = iF2;
        int iF3 = f(com.example.R.color.zy_text);
        this.p0 = f(com.example.R.color.zy_text_mute);
        int iF4 = f(com.example.R.color.zy_text_soft);
        int iF5 = f(com.example.R.color.zy_text_dim);
        int iF6 = f(com.example.R.color.zy_on_accent);
        this.q0 = iF6;
        this.r0 = f(com.example.R.color.zy_cx_rail);
        this.s0 = f(com.example.R.color.zy_mon_panel_0);
        this.t0 = f(com.example.R.color.zy_mon_panel_1);
        this.u0 = f(com.example.R.color.zy_cx_picker_top);
        this.v0 = f(com.example.R.color.zy_cx_zoom_bg);
        this.w0 = f(com.example.R.color.zy_cx_col_gap);
        this.x0 = f(com.example.R.color.zy_white_14);
        this.y0 = f(com.example.R.color.zy_white);
        this.z0 = f(com.example.R.color.zy_black);
        this.A0 = f(com.example.R.color.zy_black_35);
        Typeface typeface = ck0Var.m;
        this.z = OverlayTheme.l(typeface, 20.0f, 0.02f, iF2, f);
        Typeface typeface2 = ck0Var.j;
        this.A = OverlayTheme.l(typeface2, 11.0f, 0.2f, iF5, f);
        Typeface typeface3 = ck0Var.n;
        this.B = OverlayTheme.l(typeface3, 11.0f, 0.0f, iF4, f);
        this.C = OverlayTheme.l(typeface2, 10.0f, 0.2f, iF6, f);
        this.D = OverlayTheme.l(typeface3, 11.0f, 0.0f, iF4, f);
        this.E = OverlayTheme.l(typeface, 13.0f, 0.2f, iF3, f);
        Paint paintL = OverlayTheme.l(ck0Var.l, 13.0f, 0.0f, iF, f);
        this.F = paintL;
        Paint paintL2 = OverlayTheme.l(typeface, 13.0f, 0.0f, iF6, f);
        this.G = paintL2;
        this.H = OverlayTheme.l(ck0Var.o, 15.0f, 0.04f, iF2, f);
        this.I = context.getString(com.example.R.string.hd_cx_title);
        this.J = context.getString(com.example.R.string.hd_cx_zoom);
        this.K = context.getString(com.example.R.string.hd_cx_size);
        this.L = context.getString(com.example.R.string.hd_cx_alpha);
        this.M = context.getString(com.example.R.string.hd_cx_neon);
        this.N = context.getString(com.example.R.string.hd_cx_rot);
        this.O = context.getString(com.example.R.string.hd_cx_off);
        this.P = context.getString(com.example.R.string.hd_cx_custom);
        String string = context.getString(com.example.R.string.hd_cx_back);
        this.Q = string;
        String string2 = context.getString(com.example.R.string.hd_cx_ok);
        this.R = string2;
        this.S = context.getString(com.example.R.string.hd_cx_preview);
        this.T = context.getString(com.example.R.string.hd_cx_hex);
        this.U = context.getString(com.example.R.string.hd_cx_bright);
        this.V = (paintL.measureText(string) / f) + 40.0f + 18.0f;
        this.W = (paintL2.measureText(string2) / f) + 42.0f + 20.0f;
        this.a0 = new int[7];
        for (int i = 0; i < 7; i++) {
            this.a0[i] = Color.HSVToColor(new float[]{(i % 6) * 60.0f, 1.0f, 1.0f});
        }
        SweepGradient sweepGradient = new SweepGradient(0.0f, 0.0f, this.a0, (float[]) null);
        Matrix matrix = new Matrix();
        matrix.setRotate(-90.0f);
        sweepGradient.setLocalMatrix(matrix);
        this.r.setShader(sweepGradient);
        this.v = OverlayTheme.g() ? OverlayTheme.f(f(com.example.R.color.zy_black_40), this.h * 6.0f) : null;
        ok okVar2 = this.i;
        float f2 = okVar2.b ? 30.0f : 4.0f;
        this.F0 = f2;
        this.E0 = f2;
        if (okVar2.d == ok.o) {
            this.P0 = g();
        }
        setAlpha(0.0f);
        animate().alpha(1.0f).setDuration(120L).setInterpolator(AnimInterpolators.h).start();
    }

    public static float[] j(int i) {
        int i2;
        int i3;
        if (i == 1) {
            i2 = 0;
        } else {
            i2 = i == 3 ? 2 : 1;
        }
        if (i == 0) {
            i3 = 0;
        } else {
            i3 = i == 4 ? 2 : 1;
        }
        return new float[]{(i2 * 58.666668f) + 372.0f, (i3 * 46.0f) + 259.2f};
    }

    public static boolean o(float f, float f2, float f3, float f4, float f5, float f6) {
        return f >= f3 && f <= f3 + f5 && f2 >= f4 && f2 <= f4 + f6;
    }

    public static boolean p(int i) {
        return i == 6 || i == 7 || i == 9 || i == 10;
    }

    public final float a(float f) {
        return (f * this.h) + y();
    }

    public final float b(float f) {
        return (f * this.h) + z();
    }

    public final void c(float f) {
        this.L0 = td1.e(((((f - y()) / this.h) - 146.0f) - 11.0f) / 359.0f);
        w();
    }

    public final void d(Path path, float f, float f2, float f3, float f4, float f5) {
        path.reset();
        path.moveTo(a(f + f5), b(f2));
        float f6 = f3 + f;
        path.lineTo(a(f6), b(f2));
        float f7 = f4 + f2;
        path.lineTo(a(f6), b(f7 - f5));
        path.lineTo(a(f6 - f5), b(f7));
        path.lineTo(a(f), b(f7));
        path.lineTo(a(f), b(f2 + f5));
        path.close();
    }

    public final void e(boolean z) {
        if (this.H0) {
            this.H0 = false;
            ok okVar = this.i;
            if (z) {
                okVar.k = okVar.n | (-16777216);
                okVar.l = true;
                okVar.d = ok.o;
                this.N0.forceFinished(true);
                this.P0 = g();
            }
            okVar.m = false;
            invalidate();
            this.j.a(z);
        }
    }

    public final int f(int i) {
        return HueShiftContextWrapper.a(getContext(), i);
    }

    public final float g() {
        return Math.max(0.0f, (((((h() - 1) * 12.0f) + ((h() * 38.0f) + 8.0f)) + 8.0f) - 427.0f) * this.h);
    }

    public final int h() {
        return ok.o + (this.i.l ? 1 : 0) + 1;
    }

    public final void i(Canvas canvas, float f, float f2, float f3, float f4) {
        float f5 = f2 - f3;
        float f6 = f - f3;
        float[] fArr = {f, f5, f, f5 + f4, f4 + f6, f2, f6, f2};
        Path path = this.w;
        r(path, fArr);
        path.close();
        int i = this.b0;
        Paint paint = this.m;
        paint.setColor(i);
        canvas.drawPath(path, paint);
    }

    public final void k(Canvas canvas, String str, float f, float f2) {
        Paint paint = this.C;
        float fMeasureText = (paint.measureText(str) / this.h) + 20.0f;
        int i = this.b0;
        Paint paint2 = this.m;
        paint2.setColor(i);
        Path path = this.w;
        t(path, f, f2, fMeasureText, 17.0f);
        canvas.drawPath(path, paint2);
        OverlayTheme.d(canvas, paint, str, a(f + 10.0f), OverlayTheme.c(paint, false, b(f2 + 2.0f)));
    }

    public final void l(Canvas canvas, float f, String str, String str2, float f2) {
        float fA = a(372.0f);
        float fB = b(f);
        Paint paint = this.A;
        OverlayTheme.d(canvas, paint, str, fA, pj.c(paint, 0.992f, fB));
        float fA2 = a(542.0f);
        Paint paint2 = this.B;
        OverlayTheme.d(canvas, paint2, str2, fA2 - paint2.measureText(str2), OverlayTheme.c(paint2, true, b(0.27499962f + f)));
        float f3 = f + 14.299999f + 4.0f + 10.0f;
        float fE = (td1.e(f2) * 150.0f) + 382.0f;
        float fA3 = a(374.0f);
        float f4 = f3 - 2.0f;
        float fB2 = b(f4);
        float fA4 = a(540.0f);
        float f5 = f3 + 2.0f;
        float fB3 = b(f5);
        RectF rectF = this.x;
        rectF.set(fA3, fB2, fA4, fB3);
        int i = this.x0;
        Paint paint3 = this.m;
        paint3.setColor(i);
        float f6 = this.h;
        float f7 = 2.0f * f6;
        canvas.drawRoundRect(rectF, f7, f7, paint3);
        rectF.set(a(374.0f), b(f4), a(fE), b(f5));
        paint3.setColor(this.b0);
        canvas.drawRoundRect(rectF, f7, f7, paint3);
        canvas.drawCircle(a(fE), b(f3), f6 * 8.0f, paint3);
    }

    public final void m() {
        removeCallbacks(this.Z0);
        VelocityTracker velocityTracker = this.R0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.R0 = null;
        }
        this.S0 = 0;
        this.X0 = false;
    }

    public final int n(float f, float f2) {
        float fY = f - y();
        float f3 = this.h;
        float f4 = fY / f3;
        float fZ = (f2 - z()) / f3;
        if (f4 < 0.0f || fZ < 0.0f || f4 > 560.0f || fZ > 520.0f) {
            return 1;
        }
        if (f4 < 113.0f) {
            return 2;
        }
        if (Math.abs(f4 - 463.0f) <= 20.0f && Math.abs(fZ - 32.0f) <= 20.0f) {
            return 4;
        }
        if (f4 >= 484.0f && f4 <= 542.0f && Math.abs(fZ - 32.0f) <= 20.0f) {
            return 5;
        }
        if (this.H0 && f4 >= 131.0f && f4 <= 542.0f && fZ >= 58.0f && fZ <= 446.0f) {
            if (o(f4, fZ, 140.0f, 67.0f, this.V + 12.0f, 52.0f)) {
                return 11;
            }
            float f5 = this.W;
            if (o(f4, fZ, (527.0f - f5) - 6.0f, 67.0f, f5 + 12.0f, 52.0f)) {
                return 12;
            }
            float f6 = f4 - 250.0f;
            float f7 = fZ - 229.0f;
            if ((f7 * f7) + (f6 * f6) <= 13456.0f) {
                return 13;
            }
            return o(f4, fZ, 138.0f, 341.0f, 397.0f, 56.299988f) ? 14 : 15;
        }
        if (f4 >= 364.0f && f4 <= 550.0f) {
            if (fZ >= 52.0f && fZ < 102.3f) {
                return 6;
            }
            if (fZ >= 102.3f && fZ < 152.6f) {
                return 7;
            }
            if (fZ >= 152.6f && fZ < 202.90001f) {
                return 9;
            }
            if (fZ >= 202.90001f && fZ < 253.20001f) {
                return 10;
            }
            for (int i = 0; i < 5; i++) {
                float[] fArrJ = j(i);
                if (o(f4, fZ, fArrJ[0] - 3.0f, fArrJ[1] - 3.0f, 58.666668f, 46.0f)) {
                    this.T0 = i;
                    return 8;
                }
            }
        }
        return (fZ < 456.0f || fZ > 512.0f || f4 < 123.0f || f4 > 550.0f) ? 0 : 3;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.Z0);
        ok okVar = this.i;
        if (okVar.m) {
            this.H0 = false;
            okVar.m = false;
            this.j.a(false);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z;
        boolean z2;
        int i;
        ok okVar;
        int i2;
        float f;
        float interpolation;
        Canvas canvas2;
        Path path;
        float f2;
        float f3;
        float f4;
        float f5;
        Canvas canvas3;
        float f6;
        float f7;
        Path path2;
        int i3;
        float f8;
        Paint paint;
        float f9;
        Paint paint2;
        Paint paint3;
        int i4;
        Path path3;
        nk nkVar = this;
        long jUptimeMillis = SystemClock.uptimeMillis();
        OverScroller overScroller = nkVar.M0;
        if (overScroller.computeScrollOffset()) {
            nkVar.O0 = overScroller.getCurrY();
            z = true;
        } else {
            z = false;
        }
        OverScroller overScroller2 = nkVar.N0;
        if (overScroller2.computeScrollOffset()) {
            nkVar.P0 = overScroller2.getCurrX();
            z2 = true;
        } else {
            z2 = z;
        }
        if (nkVar.B0 == null) {
            nkVar.onSizeChanged(nkVar.getWidth(), nkVar.getHeight(), 0, 0);
        }
        Path path4 = nkVar.w;
        nkVar.r(path4, 22.0f, 0.0f, 538.0f, 0.0f, 560.0f, 22.0f, 560.0f, 498.0f, 538.0f, 520.0f, 22.0f, 520.0f, 0.0f, 498.0f, 0.0f, 22.0f);
        path4.close();
        canvas.save();
        canvas.clipPath(path4);
        Paint paint4 = nkVar.m;
        paint4.setAlpha(255);
        paint4.setShader(nkVar.B0);
        float f10 = 0.0f;
        float f11 = 520.0f;
        canvas.drawRect(nkVar.a(0.0f), nkVar.b(0.0f), nkVar.a(560.0f), nkVar.b(520.0f), paint4);
        paint4.setShader(null);
        paint4.setColor(nkVar.r0);
        Canvas canvas4 = canvas;
        canvas4.drawRect(nkVar.a(0.0f), nkVar.b(0.0f), nkVar.a(112.0f), nkVar.b(520.0f), paint4);
        Paint paint5 = paint4;
        canvas4.save();
        canvas4.clipRect(nkVar.a(0.0f), nkVar.b(0.0f), nkVar.a(112.0f), nkVar.b(520.0f));
        int i5 = 0;
        while (true) {
            int i6 = qk.i;
            i = nkVar.n0;
            okVar = nkVar.i;
            i2 = nkVar.b0;
            f = nkVar.h;
            if (i5 >= i6) {
                break;
            }
            float f12 = f10;
            float f13 = ((i5 * 80.0f) + 14.0f) - (nkVar.O0 / f);
            if (f13 + 72.0f < f12 || f13 > f11) {
                paint3 = paint5;
                i4 = i5;
                path3 = path4;
            } else {
                boolean z3 = i5 == okVar.c;
                if (!z3) {
                    i2 = nkVar.j0;
                }
                paint5.setColor(i2);
                i4 = i5;
                Path path5 = path4;
                Canvas canvas5 = canvas4;
                paint3 = paint5;
                nkVar.d(path5, 10.0f, f13, 92.0f, 72.0f, 12.0f);
                canvas5.drawPath(path5, paint3);
                d(path5, 11.5f, f13 + 1.5f, 89.0f, 69.0f, 11.0f);
                paint3.setColor(i);
                canvas5.drawPath(path5, paint3);
                if (z3) {
                    paint3.setColor(this.e0);
                    canvas5.drawPath(path5, paint3);
                }
                path3 = path5;
                this.k.b(canvas, i4, a(56.0f), b(f13 + 36.0f), f * 30.0f, z3 ? okVar.b() : this.o0, z3 ? okVar.g : 0, 0.0f);
            }
            i5 = i4 + 1;
            nkVar = this;
            canvas4 = canvas;
            path4 = path3;
            paint5 = paint3;
            f10 = f12;
            f11 = 520.0f;
        }
        nk nkVar2 = nkVar;
        float f14 = f10;
        Paint paint6 = paint5;
        Path path6 = path4;
        canvas.restore();
        int i7 = nkVar2.d0;
        paint6.setColor(i7);
        float f15 = f14;
        canvas.drawRect(nkVar2.a(112.0f), nkVar2.b(f14), nkVar2.a(113.0f), nkVar2.b(520.0f), paint6);
        nkVar2.r(path6, 134.6397f, 22.0f, 139.6397f, 22.0f, 132.3603f, 42.0f, 127.3603f, 42.0f);
        path6.close();
        paint6.setColor(i2);
        canvas.drawPath(path6, paint6);
        wf0.b(canvas, nkVar2.z, false, nkVar2.I, nkVar2.a(146.0f), nkVar2.b(32.0f));
        Paint paint7 = nkVar2.o;
        int i8 = nkVar2.p0;
        paint7.setColor(i8);
        float f16 = f * 22.0f;
        OverlayTheme.i(canvas, "restart_alt", nkVar2.a(463.0f), nkVar2.b(32.0f), f16, paint7);
        float f17 = f16;
        float fA = nkVar2.a(484.0f);
        float fB = nkVar2.b(16.0f);
        float fA2 = nkVar2.a(542.0f);
        float fB2 = nkVar2.b(48.0f);
        RectF rectF = nkVar2.x;
        rectF.set(fA, fB, fA2, fB2);
        paint6.setColor(okVar.b ? nkVar2.f0 : nkVar2.i0);
        float f18 = f * 16.0f;
        canvas.drawRoundRect(rectF, f18, f18, paint6);
        float f19 = 0.5f * f;
        rectF.inset(f19, f19);
        int i9 = okVar.b ? i2 : nkVar2.l0;
        Paint paint8 = nkVar2.n;
        paint8.setColor(i9);
        paint8.setStrokeWidth(f);
        float f20 = 15.5f * f;
        canvas.drawRoundRect(rectF, f20, f20, paint8);
        float f21 = nkVar2.F0;
        long j = nkVar2.G0;
        if (j >= 0) {
            float fE = td1.e((jUptimeMillis - j) / 300.0f);
            float f22 = nkVar2.E0;
            interpolation = (AnimInterpolators.b.getInterpolation(fE) * (nkVar2.F0 - f22)) + f22;
            if (fE >= 1.0f) {
                nkVar2.G0 = -1L;
            }
        } else {
            interpolation = f21;
        }
        paint6.setColor(okVar.b ? i2 : i8);
        float f23 = 11.0f * f;
        canvas.drawCircle(nkVar2.a(interpolation + 485.0f + 11.0f), nkVar2.b(32.0f), f23, paint6);
        boolean z4 = z2 | (nkVar2.G0 >= 0);
        canvas.save();
        float f24 = f;
        d(path6, 131.0f, 58.0f, 223.0f, 388.0f, 16.0f);
        canvas.clipPath(path6);
        rectF.set(a(131.0f), b(58.0f), a(354.0f), b(446.0f));
        int i10 = this.v0;
        paint6.setColor(i10);
        canvas.drawRect(rectF, paint6);
        Bitmap bitmap = this.l;
        Paint paint9 = this.q;
        Rect rect = this.y;
        if (bitmap != null && !bitmap.isRecycled()) {
            rect.set(0, 0, this.l.getWidth(), this.l.getHeight());
            canvas.drawBitmap(this.l, rect, rectF, paint9);
        }
        float fRound = Math.round((okVar.e * 40.0f) / 10.0f) * 2.2f * f24;
        int iSaveLayerAlpha = canvas.saveLayerAlpha(rectF, Math.round((okVar.f / 100.0f) * 255.0f));
        int i11 = i7;
        Path path7 = path6;
        Paint paint10 = paint8;
        Paint paint11 = paint7;
        int i12 = i;
        this.k.b(canvas, okVar.c, rectF.centerX(), rectF.centerY(), fRound, okVar.b(), okVar.g, okVar.h);
        canvas.restoreToCount(iSaveLayerAlpha);
        paint6.setColor(i2);
        canvas.drawRect(a(334.0f), b(64.0f), a(348.0f), b(66.0f), paint6);
        canvas.drawRect(a(346.0f), b(64.0f), a(348.0f), b(78.0f), paint6);
        canvas.drawRect(a(137.0f), b(438.0f), a(151.0f), b(440.0f), paint6);
        canvas.drawRect(a(137.0f), b(426.0f), a(139.0f), b(440.0f), paint6);
        r(path7, 147.0f, 58.0f, 155.0f, 58.0f, 131.0f, 82.0f, 131.0f, 74.0f);
        path7.close();
        canvas.drawPath(path7, paint6);
        i(canvas, 354.0f, 446.0f, 24.0f, 8.0f);
        k(canvas, this.J, 151.0f, 66.0f);
        canvas.restore();
        float f25 = 20.0f;
        l(canvas, 58.0f, this.K, String.format(Locale.US, "%.1f×", Float.valueOf(okVar.e / 10.0f)), (okVar.e - 5) / 20.0f);
        l(canvas, 108.3f, this.L, b60.m(okVar.f, "%", new StringBuilder()), (okVar.f - 20) / 80.0f);
        l(canvas, 158.6f, this.M, okVar.g == 0 ? this.O : b60.m(okVar.g, "%", new StringBuilder()), okVar.g / 100.0f);
        float f26 = 359.0f;
        l(canvas, 208.90001f, this.N, b60.m(okVar.h, "°", new StringBuilder()), okVar.h / 359.0f);
        String[] strArr = {"expand_less", "chevron_left", null, "chevron_right", "expand_more"};
        int i13 = 0;
        for (int i14 = 5; i13 < i14; i14 = 5) {
            float[] fArrJ = j(i13);
            int i15 = i13;
            Path path8 = path7;
            d(path8, fArrJ[0], fArrJ[1], 52.666668f, 40.0f, 8.0f);
            rectF.set(a(fArrJ[0]), b(fArrJ[1]), a(fArrJ[0] + 52.666668f), b(fArrJ[1] + 40.0f));
            if (strArr[i15] != null) {
                int i16 = i11;
                paint6.setColor(i16);
                canvas.drawPath(path8, paint6);
                Paint paint12 = paint11;
                paint12.setColor(i2);
                path2 = path8;
                i3 = i16;
                float f27 = f17;
                OverlayTheme.i(canvas, strArr[i15], rectF.centerX(), rectF.centerY(), f27, paint12);
                f8 = f27;
                paint2 = paint10;
                f9 = f24;
                paint = paint12;
            } else {
                path2 = path8;
                Paint paint13 = paint11;
                i3 = i11;
                int i17 = i12;
                f8 = f17;
                paint6.setColor(i17);
                canvas.drawPath(path2, paint6);
                canvas.save();
                canvas.clipPath(path2);
                Paint paint14 = paint10;
                paint14.setColor(this.g0);
                float f28 = f24;
                paint14.setStrokeWidth(f28);
                paint = paint13;
                i12 = i17;
                canvas.drawRect(rectF.left + f19, rectF.top + f19, rectF.right - f19, rectF.bottom - f19, paint14);
                canvas.restore();
                String str = okVar.i + "," + (-okVar.j);
                float fCenterX = rectF.centerX();
                Paint paint15 = this.D;
                f9 = f28;
                paint2 = paint14;
                wf0.b(canvas, paint15, true, str, fCenterX - (paint15.measureText(str) / 2.0f), rectF.centerY());
            }
            i13 = i15 + 1;
            paint10 = paint2;
            f26 = f26;
            f17 = f8;
            paint11 = paint;
            f25 = f25;
            f24 = f9;
            i11 = i3;
            path7 = path2;
        }
        Paint paint16 = paint10;
        float f29 = f26;
        nk nkVar3 = this;
        Path path9 = path7;
        int i18 = i11;
        float f30 = f24;
        float f31 = f25;
        Paint paint17 = paint11;
        boolean z5 = nkVar3.H0;
        int i19 = nkVar3.h0;
        if (z5) {
            paint6.setColor(i19);
            d(path9, 131.0f, 58.0f, 411.0f, 388.0f, 16.0f);
            canvas.drawPath(path9, paint6);
            paint6.setAlpha(255);
            paint6.setShader(this.C0);
            d(path9, 132.0f, 59.0f, 409.0f, 386.0f, 15.0f);
            canvas.drawPath(path9, paint6);
            paint6.setShader(null);
            paint6.setColor(i18);
            t(path9, 146.0f, 73.0f, this.V, 40.0f);
            canvas.drawPath(path9, paint6);
            paint17.setColor(i2);
            float f32 = f30 * f31;
            OverlayTheme.i(canvas, "arrow_back", a(170.0f), b(93.0f), f32, paint17);
            wf0.b(canvas, this.F, false, this.Q, a(186.0f), b(93.0f));
            float f33 = 527.0f - this.W;
            paint6.setColor(i2);
            t(path9, f33, 73.0f, this.W, 40.0f);
            canvas.drawPath(path9, paint6);
            paint17.setColor(this.q0);
            float f34 = f33 + 16.0f;
            OverlayTheme.i(canvas, "check", a(f34 + 10.0f), b(93.0f), f32, paint17);
            wf0.b(canvas, this.G, false, this.R, a(f34 + f31 + 6.0f), b(93.0f));
            float f35 = this.V + 146.0f + 10.0f;
            float f36 = f33 - 10.0f;
            float f37 = (f36 - f35) * f30;
            String str2 = this.P;
            Paint paint18 = this.E;
            float fMeasureText = paint18.measureText(str2);
            if (f37 <= f15) {
                canvas3 = canvas;
            } else {
                float fMin = Math.min(1.0f, f37 / fMeasureText);
                float fA3 = a((f36 + f35) / 2.0f);
                canvas.save();
                canvas.scale(fMin, fMin, fA3, b(93.0f));
                wf0.b(canvas, paint18, false, this.P, fA3 - (fMeasureText / 2.0f), b(93.0f));
                canvas3 = canvas;
                canvas3.restore();
            }
            float fA4 = a(250.0f);
            float fB3 = b(229.0f);
            float f38 = f30 * 104.0f;
            canvas3.drawCircle(fA4, fB3, f38, this.s);
            canvas3.drawCircle(fA4, fB3, f38, this.t);
            paint6.setColor(OverlayTheme.b(this.z0, 1.0f - this.L0));
            canvas3.drawCircle(fA4, fB3, f38, paint6);
            double radians = Math.toRadians(this.J0);
            v(canvas3, a((((float) Math.sin(radians)) * this.K0 * 104.0f) + 250.0f), b(229.0f - ((((float) Math.cos(radians)) * this.K0) * 104.0f)));
            canvas3.save();
            d(path9, 370.0f, 125.0f, 157.0f, 144.0f, 12.0f);
            canvas3.clipPath(path9);
            rectF.set(a(370.0f), b(125.0f), a(527.0f), b(269.0f));
            paint6.setColor(i10);
            canvas3.drawRect(rectF, paint6);
            Bitmap bitmap2 = this.l;
            if (bitmap2 != null && !bitmap2.isRecycled() && this.l.getWidth() > 0 && this.l.getHeight() > 0) {
                float width = (223.0f * f30) / this.l.getWidth();
                int iMax = Math.max(1, Math.min(this.l.getWidth(), Math.round(rectF.width() / width)));
                int iMax2 = Math.max(1, Math.min(this.l.getHeight(), Math.round(rectF.height() / width)));
                int width2 = (this.l.getWidth() - iMax) / 2;
                int height = (this.l.getHeight() - iMax2) / 2;
                rect.set(width2, height, iMax + width2, iMax2 + height);
                canvas3.drawBitmap(this.l, rect, rectF, paint9);
            }
            int iSaveLayerAlpha2 = canvas3.saveLayerAlpha(rectF, Math.round((okVar.f / 100.0f) * 255.0f));
            Canvas canvas6 = canvas3;
            this.k.b(canvas6, okVar.c, rectF.centerX(), rectF.centerY(), f30 * 72.0f, okVar.n, okVar.g, okVar.h);
            canvas6.restoreToCount(iSaveLayerAlpha2);
            i(canvas6, 527.0f, 269.0f, 18.0f, 6.0f);
            k(canvas6, this.S, 384.0f, 133.0f);
            canvas6.restore();
            float fA5 = a(370.0f);
            float fB4 = b(279.0f);
            Paint paint19 = this.A;
            OverlayTheme.d(canvas6, paint19, this.T, fA5, pj.c(paint19, 0.992f, fB4));
            paint6.setColor(this.c0);
            d(path9, 370.0f, 297.3f, 157.0f, 36.0f, 8.0f);
            nkVar3 = this;
            path = path9;
            canvas6.drawPath(path, paint6);
            paint6.setColor(nkVar3.m0);
            canvas6.drawCircle(nkVar3.a(388.0f), nkVar3.b(315.3f), 9.0f * f30, paint6);
            paint6.setColor(okVar.n);
            canvas6.drawCircle(nkVar3.a(388.0f), nkVar3.b(315.3f), 8.0f * f30, paint6);
            canvas2 = canvas6;
            wf0.b(canvas2, nkVar3.H, true, String.format(Locale.US, "#%06X", Integer.valueOf(okVar.n & 16777215)), nkVar3.a(404.0f), nkVar3.b(315.3f));
            String str3 = Math.round(nkVar3.L0 * 100.0f) + "%";
            OverlayTheme.d(canvas2, paint19, nkVar3.U, nkVar3.a(146.0f), pj.c(paint19, 0.992f, nkVar3.b(345.0f)));
            float fA6 = nkVar3.a(527.0f);
            Paint paint20 = nkVar3.B;
            OverlayTheme.d(canvas2, paint20, str3, fA6 - paint20.measureText(str3), OverlayTheme.c(paint20, true, nkVar3.b(345.275f)));
            float f39 = nkVar3.J0;
            float[] fArr = nkVar3.I0;
            fArr[0] = f39;
            fArr[1] = nkVar3.K0;
            fArr[2] = 1.0f;
            int iHSVToColor = Color.HSVToColor(fArr);
            Paint paint21 = nkVar3.u;
            if (paint21.getShader() == null || iHSVToColor != nkVar3.D0) {
                nkVar3.D0 = iHSVToColor;
                f6 = 146.0f;
                f7 = 527.0f;
                paint21.setShader(new LinearGradient(nkVar3.a(146.0f), 0.0f, nkVar3.a(527.0f), 0.0f, nkVar3.z0, iHSVToColor, Shader.TileMode.CLAMP));
            } else {
                f6 = 146.0f;
                f7 = 527.0f;
            }
            rectF.set(nkVar3.a(f6), nkVar3.b(365.3f), nkVar3.a(f7), nkVar3.b(387.3f));
            canvas2.drawRoundRect(rectF, f23, f23, paint21);
            nkVar3.v(canvas2, nkVar3.a((nkVar3.L0 * f29) + 157.0f), nkVar3.b(376.3f));
        } else {
            canvas2 = canvas;
            path = path9;
        }
        float f40 = 123.0f;
        float fA7 = nkVar3.a(123.0f);
        float fB5 = nkVar3.b(456.0f);
        float f41 = 550.0f;
        float fA8 = nkVar3.a(550.0f);
        float fB6 = nkVar3.b(512.0f);
        int iSaveLayer = canvas2.saveLayer(fA7, fB5, fA8, fB6, null);
        int iH = nkVar3.h();
        int i20 = iH - 1;
        int i21 = 0;
        while (i21 < iH) {
            float f42 = f40;
            float f43 = f41;
            float f44 = (((i21 * 50.0f) + 131.0f) + 19.0f) - (nkVar3.P0 / f30);
            if (f44 + 30.0f < f42 || f44 - 30.0f > f43) {
                f2 = fA7;
                f3 = fB5;
                f4 = fA8;
                f5 = f15;
            } else {
                boolean z6 = i21 == i20;
                f2 = fA7;
                boolean z7 = nkVar3.H0;
                if (!z6) {
                    z7 = !z7 && i21 == okVar.d;
                }
                float f45 = z7 ? 6.0f : 4.0f;
                paint6.setColor(z7 ? i2 : nkVar3.k0);
                f3 = fB5;
                f4 = fA8;
                canvas2.drawCircle(nkVar3.a(f44), nkVar3.b(483.0f), (f45 + 19.0f) * f30, paint6);
                paint6.setColor(nkVar3.w0);
                canvas2.drawCircle(nkVar3.a(f44), nkVar3.b(483.0f), f30 * 21.0f, paint6);
                if (z6) {
                    canvas2.save();
                    canvas2.translate(nkVar3.a(f44), nkVar3.b(483.0f));
                    f5 = f15;
                    canvas2.drawCircle(f5, f5, f30 * 19.0f, nkVar3.r);
                    canvas2.restore();
                } else {
                    f5 = f15;
                    paint6.setColor(i21 == ok.o ? okVar.k : qk.g[i21]);
                    canvas2.drawCircle(nkVar3.a(f44), nkVar3.b(483.0f), f30 * 19.0f, paint6);
                }
            }
            i21++;
            f15 = f5;
            f40 = f42;
            f41 = f43;
            fA7 = f2;
            fA8 = f4;
            fB5 = f3;
        }
        float f46 = fA7;
        LinearGradient linearGradient = new LinearGradient(f46, 0.0f, fA8, 0.0f, new int[]{-16777216, -16777216, 0}, new float[]{0.0f, 0.88f, 1.0f}, Shader.TileMode.CLAMP);
        Paint paint22 = nkVar3.p;
        paint22.setShader(linearGradient);
        canvas2.drawRect(f46, fB5, fA8, fB6, paint22);
        paint22.setShader(null);
        canvas2.restoreToCount(iSaveLayer);
        paint16.setStrokeWidth(f30 * 1.5f);
        paint16.setColor(i19);
        nkVar3.r(path, 22.0f, 0.75f, 538.0f, 0.75f, 559.25f, 22.0f, 559.25f, 498.0f, 538.0f, 519.25f, 22.0f, 519.25f, 0.75f, 498.0f, 0.75f, 22.0f);
        path.close();
        canvas2.drawPath(path, paint16);
        paint16.setStrokeWidth(f30 * 3.0f);
        paint16.setColor(i2);
        nkVar3.r(path, 1.5f, 72.0f, 1.5f, 22.6f, 22.6f, 1.5f, 132.0f, 1.5f);
        canvas2.drawPath(path, paint16);
        nkVar3.r(path, 558.5f, 448.0f, 558.5f, 497.4f, 537.4f, 518.5f, 428.0f, 518.5f);
        canvas2.drawPath(path, paint16);
        paint6.setColor(i2);
        nkVar3.r(path, 430.0f, 0.0f, 520.0f, 0.0f, 512.0f, 6.0f, 438.0f, 6.0f);
        path.close();
        canvas2.drawPath(path, paint6);
        canvas2.restore();
        if (z4) {
            nkVar3.postInvalidateOnAnimation();
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float fB = b(0.0f);
        float fB2 = b(520.0f);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.B0 = new LinearGradient(0.0f, fB, 0.0f, fB2, this.s0, this.t0, tileMode);
        this.C0 = new LinearGradient(0.0f, b(59.0f), 0.0f, b(445.0f), this.u0, this.n0, tileMode);
        float fA = a(250.0f);
        float fB3 = b(229.0f);
        float fMax = Math.max(1.0f, this.h * 104.0f);
        SweepGradient sweepGradient = new SweepGradient(fA, fB3, this.a0, (float[]) null);
        Matrix matrix = new Matrix();
        matrix.setRotate(-90.0f, fA, fB3);
        sweepGradient.setLocalMatrix(matrix);
        this.s.setShader(sweepGradient);
        int i5 = this.y0;
        this.t.setShader(new RadialGradient(fA, fB3, fMax, i5, OverlayTheme.b(i5, 0.0f), tileMode));
        this.D0 = 0;
        this.u.setShader(null);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        VelocityTracker velocityTracker;
        float interpolation;
        float x;
        float f;
        if (!this.Y0) {
            int actionMasked = motionEvent.getActionMasked();
            OverScroller overScroller = this.N0;
            OverScroller overScroller2 = this.M0;
            if (actionMasked == 0) {
                this.S0 = n(motionEvent.getX(), motionEvent.getY());
                this.U0 = motionEvent.getX();
                this.V0 = motionEvent.getY();
                this.X0 = false;
                int i2 = this.S0;
                if (i2 == 2 || i2 == 3) {
                    if (i2 == 2) {
                        overScroller = overScroller2;
                    }
                    overScroller.forceFinished(true);
                    this.W0 = this.S0 == 2 ? this.O0 : this.P0;
                    VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
                    this.R0 = velocityTrackerObtain;
                    velocityTrackerObtain.addMovement(motionEvent);
                    return true;
                }
                boolean zP = p(i2);
                int i3 = this.S0;
                if (zP) {
                    u(i3, motionEvent.getX());
                    return true;
                }
                if (i3 == 13) {
                    x(motionEvent.getX(), motionEvent.getY());
                    return true;
                }
                if (i3 == 14) {
                    c(motionEvent.getX());
                    return true;
                }
                if (i3 == 8 && (i = this.T0) != 2) {
                    q(i);
                    postDelayed(this.Z0, 350L);
                }
            } else {
                if (actionMasked == 1) {
                    int i4 = this.S0;
                    ok okVar = this.i;
                    nk0 nk0Var = this.j;
                    if (i4 == 2 || i4 == 3) {
                        VelocityTracker velocityTracker2 = this.R0;
                        if (velocityTracker2 != null) {
                            velocityTracker2.addMovement(motionEvent);
                        }
                        if (!this.X0 || (velocityTracker = this.R0) == null) {
                            float f2 = this.h;
                            if (i4 == 2) {
                                float y = (((motionEvent.getY() - z()) + this.O0) / f2) - 14.0f;
                                int iFloor = (int) Math.floor(y / 80.0f);
                                float x2 = (motionEvent.getX() - y()) / f2;
                                if (y >= 0.0f && iFloor < qk.i && y - (iFloor * 80.0f) <= 72.0f && x2 >= 10.0f && x2 <= 102.0f && iFloor != okVar.c) {
                                    okVar.c = iFloor;
                                    invalidate();
                                    nk0Var.a(true);
                                }
                            } else {
                                float x3 = (((motionEvent.getX() - y()) + this.P0) / f2) - 131.0f;
                                int iFloor2 = (int) Math.floor(x3 / 50.0f);
                                if (x3 >= 0.0f && iFloor2 < h() && x3 - (iFloor2 * 50.0f) <= 38.0f) {
                                    if (iFloor2 == h() - 1) {
                                        int iB = (okVar.l ? okVar.k : okVar.b()) | (-16777216);
                                        float[] fArr = this.I0;
                                        Color.colorToHSV(iB, fArr);
                                        this.J0 = fArr[0];
                                        this.K0 = fArr[1];
                                        this.L0 = fArr[2];
                                        this.H0 = true;
                                        okVar.n = iB;
                                        okVar.m = true;
                                        invalidate();
                                        nk0Var.a(false);
                                    } else if (this.H0 || iFloor2 != okVar.d) {
                                        this.H0 = false;
                                        okVar.m = false;
                                        okVar.d = iFloor2;
                                        invalidate();
                                        nk0Var.a(true);
                                    }
                                }
                            }
                        } else {
                            velocityTracker.computeCurrentVelocity(1000);
                            if (i4 == 2) {
                                overScroller2.fling(0, Math.round(this.O0), 0, -Math.round(this.R0.getYVelocity()), 0, 0, 0, Math.round(s()));
                            } else {
                                overScroller.fling(Math.round(this.P0), 0, -Math.round(this.R0.getXVelocity()), 0, 0, Math.round(g()), 0, 0);
                            }
                            invalidate();
                        }
                    } else if (n(motionEvent.getX(), motionEvent.getY()) == i4) {
                        if (i4 == 1) {
                            if (!this.Y0) {
                                this.Y0 = true;
                                e(false);
                                m();
                                setPivotX(getWidth() / 2.0f);
                                setPivotY(getHeight() / 2.0f);
                                ViewPropertyAnimator interpolator = animate().alpha(0.0f).scaleX(0.97f).scaleY(0.97f).setDuration(160L).setInterpolator(AnimInterpolators.a);
                                Objects.requireNonNull(nk0Var);
                                interpolator.withEndAction(new y4(7, nk0Var)).start();
                            }
                        } else if (i4 == 4) {
                            if (this.H0) {
                                this.H0 = false;
                                okVar.m = false;
                            }
                            okVar.c = 2;
                            okVar.d = 8;
                            okVar.e = 10;
                            okVar.f = 100;
                            okVar.g = 0;
                            okVar.h = 0;
                            okVar.j = 0;
                            okVar.i = 0;
                            okVar.m = false;
                            invalidate();
                            nk0Var.a(true);
                        } else if (i4 == 5) {
                            boolean z = okVar.b;
                            okVar.b = !z;
                            if (this.G0 < 0) {
                                interpolation = this.F0;
                            } else {
                                float fE = td1.e((SystemClock.uptimeMillis() - this.G0) / 300.0f);
                                float f3 = this.E0;
                                interpolation = (AnimInterpolators.b.getInterpolation(fE) * (this.F0 - f3)) + f3;
                            }
                            this.E0 = interpolation;
                            this.F0 = !z ? 30.0f : 4.0f;
                            this.G0 = SystemClock.uptimeMillis();
                            invalidate();
                            nk0Var.a(true);
                        } else if (i4 == 11) {
                            e(false);
                        } else if (i4 == 12) {
                            e(true);
                        } else if (i4 == 8 && this.T0 == 2 && (okVar.i != 0 || okVar.j != 0)) {
                            okVar.j = 0;
                            okVar.i = 0;
                            invalidate();
                            nk0Var.a(true);
                        }
                    }
                    if (p(i4) || i4 == 8) {
                        nk0Var.a(true);
                    }
                    m();
                    return true;
                }
                if (actionMasked == 2) {
                    int i5 = this.S0;
                    if (i5 == 2 || i5 == 3) {
                        VelocityTracker velocityTracker3 = this.R0;
                        if (velocityTracker3 != null) {
                            velocityTracker3.addMovement(motionEvent);
                        }
                        if (this.S0 == 2) {
                            x = motionEvent.getY();
                            f = this.V0;
                        } else {
                            x = motionEvent.getX();
                            f = this.U0;
                        }
                        float f4 = x - f;
                        if (!this.X0 && Math.abs(f4) > this.Q0) {
                            this.X0 = true;
                        }
                        if (this.X0) {
                            if (this.S0 == 2) {
                                this.O0 = Math.max(0.0f, Math.min(s(), this.W0 - f4));
                            } else {
                                this.P0 = Math.max(0.0f, Math.min(g(), this.W0 - f4));
                            }
                            invalidate();
                            return true;
                        }
                    } else {
                        boolean zP2 = p(i5);
                        int i6 = this.S0;
                        if (zP2) {
                            u(i6, motionEvent.getX());
                            return true;
                        }
                        if (i6 == 13) {
                            x(motionEvent.getX(), motionEvent.getY());
                            return true;
                        }
                        if (i6 == 14) {
                            c(motionEvent.getX());
                            return true;
                        }
                    }
                } else if (actionMasked == 3) {
                    m();
                    return true;
                }
            }
        }
        return true;
    }

    public final void q(int i) {
        int i2;
        int i3 = -1;
        if (i == 1) {
            i2 = -1;
        } else {
            i2 = i == 3 ? 1 : 0;
        }
        if (i != 0) {
            i3 = i == 4 ? 1 : 0;
        }
        ok okVar = this.i;
        int iA = ok.a(okVar.i + i2, -99, 99);
        int iA2 = ok.a(okVar.j + i3, -99, 99);
        if (iA == okVar.i && iA2 == okVar.j) {
            return;
        }
        okVar.i = iA;
        okVar.j = iA2;
        invalidate();
        this.j.a(false);
    }

    public final void r(Path path, float... fArr) {
        path.reset();
        path.moveTo(a(fArr[0]), b(fArr[1]));
        for (int i = 2; i < fArr.length; i += 2) {
            path.lineTo(a(fArr[i]), b(fArr[i + 1]));
        }
    }

    public final float s() {
        int i = qk.i;
        return Math.max(0.0f, (((((i - 1) * 8.0f) + ((i * 72.0f) + 14.0f)) + 14.0f) - 520.0f) * this.h);
    }

    public final void t(Path path, float f, float f2, float f3, float f4) {
        path.reset();
        path.moveTo(a(f + 8.0f), b(f2));
        float f5 = f3 + f;
        path.lineTo(a(f5), b(f2));
        float f6 = f2 + f4;
        path.lineTo(a(f5 - 8.0f), b(f6));
        path.lineTo(a(f), b(f6));
        path.close();
    }

    public final void u(int i, float f) {
        float fA = a(382.0f);
        float fE = td1.e((f - fA) / (a(532.0f) - fA));
        ok okVar = this.i;
        if (i == 6) {
            int iRound = Math.round((fE * 20.0f) + 5.0f);
            if (iRound == okVar.e) {
                return;
            } else {
                okVar.e = iRound;
            }
        } else if (i == 7) {
            int iRound2 = Math.round((fE * 80.0f) + 20.0f);
            if (iRound2 == okVar.f) {
                return;
            } else {
                okVar.f = iRound2;
            }
        } else if (i == 9) {
            int iRound3 = Math.round(fE * 100.0f);
            if (iRound3 == okVar.g) {
                return;
            } else {
                okVar.g = iRound3;
            }
        } else {
            int iRound4 = Math.round(fE * 359.0f);
            if (iRound4 == okVar.h) {
                return;
            } else {
                okVar.h = iRound4;
            }
        }
        invalidate();
        this.j.a(false);
    }

    public final void v(Canvas canvas, float f, float f2) {
        float f3 = this.h;
        Paint paint = this.v;
        if (paint != null) {
            canvas.drawCircle(f, (2.0f * f3) + f2, f3 * 11.0f, paint);
        }
        int i = this.A0;
        Paint paint2 = this.m;
        paint2.setColor(i);
        canvas.drawCircle(f, f2, 12.0f * f3, paint2);
        paint2.setColor(this.y0);
        canvas.drawCircle(f, f2, 11.0f * f3, paint2);
        paint2.setColor(this.i.n);
        canvas.drawCircle(f, f2, f3 * 8.0f, paint2);
    }

    public final void w() {
        float f = this.J0;
        float[] fArr = this.I0;
        fArr[0] = f;
        fArr[1] = this.K0;
        fArr[2] = this.L0;
        int iHSVToColor = Color.HSVToColor(fArr);
        ok okVar = this.i;
        if (iHSVToColor == okVar.n) {
            invalidate();
            return;
        }
        okVar.n = iHSVToColor;
        invalidate();
        this.j.a(false);
    }

    public final void x(float f, float f2) {
        float fY = f - y();
        float f3 = this.h;
        float fZ = (((f2 - z()) / f3) - 229.0f) / 104.0f;
        double d = ((fY / f3) - 250.0f) / 104.0f;
        float fHypot = (float) Math.hypot(d, fZ);
        this.K0 = Math.min(1.0f, fHypot);
        if (fHypot > 0.0f) {
            this.J0 = (float) ((Math.toDegrees(Math.atan2(d, -fZ)) + 360.0d) % 360.0d);
        }
        w();
    }

    public final float y() {
        return getWidth() - (this.h * 600.0f);
    }

    public final float z() {
        return (getHeight() / 2.0f) - (this.h * 260.0f);
    }
}
