package com.example.ui.zayon;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.text.TextPaint;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import com.example.R;
import java.util.Iterator;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/dm0.smali */
public final class OverlayPanelView extends FrameLayout {
    public static final PathInterpolator V = new PathInterpolator(0.2f, 1.5f, 0.4f, 1.0f);
    public static final PathInterpolator W = new PathInterpolator(0.2f, 1.6f, 0.4f, 1.0f);
    public static final PathInterpolator a0 = new PathInterpolator(0.2f, 1.3f, 0.4f, 1.0f);
    public static final PathInterpolator b0 = new PathInterpolator(0.2f, 1.4f, 0.4f, 1.0f);
    public static final PathInterpolator c0 = new PathInterpolator(0.42f, 0.0f, 1.0f, 1.0f);
    public static final PathInterpolator d0 = new PathInterpolator(0.0f, 0.0f, 0.58f, 1.0f);
    public static final PathInterpolator e0 = AnimInterpolators.i;
    public static final PathInterpolator f0 = new PathInterpolator(0.3f, 1.15f, 0.5f, 1.0f);
    public static final PathInterpolator g0 = new PathInterpolator(0.5f, 0.0f, 0.3f, 1.0f);
    public static final PathInterpolator h0 = new PathInterpolator(0.2f, 0.9f, 0.3f, 1.0f);
    public static final float[] i0 = {0.0f, 30.0f, 430.0f, 476.0f, 684.0f, 730.0f, 1130.0f, 1160.0f, 1160.0f, 1130.0f, 730.0f, 684.0f, 476.0f, 430.0f, 30.0f, 0.0f};
    public static final float[] j0 = {70.0f, 44.0f, 12.0f, 0.0f, 0.0f, 12.0f, 44.0f, 70.0f};
    public static final float[] k0 = {180.0f, 210.0f, 244.0f, 256.0f, 256.0f, 244.0f, 210.0f, 180.0f};
    public static final float[] l0 = {340.0f, 370.0f, 404.0f, 420.0f, 420.0f, 404.0f, 370.0f, 340.0f};
    public int A;
    public int B;
    public int C;
    public int D;
    public final OverlayHudFrameView E;
    public final OverlayFpsGaugeView F;
    public final OverlayFeatureSlotsView G;
    public final OverlayFeatureCatalogView H;
    public final OverlaySlidersView I;
    public final OverlayControlsView J;
    public final OverlayToastView K;
    public final FrameLayout L;
    public final TouchSensitivityState M;
    public TouchSensitivityPanelView N;
    public int O;
    public ValueAnimator P;
    public long Q;
    public final s1 R;
    public int S;
    public int T;
    public boolean U;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public final boolean[] l;
    public boolean m;
    public String n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public final OverlayTheme s;
    public final OverlayPanelController t;
    public final int[] u;
    public final int v;
    public boolean w;
    public float x;
    public long y;
    public int z;

    public OverlayPanelView(OverlayTheme ck0Var, int[] iArr, TouchSensitivityState jl0Var, OverlayPanelController dl0Var) {
        super(ck0Var.a);
        this.l = new boolean[2];
        this.y = -1L;
        this.z = -1;
        this.C = 64;
        this.D = 72;
        this.O = 0;
        this.R = new s1(15, this);
        this.S = 0;
        this.T = -1;
        this.s = ck0Var;
        this.t = dl0Var;
        this.u = iArr;
        this.M = jl0Var;
        this.k = jl0Var.a;
        this.v = 12;
        setClipChildren(false);
        setClipToPadding(false);
        OverlayHudFrameView jm0Var = new OverlayHudFrameView(this);
        this.E = jm0Var;
        OverlayFpsGaugeView em0Var = new OverlayFpsGaugeView(this);
        this.F = em0Var;
        OverlayFeatureSlotsView hm0Var = new OverlayFeatureSlotsView(this);
        this.G = hm0Var;
        OverlayFeatureCatalogView zl0Var = new OverlayFeatureCatalogView(this);
        this.H = zl0Var;
        OverlaySlidersView gm0Var = new OverlaySlidersView(this);
        this.I = gm0Var;
        OverlayControlsView yl0Var = new OverlayControlsView(this);
        this.J = yl0Var;
        OverlayToastView im0Var = new OverlayToastView(getContext(), ck0Var);
        this.K = im0Var;
        FrameLayout frameLayout = new FrameLayout(ck0Var.a);
        this.L = frameLayout;
        frameLayout.setClipChildren(false);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        frameLayout.addView(jm0Var, new FrameLayout.LayoutParams(layoutParams));
        frameLayout.addView(em0Var, new FrameLayout.LayoutParams(layoutParams));
        frameLayout.addView(hm0Var, new FrameLayout.LayoutParams(layoutParams));
        frameLayout.addView(zl0Var, new FrameLayout.LayoutParams(layoutParams));
        frameLayout.addView(gm0Var, new FrameLayout.LayoutParams(layoutParams));
        frameLayout.addView(yl0Var, new FrameLayout.LayoutParams(layoutParams));
        frameLayout.addView(im0Var, new FrameLayout.LayoutParams(layoutParams));
        addView(frameLayout, new FrameLayout.LayoutParams(layoutParams));
        View[] viewArr = {jm0Var, em0Var, hm0Var, gm0Var};
        for (int i = 0; i < 4; i++) {
            viewArr[i].setLayerType(2, null);
        }
        o();
    }

    public final float a(float f) {
        OverlayTheme ck0Var = this.s;
        return (f * ck0Var.c) + ck0Var.d;
    }

    public final float b(float f) {
        return f * this.s.c;
    }

    public final void c() {
        if (this.O != 2 || this.N == null) {
            return;
        }
        this.O = 3;
        this.L.setVisibility(0);
        k(900L, new OverlayPanelAnimator(this, 1), new OverlayPanelStateRunnable(this, 1));
    }

    public final boolean d(float f, float f2, float[] fArr, float f3) {
        boolean z = false;
        int i = 15;
        int i2 = 0;
        while (i2 < 16) {
            float[] fArr2 = i0;
            float fA = a(fArr2[i2] + 60.0f);
            float[] fArr3 = j0;
            float fB = b((i2 < 8 ? fArr3[i2] : fArr[i2 - 8] + f3) + 10.0f);
            float fA2 = a(fArr2[i] + 60.0f);
            float fB2 = b((i < 8 ? fArr3[i] : fArr[i - 8] + f3) + 10.0f);
            if ((fB > f2) != (fB2 > f2)) {
                if (f < (((f2 - fB) * (fA2 - fA)) / (fB2 - fB)) + fA) {
                    z = !z;
                }
            }
            i = i2;
            i2++;
        }
        return z;
    }

