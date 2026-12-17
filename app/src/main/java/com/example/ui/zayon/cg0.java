package com.example.ui.zayon;

import android.content.Context;

public final /* synthetic */ class cg0 implements PrivilegeStateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cg0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // com.example.ui.zayon.PrivilegeStateListener
    public final void a() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                fg0 fg0Var = (fg0) obj;
                fg0Var.d.post(new zf0(fg0Var, 0));
                break;
            case 1:
                OverlayPanelController dl0Var = (OverlayPanelController) obj;
                if (!dl0Var.M && dl0Var.h1 && dl0Var.g1 == null) {
                    dl0Var.e0();
                    break;
                }
                break;
            case 3:
                Context context = (Context) obj;
                if (DisplayResolutionApplier.f(context)) {
                    DisplayResolutionApplier.b(context);
                    break;
                }
                break;
            default:
                r41 r41Var = (r41) obj;
                r41Var.l.post(new q41(r41Var, 1));
                break;
        }
    }
}
