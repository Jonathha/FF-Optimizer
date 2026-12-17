package com.example.ui.zayon;

import com.zayon.optimize.overlay.OverlayService;
import java.util.function.Consumer;

public final /* synthetic */ class z21 implements Consumer {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z21(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.a) {
            default:
                OverlayService overlayService = (OverlayService) this.b;
                boolean z = OverlayService.p;
                overlayService.n = (String) obj;
                overlayService.stopSelf();
                break;
        }
    }
}
