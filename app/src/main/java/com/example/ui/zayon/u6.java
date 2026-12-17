package com.example.ui.zayon;

import android.content.Context;
import android.graphics.Bitmap;
import android.hardware.usb.UsbDevice;
import android.media.MediaPlayer;
import android.os.HandlerThread;
import android.util.ArrayMap;
import android.view.Surface;
import com.example.R;
import com.example.ui.zayon.gamespace.GameEntry;
import com.example.ui.zayon.gamespace.GameSpaceActivity;
import com.example.ui.zayon.modemain.PosterView;
import io.github.muntashirakon.adb.AdbStream;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/u6.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/u6.smali
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/sf0.smali
 *
 * PARTIAL, on purpose. R8-merged 29-case Runnable dispatcher. Only the Zayon
 * cases whose callers/targets exist in the project are rebuilt (verified
 * against u6.smali):
 *   case 7  (:pswitch_15) -> jx foreground logcat stream attach / timeout arm / close
 *   case 8  (:pswitch_14) -> l00 icon bitmap load + Palette dominant color + aw callback
 *   case 9  (:pswitch_13) -> Consumer result delivery from a5
 *   case 10 (:pswitch_12) -> GameLabFragment dumpsys input touch slot count probe
 *   case 11 (:pswitch_11) -> GameSpaceActivity async MediaPlayer/Surface release
 *   case 12 (:pswitch_10) -> GameSpaceActivity temperature/battery telemetry TextView update
 *   case 13 (:pswitch_f)  -> HomeFragment hero card switch update via e1 case 4
 *   case 14 (:pswitch_e)  -> HomeFragment dismiss island_slot (GameIslandSheet.i())
 *   case 17 (:pswitch_b)  -> TokenBalanceSheet remove ZyBox toast view from FrameLayout
 *   case 18 (:pswitch_a)  -> MainActivity tab restore (A(str))
 *   case 19 (:pswitch_9)  -> MainActivity game order load (c90.g(l00))
 *   case 20 (:pswitch_8)  -> MainActivity zayon-config fetch + update metadata parse + a5(12)
 *   case 23 (:pswitch_5)  -> GameLaunchSheet PosterView async bitmap load & process
 *   case 25 (:pswitch_3)  -> NetworkMonitor check-in timeout fallback via ph0.a(false)
 *   case 26 (:pswitch_2)  -> OverlayPanelController NetworkPingMonitor shell handle close + HandlerThread quitSafely
 *   case 27 (:pswitch_1)  -> NetworkPingMonitor post NetworkPingSnapshot onto ai0.v0 and invalidate
 *   case 28 (:pswitch_0)  -> UsbOtgManager (zayon-otg-activate) tcpip:5555 activation via UsbAdbBridge + ZayonAdbConnectionManager
 *   case 29 (default)     -> OverlayPanelController.M(RamCleanEffectView) dismiss view removal
 * Cases referencing unrecovered modules (bw, uc0) or
 * third-party Firebase/AndroidX internals stay omitted until needed. Name preserved.
 */
