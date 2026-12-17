package com.example.ui.zayon;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;

/*
 * Reconstructed from:
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/gp3.smali
 *   CODIGO_DESCOMPILADO/java/defpackage/gp3.java (JADX)
 *
 * PARTIAL, on purpose. R8-merged wrapper/prefs store. Selectively rebuilt ONLY
 * the constructors, fields, and methods used by recovered Zayon overlay and
 * existing app callers:
 *   - gp3(Context, 9): "zayon_overlay" SharedPreferences store
 *   - gp3(int, Object): callback/bridge wrapper (FragmentManager case 5; bz0->OverlayPanelController case 8)
 *   - F(), I(), J(), i0(), b(), V(), n0(), l0(), r(), Y(), L(boolean)
 * Third-party Ads/Billing/ExoPlayer/RecyclerView/Protobuf/Conscrypt cases stay omitted.
 * Note: F() upper bound uses Smali 0x8c (140) and b() delay upper bound uses
 * Smali 0x1f4 (500), correcting JADX's misidentified library constants. Name preserved.
 */
public final class gp3 {
    public final /* synthetic */ int h;
    public Object i;

    public /* synthetic */ gp3(int i, Object obj) {
        this.h = i;
        this.i = obj;
    }

    public gp3(Context context, int i) {
        this.h = i;
        if (i == 9) {
            this.i = context.getApplicationContext().getSharedPreferences("zayon_overlay", 0);
        }
    }

    public dy2 F() {
        dy2 dy2Var = new dy2();
        dy2Var.a = 100;
        dy2Var.b = 100;
        dy2Var.c = true;
        SharedPreferences sharedPreferences = (SharedPreferences) this.i;
        dy2Var.a = Math.max(70, Math.min(140, sharedPreferences.getInt("ball_size", 100)));
        dy2Var.b = Math.max(30, Math.min(100, sharedPreferences.getInt("ball_opacity", 100)));
        dy2Var.c = sharedPreferences.getBoolean("menu_haptic", true);
        return dy2Var;
    }

    public int I() {
        return Math.max(0, Math.min(100, ((SharedPreferences) this.i).getInt("macro_opacity", 20)));
    }

