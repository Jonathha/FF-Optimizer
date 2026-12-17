package com.example.ui.zayon;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.os.Build;
import android.os.Process;
import com.zayon.optimize.core.ZyCore;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.List;
import java.util.function.BooleanSupplier;
import java.util.zip.ZipFile;

/*
 * Graphics profile manager of the floating panel (class name kept: v20).
 * Source: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/v20.smali (JADX output cross-checked with the smali:
 * every string constant and every ZyCore call matches 1:1; m() was compared block by block).
 *
 * Roles identified from the smali (names intentionally not changed, see report):
 *   prefs files: zayon_gfx (per-package config), zayon_gfx_state (applied profile), zayon_gfx_keep
 *   (Vulkan/"nov_" keep state), zayon_gfx_game (per-game command state), zayon_mr_caps (capabilities cache)
 *   c(ctx, pkg, cancel)  apply the profile of a package (mask bits in "zayon_gfx_state")
 *   u(ctx, PrivilegeManager, prefs)    restore what c() applied      t(PrivilegeManager, prefs)  restore the keep state
 *   s(ctx, cancel)       restore everything            w(PrivilegeManager, ctx)    restore all game entries
 *   m(ctx, PrivilegeManager, pkg, t20) apply the keep (FragmentHostCallback) state     n / v         load / save the t20 config of a package
 *   b(ctx)               true while anything is applied (used by OverlayService)
 *   a[] refresh rates, b[] frame limits, c[] color modes; d/e/f/g/h decoded paths and library names
 */public abstract class GfxProfileApplier {
    public static final int[] a = {60, 90, 120, 144};
    public static final int[] b = {30, 60, 90, 120, 0};
    public static final int[] c = {0, 1, 2};
    public static final String d = "/data/local/tmp/".concat(d60.f("2022062ce9650922cd1cc21acd1688e1a2"));
    public static final String e = "/data/local/tmp/".concat(d60.f("2022062ce9650922cd1cc21acd1688e2a3d7"));
    public static final String f = d60.f("3b2d1b31e8530a74f30bc755de11d2fba5ddc1f2b9ed928f5dad68b970a35846686c1667");
    public static final String g = d60.f("362a1d06c076313bfc1cdb1e9101c9");
    public static final String h = d60.f("362a1d04cb7f3d2ca024d615d81ec3bcb9dc");
    public static volatile int i = -1;
    public static final Object j = new Object();

    public static void A(Context context) {
        if (i >= 0) {
            return;
        }
        synchronized (j) {
            try {
                if (i >= 0) {
                    return;
                }
                int iVxReason = ZyCore.vxReason();
                int iZ = (iVxReason == 0 || iVxReason == 1) ? 0 : z(context.getApplicationContext());
                ZyCore.vxHint(iZ);
                i = iZ;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static String B(SharedPreferences sharedPreferences) {
        int i2 = sharedPreferences.getInt("mask", 0);
        String str = "";
        if ((i2 & 2) != 0) {
            str = "" + ZyCore.vxCmd(4, 0, 0, 0, sharedPreferences.getString("o_c", null), null);
        }
        if ((i2 & 1) == 0) {
            return str;
        }
        return str + ZyCore.vxCmd(2, 0, 0, 0, null, null);
    }

    public static boolean C(String str) {
        return str != null && str.matches("[A-Za-z0-9_]+(\\.[A-Za-z0-9_]+)+");
    }

    public static boolean a(ApplicationInfo applicationInfo) {
        boolean zIs64Bit = Process.is64Bit();
        String[] strArr = zIs64Bit ? Build.SUPPORTED_64_BIT_ABIS : Build.SUPPORTED_32_BIT_ABIS;
        if (strArr.length == 0) {
            return false;
        }
        String strO = pj.o(new StringBuilder("lib/"), strArr[0], "/");
        String str = applicationInfo.sourceDir;
        String str2 = h;
        String str3 = g;
        if (str != null) {
            try {
                ZipFile zipFile = new ZipFile(applicationInfo.sourceDir);
                try {
                    if (zipFile.getEntry(strO + str3) != null) {
                        if (zipFile.getEntry(strO + str2) != null) {
                            zipFile.close();
                            return true;
                        }
                    }
                    zipFile.close();
                } catch (Throwable th) {
                    try {
                        zipFile.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException | RuntimeException unused) {
            }
        }
        String str4 = applicationInfo.nativeLibraryDir;
        return str4 != null && str4.endsWith("64") == zIs64Bit && new File(str4, str3).exists() && new File(str4, str2).exists();
    }

    public static boolean b(Context context) {
        return context.getSharedPreferences("zayon_gfx_state", 0).getBoolean("applied", false) || context.getApplicationContext().getSharedPreferences("zayon_gfx_keep", 0).getBoolean("applied", false) || !context.getApplicationContext().getSharedPreferences("zayon_gfx_game", 0).getAll().isEmpty();
    }

    public static synchronized boolean c(Context context, String str, BooleanSupplier booleanSupplier) {
        if (str != null) {
            if (booleanSupplier != null) {
                try {
                    if (booleanSupplier.getAsBoolean()) {
                        return false;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            PrivilegeManager v1VarE = PrivilegeManager.e(context);
            if (v1VarE.n() == null) {
                return false;
            }
            GfxGameConfig t20VarN = n(context, str);
            SharedPreferences sharedPreferences = context.getSharedPreferences("zayon_gfx_state", 0);
            if (sharedPreferences.getBoolean("applied", false) && (sharedPreferences.getInt("mask", 0) & 72) != 0) {
                u(context, v1VarE, sharedPreferences);
                if (sharedPreferences.getBoolean("applied", false)) {
                    return false;
                }
            }
            m(context, v1VarE, str, t20VarN);
            String str2 = null;
            if (sharedPreferences.getBoolean("applied", false)) {
                if (str.equals(sharedPreferences.getString("pkg", null))) {
                    return true;
                }
                u(context, v1VarE, sharedPreferences);
                if (sharedPreferences.getBoolean("applied", false)) {
                    return false;
                }
            }
            if (t20VarN.a()) {
                return true;
            }
            GfxGameConfig t20VarD = t20VarN.d(o(context));
            boolean zC = ll3.c(context);
            boolean zPremiumVerified = ZyCore.premiumVerified();
            int i2 = (t20VarD.a <= 0 || zC) ? 0 : 1;
            if (t20VarD.b != 10) {
                i2 |= 2;
            }
            if (t20VarD.c >= 0) {
                i2 |= 4;
            }
            if (zPremiumVerified && t20VarD.f) {
                i2 |= 16;
            }
            if (t20VarD.g == 1) {
                i2 |= 32;
            }
            if (t20VarD.i) {
                i2 |= 256;
            }
            if (zPremiumVerified && t20VarD.j != 0) {
                i2 |= 512;
            }
            int i3 = i2;
            if (i3 == 0) {
                return true;
            }
            int i4 = i3 & 32;
            if (i4 != 0) {
                iu iuVarL = v1VarE.l("echo @gd; settings get global updatable_driver_production_opt_in_apps; ");
                if (iuVarL.b == -1) {
                    return false;
                }
                str2 = (String) x(iuVarL.a).get("gd");
            }
            StringBuilder sb = new StringBuilder();
            if ((i3 & 1) != 0) {
                sb.append(l(t20VarD.a, sharedPreferences));
            }
            if ((i3 & 4) != 0) {
                sb.append(ZyCore.ovCmd(2, c[t20VarD.c], 0, 1, null, null));
            }
            if (i4 != 0) {
                sb.append(ZyCore.ovCmd(4, 0, 0, 1, str, str2));
            }
            if ((i3 & 256) != 0) {
                sb.append(ZyCore.ovCmd(6, 0, 0, 0, null, null));
            }
            sb.append(ZyCore.gfxPremiumCmd(t20VarD.b, t20VarD.f ? 1 : 0, t20VarD.j));
            if (sb.length() == 0) {
                return true;
            }
            sharedPreferences.edit().putBoolean("applied", true).putString("pkg", str).putInt("mask", i3).commit();
            v1VarE.l(sb.toString());
            return true;
        }
        return false;
    }

    public static String d(String str) {
        return b60.o(new StringBuilder(), d, "_", str);
    }

    public static String e(String str) {
        return b60.o(new StringBuilder(), e, "_", str);
    }

    public static void f(Context context, PrivilegeManager v1Var, String str, GfxGameConfig t20Var) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("zayon_gfx_game", 0);
        boolean z = (t20Var.d == 100 && t20Var.e == 4 && t20Var.h == 0) ? false : true;
        String string = sharedPreferences.getString(str, null);
        if ((z || string != null) && C(str)) {
            iu iuVarL = v1Var.l("if pidof " + str + " >/dev/null; then echo @on; else echo @off; fi");
            String str2 = iuVarL.a;
            int i2 = iuVarL.b;
            if (i2 == -1 || !str2.contains("@off")) {
                if (string == null || i2 == -1 || !str2.contains("@on")) {
                    return;
                }
                h(v1Var, sharedPreferences, str);
                return;
            }
            StringBuilder sb = new StringBuilder();
            if (z) {
                int i3 = t20Var.h;
                if (i3 != 0) {
                    sb.append(ZyCore.ovCmd(5, i3, 0, 0, str, null));
                }
                sb.append(ZyCore.ovCmd(3, b[t20Var.e], t20Var.d, t20Var.h, str, null));
            }
            if (sb.length() == 0) {
                if (string == null || v1Var.l(i(str, true, string).concat(DisplayResolutionApplier.g(d(str), e(str)))).b == -1) {
                    return;
                }
                sharedPreferences.edit().remove(str).commit();
                return;
            }
            String str3 = t20Var.d + "," + t20Var.e + "," + t20Var.h;
            String strI = (string == null || string.equals(str3)) ? "" : i(str, false, string);
            sharedPreferences.edit().putString(str, str3).commit();
            v1Var.l(DisplayResolutionApplier.c(d(str), e(str), str, i(str, true, str3)) + " ; " + strI + ((Object) sb));
        }
    }

    public static boolean g(Context context, String str) {
        if (!C(str)) {
            return false;
        }
        PrivilegeManager v1VarE = PrivilegeManager.e(context);
        if (v1VarE.n() == null) {
            return false;
        }
        iu iuVarL = v1VarE.l("pidof ".concat(str));
        return (iuVarL.b == -1 || iuVarL.a.trim().isEmpty()) ? false : true;
    }

    public static void h(PrivilegeManager v1Var, SharedPreferences sharedPreferences, String str) {
        String string = sharedPreferences.getString(str, null);
        if (string == null) {
            return;
        }
        String strD = d(str);
        String strE = e(str);
        String strI = i(str, true, string);
        StringBuilder sb = new StringBuilder("if ");
        sb.append(DisplayResolutionApplier.d(strD, strE));
        sb.append("; then :; elif pidof ");
        sb.append(str);
        sb.append(" >/dev/null; then ");
        b60.w(sb, DisplayResolutionApplier.c(strD, strE, str, strI), " ; else ", strI, "rm -f ");
        iu iuVarL = v1Var.l(pj.p(sb, strE, " ", strD, "; echo @gone; fi"));
        if (iuVarL.b == -1 || !iuVarL.a.contains("@gone")) {
            return;
        }
        sharedPreferences.edit().remove(str).commit();
    }

    public static String i(String str, boolean z, String str2) {
        boolean z2 = !str2.endsWith(",0") || Build.VERSION.SDK_INT == 33;
        StringBuilder sb = new StringBuilder();
        sb.append(ZyCore.ovCmd(23, 0, 0, 0, str, null));
        sb.append(z2 ? ZyCore.ovCmd(24, z ? 1 : 0, 0, 0, str, null) : "");
        return sb.toString();
    }

    public static String j(String str) {
        try {
            java.lang.Process processExec = Runtime.getRuntime().exec(new String[]{"getprop", str});
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
                try {
                    String line = bufferedReader.readLine();
                    String strTrim = line == null ? "" : line.trim();
                    bufferedReader.close();
                    processExec.destroy();
                    return strTrim;
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                processExec.destroy();
                throw th3;
            }
        } catch (Exception unused) {
            return "";
        }
    }

    public static void k(StringBuilder sb, SharedPreferences sharedPreferences) {
        String string = sharedPreferences.getString("o_user", null);
        sb.append(r(0, sharedPreferences.getString("o_peak", null)));
        sb.append(r(1, sharedPreferences.getString("o_min", null)));
        sb.append(ZyCore.ovCmd(20, 2, (sharedPreferences.contains("o_user") && (string == null || string.isEmpty() || "null".equals(string))) ? 0 : 1, 0, string, null));
    }

    public static String l(int i2, SharedPreferences sharedPreferences) {
        String string;
        boolean zContains = sharedPreferences.contains("o_peak");
        return ZyCore.ovCmd(1, i2, (!zContains || (string = sharedPreferences.getString("o_user", null)) == null || string.isEmpty() || "null".equals(string)) ? 0 : 1, !zContains ? 1 : 0, null, null);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0034  */
    public static void m(Context context, PrivilegeManager v1Var, String str, GfxGameConfig t20Var) {
        boolean z;
        String str2;
        String strVxCmd;
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("zayon_gfx_keep", 0);
        if (t20Var.k && (t20Var.m > 0 || t20Var.n || t20Var.o)) {
            A(context);
            if (!ZyCore.vxState() || y(context, str)) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(t20Var.g);
        sb.append(",");
        if (z) {
            str2 = t20Var.m + "," + t20Var.n + "," + t20Var.o;
        } else {
            str2 = "-";
        }
        sb.append(str2);
        String string = sb.toString();
        if (sharedPreferences.getBoolean("applied", false)) {
            if (str.equals(sharedPreferences.getString("pkg", null)) && string.equals(sharedPreferences.getString("sig", null))) {
                if (!z || (sharedPreferences.getInt("mask", 0) & 2) != 0) {
                    return;
                }
                if (ZyCore.vxCmd(3, t20Var.m, t20Var.n ? 1 : 0, t20Var.o ? 1 : 0, sharedPreferences.getString("o_c", null), null).isEmpty()) {
                    return;
                }
            }
            if (!t(v1Var, sharedPreferences)) {
                return;
            }
        }
        if (t20Var.g == 2 || z) {
            boolean z2 = z;
            String strVxCmd2 = ZyCore.vxCmd(1, 0, 0, 0, str, null);
            if (strVxCmd2.isEmpty()) {
                return;
            }
            iu iuVarL = v1Var.l(ZyCore.vxCmd(0, 0, 0, 0, null, null));
            if (iuVarL.b == -1) {
                return;
            }
            HashMap mapX = x(iuVarL.a);
            if (mapX.containsKey("c")) {
                if (z2) {
                    strVxCmd = ZyCore.vxCmd(3, t20Var.m, t20Var.n ? 1 : 0, t20Var.o ? 1 : 0, (String) mapX.get("c"), null);
                } else {
                    strVxCmd = "";
                }
                int i2 = strVxCmd.isEmpty() ? 0 : 2;
                if (t20Var.g == 2 || i2 != 0) {
                    i2 |= 1;
                }
                int i3 = i2;
                if (i3 == 0) {
                    return;
                }
                sharedPreferences.edit().putBoolean("applied", true).putString("pkg", str).putInt("mask", i3).putString("sig", string).putString("o_c", (String) mapX.get("c")).commit();
                v1Var.l(DisplayResolutionApplier.e(context, d, e, B(sharedPreferences), true) + " ; " + strVxCmd2 + strVxCmd);
            }
        }
    }

    public static GfxGameConfig n(Context context, String str) {
        return GfxGameConfig.c(context.getSharedPreferences("zayon_gfx", 0).getString(str, null));
    }

    public static GfxDeviceCapabilities o(Context context) {
        GfxDeviceCapabilities u20VarQ = q();
        boolean z = false;
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("zayon_mr_caps", 0);
        if (sharedPreferences.getString("sat_key", "").equals(p(context)) && sharedPreferences.getBoolean("sat", false)) {
            z = true;
        }
        u20VarQ.b = z;
        return u20VarQ;
    }

    public static String p(Context context) {
        String str;
        ShellBackend dc1VarN = PrivilegeManager.e(context).n();
        int iA = dc1VarN == null ? 1 : dc1VarN.a();
        if (iA == 1) {
            str = "NONE";
        } else if (iA == 2) {
            str = "ADB";
        } else if (iA == 3) {
            str = "SHIZUKU";
        } else {
            if (iA != 4) {
                throw null;
            }
            str = "ROOT";
        }
        return str + "|" + Build.FINGERPRINT;
    }

    public static GfxDeviceCapabilities q() {
        int i2 = 0;
        GfxDeviceCapabilities u20Var = new GfxDeviceCapabilities();
        int i3 = Build.VERSION.SDK_INT;
        u20Var.a = i3 >= 33;
        String strJ = j("ro.surface_flinger.enable_frame_rate_override");
        u20Var.d = u20Var.a && ("true".equals(strJ) || (strJ.isEmpty() && i3 >= 34));
        try {
            Resources system = Resources.getSystem();
            int identifier = system.getIdentifier("config_availableColorModes", "array", "android");
            if (identifier != 0) {
                i2 = 0;
                for (int i4 : system.getIntArray(identifier)) {
                    try {
                        int i5 = 0;
                        while (true) {
                            int[] iArr = c;
                            if (i5 < 3) {
                                if (i4 == iArr[i5]) {
                                    i2 |= 1 << i5;
                                }
                                i5++;
                            }
                        }
                    } catch (RuntimeException unused) {
                    }
                }
            } else {
                i2 = 0;
            }
        } catch (RuntimeException unused2) {
        }
        u20Var.c = i2 == 7;
        return u20Var;
    }

    public static String r(int i2, String str) {
        return ZyCore.ovCmd(20, i2, 0, 0, str, null);
    }

    public static synchronized void s(Context context, BooleanSupplier booleanSupplier) {
        try {
            if (booleanSupplier.getAsBoolean()) {
                return;
            }
            PrivilegeManager v1VarE = PrivilegeManager.e(context);
            if (v1VarE.n() == null) {
                return;
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences("zayon_gfx_state", 0);
            if (sharedPreferences.getBoolean("applied", false)) {
                u(context, v1VarE, sharedPreferences);
            }
            t(v1VarE, context.getApplicationContext().getSharedPreferences("zayon_gfx_keep", 0));
            w(v1VarE, context);
        } catch (Throwable th) {
            throw th;
        }
    }

    public static boolean t(PrivilegeManager v1Var, SharedPreferences sharedPreferences) {
        if (!sharedPreferences.getBoolean("applied", false)) {
            return true;
        }
        if (v1Var.l(B(sharedPreferences).concat(DisplayResolutionApplier.g(d, e))).b == -1) {
            return false;
        }
        sharedPreferences.edit().remove("applied").remove("pkg").remove("mask").remove("sig").remove("o_a").remove("o_b").remove("o_c").commit();
        return true;
    }

    public static void u(Context context, PrivilegeManager v1Var, SharedPreferences sharedPreferences) {
        int i2 = sharedPreferences.getInt("mask", 0);
        String string = sharedPreferences.getString("pkg", "");
        StringBuilder sb = new StringBuilder();
        if ((i2 & 1) != 0) {
            k(sb, sharedPreferences);
        }
        if ((i2 & 2) != 0) {
            sb.append(ZyCore.ovCmd(21, 0, 0, 0, null, null));
        }
        if ((i2 & 4) != 0) {
            sb.append(r(3, sharedPreferences.getString("o_cm", null)));
        }
        if ((i2 & 8) != 0 && C(string)) {
            SharedPreferences sharedPreferences2 = context.getApplicationContext().getSharedPreferences("zayon_gfx_game", 0);
            if (!sharedPreferences2.contains(string)) {
                SharedPreferences.Editor editorEdit = sharedPreferences2.edit();
                StringBuilder sb2 = new StringBuilder("0,0,");
                sb2.append((i2 & 128) != 0 ? 1 : 0);
                editorEdit.putString(string, sb2.toString()).commit();
            }
            h(v1Var, sharedPreferences2, string);
        }
        if ((i2 & 16) != 0) {
            sb.append(ZyCore.ovCmd(22, 0, 0, 0, null, null));
        }
        if ((i2 & 32) != 0) {
            sb.append(r(4, sharedPreferences.getString("o_gd", null)));
        }
        if ((i2 & 64) != 0) {
            sb.append(ZyCore.vxCmd(2, 0, 0, 0, null, null));
        }
        if ((i2 & 128) != 0 && !context.getApplicationContext().getSharedPreferences("zayon_gfx_game", 0).contains(string)) {
            sb.append(ZyCore.ovCmd(24, 0, 0, 0, string, null));
        }
        if ((i2 & 256) != 0) {
            sb.append(ZyCore.ovCmd(25, 0, 0, 0, null, null));
        }
        if ((i2 & 512) != 0) {
            sb.append(r(5, sharedPreferences.getString("o_wa", null)));
            sb.append(r(6, sharedPreferences.getString("o_ta", null)));
            sb.append(r(7, sharedPreferences.getString("o_ad", null)));
        }
        if (sb.length() <= 0 || v1Var.l(sb.toString()).b != -1) {
            sharedPreferences.edit().clear().commit();
        }
    }

    public static void v(Context context, String str, GfxGameConfig t20Var) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("zayon_gfx", 0).edit();
        if (t20Var.f()) {
            editorEdit.remove(str);
        } else {
            editorEdit.putString(str, t20Var.e());
        }
        editorEdit.apply();
    }

    public static void w(PrivilegeManager v1Var, Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("zayon_gfx_game", 0);
        for (String str : sharedPreferences.getAll().keySet()) {
            if (C(str)) {
                h(v1Var, sharedPreferences, str);
            } else {
                sharedPreferences.edit().remove(str).commit();
            }
        }
    }

    public static HashMap x(String str) {
        HashMap map = new HashMap();
        String strSubstring = null;
        for (String str2 : str.split("\n")) {
            String strTrim = str2.trim();
            if (strTrim.startsWith("@")) {
                strSubstring = strTrim.substring(1);
            } else if (strSubstring != null && !map.containsKey(strSubstring)) {
                map.put(strSubstring, strTrim);
            }
        }
        return map;
    }

    public static boolean y(Context context, String str) {
        long jD;
        if (str != null) {
            try {
                long j2 = context.getApplicationContext().getSharedPreferences("zayon_gfx_keep", 0).getLong("nov_".concat(str), Long.MIN_VALUE);
                if (j2 != Long.MIN_VALUE) {
                    try {
                        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 0);
                        jD = Build.VERSION.SDK_INT >= 28 ? ip.d(packageInfo) : packageInfo.versionCode;
                    } catch (Exception unused) {
                        jD = -1;
                    }
                    if (j2 == jD) {
                        return true;
                    }
                }
            } catch (ClassCastException unused2) {
            }
        }
        return false;
    }

    public static int z(Context context) {
        int i2 = Build.FINGERPRINT.equals(context.getApplicationContext().getSharedPreferences("zayon_gfx_keep", 0).getString("tcf", null)) ? 4 : 0;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager.hasSystemFeature("android.hardware.vulkan.version", 4198400)) {
                i2 |= 2;
            }
            List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(new Intent(f), 1048576);
            if (listQueryIntentActivities.size() != 1) {
                return i2;
            }
            ApplicationInfo applicationInfo = listQueryIntentActivities.get(0).activityInfo.applicationInfo;
            Intent intent = new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER").setPackage(applicationInfo.packageName);
            if ((1 & applicationInfo.flags) == 0 || !packageManager.queryIntentActivities(intent, 0).isEmpty()) {
                return i2;
            }
            int i3 = i2 | 8;
            try {
                return a(applicationInfo) ? i2 | 9 : i3;
            } catch (RuntimeException unused) {
                return i3;
            }
        } catch (RuntimeException unused2) {
            return i2;
        }
    }
}
