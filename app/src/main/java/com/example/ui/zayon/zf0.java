package com.example.ui.zayon;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/zf0.smali */
public final /* synthetic */ class zf0 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ fg0 i;

    public /* synthetic */ zf0(fg0 fg0Var, int i) {
        this.h = i;
        this.i = fg0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        fg0 fg0Var = this.i;
        switch (i) {
            case 0:
                if (fg0Var.j && !fg0Var.k) {
                    fg0Var.K = 0;
                    ShellProcessHandle cc1Var = fg0Var.q;
                    if (cc1Var == null || !cc1Var.alive()) {
                        fg0Var.L.run();
                    }
                    break;
                }
                break;
            case 1:
                fg0Var.r = -1;
                fg0Var.b();
                break;
            default:
                fg0Var.l = false;
                if (fg0Var.j) {
                    i1 i1Var = fg0Var.c;
                    int[] iArr = (int[]) fg0Var.h.clone();
                    String str = fg0Var.i;
                    switch (i1Var.h) {
                        case 5:
                            t00 t00Var = (t00) i1Var.i;
                            t00Var.r = iArr;
                            t00Var.s = str;
                            wf0 wf0Var = t00Var.f;
                            if (wf0Var != null && wf0Var.f(iArr, str)) {
                                t00Var.b();
                            }
                            break;
                        default:
                            i1 i1Var2 = (i1) i1Var.i;
                            int i2 = iArr[0];
                            int i3 = iArr[1];
                            int i4 = iArr[2];
                            int i5 = iArr[5];
                            int[] iArr2 = ((qm0) i1Var2.i).b0;
                            iArr2[0] = i2;
                            iArr2[1] = i3;
                            iArr2[2] = i4;
                            iArr2[3] = i5;
                            break;
                    }
                }
                break;
        }
    }
}
