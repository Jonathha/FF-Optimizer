package com.example.ui.zayon;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.SystemClock;
import android.widget.Toast;
import com.zayon.optimize.core.ZyCore;
import com.zayon.optimize.overlay.OverlayService;
import com.example.ui.zayon.gamespace.GameSpaceActivity;

public final /* synthetic */ class p00 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ int i;
    public final /* synthetic */ Object j;

    public /* synthetic */ p00(Object obj, int i, int i2) {
        this.h = i2;
        this.j = obj;
        this.i = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.h) {
            case 1:
                GameSpaceActivity gameSpaceActivity = (GameSpaceActivity) this.j;
                int i4 = this.i;
                boolean z = GameSpaceActivity.V0;
                n30 n30Var = gameSpaceActivity.W;
                if (i4 == n30Var.e || i4 <= 0) {
                    return;
                }
                n30Var.e = i4;
                n30Var.notifyDataSetChanged();
                return;
            case 2:
                final HeatMonitor d40Var = (HeatMonitor) this.j;
                final int i5 = this.i;
                final boolean z2 = uc1.c(d40Var.a).a;
                d40Var.c.post(new Runnable() { // from class: c40
                    @Override // java.lang.Runnable
                    public final void run() {
                        HeatMonitor d40Var2 = d40Var;
                        if (d40Var2.i) {
                            return;
                        }
                        d40Var2.d.c(i5, d40Var2.j, z2);
                    }
                });
                return;
            case 5:
                dg0 dg0Var = (dg0) this.j;
                int i7 = this.i;
                fg0 fg0Var = dg0Var.i;
                if (fg0Var.j) {
                    fg0Var.g(2, i7);
                    return;
                }
                return;
            case 6:
                final pk0 pk0Var = (pk0) this.j;
                final int i8 = this.i;
                OverlayPanelController dl0Var = pk0Var.a;
                Context context = dl0Var.a;
                String str = dl0Var.b;
                int[] iArr2 = GfxProfileApplier.a;
                boolean zC = true;
                synchronized (GfxProfileApplier.class) {
                    try {
                        GfxGameConfig t20VarN = GfxProfileApplier.n(context, str);
                        t20VarN.a = Math.max(0, i8);
                        GfxProfileApplier.v(context, str, t20VarN);
                        PrivilegeManager v1VarE = PrivilegeManager.e(context);
                        if (v1VarE.n() != null) {
                            SharedPreferences sharedPreferences = context.getSharedPreferences("zayon_gfx_state", 0);
                            if (sharedPreferences.getBoolean("applied", false) && str.equals(sharedPreferences.getString("pkg", null))) {
                                int i9 = sharedPreferences.getInt("mask", 0);
                                if (t20VarN.a > 0 && !BatterySaver.isBatterySaverOn(context)) {
                                    String strL = GfxProfileApplier.l(t20VarN.a, sharedPreferences);
                                    if (!strL.isEmpty()) {
                                        if ((i9 & 1) == 0) {
                                            sharedPreferences.edit().putInt("mask", i9 | 1).commit();
                                        }
                                        zC = v1VarE.l(strL).b != -1;
                                    }
                                } else if ((i9 & 1) != 0) {
                                    StringBuilder sb = new StringBuilder();
                                    GfxProfileApplier.k(sb, sharedPreferences);
                                    if (v1VarE.l(sb.toString()).b != -1) {
                                        sharedPreferences.edit().putInt("mask", i9 & (-2)).remove("o_peak").remove("o_min").remove("o_user").commit();
                                    }
                                }
                            } else {
                                zC = GfxProfileApplier.c(context, str, null);
                            }
                        } else {
                            zC = false;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                final boolean zApplied = zC;
                final boolean zC2 = BatterySaver.isBatterySaverOn(pk0Var.a.a);
                pk0Var.a.l.post(new Runnable() { // from class: bl0
                    @Override // java.lang.Runnable
                    public final void run() {
                        pk0 pk0Var2 = pk0Var;
                        boolean z4 = zApplied;
                        int i10 = i8;
                        boolean FloatTweenCallback = zC2;
                        if (pk0Var2.a.M) {
                            return;
                        }
                        if (!z4) {
                            OverlayPanelController dl0Var2 = pk0Var2.a;
                            dl0Var2.X(2, dl0Var2.a.getString(com.example.R.string.hd_refresh_fail));
                            return;
                        }
                        if (i10 > 0 && FloatTweenCallback) {
                            OverlayPanelController dl0Var3 = pk0Var2.a;
                            dl0Var3.X(0, dl0Var3.a.getString(com.example.R.string.hd_refresh_limited));
                        } else {
                            OverlayPanelController dl0Var4 = pk0Var2.a;
                            dl0Var4.X(i10 > 0 ? 1 : 0, i10 > 0 ? dl0Var4.a.getString(com.example.R.string.hd_refresh_hz, Integer.valueOf(i10)) : dl0Var4.a.getString(com.example.R.string.hd_refresh_default));
                        }
                    }
                });
                return;
            case 7:
                OverlayService overlayService = (OverlayService) this.j;
                int i10 = this.i;
                boolean z4 = OverlayService.p;
                overlayService.k = false;
                if (overlayService.h == null) {
                    return;
                }
                if (i10 == 1) {
                    overlayService.m = 0L;
                    overlayService.g();
                    OverlayPanelController dl0Var2 = overlayService.h;
                    if (dl0Var2 == null || dl0Var2.M) {
                        return;
                    }
                    dl0Var2.s.d();
                    return;
                }
                boolean zFeatureActive = ZyCore.featureActive(0);
                if (zFeatureActive) {
                    overlayService.m = 0L;
                } else if (overlayService.m == 0) {
                    overlayService.m = SystemClock.uptimeMillis();
                }
                if (i10 == -1 && (zFeatureActive || SystemClock.uptimeMillis() - overlayService.m < 540000)) {
                    overlayService.i.removeCallbacks(overlayService.j);
                    overlayService.i.postDelayed(overlayService.j, 20000L);
                    return;
                }
                overlayService.l = true;
                if (zFeatureActive) {
                    overlayService.g();
                    return;
                }
                OverlayPanelController dl0Var3 = overlayService.h;
                if (dl0Var3 != null && dl0Var3.f) {
                    Toast.makeText(overlayService, overlayService.getString(com.example.R.string.mo_space_expired), 1).show();
                }
                overlayService.n = "permit_expired";
                overlayService.stopSelf();
                return;
            default:
                r41 r41Var = (r41) this.j;
                int i14 = this.i;
                if (r41Var.p || i14 != r41Var.h) {
                    return;
                }
                if (SystemClock.uptimeMillis() - r41Var.j > 30000) {
                    r41Var.i = 0;
                }
                int i15 = r41Var.i;
                long[] jArr = r41.I;
                if (i15 >= jArr.length) {
                    return;
                }
                Handler handler = r41Var.l;
                q41 q41Var = new q41(r41Var, 2);
                r41Var.i = i15 + 1;
                handler.postDelayed(q41Var, jArr[i15]);
                return;
        }
    }
}
