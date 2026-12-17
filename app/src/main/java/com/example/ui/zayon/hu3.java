package com.example.ui.zayon;

public final class hu3 {
    public final Object h;
    public final Object i;

    public /* synthetic */ hu3(Object obj, Object obj2, boolean z) {
        this.h = obj2;
        this.i = obj;
    }

    public void u() {
        TouchSensitivityState jl0Var = (TouchSensitivityState) this.h;
        OverlayPanelController dl0Var = (OverlayPanelController) this.i;
        if (jl0Var == null) {
            dl0Var.i();
            return;
        }
        gr grVar = dl0Var.s0;
        if (grVar == null) {
            return;
        }
        dl0Var.M(grVar);
        dl0Var.s0 = null;
        for (fr frVar : dl0Var.r0) {
            if (frVar != null && frVar.f) {
                frVar.f = false;
                frVar.e();
            }
        }
        dl0Var.U();
        OverlayPanelView dm0Var = dl0Var.z;
        if (dm0Var != null) {
            dm0Var.i(jl0Var);
        } else {
            dl0Var.S();
        }
    }
}
