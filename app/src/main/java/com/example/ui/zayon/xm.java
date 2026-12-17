package com.example.ui.zayon;

import android.content.Context;
import android.os.VibrationEffect;
import android.os.Vibrator;

public abstract class xm {
    public static void i(Context context, long[] jArr) {
        Vibrator vibrator;
        if (context.getApplicationContext().getSharedPreferences("zayon_overlay", 0).getBoolean("menu_haptic", true)
                && (vibrator = (Vibrator) context.getSystemService("vibrator")) != null
                && vibrator.hasVibrator()) {
            try {
                vibrator.vibrate(VibrationEffect.createWaveform(jArr, -1));
            } catch (RuntimeException unused) {
            }
        }
    }
}