    public ArrayList J() {
        ArrayList arrayList = new ArrayList();
        String string = ((SharedPreferences) this.i).getString("macros", "");
        if (!string.isEmpty()) {
            for (String str : string.split(";")) {
                String[] strArrSplit = str.split(",");
                if (strArrSplit.length == 15) {
                    try {
                        OverlayMacroConfig hl0Var = new OverlayMacroConfig();
                        hl0Var.a = Float.parseFloat(strArrSplit[0]);
                        hl0Var.b = Float.parseFloat(strArrSplit[1]);
                        hl0Var.e = "1".equals(strArrSplit[2]);
                        hl0Var.c = Float.parseFloat(strArrSplit[3]);
                        hl0Var.d = Float.parseFloat(strArrSplit[4]);
                        hl0Var.f = Integer.parseInt(strArrSplit[5]);
                        hl0Var.g = Math.max(0, Math.min(3, Integer.parseInt(strArrSplit[6])));
                        for (int i = 0; i < 8; i++) {
                            hl0Var.h[i / 2][i % 2] = Integer.parseInt(strArrSplit[i + 7]);
                        }
                        arrayList.add(hl0Var);
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
        return arrayList;
    }

    public void V(OverlayControlConfig fl0Var) {
        String str = OverlayControlConfig.j[fl0Var.a];
        fl0Var.i = System.currentTimeMillis();
        ((SharedPreferences) this.i).edit()
                .putBoolean(pj.x(str, "on"), fl0Var.b)
                .putInt(pj.x(str, "strength"), fl0Var.c)
                .putInt(pj.x(str, "size"), fl0Var.d)
                .putInt(pj.x(str, "opacity"), fl0Var.e)
                .putInt(pj.x(str, "delay"), fl0Var.f)
                .putFloat(pj.x(str, "x"), fl0Var.g)
                .putFloat(pj.x(str, "y"), fl0Var.h)
                .putLong(pj.x(str, "saved_at"), fl0Var.i)
                .apply();
    }

    public void Y(HeatMonitorConfig gl0Var) {
        ((SharedPreferences) this.i).edit()
                .putBoolean("heat_on", gl0Var.c)
                .putBoolean("heat_ram", gl0Var.d)
                .putInt("heat_warm", gl0Var.a)
                .putInt("heat_hot", gl0Var.b)
                .apply();
    }

    public OverlayControlConfig b(int i) {
        String str = OverlayControlConfig.j[i];
        OverlayControlConfig fl0Var = new OverlayControlConfig(i);
        SharedPreferences sharedPreferences = (SharedPreferences) this.i;
        fl0Var.b = sharedPreferences.getBoolean(str + "on", false);
        fl0Var.c = Math.max(1, Math.min(100, sharedPreferences.getInt(pj.x(str, "strength"), fl0Var.c)));
        fl0Var.d = Math.max(i == 2 ? 10 : 80, Math.min(220, sharedPreferences.getInt(str + "size", 120)));
        fl0Var.e = Math.max(0, Math.min(100, sharedPreferences.getInt(str + "opacity", 40)));
        fl0Var.f = Math.max(0, Math.min(500, sharedPreferences.getInt(pj.x(str, "delay"), fl0Var.f)));
        fl0Var.g = sharedPreferences.getFloat(str + "x", -1.0f);
        fl0Var.h = sharedPreferences.getFloat(str + "y", -1.0f);
        fl0Var.i = sharedPreferences.getLong(str + "saved_at", 0L);
        return fl0Var;
    }

    public void i0(ArrayList arrayList) {
        StringBuilder sb = new StringBuilder();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            OverlayMacroConfig hl0Var = (OverlayMacroConfig) obj;
            if (sb.length() > 0) {
                sb.append(';');
            }
            sb.append(hl0Var.a);
            sb.append(',');
            sb.append(hl0Var.b);
            sb.append(',');
            sb.append(hl0Var.e ? 1 : 0);
            sb.append(',');
            sb.append(hl0Var.c);
            sb.append(',');
            sb.append(hl0Var.d);
            sb.append(',');
            sb.append(hl0Var.f);
            sb.append(',');
            sb.append(hl0Var.g);
            for (int i2 = 0; i2 < 8; i2++) {
                sb.append(',');
                sb.append(hl0Var.h[i2 / 2][i2 % 2]);
            }
        }
        ((SharedPreferences) this.i).edit().putString("macros", sb.toString()).apply();
    }

    public void l0(TouchSensitivityState jl0Var) {
        SharedPreferences.Editor editorPutInt = ((SharedPreferences) this.i).edit()
                .putBoolean("sensi_global", jl0Var.a)
                .putBoolean("sensi_accel", jl0Var.b)
                .putInt("sensi_zone", jl0Var.c);
        for (int i = 0; i < 4; i++) {
            editorPutInt.putFloat(b60.l(i, "sensi_x"), jl0Var.d[i])
                    .putFloat(b60.l(i, "sensi_y"), jl0Var.e[i]);
        }
        editorPutInt.apply();
    }

    public TouchSensitivityState n0() {
        TouchSensitivityState jl0Var = new TouchSensitivityState();
        SharedPreferences sharedPreferences = (SharedPreferences) this.i;
        jl0Var.a = sharedPreferences.getBoolean("sensi_global", false);
        jl0Var.b = sharedPreferences.getBoolean("sensi_accel", false);
        jl0Var.c = Math.max(0, Math.min(3, sharedPreferences.getInt("sensi_zone", 1)));
        for (int i = 0; i < 4; i++) {
            jl0Var.d[i] = sharedPreferences.getFloat("sensi_x" + i, 1.4f);
            jl0Var.e[i] = sharedPreferences.getFloat("sensi_y" + i, 1.4f);
        }
        return jl0Var;
    }

    public HeatMonitorConfig r() {
        HeatMonitorConfig gl0Var = new HeatMonitorConfig();
        SharedPreferences sharedPreferences = (SharedPreferences) this.i;
        gl0Var.c = sharedPreferences.getBoolean("heat_on", false);
        gl0Var.d = sharedPreferences.getBoolean("heat_ram", true);
        int iMax = Math.max(36, Math.min(46, sharedPreferences.getInt("heat_warm", 41)));
        gl0Var.a = iMax;
        int i = iMax + 2;
        if (gl0Var.b < i) {
            gl0Var.b = i;
        }
        gl0Var.b(sharedPreferences.getInt("heat_hot", 45));
        return gl0Var;
    }
}
