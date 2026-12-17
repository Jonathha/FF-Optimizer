package com.example.ui.zayon;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.SystemClock;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;

public final /* synthetic */ class ik0 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    public /* synthetic */ ik0(Object obj, int i, Object obj2) {
        this.h = i;
        this.i = obj;
        this.j = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        switch (this.h) {
            case 0:
                ((OverlayPanelController) this.i).M((View) this.j);
                return;
            case 1:
                OverlayPanelController dl0Var = (OverlayPanelController) this.i;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.j;
                dl0Var.getClass();
                if (atomicBoolean.compareAndSet(false, true)) {
                    dl0Var.A(false, null);
                    return;
                }
                return;
            case 2:
                OverlayPanelController dl0Var2 = (OverlayPanelController) this.i;
                dl0Var2.R0 = (RamCleanResult) this.j;
                dl0Var2.a0();
                return;
            case 3:
                OverlayPanelController dl0Var3 = (OverlayPanelController) this.i;
                Uri uri = (Uri) this.j;
                dl0Var3.V = false;
                dl0Var3.W = SystemClock.uptimeMillis();
                dl0Var3.Z = true;
                dl0Var3.b0 = uri;
                dl0Var3.y();
                return;
            case 4:
                OverlayPanelController dl0Var4 = (OverlayPanelController) this.i;
                tt0 tt0Var = (tt0) this.j;
                tt0 tt0Var2 = dl0Var4.C0;
                if (tt0Var2 != tt0Var || tt0Var2 == null) {
                    return;
                }
                dl0Var4.M(tt0Var2);
                dl0Var4.C0 = null;
                return;
            case 5:
                OverlayPanelController dl0Var5 = (OverlayPanelController) this.i;
                Bitmap bitmap = (Bitmap) this.j;
                t00 t00Var = dl0Var5.h0;
                if (t00Var == null || !t00Var.l) {
                    z = false;
                } else {
                    z = false;
                    t00Var.l = false;
                    t00Var.a();
                }
                mk mkVar = dl0Var5.l0;
                if (mkVar != null) {
                    mkVar.c(z);
                }
                kc0 kc0Var = dl0Var5.q0;
                if (kc0Var != null) {
                    kc0Var.d(z);
                }
                fr[] frVarArr = dl0Var5.r0;
                int length = frVarArr.length;
                for (int r4 = 0; r4 < length; r4++) {
                    fr frVar = frVarArr[r4];
                    if (frVar != null) {
                        frVar.g = z;
                        frVar.a();
                    }
                    z = false;
                }
                if (!dl0Var5.M && dl0Var5.f) {
                    dl0Var5.T(bitmap);
                    return;
                }
                dl0Var5.o0 = false;
                if (bitmap != null) {
                    bitmap.recycle();
                    return;
                }
                return;
            case 6:
                OverlayPanelTicker rk0Var = (OverlayPanelTicker) this.i;
                String str = (String) this.j;
                if (rk0Var.i.M) {
                    return;
                }
                OverlayPanelController dl0Var6 = rk0Var.i;
                if (dl0Var6.f) {
                    return;
                }
                boolean zEquals = str.equals(dl0Var6.b);
                if (zEquals) {
                    dl0Var6.i1 = true;
                }
                dl0Var6.Q(zEquals);
                rk0Var.i.P();
                return;
            case 7:
                OverlayPanelTicker rk0Var2 = (OverlayPanelTicker) this.i;
                cl0 cl0Var = (cl0) this.j;
                if (rk0Var2.i.M) {
                    return;
                }
                String str2 = cl0Var.b;
                if (str2 != null) {
                    OverlayPanelController dl0Var7 = rk0Var2.i;
                    boolean zEquals2 = str2.equals(dl0Var7.b);
                    if (zEquals2) {
                        dl0Var7.i1 = true;
                    }
                    dl0Var7.Q(zEquals2);
                }
                OverlayPanelController dl0Var8 = rk0Var2.i;
                if (dl0Var8.f) {
                    return;
                }
                if (!cl0Var.a) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    OverlayPanelController dl0Var9 = rk0Var2.i;
                    if (jCurrentTimeMillis - dl0Var9.h <= 480000) {
                        return;
                    } else {
                        dl0Var8 = dl0Var9;
                    }
                }
                dl0Var8.c.accept(cl0Var.a ? "game_closed" : "hidden_8m");
                return;
            case 8:
                OverlayResolutionBridge tk0Var = (OverlayResolutionBridge) this.i;
                ThermalToastView g40Var = (ThermalToastView) this.j;
                OverlayPanelController dl0Var10 = tk0Var.a;
                if (dl0Var10.y0 == g40Var) {
                    dl0Var10.N();
                    return;
                }
                return;
            case 16:
                OverlayResolutionView resolutionView = (OverlayResolutionView) this.i;
                EditText editText = (EditText) this.j;
                editText.requestFocus();
                InputMethodManager inputMethodManager = (InputMethodManager) resolutionView.getContext().getSystemService("input_method");
                if (inputMethodManager != null) {
                    inputMethodManager.showSoftInput(editText, 0);
                    return;
                }
                return;
            case 17:
                DisplayResolutionApplier.h((dt0) this.i, DisplayResolutionApplier.k((Context) this.j), false);
                return;
            case 19:
                tt0 tt0Var3 = (tt0) this.i;
                OverlayPanelController dl0Var11 = ((OverlayDnsFailureCallback) this.j).h;
                dl0Var11.l.post(new ik0(dl0Var11, 4, tt0Var3));
                return;
            case 20:
                InputStream inputStream = (InputStream) this.i;
                BlockingQueue blockingQueue = (BlockingQueue) this.j;
                String str5 = RootShellBackend.g;
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                bufferedReader.close();
                                blockingQueue.add(str5);
                                return;
                            }
                            blockingQueue.add(line);
                        } catch (Throwable th) {
                            try {
                                bufferedReader.close();
                                throw th;
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                                throw th;
                            }
                        }
                    }
                } catch (Exception unused4) {
                } catch (Throwable th3) {
                    blockingQueue.add(str5);
                    throw th3;
                }
                break;
            case 21:
                try {
                    ((StringBuilder) this.i).append(ws2.l(((Process) this.j).getErrorStream()));
                    return;
                } catch (IOException | RuntimeException unused5) {
                    return;
                }
            case 22:
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) this.i;
                Runnable runnable = (Runnable) this.j;
                atomicBoolean2.set(true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                return;
        }
    }
}
