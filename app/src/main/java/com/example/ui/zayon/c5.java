package com.example.ui.zayon;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import com.example.R;
import com.zayon.optimize.core.ZyCore;
import com.example.ui.zayon.gamespace.GameSpaceActivity;
import java.io.Serializable;
import java.util.Locale;

public final /* synthetic */ class c5 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ int i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    public /* synthetic */ c5(Object obj, int i, Object obj2, int i2) {
        this.h = i2;
        this.j = obj;
        this.i = i;
        this.k = obj2;
    }

    public /* synthetic */ c5(Object obj, Serializable serializable, int i, int i2) {
        this.h = i2;
        this.j = obj;
        this.k = serializable;
        this.i = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strK;
        boolean zConnect = false;
        switch (this.h) {
            case 0:
                AdbConnectionKeeper f5Var = (AdbConnectionKeeper) this.j;
                int i = this.i;
                AdbConnectCallback e5Var = (AdbConnectCallback) this.k;
                try {
                    ZayonAdbConnectionManager adbManager = ZayonAdbConnectionManager.getInstance(f5Var.a);
                    f5Var.h(adbManager, 2);
                    adbManager.setHostAddress("127.0.0.1");
                    zConnect = adbManager.connect(i);
                    if (zConnect) {
                        f5Var.e = 2;
                    }
                    Context context = f5Var.a;
                    strK = zConnect ? ee2.n(context).getString(com.example.R.string.pr_adb_tcp_ok) : ee2.n(context).getString(com.example.R.string.pr_adb_tcp_fail, Integer.valueOf(i));
                } catch (Throwable th) {
                    strK = f5Var.k(th);
                }
                f5Var.e(zConnect, strK, e5Var);
                return;
            case 5:
                GameSpaceActivity gameSpaceActivity = (GameSpaceActivity) this.j;
                float[] fArr = (float[]) this.k;
                int i5 = this.i;
                if (!gameSpaceActivity.v0) {
                    gameSpaceActivity.o0.setText(fArr != null ? String.format(Locale.US, "%.2f GHz", Float.valueOf(fArr[0])) : "–");
                    gameSpaceActivity.r0.setText(i5 + "%");
                }
                return;
            case 6:
                GameSpaceActivity gameSpaceActivity2 = (GameSpaceActivity) this.j;
                int i6 = this.i;
                String str = (String) this.k;
                gameSpaceActivity2.w0 = false;
                if (!gameSpaceActivity2.v0 && !gameSpaceActivity2.isFinishing()) {
                    if (i6 == 1) {
                        gameSpaceActivity2.G(str, true);
                    } else if (i6 != 0) {
                        int color = gameSpaceActivity2.getColor(com.example.R.color.zy_accent);
                        if (i6 == -2) {
                            gameSpaceActivity2.I(com.example.R.drawable.ic_block, color, gameSpaceActivity2.getString(com.example.R.string.gs_tex_closed));
                        } else if (i6 == -3) {
                            gameSpaceActivity2.I(com.example.R.drawable.ic_block, color, gameSpaceActivity2.getString(com.example.R.string.gs_account_restricted));
                        } else if (i6 == -4) {
                            gameSpaceActivity2.I(com.example.R.drawable.ic_workspace_premium, color, gameSpaceActivity2.getString(com.example.R.string.gs_premium_only, gameSpaceActivity2.getString(com.example.R.string.gs_tex_l3)));
                        } else if (i6 == -5) {
                            gameSpaceActivity2.I(com.example.R.drawable.ic_block, color, gameSpaceActivity2.getString(com.example.R.string.gs_not_genuine));
                        } else if (i6 == -6) {
                            gameSpaceActivity2.I(com.example.R.drawable.ic_info, color, gameSpaceActivity2.getString(com.example.R.string.gs_gfx_banner));
                        } else {
                            gameSpaceActivity2.I(com.example.R.drawable.ic_wifi, color, gameSpaceActivity2.getString(com.example.R.string.gs_tex_need_net));
                        }
                        gameSpaceActivity2.w0 = true;
                        gameSpaceActivity2.F.postDelayed(new GameSpaceLaunchRunnable(gameSpaceActivity2, str, 1), 1600L);
                    } else {
                        int[] iArrFeatureInfo2 = ZyCore.featureInfo(2);
                        TokenBalanceSheet.x(gameSpaceActivity2, Math.max(0, iArrFeatureInfo2[1]), Math.max(0, iArrFeatureInfo2[0]), Math.max(0, iArrFeatureInfo2[2]), gameSpaceActivity2.getString(com.example.R.string.gs_tex_low_action), gameSpaceActivity2.getString(com.example.R.string.gs_tex_low_done), new a10(gameSpaceActivity2, 11));
                    }
                }
                return;
            case 7:
                Activity activity = (Activity) this.j;
                int i7 = this.i;
                String str2 = (String) this.k;
                GameSpaceActivity.V0 = false;
                if (!activity.isFinishing() && !activity.isDestroyed()) {
                    if (i7 == 1) {
                        Intent intent = new Intent(activity, (Class<?>) GameSpaceActivity.class);
                        if (str2 != null) {
                            intent.putExtra("com.zayon.optimize.GAME_ID", str2);
                        }
                        activity.startActivity(intent);
                    } else if (i7 == 0) {
                        int[] iArrFeatureInfo3 = ZyCore.featureInfo(0);
                        TokenBalanceSheet.x(activity, Math.max(0, iArrFeatureInfo3[1]), Math.max(0, iArrFeatureInfo3[0]), Math.max(0, iArrFeatureInfo3[2]), activity.getString(com.example.R.string.gs_lowtoken_action), activity.getString(com.example.R.string.gs_lowtoken_done), new GameSpaceEntryRunnable(4, activity, str2));
                    } else if (i7 == -2) {
                        GameSpaceActivity.D(com.example.R.drawable.ic_block, activity, activity.getString(com.example.R.string.gs_space_closed));
                    } else if (i7 == -3) {
                        GameSpaceActivity.D(com.example.R.drawable.ic_block, activity, activity.getString(com.example.R.string.gs_account_restricted));
                    } else if (i7 == -4) {
                        GameSpaceActivity.D(com.example.R.drawable.ic_workspace_premium, activity, activity.getString(com.example.R.string.gs_space_premium));
                    } else if (i7 == -5) {
                        GameSpaceActivity.D(com.example.R.drawable.ic_block, activity, activity.getString(com.example.R.string.gs_not_genuine));
                    } else if (i7 != -6) {
                        GameSpaceActivity.D(com.example.R.drawable.ic_wifi, activity, activity.getString(com.example.R.string.gs_space_need_net));
                    } else {
                        GameSpaceActivity.D(com.example.R.drawable.ic_info, activity, activity.getString(com.example.R.string.gs_gfx_banner));
                    }
                }
                return;
            case 8:
                fg0 fg0Var = (fg0) this.j;
                int i8 = this.i;
                ShellProcessHandle cc1Var = (ShellProcessHandle) this.k;
                if (i8 != fg0Var.s) {
                    Handler handler = fg0Var.n;
                    if (handler == null) {
                        new Thread(new ShellProcessCloseRunnable(cc1Var, 1), "zayon-monitor-close").start();
                    } else {
                        handler.post(new ShellProcessCloseRunnable(cc1Var, 1));
                    }
                } else {
                    fg0Var.q = cc1Var;
                }
                return;
            default:
                r41 r41Var = (r41) this.j;
                int i12 = this.i;
                int i13 = ((int[]) this.k)[0];
                if (i12 == r41Var.h) {
                    r41Var.g = null;
                    r41Var.F = null;
                    if (i13 == 1 || i13 == 3) {
                        r41Var.k = true;
                    } else {
                        r41Var.l.post(new p00(r41Var, i12, 10));
                    }
                }
                return;
        }
    }
}
