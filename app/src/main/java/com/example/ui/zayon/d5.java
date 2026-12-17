package com.example.ui.zayon;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import com.example.R;
import com.example.ui.zayon.gamespace.GameSpaceActivity;

public final /* synthetic */ class d5 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ boolean i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    public /* synthetic */ d5(AdbConnectionKeeper f5Var, AdbConnectCallback e5Var, boolean z, String str) {
        this.h = 0;
        this.k = f5Var;
        this.l = e5Var;
        this.i = z;
        this.j = str;
    }

    public /* synthetic */ d5(GameSpaceActivity gameSpaceActivity, boolean z, Context context, String str) {
        this.h = 1;
        this.k = gameSpaceActivity;
        this.i = z;
        this.l = context;
        this.j = str;
    }

    public /* synthetic */ d5(qm0 qm0Var, View view, pm0 pm0Var, boolean z) {
        this.h = 2;
        this.k = qm0Var;
        this.l = view;
        this.j = pm0Var;
        this.i = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.h) {
            case 0:
                AdbConnectionKeeper f5Var = (AdbConnectionKeeper) this.k;
                AdbConnectCallback e5Var = (AdbConnectCallback) this.l;
                boolean z = this.i;
                String str = (String) this.j;
                f5Var.d = false;
                f5Var.b.h();
                e5Var.j(str, z);
                return;
            case 1:
                GameSpaceActivity gameSpaceActivity = (GameSpaceActivity) this.k;
                boolean z2 = this.i;
                Context context = (Context) this.l;
                String str2 = (String) this.j;
                if (z2 && GfxProfileApplier.C(str2)) {
                    PrivilegeManager.e(context).l(DisplayResolutionApplier.g(GfxProfileApplier.d(str2), GfxProfileApplier.e(str2)) + " ; am force-stop " + str2);
                    for (int i = 0; i < 30 && GfxProfileApplier.g(context, str2); i++) {
                        SystemClock.sleep(100L);
                    }
                }
                synchronized (GfxProfileApplier.class) {
                    GfxProfileApplier.c(context, str2, null);
                    PrivilegeManager v1VarE = PrivilegeManager.e(context);
                    if (v1VarE.n() != null) {
                        GfxGameConfig t20VarN = GfxProfileApplier.n(context, str2);
                        if (t20VarN.p) {
                            t20VarN = t20VarN.d(GfxProfileApplier.o(context));
                        }
                        GfxProfileApplier.f(context, v1VarE, str2, t20VarN);
                    }
                }
                gameSpaceActivity.runOnUiThread(new GameSpaceActionRunnable(gameSpaceActivity, str2, context));
                return;
            default:
                qm0 qm0Var = (qm0) this.k;
                View view = (View) this.l;
                pm0 pm0Var = (pm0) this.j;
                boolean z3 = this.i;
                if (qm0Var.f0) {
                    return;
                }
                if (z3) {
                    qm0Var.e(view, 2);
                    view.animate().alpha(0.35f).setDuration(300L).setInterpolator(AnimInterpolators.h).start();
                    view.animate().translationX(qm0Var.d * 16.0f).setDuration(350L).setInterpolator(AnimInterpolators.a).start();
                    qm0Var.e.postDelayed(new a5(16, qm0Var, view, pm0Var), 700L);
                    return;
                }
                qm0Var.e(view, 0);
                view.findViewById(com.example.R.id.pf_app_btn).setTag(null);
                qm0Var.h0--;
                jz1 jz1Var = qm0Var.c;
                String string = qm0Var.b.getString(com.example.R.string.gs_stop_fail, pm0Var.b);
                int i2 = qm0Var.R;
                GameSpaceActivity gameSpaceActivity2 = (GameSpaceActivity) jz1Var.i;
                gameSpaceActivity2.I(com.example.R.drawable.ic_block, i2, string);
                return;
        }
    }
}
