package com.example.ui.zayon;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/fd0.smali */
public abstract class fd0 {
    public static final String a = d60.f("0002260cc90b54");

    public static JSONObject a(Context context) {
        gp3 gp3Var = new gp3(context, 9);
        float[] fArrG = g(context);
        JSONObject jSONObject = new JSONObject();
        try {
            boolean z = true;
            jSONObject.put("v", 1);
            TouchSensitivityState jl0VarN0 = gp3Var.n0();
            JSONObject jSONObjectPut = new JSONObject().put("on", jl0VarN0.a).put("accel", jl0VarN0.b).put("zone", jl0VarN0.c);
            float[] fArr = jl0VarN0.d;
            JSONArray jSONArray = new JSONArray();
            int length = fArr.length;
            int i = 0;
            while (i < length) {
                jSONArray.put(fArr[i]);
                i++;
                z = z;
            }
            boolean z2 = z;
            JSONObject jSONObjectPut2 = jSONObjectPut.put("x", jSONArray);
            float[] fArr2 = jl0VarN0.e;
            JSONArray jSONArray2 = new JSONArray();
            for (float f : fArr2) {
                jSONArray2.put(f);
            }
            jSONObject.put("sensi", jSONObjectPut2.put("y", jSONArray2));
            JSONArray jSONArray3 = new JSONArray();
            ArrayList arrayListJ = gp3Var.J();
            int i2 = 0;
            for (int size = arrayListJ.size(); i2 < size; size = size) {
                Object obj = arrayListJ.get(i2);
                i2++;
                OverlayMacroConfig hl0Var = (OverlayMacroConfig) obj;
                JSONArray jSONArray4 = new JSONArray();
                for (int i3 = 0; i3 < 8; i3++) {
                    jSONArray4.put(hl0Var.h[i3 / 2][i3 % 2]);
                }
                float[] fArr3 = fArrG;
                jSONArray3.put(new JSONObject().put("tx", hl0Var.a / fArr3[0]).put("ty", hl0Var.b / fArr3[z2 ? 1 : 0]).put("t", hl0Var.e).put("gx", hl0Var.c / fArr3[0]).put("gy", hl0Var.d / fArr3[z2 ? 1 : 0]).put("size", hl0Var.f).put("mode", hl0Var.g).put("p", jSONArray4));
                fArrG = fArr3;
                arrayListJ = arrayListJ;
            }
            float[] fArr4 = fArrG;
            jSONObject.put("macros", jSONArray3);
            jSONObject.put("macro_opacity", gp3Var.I());
            JSONArray jSONArray5 = new JSONArray();
            for (int i4 = 0; i4 < 3; i4++) {
                OverlayControlConfig fl0VarB = gp3Var.b(i4);
                JSONObject jSONObjectPut3 = new JSONObject().put("on", fl0VarB.b).put("strength", fl0VarB.c).put("size", fl0VarB.d).put("opacity", fl0VarB.e).put("delay", fl0VarB.f);
                float f2 = fl0VarB.g;
                double d = -1.0d;
                JSONObject jSONObjectPut4 = jSONObjectPut3.put("x", f2 < 0.0f ? -1.0d : f2 / fArr4[0]);
                float f3 = fl0VarB.h;
                if (f3 >= 0) {
                    d = f3 / fArr4[z2 ? 1 : 0];
                }
                jSONArray5.put(jSONObjectPut4.put("y", d));
            }
            jSONObject.put("drag", jSONArray5);
            ok okVar = new ok(context);
            JSONObject jSONObjectPut5 = new JSONObject().put("on", okVar.b).put("shape", okVar.c).put("color", okVar.d).put("size10", okVar.e).put("alpha", okVar.f).put("neon", okVar.g).put("rot", okVar.h).put("x", okVar.i).put("y", okVar.j);
            if (okVar.l) {
                jSONObjectPut5.put("custom", okVar.k & 16777215);
            }
            jSONObject.put("cross", jSONObjectPut5);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public static float b(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f3, f));
    }

    public static int c(int i, int i2, int i3) {
        return Math.max(i2, Math.min(i3, i));
    }

    public static String d(String str) {
        String strReplaceAll = str == null ? "" : str.trim().replaceAll("\\s+", " ");
        return strReplaceAll.length() > 24 ? strReplaceAll.substring(0, 24) : strReplaceAll;
    }

    public static ArrayList e(Context context) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(context.getApplicationContext().getSharedPreferences("zayon_map_profiles", 0).getString("list", "[]"));
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                arrayList.add(new ed0(jSONObject.getString("id"), jSONObject.getString("name"), jSONObject.getLong("at"), jSONObject.getJSONObject("data")));
            }
        } catch (JSONException unused) {
        }
        return arrayList;
    }

    public static void f(Context context, ArrayList arrayList) {
        JSONArray jSONArray = new JSONArray();
        try {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ed0 ed0Var = (ed0) obj;
                jSONArray.put(new JSONObject().put("id", ed0Var.a).put("name", ed0Var.c).put("at", ed0Var.b).put("data", ed0Var.d));
            }
        } catch (JSONException unused) {
        }
        context.getApplicationContext().getSharedPreferences("zayon_map_profiles", 0).edit().putString("list", jSONArray.toString()).apply();
    }

    public static float[] g(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
        float fMax = Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels);
        float fMin = Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels);
        float f = displayMetrics.density;
        return new float[]{fMax / f, fMin / f};
    }

    public static String h(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("zayon_map_profiles", 0);
        return sharedPreferences.getString("active", "") + "|" + sharedPreferences.getString("list", "[]");
    }
}
