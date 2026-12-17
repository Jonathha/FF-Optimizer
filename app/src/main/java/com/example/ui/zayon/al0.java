package com.example.ui.zayon;

public final class al0 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ long i;
    public final /* synthetic */ Object j;

    public /* synthetic */ al0(Object obj, long j, int i) {
        this.h = i;
        this.i = j;
        this.j = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.h) {
            case 0:
                if (!((OverlayPanelController) this.j).M) {
                    ((OverlayPanelController) this.j).m.execute(new wk0(this, this.i, 0));
                    break;
                }
                break;
            default:
                break;
        }
    }
}
