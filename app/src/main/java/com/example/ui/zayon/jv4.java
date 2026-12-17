package com.example.ui.zayon;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.provider.Settings;
import com.zayon.optimize.overlay.OverlayService;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/jv4.smali */
public abstract class jv4 {
    /* JADX WARN: Code duplicated, block: B:11:0x002d  */
    public static int g(Context context, String str) {
        boolean z = false;
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
        if (launchIntentForPackage != null) {
            launchIntentForPackage.addFlags(268435456);
            if (Settings.canDrawOverlays(context)) {
                try {
                    if (context.startForegroundService(new Intent(context, (Class<?>) OverlayService.class).putExtra("com.zayon.optimize.overlay.PACKAGE", str)) != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                } catch (IllegalStateException | SecurityException unused) {
                }
            } else {
                z = false;
            }
            try {
                context.startActivity(launchIntentForPackage);
                return z ? 2 : 1;
            } catch (ActivityNotFoundException | SecurityException unused2) {
                if (z) {
                    try {
                        context.startService(new Intent(context, (Class<?>) OverlayService.class).setAction("com.zayon.optimize.overlay.STOP"));
                    } catch (RuntimeException unused3) {
                    }
                }
            }
        }
        return 0;
    }
}
