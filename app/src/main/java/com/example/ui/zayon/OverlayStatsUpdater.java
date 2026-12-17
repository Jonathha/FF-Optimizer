package com.example.ui.zayon;

/*
 * Reconstructed from:
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/zk0.smali
 * (no JADX output exists for this class)
 *
 * Posted by OverlayStatsSampler on the main thread: stores the latest sampled values in OverlayPanelController and
 * pushes them to the OverlayPanelView indicators (OverlayPanelView.E and OverlayPanelView.F are invalidated).
 * Smali packed-switch: case 0, default = 1.
 */
public final /* synthetic */ class OverlayStatsUpdater implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ OverlayPanelTicker i;
    public final /* synthetic */ int j;
    public final /* synthetic */ int k;

    public /* synthetic */ OverlayStatsUpdater(OverlayPanelTicker rk0Var, int i, int i2, int i3) {
        this.h = i3;
        this.i = rk0Var;
        this.j = i;
        this.k = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.k;
        int i2 = this.j;
        OverlayPanelController dl0Var = this.i.i;
        switch (this.h) {
            case 0:
                dl0Var.x1 = i2;
                dl0Var.y1 = i;
                OverlayPanelView dm0Var = dl0Var.z;
                if (dm0Var != null) {
                    int i3 = dl0Var.w1;
                    int i4 = dl0Var.v1;
                    if (i4 >= 0) {
                        i = i4;
                    }
                    dm0Var.z = i3;
                    dm0Var.A = i2;
                    dm0Var.B = i;
                    dm0Var.E.invalidate();
                    dm0Var.F.invalidate();
                    return;
                }
                return;
            default:
                dl0Var.w1 = i2;
                dl0Var.v1 = i;
                OverlayPanelView dm0Var2 = dl0Var.z;
                if (dm0Var2 != null) {
                    int i5 = dl0Var.x1;
                    if (i < 0) {
                        i = dl0Var.y1;
                    }
                    dm0Var2.z = i2;
                    dm0Var2.A = i5;
                    dm0Var2.B = i;
                    dm0Var2.E.invalidate();
                    dm0Var2.F.invalidate();
                    return;
                }
                return;
        }
    }
}
