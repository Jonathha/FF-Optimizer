package com.example.ui.zayon;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.PowerManager;
import com.zayon.optimize.core.ZyCore;

/*
 * Recovered from ORIGINAIS/Zayon_v1.0.6(14)_src/smali/ll3.smali (original class name: ll3), cross-checked
 * against the smali.
 *
 * Battery saver ("hemat baterai"): ll3(Context), c(Context), a(), d() via ZyCore.ovCmd(10/11/26),
 * uv0.a/q("hemat"), PowerManager.isPowerSaveMode(), and "zayon_hemat_baterai" SharedPreferences
 * (used by GfxProfileApplier.c/ll3.c, rc, q20).
 */
public final class ll3 {
    public boolean a;
    public boolean b;
    public Object c;
    public Object d;

    public ll3(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.c = applicationContext;
        this.d = applicationContext.getSharedPreferences("zayon_hemat_baterai", 0);
    }

    public static boolean c(Context context) {
        return context.getSharedPreferences("zayon_hemat_baterai", 0).getBoolean("on", false);
    }

    public synchronized boolean a() {
        try {
            if (this.a) {
                return false;
            }
            PrivilegeManager v1VarE = PrivilegeManager.e((Context) this.c);
            if (v1VarE.n() == null) {
                return false;
            }
            String strOvCmd = ZyCore.ovCmd(10, 0, 0, 0, null, null);
            if (strOvCmd.isEmpty()) {
                return false;
            }
            if (!((SharedPreferences) this.d).getBoolean("applied", false)) {
                SharedPreferences.Editor editorPutBoolean = ((SharedPreferences) this.d).edit().putBoolean("applied", true);
                PowerManager powerManager = (PowerManager) ((Context) this.c).getSystemService("power");
                editorPutBoolean.putBoolean("saver_by_us", !(powerManager != null && powerManager.isPowerSaveMode())).commit();
            }
            if (!uv0.a((Context) this.c, "hemat")) {
                return false;
            }
            StringBuilder sb = new StringBuilder("true");
            if (((SharedPreferences) this.d).getBoolean("saver_by_us", false)) {
                sb.append("; ");
                sb.append(strOvCmd);
            }
            if (!this.b) {
                String strOvCmd2 = ZyCore.ovCmd(11, 0, 0, 0, null, null);
                if (!strOvCmd2.isEmpty()) {
                    sb.append("; ");
                    sb.append(strOvCmd2);
                }
            }
            if (v1VarE.l(sb.toString()).b == -1) {
                return false;
            }
            this.b = true;
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void d() {
        uv0.q((Context) this.c, "hemat");
        if (((SharedPreferences) this.d).getBoolean("applied", false)) {
            PrivilegeManager v1VarE = PrivilegeManager.e((Context) this.c);
            if (v1VarE.n() == null) {
                return;
            }
            if (((SharedPreferences) this.d).getBoolean("saver_by_us", false) && v1VarE.l(ZyCore.ovCmd(26, 0, 0, 0, null, null)).b == -1) {
                return;
            }
            ((SharedPreferences) this.d).edit().remove("applied").remove("saver_by_us").commit();
        }
    }
}
