package com.example.ui.zayon;

/*
 * Recovered from:
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/hl0.smali
 *
 * Overlay touch macro slot configuration and default 4-step drag curve.
 * Original class name: hl0.
 */
public final class OverlayMacroConfig {
    public static final int[][] i = {
        new int[]{40, 0},
        new int[]{70, 6},
        new int[]{120, 30},
        new int[]{0, 40}
    };
    public float a;
    public float b;
    public float c;
    public float d;
    public boolean e;
    public int f = 56;
    public int g = 0;
    public final int[][] h = b(i);

    public static int[][] b(int[][] iArr) {
        int[][] iArr2 = new int[4][2];
        for (int i2 = 0; i2 < 4; i2++) {
            System.arraycopy(iArr[i2], 0, iArr2[i2], 0, 2);
        }
        return iArr2;
    }

    public final OverlayMacroConfig a() {
        OverlayMacroConfig hl0Var = new OverlayMacroConfig();
        hl0Var.a = this.a;
        hl0Var.b = this.b;
        hl0Var.c = this.c;
        hl0Var.d = this.d;
        hl0Var.e = this.e;
        hl0Var.f = this.f;
        hl0Var.g = this.g;
        for (int i2 = 0; i2 < 4; i2++) {
            System.arraycopy(this.h[i2], 0, hl0Var.h[i2], 0, 2);
        }
        return hl0Var;
    }
}
