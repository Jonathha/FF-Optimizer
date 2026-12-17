package com.example.ui.zayon;

/*
 * Reconstructed from:
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/mk0.smali
 * (JADX inlined this class as anonymous Runnables inside dk0; the smali keeps it as a real class.)
 *
 * Posted by dk0 cases 7 and 11: updates the OverlayPanelView toggle state and shows the toast.
 *   case 0 -> OverlayPanelView.h = j  (notification / DND toggle)
 *   other  -> OverlayPanelView.p = j  (touches toggle)
 */
public final /* synthetic */ class OverlayToggleToastRunnable implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ OverlayPanelController i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ String k;
    public final /* synthetic */ int l;

    public /* synthetic */ OverlayToggleToastRunnable(OverlayPanelController dl0Var, boolean z, String str, int i, int i2) {
        this.h = i2;
        this.i = dl0Var;
        this.j = z;
        this.k = str;
        this.l = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.l;
        String str = this.k;
        boolean z = this.j;
        OverlayPanelController dl0Var = this.i;
        switch (this.h) {
            case 0:
                OverlayPanelView dm0Var = dl0Var.z;
                if (dm0Var != null) {
                    dm0Var.h = z;
                    dm0Var.G.invalidate();
                    dl0Var.z.n(i, str);
                    return;
                }
                return;
            default:
                OverlayPanelView dm0Var2 = dl0Var.z;
                if (dm0Var2 != null) {
                    dm0Var2.p = z;
                    dm0Var2.G.invalidate();
                    dl0Var.z.n(i, str);
                    return;
                }
                return;
        }
    }
}
