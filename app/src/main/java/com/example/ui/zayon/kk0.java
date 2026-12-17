package com.example.ui.zayon;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/kk0.smali */
public final /* synthetic */ class kk0 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ OverlayPanelController i;
    public final /* synthetic */ AtomicBoolean j;
    public final /* synthetic */ String k;

    public /* synthetic */ kk0(OverlayPanelController dl0Var, AtomicBoolean atomicBoolean, String str, int i) {
        this.h = i;
        this.i = dl0Var;
        this.j = atomicBoolean;
        this.k = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmapA;
        Bitmap bitmapCreateScaledBitmap;
        switch (this.h) {
            case 0:
                OverlayPanelController dl0Var = this.i;
                AtomicBoolean atomicBoolean = this.j;
                String str = this.k;
                if (!dl0Var.M) {
                    new Thread(new kk0(dl0Var, atomicBoolean, str, 1), "zayon-shot").start();
                    break;
                }
                break;
            default:
                OverlayPanelController dl0Var2 = this.i;
                AtomicBoolean atomicBoolean2 = this.j;
                String str2 = this.k;
                Handler handler = dl0Var2.l;
                Context context = dl0Var2.a;
                Uri uriB = null;
                try {
                    bitmapA = hw0.a(context);
                    if (bitmapA != null) {
                        try {
                            int iMin = Math.min(380, bitmapA.getWidth());
                            bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapA, iMin, Math.max(1, Math.round((iMin / bitmapA.getWidth()) * bitmapA.getHeight())), true);
                        } catch (Throwable unused) {
                            bitmapCreateScaledBitmap = null;
                        }
                    } else {
                        bitmapCreateScaledBitmap = null;
                    }
                } catch (Throwable unused2) {
                    bitmapA = null;
                    bitmapCreateScaledBitmap = null;
                }
                if (!atomicBoolean2.compareAndSet(false, true)) {
                    if (bitmapCreateScaledBitmap != null) {
                        bitmapCreateScaledBitmap.recycle();
                    }
                    if (bitmapA != null) {
                        bitmapA.recycle();
                    }
                } else {
                    handler.post(new g10(5, dl0Var2, bitmapCreateScaledBitmap, bitmapA != null));
                    if (bitmapA != null) {
                        try {
                            uriB = hw0.b(context, bitmapA, str2);
                        } catch (Throwable unused3) {
                        }
                        bitmapA.recycle();
                    }
                    handler.post(new ik0(dl0Var2, 3, uriB));
                }
                break;
        }
    }
}
