package com.example.ui.zayon;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/um0.smali */
public final class um0 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ PermissionPromptOverlay h;

    public um0(PermissionPromptOverlay vm0Var) {
        this.h = vm0Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        View view = this.h.j;
        view.getViewTreeObserver().removeOnPreDrawListener(this);
        view.post(new tm0(this, 0));
        return true;
    }
}
