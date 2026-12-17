package com.example.ui.zayon;

import android.database.ContentObserver;
import android.os.Handler;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/xk0.smali */
public final class xk0 extends ContentObserver {
    public final /* synthetic */ OverlayPanelController a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xk0(OverlayPanelController dl0Var, Handler handler) {
        super(handler);
        this.a = dl0Var;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        OverlayPanelController dl0Var = this.a;
        OverlayPanelView dm0Var = dl0Var.z;
        if (dm0Var == null || dl0Var.L >= 0.0f) {
            return;
        }
        int iQ = dl0Var.q();
        if (dm0Var.S == 3 || iQ == dm0Var.C) {
            return;
        }
        dm0Var.C = iQ;
        dm0Var.I.invalidate();
    }
}
