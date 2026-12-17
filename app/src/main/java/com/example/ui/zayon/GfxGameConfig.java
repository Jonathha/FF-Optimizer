package com.example.ui.zayon;

/*
 * Recovered from ORIGINAIS/Zayon_v1.0.6(14)_src/smali/t20.smali (original class name: t20), cross-checked
 * against the smali (fields a..t, <init>, a(), b(int,int,int), c(String), d(u20), e(), f()).
 *
 * Per-game graphics/GFX configuration model serialized in "zayon_gfx" SharedPreferences
 * (used by v20, p00, GameSpaceActivity, and u20 capability gating via d(u20)).
 */
public final class GfxGameConfig {
    public int a;
    public boolean f;
    public int g;
    public int h;
    public boolean i;
    public int j;
    public boolean k;
    public int l;
    public boolean n;
    public boolean o;
    public boolean p;
    public int s;
    public int b = 10;
    public int c = -1;
    public int d = 100;
    public int e = 4;
    public int m = 1;
    public int q = 70;
    public int r = 10;
    public int t = 3;

    public static int b(int i, int i2, int i3) {
        return Math.max(i2, Math.min(i3, i));
    }

    public static GfxGameConfig c(String str) {
        GfxGameConfig t20Var = new GfxGameConfig();
        if (str != null) {
            try {
                String[] strArrSplit = str.split(",");
                int i = Integer.parseInt(strArrSplit[0]);
                if (i <= 0) {
                    i = 0;
                } else if (strArrSplit.length < 15) {
                    int[] iArr = GfxProfileApplier.a;
                    if (i < 4) {
                        i = iArr[i];
                    }
                }
                t20Var.a = i;
                t20Var.b = b(Integer.parseInt(strArrSplit[1]), 8, 20);
                int i2 = Integer.parseInt(strArrSplit[2]);
                int[] iArr2 = GfxProfileApplier.a;
                t20Var.c = b(i2, -1, 2);
                t20Var.d = b(Integer.parseInt(strArrSplit[3]), 50, 100);
                t20Var.e = b(Integer.parseInt(strArrSplit[4]), 0, 4);
                t20Var.f = "1".equals(strArrSplit[5]);
                t20Var.g = b(Integer.parseInt(strArrSplit[6]), 0, 2);
                t20Var.h = b(Integer.parseInt(strArrSplit[7]), 0, 2);
                t20Var.i = "1".equals(strArrSplit[8]);
                t20Var.j = b(Integer.parseInt(strArrSplit[9]), 0, 2);
                if (strArrSplit.length >= 15) {
                    t20Var.k = "1".equals(strArrSplit[10]);
                    t20Var.l = Math.max(-1, Math.min(3, Integer.parseInt(strArrSplit[11])));
                    t20Var.m = Math.max(0, Math.min(4, Integer.parseInt(strArrSplit[12])));
                    t20Var.n = "1".equals(strArrSplit[13]);
                    t20Var.o = "1".equals(strArrSplit[14]);
                }
                if (strArrSplit.length >= 20) {
                    t20Var.p = "1".equals(strArrSplit[15]);
                    t20Var.q = b((Integer.parseInt(strArrSplit[16]) / 5) * 5, 50, 90);
                    t20Var.r = b(Integer.parseInt(strArrSplit[17]), 8, 20);
                    t20Var.s = b(Integer.parseInt(strArrSplit[18]), 0, 2);
                    t20Var.t = b(Integer.parseInt(strArrSplit[19]), 0, 3);
                }
            } catch (RuntimeException unused) {
                return new GfxGameConfig();
            }
        }
        return t20Var;
    }

    public final boolean a() {
        return this.a <= 0 && this.b == 10 && this.c < 0 && this.d == 100 && this.e == 4 && !this.f && this.g != 1 && this.h == 0 && !this.i && this.j == 0 && !this.p;
    }

    public final GfxGameConfig d(GfxDeviceCapabilities u20Var) {
        GfxGameConfig t20VarC = c(e());
        if (this.p) {
            if (u20Var.a) {
                t20VarC.d = this.q;
            }
            if (u20Var.b) {
                t20VarC.b = this.r;
            }
            if (u20Var.c) {
                int i = this.s;
                t20VarC.c = i == 0 ? -1 : GfxProfileApplier.c[i];
            }
            if (u20Var.d) {
                int i2 = this.t;
                if (i2 >= 3) {
                    i2 = 4;
                }
                t20VarC.e = i2;
            }
        }
        return t20VarC;
    }

    public final String e() {
        return this.a + "," + this.b + "," + this.c + "," + this.d + "," + this.e + "," + (this.f ? 1 : 0) + "," + this.g + "," + this.h + "," + (this.i ? 1 : 0) + "," + this.j + "," + (this.k ? 1 : 0) + "," + this.l + "," + this.m + "," + (this.n ? 1 : 0) + "," + (this.o ? 1 : 0) + "," + (this.p ? 1 : 0) + "," + this.q + "," + this.r + "," + this.s + "," + this.t;
    }

    public final boolean f() {
        return a() && this.g == 0 && !this.k && this.l == 0 && this.m == 1 && !this.n && !this.o && this.q == 70 && this.r == 10 && this.s == 0 && this.t == 3;
    }
}
