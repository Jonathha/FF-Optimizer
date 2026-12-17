package com.example.ui.zayon;

import com.example.ui.zayon.gamespace.GfxSliderListener;

/*
 * Copied from APP-Guarly defpackage/j20.java (ORIGINAIS/Zayon_v1.0.6(14)_src/smali/j20.smali).
 */
public final /* synthetic */ class j20 implements GfxSliderListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ q20 b;

    public /* synthetic */ j20(q20 q20Var, int i) {
        this.a = i;
        this.b = q20Var;
    }

    @Override // com.example.ui.zayon.gamespace.GfxSliderListener
    public void a(float f, boolean z) {
        int i = this.a;
        q20 q20Var = this.b;
        switch (i) {
            case 0:
                boolean z2 = q20Var.w0;
                GfxGameConfig t20Var = q20Var.s0;
                if (z2) {
                    t20Var.r = Math.round(f * 10.0f);
                } else {
                    t20Var.b = Math.round(f * 10.0f);
                }
                q20Var.e();
                if (z) {
                    q20Var.f();
                }
                break;
            default:
                int iRound = Math.round(f);
                boolean z3 = q20Var.v0;
                GfxGameConfig t20Var2 = q20Var.s0;
                if (z3) {
                    t20Var2.q = Math.min(iRound, 90);
                    int i2 = q20Var.s0.q;
                    if (iRound > i2) {
                        q20Var.C.setValue(i2);
                    }
                } else {
                    t20Var2.d = iRound;
                }
                q20Var.d();
                if (z) {
                    q20Var.f();
                }
                break;
        }
    }
}
