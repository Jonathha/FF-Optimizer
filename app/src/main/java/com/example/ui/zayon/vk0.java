package com.example.ui.zayon;

import android.hardware.display.DisplayManager;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/vk0.smali */
public final class vk0 implements DisplayManager.DisplayListener {
    public final /* synthetic */ OverlayPanelController a;

    public vk0(OverlayPanelController dl0Var) {
        this.a = dl0Var;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i) {
        if (this.a.M || i != this.a.i.getDefaultDisplay().getDisplayId()) {
            return;
        }
        this.a.f();
        OverlayPanelController dl0Var = this.a;
        dl0Var.l.removeCallbacks(dl0Var.P);
        OverlayPanelController dl0Var2 = this.a;
        dl0Var2.l.postDelayed(dl0Var2.P, 500L);
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i) {
    }
}
