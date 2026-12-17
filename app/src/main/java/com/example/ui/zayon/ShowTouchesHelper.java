package com.example.ui.zayon;

import android.content.Context;
import android.content.SharedPreferences;
import com.zayon.optimize.core.ZyCore;

/*
 * Recovered from ORIGINAIS/Zayon_v1.0.6(14)_src/smali/az.smali (original class name: az).
 *
 * "Show touches" helper of the floating panel (OverlayPanelController field "p", now showTouches).
 *
 * az is an R8-merged class: the smali holds several unrelated roles in the same class. Only the slice
 * used by the panel is recovered here, with its fields and methods exactly as in the smali:
 *   - constructor <init>(Context, int) default branch (any value other than 6 or 7; OverlayPanelController passes 3);
 *   - a()  declared-synchronized, reads/writes "orig" and "applied" in the prefs and sends ovCmd(12, ...);
 *   - f()  declared-synchronized, sends ovCmd(20, 12, ..., "orig") and clears "orig" / "applied".
 * Evidence for the role: SharedPreferences file "zayon_show_touches" (keys "orig", "applied", "on") and the
 * panel strings hd_touches_on / hd_touches_fail / hd_touches_off shown by dk0 case 11.
 *
 * Original members: h = closed, i = appContext (Object in the smali, always a Context here),
 * j = prefs (Object in the smali, always a SharedPreferences here),
 * a() = applyShowTouches(), f() = restoreShowTouches().
 * The other roles of az (case 6 / case 7 constructors, b(String), g(tv3), D(Throwable), c(), d(Bundle), ...)
 * are not used by the panel and stay in az.
 */
public final class ShowTouchesHelper {
    /** Set by OverlayPanelController on shutdown (smali field h); makes applyShowTouches() return false. */
    public boolean closed;
    public final Context appContext;
    public final SharedPreferences prefs;

    public ShowTouchesHelper(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.appContext = applicationContext;
        this.prefs = applicationContext.getSharedPreferences("zayon_show_touches", 0);
    }

    /** Original method a(). Returns true when the command was executed. */
    public synchronized boolean applyShowTouches() {
        if (this.closed) {
            return false;
        }
        PrivilegeManager v1Instance = PrivilegeManager.e(this.appContext);
        if (v1Instance.n() == null) {
            return false;
        }
        String command = ZyCore.ovCmd(12, 0, 0, !this.prefs.contains("orig") ? 1 : 0, null, null);
        if (command.isEmpty()) {
            return false;
        }
        if (!this.prefs.getBoolean("applied", false)) {
            this.prefs.edit().putBoolean("applied", true).commit();
        }
        return v1Instance.l(command).b != -1;
    }

    /** Original method f(). Restores the original value saved under "orig". */
    public synchronized void restoreShowTouches() {
        if (this.prefs.getBoolean("applied", false) || this.prefs.contains("orig")) {
            PrivilegeManager v1Instance = PrivilegeManager.e(this.appContext);
            if (v1Instance.n() == null) {
                return;
            }
            if (v1Instance.l(ZyCore.ovCmd(20, 12, 0, 0, this.prefs.getString("orig", null), null)).b == -1) {
                return;
            }
            this.prefs.edit().remove("orig").remove("applied").commit();
        }
    }
}
