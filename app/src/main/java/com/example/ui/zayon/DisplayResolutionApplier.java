package com.example.ui.zayon;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import com.zayon.optimize.core.ZyCore;
import com.zayon.optimize.overlay.ResolutionManager$RevertReceiver;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public abstract class DisplayResolutionApplier {
    public static final String a = "/data/local/tmp/".concat(d60.f("2022062ce9651c3fe124d00ede00c2bcb9db"));
    public static final String b = "/data/local/tmp/".concat(d60.f("2022062ce9651c3fe124d00ede00c2bcbada8b"));
    public static final Handler c = new Handler(Looper.getMainLooper());
    public static final ExecutorService d = Executors.newSingleThreadExecutor(new MergedThreadFactory(1));
    public static boolean e;
    public static boolean f;

    public static int[] a(Context context) {
        SharedPreferences sharedPreferencesI = i(context);
        if (sharedPreferencesI.getBoolean("applied", false)) {
            return new int[]{sharedPreferencesI.getInt("applied_w", 0), sharedPreferencesI.getInt("applied_h", 0), sharedPreferencesI.getInt("applied_dpi", 0)};
        }
        return null;
    }

    public static void b(Context context) {
        Context applicationContext = context.getApplicationContext();
        synchronized (DisplayResolutionApplier.class) {
            if (!e) {
                e = true;
                PrivilegeManager.e(applicationContext).b(new cg0(3, applicationContext));
            }
        }
        int[] iArrA = a(applicationContext);
        if (iArrA != null) {
            m(applicationContext, iArrA[0], iArrA[1], iArrA[2]);
        }
        if (f(applicationContext)) {
            if (iArrA == null && f) {
                return;
            }
            if (iArrA == null) {
                f = true;
            }
            d.execute(new e4(applicationContext, 14));
        }
    }

    public static String c(String str, String str2, String str3, String str4) {
        String strN = pj.n("pidof ", str3, " >/dev/null");
        return n(str, str2, new String[]{"echo $$ > ".concat(str2), pj.n("i=0; while [ $i -lt 20 ] && ! ", strN, "; do sleep 3; i=$((i+1)); done"), "while ! " + strN + " && ps -A -o NAME= 2>/dev/null | grep -q '^" + str3 + ":'; do sleep 3; done", "while :; do", "  sleep 3", pj.n("  ", strN, " && continue"), "  sleep 3", pj.n("  ", strN, " || break"), "done", str4, "rm -f " + str2 + " " + str});
    }

    public static String d(String str, String str2) {
        StringBuilder sb = new StringBuilder("[ -f ");
        sb.append(str2);
        sb.append(" ] && p=$(cat ");
        sb.append(str2);
        sb.append(") && case \"$(tr '\\0' ' ' 2>/dev/null < /proc/$p/cmdline)\" in *");
        return pj.o(sb, str, "*) true;; *) false;; esac");
    }

    public static String e(Context context, String str, String str2, String str3, boolean z) {
        String packageName = context.getPackageName();
        String strN = z ? pj.n("  i=0; while [ $i -lt 30 ]; do sleep 2; pidof ", packageName, " >/dev/null || break 2; i=$((i+1)); done") : "  sleep 10";
        return n(str, str2, new String[]{"echo $$ > " + str2, "A=" + context.getApplicationInfo().sourceDir, "while :; do", "  if [ ! -f \"$A\" ]; then", "    P=", pj.n("    for i in 1 2 3; do sleep 3; P=$(pm path ", packageName, " 2>/dev/null | head -n 1 | cut -d: -f2); [ -n \"$P\" ] && break; done"), "    if [ -n \"$P\" ]; then A=$P; else break; fi", "  fi", strN, "done", str3, "rm -f " + str2 + " " + str});
    }

    public static boolean f(Context context) {
        ShellBackend dc1VarN = PrivilegeManager.e(context).n();
        return dc1VarN != null && dc1VarN.a() >= 1;
    }

    public static String g(String str, String str2) {
        StringBuilder sb = new StringBuilder("if ");
        sb.append(d(str, str2));
        sb.append("; then kill $p 2>/dev/null; pkill -P $p 2>/dev/null; fi ; rm -f ");
        sb.append(str2);
        return pj.o(sb, " ", str);
    }

    public static void h(dt0 dt0Var, boolean z, boolean z2) {
        if (dt0Var != null) {
            c.post(() -> dt0Var.e(z, z2));
        }
    }

    public static SharedPreferences i(Context context) {
        return context.getApplicationContext().getSharedPreferences("zayon_resolution", 0);
    }

    public static void j(Context context, dt0 dt0Var) {
        Context applicationContext = context.getApplicationContext();
        if (!f(applicationContext)) {
            h(dt0Var, !i(applicationContext).getBoolean("applied", false), applicationContext.getApplicationContext().getSharedPreferences("zayon_resolution", 0).getBoolean("applied", false));
        } else {
            d.execute(new ik0(dt0Var, 17, applicationContext));
        }
    }

    public static boolean k(Context context) {
        PrivilegeManager v1VarE = PrivilegeManager.e(context);
        StringBuilder sb = new StringBuilder(g(a, b));
        sb.append(" ; ");
        String strOvCmd = ZyCore.ovCmd(28, 0, 0, 0, null, null);
        if (strOvCmd.isEmpty()) {
            strOvCmd = "true";
        }
        sb.append(strOvCmd);
        if (!v1VarE.l(sb.toString()).a()) {
            return false;
        }
        i(context).edit().putBoolean("applied", false).commit();
        NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
        if (notificationManager == null) {
            return true;
        }
        notificationManager.cancel(4301);
        return true;
    }

    public static void l(final int i, final int i2, final int i3, final dt0 dt0Var, Context context, final boolean z) {
        final Context applicationContext = context.getApplicationContext();
        gt0 gt0VarA = gt0.a(applicationContext);
        if (Math.min(i, i2) == gt0VarA.a && Math.max(i, i2) == gt0VarA.b && i3 == gt0VarA.c) {
            j(applicationContext, dt0Var);
        } else if (!f(applicationContext)) {
            h(dt0Var, false, true);
        } else {
            d.execute(new Runnable() { // from class: bt0
                @Override // java.lang.Runnable
                public final void run() {
                    boolean z2;
                    boolean z3;
                    Context context2 = applicationContext;
                    int[] iArrA = DisplayResolutionApplier.a(context2);
                    boolean z4 = z;
                    int i4 = z4 ? 27 : 7;
                    String str = null;
                    if (!z4 && iArrA != null) {
                        str = iArrA[0] + " " + iArrA[1] + " " + iArrA[2];
                    }
                    String str2 = str;
                    int i5 = i;
                    int i6 = i2;
                    int i7 = i3;
                    String strOvCmd = ZyCore.ovCmd(i4, i5, i6, i7, str2, null);
                    boolean zIsEmpty = strOvCmd.isEmpty();
                    dt0 dt0Var2 = dt0Var;
                    if (zIsEmpty) {
                        DisplayResolutionApplier.h(dt0Var2, false, false);
                        return;
                    }
                    context2.getApplicationContext().getSharedPreferences("zayon_resolution", 0).edit().putBoolean("applied", true).putInt("applied_w", i5).putInt("applied_h", i6).putInt("applied_dpi", i7).commit();
                    PrivilegeManager v1VarE = PrivilegeManager.e(context2);
                    String str3 = DisplayResolutionApplier.a;
                    String str4 = DisplayResolutionApplier.b;
                    String strOvCmd2 = ZyCore.ovCmd(28, 0, 0, 0, null, null);
                    if (strOvCmd2.isEmpty()) {
                        strOvCmd2 = "true";
                    }
                    iu iuVarL = v1VarE.l(DisplayResolutionApplier.e(context2, str3, str4, strOvCmd2, false) + " ; " + strOvCmd);
                    if (iuVarL.a()) {
                        z2 = false;
                        z3 = true;
                        DisplayResolutionApplier.m(context2, i5, i6, i7);
                    } else if (iArrA == null) {
                        DisplayResolutionApplier.k(context2);
                        z2 = false;
                        z3 = true;
                    } else {
                        z2 = false;
                        z3 = true;
                        context2.getApplicationContext().getSharedPreferences("zayon_resolution", 0).edit().putBoolean("applied", true).putInt("applied_w", iArrA[0]).putInt("applied_h", iArrA[1]).putInt("applied_dpi", iArrA[2]).commit();
                        String strOvCmd3 = ZyCore.ovCmd(27, iArrA[0], iArrA[1], iArrA[2], null, null);
                        if (!strOvCmd3.isEmpty()) {
                            PrivilegeManager.e(context2).l(strOvCmd3);
                        }
                    }
                    DisplayResolutionApplier.h(dt0Var2, iuVarL.a(), iuVarL.b == -1 ? z3 : z2);
                }
            });
        }
    }

    public static void m(Context context, int i, int i2, int i3) {
        NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
        if (notificationManager == null) {
            return;
        }
        Context contextN = ee2.n(context);
        if (notificationManager.getNotificationChannel("zayon_resolusi") == null) {
            notificationManager.createNotificationChannel(new NotificationChannel("zayon_resolusi", contextN.getString(com.example.R.string.mo_res_notif_channel), 2));
        }
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, new Intent(context, (Class<?>) ResolutionManager$RevertReceiver.class).setAction("com.zayon.optimize.overlay.RES_REVERT"), 201326592);
        try {
            SimpleNotificationBuilder pi0Var = new SimpleNotificationBuilder(context, "zayon_resolusi");
            pi0Var.u.icon = com.example.R.drawable.ic_zayon_mark;
            pi0Var.e = SimpleNotificationBuilder.c(contextN.getString(com.example.R.string.mo_res_notif_title));
            pi0Var.f = SimpleNotificationBuilder.c(i + " × " + i2 + " · " + i3 + " dpi");
            pi0Var.d(2, true);
            pi0Var.v = true;
            pi0Var.a(0, broadcast, contextN.getString(com.example.R.string.mo_res_notif_revert));
            notificationManager.notify(4301, pi0Var.b());
        } catch (RuntimeException unused) {
        }
    }

    public static String n(String str, String str2, String[] strArr) {
        StringBuilder sb = new StringBuilder("printf '%s\\n'");
        for (String str3 : strArr) {
            sb.append(' ');
            sb.append("'" + str3.replace("'", "'\\''") + "'");
        }
        sb.append(" > ");
        sb.append(str);
        StringBuilder sb2 = new StringBuilder("if command -v setsid >/dev/null 2>&1; then (setsid sh ");
        sb2.append(str);
        return g(str, str2) + " ; " + ((Object) sb) + " && " + b60.o(sb2, " </dev/null >/dev/null 2>&1 &); else (nohup sh ", str, " </dev/null >/dev/null 2>&1 &); fi");
    }
}
