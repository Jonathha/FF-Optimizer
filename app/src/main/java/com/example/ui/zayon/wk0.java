package com.example.ui.zayon;

public final /* synthetic */ class wk0 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ long i;
    public final /* synthetic */ Object j;

    public /* synthetic */ wk0(Object obj, long j, int i) {
        this.h = i;
        this.i = j;
        this.j = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.h) {
            case 0:
                al0 al0Var = (al0) this.j;
                OverlayPanelController dl0Var = (OverlayPanelController) al0Var.j;
                String str = dl0Var.K().b;
                dl0Var.l.post(new vv(al0Var, str, this.i, 1));
                break;
            default:
                break;
        }
    }
}
