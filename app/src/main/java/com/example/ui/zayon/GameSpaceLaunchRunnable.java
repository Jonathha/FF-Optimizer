package com.example.ui.zayon;

import com.zayon.optimize.core.ZyCore;
import com.example.ui.zayon.gamespace.GameSpaceActivity;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/o10.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/o10.smali
 */
public final /* synthetic */ class GameSpaceLaunchRunnable implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ GameSpaceActivity i;
    public final /* synthetic */ String j;

    public /* synthetic */ GameSpaceLaunchRunnable(GameSpaceActivity gameSpaceActivity, String str, int i) {
        this.h = i;
        this.i = gameSpaceActivity;
        this.j = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        String str = this.j;
        GameSpaceActivity gameSpaceActivity = this.i;
        switch (i) {
            case 0:
                boolean z = GameSpaceActivity.V0;
                gameSpaceActivity.F.post(new c5(gameSpaceActivity, ZyCore.featureOpen(2, str), str, 6));
                break;
            default:
                boolean z2 = GameSpaceActivity.V0;
                gameSpaceActivity.w0 = false;
                if (!gameSpaceActivity.v0 && !gameSpaceActivity.isFinishing()) {
                    gameSpaceActivity.G(str, true);
                    break;
                }
                break;
        }
    }
}
