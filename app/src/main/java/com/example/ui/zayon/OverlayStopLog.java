package com.example.ui.zayon;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.zayon.optimize.overlay.OverlayService;
import java.util.Iterator;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class OverlayStopLog {
    public static synchronized void g(OverlayService overlayService, String str) {
        String string;
        SharedPreferences sharedPreferences = overlayService.getApplicationContext().getSharedPreferences("zayon_stop_log", 0);
        long j2 = sharedPreferences.getLong("live_at", 0L);
        if (j2 != 0 || "no_overlay_perm".equals(str) || "no_permit".equals(str)) {
            int iMax = j2 != 0 ? (int) Math.max(0L, (System.currentTimeMillis() - j2) / 60000) : 0;
            if (j2 == 0) {
                String strA = PrivilegeManager.e(overlayService).a();
                string = strA == null ? "none" : strA.toLowerCase(Locale.ROOT);
            } else {
                string = sharedPreferences.getString("path", "none");
            }
            h(sharedPreferences, str, iMax, string, sharedPreferences.getLong("hidden", 0L));
        }
    }

    public static void h(SharedPreferences sharedPreferences, String str, int i2, String str2, long j2) {
        int i3;
        JSONArray jSONArray = new JSONArray();
        try {
            JSONObject jSONObjectPut = new JSONObject().put("r", str).put("m", i2).put("s", str2);
            if (j2 <= 0) {
                i3 = 0;
            } else if (j2 < 5000) {
                i3 = 1;
            } else if (j2 < 60000) {
                i3 = 2;
            } else {
                i3 = j2 < 300000 ? 3 : 4;
            }
            JSONObject jSONObjectPut2 = jSONObjectPut.put("h", i3);
            JSONArray jSONArray2 = new JSONArray(sharedPreferences.getString("queue", "[]"));
            for (int iMax = Math.max(0, jSONArray2.length() - 19); iMax < jSONArray2.length(); iMax++) {
                jSONArray.put(jSONArray2.get(iMax));
            }
            jSONArray.put(jSONObjectPut2);
            sharedPreferences.edit().putString("queue", jSONArray.toString()).remove("live_at").remove("hidden").commit();
        } catch (JSONException unused) {
        }
    }

    public static void k(Context context, SharedPreferences sharedPreferences, long j2) {
        ActivityManager activityManager;
        ApplicationExitInfo applicationExitInfo = null;
        if (Build.VERSION.SDK_INT >= 30 && (activityManager = (ActivityManager) context.getSystemService("activity")) != null) {
            try {
                Iterator<ApplicationExitInfo> it = activityManager.getHistoricalProcessExitReasons(null, 0, 8).iterator();
                while (it.hasNext()) {
                    ApplicationExitInfo applicationExitInfoE = it.next();
                    if (applicationExitInfoE.getTimestamp() >= j2) {
                        applicationExitInfo = applicationExitInfoE;
                    }
                }
            } catch (RuntimeException unused) {
            }
        }
        long timestamp = applicationExitInfo != null ? applicationExitInfo.getTimestamp() : System.currentTimeMillis();
        String str = "p_unknown";
        if (applicationExitInfo != null) {
            switch (applicationExitInfo.getReason()) {
                case 1: str = "p_exit_self"; break;
                case 2: str = "p_signaled"; break;
                case 3: str = "p_low_memory"; break;
                case 4: str = "p_crash"; break;
                case 5: str = "p_crash_native"; break;
                case 6: str = "p_anr"; break;
                case 7: str = "p_init"; break;
                case 8: str = "p_permission"; break;
                case 9: str = "p_excessive"; break;
                case 10: str = "p_user_requested"; break;
                case 11: str = "p_user_stopped"; break;
                case 12: str = "p_dependency"; break;
            }
        }
        String string = sharedPreferences.getString("path", "none");
        long j3 = sharedPreferences.getLong("hidden", 0L);
        h(sharedPreferences, str, (int) Math.max(0L, (timestamp - j2) / 60000), string, j3);
    }
}
