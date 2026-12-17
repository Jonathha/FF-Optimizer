package com.zayon.optimize.core;

import android.content.Context;
import com.example.ui.zayon.ew0;
import com.example.ui.zayon.t70;
import com.example.ui.zayon.PrivilegeManager;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/com/zayon/optimize/core/ZyCore.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/com/zayon/optimize/core/ZyCore.smali
 *
 * No decompilation error found. The 35 remaining native signatures (the five
 * advertising natives adClaim/adInfo/adSsvData/adStart/adUnit were removed
 * together with the ad system), the static initializer
 * (System.loadLibrary("zycore")), bootIdShell(), playerId() and both
 * start(...) overloads (thread names zayon-int / zayon-id / zayon-id2,
 * versionName fallback, Integrity.a assignment) match the Smali. The native
 * bodies live in lib/arm64-v8a/libzycore.so, which is not source-available.
 * PrivilegeManager, t70, ew0 stay by reference; Integrity and a are in this package.
 */
public final class ZyCore {
    public static boolean a;
    public static volatile Context b;

    static {
        System.loadLibrary("zycore");
    }

    public static native int balance();

    public static native int balanceState();

    public static native String billingAccountId();

    public static String bootIdShell() {
        Context context = b;
        if (context == null) {
            return "";
        }
        PrivilegeManager v1VarE = PrivilegeManager.e(context);
        if (!v1VarE.d()) {
            return "";
        }
        FutureTask futureTask = new FutureTask(new t70(1, v1VarE));
        Thread thread = new Thread(futureTask, "zayon-bootid");
        thread.setDaemon(true);
        thread.start();
        try {
            return (String) futureTask.get(3L, TimeUnit.SECONDS);
        } catch (Exception unused) {
            return "";
        }
    }

    private static native String cachedPlayerId();

    public static native int checkin();

    public static native int[] economy();

    public static native boolean featureActive(int i);

    public static native int featureContinue(int i);

    public static native int[] featureInfo(int i);

    public static native int featureOpen(int i, String str);

    public static native boolean featurePaid(int i);

    public static native String featurePermit(int i);

    public static native String fetchConfig();

    public static native String fixTouchCmd(String str, int i, int i2);

    public static native String fixTouchUndo(String str, String str2, String str3, int i, int i2, int i3);

    public static native String gfxPremiumCmd(int i, int i2, int i3);

    private static native void init(Context context, String str, String str2);

    public static native int[] levelInfo();

    public static native String ovCmd(int i, int i2, int i3, int i4, String str, String str2);

    public static native boolean overlayStats(String str);

    public static native boolean ping();

    public static native String[] plan();

    public static String playerId() {
        return cachedPlayerId();
    }

    public static native boolean premium();

    public static native boolean premiumVerified();

    public static native int premiumVerify(String str, String str2);

    public static native int refreshBalance(boolean z);

    public static native String[] restriction();

    public static synchronized void start(Context context, Runnable runnable) {
        String str;
        if (a) {
            if (runnable != null) {
                new Thread(runnable, "zayon-id2").start();
            }
            return;
        }
        a = true;
        b = context.getApplicationContext();
        try {
            str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            str = "";
        }
        Integrity.a = context.getApplicationContext();
        String absolutePath = context.getFilesDir().getAbsolutePath();
        if (str == null) {
            str = "";
        }
        init(context, absolutePath, str);
        new Thread(new a(), "zayon-int").start();
        new Thread(new ew0(15, runnable), "zayon-id").start();
    }

    public static native String sync();

    public static native String[] tokenRow();

    public static native long[] vipInfo();

    public static native int vxCheck(String str, String str2);

    public static native String vxCmd(int i, int i2, int i3, int i4, String str, String str2);

    public static native void vxHint(int i);

    public static native int vxReason();

    public static native boolean vxState();

    public static void start(Context context) {
        start(context, null);
    }
}
