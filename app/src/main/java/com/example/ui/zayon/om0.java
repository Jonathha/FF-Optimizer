package com.example.ui.zayon;

import android.view.Display;
import com.example.ui.zayon.gamespace.GameSpaceActivity;
import com.example.ui.zayon.gamespace.PerfGraphView;
import java.util.ArrayList;
import java.util.HashSet;
import com.example.ui.zayon.gamespace.GsCardModel;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/om0.smali */
public final class om0 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ qm0 i;

    public /* synthetic */ om0(qm0 qm0Var, int i) {
        this.h = i;
        this.i = qm0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int iRound;
        int i = this.h;
        qm0 qm0Var = this.i;
        int i2 = 0;
        switch (i) {
            case 0:
                int[][] iArr = qm0Var.a0;
                if (qm0Var.e0) {
                    for (int i3 = 0; i3 < 4; i3++) {
                        int[] iArr2 = iArr[i3];
                        System.arraycopy(iArr2, 1, iArr2, 0, 59);
                        int[] iArr3 = iArr[i3];
                        int[] iArr4 = qm0Var.b0;
                        if (i3 == 3) {
                            iRound = iArr4[3];
                            if (iRound < 0) {
                                Display display = qm0Var.B.getDisplay();
                                iRound = display == null ? -1 : Math.round(display.getRefreshRate());
                            }
                        } else {
                            iRound = iArr4[i3];
                        }
                        iArr3[59] = Math.max(0, iRound);
                    }
                    int i4 = qm0Var.c0;
                    if (i4 < 60) {
                        qm0Var.c0 = i4 + 1;
                    }
                    qm0Var.c();
                    PerfGraphView perfGraphView = qm0Var.n;
                    int i5 = qm0Var.d0;
                    perfGraphView.a(iArr[i5], qm0Var.c0, qm0Var.E[i5], qm0Var.C[i5], qm0Var.D[i5]);
                    if (qm0Var.g0 == 0) {
                        qm0Var.d();
                    }
                    qm0Var.g.execute(new y4(25, qm0Var));
                    qm0Var.e.postDelayed(this, 1000L);
                    break;
                }
                break;
            default:
                if (qm0Var.e0) {
                    qm0Var.e.postDelayed(this, 5000L);
                    if (qm0Var.h0 <= 0) {
                        if (qm0Var.h.n() == null) {
                            qm0Var.f(false);
                        } else {
                            jz1 jz1Var = qm0Var.c;
                            jz1Var.getClass();
                            HashSet hashSet = new HashSet();
                            ArrayList arrayList = ((GameSpaceActivity) jz1Var.i).V;
                            int size = arrayList.size();
                            while (i2 < size) {
                                Object obj = arrayList.get(i2);
                                i2++;
                                hashSet.add(((GsCardModel) obj).a.a);
                            }
                            qm0Var.f.execute(new ik0(this, 10, hashSet));
                        }
                        break;
                    }
                }
                break;
        }
    }
}
