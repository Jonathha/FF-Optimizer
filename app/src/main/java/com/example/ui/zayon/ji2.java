package com.example.ui.zayon;

import android.graphics.Bitmap;
import android.util.ArrayMap;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/ji2.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/ji2.smali
 *
 * PARTIAL, on purpose. R8-merged multi-role class. Rebuilt with the Palette
 * Builder role (h == 5: ji2(Bitmap), f() -> c90) used by u6 case 8, plus
 * ji2(Runnable) (h == 4, MenuHostHelper) and fields h, i, j, k referenced by
 * FragmentManager and i1. Unrelated merged roles and interfaces are omitted. Shared
 * helpers stay by reference (c90, wl0, n21, pg, ArrayMap, xl0, b). Name preserved.
 */
public final class ji2 {
    public final /* synthetic */ int h;
    public Object i;
    public Object j;
    public Object k;

    public ji2(Runnable runnable) {
        this.h = 4;
        this.j = new CopyOnWriteArrayList();
        this.k = new HashMap();
        this.i = runnable;
    }

    public ji2(Bitmap bitmap) {
        this.h = 5;
        ArrayList arrayList = new ArrayList();
        this.j = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.k = arrayList2;
        if (bitmap != null && !bitmap.isRecycled()) {
            arrayList2.add(c90.n);
            this.i = bitmap;
            arrayList.add(PaletteTarget.d);
            arrayList.add(PaletteTarget.e);
            arrayList.add(PaletteTarget.f);
            arrayList.add(PaletteTarget.g);
            arrayList.add(PaletteTarget.h);
            arrayList.add(PaletteTarget.i);
            return;
        }
        b.o("Bitmap is not valid");
        throw null;
    }

    public c90 f() {
        ArrayList arrayList = (ArrayList) this.k;
        Bitmap bitmap = (Bitmap) this.i;
        if (bitmap == null) {
            throw new AssertionError();
        }
        int height = bitmap.getHeight() * bitmap.getWidth();
        double dSqrt = height > 12544 ? Math.sqrt(12544.0d / ((double) height)) : -1.0d;
        Bitmap bitmapCreateScaledBitmap = dSqrt <= 0.0d ? bitmap : Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(((double) bitmap.getWidth()) * dSqrt), (int) Math.ceil(((double) bitmap.getHeight()) * dSqrt), false);
        int width = bitmapCreateScaledBitmap.getWidth();
        int height2 = bitmapCreateScaledBitmap.getHeight();
        int[] iArr = new int[width * height2];
        bitmapCreateScaledBitmap.getPixels(iArr, 0, width, 0, 0, width, height2);
        pg pgVar = new pg(iArr, arrayList.isEmpty() ? null : (PaletteDefaultFilter[]) arrayList.toArray(new PaletteDefaultFilter[arrayList.size()]));
        if (bitmapCreateScaledBitmap != bitmap) {
            bitmapCreateScaledBitmap.recycle();
        }
        ArrayList arrayList2 = (ArrayList) pgVar.k;
        ArrayList arrayList3 = (ArrayList) this.j;
        c90 c90Var = new c90(arrayList2, arrayList3);
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) c90Var.k;
        int size = arrayList3.size();
        for (int i = 0; i < size; i++) {
            PaletteTarget n21Var = (PaletteTarget) arrayList3.get(i);
            float[] fArr = n21Var.c;
            float[] fArr2 = n21Var.a;
            int length = fArr.length;
            float f = 0.0f;
            for (int i2 = 0; i2 < length; i2++) {
                float f2 = fArr[i2];
                if (f2 > 0.0f) {
                    f += f2;
                }
            }
            if (f != 0.0f) {
                int length2 = fArr.length;
                for (int i3 = 0; i3 < length2; i3++) {
                    float f3 = fArr[i3];
                    if (f3 > 0.0f) {
                        fArr[i3] = f3 / f;
                    }
                }
            }
            ArrayMap q9Var = (ArrayMap) c90Var.j;
            List list = (List) c90Var.i;
            int size2 = list.size();
            float f4 = 0.0f;
            PaletteSwatch xl0Var = null;
            for (int i4 = 0; i4 < size2; i4++) {
                PaletteSwatch xl0Var2 = (PaletteSwatch) list.get(i4);
                float[] fArrB = xl0Var2.b();
                float f5 = fArrB[1];
                float[] fArr3 = n21Var.b;
                if (f5 >= fArr2[0] && f5 <= fArr2[2]) {
                    float f6 = fArrB[2];
                    if (f6 >= fArr3[0] && f6 <= fArr3[2] && !sparseBooleanArray.get(xl0Var2.d)) {
                        float[] fArrB2 = xl0Var2.b();
                        PaletteSwatch xl0Var3 = (PaletteSwatch) c90Var.l;
                        int i5 = xl0Var3 != null ? xl0Var3.e : 1;
                        float[] fArr4 = n21Var.c;
                        float f7 = fArr4[0];
                        float fAbs = f7 > 0.0f ? (1.0f - Math.abs(fArrB2[1] - fArr2[1])) * f7 : 0.0f;
                        float f8 = fArr4[1];
                        float fAbs2 = f8 > 0.0f ? (1.0f - Math.abs(fArrB2[2] - fArr3[1])) * f8 : 0.0f;
                        float f9 = fArr4[2];
                        float f10 = fAbs + fAbs2 + (f9 > 0.0f ? (xl0Var2.e / i5) * f9 : 0.0f);
                        if (xl0Var == null || f10 > f4) {
                            xl0Var = xl0Var2;
                            f4 = f10;
                        }
                    }
                }
            }
            if (xl0Var != null) {
                sparseBooleanArray.append(xl0Var.d, true);
            }
            q9Var.put(n21Var, xl0Var);
        }
        sparseBooleanArray.clear();
        return c90Var;
    }
}
