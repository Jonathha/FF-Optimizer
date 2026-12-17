package com.example.ui.zayon;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/gx.smali */
public final /* synthetic */ class ShellProcessCloseRunnable implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ ShellProcessHandle i;

    public /* synthetic */ ShellProcessCloseRunnable(ShellProcessHandle cc1Var, int i) {
        this.h = i;
        this.i = cc1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        this.i.close();
    }
}
