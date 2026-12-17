package com.example.ui.zayon;

import android.app.ActivityManager;
import android.os.Handler;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/dg0.smali */
public final class dg0 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ fg0 i;

    public /* synthetic */ dg0(fg0 fg0Var, int i) {
        this.h = i;
        this.i = fg0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        fg0 fg0Var = this.i;
        switch (i) {
            case 0:
                int iRound = -1;
                try {
                    ActivityManager activityManager = (ActivityManager) fg0Var.a.getSystemService("activity");
                    if (activityManager != null) {
                        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                        activityManager.getMemoryInfo(memoryInfo);
                        long j = memoryInfo.totalMem;
                        if (j > 0) {
                            iRound = Math.round(((j - memoryInfo.availMem) * 100.0f) / j);
                        }
                    }
                } catch (RuntimeException unused) {
                }
                fg0Var.d.post(new p00(this, iRound, 5));
                Handler handler = fg0Var.n;
                if (handler != null) {
                    handler.postDelayed(this, 2000L);
                }
                break;
            default:
                Calendar calendar = Calendar.getInstance();
                Handler handler2 = fg0Var.d;
                fg0Var.i = String.format(Locale.US, "%02d:%02d", Integer.valueOf(calendar.get(11)), Integer.valueOf(calendar.get(12)));
                if (!fg0Var.l) {
                    fg0Var.l = true;
                    handler2.post(new zf0(fg0Var, 2));
                }
                handler2.postDelayed(this, 60050 - (System.currentTimeMillis() % 60000));
                break;
        }
    }
}
