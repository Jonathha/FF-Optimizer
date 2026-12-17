package com.example.ui.zayon;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/ok.smali */
public final class ok {
    public static final int o;
    public final SharedPreferences a;
    public boolean b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public boolean l;
    public boolean m;
    public int n;

    static {
        int[] iArr = qk.g;
        o = 16;
    }

    public ok(Context context) {
        this.a = context.getApplicationContext().getSharedPreferences("zayon_crosshair", 0);
        c();
    }

    public static int a(int i, int i2, int i3) {
        return Math.max(i2, Math.min(i3, i));
    }

    public final int b() {
        if (this.m) {
            return this.n;
        }
        int i = this.d;
        if (i == o) {
            return this.l ? this.k : qk.g[8];
        }
        return qk.g[a(i, 0, 15)];
    }

    public final void c() {
        SharedPreferences sharedPreferences = this.a;
        this.b = sharedPreferences.getBoolean("on", false);
        this.c = a(sharedPreferences.getInt("shape", 2), 0, qk.i - 1);
        this.l = sharedPreferences.contains("customColor");
        this.k = sharedPreferences.getInt("customColor", 0) | (-16777216);
        int i = sharedPreferences.getInt("color", 8);
        int i2 = o;
        int iA = a(i, 0, i2);
        this.d = iA;
        if (iA == i2 && !this.l) {
            this.d = 8;
        }
        this.e = a(sharedPreferences.getInt("size10", 10), 5, 25);
        this.f = a(sharedPreferences.getInt("alpha", 100), 20, 100);
        this.g = a(sharedPreferences.getInt("neon", 0), 0, 100);
        this.h = a(sharedPreferences.getInt("rotation", 0), 0, 359);
        this.i = a(sharedPreferences.getInt("x", 0), -99, 99);
        this.j = a(sharedPreferences.getInt("y", 0), -99, 99);
        this.m = false;
    }

    public final void d() {
        SharedPreferences.Editor editorRemove = this.a.edit().putBoolean("on", this.b).putInt("shape", this.c).putInt("color", this.d).putInt("size10", this.e).putInt("alpha", this.f).putInt("neon", this.g).putInt("rotation", this.h).putInt("x", this.i).putInt("y", this.j).remove("stroke10");
        if (this.l) {
            editorRemove.putInt("customColor", this.k);
        }
        editorRemove.apply();
    }
}
