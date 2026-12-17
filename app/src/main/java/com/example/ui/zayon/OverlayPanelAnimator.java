package com.example.ui.zayon;

import android.view.animation.PathInterpolator;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/am0.smali */
public final /* synthetic */ class OverlayPanelAnimator {
    public final /* synthetic */ int a;
    public final /* synthetic */ OverlayPanelView b;

    public /* synthetic */ OverlayPanelAnimator(OverlayPanelView dm0Var, int i) {
        this.a = i;
        this.b = dm0Var;
    }

    public final void a(float f) {
        int i = this.a;
        OverlayPanelView dm0Var = this.b;
        switch (i) {
            case 0:
                float interpolation = OverlayPanelView.c0.getInterpolation(td1.e(f / 220.0f));
                dm0Var.g(1.0f - interpolation, interpolation);
                float f2 = (f - 100.0f) / 550.0f;
                float interpolation2 = 0.0f;
                if (f2 > 0.0f) {
                    interpolation2 = f2 >= 1.0f ? 1.0f : OverlayPanelView.f0.getInterpolation(f2);
                }
                TouchSensitivityPanelView fm0Var = dm0Var.N;
                fm0Var.r = interpolation2;
                fm0Var.s = (interpolation2 * (-0.6f)) + 1.6f;
                fm0Var.t = 1.0f;
                fm0Var.u = AnimInterpolators.h.getInterpolation(td1.e((f - 550.0f) / 300.0f));
                float interpolation3 = OverlayPanelView.h0.getInterpolation(td1.e((f - 400.0f) / 420.0f));
                TouchSensitivityPanelView fm0Var2 = dm0Var.N;
                fm0Var2.v = interpolation3;
                fm0Var2.w = (1.0f - interpolation3) * 12.0f;
                fm0Var2.invalidate();
                break;
            default:
                float interpolation4 = OverlayPanelView.c0.getInterpolation(td1.e(f / 200.0f));
                TouchSensitivityPanelView fm0Var3 = dm0Var.N;
                fm0Var3.v = 1.0f - interpolation4;
                fm0Var3.w = interpolation4 * 10.0f;
                fm0Var3.u = 1.0f - AnimInterpolators.h.getInterpolation(td1.e(f / 150.0f));
                float fE = td1.e((f - 120.0f) / 620.0f);
                TouchSensitivityPanelView fm0Var4 = dm0Var.N;
                PathInterpolator pathInterpolator = OverlayPanelView.g0;
                fm0Var4.r = td1.m(fE, pathInterpolator, new float[]{0.0f, 0.75f, 1.0f}, new float[]{1.0f, 0.0f, 0.0f});
                dm0Var.N.t = td1.m(fE, pathInterpolator, new float[]{0.0f, 0.75f, 1.0f}, new float[]{1.0f, 1.0f, 0.0f});
                TouchSensitivityPanelView fm0Var5 = dm0Var.N;
                fm0Var5.s = 1.0f;
                fm0Var5.invalidate();
                float interpolation5 = OverlayPanelView.h0.getInterpolation(td1.e((f - 450.0f) / 380.0f));
                dm0Var.g(interpolation5, 1.0f - interpolation5);
                break;
        }
    }
}
