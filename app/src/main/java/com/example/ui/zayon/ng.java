package com.example.ui.zayon;

import java.util.Comparator;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/ng.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/ng.smali
 *
 * PARTIAL, on purpose. R8-merged Comparator dispatcher. Rebuilt with case 0
 * (Palette ColorCutQuantizer Vbox volume ordering used by pg) and cases 13/14
 * (t, u used by gc0). Unrelated cases are omitted. Shared helpers stay by
 * reference (PaletteColorBox, gh1). Name preserved.
 */
public final class ng implements Comparator {
    public final /* synthetic */ int h;

    public /* synthetic */ ng(int i) {
        this.h = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((PaletteColorBox) obj2).b() - ((PaletteColorBox) obj).b();
            default:
                return 0;
        }
    }
}
