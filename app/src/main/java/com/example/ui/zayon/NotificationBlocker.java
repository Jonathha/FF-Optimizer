package com.example.ui.zayon;

import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import com.zayon.optimize.core.ZyCore;

/*
 * Recovered from ORIGINAIS/Zayon_v1.0.6(14)_src/smali/ki0.smali (original class name: ki0).
 *
 * Notification blocker of the floating panel (OverlayPanelController field "n", now notificationBlocker).
 * Evidence for the role, all from the smali:
 *   - SharedPreferences file "zayon_notif_block" with the key "restore_to";
 *   - blockNotifications() saves NotificationManager.getCurrentInterruptionFilter() under "restore_to"
 *     and applies a new interruption filter (value returned by ZyCore.ovCmd(14, ...));
 *   - restoreNotifications() puts the saved filter back and removes "restore_to".
 *
 * Original members: a = appContext, b = notificationManager, c = prefs, d = destroyed,
 * a() = blockNotifications(), b() = restoreNotifications().
 */
public final class NotificationBlocker {
    public final Context appContext;
    public final NotificationManager notificationManager;
    public final SharedPreferences prefs;
    /** Set by OverlayPanelController on shutdown (smali field d, volatile); blocks any further blockNotifications(). */
    public volatile boolean destroyed;

    public NotificationBlocker(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.appContext = applicationContext;
        this.notificationManager = (NotificationManager) context.getSystemService("notification");
        this.prefs = applicationContext.getSharedPreferences("zayon_notif_block", 0);
    }

    /** Original method a(). Returns true when the interruption filter was applied. */
    public final boolean blockNotifications() {
        int filter;
        if (this.notificationManager == null || this.destroyed) {
            return false;
        }
        try {
            filter = Integer.parseInt(ZyCore.ovCmd(14, 0, 0, 0, null, null));
        } catch (NumberFormatException unused) {
            filter = -1;
        }
        if (filter < 0) {
            return false;
        }
        if (!this.notificationManager.isNotificationPolicyAccessGranted()) {
            String grantCommand = ZyCore.ovCmd(13, 0, 0, 0, this.appContext.getPackageName(), null);
            if (grantCommand.isEmpty()) {
                return false;
            }
            PrivilegeManager.e(this.appContext).l(grantCommand);
            if (!this.notificationManager.isNotificationPolicyAccessGranted()) {
                return false;
            }
        }
        synchronized (this) {
            if (this.destroyed) {
                return false;
            }
            try {
                if (!this.prefs.contains("restore_to")) {
                    this.prefs.edit().putInt("restore_to", this.notificationManager.getCurrentInterruptionFilter()).commit();
                }
                this.notificationManager.setInterruptionFilter(filter);
                return true;
            } catch (RuntimeException unused2) {
                return false;
            }
        }
    }

    /** Original method b() (declared synchronized). Restores the saved interruption filter. */
    public final synchronized void restoreNotifications() {
        if (this.notificationManager != null && this.prefs.contains("restore_to")) {
            int restoreFilter = 1;
            int savedFilter = this.prefs.getInt("restore_to", 1);
            try {
                if (this.notificationManager.isNotificationPolicyAccessGranted()) {
                    if (savedFilter != 0) {
                        restoreFilter = savedFilter;
                    }
                    this.notificationManager.setInterruptionFilter(restoreFilter);
                }
            } catch (RuntimeException unused) {
            }
            this.prefs.edit().remove("restore_to").commit();
        }
    }
}
