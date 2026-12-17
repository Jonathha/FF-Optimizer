package com.example.ui.zayon;

import android.content.Context;
import com.example.R;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/fa3.smali */
/* PARTIAL, on purpose: R8 merged Zayon overlay theme helper (h, i, f) with Guava/GMS/Coroutine utilities; only Zayon & repo-referenced members (h, i, f, p) are recovered. */
public abstract class fa3 {
    public static final int[] h = {
        com.example.R.string.st_oc_navy,
        com.example.R.string.st_oc_green,
        com.example.R.string.st_oc_pink,
        com.example.R.string.st_oc_orange,
        com.example.R.string.st_oc_red
    };
    public static final int[][] i = {
        new int[]{com.example.R.color.zy_oc_navy_0, com.example.R.color.zy_oc_navy_1, com.example.R.color.zy_oc_navy_2},
        new int[]{com.example.R.color.zy_oc_green_0, com.example.R.color.zy_oc_graphite_1, com.example.R.color.zy_oc_graphite_2},
        new int[]{com.example.R.color.zy_oc_pink_0, com.example.R.color.zy_oc_graphite_1, com.example.R.color.zy_oc_graphite_2},
        new int[]{com.example.R.color.zy_oc_orange_0, com.example.R.color.zy_oc_graphite_1, com.example.R.color.zy_oc_graphite_2},
        new int[]{com.example.R.color.zy_oc_red_0, com.example.R.color.zy_oc_graphite_1, com.example.R.color.zy_oc_graphite_2}
    };

    public static int f(Context context) {
        int i2 = context.getApplicationContext().getSharedPreferences("zayon_overlay", 0).getInt("overlay_color", 0);
        if (i2 < 0 || i2 >= 5) {
            return 0;
        }
        return i2;
    }

    public static void p(int i2, String str) {
        if (i2 >= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder(str.length() + 29 + String.valueOf(i2).length());
        sb.append(str);
        sb.append(" cannot be negative but was: ");
        sb.append(i2);
        throw new IllegalArgumentException(sb.toString());
    }
}
