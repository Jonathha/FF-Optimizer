package com.example.ui.zayon;

import com.example.R;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Typeface;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/ml0.smali */
public final class ml0 extends View {
    public static final int[] T = {70, 30};
    public static final int[] U = {140, 100};
    public static final int[] V = {5, 5};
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
    public final String[] L;
    public final String M;
    public final String N;
    public final String O;
    public final String P;
    public final String Q;
    public int R;
    public int S;
    public final OverlayTheme h;
    public final qk0 i;
    public final dy2 j;
    public final float k;
    public final float l;
    public final float m;
    public boolean n;
    public final Paint o;
    public final Paint p;
    public final Paint q;
    public final Paint r;
    public final Paint s;
    public final Path t;
    public final Paint u;
    public final Paint v;
    public final Paint w;
    public final Paint x;
    public final Paint y;
    public final Paint z;

    public ml0(OverlayTheme ck0Var, dy2 dy2Var, qk0 qk0Var) {
        super(ck0Var.a);
        this.o = new Paint(1);
        Paint paint = new Paint(1);
        this.p = paint;
        this.q = new Paint(1);
        this.r = new Paint(1);
        this.s = new Paint(1);
        this.t = new Path();
        this.R = 0;
        this.h = ck0Var;
        this.i = qk0Var;
        this.j = dy2Var;
        float f = ck0Var.b;
        this.k = f;
        this.l = ck0Var.f / f;
        this.m = ck0Var.g / f;
        paint.setStyle(Paint.Style.STROKE);
        int iC = c(com.example.R.color.zy_accent);
        this.A = iC;
        int iC2 = c(com.example.R.color.zy_text_hi);
        this.B = iC2;
        int iC3 = c(com.example.R.color.zy_mc_dim);
        this.C = iC3;
        this.D = c(com.example.R.color.zy_mc_fill);
        this.E = c(com.example.R.color.zy_on_accent);
        this.F = c(com.example.R.color.zy_ov_hex);
        this.G = c(com.example.R.color.zy_accent_16);
        this.H = c(com.example.R.color.zy_accent_45);
        this.I = c(com.example.R.color.zy_accent_50);
        this.J = c(com.example.R.color.zy_mc_scrim);
        this.K = OverlayTheme.a(iC2, 0.07f);
        Typeface typeface = ck0Var.p;
        this.u = OverlayTheme.l(typeface, 10.0f, 0.22f, iC3, 1.0f);
        Typeface typeface2 = ck0Var.j;
        this.v = OverlayTheme.l(typeface2, 11.0f, 0.0f, iC2, 1.0f);
        this.w = OverlayTheme.l(typeface, 12.0f, 0.0f, iC, 1.0f);
        this.x = OverlayTheme.l(typeface2, 8.5f, 0.0f, iC3, 1.0f);
        Typeface typeface3 = ck0Var.o;
        this.y = OverlayTheme.l(typeface3, 9.0f, 0.16f, iC3, 1.0f);
        this.z = OverlayTheme.l(typeface3, 7.5f, 0.2f, iC3, 1.0f);
        Context context = ck0Var.a;
        this.L = new String[]{context.getString(com.example.R.string.tp_os_label_size), context.getString(com.example.R.string.tp_os_label_opacity)};
        this.M = context.getString(com.example.R.string.tp_os_title);
        this.N = context.getString(com.example.R.string.tp_os_haptic_title);
        this.O = context.getString(com.example.R.string.tp_os_haptic_sub);
        this.P = context.getString(com.example.R.string.tp_os_auto_saved);
        this.Q = context.getString(com.example.R.string.tp_os_preview);
    }

    public static boolean f(float f, float f2, float f3, float f4, float f5, float f6) {
        return f >= f3 && f <= f3 + f5 && f2 >= f4 && f2 <= f4 + f6;
    }

