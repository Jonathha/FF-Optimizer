package com.example.ui.zayon;

import android.content.BroadcastReceiver;
import android.content.Context;
import com.zayon.optimize.overlay.OverlayService;

/*
 * Reconstructed from:
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/ct0.smali
 */
public final /* synthetic */ class ReceiverPendingResultRunnable implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ Context i;
    public final /* synthetic */ BroadcastReceiver.PendingResult j;

    public /* synthetic */ ReceiverPendingResultRunnable(Context context, BroadcastReceiver.PendingResult pendingResult, int i) {
        this.h = i;
        this.i = context;
        this.j = pendingResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.h) {
            case 0:
                OverlayService.d(this.i);
                this.j.finish();
                return;
            default:
                Context context = this.i;
                for (int i = 0; i < 18 && !DisplayResolutionApplier.f(context); i++) {
                    try {
                        Thread.sleep(500L);
                    } catch (InterruptedException unused) {
                    }
                }
                DisplayResolutionApplier.b(context);
                this.j.finish();
                return;
        }
    }
}
