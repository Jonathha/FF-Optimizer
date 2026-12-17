package com.example.ui.zayon;

import android.os.Build;
import android.view.WindowManager;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/mk.smali */
public final class mk {
    public final OverlayTheme a;
    public final WindowManager b;
    public final ok c;
    public final qk d = new qk();
    public lk e;
    public WindowManager.LayoutParams f;
    public boolean g;
    public boolean h;
    public float i;
    public float j;

    public mk(OverlayTheme ck0Var, WindowManager windowManager, ok okVar) {
        this.a = ck0Var;
        this.b = windowManager;
        this.c = okVar;
    }

    public final void a() {
        float f;
        ok okVar = this.c;
        float fRound = Math.round((okVar.e * 40.0f) / 10.0f);
        OverlayTheme ck0Var = this.a;
        float f2 = fRound * ck0Var.e;
        int i = okVar.g;
        if (i > 0) {
            int[] iArr = qk.g;
            f = (((i / 100.0f) * 0.15f) + 0.05f) * f2 * 4.0f;
        } else {
            f = 0.0f;
        }
        int iMax = Math.max(1, (int) Math.ceil((ck0Var.e * 4.0f) + (f2 * 1.25f) + 4.0f + f));
        int i2 = okVar.i;
        float f3 = ck0Var.f / 2.0f;
        float f4 = ck0Var.e;
        float f5 = (i2 * 2.0f * f4) + f3;
        float f6 = (okVar.j * 2.0f * f4) + (ck0Var.g / 2.0f);
        float f7 = iMax / 2.0f;
        int iFloor = (int) Math.floor(f5 - f7);
        int iFloor2 = (int) Math.floor(f6 - f7);
        WindowManager.LayoutParams layoutParams = this.f;
        layoutParams.x = iFloor;
        layoutParams.y = iFloor2;
        layoutParams.width = iMax;
        layoutParams.height = iMax;
        this.i = f5 - iFloor;
        this.j = f6 - iFloor2;
        this.e.setAlpha(1.0f);
        this.f.alpha = Math.min(okVar.f / 100.0f, 0.7f);
    }

    public final void b() {
        boolean z = this.g;
        WindowManager windowManager = this.b;
        if (!z || !this.c.b) {
            lk lkVar = this.e;
            if (lkVar == null) {
                return;
            }
            try {
                windowManager.removeViewImmediate(lkVar);
            } catch (RuntimeException unused) {
            }
            this.e = null;
            return;
        }
        if (this.e != null) {
            a();
            try {
                windowManager.updateViewLayout(this.e, this.f);
            } catch (RuntimeException unused2) {
            }
            this.e.invalidate();
            return;
        }
        this.e = new lk(this);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(1, 1, 2038, 16778008, -3);
        layoutParams.gravity = 8388659;
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            layoutParams.layoutInDisplayCutoutMode = 3;
            layoutParams.setFitInsetsTypes(0);
        } else if (i >= 28) {
            layoutParams.layoutInDisplayCutoutMode = i >= 30 ? 3 : 1;
        }
        this.f = layoutParams;
        a();
        this.e.setVisibility(this.h ? 4 : 0);
        try {
            windowManager.addView(this.e, this.f);
        } catch (RuntimeException unused3) {
            this.e = null;
        }
    }

    public final void c(boolean z) {
        this.h = z;
        lk lkVar = this.e;
        if (lkVar != null) {
            lkVar.setVisibility(z ? 4 : 0);
        }
    }
}
