package com.example.ui.zayon;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/jx.smali */
public final class ForegroundAppWatcher {
    public final Context a;
    public final String b;
    public final ku0 c;
    public ShellProcessHandle e;
    public final long f;
    public volatile boolean g;
    public volatile boolean h;
    public volatile boolean i;
    public volatile boolean j;
    public final Handler d = new Handler(Looper.getMainLooper());
    public final ForegroundWatcherRetryRunnable k = new ForegroundWatcherRetryRunnable(this, 0);

    public ForegroundAppWatcher(Context context, String str, long j, boolean z, boolean z2, ku0 ku0Var) {
        this.a = context.getApplicationContext();
        this.b = str;
        this.f = j;
        this.i = z;
        this.g = z2;
        this.c = ku0Var;
    }

    public final void a() {
        this.h = true;
        this.d.removeCallbacks(this.k);
        ShellProcessHandle cc1Var = this.e;
        if (cc1Var != null) {
            new Thread(new ShellProcessCloseRunnable(cc1Var, 0), "zayon-fg-close").start();
        }
        this.e = null;
        ku0 ku0Var = this.c;
        OverlayPanelController dl0Var = (OverlayPanelController) ku0Var.h;
        dl0Var.g1 = null;
        if (dl0Var.M) {
            return;
        }
        OverlayPanelController dl0Var2 = (OverlayPanelController) ku0Var.h;
        dl0Var2.l.removeCallbacks(dl0Var2.p1);
        OverlayPanelController dl0Var3 = (OverlayPanelController) ku0Var.h;
        dl0Var3.l.postDelayed(dl0Var3.p1, 2000L);
    }
}
