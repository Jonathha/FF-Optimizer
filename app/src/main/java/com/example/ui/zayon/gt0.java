package com.example.ui.zayon;

import android.content.Context;
import android.content.SharedPreferences;
import android.hardware.display.DisplayManager;
import android.util.DisplayMetrics;
import android.view.Display;
import java.util.Locale;

public final class gt0 {
    public static final ft0[] d = {new ft0("Custom", 0, 0, 0, "tune"), new ft0("iPhone 17 Pro Max", 1320, 2868, 460, "smartphone"), new ft0("iPhone 18 Pro Max", 1320, 2868, 460, "smartphone"), new ft0("Galaxy S25 Ultra", 1440, 3120, 500, "smartphone"), new ft0("Galaxy Z Fold7", 1968, 2184, 368, "devices_fold"), new ft0("Pixel 10 Pro XL", 1344, 2992, 486, "smartphone"), new ft0("ROG Phone 9 Pro", 1080, 2400, 388, "sports_esports"), new ft0("iPad Pro 13\"", 2064, 2752, 264, "tablet")};
    public int a;
    public int b;
    public int c;

    public gt0(int i, int i2, int i3, int i4) {
        this.a = Math.min(i, i2);
        this.b = Math.max(i, i2);
        this.c = i3;
    }

    public static gt0 a(Context context) {
        b(context);
        SharedPreferences sharedPreferences = context.getSharedPreferences("zayon_resolution", 0);
        return new gt0(sharedPreferences.getInt("base_w", 1080), sharedPreferences.getInt("base_h", 2400), sharedPreferences.getInt("base_dpi", 400), 0);
    }

    public static void b(Context context) {
        Context applicationContext = context.getApplicationContext();
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("zayon_resolution", 0);
        if (sharedPreferences.contains("base_w")) {
            if (sharedPreferences.getInt("base_ver", 1) >= 2) {
                return;
            }
            if (DisplayResolutionApplier.i(applicationContext).getBoolean("applied", false)) {
                sharedPreferences.edit().putInt("base_ver", 2).apply();
                return;
            }
        }
        DisplayManager displayManager = (DisplayManager) applicationContext.getSystemService(DisplayManager.class);
        Display display = displayManager == null ? null : displayManager.getDisplay(0);
        if (display == null) {
            return;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        display.getRealMetrics(displayMetrics);
        int iMin = Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels);
        int iMax = Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels);
        int i = displayMetrics.densityDpi;
        if (iMin <= 0 || iMax <= 0 || i <= 0) {
            return;
        }
        sharedPreferences.edit().putInt("base_w", iMin).putInt("base_h", iMax).putInt("base_dpi", i).putInt("base_ver", 2).apply();
    }

    public static String c(float f) {
        return String.format(Locale.US, "%.2f", Float.valueOf(f));
    }

    public static int d(int i, int i2) {
        return i2 != 0 ? d(i2, i % i2) : i;
    }

    public int e(int i, int i2) {
        return Math.min(800, Math.max(Math.min(380, this.c), Math.round((Math.min(i, i2) / 4.0f) / 10.0f) * 10));
    }
}