public final /* synthetic */ class u6 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    public /* synthetic */ u6(Object obj, int i, Object obj2) {
        this.h = i;
        this.i = obj;
        this.j = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.h) {
            case 7:
                ForegroundAppWatcher jxVar = (ForegroundAppWatcher) this.i;
                ShellProcessHandle cc1Var = (ShellProcessHandle) this.j;
                if (jxVar.h) {
                    if (cc1Var != null) {
                        new Thread(new ShellProcessCloseRunnable(cc1Var, 0), "zayon-fg-close").start();
                        return;
                    }
                    return;
                } else if (cc1Var == null) {
                    jxVar.a();
                    return;
                } else {
                    jxVar.e = cc1Var;
                    jxVar.d.postDelayed(jxVar.k, 5000L);
                    return;
                }
            case 8:
                GameCatalogCache l00Var = (GameCatalogCache) this.i;
                GameEntry f00Var = (GameEntry) this.j;
                Bitmap bitmapB = l00Var.a.B(f00Var, l00Var.d);
                int i2 = l00Var.e;
                try {
                    c90 c90VarF = new ji2(bitmapB).f();
                    PaletteSwatch xl0Var = (PaletteSwatch) ((ArrayMap) c90VarF.j).get(PaletteTarget.e);
                    int i3 = xl0Var != null ? xl0Var.d : 0;
                    if (i3 != 0) {
                        i2 = i3;
                    } else {
                        PaletteSwatch xl0Var2 = (PaletteSwatch) c90VarF.l;
                        if (xl0Var2 != null) {
                            i2 = xl0Var2.d;
                        }
                    }
                } catch (RuntimeException unused) {
                }
                l00Var.c.post(new aw(l00Var, f00Var, bitmapB, i2 | (-16777216)));
                return;
            case 9:
                ((Consumer) this.i).accept(this.j);
                return;
            case 11:
                MediaPlayer mediaPlayer = (MediaPlayer) this.i;
                Surface surface = (Surface) this.j;
                boolean z = GameSpaceActivity.V0;
                if (mediaPlayer != null) {
                    try {
                        mediaPlayer.stop();
                    } catch (IllegalStateException unused2) {
                    }
                    mediaPlayer.release();
                }
                if (surface != null) {
                    surface.release();
                    return;
                }
                return;
            case 12:
                GameSpaceActivity gameSpaceActivity = (GameSpaceActivity) this.i;
                float[] fArr = (float[]) this.j;
                boolean z2 = GameSpaceActivity.V0;
                if (gameSpaceActivity.v0) {
                    return;
                }
                gameSpaceActivity.n0.setText(Float.isNaN(fArr[0]) ? "\u2013" : String.format(Locale.US, "%.1f\u00b0C", Float.valueOf(fArr[0])));
                gameSpaceActivity.q0.setText(Float.isNaN(fArr[1]) ? "\u2013" : Math.round(fArr[1]) + "%");
                return;
            case 23:
                final GameLaunchSheet gameLaunchSheet = (GameLaunchSheet) this.i;
                final GameEntry f00Var2 = (GameEntry) this.j;
                PosterView posterView = gameLaunchSheet.o;
                final int width = posterView.getWidth() > 0 ? posterView.getWidth() : gameLaunchSheet.getWidth();
                final int iRound = Math.round(gameLaunchSheet.h * 250.0f);
                if (width <= 0) {
                    return;
                }
                GameCatalogCache l00Var3 = gameLaunchSheet.i;
                Consumer consumer = new Consumer() { // from class: sf0
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        Bitmap bitmap = (Bitmap) obj;
                        GameLaunchSheet gameLaunchSheet2 = gameLaunchSheet;
                        GameCatalogCache l00Var4 = gameLaunchSheet2.i;
                        l00Var4.b.execute(new a5(4, l00Var4, new m10(gameLaunchSheet2, bitmap, width, iRound, 2), new q40(gameLaunchSheet2, f00Var2, 1)));
                    }
                };
                l00Var3.getClass();
                l00Var3.b.execute(new a5(4, l00Var3, new GameIconLoadCallable(l00Var3, f00Var2, width), consumer));
                return;
            case 26:
                NetworkPingMonitor pingMonitor = (NetworkPingMonitor) this.i;
                HandlerThread handlerThread = (HandlerThread) this.j;
                ShellProcessHandle cc1Var2 = pingMonitor.pingProcess;
                pingMonitor.pingProcess = null;
                if (cc1Var2 != null) {
                    try {
                        cc1Var2.close();
                    } catch (Throwable unused5) {
                    }
                }
                handlerThread.quitSafely();
                return;
            case 27:
                NetworkPingMonitor pingMonitor2 = (NetworkPingMonitor) this.i;
                NetworkPingSnapshot bi0Var = (NetworkPingSnapshot) this.j;
                if (pingMonitor2.running) {
                    ai0 ai0Var = pingMonitor2.dnsFailureCallback.h.N0;
                    if (ai0Var != null) {
                        ai0Var.v0 = bi0Var;
                        ai0Var.invalidate();
                    }
                }
                return;
            case 28:
                UsbOtgManager ak0Var = (UsbOtgManager) this.i;
                UsbDevice usbDevice = (UsbDevice) this.j;
                Context context3 = ak0Var.a;
                boolean z5 = true;
                ZayonAdbConnectionManager adbManager = null;
                UsbAdbBridge t61Var = null;
                String string;
                try {
                    UsbAdbBridge t61Var2 = new UsbAdbBridge(ak0Var.b, usbDevice);
                    t61Var = t61Var2;
                    adbManager = new ZayonAdbConnectionManager(context3.getApplicationContext());
                    adbManager.setTimeout(90L, TimeUnit.SECONDS);
                    if (!adbManager.connect("127.0.0.1", t61Var2.l.getLocalPort())) {
                        string = context3.getString(com.example.R.string.pr_otg_target_deny);
                        z5 = false;
                    } else {
                        String strN;
                        try {
                            AdbStream adbStreamOpenStream = adbManager.openStream("tcpip:5555");
                            try {
                                strN = ws2.n(adbStreamOpenStream.openInputStream());
                                adbStreamOpenStream.close();
                            } catch (Throwable th2) {
                                if (adbStreamOpenStream != null) {
                                    try {
                                        adbStreamOpenStream.close();
                                    } catch (Throwable th3) {
                                        th2.addSuppressed(th3);
                                    }
                                }
                                throw th2;
                            }
                        } catch (Exception unused6) {
                            strN = "";
                        }
                        String lowerCase = strN.toLowerCase();
                        if (lowerCase.contains("fail") || lowerCase.contains("error")) {
                            string = context3.getString(com.example.R.string.pr_fail_prefix, strN.trim());
                            z5 = false;
                        } else {
                            string = context3.getString(com.example.R.string.pr_otg_tcp_ready);
                        }
                    }
                } catch (Throwable th) {
                    String message = th.getMessage();
                    if (message == null || message.isEmpty()) {
                        message = th.getClass().getSimpleName();
                    }
                    string = context3.getString(com.example.R.string.pr_fail_prefix, message);
                    z5 = false;
                } finally {
                    if (adbManager != null) {
                        try {
                            adbManager.close();
                        } catch (Throwable unused7) {
                        }
                    }
                    if (t61Var != null) {
                        t61Var.close();
                    }
                }
                ak0Var.c.post(new MergedRunnable(4, ak0Var, string, z5));
                return;
            case 29:
                ((OverlayPanelController) this.i).M((RamCleanEffectView) this.j);
                return;
        }
    }
}
