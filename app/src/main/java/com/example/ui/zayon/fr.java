package com.example.ui.zayon;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.view.WindowManager;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/fr.smali */
public final class fr {
    public final OverlayTheme a;
    public final WindowManager b;
    public OverlayControlConfig c;
    public er d;
    public boolean e;
    public boolean f;
    public boolean g;

    public fr(OverlayTheme ck0Var, WindowManager windowManager, OverlayControlConfig fl0Var) {
        this.a = ck0Var;
        this.b = windowManager;
        this.c = fl0Var;
    }

    public static float b(OverlayTheme ck0Var, OverlayControlConfig fl0Var) {
        float f = ck0Var.f / ck0Var.b;
        float f2 = fl0Var.d / 2.0f;
        float f3 = (fl0Var.a == 2 ? 0.8f : 0.72f) * f;
        float f4 = fl0Var.g;
        if (f4 >= 0.0f) {
            f3 = f4;
        }
        return Math.max(f2 + 8.0f, Math.min((f - 8.0f) - f2, f3));
    }

    public static float c(OverlayTheme ck0Var, OverlayControlConfig fl0Var) {
        float f = ck0Var.g / ck0Var.b;
        float f2 = fl0Var.d / 2.0f;
        float f3 = (fl0Var.a == 2 ? 0.62f : 0.5f) * f;
        float f4 = fl0Var.h;
        if (f4 >= 0.0f) {
            f3 = f4;
        }
        return Math.max(f2 + 8.0f, Math.min((f - 8.0f) - f2, f3));
    }

    public static void d(Canvas canvas, int i, float f, float f2, float f3, int i2, int i3, Paint paint, Paint paint2) {
        float f4 = f3 / 2.0f;
        boolean z = i == 2;
        if (!z) {
            paint.setColor(OverlayTheme.a(i3, 0.25f));
            canvas.drawCircle(f, f2, f4, paint);
        }
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setColor(i2);
        paint2.setStrokeWidth(3.0f);
        canvas.drawCircle(f, f2, f4 - 1.5f, paint2);
        if (z) {
            return;
        }
        paint.setColor(i2);
        canvas.drawCircle(f, f2, f3 * 0.11f, paint);
    }

    public final void a() {
        int i;
        er erVar = this.d;
        if (erVar != null) {
            if (this.g) {
                i = 4;
            } else {
                i = this.c.b ? 0 : 8;
            }
            erVar.setVisibility(i);
        }
    }

    public final void e() {
        if (this.e && !this.f) {
            OverlayControlConfig fl0Var = this.c;
            if (fl0Var.e > 0) {
                if (this.d != null) {
                    a();
                    return;
                }
                OverlayTheme ck0Var = this.a;
                float f = ck0Var.b;
                float f2 = (fl0Var.d + 4.0f) * f;
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(1, 1, 2038, 16778008, -3);
                layoutParams.gravity = 8388659;
                int i = Build.VERSION.SDK_INT;
                if (i >= 30) {
                    layoutParams.layoutInDisplayCutoutMode = 3;
                    layoutParams.setFitInsetsTypes(0);
                } else if (i >= 28) {
                    layoutParams.layoutInDisplayCutoutMode = i >= 30 ? 3 : 1;
                }
                int iCeil = (int) Math.ceil(f2);
                layoutParams.height = iCeil;
                layoutParams.width = iCeil;
                layoutParams.x = Math.round((b(ck0Var, this.c) * f) - (layoutParams.width / 2.0f));
                layoutParams.y = Math.round((c(ck0Var, this.c) * f) - (layoutParams.height / 2.0f));
                layoutParams.alpha = (this.c.e / 100.0f) * 0.3f;
                this.d = new er(this);
                a();
                try {
                    this.b.addView(this.d, layoutParams);
                    return;
                } catch (RuntimeException unused) {
                    this.d = null;
                    return;
                }
            }
        }
        f();
    }

    public final void f() {
        er erVar = this.d;
        if (erVar == null) {
            return;
        }
        try {
            this.b.removeViewImmediate(erVar);
        } catch (RuntimeException unused) {
        }
        this.d = null;
    }

    public final void g(OverlayControlConfig fl0Var) {
        OverlayControlConfig fl0Var2 = this.c;
        boolean z = fl0Var2.d == fl0Var.d && fl0Var2.e == fl0Var.e && fl0Var2.g == fl0Var.g && fl0Var2.h == fl0Var.h;
        this.c = fl0Var;
        if (this.d != null && z) {
            a();
        } else {
            f();
            e();
        }
    }
}
