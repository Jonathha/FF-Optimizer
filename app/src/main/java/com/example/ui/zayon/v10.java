package com.example.ui.zayon;

import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.WindowManager;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/v10.smali */
public final class v10 {
    public final OverlayTheme a;
    public final WindowManager b;
    public final String c;
    public final SharedPreferences d;
    public u10 f;
    public WindowManager.LayoutParams g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public long n;
    public long o;
    public final Handler e = new Handler(Looper.getMainLooper());
    public final s1 p = new s1(11, this);
    public final g7 q = new g7(2, this);

    public v10(OverlayTheme ck0Var, WindowManager windowManager, String str) {
        this.m = true;
        this.a = ck0Var;
        this.b = windowManager;
        this.c = str;
        SharedPreferences sharedPreferences = ck0Var.a.getSharedPreferences("zayon_timer", 0);
        this.d = sharedPreferences;
        boolean z = sharedPreferences.getBoolean("on", false);
        this.h = z;
        if (z) {
            this.m = true;
            this.n = 0L;
            this.o = SystemClock.elapsedRealtime();
        }
    }

    public final float a() {
        SharedPreferences sharedPreferences = this.a.a.getApplicationContext().getSharedPreferences("zayon_monitor", 0);
        return (sharedPreferences.getBoolean("on", false) && sharedPreferences.getFloat("x", 24.0f) == 24.0f && sharedPreferences.getFloat("y", 16.0f) == 16.0f) ? 76.0f : 16.0f;
    }

    public final long b() {
        return this.n + (this.m ? SystemClock.elapsedRealtime() - this.o : 0L);
    }

    public final void c(float f, float f2) {
        OverlayTheme ck0Var = this.a;
        float f3 = ck0Var.e * 8.0f;
        float fMax = Math.max(f3, ck0Var.h);
        float fMax2 = ck0Var.f - Math.max(f3, ck0Var.i);
        WindowManager.LayoutParams layoutParams = this.g;
        float f4 = fMax2 - layoutParams.width;
        float f5 = (ck0Var.g - f3) - layoutParams.height;
        layoutParams.x = Math.round(Math.max(fMax, Math.min(Math.max(fMax, f4), f)));
        this.g.y = Math.round(Math.max(f3, Math.min(Math.max(f3, f5), f2)));
    }

    public final void d() {
        boolean z = this.h;
        WindowManager windowManager = this.b;
        if (!z || !this.i) {
            this.e.removeCallbacks(this.p);
            e(false);
            u10 u10Var = this.f;
            if (u10Var == null) {
                return;
            }
            try {
                windowManager.removeViewImmediate(u10Var);
            } catch (RuntimeException unused) {
            }
            this.f = null;
            return;
        }
        if (this.f != null) {
            return;
        }
        this.f = new u10(this);
        u10 u10Var2 = this.f;
        float f = u10Var2.S.a.e;
        int iRound = Math.round((f * 41.0f) + (49.0f * f) + u10Var2.C);
        OverlayTheme ck0Var = this.a;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(iRound, Math.round(ck0Var.e * 44.0f), 2038, 16778024, -3);
        this.g = layoutParams;
        layoutParams.gravity = 8388659;
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            layoutParams.layoutInDisplayCutoutMode = 3;
            this.g.setFitInsetsTypes(0);
        } else if (i >= 28) {
            layoutParams.layoutInDisplayCutoutMode = i >= 30 ? 3 : 1;
        }
        SharedPreferences sharedPreferences = this.d;
        c(sharedPreferences.getFloat("x", 24.0f) * ck0Var.e, sharedPreferences.getFloat("y", a()) * ck0Var.e);
        this.f.setVisibility(this.j ? 4 : 0);
        try {
            windowManager.addView(this.f, this.g);
            e(true);
            f();
        } catch (RuntimeException unused2) {
            this.f = null;
        }
    }

    public final void e(boolean z) {
        if (z == this.l) {
            return;
        }
        this.l = z;
        g7 g7Var = this.q;
        OverlayTheme ck0Var = this.a;
        if (z) {
            IntentFilter intentFilter = new IntentFilter("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            qv3.g(ck0Var.a, g7Var, intentFilter, null, 2);
        } else {
            this.k = false;
            try {
                ck0Var.a.unregisterReceiver(g7Var);
            } catch (RuntimeException unused) {
            }
        }
    }

    public final void f() {
        Handler handler = this.e;
        s1 s1Var = this.p;
        handler.removeCallbacks(s1Var);
        if (this.f == null || !this.m || this.k) {
            return;
        }
        handler.postDelayed(s1Var, 1005 - (b() % 1000));
    }
}