    public final Path a(float f, float f2, float f3, float f4, float f5) {
        Path path = this.t;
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
        dy2 dy2Var = this.j;
        int i = dy2Var.a;
        int i2 = dy2Var.b;
        boolean z = dy2Var.c;
        OverlayPanelController dl0Var = this.i.a;
        ((SharedPreferences) dl0Var.k.i).edit().putInt("ball_size", i).putInt("ball_opacity", i2).putBoolean("menu_haptic", z).apply();
        float f = dl0Var.C;
        float f2 = dl0Var.F / 2.0f;
        float f3 = f + f2;
        float f4 = f2 + dl0Var.D;
        float f5 = (i * 64.0f) / 100.0f;
        dl0Var.F = f5;
        dl0Var.G = i2 / 100.0f;
        float f6 = f5 / 2.0f;
        dl0Var.C = f3 - f6;
        dl0Var.D = f4 - f6;
        dl0Var.g();
        gp3 gp3Var = dl0Var.k;
        float f7 = dl0Var.C;
        ((SharedPreferences) gp3Var.i).edit().putFloat("ball_x", f7).putFloat("ball_y", dl0Var.D).putString("ball_dock", dl0Var.E).apply();
        dl0Var.d(dl0Var.d0());
    }

    public final int c(int i) {
        return HueShiftContextWrapper.a(getContext(), i);
    }

    public final void d(Canvas canvas, float f, float f2, String str, boolean z) {
        float f3 = f + 13.0f;
        int iSave = canvas.save();
        if (z) {
            canvas.scale(0.96f, 0.96f, f3, f2);
        }
        float f4 = f2 - 13.0f;
        Path path = this.t;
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
        int i = this.D;
        Paint paint = this.o;
        paint.setColor(i);
        canvas.drawPath(path, paint);
        Paint paint2 = this.q;
        paint2.setColor(this.B);
        OverlayTheme.i(canvas, str, f3, f2, 16.0f, paint2);
        canvas.restoreToCount(iSave);
    }

    public final int e(float f, float f2) {
        float f3 = this.l;
        float f4 = (f3 - 420.0f) / 2.0f;
        float fMax = Math.max(8.0f, (this.m - 252.0f) / 2.0f);
        if (!f(f, f2, f4, fMax, 420.0f, 252.0f)) {
            return 7;
        }
        if (f(f, f2, (((f4 + 420.0f) - 14.0f) - 26.0f) - 4.0f, fMax + 8.0f, 34.0f, 34.0f)) {
            return 1;
        }
        float f5 = ((f3 - 420.0f) / 2.0f) + 14.0f + 112.0f + 14.0f;
        for (int i = 0; i < 2; i++) {
            float f6 = (i * 55.0f) + 48.0f + fMax + 32.0f;
            this.S = i;
            float f7 = f6 - 17.0f;
            if (f(f, f2, f5 - 4.0f, f7, 34.0f, 34.0f)) {
                return 2;
            }
            if (f(f, f2, (266.0f + f5) - 30.0f, f7, 34.0f, 34.0f)) {
                return 3;
            }
            if (f(f, f2, f5 + 32.0f, f6 - 14.0f, 202.0f, 28.0f)) {
                return 4;
            }
        }
        float f8 = fMax + 48.0f;
        if (f(f, f2, f5, f8 + 110.0f, 266.0f, 44.0f)) {
            return 5;
        }
        return f(f, f2, (f4 + 14.0f) - 4.0f, (f8 + 154.0f) + 10.0f, this.y.measureText("RESET DEFAULT") + 30.0f, 28.0f) ? 6 : 0;
    }

