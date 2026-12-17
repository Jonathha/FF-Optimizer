package com.example.ui.zayon;

import com.example.R;

import android.content.Context;
import java.util.ArrayList;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/ed0.smali */
public final class ed0 {
    public final String a;
    public final long b;
    public String c;
    public final JSONObject d;

    public ed0(String str, String str2, long j, JSONObject jSONObject) {
        this.a = str;
        this.c = str2;
        this.b = j;
        this.d = jSONObject;
    }

    public static boolean a(JSONObject jSONObject) {
        return jSONObject != null && jSONObject.optBoolean("on", false);
    }

    public final String b(Context context) {
        ArrayList arrayList = new ArrayList();
        JSONObject jSONObject = this.d;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("macros");
        int i = 0;
        int length = jSONArrayOptJSONArray == null ? 0 : jSONArrayOptJSONArray.length();
        if (length > 0) {
            arrayList.add(length + " Macro");
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("drag");
        if (jSONArrayOptJSONArray2 != null) {
            if (a(jSONArrayOptJSONArray2.optJSONObject(0))) {
                arrayList.add("Drag");
            }
            if (a(jSONArrayOptJSONArray2.optJSONObject(1))) {
                arrayList.add("Stable");
            }
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("sensi");
        if (a(jSONObjectOptJSONObject)) {
            JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject.optJSONArray("x");
            arrayList.add(String.format(Locale.US, "Sensi %.1fx", Double.valueOf(jSONArrayOptJSONArray3 != null ? jSONArrayOptJSONArray3.optDouble(jSONObjectOptJSONObject.optInt("zone", 1), 1.4d) : 1.4d)));
        }
        if (a(jSONObject.optJSONObject("cross"))) {
            arrayList.add("Crosshair");
        }
        if (arrayList.isEmpty()) {
            return context.getString(com.example.R.string.gl_map_all_off);
        }
        StringBuilder sb = new StringBuilder();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str = (String) obj;
            sb.append(sb.length() == 0 ? "" : " · ");
            sb.append(str);
        }
        return sb.toString();
    }
}
