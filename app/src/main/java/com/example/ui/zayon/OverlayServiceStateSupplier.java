package com.example.ui.zayon;

import com.zayon.optimize.overlay.OverlayService;
import java.util.function.BooleanSupplier;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/fk0.smali */
public final /* synthetic */ class OverlayServiceStateSupplier implements BooleanSupplier {
    public final /* synthetic */ int a;

    public /* synthetic */ OverlayServiceStateSupplier(int i) {
        this.a = i;
    }

    @Override // java.util.function.BooleanSupplier
    public final boolean getAsBoolean() {
        switch (this.a) {
            case 0:
                return OverlayService.q;
            default:
                return OverlayService.c();
        }
    }
}
