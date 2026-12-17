package com.zayon.optimize.overlay;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.example.ui.zayon.DisplayResolutionApplier;
import com.example.ui.zayon.i1;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/com/zayon/optimize/overlay/ResolutionManager$RevertReceiver.java
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/com/zayon/optimize/overlay/ResolutionManager$RevertReceiver.smali
 */
public final class ResolutionManager$RevertReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("com.zayon.optimize.overlay.RES_REVERT".equals(intent.getAction())) {
            DisplayResolutionApplier.j(context, new i1(20, goAsync()));
        }
    }
}
