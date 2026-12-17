package com.example.ui.zayon;

import com.example.R;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/ju.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/ju.smali
 *
 * Catalog of all 24 overlay features (icon key + string resource ID).
 * Cleaned dead branch from JADX decompilation and mapped resource IDs to com.example.R.string.ft_f0..ft_f23.
 * Names preserved.
 */
public abstract class OverlayFeatureCatalog {
    public static final String[] a = {
        "touch_app", "settings", "swipe", "aspect_ratio", "my_location", "monitoring",
        "exit_to_app", "power_settings_new", "speed", "60fps", "videocam", "screenshot_monitor",
        "swipe_up", "battery_charging_full", "network_check", "memory", "notifications_off", "suara_game",
        "mic", "ads_click", "hourglass_bottom", "timer", "south", "device_thermostat"
    };
    public static final int[] b = {
        com.example.R.string.ft_f0, com.example.R.string.ft_f1, com.example.R.string.ft_f2, com.example.R.string.ft_f3, com.example.R.string.ft_f4, com.example.R.string.ft_f5,
        com.example.R.string.ft_f6, com.example.R.string.ft_f7, com.example.R.string.ft_f8, com.example.R.string.ft_f9, com.example.R.string.ft_f10, com.example.R.string.ft_f11,
        com.example.R.string.ft_f12, com.example.R.string.ft_f13, com.example.R.string.ft_f14, com.example.R.string.ft_f15, com.example.R.string.ft_f16, com.example.R.string.ft_f17,
        com.example.R.string.ft_f18, com.example.R.string.ft_f19, com.example.R.string.ft_f20, com.example.R.string.ft_f21, com.example.R.string.ft_f22, com.example.R.string.ft_f23
    };
    public static final iu[] c = new iu[24];

    static {
        for (int i = 0; i < 24; i++) {
            c[i] = new iu(a[i], b[i]);
        }
    }
}
