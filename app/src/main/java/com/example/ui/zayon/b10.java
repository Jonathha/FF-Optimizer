package com.example.ui.zayon;

import android.content.Context;
import com.example.ui.zayon.gamespace.GameSpaceActivity;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/b10.smali */
public final /* synthetic */ class b10 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ GameSpaceActivity i;
    public final /* synthetic */ Context j;

    public /* synthetic */ b10(GameSpaceActivity gameSpaceActivity, Context context, int i) {
        this.h = i;
        this.i = gameSpaceActivity;
        this.j = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        Context context = this.j;
        GameSpaceActivity gameSpaceActivity = this.i;
        switch (i) {
            case 0:
                boolean z = GameSpaceActivity.V0;
                gameSpaceActivity.F.post(new g10(0, gameSpaceActivity, GfxProfileApplier.o(context), PrivilegeManager.e(context).n() != null));
                break;
            default:
                boolean z2 = GameSpaceActivity.V0;
                final float pingMs = gq.d(gq.e(context));
                gameSpaceActivity.F.post(() -> {
                    gameSpaceActivity.u0 = false;
                    if (!gameSpaceActivity.v0 && gameSpaceActivity.p0 != null) {
                        gameSpaceActivity.p0.setText(pingMs >= 0.0f ? Math.round(pingMs) + " ms" : "–");
                    }
                });
                break;
        }
    }
}
