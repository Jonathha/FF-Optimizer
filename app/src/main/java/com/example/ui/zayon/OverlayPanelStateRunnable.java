package com.example.ui.zayon;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/bm0.smali */
public final /* synthetic */ class OverlayPanelStateRunnable implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ OverlayPanelView i;

    public /* synthetic */ OverlayPanelStateRunnable(OverlayPanelView dm0Var, int i) {
        this.h = i;
        this.i = dm0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        OverlayPanelView dm0Var = this.i;
        switch (i) {
            case 0:
                dm0Var.O = 2;
                dm0Var.L.setVisibility(4);
                break;
            default:
                dm0Var.O = 0;
                dm0Var.N.setVisibility(8);
                if (!dm0Var.w) {
                    dm0Var.t.C();
                }
                break;
        }
    }
}
