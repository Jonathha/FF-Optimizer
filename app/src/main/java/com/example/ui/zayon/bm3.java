package com.example.ui.zayon;

import android.content.Context;
import android.os.Bundle;
import android.content.SharedPreferences;
import android.os.SystemClock;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/bm3.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/bm3.smali
 *
 * PARTIAL, on purpose. R8-merged utility class combining Zayon access-session
 * tracking with unrelated Kotlin coroutines / AdMob / ProfileInstaller helpers.
 * Rebuilt member called by Zayon (PrivilegeManager and ProfileFragment):
 *   d(Context, String) -> tracks/returns zayon_access_session start timestamp
 * Unrelated library fields and methods remain omitted. Name preserved.
 */
public abstract class bm3 {
    public static long d(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("zayon_access_session", 0);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str == null) {
            if (sharedPreferences.contains("start") && !sharedPreferences.contains("lost")) {
                sharedPreferences.edit().putLong("lost", jCurrentTimeMillis).apply();
            }
            return 0L;
        }
        long jElapsedRealtime = jCurrentTimeMillis - SystemClock.elapsedRealtime();
        long j = sharedPreferences.getLong("start", 0L);
        long j2 = sharedPreferences.getLong("lost", 0L);
        if (!str.equals(sharedPreferences.getString("path", null)) || ((j2 > 0 && jCurrentTimeMillis - j2 > 30000) || j < jElapsedRealtime - 5000 || j > jCurrentTimeMillis)) {
            sharedPreferences.edit().putString("path", str).putLong("start", jCurrentTimeMillis).remove("lost").apply();
            return jCurrentTimeMillis;
        }
        if (j2 > 0) {
            sharedPreferences.edit().remove("lost").apply();
        }
        return j;
    }

    public static Bundle g(String str, Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(str);
        return bundle2 == null ? new Bundle() : bundle2;
    }
}
