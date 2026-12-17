package com.example.ui.zayon;

import com.example.R;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/ek0.smali */
public final /* synthetic */ class OverlayDnsFailureCallback implements DnsFailureCallback {
    public final /* synthetic */ OverlayPanelController h;

    public /* synthetic */ OverlayDnsFailureCallback(OverlayPanelController dl0Var) {
        this.h = dl0Var;
    }

    @Override // defpackage.DnsFailureCallback
    public void a() {
        OverlayPanelController dl0Var = this.h;
        ai0 ai0Var = dl0Var.N0;
        if (ai0Var != null) {
            ai0Var.x0 = 0;
            ai0Var.invalidate();
        }
        if (dl0Var.M) {
            return;
        }
        dl0Var.X(2, dl0Var.a.getString(com.example.R.string.hd_dns_reverted));
    }
}
