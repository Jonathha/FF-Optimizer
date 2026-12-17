package com.example.ui.zayon;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import com.zayon.optimize.overlay.OverlayService;

public final class g7 extends BroadcastReceiver {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ g7(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        OverlayPanelController dl0Var;
        OverlayPanelView dm0Var;
        int streamMaxVolume;
        switch (this.a) {
            case 2:
                v10 v10Var = (v10) this.b;
                boolean zEquals = "android.intent.action.SCREEN_OFF".equals(intent.getAction());
                v10Var.k = zEquals;
                if (zEquals) {
                    v10Var.e.removeCallbacks(v10Var.p);
                    return;
                }
                u10 u10Var = v10Var.f;
                if (u10Var != null) {
                    u10Var.a();
                    v10Var.f();
                    return;
                }
                return;
            case 3:
                ((HeatMonitor) this.b).b(intent);
                return;
            case 5:
                int intExtra = intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", -1);
                if ((intExtra == -1 || intExtra == 3) && (dm0Var = (dl0Var = (OverlayPanelController) this.b).z) != null) {
                    AudioManager audioManager = dl0Var.r;
                    int iRound = 72;
                    if (audioManager != null && (streamMaxVolume = audioManager.getStreamMaxVolume(3)) > 0) {
                        iRound = Math.round((audioManager.getStreamVolume(3) * 100.0f) / streamMaxVolume);
                    }
                    if (dm0Var.S == 4 || iRound == dm0Var.D) {
                        return;
                    }
                    dm0Var.D = iRound;
                    dm0Var.I.invalidate();
                    return;
                }
                return;
            case 6:
                OverlayService overlayService = (OverlayService) this.b;
                boolean z = OverlayService.p;
                overlayService.a();
                return;
            default:
                return;
        }
    }
}
