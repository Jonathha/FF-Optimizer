package com.example.ui.zayon;

import android.content.Context;
import android.content.SharedPreferences;
import com.zayon.optimize.core.ZyCore;
import java.util.HashSet;

public abstract class uv0 {
    public static synchronized boolean a(Context context, String str) {
        try {
            PrivilegeManager v1VarE = PrivilegeManager.e(context);
            if (v1VarE.n() == null) {
                return false;
            }
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("zayon_scan_guard", 0);
            String strOvCmd = ZyCore.ovCmd(9, 0, 0, !sharedPreferences.contains("prev_wifi") ? 1 : 0, null, null);
            if (strOvCmd.isEmpty()) {
                return false;
            }
            if (!sharedPreferences.getBoolean("saved", false)) {
                sharedPreferences.edit().putBoolean("saved", true).commit();
            }
            HashSet<String> hashSet = new HashSet<>(sharedPreferences.getStringSet("holders", new HashSet<>()));
            hashSet.add(str);
            sharedPreferences.edit().putStringSet("holders", hashSet).commit();
            return v1VarE.l(strOvCmd).b != -1;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized void q(Context context, String str) {
        try {
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("zayon_scan_guard", 0);
            HashSet<String> hashSet = new HashSet<>(sharedPreferences.getStringSet("holders", new HashSet<>()));
            if (hashSet.remove(str)) {
                sharedPreferences.edit().putStringSet("holders", hashSet).commit();
            }
            if (hashSet.isEmpty() && sharedPreferences.getBoolean("saved", false)) {
                PrivilegeManager v1VarE = PrivilegeManager.e(context);
                if (v1VarE.n() == null) {
                    return;
                }
                if (v1VarE.l(ZyCore.ovCmd(20, 10, 0, 0, sharedPreferences.getString("prev_wifi", null), null) + ZyCore.ovCmd(20, 11, 0, 0, sharedPreferences.getString("prev_ble", null), null)).b == -1) {
                    return;
                }
                sharedPreferences.edit().remove("saved").remove("prev_wifi").remove("prev_ble").commit();
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
