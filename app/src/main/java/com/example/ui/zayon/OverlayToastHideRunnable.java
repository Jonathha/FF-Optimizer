package com.example.ui.zayon;

public final /* synthetic */ class OverlayToastHideRunnable implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ OverlayPanelController i;
    public final /* synthetic */ OverlayToastView j;

    public /* synthetic */ OverlayToastHideRunnable(OverlayPanelController dl0Var, OverlayToastView im0Var, int i) {
        this.h = i;
        this.i = dl0Var;
        this.j = im0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        OverlayToastView im0Var = this.j;
        OverlayPanelController dl0Var = this.i;
        switch (i) {
            case 0:
                dl0Var.l.post(new OverlayToastHideRunnable(dl0Var, im0Var, 1));
                break;
            default:
                if (dl0Var.X == im0Var && im0Var.p < 0) {
                    dl0Var.M(im0Var);
                    dl0Var.X = null;
                    break;
                }
                break;
        }
    }
}
