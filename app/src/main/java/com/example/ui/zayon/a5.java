package com.example.ui.zayon;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.example.R;
import com.example.data.games.GameLibrary;
import com.example.ui.zayon.gamespace.GameEntry;
import com.example.ui.zayon.gamespace.GameSpaceActivity;
import com.example.ui.zayon.gamespace.GsCardModel;
import io.github.muntashirakon.adb.android.AdbMdns;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.function.Consumer;

/*
 * Reconstructed from APP-Guarly defpackage/a5.java with active repo-publico cases:
 *   case 0  -> AdbConnectionKeeper wireless ADB pairing (vl0)
 *   case 4  -> GameCatalogCache background Callable -> Consumer dispatch (u6, c10)
 *   case 6  -> GameSpaceActivity carousel load backed by GameLibrary + GameCatalogCache
 *   case 7  -> GameSpaceEntryRunnable token check / PrivilegeManager prompt
 *   case 8  -> q20 async app icon load
 *   case 9  -> q20 capability post fallback
 *   case 16 -> qm0 killed app stat update (d5)
 *   default -> ShellLineCallback stream reader (ws2, AdbShellBackend, ShizukuShellBackend)
 */
public final /* synthetic */ class a5 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    public /* synthetic */ a5(int i, Object obj, Object obj2, Object obj3) {
        this.h = i;
        this.i = obj;
        this.j = obj2;
        this.k = obj3;
    }

    public /* synthetic */ a5(int i, Object obj, Object obj2, String str) {
        this.h = i;
        this.i = obj;
        this.k = obj2;
        this.j = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objCall;
        int i;
        Drawable applicationIcon;
        boolean zConnectTls = false;
        switch (this.h) {
            case 0: {
                AdbConnectionKeeper f5Var = (AdbConnectionKeeper) this.i;
                String str = (String) this.j;
                AdbConnectCallback e5Var = (AdbConnectCallback) this.k;
                String resultMsg;
                AdbMdns adbMdns = null;
                try {
                    ZayonAdbConnectionManager z4VarG = ZayonAdbConnectionManager.getInstance(f5Var.a);
                    f5Var.h(z4VarG, 3);
                    int[] iArr = {-1};
                    InetAddress[] addrRef = {null};
                    Object obj = new Object();
                    adbMdns = new AdbMdns(f5Var.a, AdbMdns.SERVICE_TYPE_TLS_PAIRING, new d0(obj, addrRef, iArr, 3));
                    adbMdns.start();
                    synchronized (obj) {
                        if (iArr[0] < 0) {
                            obj.wait(20000L);
                        }
                    }
                    if (iArr[0] < 0) {
                        zConnectTls = false;
                        resultMsg = ee2.n(f5Var.a).getString(com.example.R.string.pr_adb_pair_port_none);
                    } else {
                        InetAddress discovered = addrRef[0];
                        boolean zPair = z4VarG.pair(discovered != null ? discovered.getHostAddress() : "127.0.0.1", iArr[0], str);
                        Context context = f5Var.a;
                        if (zPair) {
                            zConnectTls = z4VarG.connectTls(context, 30000L);
                            if (zConnectTls) {
                                f5Var.e = 3;
                                f5Var.g(z4VarG);
                            }
                            resultMsg = zConnectTls
                                    ? ee2.n(context).getString(com.example.R.string.pr_adb_wireless_ok)
                                    : ee2.n(context).getString(com.example.R.string.pr_adb_pair_conn_fail);
                        } else {
                            zConnectTls = false;
                            resultMsg = ee2.n(context).getString(com.example.R.string.pr_adb_pair_fail);
                        }
                    }
                } catch (Throwable th) {
                    zConnectTls = false;
                    resultMsg = f5Var.k(th);
                } finally {
                    if (adbMdns != null) {
                        try {
                            adbMdns.stop();
                        } catch (Throwable unused) {
                        }
                    }
                }
                f5Var.e(zConnectTls, resultMsg, e5Var);
                return;
            }
            case 4: {
                GameCatalogCache l00Var = (GameCatalogCache) this.i;
                Callable callable = (Callable) this.j;
                Consumer consumer = (Consumer) this.k;
                try {
                    objCall = callable.call();
                } catch (Exception unused) {
                    objCall = null;
                }
                l00Var.c.post(new u6(consumer, 9, objCall));
                return;
            }
            case 6: {
                GameSpaceActivity gameSpaceActivity = (GameSpaceActivity) this.i;
                String str4 = (String) this.j;
                GameCatalogCache l00Var2 = (GameCatalogCache) this.k;
                ArrayList arrayList = gameSpaceActivity.V;
                if (gameSpaceActivity.v0) {
                    return;
                }
                GameLibrary gameLibrary = new GameLibrary(gameSpaceActivity);
                ArrayList<String> arrayList2 = new ArrayList<>(gameLibrary.libraryPackages());
                if (str4 == null || !arrayList2.contains(str4)) {
                    str4 = gameLibrary.heroPackage();
                    if (str4 == null && !arrayList2.isEmpty()) {
                        str4 = arrayList2.get(arrayList2.size() - 1);
                    }
                }
                GameEntry f00VarA = str4 == null ? null : l00Var2.a(str4);
                if (f00VarA != null) {
                    arrayList.add(new GsCardModel(f00VarA));
                }
                for (int size = arrayList2.size() - 1; size >= 0; size--) {
                    GameEntry f00VarA2 = l00Var2.a(arrayList2.get(size));
                    if (f00VarA2 != null && f00VarA2 != f00VarA) {
                        arrayList.add(new GsCardModel(f00VarA2));
                    }
                }
                gameSpaceActivity.M.setAdapter(gameSpaceActivity.W);
                int width = (gameSpaceActivity.M.getWidth() - gameSpaceActivity.M.getPaddingLeft()) - gameSpaceActivity.M.getPaddingRight();
                if (width > 0) {
                    n30 n30Var = gameSpaceActivity.W;
                    int iRound = Math.round((width - (gameSpaceActivity.G * 24.0f)) / 3.0f);
                    if (iRound != n30Var.e && iRound > 0) {
                        n30Var.e = iRound;
                        n30Var.notifyDataSetChanged();
                    }
                }
                if (arrayList.isEmpty()) {
                    gameSpaceActivity.S = "";
                    gameSpaceActivity.v();
                    return;
                }
                gameSpaceActivity.X = 0;
                gameSpaceActivity.Z = 0;
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    ((GsCardModel) arrayList.get(i7)).c(i7 == gameSpaceActivity.X, false);
                }
                String str5 = ((GsCardModel) arrayList.get(gameSpaceActivity.X)).a.b;
                gameSpaceActivity.S = str5 != null ? str5 : "";
                gameSpaceActivity.v();
                gameSpaceActivity.w();
                gameSpaceActivity.M.scrollToPosition(0);
                int iRound2 = Math.round(Math.min(720.0f, gameSpaceActivity.G * 260.0f));
                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                    GsCardModel p30Var = (GsCardModel) arrayList.get(i8);
                    GameEntry f00Var = p30Var.a;
                    c10 c10Var = new c10(gameSpaceActivity, p30Var, 0);
                    l00Var2.getClass();
                    l00Var2.b.execute(new a5(4, l00Var2, new GameIconLoadCallable(l00Var2, f00Var, iRound2), c10Var));
                }
                if (!gameSpaceActivity.i0 || gameSpaceActivity.j0) {
                    return;
                }
                gameSpaceActivity.M.post(new a10(gameSpaceActivity, 3));
                return;
            }
            case 7: {
                Activity activity = (Activity) this.i;
                int[] iArr3 = (int[]) this.k;
                String str6 = (String) this.j;
                GameSpaceActivity.V0 = false;
                if (activity.isFinishing() || activity.isDestroyed()) {
                    return;
                }
                int i9 = iArr3[0];
                if ((i9 > 0 && (i = iArr3[1]) >= 0 && i < i9) || i9 < 0) {
                    if (GameSpaceActivity.V0) {
                        return;
                    }
                    GameSpaceActivity.V0 = true;
                    new Thread(new GameSpaceEntryRunnable(activity, str6), "zayon-space").start();
                    return;
                }
                GameSpaceEntryRunnable d10Var = new GameSpaceEntryRunnable(2, activity, str6);
                if (PrivilegeManager.e(activity).n() != null) {
                    d10Var.run();
                    return;
                } else {
                    new m1(activity, new m3(activity, 1), d10Var).c.show();
                    return;
                }
            }
            case 8: {
                final q20 q20Var = (q20) this.i;
                final String str7 = (String) this.j;
                final ImageView imageView = (ImageView) this.k;
                try {
                    applicationIcon = q20Var.a.getPackageManager().getApplicationIcon(str7);
                } catch (PackageManager.NameNotFoundException unused) {
                    applicationIcon = null;
                }
                final Drawable loadedIcon = applicationIcon;
                q20Var.e.post(() -> {
                    if (loadedIcon != null) {
                        q20Var.C0.put(str7, loadedIcon);
                    }
                    if (str7.equals(imageView.getTag())) {
                        imageView.setImageDrawable(loadedIcon);
                    }
                });
                return;
            }
            case 9: {
                q20 q20Var2 = (q20) this.i;
                GfxDeviceCapabilities u20Var = (GfxDeviceCapabilities) this.j;
                s20 s20Var = (s20) this.k;
                if (q20Var2.A0) {
                    return;
                }
                boolean changed = u20Var.a != q20Var2.u0.a
                        || u20Var.b != q20Var2.u0.b
                        || u20Var.c != q20Var2.u0.c
                        || u20Var.d != q20Var2.u0.d;
                q20Var2.u0 = u20Var;
                if (q20Var2.t0 != null) {
                    if (changed) {
                        q20Var2.a();
                    }
                    return;
                }
                q20Var2.t0 = s20Var;
                Context context3 = q20Var2.b;
                boolean[] zArr = new boolean[4];
                String[] strArr = new String[4];
                for (int i10 = 0; i10 < 4; i10++) {
                    strArr[i10] = String.valueOf(GfxProfileApplier.a[i10]);
                    zArr[i10] = !s20Var.a[i10];
                }
                q20Var2.U = new c90(q20Var2, R.id.gf_seg_hz, strArr, null, true, 28, 12.5f, zArr, new j20(q20Var2, 1));
                boolean[] zArr2 = s20Var.b;
                boolean[] zArr3 = {!zArr2[0], !zArr2[1], !zArr2[2]};
                String[] strArr2 = {
                        context3.getString(R.string.gs_cmode_natural),
                        context3.getString(R.string.gs_cmode_vivid),
                        context3.getString(R.string.gs_cmode_high_contrast)
                };
                q20Var2.V = new c90(q20Var2, R.id.gf_seg_cm, strArr2, null, false, 28, 12.5f, zArr3, new j20(q20Var2, 2));
                boolean[] zArr4 = new boolean[5];
                for (int i11 = 0; i11 < 4; i11++) {
                    zArr4[i11] = !s20Var.c;
                }
                q20Var2.W = new c90(q20Var2, R.id.gf_seg_fps, new String[]{"30", "60", "90", "120", context3.getString(R.string.gs_fps_max)}, null, true, 28, 12.5f, zArr4, new j20(q20Var2, 3));
                String[] strArr3 = {context3.getString(R.string.gs_drv_default), "Game Driver", "Vulkan"};
                String[] strArr4 = {
                        context3.getString(R.string.gs_drv_sub_system),
                        context3.getString(R.string.gs_drv_sub_updatable),
                        context3.getString(R.string.gs_drv_sub_experimental)
                };
                boolean[] zArr5 = {false, !s20Var.f, !s20Var.g};
                q20Var2.X = new c90(q20Var2, R.id.gf_seg_drv, strArr3, strArr4, false, 34, 12.0f, zArr5, new j20(q20Var2, 4));
                String[] strArr5 = {
                        context3.getString(R.string.gs_gm_standard),
                        context3.getString(R.string.gs_gm_performance),
                        context3.getString(R.string.gs_gm_saver)
                };
                boolean z13 = !s20Var.d;
                boolean[] zArr6 = {false, z13, z13};
                q20Var2.Y = new c90(q20Var2, R.id.gf_seg_gm, strArr5, null, false, 28, 12.0f, zArr6, new j20(q20Var2, 5));
                q20Var2.Z = new c90(q20Var2, R.id.gf_seg_anim, new String[]{
                        context3.getString(R.string.gs_anim_normal),
                        context3.getString(R.string.gs_anim_fast),
                        context3.getString(R.string.gs_anim_off)
                }, null, false, 28, 12.0f, null, new j20(q20Var2, 6));
                q20.i(q20Var2.t, q20Var2.n(strArr, zArr, " Hz"));
                q20.i(q20Var2.u, q20Var2.n(strArr2, zArr3, ""));
                q20.i(q20Var2.v, s20Var.c ? null : context3.getString(R.string.gs_unsupported_device));
                StringBuilder sb = new StringBuilder(s20Var.g ? context3.getString(R.string.gs_drv_vulkan_angle) : "");
                if (!s20Var.f) {
                    sb.append(sb.length() > 0 ? " " : "");
                    sb.append(context3.getString(R.string.gs_unsupported_items, "Game Driver"));
                }
                if (!s20Var.g) {
                    sb.append(sb.length() > 0 ? ". " : "");
                    sb.append(context3.getString(R.string.gs_unsupported_items, "Vulkan"));
                }
                q20.i(q20Var2.w, sb.toString());
                q20Var2.C.setEnabled(s20Var.c);
                q20Var2.E.setAlpha(s20Var.c ? 1.0f : 0.4f);
                q20Var2.K.setAlpha(s20Var.e ? 1.0f : 0.4f);
                q20Var2.a();
                return;
            }
            case 15: {
                OverlayPanelTicker rk0Var = (OverlayPanelTicker) this.i;
                PrivilegeManager v1Var = (PrivilegeManager) this.k;
                String str15 = (String) this.j;
                boolean z15 = true;
                try {
                    iu iuVar15 = v1Var.l("dumpsys activity activities | grep -m1 -E 'topResumedActivity|mResumedActivity'");
                    if (iuVar15.b == -1 || !iuVar15.a.contains(" " + str15 + "/")) {
                        z15 = false;
                    }
                    rk0Var.i.m1 = false;
                    if (!z15) {
                        return;
                    }
                    rk0Var.i.l.post(new ik0(rk0Var, 6, str15));
                    return;
                } catch (Throwable th) {
                    rk0Var.i.m1 = false;
                    throw th;
                }
            }
            case 16: {
                qm0 qm0Var = (qm0) this.i;
                View view3 = (View) this.j;
                pm0 pm0Var = (pm0) this.k;
                LinearLayout linearLayout = qm0Var.A;
                linearLayout.removeView(view3);
                ArrayList<pm0> arrayList3 = new ArrayList<>(qm0Var.j0);
                arrayList3.remove(pm0Var);
                qm0Var.j0 = arrayList3;
                qm0Var.h0--;
                qm0Var.i0 += pm0Var.d;
                qm0Var.x.setText("+" + String.format(Locale.US, "%.1f", Float.valueOf(qm0Var.i0 / 1024.0f)).replace('.', ',') + " GB");
                if (linearLayout.getChildCount() == 0) {
                    qm0Var.f(true);
                }
                return;
            }
            default: {
                InputStream inputStream = (InputStream) this.i;
                ShellLineCallback bc1Var = (ShellLineCallback) this.j;
                Runnable runnable2 = (Runnable) this.k;
                try {
                    try (BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {
                        while (true) {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            bc1Var.b(line);
                        }
                    }
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                } catch (Exception unused) {
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                } catch (Throwable th) {
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                    throw th;
                }
                return;
            }
        }
    }
}
