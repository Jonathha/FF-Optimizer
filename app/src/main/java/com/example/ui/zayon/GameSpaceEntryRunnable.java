package com.example.ui.zayon;

import android.app.Activity;
import android.content.Intent;
import com.zayon.optimize.core.ZyCore;
import com.example.ui.zayon.gamespace.GameSpaceActivity;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/d10.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/d10.smali
 */
public final /* synthetic */ class GameSpaceEntryRunnable implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ Activity i;
    public final /* synthetic */ String j;

    public /* synthetic */ GameSpaceEntryRunnable(Activity activity, String str) {
        this.h = 3;
        this.j = str;
        this.i = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        int i2 = 7;
        String str = this.j;
        Activity activity = this.i;
        switch (i) {
            case 0:
                boolean z = GameSpaceActivity.V0;
                Intent intent = new Intent(activity, (Class<?>) GameSpaceActivity.class);
                if (str != null) {
                    intent.putExtra("com.zayon.optimize.GAME_ID", str);
                }
                activity.startActivity(intent);
                break;
            case 1:
                boolean z2 = GameSpaceActivity.V0;
                ZyCore.refreshBalance(false);
                activity.runOnUiThread(new a5(i2, (Object) activity, (Object) ZyCore.featureInfo(0), str));
                break;
            case 2:
                if (!GameSpaceActivity.V0) {
                    GameSpaceActivity.V0 = true;
                    new Thread(new GameSpaceEntryRunnable(activity, str), "zayon-space").start();
                    break;
                }
                break;
            case 3:
                boolean z3 = GameSpaceActivity.V0;
                activity.runOnUiThread(new c5(activity, ZyCore.featureOpen(0, str == null ? "" : str), str, i2));
                break;
            default:
                GameSpaceActivity.E(activity, str);
                break;
        }
    }

    public /* synthetic */ GameSpaceEntryRunnable(int i, Activity activity, String str) {
        this.h = i;
        this.i = activity;
        this.j = str;
    }
}
