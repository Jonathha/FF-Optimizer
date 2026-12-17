package com.example.ui.zayon;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import com.example.ui.zayon.gamespace.GameSpaceActivity;
import com.zayon.optimize.core.ZyCore;
import com.zayon.optimize.overlay.OverlayService;

public final /* synthetic */ class e4 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ Context i;

    public /* synthetic */ e4(Context context, int i) {
        this.h = i;
        this.i = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String string;
        Context context = this.i;
        switch (this.h) {
            case 3:
                boolean z = GameSpaceActivity.V0;
                GfxProfileApplier.s(context, new OverlayServiceStateSupplier(1));
                return;
            case 4:
                OverlayService.d(context);
                return;
            case 5:
                SystemClock.sleep(5000L);
                Context applicationContext = context.getApplicationContext();
                synchronized (OverlayStopLog.class) {
                    SharedPreferences sharedPreferences = applicationContext.getApplicationContext().getSharedPreferences("zayon_stop_log", 0);
                    long j = sharedPreferences.getLong("live_at", 0L);
                    if (j != 0 && !OverlayService.c()) {
                        OverlayStopLog.k(applicationContext, sharedPreferences, j);
                    }
                }
                synchronized (OverlayStopLog.class) {
                    string = applicationContext.getApplicationContext().getSharedPreferences("zayon_stop_log", 0).getString("queue", null);
                }
                if (string == null || !ZyCore.overlayStats(string)) {
                    return;
                }
                synchronized (OverlayStopLog.class) {
                    SharedPreferences sharedPreferences2 = applicationContext.getApplicationContext().getSharedPreferences("zayon_stop_log", 0);
                    if (string.equals(sharedPreferences2.getString("queue", null))) {
                        sharedPreferences2.edit().remove("queue").commit();
                    }
                }
                return;
            case 7:
                OverlayService.e(context);
                return;
            case 8:
                OverlayService.d(context);
                return;
            case 9:
                if (OverlayService.c() || !OverlayService.b(context)) {
                    return;
                }
                new Thread(new e4(context, 10), "zayon-restore").start();
                return;
            case 10:
                OverlayService.e(context);
                return;
            default:
                if (!DisplayResolutionApplier.i(context).getBoolean("applied", false)) {
                    iu iuVarL = PrivilegeManager.e(context).l(ZyCore.ovCmd(29, 0, 0, 0, null, null));
                    if (iuVarL.a()) {
                        for (String str3 : iuVarL.a.split("\n")) {
                            String[] strArrSplit = str3.trim().split(" ");
                            if (strArrSplit.length == 4 && "zr".equals(strArrSplit[0])) {
                                try {
                                    int i5 = Integer.parseInt(strArrSplit[1]);
                                    int i6 = Integer.parseInt(strArrSplit[2]);
                                    int i7 = Integer.parseInt(strArrSplit[3]);
                                    if (i5 > 0 && i6 > 0 && i7 > 0 && !DisplayResolutionApplier.i(context).getBoolean("applied", false)) {
                                        context.getApplicationContext().getSharedPreferences("zayon_resolution", 0).edit().putBoolean("applied", true).putInt("applied_w", i5).putInt("applied_h", i6).putInt("applied_dpi", i7).commit();
                                        DisplayResolutionApplier.m(context, i5, i6, i7);
                                        break;
                                    }
                                    return;
                                } catch (NumberFormatException unused4) {
                                    return;
                                }
                            }
                        }
                        return;
                    }
                    return;
                }
                PrivilegeManager v1VarE = PrivilegeManager.e(context);
                StringBuilder sb = new StringBuilder("if ");
                String str4 = DisplayResolutionApplier.a;
                String str5 = DisplayResolutionApplier.b;
                sb.append(DisplayResolutionApplier.d(str4, str5));
                sb.append("; then :; else ");
                String strOvCmd = ZyCore.ovCmd(28, 0, 0, 0, null, null);
                if (strOvCmd.isEmpty()) {
                    strOvCmd = "true";
                }
                sb.append(DisplayResolutionApplier.e(context, str4, str5, strOvCmd, false));
                sb.append("; fi");
                v1VarE.l(sb.toString());
                return;
        }
    }
}
