package com.example.ui.zayon;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.example.R;
import java.util.concurrent.atomic.AtomicBoolean;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/y4.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/y4.smali
 *
 * PARTIAL, on purpose. R8-merged Runnable dispatcher. Rebuilt cases needed by
 * existing app classes and the floating panel (TouchSensitivityPanelView/OverlayPanelView):
 *   case 1  (:pswitch_1b) -> AdbConnectionKeeper background check (zayon-adb-check)
 *   case 2  (:pswitch_1a) -> ZayonAdbConnectionManager stale disconnect cleanup (zayon-adb-stale)
 *   case 12 (:pswitch_10) -> s80 direct-launch overlay banner 4000ms animator start
 *   case 23               -> OverlayPanelTicker case 3 screen-state poll: posts ik0(OverlayPanelTicker, 7, OverlayPanelController.K())
 *   case 24 (:pswitch_6)  -> TouchSensitivityPanelView reset hold state i1 and trigger OverlayPanelView.c()
 *   case 28 (:pswitch_0)  -> OverlayResolutionBridge close resolution window on OverlayPanelController.n()
 * Unrelated cases remain omitted. Name preserved.
 */
public final /* synthetic */ class y4 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ Object i;

    public /* synthetic */ y4(int i, Object obj) {
        this.h = i;
        this.i = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        Object obj = this.i;
        switch (i) {
            case 1:
                AdbConnectionKeeper f5Var = (AdbConnectionKeeper) obj;
                AtomicBoolean atomicBoolean = f5Var.i;
                try {
                    f5Var.a();
                    return;
                } finally {
                    atomicBoolean.set(false);
                }
            case 2:
                ((ZayonAdbConnectionManager) obj).disconnectIfStale();
                return;
            case 8:
                ((hu3) obj).u();
                return;
            case 12:
                s80 s80Var = (s80) obj;
                if (s80Var.N) {
                    return;
                }
                s80Var.N = true;
                s80Var.removeCallbacks(s80Var.O);
                s80Var.removeCallbacks(s80Var.P);
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 4000.0f);
                s80Var.l = valueAnimatorOfFloat;
                valueAnimatorOfFloat.setDuration(4000L);
                s80Var.l.setInterpolator(new LinearInterpolator());
                s80Var.l.addUpdateListener(new x5(15, s80Var));
                s80Var.l.addListener(new v2(s80Var, 3));
                s80Var.l.start();
                return;
            case 17:
                ((OverlayPanelController) ((vx2) obj).j).l();
                return;
            case 20:
                ((DnsFailureCallback) obj).a();
                return;
            case 22:
                al0 al0Var = (al0) obj;
                OverlayPanelController dl0Var2 = (OverlayPanelController) al0Var.j;
                if (dl0Var2.M) {
                    return;
                }
                dl0Var2.I();
                dl0Var2.h1 = true;
                PrivilegeManager.e(dl0Var2.a).b(dl0Var2.k1);
                if (dl0Var2.e0()) {
                    return;
                }
                dl0Var2.l.postDelayed(dl0Var2.p1, 2000L);
                return;
            case 23:
                OverlayPanelTicker rk0Var = (OverlayPanelTicker) obj;
                OverlayPanelController dl0Var = rk0Var.i;
                dl0Var.l.post(new ik0(rk0Var, 7, dl0Var.K()));
                return;
            case 24:
                TouchSensitivityPanelView fm0Var = (TouchSensitivityPanelView) obj;
                fm0Var.i1 = false;
                ((OverlayPanelView) fm0Var.k.i).c();
                return;
            case 28:
                ((OverlayResolutionBridge) obj).a.n();
                return;
        }
    }
}
