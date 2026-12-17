package com.example.ui.zayon;

import android.content.Context;
import android.view.WindowManager;

/*
 * Reconstructed from:
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/tk0.smali
 *
 * Bridge between OverlayPanelController and OverlayResolutionView / ThermalToastView.
 * Semantically renamed from tk0 -> OverlayResolutionBridge.
 */
public final class OverlayResolutionBridge {
    public final /* synthetic */ OverlayPanelController a;

    public /* synthetic */ OverlayResolutionBridge(OverlayPanelController controller) {
        this.a = controller;
    }

    public String a() {
        Context context = this.a.a;
        int[] active = DisplayResolutionApplier.a(context);
        if (active != null) {
            return active[0] + " × " + active[1] + " · " + active[2] + " dpi";
        }
        gt0 base = gt0.a(context);
        return base.a + " × " + base.b + " · " + base.c + " dpi";
    }

    public void b(boolean focusable) {
        OverlayPanelController controller = this.a;
        OverlayResolutionView view = controller.T0;
        WindowManager.LayoutParams layoutParams = controller.U0;
        if (view == null || layoutParams == null) {
            return;
        }
        if (focusable) {
            layoutParams.flags &= -9;
        } else {
            layoutParams.flags |= 8;
        }
        controller.f0(view, layoutParams);
    }

    public void c(int level, float tempC, boolean ramFreed) {
        OverlayPanelController controller = this.a;
        if (controller.M || !controller.f) {
            return;
        }
        controller.N();
        ThermalToastView toastView = new ThermalToastView(controller.j, level, tempC, ramFreed, this);
        float density = controller.j.b;
        WindowManager.LayoutParams layoutParams = controller.H(Math.round(238.0f * density), Math.round(58.0f * density), false);
        layoutParams.x = Math.round(((controller.j.f - (236.0f * density)) / 2.0f) - density);
        layoutParams.y = 0;
        if (controller.a(toastView, layoutParams)) {
            controller.y0 = toastView;
            toastView.o.start();
        }
    }
}
