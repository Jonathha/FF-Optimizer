package com.example.ui.zayon;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/q41.smali */
public final /* synthetic */ class q41 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ r41 i;

    public /* synthetic */ q41(r41 r41Var, int i) {
        this.h = i;
        this.i = r41Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        r41 r41Var = this.i;
        switch (i) {
            case 0:
                r41Var.c();
                break;
            case 1:
                r41Var.i = 0;
                r41Var.k = false;
                r41Var.d();
                break;
            default:
                r41Var.d();
                break;
        }
    }
}
