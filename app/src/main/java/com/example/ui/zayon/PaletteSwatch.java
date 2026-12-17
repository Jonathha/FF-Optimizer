package com.example.ui.zayon;

import android.graphics.Color;
import java.util.Arrays;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/xl0.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/xl0.smali
 *
 * No decompilation error found. Exact match to Smali (Palette Swatch).
 * Shared helper rg stays by reference. Name preserved.
 */
public final class PaletteSwatch {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public boolean f;
    public int g;
    public int h;
    public float[] i;

    public PaletteSwatch(int i, int i2) {
        this.a = Color.red(i);
        this.b = Color.green(i);
        this.c = Color.blue(i);
        this.d = i;
        this.e = i2;
    }

    public final void a() {
        if (this.f) {
            return;
        }
        int i = this.d;
        int iE = rg.e(4.5f, -1, i);
        int iE2 = rg.e(3.0f, -1, i);
        if (iE != -1 && iE2 != -1) {
            this.h = rg.h(-1, iE);
            this.g = rg.h(-1, iE2);
            this.f = true;
            return;
        }
        int iE3 = rg.e(4.5f, -16777216, i);
        int iE4 = rg.e(3.0f, -16777216, i);
        if (iE3 == -1 || iE4 == -1) {
            this.h = iE != -1 ? rg.h(-1, iE) : rg.h(-16777216, iE3);
            this.g = iE2 != -1 ? rg.h(-1, iE2) : rg.h(-16777216, iE4);
            this.f = true;
        } else {
            this.h = rg.h(-16777216, iE3);
            this.g = rg.h(-16777216, iE4);
            this.f = true;
        }
    }

    public final float[] b() {
        float[] fArr = this.i;
        if (fArr == null) {
            fArr = new float[3];
            this.i = fArr;
        }
        rg.a(this.a, this.b, this.c, fArr);
        return this.i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && PaletteSwatch.class == obj.getClass()) {
            PaletteSwatch xl0Var = (PaletteSwatch) obj;
            if (this.e == xl0Var.e && this.d == xl0Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.d * 31) + this.e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(PaletteSwatch.class.getSimpleName());
        sb.append(" [RGB: #");
        sb.append(Integer.toHexString(this.d));
        sb.append("] [HSL: ");
        sb.append(Arrays.toString(b()));
        sb.append("] [Population: ");
        sb.append(this.e);
        sb.append("] [Title Text: #");
        a();
        sb.append(Integer.toHexString(this.g));
        sb.append("] [Body Text: #");
        a();
        sb.append(Integer.toHexString(this.h));
        sb.append(']');
        return sb.toString();
    }
}
