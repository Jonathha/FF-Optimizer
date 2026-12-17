package com.example.ui.zayon;

import com.zayon.optimize.core.ZyCore;
import com.zayon.optimize.overlay.OverlayService;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/kl0.smali */
public final /* synthetic */ class OverlayServiceRunnable implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ OverlayService i;

    public /* synthetic */ OverlayServiceRunnable(OverlayService overlayService, int i) {
        this.h = i;
        this.i = overlayService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        OverlayService overlayService = this.i;
        switch (i) {
            case 0:
                boolean z = OverlayService.p;
                overlayService.a();
                break;
            default:
                boolean z2 = OverlayService.p;
                overlayService.getClass();
                overlayService.i.post(new p00(overlayService, ZyCore.featureContinue(0), 7));
                break;
        }
    }
}
