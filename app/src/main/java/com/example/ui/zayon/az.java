package com.example.ui.zayon;

import android.content.Context;
import android.content.SharedPreferences;
import com.zayon.optimize.core.ZyCore;
import org.json.JSONObject;

/*
 * Recovered from ORIGINAIS/Zayon_v1.0.6(14)_src/smali/az.smali (original class name: az), cross-checked
 * against the smali.
 *
 * Preserved Zayon responsibilities:
 *  - Show-touches toggle & revert (Context, 3): a(), f() via ZyCore.ovCmd(12/20) & zayon_show_touches
 *  - Maintenance JSON model (String, boolean, String): b(String)
 */
public final class az {
    public boolean h;
    public Object i;
    public Object j;

    public az(Context context, int i) {
        Context applicationContext = context.getApplicationContext();
        this.i = applicationContext;
        this.j = applicationContext.getSharedPreferences("zayon_show_touches", 0);
    }

    public static az b(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("maintenance");
                if (jSONObjectOptJSONObject == null) {
                    return new az("", false, "");
                }
                return new az(jSONObjectOptJSONObject.optString("message", ""), jSONObjectOptJSONObject.optBoolean("enabled", false), jSONObjectOptJSONObject.optString("eta", ""));
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public synchronized boolean a() {
        try {
            if (this.h) {
                return false;
            }
            PrivilegeManager v1VarE = PrivilegeManager.e((Context) this.i);
            if (v1VarE.n() == null) {
                return false;
            }
            String strOvCmd = ZyCore.ovCmd(12, 0, 0, !((SharedPreferences) this.j).contains("orig") ? 1 : 0, null, null);
            if (strOvCmd.isEmpty()) {
                return false;
            }
            if (!((SharedPreferences) this.j).getBoolean("applied", false)) {
                ((SharedPreferences) this.j).edit().putBoolean("applied", true).commit();
            }
            return v1VarE.l(strOvCmd).b != -1;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void f() {
        if (((SharedPreferences) this.j).getBoolean("applied", false) || ((SharedPreferences) this.j).contains("orig")) {
            PrivilegeManager v1VarE = PrivilegeManager.e((Context) this.i);
            if (v1VarE.n() == null) {
                return;
            }
            if (v1VarE.l(ZyCore.ovCmd(20, 12, 0, 0, ((SharedPreferences) this.j).getString("orig", null), null)).b == -1) {
                return;
            }
            ((SharedPreferences) this.j).edit().remove("orig").remove("applied").commit();
        }
    }

    public az(String str, boolean z, String str2) {
        this.h = z;
        this.i = str;
        this.j = str2;
    }
}
