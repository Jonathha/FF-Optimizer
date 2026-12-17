package com.example.ui.zayon;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/hx.smali */
public final /* synthetic */ class ForegroundWatcherRetryRunnable implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ ForegroundAppWatcher i;

    public /* synthetic */ ForegroundWatcherRetryRunnable(ForegroundAppWatcher jxVar, int i) {
        this.h = i;
        this.i = jxVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        ForegroundAppWatcher jxVar = this.i;
        switch (i) {
            case 0:
                if (!jxVar.h && !jxVar.g) {
                    jxVar.a();
                    break;
                }
                break;
            case 1:
                jxVar.d.post(new ForegroundWatcherRetryRunnable(jxVar, 2));
                break;
            default:
                if (!jxVar.h) {
                    jxVar.a();
                }
                break;
        }
    }
}
