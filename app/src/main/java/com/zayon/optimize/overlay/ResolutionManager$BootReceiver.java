package com.zayon.optimize.overlay;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.example.ui.zayon.NotificationBlocker;
import com.example.ui.zayon.ReceiverPendingResultRunnable;
import com.example.ui.zayon.DisplayResolutionApplier;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/com/zayon/optimize/overlay/ResolutionManager$BootReceiver.java
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/com/zayon/optimize/overlay/ResolutionManager$BootReceiver.smali
 *
 * Uses defpackage.NotificationBlocker (recovered name of ki0 on origin/main).
 */
public final class ResolutionManager$BootReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Context applicationContext = context.getApplicationContext();
        if ("android.intent.action.MY_PACKAGE_REPLACED".equals(intent.getAction())) {
            new Thread(new ReceiverPendingResultRunnable(applicationContext, goAsync(), 0), "zayon-update-restore").start();
            return;
        }
        if ("android.intent.action.BOOT_COMPLETED".equals(intent.getAction())) {
            if (!OverlayService.c()) {
                NotificationBlocker notificationBlocker = new NotificationBlocker(applicationContext);
                synchronized (notificationBlocker) {
                    if (notificationBlocker.notificationManager != null && notificationBlocker.prefs.contains("restore_to")) {
                        try {
                            if (notificationBlocker.notificationManager.getCurrentInterruptionFilter() == 4) {
                                notificationBlocker.restoreNotifications();
                            } else {
                                notificationBlocker.prefs.edit().remove("restore_to").commit();
                            }
                        } catch (RuntimeException unused) {
                        }
                    }
                }
            }
            int[] iArrA = DisplayResolutionApplier.a(applicationContext);
            if (iArrA == null) {
                return;
            }
            DisplayResolutionApplier.m(applicationContext, iArrA[0], iArrA[1], iArrA[2]);
            new Thread(new ReceiverPendingResultRunnable(applicationContext, goAsync(), 1), "zayon-res-boot").start();
        }
    }
}
