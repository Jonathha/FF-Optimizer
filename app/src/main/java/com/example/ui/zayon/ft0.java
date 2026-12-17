package com.example.ui.zayon;

/*
 * Reconstructed from:
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/ft0.smali
 *
 * Shared class used by gt0/OverlayResolutionView (display resolution preset entry)
 * and Media3 track ID generation. Name preserved.
 */
public final class ft0 {
    public final String a;
    public final int b;
    public final int c;
    public int d;
    public String e;

    public ft0(int i, int i2, int i3) {
        this.a = i != Integer.MIN_VALUE ? i + "/" : "";
        this.b = i2;
        this.c = i3;
        this.d = Integer.MIN_VALUE;
        this.e = "";
    }

    public ft0(String str, int i, int i2, int i3, String str2) {
        this.a = str;
        this.e = str2;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public void a() {
        int i = this.d;
        int i2 = i == Integer.MIN_VALUE ? this.b : i + this.c;
        this.d = i2;
        this.e = this.a + i2;
    }

    public void b() {
        if (this.d == Integer.MIN_VALUE) {
            throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
        }
    }
}
