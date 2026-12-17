package com.example.ui.zayon;

import com.example.R;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import com.zayon.optimize.core.ZyCore;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/ic0.smali */
public final class ic0 extends View {
    public static final String[] w1 = {"touch_app", "autorenew", "looks_two", "pan_tool_alt"};
    public int[][] A;
    public final int A0;
    public boolean B;
    public final int B0;
    public boolean C;
    public final int C0;
    public final int D;
    public final int D0;
    public int E;
    public final int E0;
    public long F;
    public final int F0;
    public final Paint G;
    public final int G0;
    public final Paint H;
    public final int H0;
    public final Paint I;
    public final String[] I0;
    public final Paint J;
    public final String[] J0;
    public final Paint K;
    public final String K0;
    public final Path L;
    public final String L0;
    public final Paint M;
    public final String M0;
    public final Paint N;
    public final String N0;
    public final Paint O;
    public final String O0;
    public final Paint P;
    public final String P0;
    public final Paint Q;
    public final String Q0;
    public final Paint R;
    public final String R0;
    public final Paint S;
    public final String S0;
    public final Paint T;
    public final String T0;
    public final Paint U;
    public final String U0;
    public final Paint V;
    public final String V0;
    public final Paint W;
    public final String W0;
    public final String X0;
    public final String Y0;
    public final String Z0;
    public final Paint a0;
    public final String a1;
    public final Paint b0;
    public final String b1;
    public final Paint c0;
    public final String c1;
    public final Paint d0;
    public final String d1;
    public final Paint e0;
    public final String e1;
    public final Paint f0;
    public final String f1;
    public final Paint g0;
    public final String g1;
    public final OverlayTheme h;
    public final Paint h0;
    public final String h1;
    public final ok0 i;
    public final Paint i0;
    public final String i1;
    public final boolean j;
    public final Paint j0;
    public final String j1;
    public final c1 k;
    public final int k0;
    public final String k1;
    public boolean l;
    public final int l0;
    public final String l1;
    public final y4 m;
    public final int m0;
    public final String m1;
    public final float n;
    public final int n0;
    public int n1;
    public final float o;
    public final int o0;
    public int o1;
    public final float p;
    public final int p0;
    public float p1;
    public final float q;
    public final int q0;
    public float q1;
    public final float r;
    public final int r0;
    public float r1;
    public final float s;
    public final int s0;
    public float s1;
    public final float t;
    public final int t0;
    public boolean t1;
    public final ArrayList u;
    public final int u0;
    public OverlayMacroConfig PrivilegeStateListener;
    public OverlayMacroConfig v;
    public final int v0;
    public final int PrivilegeManager;
    public float w;
    public final int w0;
    public float x;
    public final int x0;
    public boolean y;
    public final int y0;
    public int z;
    public final int z0;

