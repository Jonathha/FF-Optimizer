package com.example.ui.zayon;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.example.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/c90.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/c90.smali
 *
 * PARTIAL, on purpose. In the original, R8 merged several unrelated roles
 * into c90 (discriminator field "h": notification builder, JSON, work
 * database, ...). Only the role the Home screen uses is rebuilt here: the
 * game library mode (h == 0, SharedPreferences "zayon_library"):
 *   fields   i = SharedPreferences, j = library list ("lib"),
 *            k = b90 listeners, l = hero package ("hero"), static m
 *   members  c(Context), c90(Context), e(boolean), g(l00), h(), j(String)
 * Each member was checked against the Smali (JADX had no divergence).
 * Not rebuilt: the other merged roles, their constructors/methods, the
 * static wl0 field "n" and the interfaces the merged class implements
 * (je, tw4, ps2, o14, fi3), none of which the Home touches.
 * b90 and l00 stay by reference. Names preserved.
 */
public final class c90 {
    public static c90 m;
    public static final PaletteDefaultFilter n = new PaletteDefaultFilter();
    public final /* synthetic */ int h;
    public Object i;
    public Object j;
    public Object k;
    public Object l;


    public c90(List list, ArrayList arrayList) {
        this.h = 1;
        this.i = list;
        this.k = new SparseBooleanArray();
        this.j = new ArrayMap(0);
        int size = list.size();
        int i = Integer.MIN_VALUE;
        PaletteSwatch xl0Var = null;
        for (int i2 = 0; i2 < size; i2++) {
            PaletteSwatch xl0Var2 = (PaletteSwatch) list.get(i2);
            int i3 = xl0Var2.e;
            if (i3 > i) {
                xl0Var = xl0Var2;
                i = i3;
            }
        }
        this.l = xl0Var;
    }

    public c90(Context context) {
        this.h = 0;
        ArrayList arrayList = new ArrayList();
        this.j = arrayList;
        this.k = new ArrayList();
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("zayon_library", 0);
        this.i = sharedPreferences;
        String string = sharedPreferences.getString("lib", "");
        if (!TextUtils.isEmpty(string)) {
            Collections.addAll(arrayList, string.split(","));
        }
        String string2 = sharedPreferences.getString("hero", null);
        this.l = string2;
        if (string2 == null || arrayList.contains(string2)) {
            return;
        }
        this.l = arrayList.isEmpty() ? null : (String) arrayList.get(arrayList.size() - 1);
    }

    public c90(q20 q20Var, int i, String[] strArr, String[] strArr2, boolean z, int i2, float f, boolean[] zArr, j20 j20Var) {
        this.h = 4;
        this.l = q20Var;
        View view = q20Var.h;
        float f2 = q20Var.d;
        LinearLayout linearLayout = (LinearLayout) view.findViewById(i);
        linearLayout.removeAllViews();
        int length = strArr.length;
        this.i = new ZyBox[length];
        this.j = new TextView[length];
        this.k = zArr != null ? zArr : new boolean[length];
        for (int i3 = 0; i3 < length; i3++) {
            ZyBox zyBoxC = ZyBox.c(linearLayout.getContext(), 8.0f, false, 0.0f);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, Math.round(i2 * f2), 1.0f);
            if (i3 > 0) {
                layoutParams.setMarginStart(Math.round(3.0f * f2));
            }
            LinearLayout linearLayout2 = new LinearLayout(linearLayout.getContext());
            linearLayout2.setOrientation(1);
            linearLayout2.setGravity(17);
            ZyTextView zyTextViewK = q20.k(linearLayout.getContext(), strArr[i3], f, z ? R.font.oxanium_bold : R.font.chakra_petch_semibold);
            linearLayout2.addView(zyTextViewK);
            if (strArr2 != null) {
                ZyTextView zyTextViewK2 = q20.k(linearLayout.getContext(), strArr2[i3], 9.0f, R.font.chakra_petch_regular);
                zyTextViewK2.setLetterSpacing(0.06f);
                zyTextViewK2.setTextColor(q20Var.m0);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams2.topMargin = Math.round(f2);
                linearLayout2.addView(zyTextViewK2, layoutParams2);
            }
            zyBoxC.addView(linearLayout2, new ViewGroup.LayoutParams(-1, -1));
            zyBoxC.setOnClickListener(new p20(this, i3, j20Var, 0));
            linearLayout.addView(zyBoxC, layoutParams);
            ((ZyBox[]) this.i)[i3] = zyBoxC;
            ((TextView[]) this.j)[i3] = zyTextViewK;
        }
        i(-1);
    }

    public static synchronized c90 c(Context context) {
        c90 c90Var;
        c90Var = m;
        if (c90Var == null) {
            c90Var = new c90(context);
            m = c90Var;
        }
        return c90Var;
    }

    public void e(boolean z) {
        ArrayList arrayList = new ArrayList((ArrayList) this.k);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((GameLibraryListener) obj).b(z);
        }
    }

    public void g(GameCatalogCache l00Var) {
        ArrayList arrayList = (ArrayList) this.j;
        boolean z = false;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (l00Var.a((String) arrayList.get(size)) == null) {
                arrayList.remove(size);
                z = true;
            }
        }
        String str = (String) this.l;
        if (str != null && !arrayList.contains(str)) {
            this.l = arrayList.isEmpty() ? null : (String) arrayList.get(arrayList.size() - 1);
            z = true;
        }
        if (z) {
            h();
            e(true);
        }
    }

    public void h() {
        ((SharedPreferences) this.i).edit().putString("lib", TextUtils.join(",", (ArrayList) this.j)).putString("hero", (String) this.l).apply();
    }

    public void i(int i) {
        int i2;
        ZyBox[] zyBoxArr = (ZyBox[]) this.i;
        q20 q20Var = (q20) this.l;
        boolean[] zArr = (boolean[]) this.k;
        for (int i3 = 0; i3 < zyBoxArr.length; i3++) {
            boolean z = i3 == i && !zArr[i3];
            zyBoxArr[i3].setBg(z ? q20Var.b0 : 0);
            zyBoxArr[i3].setAlpha(zArr[i3] ? 0.4f : 1.0f);
            TextView textView = ((TextView[]) this.j)[i3];
            if (zArr[i3]) {
                i2 = q20Var.f0;
            } else {
                i2 = z ? q20Var.a0 : q20Var.e0;
            }
            textView.setTextColor(i2);
        }
    }

    public void j(String str) {
        String str2 = (String) this.l;
        ArrayList arrayList = (ArrayList) this.j;
        boolean zContains = arrayList.contains(str);
        if (zContains || arrayList.size() < 10) {
            if (zContains) {
                arrayList.remove(str);
                if (str.equals((String) this.l)) {
                    this.l = arrayList.isEmpty() ? null : (String) arrayList.get(arrayList.size() - 1);
                }
            } else {
                arrayList.add(str);
                this.l = str;
            }
            h();
            e(!TextUtils.equals(str2, (String) this.l));
        }
    }
}
