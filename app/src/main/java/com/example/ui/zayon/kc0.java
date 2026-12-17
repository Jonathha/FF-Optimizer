package com.example.ui.zayon;

import android.os.Build;
import android.view.WindowManager;
import java.util.ArrayList;

public final class kc0 {
    public boolean a;
    public boolean b;
    public boolean c;
    public int d;
    public final Object e;
    public final Object f;
    public final ArrayList g;
    public final ArrayList h;

    public void a(jc0 jc0Var) {
        float f = ((OverlayTheme) this.e).b;
        float f2 = jc0Var.l;
        float f3 = jc0Var.n;
        int iFloor = (int) Math.floor((f2 - f3) * f);
        float f4 = jc0Var.m;
        int iFloor2 = (int) Math.floor((f4 - f3) * f);
        jc0Var.p = iFloor;
        jc0Var.q = iFloor2;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(1, 1, 2038, 16778008, -3);
        layoutParams.gravity = 8388659;
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            layoutParams.layoutInDisplayCutoutMode = 3;
            layoutParams.setFitInsetsTypes(0);
        } else if (i >= 28) {
            layoutParams.layoutInDisplayCutoutMode = i >= 30 ? 3 : 1;
        }
        layoutParams.x = iFloor;
        layoutParams.y = iFloor2;
        layoutParams.width = ((int) Math.ceil((f2 + f3) * f)) - iFloor;
        layoutParams.height = ((int) Math.ceil((f4 + f3) * f)) - iFloor2;
        layoutParams.alpha = (this.d / 100.0f) * 0.3f;
        jc0Var.setVisibility(this.c ? 4 : 0);
        try {
            ((WindowManager) this.f).addView(jc0Var, layoutParams);
            ((ArrayList) this.h).add(jc0Var);
        } catch (RuntimeException unused) {
        }
    }

    public void b() {
        ArrayList arrayList = (ArrayList) this.g;
        if (!this.a || this.b || arrayList.isEmpty() || this.d <= 0) {
            c();
            return;
        }
        if (((ArrayList) this.h).isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                int i3 = i2 + 1;
                OverlayMacroConfig hl0Var = (OverlayMacroConfig) arrayList.get(i2);
                if (hl0Var.e) {
                    a(new jc0(this, hl0Var.c, hl0Var.d, 14.0f, 0.0f));
                }
                i2 = i3;
            }
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj = arrayList.get(i);
                i++;
                OverlayMacroConfig hl0Var2 = (OverlayMacroConfig) obj;
                float f = hl0Var2.a;
                float f2 = hl0Var2.b;
                float f3 = hl0Var2.f / 2.0f;
                a(new jc0(this, f, f2, 2.0f + f3, f3));
            }
        }
    }

    public void c() {
        ArrayList arrayList = (ArrayList) this.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            try {
                ((WindowManager) this.f).removeViewImmediate((jc0) obj);
            } catch (RuntimeException unused) {
            }
        }
        arrayList.clear();
    }

    public void d(boolean z) {
        this.c = z;
        ArrayList arrayList = (ArrayList) this.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((jc0) obj).setVisibility(z ? 4 : 0);
        }
    }

    public kc0(OverlayTheme ck0Var, WindowManager windowManager, ArrayList arrayList, int i) {
        ArrayList arrayList2 = new ArrayList();
        this.g = arrayList2;
        this.h = new ArrayList();
        this.e = ck0Var;
        this.f = windowManager;
        this.d = i;
        arrayList2.addAll(arrayList);
    }
}
