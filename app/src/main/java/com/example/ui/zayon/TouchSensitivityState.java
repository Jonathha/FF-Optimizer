package com.example.ui.zayon;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/jl0.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/jl0.smali
 *
 * Sensitivity / Touch optimization state model (used by OverlayPanelView, TouchSensitivityPanelView, OverlayPanelController).
 * Names preserved.
 */
public final class TouchSensitivityState {
    public boolean a;
    public boolean b;
    public int c = 1;
    public final float[] d = {1.4f, 1.4f, 1.4f, 1.4f};
    public final float[] e = {1.4f, 1.4f, 1.4f, 1.4f};

    public final TouchSensitivityState a() {
        TouchSensitivityState jl0Var = new TouchSensitivityState();
        jl0Var.a = this.a;
        jl0Var.b = this.b;
        jl0Var.c = this.c;
        System.arraycopy(this.d, 0, jl0Var.d, 0, 4);
        System.arraycopy(this.e, 0, jl0Var.e, 0, 4);
        return jl0Var;
    }
}
