package com.example.ui.zayon;

/*
 * Recovered from:
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/fl0.smali
 *
 * Configuration for an overlay aim/touch assist slot (drag, stab, fire).
 * Original class name: fl0.
 */
public final class OverlayControlConfig {
    public static final String[] j = {"drag_", "stab_", "fire_"};
    public final int a;
    public boolean b;
    public int c;
    public int d = 120;
    public int e = 40;
    public int f;
    public float g = -1.0f;
    public float h = -1.0f;
    public long i;

    public OverlayControlConfig(int i) {
        this.a = i;
        this.f = i == 1 ? 100 : 0;
        this.c = i == 0 ? 3 : 50;
    }

    public final OverlayControlConfig a() {
        OverlayControlConfig fl0Var = new OverlayControlConfig(this.a);
        fl0Var.b = this.b;
        fl0Var.c = this.c;
        fl0Var.d = this.d;
        fl0Var.e = this.e;
        fl0Var.f = this.f;
        fl0Var.g = this.g;
        fl0Var.h = this.h;
        fl0Var.i = this.i;
        return fl0Var;
    }
}
