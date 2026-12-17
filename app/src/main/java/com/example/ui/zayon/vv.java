package com.example.ui.zayon;

public final /* synthetic */ class vv implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ long i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    public /* synthetic */ vv(Object obj, Object obj2, long j, int i) {
        this.h = i;
        this.j = obj;
        this.k = obj2;
        this.i = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.h) {
            default:
                al0 al0Var = (al0) this.j;
                String str2 = (String) this.k;
                long j2 = this.i;
                if (!((OverlayPanelController) al0Var.j).M) {
                    if (!((OverlayPanelController) al0Var.j).b.equals(str2) && System.currentTimeMillis() < j2) {
                        ((OverlayPanelController) al0Var.j).l.postDelayed(al0Var, 150L);
                    } else {
                        ((OverlayPanelController) al0Var.j).l.postDelayed(new y4(22, al0Var), 450L);
                    }
                }
                break;
        }
    }
}
