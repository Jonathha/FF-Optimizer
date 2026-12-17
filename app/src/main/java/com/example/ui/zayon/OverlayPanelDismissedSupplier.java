package com.example.ui.zayon;

import java.util.function.BooleanSupplier;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/hk0.smali */
public final /* synthetic */ class OverlayPanelDismissedSupplier implements BooleanSupplier {
    public final /* synthetic */ int a;
    public final /* synthetic */ OverlayPanelController b;

    public /* synthetic */ OverlayPanelDismissedSupplier(OverlayPanelController dl0Var, int i) {
        this.a = i;
        this.b = dl0Var;
    }

    @Override // java.util.function.BooleanSupplier
    public final boolean getAsBoolean() {
        int i = this.a;
        OverlayPanelController dl0Var = this.b;
        switch (i) {
            case 0:
                break;
        }
        return dl0Var.M;
    }
}
