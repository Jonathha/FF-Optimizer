package com.example.ui.zayon;

import android.os.PowerManager;
import android.os.SystemClock;
import com.example.R;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/rk0.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/rk0.smali (reference for every case)
 *
 * Periodic Runnable dispatcher of the floating panel controller OverlayPanelController.
 * Smali packed-switch: cases 0..3, default = 4.
 *   case 0 -> 1 s countdown tick (OverlayResolutionView dial)
 *   case 1 -> 3 s foreground check while panel hidden (a5 case 15)
 *   case 2 -> hidden-for-8-min notification (z21 "hidden_8m")
 *   case 3 -> screen-state poll (y4 case 23)
 *   default -> 1.2 s panel status refresh (OverlayPanelView.r, OverlayStatsSampler workers)
 *
 * Fields used on OverlayPanelController: M = controller destroyed/stopped, f = panel visible, l = main Handler,
 * m / q1 / l1 = worker executors, b = target package name.
 */
public final class OverlayPanelTicker implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ OverlayPanelController i;

    public /* synthetic */ OverlayPanelTicker(OverlayPanelController dl0Var, int i) {
        this.h = i;
        this.i = dl0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.h) {
            case 0: {
                // 1 s countdown: decrements W0, updates the dial, and times out at 0.
                OverlayPanelController panel = this.i;
                if (panel.V0) {
                    int secondsLeft = panel.W0 - 1;
                    panel.W0 = secondsLeft;
                    if (secondsLeft <= 0) {
                        panel.u(panel.a.getString(com.example.R.string.hd_res_timeout), false);
                        return;
                    }
                    OverlayResolutionView countdownDial = panel.T0;
                    if (countdownDial != null) {
                        long now = SystemClock.uptimeMillis();
                        countdownDial.countdownSecondsLeft = secondsLeft;
                        countdownDial.countdownArcTween.c((1.0f - (secondsLeft / 8.0f)) * 131.9f, now);
                        countdownDial.countdownWarnTween.c(secondsLeft > 3 ? 0.0f : 1.0f, now);
                        countdownDial.invalidate();
                    }
                    panel.l.postDelayed(this, 1000L);
                    return;
                }
                return;
            }
            case 1: {
                // 3 s foreground check while the panel is hidden.
                if (!this.i.M) {
                    OverlayPanelController panel = this.i;
                    if (!panel.f && panel.b != null) {
                        panel.l.postDelayed(this, 3000L);
                        if (!this.i.m1) {
                            PrivilegeManager v1Instance = PrivilegeManager.e(this.i.a);
                            if (v1Instance.n() != null) {
                                this.i.m1 = true;
                                OverlayPanelController panelForCheck = this.i;
                                panelForCheck.l1.execute(new a5(15, (Object) this, (Object) v1Instance, panelForCheck.b));
                                return;
                            }
                        }
                    }
                }
                return;
            }
            case 2: {
                // Panel hidden for 8 minutes (480000 ms): emits "hidden_8m".
                if (!this.i.M) {
                    OverlayPanelController panel = this.i;
                    if (!panel.f && System.currentTimeMillis() - panel.h >= 480000) {
                        panel.c.accept("hidden_8m");
                        return;
                    }
                    return;
                }
                return;
            }
            case 3: {
                // Screen-state poll: 10 s when the screen is off, otherwise runs y4(23) and re-posts at 2 s.
                if (!this.i.M) {
                    OverlayPanelController panel = this.i;
                    if (panel.g1 == null) {
                        PowerManager powerManager = (PowerManager) panel.a.getSystemService("power");
                        if (powerManager != null && !powerManager.isInteractive()) {
                            this.i.l.postDelayed(this, 10000L);
                            return;
                        }
                        this.i.m.execute(new y4(23, this));
                        this.i.l.postDelayed(this, 2000L);
                        return;
                    }
                    return;
                }
                return;
            }
            default: {
                // 1.2 s panel status refresh.
                OverlayPanelController panel = this.i;
                if (panel.z == null || panel.M) {
                    return;
                }
                panel.l.postDelayed(this, 1200L);
                OverlayPanelController panelAfter = this.i;
                if (panelAfter.z.O != 0) {
                    return;
                }
                if (!panelAfter.t1) {
                    panelAfter.t1 = true;
                    this.i.m.execute(new OverlayStatsSampler(this, 0));
                }
                if (!this.i.u1) {
                    this.i.u1 = true;
                    this.i.q1.execute(new OverlayStatsSampler(this, 1));
                    return;
                }
                return;
            }
        }
    }
}
