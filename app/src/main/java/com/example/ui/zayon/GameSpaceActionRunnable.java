package com.example.ui.zayon;

import android.content.Context;
import android.provider.Settings;
import com.zayon.optimize.core.ZyCore;
import com.example.ui.zayon.gamespace.GameSpaceActivity;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/e10.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/e10.smali
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/h10.smali
 *
 * Fixes JADX inversion on PrivilegeManager.e(context).n() != null (verified against e10.smali:231).
 */
public final /* synthetic */ class GameSpaceActionRunnable implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ GameSpaceActivity i;
    public final /* synthetic */ Context j;
    public final /* synthetic */ String k;

    public /* synthetic */ GameSpaceActionRunnable(GameSpaceActivity gameSpaceActivity, String str, Context context) {
        this.h = 2;
        this.i = gameSpaceActivity;
        this.k = str;
        this.j = context;
    }

    public /* synthetic */ GameSpaceActionRunnable(GameSpaceActivity gameSpaceActivity, Context context, String str, int i) {
        this.h = i;
        this.i = gameSpaceActivity;
        this.j = context;
        this.k = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.h) {
            case 0: {
                final GameSpaceActivity gameSpaceActivity = this.i;
                Context context = this.j;
                final String str = this.k;
                GfxGameConfig t20VarN = GfxProfileApplier.n(context, str);
                boolean wantsOverlay = !t20VarN.a() || t20VarN.g == 2;
                if (!wantsOverlay) {
                    if (t20VarN.k && (t20VarN.m > 0 || t20VarN.n || t20VarN.o)) {
                        GfxProfileApplier.A(context);
                        if (ZyCore.vxState() && !GfxProfileApplier.y(context, str)) {
                            wantsOverlay = true;
                        }
                    }
                    if (!wantsOverlay && context.getApplicationContext().getSharedPreferences("zayon_gfx_game", 0).contains(str)) {
                        wantsOverlay = true;
                    }
                }
                final boolean z = wantsOverlay && PrivilegeManager.e(context).n() != null && Settings.canDrawOverlays(context);
                boolean needsTexKotak = false;
                if (z) {
                    GfxGameConfig t20VarN2 = GfxProfileApplier.n(context, str);
                    int texLevel;
                    if (t20VarN2.k && (((texLevel = t20VarN2.m) > 0 || t20VarN2.n || t20VarN2.o) && texLevel == 3)) {
                        GfxProfileApplier.A(context);
                        if (ZyCore.vxState()
                                && !GfxProfileApplier.y(context, str)
                                && PrivilegeManager.e(context).n() != null
                                && ZyCore.featureActive(0)
                                && !ZyCore.premiumVerified()
                                && !ZyCore.featureActive(2)) {
                            needsTexKotak = true;
                        }
                    }
                }
                final boolean z2 = needsTexKotak;
                gameSpaceActivity.F.post(() -> {
                    gameSpaceActivity.w0 = false;
                    if (gameSpaceActivity.v0 || gameSpaceActivity.isFinishing()) {
                        return;
                    }
                    if (z2) {
                        gameSpaceActivity.w0 = true;
                        new Thread(new GameSpaceLaunchRunnable(gameSpaceActivity, str, 0), "zayon-tex-kotak").start();
                        return;
                    }
                    gameSpaceActivity.G(str, z);
                });
                break;
            }
            case 1: {
                GameSpaceActivity gameSpaceActivity2 = this.i;
                Context context2 = this.j;
                String str2 = this.k;
                gameSpaceActivity2.F.post(new MergedRunnable(1, gameSpaceActivity2, str2, GfxProfileApplier.g(context2, str2)));
                break;
            }
            default: {
                GameSpaceActivity gameSpaceActivity3 = this.i;
                String str3 = this.k;
                Context context3 = this.j;
                gameSpaceActivity3.w0 = false;
                int iG = gameSpaceActivity3.v0 ? 0 : jv4.g(gameSpaceActivity3, str3);
                if (iG != 2) {
                    GameSpaceActivity.launchingOverlay = false;
                    new Thread(new e4(context3, 3), "zayon-gfx-undo").start();
                    if (iG == 1) {
                        gameSpaceActivity3.finish();
                    }
                } else {
                    gameSpaceActivity3.finish();
                }
                break;
            }
        }
    }
}