    public final void g(int i, float f) {
        float f2 = ((this.l - 420.0f) / 2.0f) + 14.0f + 112.0f + 14.0f + 32.0f;
        int[] iArr = T;
        float f3 = iArr[i];
        float fMax = Math.max(0.0f, Math.min(1.0f, (f - f2) / 202.0f));
        int[] iArr2 = U;
        float fRound = Math.round((fMax * (iArr2[i] - iArr[i])) + f3);
        int[] iArr3 = V;
        int iMax = Math.max(iArr[i], Math.min(iArr2[i], Math.round(fRound / iArr3[i]) * iArr3[i]));
        dy2 dy2Var = this.j;
        if (i == 0) {
            dy2Var.a = iMax;
        } else {
            dy2Var.b = iMax;
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Path path;
        int i;
        Paint paint;
        ml0 ml0Var;
        canvas.save();
        float f = this.k;
        canvas.scale(f, f);
        int i2 = this.J;
        Paint paint2 = this.o;
        paint2.setColor(i2);
        canvas.drawRect(0.0f, 0.0f, this.l, this.m, paint2);
        Paint paint3 = paint2;
        float f2 = this.l;
        float f3 = (f2 - 420.0f) / 2.0f;
        float fMax = Math.max(8.0f, (this.m - 252.0f) / 2.0f);
        paint3.setColor(OverlayTheme.a(this.F, 0.96f));
        canvas.drawPath(a(f3, fMax, 420.0f, 252.0f, 12.0f), paint3);
        Paint paint4 = this.p;
        int i3 = this.H;
        paint4.setColor(i3);
        paint4.setStrokeWidth(1.0f);
        canvas.drawPath(a(f3 + 0.5f, fMax + 0.5f, 419.0f, 251.0f, 12.0f), paint4);
        float f4 = fMax + 14.0f + 11.0f;
        float f5 = f3 + 14.0f;
        Paint paint5 = this.q;
        int i4 = this.A;
        paint5.setColor(i4);
        OverlayTheme.i(canvas, "settings", f5 + 8.0f, f4, 16.0f, paint5);
        Paint paint6 = this.u;
        float f6 = 2.0f;
        OverlayTheme.d(canvas, paint6, this.M, f5 + 22.0f, OverlayTheme.c(paint6, true, pj.d(paint6, true, 2.0f, f4)));
        float f7 = (f3 + 420.0f) - 14.0f;
        float f8 = f7 - 26.0f;
        boolean z = this.R == 1;
        float f9 = f8 + 13.0f;
        int iSave = canvas.save();
        if (z) {
            canvas.scale(0.96f, 0.96f, f9, f4);
        }
        int i5 = this.D;
        paint3.setColor(i5);
        Paint paint7 = paint5;
        canvas.drawPath(a(f8, f4 - 11.0f, 26.0f, 22.0f, 5.0f), paint3);
        paint7.setColor(this.B);
        OverlayTheme.i(canvas, "close", f9, f4, 16.0f, paint7);
        canvas.restoreToCount(iSave);
        float f10 = fMax + 48.0f;
        Path pathA = a(f5, f10, 112.0f, 154.0f, 8.0f);
        paint3.setColor(i5);
        canvas.drawPath(pathA, paint3);
        int iSave2 = canvas.save();
        canvas.clipPath(pathA);
        paint3.setColor(this.K);
        float f11 = -154.0f;
        while (true) {
            path = this.t;
            if (f11 >= 112.0f) {
                break;
            }
            path.reset();
            float f12 = f5 + f11;
            float f13 = f10 + 154.0f;
            path.moveTo(f12, f13);
            float f14 = f12 + 7.0f;
            path.lineTo(f14, f13);
            path.lineTo(f14 + 154.0f, f10);
            path.lineTo(f12 + 154.0f, f10);
            path.close();
            canvas.drawPath(path, paint3);
            f11 += 14.0f;
        }
        canvas.restoreToCount(iSave2);
        dy2 dy2Var = this.j;
        float f15 = (dy2Var.a * 64.0f) / 100.0f;
        OverlayTheme ck0Var = this.h;
        float fMin = Math.min(96.0f, (f15 * ck0Var.e) / f);
        float f16 = 56.0f + f5;
        float f17 = (77.0f + f10) - 6.0f;
        float f18 = fMin / 2.0f;
        int iRound = Math.round(dy2Var.b * 2.55f);
        Canvas canvas2 = canvas;
        int iSaveLayerAlpha = canvas2.saveLayerAlpha((f16 - f18) - 1.0f, (f17 - f18) - 1.0f, f16 + f18 + 1.0f, f17 + f18 + 1.0f, iRound);
        paint3.setColor(ck0Var.z);
        canvas2.drawCircle(f16, f17, f18, paint3);
        ec.a(canvas2, this.h, f16, f17, (fMin * 38.0f) / 64.0f, 1.0f, this.s);
        canvas2.restoreToCount(iSaveLayerAlpha);
        Paint paint8 = this.z;
        String str = this.Q;
        float f19 = f10 + 154.0f;
        float f20 = 16.0f;
        OverlayTheme.d(canvas2, paint8, str, ((112.0f - paint8.measureText(str)) / 2.0f) + f5, OverlayTheme.c(paint8, true, f19 - 16.0f));
        float f21 = ((f2 - 420.0f) / 2.0f) + 14.0f + 112.0f + 14.0f;
        int i6 = 0;
        while (true) {
            i = this.E;
            paint = this.v;
            if (i6 >= 2) {
                break;
            }
            float f22 = f20;
            float f23 = (i6 * 55.0f) + f10;
            float f24 = f23 + 7.5f;
            float f25 = f19;
            String strM = b60.m(i6 == 0 ? dy2Var.a : dy2Var.b, "%", new StringBuilder());
            Paint paint9 = paint7;
            float f26 = f6;
            OverlayTheme.d(canvas2, paint, this.L[i6], f21, OverlayTheme.c(paint, false, pj.d(paint, false, f26, f24)));
            float f27 = f21 + 266.0f;
            Paint paint10 = this.w;
            OverlayTheme.d(canvas2, paint10, strM, f27 - paint10.measureText(strM), OverlayTheme.c(paint10, true, pj.d(paint10, true, f26, f24)));
            float f28 = f23 + 32.0f;
            boolean z2 = this.R == 2 && this.S == i6;
            int i7 = i6;
            Canvas canvas3 = canvas2;
            d(canvas3, f21, f28, "remove", z2);
            float f29 = f21;
            float f30 = f29 + 32.0f;
            int i8 = i7 == 0 ? dy2Var.a : dy2Var.b;
            int i9 = T[i7];
            float fMax2 = Math.max(0.0f, Math.min(1.0f, (i8 - i9) / (U[i7] - i9)));
            float f31 = f28 - 4.0f;
            path.reset();
            path.moveTo(f30 + 4.0f, f31);
            float f32 = f30 + 202.0f;
            path.lineTo(f32, f31);
            float f33 = f31 + 8.0f;
            path.lineTo(f32 - 4.0f, f33);
            path.lineTo(f30, f33);
            path.close();
            paint3.setColor(this.G);
            canvas3.drawPath(path, paint3);
            canvas3.save();
            canvas3.clipPath(path);
            paint3.setColor(i4);
            float f34 = (202.0f * fMax2) + f30;
            Paint paint11 = paint3;
            canvas3.drawRect(f30, f31, f34, f33, paint11);
            canvas3.restore();
            canvas3.save();
            canvas3.rotate(45.0f, f34, f28);
            Paint paint12 = this.r;
            paint12.setColor(i4);
            paint12.setShadowLayer(5.0f, 0.0f, 0.0f, this.I);
            canvas.drawRect(f34 - 6.0f, f28 - 6.0f, f34 + 6.0f, f28 + 6.0f, paint12);
            paint12.clearShadowLayer();
            paint4.setColor(i);
            paint4.setStrokeWidth(2.0f);
            canvas.drawRect(f34 - 5.0f, f28 - 5.0f, f34 + 5.0f, f28 + 5.0f, paint4);
            canvas.restore();
            d(canvas, f27 - 26.0f, f28, "add", this.R == 3 && this.S == i7);
            i6 = i7 + 1;
            canvas2 = canvas;
            f21 = f29;
            f20 = f22;
            paint7 = paint9;
            f6 = 2.0f;
            paint3 = paint11;
            f19 = f25;
        }
        float f35 = f21;
        float f36 = f19;
        float f37 = f20;
        Paint paint13 = paint3;
        Paint paint14 = paint7;
        Canvas canvas4 = canvas2;
        float f38 = f10 + 110.0f;
        OverlayTheme.d(canvas4, paint, this.N, f35, OverlayTheme.c(paint, false, pj.d(paint, false, 2.0f, f38 + 12.0f)));
        Paint paint15 = this.x;
        OverlayTheme.d(canvas4, paint15, this.O, f35, OverlayTheme.c(paint15, false, f38 + 22.0f));
        float f39 = (f35 + 266.0f) - 44.0f;
        float f40 = f38 + 17.0f;
        boolean z3 = dy2Var.c;
        boolean z4 = this.R == 5;
        float f41 = f39 + 22.0f;
        int iSave3 = canvas4.save();
        if (z4) {
            canvas4.scale(0.96f, 0.96f, f41, f40);
        }
        float f42 = f40 - 12.0f;
        paint13.setColor(z3 ? i4 : i5);
        canvas4.drawPath(a(f39, f42, 44.0f, 24.0f, 6.0f), paint13);
        if (z3) {
            ml0Var = this;
        } else {
            paint4.setColor(i3);
            paint4.setStrokeWidth(1.0f);
            ml0Var = this;
            canvas4.drawPath(ml0Var.a(f39 + 0.5f, f42 + 0.5f, 43.0f, 23.0f, 6.0f), paint4);
        }
        float f43 = z3 ? ((f39 + 44.0f) - 4.0f) - f37 : f39 + 4.0f;
        int iA = ml0Var.C;
        paint13.setColor(z3 ? i : iA);
        ml0 ml0Var2 = ml0Var;
        canvas4.drawPath(ml0Var.a(f43, f42 + 4.0f, 16.0f, 16.0f, 4.0f), paint13);
        canvas4.restoreToCount(iSave3);
        float f44 = f36 + 10.0f + 14.0f;
        if (dy2Var.a == 100 && dy2Var.b == 100 && dy2Var.c) {
            iA = OverlayTheme.a(iA, 0.4f);
        }
        boolean z5 = ml0Var2.R == 6;
        float f45 = f5 + 40.0f;
        int iSave4 = canvas4.save();
        if (z5) {
            canvas4.scale(0.96f, 0.96f, f45, f44);
        }
        paint14.setColor(iA);
        OverlayTheme.i(canvas4, "restart_alt", f5 + 7.0f, f44, 14.0f, paint14);
        Paint paint16 = ml0Var2.y;
        paint16.setColor(iA);
        OverlayTheme.d(canvas4, paint16, "RESET DEFAULT", f5 + 18.0f, OverlayTheme.c(paint16, true, pj.d(paint16, true, 2.0f, f44)));
        canvas4.restoreToCount(iSave4);
        String str2 = ml0Var2.P;
        OverlayTheme.d(canvas4, paint15, str2, f7 - paint15.measureText(str2), OverlayTheme.c(paint15, false, pj.d(paint15, false, 2.0f, f44)));
        canvas4.restore();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.n) {
            float x = motionEvent.getX();
            float f = this.k;
            float f2 = x / f;
            float y = motionEvent.getY() / f;
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                int iE = e(f2, y);
                this.R = iE;
                if (iE == 4) {
                    g(this.S, f2);
                }
                invalidate();
                return true;
            }
            if (actionMasked == 1) {
                int i = this.R;
                int i2 = this.S;
                this.R = 0;
                invalidate();
                if (i == 4) {
                    b();
                    return true;
                }
                if (i != 0 && e(f2, y) == i && (this.S == i2 || (i != 2 && i != 3))) {
                    if (i == 1 || i == 7) {
                        this.n = true;
                        OverlayPanelController dl0Var = this.i.a;
                        ml0 ml0Var = dl0Var.u0;
                        if (ml0Var != null) {
                            dl0Var.M(ml0Var);
                            dl0Var.u0 = null;
                            dl0Var.S();
                        }
                    } else {
                        dy2 dy2Var = this.j;
                        if (i == 2 || i == 3) {
                            int i3 = i2 == 0 ? dy2Var.a : dy2Var.b;
                            int[] iArr = V;
                            int iMax = Math.max(T[i2], Math.min(U[i2], i3 + (i == 3 ? iArr[i2] : -iArr[i2])));
                            if (i2 == 0) {
                                dy2Var.a = iMax;
                            } else {
                                dy2Var.b = iMax;
                            }
                            invalidate();
                            b();
                            return true;
                        }
                        if (i == 5) {
                            dy2Var.c = !dy2Var.c;
                            b();
                            xm.i(getContext(), new long[]{0, 12});
                            return true;
                        }
                        if (i == 6) {
                            if (dy2Var.a == 100 && dy2Var.b == 100 && dy2Var.c) {
                                return true;
                            }
                            dy2Var.a = 100;
                            dy2Var.b = 100;
                            dy2Var.c = true;
                            b();
                            return true;
                        }
                    }
                }
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    this.R = 0;
                    invalidate();
                    return true;
                }
            } else if (this.R == 4) {
                g(this.S, f2);
                return true;
            }
        }
        return true;
    }
}
