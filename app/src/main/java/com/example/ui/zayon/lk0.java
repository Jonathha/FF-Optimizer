package com.example.ui.zayon;

import android.content.Context;
import android.content.SharedPreferences;

/*
 * Runnable of the floating panel controller OverlayPanelController (R8-merged, 3 cases).
 * Reference: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/lk0.smali
 * Smali packed-switch: case 0 -> pswitch_1, case 1 -> pswitch_0, default (2) -> fall-through block.
 *
 *   case 0  -> applies the master on/off state (field j) to the OverlayPanelController feature helpers n, o, p, q,
 *              then applies the graphics profile (on) or restores the saved one (off).
 *   case 1  -> stores field j in OverlayPanelController.L0 and calls OverlayPanelController.b0().
 *   default -> sets the "stopped" flag on helpers o and p, then (when j is false)
 *              runs GfxProfileApplier.s(context, OverlayServiceStateSupplier(0)).
 */
public final /* synthetic */ class lk0 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ OverlayPanelController i;
    public final /* synthetic */ boolean j;

    public /* synthetic */ lk0(OverlayPanelController dl0Var, boolean z, int i) {
        this.h = i;
        this.i = dl0Var;
        this.j = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.h) {
            case 0: {
                OverlayPanelController panel = this.i;
                boolean enabled = this.j;
                // Notification blocker (OverlayPanelController.notificationBlocker): on when enabled and its saved "on" flag is set, otherwise off.
                if (enabled && panel.notificationBlocker.prefs.getBoolean("on", false)) {
                    panel.notificationBlocker.blockNotifications();
                } else {
                    panel.notificationBlocker.restoreNotifications();
                }
                // Battery saver (OverlayPanelController.batterySaver): same rule, saved "on" flag read from its prefs.
                if (enabled && panel.batterySaver.prefs.getBoolean("on", false)) {
                    panel.batterySaver.enableBatterySaver();
                } else {
                    panel.batterySaver.disableBatterySaver();
                }
                // Show touches (OverlayPanelController.showTouches): same rule, saved "on" flag read from its prefs.
                if (enabled && panel.showTouches.prefs.getBoolean("on", false)) {
                    panel.showTouches.applyShowTouches();
                } else {
                    panel.showTouches.restoreShowTouches();
                }
                NetworkOptimizer network = panel.network;
                network.active = enabled;
                network.requestSync();
                Context context = panel.a;
                if (enabled) {
                    GfxProfileApplier.c(context, panel.b, new OverlayPanelDismissedSupplier(panel, 1));
                    return;
                }
                // Kept as in the smali: static read of GfxProfileApplier.a before taking the v20 class lock.
                int[] v20Array = GfxProfileApplier.a;
                synchronized (GfxProfileApplier.class) {
                    SharedPreferences gfxStatePrefs = context.getSharedPreferences("zayon_gfx_state", 0);
                    if (gfxStatePrefs.getBoolean("applied", false)) {
                        PrivilegeManager v1Instance = PrivilegeManager.e(context);
                        if (v1Instance.n() == null) {
                            return;
                        }
                        GfxProfileApplier.u(context, v1Instance, gfxStatePrefs);
                        return;
                    }
                    return;
                }
            }
            case 1: {
                OverlayPanelController panel = this.i;
                panel.L0 = Boolean.valueOf(this.j);
                panel.b0();
                return;
            }
            default: {
                OverlayPanelController panel = this.i;
                boolean flag = this.j;
                BatterySaver batterySaver = panel.batterySaver;
                synchronized (batterySaver) {
                    batterySaver.closed = true;
                    batterySaver.disableBatterySaver();
                }
                ShowTouchesHelper showTouches = panel.showTouches;
                synchronized (showTouches) {
                    showTouches.closed = true;
                    showTouches.restoreShowTouches();
                }
                if (flag) {
                    return;
                }
                GfxProfileApplier.s(panel.a, new OverlayServiceStateSupplier(0));
                return;
            }
        }
    }
}
