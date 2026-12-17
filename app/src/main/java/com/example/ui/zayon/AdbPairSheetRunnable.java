package com.example.ui.zayon;

import android.view.inputmethod.InputMethodManager;

public final /* synthetic */ class AdbPairSheetRunnable implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ vl0 i;

    public /* synthetic */ AdbPairSheetRunnable(vl0 vl0Var, int i) {
        this.h = i;
        this.i = vl0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vl0 vl0Var = this.i;
        switch (this.h) {
            case 0:
                if (vl0Var.o) {
                    vl0Var.k.requestFocus();
                    InputMethodManager inputMethodManager = (InputMethodManager) vl0Var.a.getSystemService("input_method");
                    if (inputMethodManager != null) {
                        inputMethodManager.showSoftInput(vl0Var.k, 1);
                    }
                    return;
                }
                return;
            default:
                vl0Var.e();
                return;
        }
    }
}