    /* JADX WARN: Illegal instructions before constructor call */
    public ic0(OverlayTheme ck0Var, ArrayList arrayList, int i, boolean z, ok0 ok0Var) {
        super(ck0Var.a);
        OverlayMacroConfig hl0Var;
        Context context = ck0Var.a;
        Typeface typeface = ck0Var.j;
        Typeface typeface2 = ck0Var.o;
        Typeface typeface3 = ck0Var.p;
        this.u = new ArrayList();
        int i2 = 2;
        this.D = ZyCore.premium() ? 8 : 2;
        this.F = -1L;
        boolean z2 = true;
        this.G = new Paint(1);
        this.H = new Paint(1);
        this.I = new Paint(1);
        this.J = new Paint(1);
        this.K = new Paint(1);
        this.L = new Path();
        int i3 = 0;
        this.n1 = 0;
        this.PrivilegeManager = ZyCore.premium() ? 10 : 50;
        this.h = ck0Var;
        this.E = i;
        this.i = ok0Var;
        this.j = z;
        this.k = z ? null : new c1(ck0Var);
        this.m = new y4(13, ok0Var);
        float f = ck0Var.b;
        this.n = f;
        float f2 = ck0Var.f / f;
        this.o = f2;
        float f3 = ck0Var.g / f;
        this.p = f3;
        float f4 = 8.0f;
        this.q = (ck0Var.h / f) + 8.0f;
        this.r = (f2 - 8.0f) - (ck0Var.i / f);
        this.s = 8.0f;
        this.t = f3 - 8.0f;
        this.I0 = new String[]{context.getString(com.example.R.string.tp_mc_mode_tap), context.getString(com.example.R.string.tp_mc_mode_repeat), context.getString(com.example.R.string.tp_mc_mode_double), context.getString(com.example.R.string.tp_mc_mode_release)};
        this.J0 = new String[]{context.getString(com.example.R.string.tp_mc_desc_tap), context.getString(com.example.R.string.tp_mc_desc_repeat), context.getString(com.example.R.string.tp_mc_desc_double), context.getString(com.example.R.string.tp_mc_desc_release)};
        this.K0 = context.getString(com.example.R.string.tp_mc_param_interval);
        this.L0 = context.getString(com.example.R.string.tp_mc_param_press_dur);
        this.M0 = context.getString(com.example.R.string.tp_mc_param_gap);
        this.N0 = context.getString(com.example.R.string.tp_mc_param_delay_release);
        this.O0 = context.getString(com.example.R.string.tp_mc_dep_interval);
        this.P0 = context.getString(com.example.R.string.tp_mc_dep_gap);
        this.Q0 = context.getString(com.example.R.string.tp_mc_range_locked);
        this.R0 = context.getString(com.example.R.string.tp_mc_range_dep);
        this.S0 = context.getString(com.example.R.string.tp_mc_dialog_title);
        this.T0 = context.getString(com.example.R.string.tp_mc_min_free);
        this.U0 = context.getString(com.example.R.string.tp_mc_limit_toast);
        this.V0 = context.getString(com.example.R.string.tp_mc_saved);
        this.W0 = context.getString(com.example.R.string.tp_mc_cancel);
        this.X0 = context.getString(com.example.R.string.tp_mc_save);
        this.Y0 = context.getString(com.example.R.string.tp_mc_preview);
        this.Z0 = context.getString(com.example.R.string.tp_mc_rate_repeat);
        this.a1 = context.getString(com.example.R.string.tp_mc_rate_double);
        this.b1 = context.getString(com.example.R.string.tp_mc_rate_release);
        this.c1 = context.getString(com.example.R.string.tp_mc_rate_tap);
        this.d1 = context.getString(com.example.R.string.tp_mc_hint_repeat);
        this.e1 = context.getString(com.example.R.string.tp_mc_hint_double);
        this.f1 = context.getString(com.example.R.string.tp_mc_hint_release);
        this.g1 = context.getString(com.example.R.string.tp_mc_hint_tap);
        this.h1 = String.format(Locale.US, context.getString(com.example.R.string.tp_mc_warn_fast), 30);
        this.i1 = context.getString(com.example.R.string.tp_mc_visibility);
        this.j1 = context.getString(com.example.R.string.tp_mc_size);
        this.k1 = context.getString(com.example.R.string.tp_mc_tag);
        this.l1 = context.getString(com.example.R.string.tp_mc_add_trigger);
        this.m1 = context.getString(com.example.R.string.tp_mc_set_target);
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            this.u.add(((OverlayMacroConfig) obj).a());
        }
        ArrayList arrayList2 = this.u;
        int size2 = arrayList2.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj2 = arrayList2.get(i5);
            i5++;
            f((OverlayMacroConfig) obj2);
        }
        ArrayList arrayList3 = this.u;
        int size3 = arrayList3.size();
        int i6 = 0;
        while (i6 < size3) {
            Object obj3 = arrayList3.get(i6);
            i6++;
            OverlayMacroConfig hl0Var2 = (OverlayMacroConfig) obj3;
            int i7 = i3;
            while (true) {
                int[][] iArr = hl0Var2.h;
                if (i7 < iArr.length) {
                    int i8 = i3;
                    while (i8 < i2) {
                        int i9 = i3;
                        gc0[] gc0VarArrX = x(iArr[i7], i7);
                        boolean z3 = z2;
                        int length = gc0VarArrX.length;
                        int i10 = i9;
                        while (i10 < length) {
                            float f5 = f4;
                            gc0 gc0Var = gc0VarArrX[i10];
                            int[] iArr2 = iArr[i7];
                            int i11 = gc0Var.b;
                            iArr2[i11] = Math.max(gc0Var.c, Math.min(gc0Var.d, iArr2[i11]));
                            i10++;
                            arrayList3 = arrayList3;
                            size3 = size3;
                            f4 = f5;
                        }
                        i8++;
                        i3 = i9;
                        z2 = z3;
                        i2 = 2;
                    }
                    i7++;
                    i2 = 2;
                }
            }
        }
        int i12 = i3;
        boolean z4 = z2;
        float f6 = f4;
        if (this.u.isEmpty()) {
            hl0Var = null;
        } else {
            ArrayList arrayList4 = this.u;
            hl0Var = (OverlayMacroConfig) arrayList4.get(arrayList4.size() - 1);
        }
        this.v = hl0Var;
        float f7 = this.q;
        float f8 = f7 + f6;
        float f9 = this.r;
        float f10 = (f9 - f6) - 330.0f;
        float f11 = ((f7 + f9) - 330.0f) / 2.0f;
        float f12 = this.s;
        float f13 = f12 + f6;
        float f14 = this.t;
        float f15 = (f14 - f6) - 267.5f;
        float[] fArr = new float[2];
        fArr[i12] = f10;
        fArr[z4 ? 1 : 0] = f13;
        float[] fArr2 = new float[2];
        fArr2[i12] = f8;
        fArr2[z4 ? 1 : 0] = f13;
        float[] fArr3 = new float[2];
        fArr3[i12] = f10;
        fArr3[z4 ? 1 : 0] = f15;
        float[] fArr4 = new float[2];
        fArr4[i12] = f8;
        fArr4[z4 ? 1 : 0] = f15;
        float[] fArr5 = new float[2];
        fArr5[i12] = f11;
        fArr5[z4 ? 1 : 0] = f13;
        float[] fArr6 = new float[2];
        fArr6[i12] = f11;
        fArr6[z4 ? 1 : 0] = f15;
        float[][] fArr7 = {fArr, fArr2, fArr3, fArr4, fArr5, fArr6};
        float f16 = Float.MAX_VALUE;
        int i13 = i12;
        while (true) {
            float fN = 0.0f;
            if (i13 >= 6) {
                a();
                Paint paint = this.H;
                Paint.Style style = Paint.Style.STROKE;
                paint.setStyle(style);
                this.K.setStyle(style);
                this.K.setStrokeWidth(1.0f);
                this.K.setPathEffect(new DashPathEffect(new float[]{4.0f, 4.0f}, 0.0f));
                int iH = h(com.example.R.color.zy_accent);
                this.k0 = iH;
                int iH2 = h(com.example.R.color.zy_text_hi);
                this.l0 = iH2;
                int iH3 = h(com.example.R.color.zy_mc_dim);
                this.m0 = iH3;
                int iH4 = h(com.example.R.color.zy_mc_mid);
                this.n0 = iH4;
                this.o0 = h(com.example.R.color.zy_mc_fill);
                int iH5 = h(com.example.R.color.zy_on_accent);
                this.p0 = iH5;
                int iH6 = h(com.example.R.color.zy_ov_hex);
                this.q0 = h(com.example.R.color.zy_mc_danger);
                this.r0 = h(com.example.R.color.zy_mc_danger_icon);
                this.s0 = h(com.example.R.color.zy_mc_scrim);
                this.A0 = h(com.example.R.color.zy_accent_06);
                this.t0 = h(com.example.R.color.zy_accent_12);
                this.u0 = h(com.example.R.color.zy_accent_14);
                this.v0 = h(com.example.R.color.zy_accent_16);
                this.w0 = h(com.example.R.color.zy_accent_18);
                this.x0 = h(com.example.R.color.zy_accent_25);
                this.y0 = h(com.example.R.color.zy_accent_45);
                this.z0 = h(com.example.R.color.zy_accent_50);
                this.B0 = OverlayTheme.a(iH2, 0.35f);
                this.C0 = OverlayTheme.a(iH2, 0.4f);
                this.E0 = OverlayTheme.a(iH6, 0.55f);
                this.D0 = OverlayTheme.a(iH6, 0.6f);
                this.F0 = OverlayTheme.a(iH6, 0.8f);
                this.G0 = OverlayTheme.a(iH6, 0.92f);
                this.H0 = OverlayTheme.a(iH6, 0.96f);
                int iH7 = h(com.example.R.color.zy_mc_count);
                this.M = OverlayTheme.l(typeface3, 10.0f, 0.22f, iH3, 1.0f);
                this.N = OverlayTheme.l(typeface2, 9.0f, 0.1f, iH7, 1.0f);
                this.O = OverlayTheme.l(typeface3, 10.0f, 0.14f, iH4, 1.0f);
                this.P = OverlayTheme.l(typeface3, 10.5f, 0.12f, iH2, 1.0f);
                this.Q = OverlayTheme.l(typeface2, f6, 0.1f, iH, 1.0f);
                this.R = OverlayTheme.l(typeface3, 11.0f, 0.0f, iH, 1.0f);
                this.S = OverlayTheme.l(typeface3, 15.0f, 0.06f, iH2, 1.0f);
                this.T = OverlayTheme.l(typeface2, 7.5f, 0.16f, iH, 1.0f);
                this.U = OverlayTheme.l(typeface3, 7.5f, 0.16f, iH, 1.0f);
                this.V = OverlayTheme.l(typeface3, 13.0f, 0.16f, iH2, 1.0f);
                this.W = OverlayTheme.l(typeface2, 9.0f, 0.14f, iH3, 1.0f);
                this.a0 = OverlayTheme.l(typeface3, 10.5f, 0.12f, iH4, 1.0f);
                this.b0 = OverlayTheme.l(typeface, 9.0f, 0.0f, iH3, 1.0f);
                this.c0 = OverlayTheme.l(typeface, 11.0f, 0.0f, iH2, 1.0f);
                this.d0 = OverlayTheme.l(typeface3, 12.0f, 0.0f, iH, 1.0f);
                this.e0 = OverlayTheme.l(typeface, 8.5f, 0.0f, iH3, 1.0f);
                this.f0 = OverlayTheme.l(typeface2, 8.0f, 0.14f, iH3, 1.0f);
                this.g0 = OverlayTheme.l(typeface, 8.5f, 0.0f, iH3, 1.0f);
                this.h0 = OverlayTheme.l(typeface2, 9.0f, 0.16f, iH3, 1.0f);
                this.i0 = OverlayTheme.l(typeface3, 11.0f, 0.16f, iH2, 1.0f);
                this.j0 = OverlayTheme.l(typeface3, 10.0f, 0.18f, iH5, 1.0f);
                return;
            }
            float[] fArr8 = fArr7[i13];
            float fE = e(fArr8[i12], f7, f9 - 330.0f);
            float fE2 = e(fArr8[z4 ? 1 : 0], f12, f14 - 267.5f);
            ArrayList arrayList5 = this.u;
            int size4 = arrayList5.size();
            int i14 = i12;
            while (i14 < size4) {
                Object obj4 = arrayList5.get(i14);
                i14++;
                float f17 = f7;
                OverlayMacroConfig hl0Var3 = (OverlayMacroConfig) obj4;
                float[][] fArr9 = fArr7;
                float f18 = f16;
                int i15 = i13;
                float fN2 = n(fE, fE2, hl0Var3.a, hl0Var3.b, hl0Var3.f / 2.0f) + fN;
                fN = hl0Var3.e ? n(fE, fE2, hl0Var3.c, hl0Var3.d + 6.0f, 26.0f) + fN2 : fN2;
                fArr7 = fArr9;
                f16 = f18;
                f7 = f17;
                i13 = i15;
            }
            float f19 = f7;
            float[][] fArr10 = fArr7;
            float f20 = f16;
            int i16 = i13;
            if (fN < f20) {
                this.w = fE;
                this.x = fE2;
                f16 = fN;
            } else {
                f16 = f20;
            }
            i13 = i16 + 1;
            fArr7 = fArr10;
            f7 = f19;
        }
    }

    public static void c(Canvas canvas, Paint paint, String str, float f, float f2) {
        OverlayTheme.d(canvas, paint, str, f - (paint.measureText(str) / 2.0f), f2);
    }

    public static float e(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f3, f));
    }

    public static boolean m(float f, float f2, float f3, float f4, float f5, float f6) {
        return f >= f3 && f <= f3 + f5 && f2 >= f4 && f2 <= f4 + f6;
    }

    public static float n(float f, float f2, float f3, float f4, float f5) {
        float f6 = 330.0f + f;
        float f7 = 267.5f + f2;
        float fHypot = (float) Math.hypot(f3 - e(f3, f, f6), f4 - e(f4, f2, f7));
        if (f3 <= f || f3 >= f6 || f4 <= f2 || f4 >= f7) {
            return Math.max(0.0f, (f5 + 6.0f) - fHypot);
        }
        return Math.min(Math.min(f3 - f, f6 - f3), Math.min(f4 - f2, f7 - f4)) + f5 + 6.0f;
    }

    public static float o(Paint paint, float f) {
        return OverlayTheme.c(paint, true, pj.d(paint, true, 2.0f, f));
    }

    public static int q(float f, float f2, Canvas canvas, boolean z) {
        int iSave = canvas.save();
        if (z) {
            canvas.scale(0.96f, 0.96f, f, f2);
        }
        return iSave;
    }

    public final void a() {
        for (int i = 0; i < 4; i++) {
            ArrayList arrayList = this.u;
            int size = arrayList.size();
            boolean zR = false;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                OverlayMacroConfig hl0Var = (OverlayMacroConfig) obj;
                zR |= r(hl0Var.a, hl0Var.b, hl0Var.f / 2.0f);
                if (hl0Var.e) {
                    zR |= r(hl0Var.c, hl0Var.d + 6.0f, 26.0f);
                }
            }
            if (!zR) {
                return;
            }
        }
    }

    public final void b(Canvas canvas, float f, float f2, float f3, float f4, float f5, int i) {
        Paint paint = this.G;
        paint.setColor(i);
        canvas.drawPath(d(f, f2, f3, f4, f5), paint);
    }

    public final Path d(float f, float f2, float f3, float f4, float f5) {
        Path path = this.L;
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

    public final void f(OverlayMacroConfig hl0Var) {
        float f = hl0Var.f / 2.0f;
        float f2 = hl0Var.a;
        float f3 = this.q;
        float f4 = this.r;
        hl0Var.a = e(f2, f3 + f, f4 - f);
        float f5 = hl0Var.b;
        float f6 = this.s;
        float f7 = this.t;
        hl0Var.b = e(f5, f6 + f, f7 - f);
        if (hl0Var.e) {
            hl0Var.c = e(hl0Var.c, f3 + 13.0f, f4 - 13.0f);
            hl0Var.d = e(hl0Var.d, f6 + 13.0f, f7 - 13.0f);
        }
    }

    public final void g(boolean z) {
        OverlayMacroConfig hl0Var;
        if (z && (hl0Var = this.v) != null) {
            hl0Var.g = this.z;
            for (int i = 0; i < 4; i++) {
                System.arraycopy(this.A[i], 0, this.v.h[i], 0, 2);
            }
        }
        this.y = false;
        this.A = null;
    }

    public final int h(int i) {
        return HueShiftContextWrapper.a(getContext(), i);
    }

    public final float i() {
        OverlayMacroConfig hl0Var = this.v;
        float f = this.r;
        float f2 = this.q;
        if (hl0Var != null) {
            float f3 = hl0Var.a;
            float f4 = this.o;
            if (f3 < f4 / 2.0f) {
                return e((f4 - 20.0f) - 460.0f, f2, f - 460.0f);
            }
        }
        return e(20.0f, f2, f - 460.0f);
    }

    public final void j(Canvas canvas, float f, float f2, String str, boolean z) {
        float f3 = f + 13.0f;
        int iQ = q(f3, f2, canvas, z);
        float f4 = f2 - 13.0f;
        Path path = this.L;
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
        int i = this.o0;
        Paint paint = this.G;
        paint.setColor(i);
        canvas.drawPath(path, paint);
        l(canvas, str, f3, f2, 16.0f, this.l0);
        canvas.restoreToCount(iQ);
    }

    public final int k(float f, float f2) {
        if (this.y) {
            float fI = i();
            float fMax = Math.max(this.s, Math.min(32.0f, (this.p - 296.0f) / 2.0f));
            if (!m(f, f2, fI, fMax, 460.0f, 296.0f)) {
                return 25;
            }
            if (m(f, f2, (460.0f + fI) - 40.0f, fMax + 8.0f, 36.0f, 36.0f)) {
                return 24;
            }
            for (int i = 0; i < 4; i++) {
                if (m(f, f2, fI + 14.0f, (i * 50.0f) + fMax + 50.0f, 150.0f, 44.0f)) {
                    this.o1 = i;
                    return 11;
                }
            }
            float f3 = 180.0f + fI;
            float f4 = fMax + 50.0f;
            int i2 = this.z;
            gc0[] gc0VarArrX = x(this.A[i2], i2);
            for (int i3 = 0; i3 < gc0VarArrX.length; i3++) {
                float f5 = f4 + 15.0f + 4.0f + 13.0f;
                this.o1 = i3;
                float f6 = f5 - 17.0f;
                if (m(f, f2, f3 - 4.0f, f6, 34.0f, 34.0f)) {
                    return 15;
                }
                if (m(f, f2, (266.0f + f3) - 30.0f, f6, 34.0f, 34.0f)) {
                    return 17;
                }
                if (m(f, f2, f3 + 32.0f, f5 - 14.0f, 202.0f, 28.0f)) {
                    return 19;
                }
                f4 = f5 + 13.0f + 4.0f + 11.049999f + 10.0f;
            }
            float f7 = ((fMax + 296.0f) - 14.0f) - 32.0f;
            if (m(f, f2, fI + 14.0f, f7, this.h0.measureText("RESET DEFAULT") + 8.0f, 32.0f)) {
                return 21;
            }
            if (m(f, f2, fI + 242.0f, f7, 92.0f, 32.0f)) {
                return 22;
            }
            return m(f, f2, fI + 342.0f, f7, 104.0f, 32.0f) ? 23 : 29;
        }
        float f8 = this.w;
        float f9 = this.x;
        float f10 = ((f - f8) / 1.25f) + f8;
        float f11 = ((f2 - f9) / 1.25f) + f9;
        if (m(f10, f11, f8, f9, 264.0f, 214.0f)) {
            float f12 = f9 + 10.0f;
            if (m(f10, f11, f8 + 192.0f, f12, 26.0f, 26.0f)) {
                return 1;
            }
            if (m(f10, f11, f8 + 224.0f, f12, 26.0f, 26.0f)) {
                return 2;
            }
            if (m(f10, f11, f8, f9, 188.0f, 38.0f)) {
                return 26;
            }
            float f13 = f8 + 14.0f;
            float f14 = f9 + 44.0f;
            if (m(f10, f11, f13, f14, 113.0f, 32.0f)) {
                return 3;
            }
            if (m(f10, f11, f8 + 137.0f, f14, 113.0f, 32.0f)) {
                return 4;
            }
            if (m(f10, f11, f13 - 6.0f, f9 + 184.0f, 212.0f, 28.0f)) {
                return 12;
            }
            if (this.v != null) {
                float f15 = f9 + 86.0f;
                if (m(f10, f11, f13, f15, 156.0f, 32.0f)) {
                    return 5;
                }
                if (m(f10, f11, f8 + 178.0f, f15, 32.0f, 32.0f)) {
                    return 6;
                }
                if (m(f10, f11, f8 + 218.0f, f15, 32.0f, 32.0f)) {
                    return 7;
                }
                float f16 = f9 + 140.0f;
                if (m(f10, f11, f13, f16, 28.0f, 28.0f)) {
                    return 8;
                }
                if (m(f10, f11, f8 + 182.0f, f16, 28.0f, 28.0f)) {
                    return 9;
                }
                if (m(f10, f11, f8 + 44.0f, f9 + 136.0f, 136.0f, 36.0f)) {
                    return 10;
                }
            }
        } else {
            ArrayList arrayList = this.u;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                OverlayMacroConfig hl0Var = (OverlayMacroConfig) arrayList.get(size);
                float f17 = hl0Var.f / 2.0f;
                float f18 = f - hl0Var.a;
                float f19 = f2 - hl0Var.b;
                if ((f19 * f19) + (f18 * f18) <= f17 * f17) {
                    this.PrivilegeStateListener = hl0Var;
                    return 27;
                }
            }
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                OverlayMacroConfig hl0Var2 = (OverlayMacroConfig) arrayList.get(size2);
                if (hl0Var2.e && m(f, f2, hl0Var2.c - 22.0f, hl0Var2.d - 22.0f, 44.0f, 44.0f)) {
                    this.PrivilegeStateListener = hl0Var2;
                    return 28;
                }
            }
        }
        return 0;
    }

    public final void l(Canvas canvas, String str, float f, float f2, float f3, int i) {
        Paint paint = this.I;
        paint.setColor(i);
        OverlayTheme.i(canvas, str, f, f2, f3, paint);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.m);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint;
        float f;
        float f2;
        Paint paint2;
        float f3;
        int i;
        float f4;
        String[] strArr;
        Canvas canvas2;
        int iSave;
        ic0 ic0Var;
        Paint paint3;
        OverlayTheme ck0Var;
        Canvas canvas3;
        int i2;
        float f5;
        int i3;
        float f6;
        String str;
        String str2;
        float f7;
        float f8;
        boolean z;
        OverlayTheme ck0Var2;
        Paint paint4;
        String str3;
        Canvas canvas4;
        Paint paint5;
        float f9;
        ArrayList arrayList;
        boolean z2;
        String str4;
        int iSaveLayerAlpha;
        char c;
        StringBuilder sb;
        int iIndexOf;
        int i4;
        OverlayMacroConfig hl0Var;
        int i5;
        canvas.save();
        float f10 = this.n;
        canvas.scale(f10, f10);
        boolean z3 = this.t1;
        float f11 = this.p;
        float f12 = 0.5f;
        float f13 = 8.0f;
        float f14 = this.o;
        Paint paint6 = this.K;
        if (z3 && ((i5 = this.n1) == 26 || i5 == 27 || i5 == 28)) {
            paint6.setColor(this.x0);
            canvas.drawRect(8.5f, 8.5f, (f14 - 8.0f) - 0.5f, (f11 - 8.0f) - 0.5f, paint6);
        }
        if (this.t1 && (((i4 = this.n1) == 28 || i4 == 27) && (hl0Var = this.PrivilegeStateListener) != null)) {
            float f15 = i4 == 28 ? hl0Var.c : hl0Var.a;
            float f16 = i4 == 28 ? hl0Var.d : hl0Var.b;
            paint6.setColor(this.C0);
            float f17 = f15;
            canvas.drawLine(f17, 0.0f, f17, this.p, paint6);
            canvas.drawLine(0.0f, f16, this.o, f16, paint6);
        }
        boolean z4 = this.y;
        Paint paint7 = this.G;
        if (z4) {
            paint7.setColor(this.s0);
            canvas.drawRect(0.0f, 0.0f, this.o, this.p, paint7);
            paint = paint7;
        } else {
            paint = paint7;
        }
        int iSaveLayerAlpha2 = this.j ? -1 : canvas.saveLayerAlpha(0.0f, 0.0f, this.o, this.p, 89);
        Canvas canvas5 = canvas;
        int iSaveLayerAlpha3 = canvas5.saveLayerAlpha(0.0f, 0.0f, this.o, this.p, Math.round((this.E / 100.0f) * 0.3f * 255.0f));
        ArrayList arrayList2 = this.u;
        int size = arrayList2.size();
        int i6 = 0;
        while (true) {
            f = f12;
            f2 = f13;
            paint2 = this.H;
            f3 = 13.0f;
            i = this.k0;
            if (i6 >= size) {
                break;
            }
            Object obj = arrayList2.get(i6);
            i6++;
            OverlayMacroConfig hl0Var2 = (OverlayMacroConfig) obj;
            if (hl0Var2.e) {
                paint.setColor(this.E0);
                canvas5.drawCircle(hl0Var2.c, hl0Var2.d, 13.0f, paint);
                paint2.setColor(i);
                paint2.setStrokeWidth(1.5f);
                canvas5.drawCircle(hl0Var2.c, hl0Var2.d, 12.25f, paint2);
                paint.setColor(i);
                canvas5.drawCircle(hl0Var2.c, hl0Var2.d, 3.0f, paint);
            }
            f12 = f;
            f13 = f2;
            size = size;
        }
        int i7 = 0;
        for (int size2 = arrayList2.size(); i7 < size2; size2 = size2) {
            Object obj2 = arrayList2.get(i7);
            i7++;
            float f18 = f3;
            OverlayMacroConfig hl0Var3 = (OverlayMacroConfig) obj2;
            float f19 = hl0Var3.f / 2.0f;
            paint.setColor(this.D0);
            canvas5.drawCircle(hl0Var3.a, hl0Var3.b, f19, paint);
            paint2.setColor(i);
            paint2.setStrokeWidth(2.0f);
            canvas5.drawCircle(hl0Var3.a, hl0Var3.b, f19 - 1.0f, paint2);
            f3 = f18;
        }
        float f20 = 2.0f;
        float f21 = f3;
        canvas5.restoreToCount(iSaveLayerAlpha3);
        int size3 = arrayList2.size();
        int i8 = 0;
        while (true) {
            f4 = 10.0f;
            if (i8 >= size3) {
                break;
            }
            int i9 = i8 + 1;
            OverlayMacroConfig hl0Var4 = (OverlayMacroConfig) arrayList2.get(i8);
            if (hl0Var4.e) {
                boolean z5 = hl0Var4 == this.v;
                if (z5) {
                    iSaveLayerAlpha = canvas5.save();
                    f9 = 2.0f;
                    z2 = true;
                    arrayList = arrayList2;
                    str4 = ", ";
                } else {
                    float f22 = hl0Var4.c;
                    z2 = true;
                    float f23 = hl0Var4.d;
                    str4 = ", ";
                    arrayList = arrayList2;
                    f9 = 2.0f;
                    iSaveLayerAlpha = canvas5.saveLayerAlpha(f22 - 40.0f, f23 - 24.0f, f22 + 40.0f, f23 + 40.0f, 128);
                }
                paint6.setColor(i);
                canvas5.drawCircle(hl0Var4.c, hl0Var4.d, 12.25f, paint6);
                if (z5 && this.t1 && this.n1 == 28) {
                    sb = new StringBuilder();
                    sb.append(Math.round(hl0Var4.c));
                    sb.append(str4);
                    iIndexOf = Math.round(hl0Var4.d);
                } else {
                    sb = new StringBuilder("TARGET ");
                    iIndexOf = arrayList.indexOf(hl0Var4) + 1;
                }
                c = 28;
                sb.append(iIndexOf);
                String string = sb.toString();
                Paint paint8 = this.U;
                float fMeasureText = paint8.measureText(string) + 10.0f;
                float f24 = hl0Var4.d + 22.0f;
                paint.setColor(this.F0);
                float f25 = hl0Var4.c;
                float f26 = fMeasureText / f9;
                Paint paint9 = paint;
                canvas5.drawRect(f25 - f26, f24, f25 + f26, f24 + 13.375f, paint9);
                canvas4 = canvas5;
                paint5 = paint9;
                c(canvas4, paint8, string, hl0Var4.c, OverlayTheme.c(paint8, z2, f24 + f9));
                canvas4.restoreToCount(iSaveLayerAlpha);
            } else {
                canvas4 = canvas5;
                size3 = size3;
                f11 = f11;
                f14 = f14;
                paint5 = paint;
                iSaveLayerAlpha2 = iSaveLayerAlpha2;
                f9 = 2.0f;
                arrayList = arrayList2;
            }
            paint = paint5;
            canvas5 = canvas4;
            arrayList2 = arrayList;
            f20 = f9;
            size3 = size3;
            i8 = i9;
            f11 = f11;
            f14 = f14;
            iSaveLayerAlpha2 = iSaveLayerAlpha2;
        }
        float f30 = f11;
        float f31 = f14;
        int i10 = iSaveLayerAlpha2;
        ArrayList arrayList3 = arrayList2;
        float f32 = f20;
        Canvas canvas6 = canvas5;
        Paint paint12 = paint;
        int size4 = arrayList3.size();
        int i11 = 0;
        while (true) {
            strArr = this.I0;
            if (i11 >= size4) {
                break;
            }
            Object obj3 = arrayList3.get(i11);
            int i12 = i11 + 1;
            OverlayMacroConfig hl0Var5 = (OverlayMacroConfig) obj3;
            float f33 = f32;
            boolean z6 = hl0Var5 == this.v;
            float f34 = hl0Var5.f / f33;
            int i13 = this.z0;
            int i14 = size4;
            if (z6) {
                int i15 = this.w0;
                Paint paint13 = this.J;
                paint13.setColor(i15);
                paint13.setShadowLayer(f4, 0.0f, 0.0f, i13);
                canvas6.drawCircle(hl0Var5.a, hl0Var5.b, f34 + 3.0f, paint13);
                paint13.clearShadowLayer();
            }
            paint6.setColor(z6 ? i : i13);
            canvas6.drawCircle(hl0Var5.a, hl0Var5.b, f34 - 1.0f, paint6);
            String str5 = "T" + (arrayList3.indexOf(hl0Var5) + 1);
            float f35 = hl0Var5.b - 12.25f;
            float f36 = hl0Var5.a;
            Paint paint14 = this.S;
            c(canvas6, paint14, str5, f36, pj.c(paint14, 0.79f, f35));
            String str6 = strArr[hl0Var5.g];
            Paint paint15 = this.T;
            float fMeasureText3 = paint15.measureText(str6);
            float f37 = hl0Var5.f * 0.78f;
            float fMin = hl0Var5.a - (Math.min(fMeasureText3, f37) / f33);
            float fC = pj.c(paint15, 0.79f, f35 + 17.0f);
            float fMeasureText4 = paint15.measureText(str6);
            if (fMeasureText4 <= f37) {
                OverlayTheme.d(canvas6, paint15, str6, fMin, fC);
            } else {
                float textSize = paint15.getTextSize();
                paint15.setTextSize((f37 * textSize) / fMeasureText4);
                OverlayTheme.d(canvas6, paint15, str6, fMin, fC);
                paint15.setTextSize(textSize);
            }
            f32 = f33;
            i11 = i12;
            size4 = i14;
            f4 = 10.0f;
        }
        float f38 = f32;
        boolean z7 = this.y;
        Paint paint16 = this.Q;
        Paint paint17 = this.c0;
        int i16 = this.y0;
        OverlayTheme ck0Var3 = this.h;
        if (z7) {
            float fI = i();
            float fMax = Math.max(this.s, Math.min(32.0f, (f30 - 296.0f) / f38));
            paint12.setColor(this.H0);
            Paint paint18 = paint17;
            OverlayTheme ck0Var4 = ck0Var3;
            canvas6.drawPath(d(fI, fMax, 460.0f, 296.0f, 16.0f), paint12);
            paint2.setColor(i16);
            paint2.setStrokeWidth(1.0f);
            ic0 ic0Var2 = this;
            canvas6.drawPath(ic0Var2.d(fI + 0.75f, fMax + 0.75f, 458.5f, 294.5f, 15.25f), paint2);
            float f39 = fMax + 14.0f + 12.0f;
            Locale locale = Locale.US;
            OverlayMacroConfig hl0Var6 = ic0Var2.v;
            String str7 = String.format(locale, ic0Var2.S0, hl0Var6 != null ? String.format(locale, "TRIGGER %02d", Integer.valueOf(arrayList3.indexOf(hl0Var6) + 1)) : "TRIGGER");
            float f40 = fI + 14.0f;
            Paint paint19 = ic0Var2.V;
            OverlayTheme.d(canvas6, paint19, str7, f40, o(paint19, f39));
            OverlayMacroConfig hl0Var7 = ic0Var2.v;
            String strConcat = "TARGET ".concat((hl0Var7 == null || !hl0Var7.e) ? "—" : Math.round(ic0Var2.v.c) + ", " + Math.round(ic0Var2.v.d));
            float fMeasureText5 = paint19.measureText(str7) + f40 + 10.0f;
            Paint paint20 = ic0Var2.W;
            OverlayTheme.d(canvas6, paint20, strConcat, fMeasureText5, o(paint20, f39));
            Canvas canvas7 = canvas;
            ic0Var2.l(canvas7, "close", ((fI + 460.0f) - 14.0f) - 10.0f, f39, 20.0f, ic0Var2.m0);
            float f41 = 50.0f;
            float f42 = fMax + 50.0f;
            int i17 = 0;
            while (true) {
                i2 = ic0Var2.l0;
                f5 = 9.0f;
                i3 = ic0Var2.o0;
                if (i17 >= 4) {
                    break;
                }
                float f43 = (i17 * 50.0f) + f42;
                boolean z8 = i17 == ic0Var2.z;
                float f44 = f43 + 22.0f;
                int iQ = q(fI + 89.0f, f44, canvas7, ic0Var2.n1 == 11 && ic0Var2.o1 == i17);
                if (z8) {
                    i3 = ic0Var2.u0;
                }
                Paint paint21 = paint16;
                float f45 = f40;
                ic0Var2.b(canvas7, f45, f43, 150.0f, 44.0f, 7.0f, i3);
                canvas7 = canvas;
                ic0Var2.l(canvas7, w1[i17], fI + 24.0f + 9.0f, f44, 18.0f, z8 ? i : ic0Var2.m0);
                float f46 = f44 - 12.512501f;
                if (!z8) {
                    i2 = ic0Var2.n0;
                }
                Paint paint22 = ic0Var2.a0;
                paint22.setColor(i2);
                float f47 = fI + 50.0f;
                OverlayTheme.d(canvas7, paint22, strArr[i17], f47, OverlayTheme.c(paint22, true, f46));
                OverlayTheme.d(canvas7, ic0Var2.b0, ic0Var2.J0[i17], f47, (((f46 + 13.125f) + f38) - 0.8999997f) + 8.9279995f);
                canvas7.restoreToCount(iQ);
                i17++;
                f40 = f45;
                paint16 = paint21;
            }
            Paint paint23 = paint16;
            float f48 = f40;
            int[][] iArr = ic0Var2.A;
            int i18 = ic0Var2.z;
            int[] iArr2 = iArr[i18];
            gc0[] gc0VarArrX = ic0Var2.x(iArr2, i18);
            float f49 = fI + 180.0f;
            float f50 = f42;
            int i19 = 0;
            while (true) {
                f6 = f41;
                if (i19 >= gc0VarArrX.length) {
                    break;
                }
                gc0 gc0Var = gc0VarArrX[i19];
                float f51 = f5;
                String str8 = (String) gc0Var.f;
                int i20 = i3;
                int i21 = gc0Var.b;
                int i22 = gc0Var.d;
                int i23 = gc0Var.e;
                float f52 = f48;
                int i24 = gc0Var.c;
                float f53 = f50;
                float f54 = f53 + 7.5f;
                int[] iArr3 = iArr2;
                gc0[] gc0VarArr = gc0VarArrX;
                OverlayTheme.d(canvas7, paint18, str8, f49, OverlayTheme.c(paint18, false, pj.d(paint18, false, f38, f54 + 1.0f)));
                String strM = b60.m(iArr3[i21], " ms", new StringBuilder());
                float f55 = f49 + 266.0f;
                Paint paint24 = ic0Var2.d0;
                float fMeasureText6 = f55 - paint24.measureText(strM);
                OverlayTheme.d(canvas7, paint24, strM, fMeasureText6, o(paint24, f54));
                boolean z9 = i24 > i23;
                if (!z9 || iArr3[i21] > i24) {
                    ck0Var2 = ck0Var4;
                    paint4 = paint23;
                } else {
                    int color = paint23.getColor();
                    String str9 = ic0Var2.T0;
                    paint4 = paint23;
                    float fMeasureText7 = paint4.measureText(str9) + 10.0f;
                    float f56 = (fMeasureText6 - 6.0f) - fMeasureText7;
                    float f57 = f54 - 6.0f;
                    Path path = ic0Var2.L;
                    path.reset();
                    path.moveTo(f56 + 4.0f, f57);
                    float f58 = f56 + fMeasureText7;
                    path.lineTo(f58, f57);
                    float f59 = f57 + 12.0f;
                    path.lineTo(f58 - 4.0f, f59);
                    path.lineTo(f56, f59);
                    path.close();
                    ck0Var2 = ck0Var4;
                    paint12.setColor(ck0Var2.J);
                    canvas7.drawPath(path, paint12);
                    paint4.setColor(ck0Var2.e0);
                    OverlayTheme.d(canvas7, paint4, str9, f56 + 5.0f, o(paint4, f54));
                    paint4.setColor(color);
                }
                float f60 = f53 + 15.0f + 4.0f + f21;
                int i25 = i19;
                float f61 = f49;
                ic0Var2.j(canvas7, f61, f60, "remove", ic0Var2.n1 == 15 && ic0Var2.o1 == i19);
                float fMax2 = Math.max(1, i22 - i23);
                Paint paint25 = paint4;
                boolean z10 = z9;
                Paint paint26 = paint18;
                int i26 = i2;
                w(canvas, f61 + 32.0f, f60, 202.0f, 8.0f, 4.0f, 12.0f, (iArr3[i21] - i23) / fMax2, z9 ? (i24 - i23) / fMax2 : 0.0f);
                canvas7 = canvas;
                j(canvas7, f55 - 26.0f, f60, "add", this.n1 == 17 && this.o1 == i25);
                if (z10) {
                    str3 = String.format(Locale.US, this.Q0, Integer.valueOf(i23), Integer.valueOf(i22), Integer.valueOf(i24));
                } else if (((String) gc0Var.g) != null) {
                    str3 = String.format(Locale.US, this.R0, Integer.valueOf(i24), Integer.valueOf(i22), (String) gc0Var.g);
                } else {
                    str3 = i24 + "–" + i22 + " ms";
                }
                float f62 = f60 + f21 + 4.0f;
                Paint paint27 = this.e0;
                OverlayTheme.d(canvas7, paint27, str3, f61, OverlayTheme.c(paint27, false, f62));
                f50 = f62 + 11.049999f + 10.0f;
                i19 = i25 + 1;
                ic0Var2 = this;
                ck0Var4 = ck0Var2;
                f49 = f61;
                paint18 = paint26;
                f41 = f6;
                f5 = f51;
                i2 = i26;
                f48 = f52;
                iArr2 = iArr3;
                gc0VarArrX = gc0VarArr;
                f42 = f42;
                paint23 = paint25;
                i3 = i20;
                f38 = 2.0f;
            }
            float f63 = f49;
            int i27 = i3;
            float f64 = f48;
            float f65 = f42;
            int i28 = i2;
            float f66 = f5;
            OverlayTheme ck0Var5 = ck0Var4;
            ic0 ic0Var3 = ic0Var2;
            float f67 = f65 + 188.0f;
            int[] iArr4 = ic0Var3.A[ic0Var3.z];
            ArrayList arrayList4 = new ArrayList();
            int i29 = ic0Var3.z;
            char c2 = 1;
            if (i29 == 1) {
                int i30 = 0;
                while (true) {
                    float f68 = i30;
                    if (f68 >= 600.0f) {
                        break;
                    }
                    float f69 = iArr4[c2];
                    float[] fArr = new float[2];
                    fArr[0] = f68;
                    fArr[c2] = f69;
                    arrayList4.add(fArr);
                    i30 += iArr4[0];
                    c2 = 1;
                }
                String str10 = String.format(Locale.US, ic0Var3.Z0, Float.valueOf(1000.0f / iArr4[0]));
                boolean z11 = iArr4[0] < 30;
                str = z11 ? ic0Var3.h1 : ic0Var3.d1;
                str2 = str10;
                f7 = 600.0f;
                f8 = 600.0f;
                z = z11;
            } else if (i29 == 2) {
                arrayList4.add(new float[]{0.0f, iArr4[1]});
                arrayList4.add(new float[]{iArr4[0], iArr4[1]});
                f8 = 120.0f;
                str2 = ic0Var3.a1;
                str = ic0Var3.e1;
                f7 = 600.0f;
                z = false;
            } else if (i29 != 3) {
                arrayList4.add(new float[]{0.0f, iArr4[0]});
                f8 = 300.0f;
                str2 = ic0Var3.c1;
                str = ic0Var3.g1;
                f7 = 600.0f;
                z = false;
            } else {
                float fMax3 = Math.max(600.0f, iArr4[0] + 250.0f + iArr4[1] + f6);
                arrayList4.add(new float[]{iArr4[0] + 250.0f, iArr4[1]});
                str2 = ic0Var3.b1;
                str = ic0Var3.f1;
                f7 = fMax3;
                z = false;
                f8 = 250.0f;
            }
            float f70 = f67 - 11.049999f;
            float f71 = f70 - 5.0f;
            float f72 = f71 - 18.0f;
            float f73 = (f72 - 5.0f) - 10.0f;
            String str11 = String.format(Locale.US, ic0Var3.Y0, str2);
            Paint paint28 = ic0Var3.f0;
            OverlayTheme.d(canvas7, paint28, str11, f63, OverlayTheme.c(paint28, true, f73));
            String str12 = Math.round(f7) + " ms";
            float f74 = f63 + 266.0f;
            OverlayTheme.d(canvas7, paint28, str12, f74 - paint28.measureText(str12), OverlayTheme.c(paint28, true, f73));
            paint12.setColor(ic0Var3.A0);
            canvas7.drawRect(f63, f72, f74, f71, paint12);
            paint12.setColor(ic0Var3.B0);
            canvas.drawRect((0.0f / f7) + f63, f72 + 7.0f, ((f8 * 266.0f) / f7) + f63, f72 + f66, paint12);
            paint12.setColor(i);
            int i31 = 0;
            for (int size5 = arrayList4.size(); i31 < size5; size5 = size5) {
                int i32 = i31 + 1;
                float[] fArr2 = (float[]) arrayList4.get(i31);
                float f75 = ((fArr2[0] * 266.0f) / f7) + f63;
                canvas.drawRect(f75, f72 + 3.0f, Math.min(f74, Math.max(2.0f, (fArr2[1] * 266.0f) / f7) + f75), f71 - 3.0f, paint12);
                i31 = i32;
            }
            Paint paint29 = ic0Var3.g0;
            int color2 = paint29.getColor();
            if (z) {
                paint29.setColor(ck0Var5.J);
            }
            OverlayTheme.d(canvas, paint29, str, f63, OverlayTheme.c(paint29, false, f70));
            paint29.setColor(color2);
            float f76 = ((fMax + 296.0f) - 14.0f) - 32.0f;
            float f77 = f76 + 16.0f;
            Paint paint30 = ic0Var3.h0;
            OverlayTheme.d(canvas, paint30, "RESET DEFAULT", f64, o(paint30, f77));
            float f78 = fI + 288.0f;
            int iQ2 = q(f78, f77, canvas, ic0Var3.n1 == 22);
            paint12.setColor(i27);
            canvas.drawRect(fI + 242.0f, f76, fI + 334.0f, f76 + 32.0f, paint12);
            Paint paint31 = ic0Var3.i0;
            paint31.setColor(i28);
            c(canvas, paint31, ic0Var3.W0, f78, o(paint31, f77));
            canvas.restoreToCount(iQ2);
            float f79 = fI + 394.0f;
            int iQ3 = q(f79, f77, canvas, ic0Var3.n1 == 23);
            ic0Var = ic0Var3;
            ic0Var.b(canvas, fI + 342.0f, f76, 104.0f, 32.0f, 9.0f, ic0Var3.k0);
            paint31.setColor(ic0Var.p0);
            c(canvas, paint31, ic0Var.X0, f79, o(paint31, f77));
            canvas.restoreToCount(iQ3);
            canvas3 = canvas;
            ck0Var = ck0Var5;
            paint3 = paint12;
            i = i;
        } else {
            int iSave2 = canvas6.save();
            canvas6.scale(1.25f, 1.25f, this.w, this.x);
            float f80 = this.w;
            float f81 = this.x;
            paint12.setColor(this.G0);
            canvas6.drawPath(d(f80, f81, 264.0f, 214.0f, 12.0f), paint12);
            paint2.setColor(i16);
            paint2.setStrokeWidth(1.0f);
            canvas6.drawPath(d(f80 + f, f81 + f, 263.0f, 213.0f, 12.0f), paint2);
            float f82 = f81 + 12.0f;
            float f83 = f82 + 11.0f;
            float f84 = f80 + 14.0f;
            l(canvas, "drag_indicator", f84 + f2, f83, 16.0f, this.m0);
            float f85 = f84 + 16.0f + 4.0f;
            Paint paint32 = this.M;
            OverlayTheme.d(canvas, paint32, "MACRO", f85, o(paint32, f83));
            StringBuilder sb2 = new StringBuilder();
            sb2.append(arrayList3.size());
            sb2.append("/");
            int i33 = this.D;
            sb2.append(i33);
            String string3 = sb2.toString();
            float fMeasureText8 = paint32.measureText("MACRO") + f85 + 4.0f;
            Paint paint33 = this.N;
            OverlayTheme.d(canvas, paint33, string3, fMeasureText8, o(paint33, f83));
            float f86 = f80 + 192.0f;
            float f87 = f80 + 224.0f;
            float f88 = f86 + f21;
            int iQ4 = q(f88, f83, canvas, this.n1 == 1);
            b(canvas, f86, f82, 26.0f, 22.0f, 5.0f, this.o0);
            l(canvas, "close", f88, f83, 16.0f, this.l0);
            canvas.restoreToCount(iQ4);
            float f89 = f87 + f21;
            int iQ5 = q(f89, f83, canvas, this.n1 == 2);
            b(canvas, f87, f82, 26.0f, 22.0f, 5.0f, this.k0);
            l(canvas, "check", f89, f83, 16.0f, this.p0);
            canvas.restoreToCount(iQ5);
            float f90 = f81 + 44.0f;
            z(f84, f90, canvas, "add", this.l1, !(arrayList3.size() >= i33), this.n1 == 3);
            float f91 = f80 + 137.0f;
            OverlayMacroConfig hl0Var8 = this.v;
            z(f91, f90, canvas, "my_location", this.m1, hl0Var8 != null && hl0Var8.e, this.n1 == 4);
            if (this.v == null) {
                iSave = canvas.saveLayerAlpha(f80, f81 + 86.0f, f80 + 264.0f, f81 + 214.0f, 89);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                iSave = canvas2.save();
            }
            int i34 = iSave;
            float f92 = f81 + 86.0f;
            float f93 = f92 + 16.0f;
            int iQ6 = q(f80 + 92.0f, f93, canvas2, this.n1 == 5);
            ic0Var = this;
            ic0Var.b(canvas2, f84, f92, 156.0f, 32.0f, 7.0f, this.t0);
            float f94 = f93 - 10.75f;
            OverlayMacroConfig hl0Var9 = ic0Var.v;
            String str13 = hl0Var9 != null ? String.format(Locale.US, "TRIGGER %02d", Integer.valueOf(arrayList3.indexOf(hl0Var9) + 1)) : "TRIGGER";
            float f95 = f80 + 26.0f;
            Paint paint34 = ic0Var.P;
            OverlayTheme.d(canvas2, paint34, str13, f95, pj.c(paint34, 0.79f, f94));
            OverlayMacroConfig hl0Var10 = ic0Var.v;
            if (hl0Var10 != null) {
                Locale locale2 = Locale.getDefault();
                int i35 = hl0Var10.g;
                String str14 = String.format(locale2, ic0Var.k1, strArr[i35], Integer.valueOf(hl0Var10.h[i35][0]));
                float fC2 = pj.c(paint16, 0.79f, f94 + 13.5f);
                float fMeasureText9 = paint16.measureText(str14);
                if (fMeasureText9 <= 122.0f) {
                    OverlayTheme.d(canvas2, paint16, str14, f95, fC2);
                } else {
                    float textSize2 = paint16.getTextSize();
                    paint16.setTextSize((122.0f * textSize2) / fMeasureText9);
                    OverlayTheme.d(canvas2, paint16, str14, f95, fC2);
                    paint16.setTextSize(textSize2);
                }
            }
            ic0Var.l(canvas2, "chevron_right", f80 + 156.0f, f93, 16.0f, ic0Var.m0);
            canvas2.restoreToCount(iQ6);
            float f96 = f80 + 194.0f;
            int iQ7 = q(f96, f93, canvas2, ic0Var.n1 == 6);
            ic0Var.b(canvas2, f80 + 178.0f, f92, 32.0f, 32.0f, 7.0f, OverlayTheme.a(ic0Var.q0, 0.16f));
            ic0Var.l(canvas, "delete", f96, f93, 17.0f, ic0Var.r0);
            canvas.restoreToCount(iQ7);
            float f97 = f80 + 234.0f;
            int iQ8 = q(f97, f93, canvas, ic0Var.n1 == 7);
            ic0Var.b(canvas, f80 + 218.0f, f92, 32.0f, 32.0f, 7.0f, ic0Var.o0);
            ic0Var.l(canvas, "settings", f97, f93, 17.0f, ic0Var.l0);
            canvas.restoreToCount(iQ8);
            OverlayTheme.d(canvas, paint17, ic0Var.j1, f84, OverlayTheme.c(paint17, false, pj.d(paint17, false, 2.0f, f81 + 131.0f)));
            float f98 = f81 + 140.0f;
            float f99 = f98 + 14.0f;
            float f100 = f80 + 28.0f;
            int iQ9 = q(f100, f99, canvas, ic0Var.n1 == 8);
            ic0Var.b(canvas, f84, f98, 28.0f, 28.0f, 6.0f, ic0Var.o0);
            ic0Var.l(canvas, "remove", f100, f99, 16.0f, ic0Var.l0);
            canvas.restoreToCount(iQ9);
            OverlayMacroConfig hl0Var11 = ic0Var.v;
            int i36 = hl0Var11 == null ? 56 : hl0Var11.f;
            paint3 = paint12;
            ck0Var = ck0Var3;
            ic0Var.w(canvas, f80 + 48.0f, f99, 128.0f, 6.0f, 3.0f, 11.0f, (i36 - 40) / 80.0f, 0.0f);
            float f101 = f80 + 196.0f;
            int iQ10 = q(f101, f99, canvas, ic0Var.n1 == 9);
            ic0Var.b(canvas, f80 + 182.0f, f98, 28.0f, 28.0f, 6.0f, ic0Var.o0);
            canvas3 = canvas;
            ic0Var.l(canvas3, "add", f101, f99, 16.0f, ic0Var.l0);
            canvas3.restoreToCount(iQ10);
            String str15 = i36 + "dp";
            float f102 = f80 + 250.0f;
            Paint paint35 = ic0Var.R;
            OverlayTheme.d(canvas3, paint35, str15, f102 - paint35.measureText(str15), o(paint35, f99));
            canvas3.restoreToCount(i34);
            OverlayTheme.d(canvas3, paint17, ic0Var.i1, f84, OverlayTheme.c(paint17, false, pj.d(paint17, false, 2.0f, f81 + 180.0f)));
            float f103 = f81 + 198.0f;
            ic0Var.w(canvas3, f84, f103, 200.0f, 6.0f, 3.0f, 11.0f, ic0Var.E / 100.0f, 0.0f);
            String strM2 = b60.m(ic0Var.E, "%", new StringBuilder());
            OverlayTheme.d(canvas3, paint35, strM2, f102 - paint35.measureText(strM2), o(paint35, f103));
            canvas3.restoreToCount(iSave2);
        }
        if (i10 >= 0) {
            canvas3.restoreToCount(i10);
            ic0Var.k.b(f31 / 2.0f, f30 / 2.0f, canvas3, ic0Var.l);
        }
        boolean z12 = ic0Var.B;
        Paint paint36 = ic0Var.j0;
        if (z12) {
            String str16 = ic0Var.V0;
            float fMeasureText10 = paint36.measureText(str16) + 28.0f;
            float f104 = (f31 / 2.0f) - (fMeasureText10 / 2.0f);
            Paint paint37 = paint3;
            paint37.setColor(i);
            float f105 = f104 + fMeasureText10;
            Canvas canvas8 = canvas3;
            canvas8.drawRect(f104, 14.0f, f105, 40.5f, paint37);
            canvas3 = canvas8;
            OverlayTheme.d(canvas3, paint36, str16, f104 + 14.0f, OverlayTheme.c(paint36, true, 21.0f));
        } else {
            Paint paint38 = paint3;
            if (ic0Var.F >= 0 && SystemClock.uptimeMillis() - ic0Var.F < 1600) {
                String str17 = ic0Var.U0;
                float fMeasureText11 = paint36.measureText(str17) + 28.0f;
                float f106 = (f31 / 2.0f) - (fMeasureText11 / 2.0f);
                OverlayTheme ck0Var6 = ck0Var;
                paint38.setColor(ck0Var6.J);
                float f107 = f106 + fMeasureText11;
                Canvas canvas9 = canvas3;
                canvas9.drawRect(f106, 14.0f, f107, 40.5f, paint38);
                canvas3 = canvas9;
                int color3 = paint36.getColor();
                paint36.setColor(ck0Var6.e0);
                OverlayTheme.d(canvas3, paint36, str17, f106 + 14.0f, OverlayTheme.c(paint36, true, 21.0f));
                paint36.setColor(color3);
            }
        }
        canvas3.restore();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.C) {
            float x = motionEvent.getX();
            float f = this.n;
            float f2 = x / f;
            float y = motionEvent.getY() / f;
            boolean z = this.j;
            float f3 = this.p;
            float f4 = this.o;
            ok0 ok0Var = this.i;
            int i = 0;
            if (z) {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    this.t1 = false;
                    this.PrivilegeStateListener = null;
                    int iK = k(f2, y);
                    this.n1 = iK;
                    this.p1 = f2;
                    this.q1 = y;
                    if (iK == 26) {
                        this.r1 = this.w;
                        this.s1 = this.x;
                    } else if (iK == 27 || iK == 28) {
                        OverlayMacroConfig hl0Var = this.PrivilegeStateListener;
                        this.v = hl0Var;
                        this.r1 = iK == 27 ? hl0Var.a : hl0Var.c;
                        this.s1 = iK == 27 ? hl0Var.b : hl0Var.d;
                    } else if (iK == 10) {
                        u(v(f2));
                    } else if (iK == 12) {
                        s(f2);
                    } else if (iK == 19) {
                        p(this.o1, f2);
                    }
                    invalidate();
                    return true;
                }
                if (actionMasked == 1) {
                    int i2 = this.n1;
                    int i3 = this.o1;
                    this.n1 = 0;
                    boolean z2 = this.t1;
                    this.t1 = false;
                    if (i2 != 0 && i2 < 26 && i2 != 10 && i2 != 12 && i2 != 19 && i2 != 29 && k(f2, y) == i2 && ((i2 != 11 && i2 != 15 && i2 != 17) || this.o1 == i3)) {
                        if (i2 == 11) {
                            this.z = i3;
                        } else if (i2 == 15) {
                            y(i3, -1);
                        } else if (i2 != 17) {
                            ArrayList arrayList = this.u;
                            switch (i2) {
                                case 1:
                                    if (!this.C) {
                                        this.C = true;
                                        ok0Var.a.k();
                                    }
                                    break;
                                case 2:
                                    if (!this.C) {
                                        this.B = true;
                                        this.C = true;
                                        ArrayList arrayList2 = new ArrayList();
                                        int size = arrayList.size();
                                        int i4 = 0;
                                        while (i4 < size) {
                                            Object obj = arrayList.get(i4);
                                            i4++;
                                            arrayList2.add(((OverlayMacroConfig) obj).a());
                                        }
                                        int i5 = this.E;
                                        OverlayPanelController dl0Var = ok0Var.a;
                                        dl0Var.k.i0(arrayList2);
                                        ((SharedPreferences) dl0Var.k.i).edit().putInt("macro_opacity", Math.max(0, Math.min(100, i5))).apply();
                                        kc0 kc0Var = dl0Var.q0;
                                        if (kc0Var != null) {
                                            ArrayList arrayList3 = (ArrayList) kc0Var.g;
                                            arrayList3.clear();
                                            arrayList3.addAll(arrayList2);
                                            kc0Var.d = i5;
                                            kc0Var.c();
                                            kc0Var.b();
                                        }
                                        r41 r41Var = dl0Var.s;
                                        ArrayList arrayList4 = r41Var.f;
                                        arrayList4.clear();
                                        arrayList4.addAll(arrayList2);
                                        r41Var.d();
                                        invalidate();
                                        postDelayed(this.m, 700L);
                                    }
                                    break;
                                case 3:
                                    int size2 = arrayList.size();
                                    int i6 = this.D;
                                    if (size2 < i6) {
                                        int size3 = arrayList.size();
                                        OverlayMacroConfig hl0Var2 = new OverlayMacroConfig();
                                        hl0Var2.g = 1;
                                        hl0Var2.a = (((size3 * 70.0f) + 200.0f) * f4) / 800.0f;
                                        hl0Var2.b = ((230.0f - ((size3 % 2) * 60.0f)) * f3) / 360.0f;
                                        f(hl0Var2);
                                        arrayList.add(hl0Var2);
                                        this.v = hl0Var2;
                                        a();
                                    } else if (i6 < 8) {
                                        this.F = SystemClock.uptimeMillis();
                                        invalidate();
                                        postInvalidateDelayed(1620L);
                                    }
                                    break;
                                case 4:
                                    OverlayMacroConfig hl0Var3 = this.v;
                                    if (hl0Var3 != null) {
                                        if (hl0Var3.e) {
                                            hl0Var3.e = false;
                                        } else {
                                            hl0Var3.e = true;
                                            hl0Var3.c = hl0Var3.a + 80.0f;
                                            hl0Var3.d = hl0Var3.b - 50.0f;
                                            f(hl0Var3);
                                        }
                                        a();
                                    }
                                    break;
                                case 5:
                                case 7:
                                    OverlayMacroConfig hl0Var4 = this.v;
                                    if (hl0Var4 != null) {
                                        this.y = true;
                                        this.z = hl0Var4.g;
                                        this.A = OverlayMacroConfig.b(hl0Var4.h);
                                        int i7 = 0;
                                        while (true) {
                                            int[][] iArr = this.A;
                                            if (i7 < iArr.length) {
                                                int[] iArr2 = iArr[i7];
                                                for (int i8 = 0; i8 < 2; i8++) {
                                                    for (gc0 gc0Var : x(iArr2, i7)) {
                                                        int i9 = gc0Var.b;
                                                        iArr2[i9] = Math.max(gc0Var.c, Math.min(gc0Var.d, iArr2[i9]));
                                                    }
                                                }
                                                i7++;
                                            }
                                        }
                                    }
                                    break;
                                case 6:
                                    OverlayMacroConfig hl0Var5 = this.v;
                                    if (hl0Var5 != null) {
                                        arrayList.remove(hl0Var5);
                                        this.v = arrayList.isEmpty() ? null : (OverlayMacroConfig) arrayList.get(arrayList.size() - 1);
                                    }
                                    break;
                                case 8:
                                    OverlayMacroConfig hl0Var6 = this.v;
                                    if (hl0Var6 != null) {
                                        u(hl0Var6.f - 4);
                                    }
                                    break;
                                case 9:
                                    OverlayMacroConfig hl0Var7 = this.v;
                                    if (hl0Var7 != null) {
                                        u(hl0Var7.f + 4);
                                    }
                                    break;
                                default:
                                    switch (i2) {
                                        case 21:
                                            int i10 = this.z;
                                            System.arraycopy(OverlayMacroConfig.i[i10], 0, this.A[i10], 0, 2);
                                            break;
                                        case 22:
                                        case 24:
                                        case 25:
                                            g(false);
                                            break;
                                        case 23:
                                            g(true);
                                            break;
                                    }
                                    break;
                            }
                        } else {
                            y(i3, 1);
                        }
                        invalidate();
                    }
                    if (z2 || i2 != 0) {
                        invalidate();
                        return true;
                    }
                } else if (actionMasked == 2) {
                    float f5 = f2 - this.p1;
                    float f6 = y - this.q1;
                    int i11 = this.n1;
                    if (i11 == 10) {
                        u(v(f2));
                        return true;
                    }
                    if (i11 == 12) {
                        s(f2);
                        return true;
                    }
                    if (i11 == 19) {
                        p(this.o1, f2);
                        return true;
                    }
                    if (i11 == 26 || i11 == 27 || i11 == 28) {
                        if (!this.t1 && Math.hypot(f5, f6) > 3.0d) {
                            this.t1 = true;
                        }
                        if (this.t1) {
                            int i12 = this.n1;
                            float f7 = this.t;
                            float f8 = this.s;
                            float f9 = this.r;
                            float f10 = this.q;
                            if (i12 == 26) {
                                this.w = Math.round(e(this.r1 + f5, f10, f9 - 330.0f));
                                this.x = Math.round(e(this.s1 + f6, f8, f7 - 267.5f));
                            } else {
                                OverlayMacroConfig hl0Var8 = this.PrivilegeStateListener;
                                if (i12 == 27) {
                                    float f11 = hl0Var8.f / 2.0f;
                                    hl0Var8.a = Math.round(e(this.r1 + f5, f10 + f11, f9 - f11));
                                    this.PrivilegeStateListener.b = Math.round(e(this.s1 + f6, f8 + f11, f7 - f11));
                                } else {
                                    hl0Var8.c = Math.round(e(this.r1 + f5, f10 + 13.0f, f9 - 13.0f));
                                    this.PrivilegeStateListener.d = Math.round(e(this.s1 + f6, f8 + 13.0f, f7 - 13.0f));
                                }
                            }
                            a();
                            invalidate();
                            return true;
                        }
                    }
                } else if (actionMasked == 3) {
                    this.n1 = 0;
                    this.t1 = false;
                    invalidate();
                    return true;
                }
            } else {
                int actionMasked2 = motionEvent.getActionMasked();
                boolean zC = com.example.ui.zayon.c1.c(f2, y, f4 / 2.0f, f3 / 2.0f);
                if (actionMasked2 == 0) {
                    this.l = zC;
                    if (!zC && k(f2, y) == 1) {
                        i = 1;
                    }
                    this.n1 = i;
                    if (!this.l && i == 0) {
                        OverlayPanelController dl0Var2 = ok0Var.a;
                        dl0Var2.X(2, dl0Var2.a.getString(com.example.R.string.hd_need_access));
                    }
                    invalidate();
                    return true;
                }
                if (actionMasked2 == 1) {
                    boolean z3 = this.l;
                    boolean z4 = this.n1 == 1;
                    this.l = false;
                    this.n1 = 0;
                    invalidate();
                    if (z3 && zC) {
                        ok0Var.a.G();
                        return true;
                    }
                    if (z4 && k(f2, y) == 1 && !this.C) {
                        this.C = true;
                        ok0Var.a.k();
                        return true;
                    }
                } else if (actionMasked2 == 3) {
                    this.l = false;
                    this.n1 = 0;
                    invalidate();
                    return true;
                }
            }
        }
        return true;
    }

    public final void p(int i, float f) {
        int i2 = this.z;
        gc0 gc0Var = x(this.A[i2], i2)[i];
        float fI = i() + 180.0f + 32.0f;
        int i3 = gc0Var.b;
        int i4 = gc0Var.e;
        t(i3, Math.round((e((f - fI) / 202.0f, 0.0f, 1.0f) * (gc0Var.d - i4)) + i4));
    }

    public final boolean r(float f, float f2, float f3) {
        float f4;
        float f5;
        if (n(this.w, this.x, f, f2, f3) <= 0.0f) {
            return false;
        }
        float f6 = this.w;
        float f7 = this.x;
        float f8 = (165.0f + f6) - f;
        float f9 = (133.75f + f7) - f2;
        float f10 = f8 >= 0.0f ? ((f + f3) + 6.0f) - f6 : (f6 + 330.0f) - ((f - f3) - 6.0f);
        float f11 = f9 >= 0.0f ? ((f2 + f3) + 6.0f) - f7 : (f7 + 267.5f) - ((f2 - f3) - 6.0f);
        if (f10 <= f11) {
            f5 = f8 >= 0.0f ? f10 : -f10;
            f4 = 0.0f;
        } else {
            f4 = f9 >= 0.0f ? f11 : -f11;
            f5 = 0.0f;
        }
        float f12 = this.r;
        float f13 = this.q;
        this.w = Math.round(e(f6 + f5, f13, f12 - 330.0f));
        float f14 = this.x + f4;
        float f15 = this.t;
        float f16 = this.s;
        float fRound = Math.round(e(f14, f16, f15 - 267.5f));
        this.x = fRound;
        float f17 = this.w;
        if (f17 == f6 && fRound == f7) {
            if (f5 != 0.0f) {
                if (f9 < 0.0f) {
                    f11 = -f11;
                }
                this.x = Math.round(e(fRound + f11, f16, f15 - 267.5f));
            } else {
                if (f8 < 0.0f) {
                    f10 = -f10;
                }
                this.w = Math.round(e(f17 + f10, f13, f12 - 330.0f));
            }
        }
        return (this.w == f6 && this.x == f7) ? false : true;
    }

    public final void s(float f) {
        this.E = Math.round(e((((f - this.w) / 1.25f) - 14.0f) / 200.0f, 0.0f, 1.0f) * 100.0f);
        invalidate();
    }

    public final void t(int i, int i2) {
        int[] iArr = this.A[this.z];
        iArr[i] = i2;
        for (int i3 = 0; i3 < 2; i3++) {
            for (gc0 gc0Var : x(iArr, this.z)) {
                int i4 = gc0Var.b;
                iArr[i4] = Math.max(gc0Var.c, Math.min(gc0Var.d, iArr[i4]));
            }
        }
        invalidate();
    }

    public final void u(float f) {
        OverlayMacroConfig hl0Var = this.v;
        if (hl0Var == null) {
            return;
        }
        hl0Var.f = Math.round(e(f, 40.0f, 120.0f));
        f(this.v);
        a();
        invalidate();
    }

    public final float v(float f) {
        return (e((((f - this.w) / 1.25f) - 48.0f) / 128.0f, 0.0f, 1.0f) * 80.0f) + 40.0f;
    }

    public final void w(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        float fE = e(f7, 0.0f, 1.0f);
        float f9 = f2 - (f4 / 2.0f);
        Path path = this.L;
        path.reset();
        path.moveTo(f + f5, f9);
        float f10 = f + f3;
        path.lineTo(f10, f9);
        float f11 = f9 + f4;
        path.lineTo(f10 - f5, f11);
        path.lineTo(f, f11);
        path.close();
        int i = this.v0;
        Paint paint = this.G;
        paint.setColor(i);
        canvas.drawPath(path, paint);
        canvas.save();
        canvas.clipPath(path);
        if (f8 > 0.0f) {
            paint.setColor(OverlayTheme.a(this.h.J, 0.38f));
            canvas.drawRect(f, f9, (f3 * f8) + f, f11, paint);
        }
        int i2 = this.k0;
        paint.setColor(i2);
        if (fE > f8) {
            canvas.drawRect((f3 * f8) + f, f9, (f3 * fE) + f, f11, paint);
        }
        canvas.restore();
        float f12 = (fE * f3) + f;
        float f13 = f6 / 2.0f;
        canvas.save();
        canvas.rotate(45.0f, f12, f2);
        Paint paint2 = this.J;
        paint2.setColor(i2);
        paint2.setShadowLayer(5.0f, 0.0f, 0.0f, this.z0);
        float f14 = f12 - f13;
        float f15 = f2 - f13;
        float f16 = f12 + f13;
        float f17 = f13 + f2;
        canvas.drawRect(f14, f15, f16, f17, paint2);
        paint2.clearShadowLayer();
        int i3 = this.p0;
        Paint paint3 = this.H;
        paint3.setColor(i3);
        paint3.setStrokeWidth(2.0f);
        canvas.drawRect(f14 + 1.0f, f15 + 1.0f, f16 - 1.0f, f17 - 1.0f, paint3);
        canvas.restore();
    }

    public final gc0[] x(int[] iArr, int i) {
        if (i == 1) {
            return new gc0[]{new gc0(0, this.PrivilegeManager, 1000, 10, this.K0, null), new gc0(1, 1, iArr[0] - 5, 1, this.L0, this.O0)};
        }
        if (i != 2) {
            return i != 3 ? new gc0[]{new gc0(0, 1, 500, 1, this.L0, null)} : new gc0[]{new gc0(0, 0, 1000, 0, this.N0, null), new gc0(1, 1, 500, 1, this.L0, null)};
        }
        return new gc0[]{new gc0(0, 30, 500, 30, this.M0, null), new gc0(1, 1, Math.min(200, iArr[0] - 5), 1, this.L0, this.P0)};
    }

    public final void y(int i, int i2) {
        int[][] iArr = this.A;
        int i3 = this.z;
        int[] iArr2 = iArr[i3];
        gc0 gc0Var = x(iArr2, i3)[i];
        int i4 = gc0Var.d - gc0Var.c > 200 ? 10 : 1;
        int i5 = gc0Var.b;
        t(i5, (i2 * i4) + iArr2[i5]);
    }

    public final void z(float f, float f2, Canvas canvas, String str, String str2, boolean z, boolean z2) {
        float f3 = f2 + 16.0f;
        int iQ = q(f + 56.5f, f3, canvas, z2);
        b(canvas, f, f2, 113.0f, 32.0f, 7.0f, z ? this.v0 : this.o0);
        int i = z ? this.k0 : this.n0;
        Paint paint = this.O;
        paint.setColor(i);
        String[] strArr = {str2};
        int iIndexOf = str2.indexOf(32);
        float f4 = 80.0f;
        if (paint.measureText(str2) > 80.0f && iIndexOf > 0) {
            strArr = new String[]{str2.substring(0, iIndexOf), str2.substring(iIndexOf + 1)};
        }
        String[] strArr2 = strArr;
        float textSize = paint.getTextSize();
        float fMax = 0.0f;
        for (String str3 : strArr2) {
            fMax = Math.max(fMax, paint.measureText(str3));
        }
        if (fMax > 80.0f) {
            paint.setTextSize((textSize * 80.0f) / fMax);
        } else {
            f4 = fMax;
        }
        float f5 = ((113.0f - (f4 + 23.0f)) / 2.0f) + f;
        l(canvas, str, f5 + 8.5f, f3, 17.0f, i);
        float fK = OverlayTheme.k(paint, true) * 0.92f;
        float length = f3 - ((strArr2.length * fK) / 2.0f);
        for (int i2 = 0; i2 < strArr2.length; i2++) {
            OverlayTheme.d(canvas, paint, strArr2[i2], f5 + 23.0f, o(paint, ((i2 + 0.5f) * fK) + length));
        }
        paint.setTextSize(textSize);
        canvas.restoreToCount(iQ);
    }
}
