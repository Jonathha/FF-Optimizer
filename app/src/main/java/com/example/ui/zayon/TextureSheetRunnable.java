package com.example.ui.zayon;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/g31.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/g31.smali
 *
 * Case 3 decoupled from ZyCore.premiumVerified() so Light Texture Extreme mode
 * remains unlocked without remote VIP/token verification.
 */
public final /* synthetic */ class TextureSheetRunnable implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ TextureSheet i;

    public /* synthetic */ TextureSheetRunnable(TextureSheet q31Var, int i) {
        this.h = i;
        this.i = q31Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        TextureSheet q31Var = this.i;
        switch (i) {
            case 0:
                if (!q31Var.Q0) {
                    q31Var.u.setVisibility(8);
                }
                break;
            case 1:
                q31Var.L0 = !q31Var.L0;
                q31Var.N0 = 3;
                q31Var.n(true);
                break;
            case 2:
                q31Var.M0 = !q31Var.M0;
                q31Var.N0 = 3;
                q31Var.n(true);
                break;
            case 3:
                if (!q31Var.P0) {
                    q31Var.I0 = true;
                    q31Var.n(false);
                }
                break;
            default:
                q31Var.f.setLayerType(0, null);
                break;
        }
    }
}
