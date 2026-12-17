package com.example.ui.zayon;

import android.graphics.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/pg.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/pg.smali
 *
 * PARTIAL, on purpose. R8-merged multi-role class. Only the Palette
 * ColorCutQuantizer role (h == 0, pg(int[], wl0[]), l, m, o, static n)
 * used by ji2.f() and PaletteColorBox is rebuilt, checked against the Smali.
 * Unrelated merged roles and interfaces are omitted. Shared helpers stay
 * by reference (ng, PaletteColorBox, wl0, xl0, rg, b). Name preserved.
 */
public final class pg {
    public static final ng n = new ng(0);
    public final /* synthetic */ int h;
    public final Object i;
    public final Object j;
    public final Object k;
    public final Object l;
    public Object m;

    public pg(int[] iArr, PaletteDefaultFilter[] wl0VarArr) {
        PaletteColorBox ogVar;
        this.h = 0;
        this.m = new float[3];
        this.l = wl0VarArr;
        int[] iArr2 = new int[32768];
        this.j = iArr2;
        for (int i = 0; i < iArr.length; i++) {
            int i2 = iArr[i];
            int iM = m(Color.blue(i2), 8, 5) | (m(Color.red(i2), 8, 5) << 10) | (m(Color.green(i2), 8, 5) << 5);
            iArr[i] = iM;
            iArr2[iM] = iArr2[iM] + 1;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < 32768; i4++) {
            if (iArr2[i4] > 0) {
                int iRgb = Color.rgb(m((i4 >> 10) & 31, 5, 8), m((i4 >> 5) & 31, 5, 8), m(i4 & 31, 5, 8));
                float[] fArr = (float[]) this.m;
                ThreadLocal threadLocal = rg.a;
                rg.a(Color.red(iRgb), Color.green(iRgb), Color.blue(iRgb), fArr);
                if (o(fArr)) {
                    iArr2[i4] = 0;
                }
            }
            if (iArr2[i4] > 0) {
                i3++;
            }
        }
        int[] iArr3 = new int[i3];
        this.i = iArr3;
        int i5 = 0;
        for (int i6 = 0; i6 < 32768; i6++) {
            if (iArr2[i6] > 0) {
                iArr3[i5] = i6;
                i5++;
            }
        }
        if (i3 <= 16) {
            this.k = new ArrayList();
            for (int i7 = 0; i7 < i3; i7++) {
                int i8 = iArr3[i7];
                ((ArrayList) this.k).add(new PaletteSwatch(Color.rgb(m((i8 >> 10) & 31, 5, 8), m((i8 >> 5) & 31, 5, 8), m(i8 & 31, 5, 8)), iArr2[i8]));
            }
            return;
        }
        PriorityQueue<PaletteColorBox> priorityQueue = new PriorityQueue(16, n);
        priorityQueue.offer(new PaletteColorBox(this, 0, ((int[]) this.i).length - 1));
        while (priorityQueue.size() < 16 && (ogVar = (PaletteColorBox) priorityQueue.poll()) != null) {
            int i9 = ogVar.b;
            int iMin = ogVar.a;
            if ((i9 + 1) - iMin <= 1) {
                break;
            }
            pg pgVar = ogVar.j;
            if ((i9 + 1) - iMin <= 1) {
                b.d("Can not split a box with only 1 color");
                throw null;
            }
            int i10 = ogVar.e - ogVar.d;
            int i11 = ogVar.g - ogVar.f;
            int i12 = ogVar.i - ogVar.h;
            int i13 = (i10 < i11 || i10 < i12) ? (i11 < i10 || i11 < i12) ? -1 : -2 : -3;
            int[] iArr4 = (int[]) pgVar.i;
            int[] iArr5 = (int[]) pgVar.j;
            l(i13, iMin, i9, iArr4);
            Arrays.sort(iArr4, iMin, ogVar.b + 1);
            l(i13, iMin, ogVar.b, iArr4);
            int i14 = ogVar.c / 2;
            int i15 = 0;
            int i16 = iMin;
            while (true) {
                int i17 = ogVar.b;
                if (i16 > i17) {
                    break;
                }
                i15 += iArr5[iArr4[i16]];
                if (i15 >= i14) {
                    iMin = Math.min(i17 - 1, i16);
                    break;
                }
                i16++;
            }
            PaletteColorBox ogVar2 = new PaletteColorBox(pgVar, iMin + 1, ogVar.b);
            ogVar.b = iMin;
            ogVar.a();
            priorityQueue.offer(ogVar2);
            priorityQueue.offer(ogVar);
        }
        ArrayList arrayList = new ArrayList(priorityQueue.size());
        for (PaletteColorBox ogVar3 : priorityQueue) {
            pg pgVar2 = ogVar3.j;
            int[] iArr6 = (int[]) pgVar2.i;
            int[] iArr7 = (int[]) pgVar2.j;
            int i18 = 0;
            int i19 = 0;
            int i20 = 0;
            int i21 = 0;
            for (int i22 = ogVar3.a; i22 <= ogVar3.b; i22++) {
                int i23 = iArr6[i22];
                int i24 = iArr7[i23];
                i19 += i24;
                i18 = (((i23 >> 10) & 31) * i24) + i18;
                i20 = (((i23 >> 5) & 31) * i24) + i20;
                i21 += i24 * (i23 & 31);
            }
            float f = i19;
            PaletteSwatch xl0Var = new PaletteSwatch(Color.rgb(m(Math.round(i18 / f), 5, 8), m(Math.round(i20 / f), 5, 8), m(Math.round(i21 / f), 5, 8)), i19);
            if (!o(xl0Var.b())) {
                arrayList.add(xl0Var);
            }
        }
        this.k = arrayList;
    }

    public static void l(int i, int i2, int i3, int[] iArr) {
        if (i == -2) {
            while (i2 <= i3) {
                int i4 = iArr[i2];
                iArr[i2] = (i4 & 31) | (((i4 >> 5) & 31) << 10) | (((i4 >> 10) & 31) << 5);
                i2++;
            }
            return;
        }
        if (i != -1) {
            return;
        }
        while (i2 <= i3) {
            int i5 = iArr[i2];
            iArr[i2] = ((i5 >> 10) & 31) | ((i5 & 31) << 10) | (((i5 >> 5) & 31) << 5);
            i2++;
        }
    }

    public static int m(int i, int i2, int i3) {
        return (i3 > i2 ? i << (i3 - i2) : i >> (i2 - i3)) & ((1 << i3) - 1);
    }

    public boolean o(float[] fArr) {
        PaletteDefaultFilter[] wl0VarArr = (PaletteDefaultFilter[]) this.l;
        if (wl0VarArr != null && wl0VarArr.length > 0) {
            for (PaletteDefaultFilter wl0Var : wl0VarArr) {
                wl0Var.getClass();
                float f = fArr[2];
                if (f >= 0.95f || f <= 0.05f) {
                    return true;
                }
                float f2 = fArr[0];
                if (f2 >= 10.0f && f2 <= 37.0f && fArr[1] <= 0.82f) {
                    return true;
                }
            }
        }
        return false;
    }
}
