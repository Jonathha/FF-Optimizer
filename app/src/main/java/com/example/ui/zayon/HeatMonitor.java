package com.example.ui.zayon;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.SystemClock;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/HeatMonitor.smali */
public final class HeatMonitor {
    public final Context a;
    public final ExecutorService b;
    public final Handler c;
    public final OverlayResolutionBridge d;
    public HeatMonitorConfig e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public int k;
    public float j = Float.NaN;
    public final long[] l = {0, -60000, -60000};
    public long m = -300000;
    public final g7 n = new g7(3, this);

    public HeatMonitor(Context context, ExecutorService executorService, Handler handler, HeatMonitorConfig gl0Var, OverlayResolutionBridge tk0Var) {
        this.a = context.getApplicationContext();
        this.b = executorService;
        this.c = handler;
        this.e = gl0Var.a();
        this.d = tk0Var;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001e  */
    public final void a(float f) {
        int i;
        if (!this.f || !this.e.c || this.g || Float.isNaN(f)) {
            return;
        }
        if (Float.isNaN(f)) {
            i = 0;
        } else {
            HeatMonitorConfig gl0Var = this.e;
            if (f >= gl0Var.b) {
                i = 2;
            } else if (f >= gl0Var.a) {
                i = 1;
            } else {
                i = 0;
            }
        }
        int i2 = this.k;
        this.k = i;
        if (i <= i2) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long[] jArr = this.l;
        if (jElapsedRealtime - jArr[i] < 60000) {
            return;
        }
        jArr[i] = jElapsedRealtime;
        if (i != 2 || !this.e.d || jElapsedRealtime - this.m < 300000 || PrivilegeManager.e(this.a).n() == null) {
            this.d.c(i, f, false);
            return;
        }
        this.m = jElapsedRealtime;
        this.b.execute(new p00(this, i, 2));
    }

    public final void b(Intent intent) {
        e40 e40Var;
        int intExtra = intent.getIntExtra("temperature", Integer.MIN_VALUE);
        if (intExtra == Integer.MIN_VALUE || this.i) {
            return;
        }
        float f = intExtra / 10.0f;
        boolean z = f != this.j;
        this.j = f;
        if (z && (e40Var = this.d.a.x0) != null && f != e40Var.p) {
            e40Var.p = f;
            e40Var.invalidate();
        }
        a(f);
    }

    public final void c() {
        boolean z = !this.i && (this.g || (this.f && this.e.c));
        g7 g7Var = this.n;
        Context context = this.a;
        if (z && !this.h) {
            Intent intentG = qv3.g(context, g7Var, new IntentFilter("android.intent.action.BATTERY_CHANGED"), null, 4);
            this.h = true;
            if (intentG != null) {
                b(intentG);
                return;
            }
            return;
        }
        if (z || !this.h) {
            return;
        }
        this.h = false;
        try {
            context.unregisterReceiver(g7Var);
        } catch (IllegalArgumentException unused) {
        }
    }
}
