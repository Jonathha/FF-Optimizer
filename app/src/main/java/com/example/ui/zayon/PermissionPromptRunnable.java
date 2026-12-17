package com.example.ui.zayon;

import android.view.View;

public final /* synthetic */ class PermissionPromptRunnable implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ PermissionPromptOverlay i;

    public /* synthetic */ PermissionPromptRunnable(PermissionPromptOverlay vm0Var, int i) {
        this.h = i;
        this.i = vm0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        PermissionPromptOverlay vm0Var = this.i;
        switch (i) {
            case 0:
                vm0Var.p.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(AnimInterpolators.b).start();
                break;
            case 1:
                View view = vm0Var.j;
                view.setTranslationY(view.getHeight());
                view.setVisibility(0);
                view.getViewTreeObserver().addOnPreDrawListener(new um0(vm0Var));
                break;
            default:
                vm0Var.A = false;
                vm0Var.B = false;
                vm0Var.D = false;
                vm0Var.z = null;
                vm0Var.u.setRunning(false);
                vm0Var.setVisibility(8);
                break;
        }
    }
}
