package com.example.ui.zayon;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/ix.smali */
public final /* synthetic */ class ForegroundAppUpdateRunnable implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ ForegroundAppWatcher i;
    public final /* synthetic */ String j;

    public /* synthetic */ ForegroundAppUpdateRunnable(ForegroundAppWatcher jxVar, String str, int i) {
        this.h = i;
        this.i = jxVar;
        this.j = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.h) {
            case 0:
                ForegroundAppWatcher jxVar = this.i;
                jxVar.d.post(new u6(jxVar, 7, PrivilegeManager.e(jxVar.a).p(this.j, new i1(4, jxVar), new ForegroundWatcherRetryRunnable(jxVar, 1))));
                break;
            default:
                ForegroundAppWatcher jxVar2 = this.i;
                String str = this.j;
                if (!jxVar2.h) {
                    ku0 ku0Var = jxVar2.c;
                    if (!((OverlayPanelController) ku0Var.h).M) {
                        OverlayPanelController dl0Var = (OverlayPanelController) ku0Var.h;
                        dl0Var.j1 = true;
                        boolean zEquals = str.equals(dl0Var.b);
                        if (zEquals) {
                            dl0Var.i1 = true;
                        }
                        dl0Var.Q(zEquals);
                        ((OverlayPanelController) ku0Var.h).P();
                        break;
                    }
                }
                break;
        }
    }
}