    public final int e(int i) {
        for (int i2 = 0; i2 < this.v; i2++) {
            if (this.u[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    public final void f() {
        int i = 0;
        while (true) {
            FrameLayout frameLayout = this.L;
            if (i >= frameLayout.getChildCount()) {
                break;
            }
            frameLayout.getChildAt(i).invalidate();
            i++;
        }
        TouchSensitivityPanelView fm0Var = this.N;
        if (fm0Var != null) {
            fm0Var.invalidate();
        }
    }

    public final void g(float f, float f2) {
        RenderEffect renderEffectCreateBlurEffect;
        FrameLayout frameLayout = this.L;
        frameLayout.setAlpha(f);
        OverlayTheme ck0Var = this.s;
        frameLayout.setTranslationY(ck0Var.c * (-8.0f) * f2);
        float f3 = 1.0f - (0.015f * f2);
        frameLayout.setScaleX(f3);
        frameLayout.setScaleY(f3);
        if (Build.VERSION.SDK_INT >= 31) {
            float f4 = ck0Var.c * 4.0f * f2;
            if (f4 < 0.5f) {
                renderEffectCreateBlurEffect = null;
            } else {
                float fS = td1.s(f4);
                float fS2 = td1.s(f4);
                renderEffectCreateBlurEffect = RenderEffect.createBlurEffect(fS, fS2, Shader.TileMode.DECAL);
            }
            frameLayout.setRenderEffect(renderEffectCreateBlurEffect);
        }
    }

    public final boolean h(float f, float f2) {
        if (d(f, f2, k0, this.x * 240.0f)) {
            return true;
        }
        OverlayControlsView yl0Var = this.J;
        if (yl0Var.a(f, f2) || yl0Var.b(f, f2)) {
            return true;
        }
        if (this.x >= 0.5f) {
            return false;
        }
        OverlaySlidersView gm0Var = this.I;
        OverlayPanelView dm0Var = gm0Var.h;
        float fB = dm0Var.b((dm0Var.x * 240.0f) + 278.0f);
        float fB2 = dm0Var.b((gm0Var.h.x * 240.0f) + 278.0f + 34.0f);
        if (f2 < fB || f2 > fB2) {
            return false;
        }
        if (f < dm0Var.a(92.0f) || f > dm0Var.a(534.0f)) {
            return f >= dm0Var.a(746.0f) && f <= dm0Var.a(1188.0f);
        }
        return true;
    }

    public final void i(TouchSensitivityState jl0Var) {
        OverlayPanelView dm0Var;
        TouchSensitivityState jl0VarA;
        if (this.O != 0) {
            return;
        }
        TouchSensitivityPanelView fm0Var = this.N;
        int i = 0;
        OverlayPanelController dl0Var = this.t;
        if (fm0Var == null) {
            OverlayControlConfig fl0VarB = dl0Var.k.b(2);
            OverlayTheme ck0Var = dl0Var.j;
            float f = ck0Var.f;
            float f2 = ck0Var.b;
            float f3 = ck0Var.g / f2;
            dm0Var = this;
            TouchSensitivityPanelView fm0Var2 = new TouchSensitivityPanelView(dm0Var, this.M, new float[]{fr.b(ck0Var, fl0VarB) / (f / f2), fr.c(ck0Var, fl0VarB) / f3, (fl0VarB.d / 2.0f) / f3}, dl0Var.s.c.d(), new w20(9, this));
            dm0Var.N = fm0Var2;
            fm0Var2.o();
            dm0Var.addView(dm0Var.N, new FrameLayout.LayoutParams(-1, -1));
        } else {
            dm0Var = this;
        }
        TouchSensitivityPanelView fm0Var3 = dm0Var.N;
        if (jl0Var != null) {
            fm0Var3.getClass();
            jl0VarA = jl0Var.a();
        } else {
            jl0VarA = fm0Var3.m.a();
        }
        fm0Var3.n = jl0VarA;
        fm0Var3.o = false;
        fm0Var3.F.b(0.0f);
        fm0Var3.i1 = false;
        fm0Var3.g1 = 0;
        fm0Var3.x.b(fm0Var3.n.a ? 1.0f : 0.0f);
        fm0Var3.y.b(fm0Var3.n.a ? 1.0f : 0.0f);
        fm0Var3.z.b(fm0Var3.n.b ? 1.0f : 0.0f);
        fm0Var3.A.b(fm0Var3.n.b ? 1.0f : 0.0f);
        fm0Var3.E.b(fm0Var3.n.a ? 1.0f : 0.35f);
        fm0Var3.B.b(TouchSensitivityPanelView.q1[fm0Var3.n.c]);
        fm0Var3.C.b(TouchSensitivityPanelView.r1[fm0Var3.n.c]);
        fm0Var3.D.b(fm0Var3.n.c == 3 ? 1.0f : 0.0f);
        int i2 = 0;
        while (true) {
            FloatValueTween[] xkVarArr = fm0Var3.G;
            if (i2 >= xkVarArr.length) {
                break;
            }
            xkVarArr[i2].b(fm0Var3.n.c == i2 ? 1.0f : 0.0f);
            i2++;
        }
        dm0Var.N.setVisibility(0);
        dl0Var.C();
        if (jl0Var == null) {
            dm0Var.O = 1;
            dm0Var.k(950L, new OverlayPanelAnimator(dm0Var, 0), new OverlayPanelStateRunnable(dm0Var, i));
            return;
        }
        dm0Var.g(0.0f, 1.0f);
        TouchSensitivityPanelView fm0Var4 = dm0Var.N;
        fm0Var4.r = 1.0f;
        fm0Var4.s = 1.0f;
        fm0Var4.t = 1.0f;
        fm0Var4.u = 1.0f;
        fm0Var4.v = 1.0f;
        fm0Var4.w = 0.0f;
        fm0Var4.invalidate();
        dm0Var.O = 2;
        dm0Var.L.setVisibility(4);
    }

    public final void j() {
        TouchSensitivityPanelView fm0Var = this.N;
        if (fm0Var != null) {
            fm0Var.o();
        }
        float fA = a(640.0f);
        FrameLayout frameLayout = this.L;
        frameLayout.setPivotX(fA);
        frameLayout.setPivotY(b(288.0f));
        o();
        OverlayHudFrameView jm0Var = this.E;
        OverlayTheme ck0Var = jm0Var.i;
        float f = ck0Var.c;
        jm0Var.p = OverlayTheme.l(ck0Var.o, 15.0f, 0.22f, ck0Var.r, f);
        Typeface typeface = ck0Var.j;
        int i = ck0Var.q;
        jm0Var.q = OverlayTheme.l(typeface, 12.0f, 0.16f, ck0Var.u, f);
        jm0Var.r = OverlayTheme.l(ck0Var.p, 17.0f, 0.0f, ck0Var.r, f);
        Paint paintF = OverlayTheme.f(i, f * 4.0f);
        Paint paint = jm0Var.l;
        paint.setMaskFilter(paintF.getMaskFilter());
        paint.setColor(i);
        jm0Var.s = -1.0f;
        OverlayFpsGaugeView em0Var = this.F;
        OverlayTheme ck0Var2 = em0Var.i;
        OverlayPanelView dm0Var = em0Var.h;
        float f2 = ck0Var2.c;
        em0Var.s = OverlayTheme.l(ck0Var2.j, 11.0f, 0.3f, ck0Var2.u, f2);
        Typeface typeface2 = ck0Var2.p;
        int i2 = ck0Var2.t;
        em0Var.t = OverlayTheme.l(typeface2, 42.0f, 0.0f, i2, f2);
        em0Var.u = OverlayTheme.l(ck0Var2.n, 10.0f, 0.18f, ck0Var2.v, f2);
        Paint paint2 = em0Var.q;
        paint2.set(em0Var.t);
        paint2.setMaskFilter(OverlayTheme.f(0, 18.0f * f2).getMaskFilter());
        paint2.setColor(OverlayTheme.a(ck0Var2.q, 0.6f));
        em0Var.k.setMaskFilter(OverlayTheme.f(0, 6.0f * f2).getMaskFilter());
        em0Var.m.setMaskFilter(OverlayTheme.f(0, f2 * 12.0f).getMaskFilter());
        Paint paint3 = em0Var.n;
        paint3.setMaskFilter(OverlayTheme.f(0, f2 * 4.0f).getMaskFilter());
        paint3.setColor(i2);
        Paint paint4 = em0Var.o;
        float fA2 = dm0Var.a(640.0f);
        float fB = dm0Var.b(127.0f);
        double dSqrt = Math.sqrt(2.0d);
        int i3 = ck0Var2.i0;
        paint4.setShader(new RadialGradient(fA2, fB, (float) (dSqrt * ((double) (f2 * 45.0f))), new int[]{i3, 16777215 & i3}, new float[]{0.0f, 0.7f}, Shader.TileMode.CLAMP));
        em0Var.y = null;
        em0Var.x = null;
        em0Var.D = null;
        em0Var.invalidate();
        OverlayFeatureSlotsView hm0Var = this.G;
        OverlayTheme ck0Var3 = hm0Var.i;
        hm0Var.t = OverlayTheme.l(ck0Var3.l, 15.0f, 0.0f, ck0Var3.w, ck0Var3.c);
        OverlayTheme ck0Var4 = hm0Var.i;
        Context context = ck0Var4.a;
        iu[] iuVarArr = OverlayFeatureCatalog.c;
        String[] strArr = new String[iuVarArr.length];
        for (int i4 = 0; i4 < iuVarArr.length; i4++) {
            strArr[i4] = context.getString(iuVarArr[i4].b);
        }
        hm0Var.v = strArr;
        hm0Var.w = ck0Var4.a.getString(com.example.R.string.ft_empty);
        Paint paint5 = hm0Var.p;
        paint5.setMaskFilter(OverlayTheme.f(0, ck0Var4.c * 10.0f).getMaskFilter());
        paint5.setColor(ck0Var4.G);
        hm0Var.invalidate();
        OverlayFeatureCatalogView zl0Var = this.H;
        OverlayTheme ck0Var5 = zl0Var.i;
        float f3 = ck0Var5.c;
        zl0Var.q = OverlayTheme.l(ck0Var5.o, 13.0f, 0.3f, ck0Var5.q, f3);
        zl0Var.r = OverlayTheme.l(ck0Var5.o, 13.0f, 0.2f, ck0Var5.r, f3);
        zl0Var.s = new TextPaint(OverlayTheme.l(ck0Var5.l, 12.0f, 0.0f, ck0Var5.C, f3));
        Context context2 = ck0Var5.a;
        iu[] iuVarArr2 = OverlayFeatureCatalog.c;
        String[] strArr2 = new String[iuVarArr2.length];
        for (int i5 = 0; i5 < iuVarArr2.length; i5++) {
            strArr2[i5] = context2.getString(iuVarArr2[i5].b);
        }
        zl0Var.t = strArr2;
        zl0Var.invalidate();
        OverlaySlidersView gm0Var = this.I;
        OverlayTheme ck0Var6 = gm0Var.i;
        float f4 = ck0Var6.c;
        gm0Var.p = OverlayTheme.l(ck0Var6.n, 14.0f, 0.0f, ck0Var6.u, f4);
        Paint paint6 = gm0Var.l;
        paint6.setMaskFilter(OverlayTheme.f(0, 10.0f * f4).getMaskFilter());
        OverlayTheme ck0Var7 = gm0Var.i;
        paint6.setColor(ck0Var7.s0);
        Paint paint7 = gm0Var.m;
        paint7.setMaskFilter(OverlayTheme.f(0, f4 * 12.0f).getMaskFilter());
        paint7.setColor(ck0Var7.q);
        gm0Var.invalidate();
        OverlayControlsView yl0Var = this.J;
        Paint paint8 = yl0Var.l;
        OverlayTheme ck0Var8 = yl0Var.i;
        paint8.setMaskFilter(OverlayTheme.f(0, ck0Var8.c * 14.0f).getMaskFilter());
        paint8.setColor(ck0Var8.q0);
        yl0Var.invalidate();
        OverlayToastView im0Var = this.K;
        OverlayTheme ck0Var9 = im0Var.h;
        im0Var.m = OverlayTheme.l(ck0Var9.l, 15.0f, 0.0f, ck0Var9.r, ck0Var9.c);
        im0Var.invalidate();
        f();
    }

    public final void k(long j, OverlayPanelAnimator am0Var, Runnable runnable) {
        ValueAnimator valueAnimator = this.P;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, j);
        this.P = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(j);
        this.P.setInterpolator(new LinearInterpolator());
        this.P.addUpdateListener(new x5(18, am0Var));
        this.P.addListener(new OverlayPanelAnimatorListener(j, am0Var, runnable));
        this.P.start();
    }

    public final void l(boolean z) {
        OverlayFeatureSlotsView hm0Var;
        if (this.w == z) {
            return;
        }
        this.w = z;
        long jUptimeMillis = SystemClock.uptimeMillis();
        int i = 0;
        while (true) {
            hm0Var = this.G;
            OverlayPanelView dm0Var = hm0Var.h;
            if (i >= dm0Var.v) {
                break;
            }
            boolean z2 = dm0Var.u[i] >= 0;
            long j = -1;
            hm0Var.k[i] = (z && z2) ? jUptimeMillis : -1L;
            long[] jArr = hm0Var.l;
            if (z && z2) {
                j = jUptimeMillis;
            }
            jArr[i] = j;
            i++;
        }
        hm0Var.invalidate();
        OverlayControlsView yl0Var = this.J;
        boolean z3 = yl0Var.h.w;
        yl0Var.s = !z3;
        yl0Var.r = jUptimeMillis;
        if (!z3) {
            yl0Var.q = jUptimeMillis;
        }
        yl0Var.invalidate();
        if (z) {
            this.t.C();
        }
        this.Q = 0L;
        postOnAnimation(this.R);
    }

    public final void m(int i, int i2) {
        int[] iArr = this.u;
        int i3 = iArr[i];
        iArr[i] = i2;
        long jUptimeMillis = SystemClock.uptimeMillis();
        OverlayFeatureSlotsView hm0Var = this.G;
        hm0Var.j[i] = jUptimeMillis;
        OverlayPanelView dm0Var = hm0Var.h;
        boolean z = dm0Var.u[i] >= 0;
        long[] jArr = hm0Var.k;
        boolean z2 = dm0Var.w;
        long j = -1;
        jArr[i] = (z2 && z) ? jUptimeMillis : -1L;
        long[] jArr2 = hm0Var.l;
        if (z2 && z) {
            j = jUptimeMillis;
        }
        jArr2[i] = j;
        if (!z) {
            hm0Var.m[i] = jUptimeMillis;
        }
        hm0Var.invalidate();
        OverlayFeatureCatalogView zl0Var = this.H;
        if (i3 >= 0 && i3 < zl0Var.j) {
            zl0Var.l[i3] = zl0Var.h.e(i3) < 0;
            zl0Var.k[i3] = jUptimeMillis;
        }
        if (i2 >= 0 && i2 < zl0Var.j) {
            zl0Var.l[i2] = zl0Var.h.e(i2) < 0;
            zl0Var.k[i2] = jUptimeMillis;
        }
        gp3 gp3Var = this.t.k;
        gp3Var.getClass();
        StringBuilder sb = new StringBuilder();
        for (int i4 = 0; i4 < iArr.length; i4++) {
            if (i4 > 0) {
                sb.append(',');
            }
            sb.append(iArr[i4]);
        }
        ((SharedPreferences) gp3Var.i).edit().putString("slots", sb.toString()).apply();
        f();
    }

    public final void n(int i, String str) {
        this.K.a(i, str);
    }

    public final void o() {
        int iCeil = (int) Math.ceil(b(222.0f));
        View[] viewArr = {this.F, this.G};
        for (int i = 0; i < 2; i++) {
            View view = viewArr[i];
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams.height != iCeil) {
                layoutParams.height = iCeil;
                view.requestLayout();
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        t00 t00Var;
        int[] iArr;
        int i;
        int i2 = this.O;
        if (i2 == 2 && this.N != null) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.U = (d(x, y, l0, 0.0f) || this.J.a(x, y)) ? false : true;
            }
            if (!this.U) {
                TouchSensitivityPanelView fm0Var = this.N;
                if (!fm0Var.i1) {
                    if (!fm0Var.l && motionEvent.getActionMasked() == 0 && (i = fm0Var.i(motionEvent.getX(), motionEvent.getY())) != 14 && i != 1 && i != 15) {
                        fm0Var.i.n(2, fm0Var.j.a.getString(com.example.R.string.tp_sensi_need_shell_toast));
                        return true;
                    }
                    float x2 = motionEvent.getX();
                    float y2 = motionEvent.getY();
                    int actionMasked2 = motionEvent.getActionMasked();
                    if (actionMasked2 == 0) {
                        int i3 = fm0Var.i(x2, y2);
                        fm0Var.g1 = i3;
                        fm0Var.h1 = i3 == 4 ? fm0Var.s(x2) : -1;
                        int i4 = fm0Var.g1;
                        if (i4 == 9) {
                            fm0Var.e(x2, true);
                        } else if (i4 == 12) {
                            fm0Var.e(x2, false);
                        }
                        fm0Var.invalidate();
                        return true;
                    }
                    if (actionMasked2 == 1) {
                        int i5 = fm0Var.g1;
                        fm0Var.g1 = 0;
                        fm0Var.invalidate();
                        if (i5 != 9 && i5 != 12 && i5 != 0 && fm0Var.i(x2, y2) == i5) {
                            switch (i5) {
                                case 1:
                                case 14:
                                    ((OverlayPanelView) fm0Var.k.i).c();
                                    return true;
                                case 2:
                                    TouchSensitivityState jl0Var = fm0Var.n;
                                    boolean z = jl0Var.a;
                                    jl0Var.a = !z;
                                    fm0Var.x.c(!z ? 1.0f : 0.0f, 300L, TouchSensitivityPanelView.o1);
                                    FloatValueTween xkVar = fm0Var.y;
                                    float f = z ? 0.0f : 1.0f;
                                    PathInterpolator pathInterpolator = AnimInterpolators.h;
                                    xkVar.c(f, 250L, pathInterpolator);
                                    fm0Var.E.c(z ? 0.35f : 1.0f, 300L, pathInterpolator);
                                    return true;
                                case 3:
                                    TouchSensitivityState jl0Var2 = fm0Var.n;
                                    boolean z2 = jl0Var2.b;
                                    jl0Var2.b = !z2;
                                    fm0Var.z.c(!z2 ? 1.0f : 0.0f, 300L, TouchSensitivityPanelView.o1);
                                    fm0Var.A.c(z2 ? 0.0f : 1.0f, 250L, AnimInterpolators.h);
                                    return true;
                                case 4:
                                    if (fm0Var.h1 >= 0) {
                                        int iS = fm0Var.s(x2);
                                        int i6 = fm0Var.h1;
                                        if (iS == i6) {
                                            fm0Var.q(i6);
                                            return true;
                                        }
                                    }
                                    break;
                                case 5:
                                    fm0Var.n = fm0Var.m.a();
                                    ((OverlayPanelView) fm0Var.k.i).c();
                                    return true;
                                case 6:
                                    if (!fm0Var.o) {
                                        fm0Var.o = true;
                                        fm0Var.F.c(1.0f, 250L, AnimInterpolators.h);
                                        TouchSensitivityState jl0VarA = fm0Var.n.a();
                                        fm0Var.m = jl0VarA;
                                        OverlayPanelView dm0Var = (OverlayPanelView) fm0Var.k.i;
                                        dm0Var.k = jl0VarA.a;
                                        dm0Var.G.invalidate();
                                        OverlayPanelController dl0Var = dm0Var.t;
                                        gp3 gp3Var = dl0Var.k;
                                        gp3Var.l0(jl0VarA);
                                        r41 r41Var = dl0Var.s;
                                        r41Var.e = jl0VarA;
                                        r41Var.d();
                                        OverlayControlConfig fl0VarB = gp3Var.b(2);
                                        fr frVar = dl0Var.r0[fl0VarB.a];
                                        if (frVar != null) {
                                            frVar.g(dl0Var.Z(fl0VarB));
                                        }
                                        fm0Var.postDelayed(new y4(24, fm0Var), 650L);
                                        fm0Var.i1 = true;
                                        return true;
                                    }
                                    break;
                                case 7:
                                    TouchSensitivityState jl0Var3 = fm0Var.n;
                                    fm0Var.p(jl0Var3.e[jl0Var3.c] - 0.05f, true);
                                    return true;
                                case 8:
                                    TouchSensitivityState jl0Var4 = fm0Var.n;
                                    fm0Var.p(jl0Var4.e[jl0Var4.c] + 0.05f, true);
                                    return true;
                                case 10:
                                    TouchSensitivityState jl0Var5 = fm0Var.n;
                                    fm0Var.p(jl0Var5.d[jl0Var5.c] - 0.05f, false);
                                    return true;
                                case 11:
                                    TouchSensitivityState jl0Var6 = fm0Var.n;
                                    fm0Var.p(jl0Var6.d[jl0Var6.c] + 0.05f, false);
                                    return true;
                                case 13:
                                    fm0Var.q(3);
                                    OverlayPanelView dm0Var2 = (OverlayPanelView) fm0Var.k.i;
                                    OverlayPanelController dl0Var2 = dm0Var2.t;
                                    TouchSensitivityState jl0VarA2 = dm0Var2.N.n.a();
                                    if (dl0Var2.s0 == null && !dl0Var2.M && dl0Var2.f) {
                                        dl0Var2.F(dl0Var2.k.b(2), dl0Var2.s.c.d(), jl0VarA2);
                                        return true;
                                    }
                                    break;
                                case 15:
                                    OverlayPanelView dm0Var3 = (OverlayPanelView) fm0Var.k.i;
                                    dm0Var3.c();
                                    OverlayPanelController dl0Var3 = dm0Var3.t;
                                    dl0Var3.getClass();
                                    dl0Var3.w(new dk0(dl0Var3, 14), false);
                                    return true;
                            }
                        }
                    } else if (actionMasked2 == 2) {
                        int i7 = fm0Var.g1;
                        if (i7 == 9) {
                            fm0Var.e(x2, true);
                            return true;
                        }
                        if (i7 == 12) {
                            fm0Var.e(x2, false);
                            return true;
                        }
                    } else if (actionMasked2 == 3) {
                        fm0Var.g1 = 0;
                        fm0Var.invalidate();
                        return true;
                    }
                }
            } else if (actionMasked == 1) {
                this.U = false;
                if (!d(x, y, l0, 0.0f)) {
                    c();
                    return true;
                }
            } else if (actionMasked == 3) {
                this.U = false;
                return true;
            }
        } else if (i2 == 0) {
            float x3 = motionEvent.getX();
            float y3 = motionEvent.getY();
            int actionMasked3 = motionEvent.getActionMasked();
            if (actionMasked3 == 0) {
                this.S = 0;
                this.T = -1;
                if (this.J.a(x3, y3)) {
                    this.S = 5;
                    this.J.c(true);
                    return true;
                }
                if (this.J.b(x3, y3)) {
                    this.S = 6;
                    return true;
                }
                if (this.x < 0.5f && this.I.d(x3, y3, 160.0f)) {
                    this.S = 3;
                    this.I.a(x3);
                    return true;
                }
                if (this.x < 0.5f && this.I.d(x3, y3, 820.0f)) {
                    this.S = 4;
                    this.I.b(x3);
                    return true;
                }
                int iB = this.G.b(x3, y3);
                this.T = iB;
                if (iB >= 0) {
                    this.S = 1;
                    return true;
                }
                if (this.y >= 0) {
                    int iA = this.H.a(x3, y3);
                    this.T = iA;
                    if (iA >= 0) {
                        this.S = 2;
                        return true;
                    }
                }
                if (!h(x3, y3)) {
                    this.S = 7;
                }
            } else if (actionMasked3 == 1) {
                int i8 = this.S;
                if (i8 == 5) {
                    this.J.c(false);
                    if (this.J.a(x3, y3)) {
                        this.t.w(null, false);
                    }
                } else if (i8 == 6) {
                    if (this.J.b(x3, y3)) {
                        l(!this.w);
                    }
                } else if (i8 == 1) {
                    int iB2 = this.G.b(x3, y3);
                    int i9 = this.T;
                    if (iB2 == i9) {
                        int i10 = this.u[i9];
                        xm.i(getContext(), new long[]{0, 8});
                        if (this.w) {
                            if (i10 < 0) {
                                this.K.a(0, this.s.a.getString(com.example.R.string.tp_pl_pick_feature));
                            } else {
                                m(i9, -1);
                            }
                        } else if (i10 < 0) {
                            l(true);
                        } else if (i10 == 2) {
                            i(null);
                        } else if (i10 == 0) {
                            OverlayPanelController dl0Var4 = this.t;
                            if (dl0Var4.p0 == null && !dl0Var4.M && dl0Var4.f) {
                                if (dl0Var4.z != null) {
                                    dl0Var4.l.removeCallbacks(dl0Var4.z1);
                                    dl0Var4.M(dl0Var4.z);
                                    dl0Var4.z = null;
                                    dl0Var4.B = false;
                                    dl0Var4.g0(false);
                                }
                                ic0 ic0Var = new ic0(dl0Var4.j, dl0Var4.k.J(), dl0Var4.k.I(), dl0Var4.s.c.d(), new ok0(dl0Var4));
                                OverlayTheme ck0Var = dl0Var4.j;
                                if (dl0Var4.a(ic0Var, dl0Var4.H(ck0Var.f, ck0Var.g, true))) {
                                    dl0Var4.p0 = ic0Var;
                                    kc0 kc0Var = dl0Var4.q0;
                                    if (kc0Var != null && !kc0Var.b) {
                                        kc0Var.b = true;
                                        kc0Var.b();
                                    }
                                } else {
                                    dl0Var4.S();
                                }
                            }
                        } else if (i10 == 12) {
                            this.t.B(0);
                        } else if (i10 == 22) {
                            this.t.B(1);
                        } else if (i10 == 9) {
                            OverlayPanelController dl0Var5 = this.t;
                            if (dl0Var5.t0 == null && !dl0Var5.M && dl0Var5.f) {
                                if (dl0Var5.z != null) {
                                    dl0Var5.l.removeCallbacks(dl0Var5.z1);
                                    dl0Var5.M(dl0Var5.z);
                                    dl0Var5.z = null;
                                    dl0Var5.B = false;
                                    dl0Var5.g0(false);
                                }
                                OverlayTheme ck0Var2 = dl0Var5.j;
                                Context context = dl0Var5.a;
                                int[] iArr2 = GfxProfileApplier.a;
                                DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
                                Display display = displayManager != null ? displayManager.getDisplay(0) : null;
                                if (display == null) {
                                    iArr = new int[0];
                                } else {
                                    Display.Mode mode = display.getMode();
                                    TreeSet treeSet = new TreeSet();
                                    for (Display.Mode mode2 : display.getSupportedModes()) {
                                        if (mode2.getPhysicalWidth() == mode.getPhysicalWidth() && mode2.getPhysicalHeight() == mode.getPhysicalHeight()) {
                                            treeSet.add(Integer.valueOf(Math.round(mode2.getRefreshRate())));
                                        }
                                    }
                                    int size = treeSet.size();
                                    int[] iArr3 = new int[size];
                                    Iterator it = treeSet.iterator();
                                    while (it.hasNext()) {
                                        size--;
                                        iArr3[size] = ((Integer) it.next()).intValue();
                                    }
                                    iArr = iArr3;
                                }
                                hs0 hs0Var = new hs0(ck0Var2, iArr, GfxProfileApplier.n(dl0Var5.a, dl0Var5.b).a, dl0Var5.s.c.d(), new pk0(dl0Var5));
                                OverlayTheme ck0Var3 = dl0Var5.j;
                                if (dl0Var5.a(hs0Var, dl0Var5.H(ck0Var3.f, ck0Var3.g, true))) {
                                    dl0Var5.t0 = hs0Var;
                                } else {
                                    dl0Var5.S();
                                }
                            }
                        } else if (i10 == 1) {
                            OverlayPanelController dl0Var6 = this.t;
                            if (dl0Var6.u0 == null && !dl0Var6.M && dl0Var6.f) {
                                if (dl0Var6.z != null) {
                                    dl0Var6.l.removeCallbacks(dl0Var6.z1);
                                    dl0Var6.M(dl0Var6.z);
                                    dl0Var6.z = null;
                                    dl0Var6.B = false;
                                    dl0Var6.g0(false);
                                }
                                ml0 ml0Var = new ml0(dl0Var6.j, dl0Var6.k.F(), new qk0(dl0Var6));
                                OverlayTheme ck0Var4 = dl0Var6.j;
                                if (dl0Var6.a(ml0Var, dl0Var6.H(ck0Var4.f, ck0Var4.g, true))) {
                                    dl0Var6.u0 = ml0Var;
                                } else {
                                    dl0Var6.S();
                                }
                            }
                        } else if (i10 == 23) {
                            OverlayPanelController dl0Var7 = this.t;
                            if (dl0Var7.x0 == null && !dl0Var7.M && dl0Var7.f) {
                                HeatMonitorConfig gl0VarR = dl0Var7.k.r();
                                gl0VarR.c = !gl0VarR.c;
                                dl0Var7.k.Y(gl0VarR);
                                HeatMonitor d40Var = dl0Var7.w0;
                                boolean z3 = d40Var.e.c;
                                HeatMonitorConfig gl0VarA = gl0VarR.a();
                                d40Var.e = gl0VarA;
                                if (!z3 && gl0VarA.c) {
                                    d40Var.k = 0;
                                }
                                d40Var.c();
                                if (gl0VarR.c) {
                                    if (dl0Var7.z != null) {
                                        dl0Var7.l.removeCallbacks(dl0Var7.z1);
                                        dl0Var7.M(dl0Var7.z);
                                        dl0Var7.z = null;
                                        dl0Var7.B = false;
                                        dl0Var7.g0(false);
                                    }
                                    Intent intentRegisterReceiver = dl0Var7.a.getApplicationContext().registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                                    int intExtra = intentRegisterReceiver == null ? Integer.MIN_VALUE : intentRegisterReceiver.getIntExtra("temperature", Integer.MIN_VALUE);
                                    float f2 = intExtra == Integer.MIN_VALUE ? Float.NaN : intExtra / 10.0f;
                                    e40 e40Var = new e40(dl0Var7.j, gl0VarR, Float.isNaN(f2) ? 0.0f : f2, PrivilegeManager.e(dl0Var7.a).n() != null, new nk0(dl0Var7));
                                    OverlayTheme ck0Var5 = dl0Var7.j;
                                    if (dl0Var7.a(e40Var, dl0Var7.H(ck0Var5.f, ck0Var5.g, true))) {
                                        dl0Var7.x0 = e40Var;
                                        HeatMonitor d40Var2 = dl0Var7.w0;
                                        d40Var2.g = true;
                                        d40Var2.c();
                                    } else {
                                        dl0Var7.S();
                                    }
                                } else {
                                    dl0Var7.N();
                                    OverlayPanelView dm0Var4 = dl0Var7.z;
                                    if (dm0Var4 != null) {
                                        dm0Var4.o = false;
                                        dm0Var4.G.invalidate();
                                        dl0Var7.z.n(2, dl0Var7.a.getString(com.example.R.string.hd_heat_alert_off));
                                    }
                                }
                            }
                        } else if (i10 == 19) {
                            OverlayPanelController dl0Var8 = this.t;
                            dl0Var8.m.execute(new dk0(dl0Var8, 11));
                        } else if (i10 == 3) {
                            OverlayPanelController dl0Var9 = this.t;
                            if (dl0Var9.T0 == null && !dl0Var9.M) {
                                OverlayResolutionView resolutionView = new OverlayResolutionView(dl0Var9.j, gt0.a(dl0Var9.a), DisplayResolutionApplier.a(dl0Var9.a), DisplayResolutionApplier.i(dl0Var9.a).getBoolean("set_rec", true), new OverlayResolutionBridge(dl0Var9));
                                WindowManager.LayoutParams layoutParamsH = dl0Var9.H(-1, -1, true);
                                layoutParamsH.softInputMode = 50;
                                try {
                                    dl0Var9.b(resolutionView, layoutParamsH);
                                    dl0Var9.T0 = resolutionView;
                                    dl0Var9.U0 = layoutParamsH;
                                    if (dl0Var9.z != null) {
                                        dl0Var9.l.removeCallbacks(dl0Var9.z1);
                                        dl0Var9.M(dl0Var9.z);
                                        dl0Var9.z = null;
                                        dl0Var9.B = false;
                                        dl0Var9.g0(false);
                                    }
                                } catch (RuntimeException unused) {
                                }
                            }
                        } else if (i10 == 15) {
                            OverlayPanelController dl0Var10 = this.t;
                            if (!dl0Var10.P0 && !dl0Var10.M) {
                                if (PrivilegeManager.e(dl0Var10.a).n() == null) {
                                    OverlayPanelView dm0Var5 = dl0Var10.z;
                                    if (dm0Var5 != null) {
                                        dm0Var5.n(2, dl0Var10.a.getString(com.example.R.string.hd_enable_access));
                                    }
                                } else {
                                    dl0Var10.P0 = true;
                                    dl0Var10.Q0 = false;
                                    dl0Var10.R0 = null;
                                    dk0 dk0Var = new dk0(dl0Var10, 5);
                                    if (dl0Var10.z == null || dl0Var10.B) {
                                        dk0Var.run();
                                    } else {
                                        dl0Var10.w(dk0Var, false);
                                    }
                                    dl0Var10.m.execute(new dk0(dl0Var10, 6));
                                }
                            }
                        } else if (i10 == 5) {
                            OverlayPanelController dl0Var11 = this.t;
                            if (dl0Var11.j0 == null && !dl0Var11.M && (t00Var = dl0Var11.h0) != null) {
                                yf0[] yf0VarArr = new yf0[1];
                                yf0 yf0Var = new yf0(dl0Var11.j, t00Var.q, (boolean[]) t00Var.p.clone(), new vx2(10, dl0Var11, yf0VarArr, false));
                                yf0VarArr[0] = yf0Var;
                                try {
                                    OverlayTheme ck0Var6 = dl0Var11.j;
                                    dl0Var11.b(yf0Var, dl0Var11.H(ck0Var6.f, ck0Var6.g, true));
                                    dl0Var11.j0 = yf0Var;
                                    if (dl0Var11.z != null) {
                                        dl0Var11.l.removeCallbacks(dl0Var11.z1);
                                        dl0Var11.M(dl0Var11.z);
                                        dl0Var11.z = null;
                                        dl0Var11.B = false;
                                        dl0Var11.g0(false);
                                    }
                                } catch (RuntimeException unused) {
                                }
                            }
                        } else if (i10 == 4) {
                            OverlayPanelController dl0Var12 = this.t;
                            if (dl0Var12.m0 == null && !dl0Var12.o0 && !dl0Var12.M && dl0Var12.l0 != null) {
                                dl0Var12.o0 = true;
                                if (dl0Var12.z != null) {
                                    dl0Var12.l.removeCallbacks(dl0Var12.z1);
                                    dl0Var12.M(dl0Var12.z);
                                    dl0Var12.z = null;
                                    dl0Var12.B = false;
                                    dl0Var12.g0(false);
                                }
                                if (PrivilegeManager.e(dl0Var12.a).n() == null) {
                                    dl0Var12.T(null);
                                } else {
                                    dl0Var12.l0.c(true);
                                    t00 t00Var2 = dl0Var12.h0;
                                    if (t00Var2 != null && !t00Var2.l) {
                                        t00Var2.l = true;
                                        t00Var2.a();
                                    }
                                    kc0 kc0Var2 = dl0Var12.q0;
                                    if (kc0Var2 != null) {
                                        kc0Var2.d(true);
                                    }
                                    for (fr frVar2 : dl0Var12.r0) {
                                        if (frVar2 != null) {
                                            frVar2.g = true;
                                            frVar2.a();
                                        }
                                    }
                                    dl0Var12.l.postDelayed(new dk0(dl0Var12, 4), 200L);
                                }
                            }
                        } else if (i10 == 13) {
                            OverlayPanelController dl0Var13 = this.t;
                            if (!dl0Var13.J0 && !dl0Var13.M) {
                                if (dl0Var13.batterySaver.prefs.getBoolean("on", false)) {
                                    dl0Var13.J0 = true;
                                    dl0Var13.m.execute(new dk0(dl0Var13, 8));
                                } else if (PrivilegeManager.e(dl0Var13.batterySaver.appContext).n() != null) {
                                    dl0Var13.J0 = true;
                                    dl0Var13.K0 = false;
                                    dl0Var13.L0 = null;
                                    dk0 dk0Var2 = new dk0(dl0Var13, 9);
                                    if (dl0Var13.z == null || dl0Var13.B) {
                                        dk0Var2.run();
                                    } else {
                                        dl0Var13.w(dk0Var2, false);
                                    }
                                    dl0Var13.m.execute(new dk0(dl0Var13, 10));
                                } else {
                                    OverlayPanelView dm0Var6 = dl0Var13.z;
                                    if (dm0Var6 != null) {
                                        dm0Var6.n(2, dl0Var13.a.getString(com.example.R.string.hd_enable_access));
                                    }
                                }
                            }
                        } else if (i10 == 21) {
                            OverlayPanelController dl0Var14 = this.t;
                            if (dl0Var14.i0 != null && !dl0Var14.M) {
                                v10 v10Var = dl0Var14.i0;
                                boolean z4 = v10Var.h;
                                boolean FloatTweenCallback = !z4;
                                v10Var.h = FloatTweenCallback;
                                v10Var.d.edit().putBoolean("on", FloatTweenCallback).apply();
                                if (!z4) {
                                    v10Var.m = true;
                                    v10Var.n = 0L;
                                    v10Var.o = SystemClock.elapsedRealtime();
                                }
                                v10Var.d();
                                OverlayPanelView dm0Var7 = dl0Var14.z;
                                if (dm0Var7 != null) {
                                    dm0Var7.j = FloatTweenCallback;
                                    dm0Var7.G.invalidate();
                                    dl0Var14.z.n(z4 ? 4 : 1, dl0Var14.a.getString(!z4 ? com.example.R.string.hd_timer_on : com.example.R.string.hd_timer_off));
                                }
                            }
                        } else if (i10 == 14) {
                            OverlayPanelController dl0Var15 = this.t;
                            if (dl0Var15.N0 == null && !dl0Var15.M) {
                                ai0 ai0Var = new ai0(dl0Var15.j, dl0Var15.network.prefs.getBoolean("scan", false), dl0Var15.network.prefs.getInt("dns", 0), new qk0(dl0Var15));
                                try {
                                    OverlayTheme ck0Var7 = dl0Var15.j;
                                    dl0Var15.b(ai0Var, dl0Var15.H(ck0Var7.f, ck0Var7.g, true));
                                    dl0Var15.N0 = ai0Var;
                                    if (dl0Var15.z != null) {
                                        dl0Var15.l.removeCallbacks(dl0Var15.z1);
                                        dl0Var15.M(dl0Var15.z);
                                        dl0Var15.z = null;
                                        dl0Var15.B = false;
                                        dl0Var15.g0(false);
                                    }
                                    NetworkPingMonitor pingMonitor = new NetworkPingMonitor(dl0Var15.a, dl0Var15.b, new OverlayDnsFailureCallback(dl0Var15));
                                    dl0Var15.O0 = pingMonitor;
                                    if (!pingMonitor.running) {
                                        pingMonitor.running = true;
                                        HandlerThread handlerThread = new HandlerThread("zayon-net");
                                        pingMonitor.workerThread = handlerThread;
                                        handlerThread.start();
                                        Handler handler = new Handler(pingMonitor.workerThread.getLooper());
                                        pingMonitor.workerHandler = handler;
                                        handler.post(pingMonitor.sampleRunnable);
                                    }
                                } catch (RuntimeException unused) {
                                }
                            }
                        } else if (i10 == 6) {
                            OverlayPanelController dl0Var16 = this.t;
                            dl0Var16.Q(false);
                            Context context2 = dl0Var16.a;
                            Intent launchIntentForPackage = context2.getPackageManager().getLaunchIntentForPackage(context2.getPackageName());
                            if (launchIntentForPackage != null) {
                                launchIntentForPackage.addFlags(270532608);
                                try {
                                    context2.startActivity(launchIntentForPackage);
                                } catch (RuntimeException unused) {
                                }
                            }
                        } else if (i10 == 7) {
                            this.t.w(null, true);
                        } else if (i10 == 16) {
                            OverlayPanelController dl0Var17 = this.t;
                            dl0Var17.m.execute(new dk0(dl0Var17, 7));
                        } else if (i10 == 11) {
                            OverlayPanelController dl0Var18 = this.t;
                            Context context3 = dl0Var18.a;
                            Handler handler2 = dl0Var18.l;
                            long jUptimeMillis = SystemClock.uptimeMillis();
                            if (!dl0Var18.V && dl0Var18.c0 == null && jUptimeMillis - dl0Var18.W >= 800) {
                                if (PrivilegeManager.e(context3).n() == null) {
                                    OverlayPanelView dm0Var8 = dl0Var18.z;
                                    if (dm0Var8 != null) {
                                        dm0Var8.n(2, context3.getString(com.example.R.string.hd_enable_access));
                                    }
                                } else {
                                    dl0Var18.V = true;
                                    dl0Var18.W = jUptimeMillis;
                                    dl0Var18.a0 = false;
                                    dl0Var18.Z = false;
                                    dl0Var18.Y = false;
                                    dl0Var18.b0 = null;
                                    if (dl0Var18.z != null) {
                                        handler2.removeCallbacks(dl0Var18.z1);
                                        dl0Var18.M(dl0Var18.z);
                                        dl0Var18.z = null;
                                        dl0Var18.B = false;
                                        dl0Var18.g0(false);
                                    }
                                    dl0Var18.w.setVisibility(4);
                                    OverlayPanelController.R(dl0Var18.x, false);
                                    dl0Var18.f0(dl0Var18.w, dl0Var18.x);
                                    t00 t00Var3 = dl0Var18.h0;
                                    if (t00Var3 != null && !t00Var3.l) {
                                        t00Var3.l = true;
                                        t00Var3.a();
                                    }
                                    mk mkVar = dl0Var18.l0;
                                    if (mkVar != null) {
                                        mkVar.c(true);
                                    }
                                    v10 v10Var2 = dl0Var18.i0;
                                    if (v10Var2 != null && !v10Var2.j) {
                                        v10Var2.j = true;
                                        u10 u10Var = v10Var2.f;
                                        if (u10Var != null) {
                                            u10Var.setVisibility(4);
                                        }
                                    }
                                    kc0 kc0Var3 = dl0Var18.q0;
                                    if (kc0Var3 != null) {
                                        kc0Var3.d(true);
                                    }
                                    for (fr frVar3 : dl0Var18.r0) {
                                        if (frVar3 != null) {
                                            frVar3.g = true;
                                            frVar3.a();
                                        }
                                    }
                                    String str = dl0Var18.b;
                                    AtomicBoolean atomicBoolean = new AtomicBoolean();
                                    handler2.postDelayed(new ik0(dl0Var18, 1, atomicBoolean), 8200L);
                                    handler2.postDelayed(new kk0(dl0Var18, atomicBoolean, str, 0), 200L);
                                }
                            }
                        } else if (i10 == 20) {
                            OverlayPanelController dl0Var19 = this.t;
                            if (dl0Var19.A0 == null && !dl0Var19.M && dl0Var19.f) {
                                if (dl0Var19.z != null) {
                                    dl0Var19.l.removeCallbacks(dl0Var19.z1);
                                    dl0Var19.M(dl0Var19.z);
                                    dl0Var19.z = null;
                                    dl0Var19.B = false;
                                    dl0Var19.g0(false);
                                }
                                gp3 gp3Var2 = dl0Var19.k;
                                gp3Var2.getClass();
                                il0 il0Var = new il0();
                                il0Var.i = 90;
                                il0Var.h = true;
                                SharedPreferences sharedPreferences = (SharedPreferences) gp3Var2.i;
                                il0Var.i = Math.max(5, Math.min(720, sharedPreferences.getInt("rest_min", 90)));
                                il0Var.h = sharedPreferences.getBoolean("rest_repeat", true);
                                qt0 qt0Var = new qt0(dl0Var19.j, il0Var, dl0Var19.D0, new hu3(dl0Var19, il0Var, false));
                                OverlayTheme ck0Var8 = dl0Var19.j;
                                if (dl0Var19.a(qt0Var, dl0Var19.H(ck0Var8.f, ck0Var8.g, true))) {
                                    dl0Var19.A0 = qt0Var;
                                } else {
                                    dl0Var19.S();
                                }
                            }
                        } else {
                            this.K.a(0, this.s.a.getString(com.example.R.string.tp_pl_coming_soon));
                        }
                    }
                } else if (i8 == 2) {
                    int iA2 = this.H.a(x3, y3);
                    int i11 = this.T;
                    if (iA2 == i11) {
                        int iE = e(i11);
                        if (iE >= 0) {
                            m(iE, -1);
                        } else {
                            int iE2 = e(-1);
                            if (iE2 < 0) {
                                this.K.a(0, this.s.a.getString(com.example.R.string.tp_pl_menu_full));
                            } else {
                                m(iE2, i11);
                            }
                        }
                    }
                } else if (i8 == 7 && !h(x3, y3)) {
                    this.t.w(null, false);
                }
                this.S = 0;
                return true;
            } else if (actionMasked3 == 2) {
                int i12 = this.S;
                if (i12 == 3) {
                    this.I.a(x3);
                    return true;
                }
                if (i12 == 4) {
                    this.I.b(x3);
                    return true;
                }
            } else if (actionMasked3 == 3) {
                if (this.S == 5) {
                    this.J.c(false);
                }
                this.S = 0;
                return true;
            }
        }
        return true;
    }
}
