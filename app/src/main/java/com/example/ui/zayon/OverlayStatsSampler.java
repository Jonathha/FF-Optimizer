package com.example.ui.zayon;

/*
 * Reconstructed from:
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/yk0.smali
 * (no JADX output exists for this class)
 *
 * Background samplers started by OverlayPanelTicker (default case, every 1.2 s) for the panel indicators.
 * Smali packed-switch: case 0, default = 1.
 *   case 0 -> gq.f / gq.b values, clears OverlayPanelController.t1, posts OverlayStatsUpdater (mode 0)
 *   case 1 -> mx.e() / ik.c() values, clears OverlayPanelController.u1, posts OverlayStatsUpdater (mode 1)
 */
public final /* synthetic */ class OverlayStatsSampler implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ OverlayPanelTicker i;

    public /* synthetic */ OverlayStatsSampler(OverlayPanelTicker rk0Var, int i) {
        this.h = i;
        this.i = rk0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        OverlayPanelTicker rk0Var = this.i;
        switch (this.h) {
            case 0:
                int iF = gq.f(rk0Var.i.a);
                float[] fArrB = gq.b();
                int iRound = fArrB == null ? 0 : Math.round(fArrB[1] * 100.0f);
                rk0Var.i.t1 = false;
                rk0Var.i.l.post(new OverlayStatsUpdater(rk0Var, iF, iRound, 0));
                return;
            default:
                int iE = -1;
                int iRound2 = -1;
                try {
                    OverlayPanelController dl0Var = rk0Var.i;
                    if (dl0Var.r1 == null) {
                        dl0Var.r1 = new mx(rk0Var.i.a, rk0Var.i.b);
                    }
                    iE = rk0Var.i.r1.e();
                } catch (Throwable unused) {
                    iE = -1;
                }
                try {
                    OverlayPanelController dl0Var2 = rk0Var.i;
                    if (dl0Var2.s1 == null) {
                        dl0Var2.s1 = new ik(dl0Var2.a);
                    }
                    float fC = rk0Var.i.s1.c();
                    if (!Float.isNaN(fC)) {
                        iRound2 = Math.round(fC * 100.0f);
                    }
                } catch (Throwable unused2) {
                }
                rk0Var.i.u1 = false;
                rk0Var.i.l.post(new OverlayStatsUpdater(rk0Var, iE, iRound2, 1));
                return;
        }
    }
}
