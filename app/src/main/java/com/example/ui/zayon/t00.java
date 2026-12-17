package com.example.ui.zayon;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.os.Build;
import android.view.WindowManager;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/t00.smali */
public final class t00 {
    public final OverlayTheme a;
    public final WindowManager b;
    public final a91 c;
    public final fg0 d;
    public s00 e;
    public wf0 f;
    public WindowManager.LayoutParams g;
    public WindowManager.LayoutParams h;
    public float i;
    public float j;
    public boolean k;
    public boolean l;
    public boolean m;
    public ValueAnimator n;
    public ValueAnimator o;
    public boolean q;
    public int[] r;
    public final boolean[] p = new boolean[7];
    public String s = "";

    public t00(OverlayTheme ck0Var, WindowManager windowManager, String str) {
        this.a = ck0Var;
        this.b = windowManager;
        this.c = new a91(ck0Var.a);
        c();
        this.d = new fg0(ck0Var.a, str, new i1(5, this));
    }

    public static WindowManager.LayoutParams d(int i, int i2, boolean z) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(i, i2, 2038, !z ? 16778040 : 16778024, -3);
        layoutParams.gravity = 8388659;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 30) {
            layoutParams.layoutInDisplayCutoutMode = 3;
            layoutParams.setFitInsetsTypes(0);
            return layoutParams;
        }
        if (i3 >= 28) {
            layoutParams.layoutInDisplayCutoutMode = i3 >= 30 ? 3 : 1;
        }
        return layoutParams;
    }

    public final void a() {
        s00 s00Var = this.e;
        int i = 4;
        if (s00Var != null) {
            s00Var.setVisibility(this.l ? 4 : 0);
        }
        wf0 wf0Var = this.f;
        if (wf0Var != null) {
            if (!this.l && (!this.m || wf0Var.x > 0.0f)) {
                i = 0;
            }
            wf0Var.setVisibility(i);
        }
    }

    public final void b() {
        wf0 wf0Var = this.f;
        if (wf0Var == null || this.h == null) {
            return;
        }
        int iMax = Math.max(1, (int) Math.ceil(wf0Var.a(wf0Var.E) * wf0Var.i));
        WindowManager.LayoutParams layoutParams = this.h;
        if (iMax == layoutParams.width) {
            return;
        }
        layoutParams.width = iMax;
        e(this.i, this.j);
        h();
    }

    public final void c() {
        a91 a91Var = this.c;
        int i = 0;
        this.q = ((SharedPreferences) a91Var.i).getBoolean("on", false);
        SharedPreferences sharedPreferences = (SharedPreferences) a91Var.i;
        this.m = sharedPreferences.getBoolean("collapsed", false);
        while (true) {
            boolean[] zArr = this.p;
            if (i >= zArr.length) {
                return;
            }
            zArr[i] = sharedPreferences.getBoolean(b60.l(i, "en_"), a91.l[i]);
            i++;
        }
    }

    public final void e(float f, float f2) {
        OverlayTheme ck0Var = this.a;
        float f3 = ck0Var.e;
        float f4 = 36.0f * f3;
        float f5 = this.m ? f4 : (f3 * 6.0f) + f4 + this.h.width;
        float f6 = 8.0f * f3;
        float fMax = Math.max(f6, ck0Var.h);
        float fMax2 = (ck0Var.f - Math.max(f6, ck0Var.i)) - f5;
        float f7 = (ck0Var.g - f6) - f4;
        this.i = Math.max(fMax, Math.min(Math.max(fMax, fMax2), f));
        this.j = Math.max(f6, Math.min(Math.max(f6, f7), f2));
        WindowManager.LayoutParams layoutParams = this.g;
        layoutParams.x = Math.round(this.i - ((layoutParams.width - f4) / 2.0f));
        WindowManager.LayoutParams layoutParams2 = this.g;
        layoutParams2.y = Math.round(this.j - ((layoutParams2.height - f4) / 2.0f));
        this.h.x = Math.round((f3 * 6.0f) + this.i + f4);
        this.h.y = Math.round(((f4 - f4) / 2.0f) + this.j);
    }

    public final void f() {
        boolean z = this.q;
        fg0 fg0Var = this.d;
        if (!z || !this.k) {
            fg0Var.i();
            g();
            return;
        }
        WindowManager windowManager = this.b;
        s00 s00Var = this.e;
        boolean[] zArr = this.p;
        if (s00Var == null) {
            OverlayTheme ck0Var = this.a;
            float f = ck0Var.e;
            wf0 wf0Var = new wf0(ck0Var);
            this.f = wf0Var;
            boolean[] zArr2 = wf0Var.z;
            System.arraycopy(zArr, 0, zArr2, 0, zArr2.length);
            wf0Var.invalidate();
            int[] iArr = this.r;
            if (iArr != null) {
                this.f.f(iArr, this.s);
            }
            wf0 wf0Var2 = this.f;
            wf0Var2.x = this.m ? 0.0f : 1.0f;
            wf0Var2.invalidate();
            this.f.setAlpha(this.m ? 0.0f : 1.0f);
            this.e = new s00(this);
            int iMax = Math.max(Math.round(ck0Var.b * 48.0f), Math.round(ck0Var.e * 36.0f));
            this.g = d(iMax, iMax, true);
            wf0 wf0Var3 = this.f;
            WindowManager.LayoutParams layoutParamsD = d(Math.max(1, (int) Math.ceil(wf0Var3.a(wf0Var3.E) * wf0Var3.i)), Math.round(36.0f * f), false);
            this.h = layoutParamsD;
            layoutParamsD.alpha = 0.8f;
            a();
            a91 a91Var = this.c;
            e(((SharedPreferences) a91Var.i).getFloat("x", 24.0f) * f, ((SharedPreferences) a91Var.i).getFloat("y", 16.0f) * f);
            try {
                windowManager.addView(this.f, this.h);
                windowManager.addView(this.e, this.g);
            } catch (RuntimeException unused) {
                g();
            }
        }
        if (this.e == null || this.m) {
            fg0Var.i();
        } else {
            fg0Var.h(zArr);
        }
    }

    public final void g() {
        hd.d(this.n);
        hd.d(this.o);
        this.o = null;
        this.n = null;
        s00 s00Var = this.e;
        WindowManager windowManager = this.b;
        if (s00Var != null) {
            try {
                windowManager.removeViewImmediate(s00Var);
            } catch (RuntimeException unused) {
            }
        }
        wf0 wf0Var = this.f;
        if (wf0Var != null) {
            try {
                windowManager.removeViewImmediate(wf0Var);
            } catch (RuntimeException unused2) {
            }
        }
        this.e = null;
        this.f = null;
    }

    public final void h() {
        try {
            wf0 wf0Var = this.f;
            WindowManager windowManager = this.b;
            if (wf0Var != null) {
                windowManager.updateViewLayout(wf0Var, this.h);
            }
            s00 s00Var = this.e;
            if (s00Var != null) {
                windowManager.updateViewLayout(s00Var, this.g);
            }
        } catch (RuntimeException unused) {
        }
    }
}
