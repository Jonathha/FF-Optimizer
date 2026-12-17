package com.example.ui.zayon;

import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.graphics.Bitmap;
import android.os.Build;
import android.view.WindowManager;
import com.example.R;
import com.zayon.optimize.core.ZyCore;
import com.zayon.optimize.overlay.OverlayService;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/dk0.java (JADX; cases 2, 6, 7, 10, 11, 12, 15 were corrupted)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/dk0.smali (reference for every case)
 *
 * R8-merged Runnable dispatcher of the floating panel controller OverlayPanelController.
 * Smali packed-switch: cases 0..19, default = 20.
 */
public final /* synthetic */ class dk0 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ OverlayPanelController i;

    public /* synthetic */ dk0(OverlayPanelController dl0Var, int i) {
        this.h = i;
        this.i = dl0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.h) {
            case 0: {
                // Shows the panel (V()) when a show was left pending (F0) while it is enabled (D0) and not destroyed.
                OverlayPanelController panel = this.i;
                if (!panel.M && panel.f && panel.D0 && panel.F0) {
                    panel.F0 = false;
                    panel.V();
                    return;
                }
                return;
            }
            case 1: {
                // Calls OverlayPanelController.E().
                this.i.E();
                return;
            }
            case 2: {
                // Worker: when the saved "zayon_gfx_keep" profile (mask bit 2) still matches the target package, records nov_<pkg> with its version and re-applies it (v20.t / GfxProfileApplier.m).
                OverlayPanelController panel = this.i;
                Context context = panel.a;
                String packageName = panel.b;
                int[] iArr = GfxProfileApplier.a;
                synchronized (GfxProfileApplier.class) {
                    SharedPreferences gfxKeepPrefs = context.getApplicationContext().getSharedPreferences("zayon_gfx_keep", 0);
                    if (packageName != null && gfxKeepPrefs.getBoolean("applied", false) && packageName.equals(gfxKeepPrefs.getString("pkg", null)) && (2 & gfxKeepPrefs.getInt("mask", 0)) != 0) {
                        PrivilegeManager v1Instance = PrivilegeManager.e(context);
                        if (v1Instance.n() == null) {
                            return;
                        }
                        iu vxResult = v1Instance.l(ZyCore.vxCmd(5, 0, 0, 0, null, null));
                        if (vxResult.b != -1 && ZyCore.vxCheck(vxResult.a, packageName) == 0) {
                            SharedPreferences.Editor editor = gfxKeepPrefs.edit();
                            String novKey = "nov_".concat(packageName);
                            long packageVersion;
                            try {
                                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
                                packageVersion = Build.VERSION.SDK_INT >= 28 ? ip.d(packageInfo) : packageInfo.versionCode;
                            } catch (Exception unused) {
                                packageVersion = -1;
                            }
                            editor.putLong(novKey, packageVersion).commit();
                            if (GfxProfileApplier.t(v1Instance, gfxKeepPrefs)) {
                                GfxProfileApplier.m(context, v1Instance, packageName, GfxProfileApplier.n(context, packageName));
                            }
                        }
                    }
                }
                return;
            }
            case 3: {
                // Hides view u (invisible, alpha 0) and updates its window layout.
                OverlayPanelController panel = this.i;
                panel.u.setVisibility(4);
                WindowManager.LayoutParams layoutParams = panel.v;
                layoutParams.alpha = 0.0f;
                panel.f0(panel.u, layoutParams);
                return;
            }
            case 4: {
                // Posts dk0 case 15 to the worker executor unless the controller is destroyed.
                OverlayPanelController panel = this.i;
                if (panel.M) {
                    return;
                }
                panel.m.execute(new dk0(panel, 15));
                return;
            }
            case 5: {
                // Hides panel view w, sets Q0, updates its layout and calls a0().
                OverlayPanelController panel = this.i;
                panel.Q0 = true;
                panel.w.setVisibility(4);
                OverlayPanelController.R(panel.x, false);
                panel.f0(panel.w, panel.x);
                panel.a0();
                return;
            }
            case 6: {
                // Worker: reads uc1.c(context) (falls back to RamCleanResult(0, 0, 0L, false)) and posts the result to the main handler (ik0 case 2).
                OverlayPanelController panel = this.i;
                panel.getClass();
                RamCleanResult xq0Result;
                try {
                    xq0Result = uc1.c(panel.a);
                } catch (Throwable unused2) {
                    xq0Result = new RamCleanResult(0, 0, 0L, false);
                }
                panel.l.post(new ik0(panel, 2, xq0Result));
                return;
            }
            case 7: {
                // Worker: toggles the notification blocker ("on" pref), then posts the resulting state/message to the main handler (OverlayToggleToastRunnable, last arg 0).
                OverlayPanelController panel = this.i;
                Context context = panel.a;
                NotificationBlocker notificationBlocker = panel.notificationBlocker;
                SharedPreferences notifPrefs = notificationBlocker.prefs;
                boolean wasOn = notifPrefs.getBoolean("on", false);
                NotificationManager notificationManager = notificationBlocker.notificationManager;
                boolean newState;
                String message;
                int messageKind;
                if (notificationManager != null && (notificationManager.isNotificationPolicyAccessGranted() || PrivilegeManager.e(notificationBlocker.appContext).n() != null)) {
                    if (!wasOn) {
                        if (notificationBlocker.blockNotifications()) {
                            notifPrefs.edit().putBoolean("on", true).apply();
                            message = context.getString(com.example.R.string.hd_notif_on);
                            messageKind = 1;
                            newState = true;
                        } else {
                            message = context.getString(com.example.R.string.hd_notif_fail);
                            messageKind = 2;
                            newState = wasOn;
                        }
                    } else {
                        notificationBlocker.restoreNotifications();
                        notifPrefs.edit().putBoolean("on", false).apply();
                        message = context.getString(com.example.R.string.hd_notif_off);
                        messageKind = 2;
                        newState = false;
                    }
                } else {
                    message = context.getString(com.example.R.string.hd_enable_access);
                    messageKind = 2;
                    newState = wasOn;
                }
                panel.l.post(new OverlayToggleToastRunnable(panel, newState, message, messageKind, 0));
                return;
            }
            case 8: {
                // Worker: turns the battery saver off ("on" = false) and posts dk0 case 13 to the main handler.
                OverlayPanelController panel = this.i;
                BatterySaver batterySaver = panel.batterySaver;
                batterySaver.disableBatterySaver();
                batterySaver.prefs.edit().putBoolean("on", false).apply();
                panel.l.post(new dk0(panel, 13));
                return;
            }
            case 9: {
                // Hides panel view w, sets K0, updates its layout and calls b0().
                OverlayPanelController panel = this.i;
                panel.K0 = true;
                panel.w.setVisibility(4);
                OverlayPanelController.R(panel.x, false);
                panel.f0(panel.w, panel.x);
                panel.b0();
                return;
            }
            case 10: {
                // Worker: tries to enable the battery saver; stores "on" = true when it succeeds, then posts lk0 case 1 to the main handler.
                OverlayPanelController panel = this.i;
                BatterySaver batterySaver = panel.batterySaver;
                boolean activated = false;
                try {
                    activated = batterySaver.enableBatterySaver();
                } catch (Throwable unused3) {
                }
                if (activated) {
                    batterySaver.prefs.edit().putBoolean("on", true).apply();
                }
                panel.l.post(new lk0(panel, activated, 1));
                return;
            }
            case 11: {
                // Worker: toggles show touches ("on" pref), then posts the resulting state/message to the main handler (OverlayToggleToastRunnable, last arg 1).
                OverlayPanelController panel = this.i;
                Context context = panel.a;
                ShowTouchesHelper showTouches = panel.showTouches;
                SharedPreferences showTouchesPrefs = showTouches.prefs;
                boolean wasOn = showTouchesPrefs.getBoolean("on", false);
                boolean newState;
                String message;
                int messageKind;
                if (PrivilegeManager.e(showTouches.appContext).n() != null) {
                    if (!wasOn) {
                        if (showTouches.applyShowTouches()) {
                            showTouchesPrefs.edit().putBoolean("on", true).apply();
                            message = context.getString(com.example.R.string.hd_touches_on);
                            messageKind = 1;
                            newState = true;
                        } else {
                            message = context.getString(com.example.R.string.hd_touches_fail);
                            messageKind = 2;
                            newState = wasOn;
                        }
                    } else {
                        showTouches.restoreShowTouches();
                        showTouchesPrefs.edit().putBoolean("on", false).apply();
                        message = context.getString(com.example.R.string.hd_touches_off);
                        messageKind = 2;
                        newState = false;
                    }
                } else {
                    message = context.getString(com.example.R.string.hd_enable_access);
                    messageKind = 2;
                    newState = wasOn;
                }
                panel.l.post(new OverlayToggleToastRunnable(panel, newState, message, messageKind, 1));
                return;
            }
            case 12: {
                // Worker: under OverlayService.r, re-applies the saved state of the notification blocker, battery saver and show touches, runs GfxProfileApplier.c(...) and activates the network optimizer.
                OverlayPanelController panel = this.i;
                synchronized (OverlayService.r) {
                    panel.notificationBlocker.restoreNotifications();
                    if (panel.notificationBlocker.prefs.getBoolean("on", false)) {
                        panel.notificationBlocker.blockNotifications();
                    }
                    panel.batterySaver.disableBatterySaver();
                    if (panel.batterySaver.prefs.getBoolean("on", false)) {
                        panel.batterySaver.enableBatterySaver();
                    }
                    panel.showTouches.restoreShowTouches();
                    if (panel.showTouches.prefs.getBoolean("on", false)) {
                        panel.showTouches.applyShowTouches();
                    }
                    GfxProfileApplier.c(panel.a, panel.b, new OverlayPanelDismissedSupplier(panel, 0));
                    NetworkOptimizer network = panel.network;
                    network.active = true;
                    network.requestSync();
                }
                return;
            }
            case 13: {
                // Clears J0 and updates the battery-saver-off indicator/message.
                OverlayPanelController panel = this.i;
                panel.J0 = false;
                if (panel.M) {
                    return;
                }
                OverlayPanelView statusPanel = panel.z;
                if (statusPanel != null) {
                    statusPanel.i = false;
                    statusPanel.G.invalidate();
                    panel.z.n(4, panel.a.getString(com.example.R.string.hd_batt_saver_off));
                    return;
                }
                panel.X(4, panel.a.getString(com.example.R.string.hd_batt_saver_off));
                return;
            }
            case 14: {
                // Calls OverlayPanelController.G().
                this.i.G();
                return;
            }
            case 15: {
                // Worker: captures OverlayPanelController.e() (Bitmap, null on failure) and posts it to the main handler (ik0 case 5).
                OverlayPanelController panel = this.i;
                panel.getClass();
                Bitmap bitmap = null;
                try {
                    bitmap = panel.e();
                } catch (Throwable unused4) {
                }
                panel.l.post(new ik0(panel, 5, bitmap));
                return;
            }
            case 16: {
                // Posts dk0 case 2 to the worker executor unless the controller is destroyed.
                OverlayPanelController panel = this.i;
                if (panel.M) {
                    return;
                }
                panel.m.execute(new dk0(panel, 2));
                return;
            }
            case 17: {
                // Calls OverlayPanelController.f().
                this.i.f();
                return;
            }
            case 18: {
                // Restores the alpha of view w from OverlayPanelController.H[8].
                OverlayPanelController panel = this.i;
                ec ecView = panel.w;
                if (ecView != null) {
                    ecView.setAlpha(panel.H[8]);
                    return;
                }
                return;
            }
            case 19: {
                // Sets Y and calls OverlayPanelController.y().
                OverlayPanelController panel = this.i;
                panel.Y = true;
                panel.y();
                return;
            }
            default: {
                // Default: shows the panel (V()) if enabled, otherwise marks the show as pending (F0).
                OverlayPanelController panel = this.i;
                if (panel.M || !panel.D0) {
                    return;
                }
                if (panel.f) {
                    panel.V();
                    return;
                } else {
                    panel.F0 = true;
                    return;
                }
            }
        }
    }
}
