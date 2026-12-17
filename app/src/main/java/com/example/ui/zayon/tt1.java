package com.example.ui.zayon;

/*
 * Reconstructed from:
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/tt1.smali
 *
 * Shared R8 holder class used by OverlayResolutionView (validation status: h = severity, i = title, j = detail),
 * xp3 (k flag holder), and fc1.u (returns default value j when Phenotype backend u72/t52 is absent).
 * Name preserved (already referenced by xp3 and fc1).
 */
public class tt1 {
    public int h;
    public Object i;
    public Object j;

    public tt1(int i, Object obj, String str) {
        this.i = str;
        this.j = obj;
        this.h = i;
    }

    public tt1(Object obj, int i, Object obj2) {
        this.h = i;
        this.i = obj;
        this.j = obj2;
    }

    public Object v() {
        return this.j;
    }
}
