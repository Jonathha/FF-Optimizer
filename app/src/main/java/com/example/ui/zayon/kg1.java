package com.example.ui.zayon;

import android.graphics.Bitmap;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/kg1.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/kg1.smali
 *
 * PARTIAL, on purpose. kg1 is a large merged utility class. Only b(Bitmap,
 * float) and j(Bitmap, float, int) used by OrbView and TokenCoinView are
 * rebuilt (checked against the Smali). All unrelated cryptography, EGL, proto
 * and coroutine helpers are omitted. Names preserved.
 */
public abstract /* synthetic */ class kg1 {
    public static void b(Bitmap bitmap, float f2) {
        int i;
        int iMin;
        if (f2 <= 0.0f) {
            return;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i2 = width * height;
        int[] iArr = new int[i2];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        float[] fArr = new float[i2];
        float[] fArr2 = new float[i2];
        float[] fArr3 = new float[i2];
        float[] fArr4 = new float[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = iArr[i3];
            float f3 = (i4 >>> 24) / 255.0f;
            fArr[i3] = f3;
            fArr2[i3] = ((i4 >> 16) & 255) * f3;
            fArr3[i3] = ((i4 >> 8) & 255) * f3;
            fArr4[i3] = (i4 & 255) * f3;
        }
        float[] fArr5 = new float[i2];
        double d2 = f2;
        double d3 = d2 * 12.0d * d2;
        int iFloor = (int) Math.floor(Math.sqrt((d3 / 3.0d) + 1.0d));
        if (iFloor % 2 == 0) {
            iFloor--;
        }
        int i5 = iFloor + 2;
        double d4 = iFloor;
        long jRound = Math.round((((d3 - ((double) ((3 * iFloor) * iFloor))) - (12.0d * d4)) - 9.0d) / ((d4 * (-4.0d)) - 4.0d));
        int[] iArr2 = new int[3];
        int i6 = 0;
        while (i6 < 3) {
            int i7 = iFloor;
            int[] iArr3 = iArr2;
            iArr3[i6] = ((long) i6) < jRound ? i7 : i5;
            i6++;
            iFloor = i7;
            iArr2 = iArr3;
        }
        int[] iArr4 = iArr2;
        int i8 = 0;
        for (int i9 = 3; i8 < i9; i9 = 3) {
            int i10 = (iArr4[i8] - 1) / 2;
            float[][] fArr6 = {fArr, fArr2, fArr3, fArr4};
            int i11 = 0;
            while (i11 < 4) {
                float[] fArr7 = fArr6[i11];
                float f4 = 1.0f / ((i10 * 2) + 1);
                for (int i12 = 0; i12 < height; i12++) {
                    int i13 = i12 * width;
                    float f5 = 0.0f;
                    for (int i14 = 0; i14 <= i10 && i14 < width; i14++) {
                        f5 += fArr7[i13 + i14];
                    }
                    int i15 = 0;
                    while (i15 < width) {
                        fArr5[i13 + i15] = f5 * f4;
                        int i16 = i8;
                        int i17 = i15 + i10 + 1;
                        int i18 = i15 - i10;
                        if (i17 < width) {
                            f5 += fArr7[i13 + i17];
                        }
                        if (i18 >= 0) {
                            f5 -= fArr7[i13 + i18];
                        }
                        i15++;
                        i8 = i16;
                    }
                }
                int i19 = i8;
                int i20 = 0;
                while (i20 < width) {
                    float f6 = 0.0f;
                    for (int i21 = 0; i21 <= i10 && i21 < height; i21++) {
                        f6 += fArr5[(i21 * width) + i20];
                    }
                    int i22 = 0;
                    while (i22 < height) {
                        fArr7[(i22 * width) + i20] = f6 * f4;
                        int i23 = i20;
                        int i24 = i22 + i10 + 1;
                        int i25 = i22 - i10;
                        if (i24 < height) {
                            f6 += fArr5[(i24 * width) + i23];
                        }
                        if (i25 >= 0) {
                            f6 -= fArr5[(i25 * width) + i23];
                        }
                        i22++;
                        i20 = i23;
                    }
                    i20++;
                }
                i11++;
                i8 = i19;
            }
            i8++;
        }
        for (int i26 = 0; i26 < i2; i26++) {
            float f7 = fArr[i26];
            if (f7 <= 5.0E-4f) {
                iArr[i26] = 0;
            } else {
                int iRound = Math.round(f7 * 255.0f);
                if (iRound < 0) {
                    iMin = 0;
                    i = 255;
                } else {
                    i = 255;
                    iMin = Math.min(255, iRound);
                }
                int iRound2 = Math.round(fArr2[i26] / f7);
                int iMin2 = iRound2 < 0 ? 0 : Math.min(i, iRound2);
                int iRound3 = Math.round(fArr3[i26] / f7);
                int iMin3 = iRound3 < 0 ? 0 : Math.min(i, iRound3);
                int iRound4 = Math.round(fArr4[i26] / f7);
                iArr[i26] = (iRound4 < 0 ? 0 : Math.min(i, iRound4)) | (iMin << 24) | (iMin2 << 16) | (iMin3 << 8);
            }
        }
        bitmap.setPixels(iArr, 0, width, 0, 0, width, height);
    }

    public static Bitmap j(Bitmap bitmap, float f2, int i) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i2 = width * height;
        int[] iArr = new int[i2];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        float f3 = (i >>> 24) / 255.0f;
        int i3 = i & 16777215;
        for (int i4 = 0; i4 < i2; i4++) {
            iArr[i4] = (Math.round((iArr[i4] >>> 24) * f3) << 24) | i3;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.setPixels(iArr, 0, width, 0, 0, width, height);
        b(bitmapCreateBitmap, f2);
        return bitmapCreateBitmap;
    }

    public static final du0 a(Throwable th) {
        th.getClass();
        return new du0(th);
    }

    public static void q(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i = 0; i < 10; i++) {
            jArr[i] = jArr2[i] + jArr3[i];
        }
    }

    public static void t(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i = 0; i < 10; i++) {
            jArr[i] = jArr2[i] - jArr3[i];
        }
    }

    public static void v(long[] jArr, long[] jArr2) {
        int length = jArr.length;
        if (length != 19) {
            long[] jArr3 = new long[19];
            System.arraycopy(jArr, 0, jArr3, 0, length);
            jArr = jArr3;
        }
        long j = jArr[8];
        long j2 = jArr[18];
        long j3 = j + (j2 << 4);
        jArr[8] = j3;
        long j4 = j2 + j2 + j3;
        jArr[8] = j4;
        jArr[8] = j4 + j2;
        long j5 = jArr[7];
        long j6 = jArr[17];
        long j7 = j5 + (j6 << 4);
        jArr[7] = j7;
        long j8 = j6 + j6 + j7;
        jArr[7] = j8;
        jArr[7] = j8 + j6;
        long j9 = jArr[6];
        long j10 = jArr[16];
        long j11 = j9 + (j10 << 4);
        jArr[6] = j11;
        long j12 = j10 + j10 + j11;
        jArr[6] = j12;
        jArr[6] = j12 + j10;
        long j13 = jArr[5];
        long j14 = jArr[15];
        long j15 = j13 + (j14 << 4);
        jArr[5] = j15;
        long j16 = j14 + j14 + j15;
        jArr[5] = j16;
        jArr[5] = j16 + j14;
        long j17 = jArr[4];
        long j18 = jArr[14];
        long j19 = j17 + (j18 << 4);
        jArr[4] = j19;
        long j20 = j18 + j18 + j19;
        jArr[4] = j20;
        jArr[4] = j20 + j18;
        long j21 = jArr[3];
        long j22 = jArr[13];
        long j23 = j21 + (j22 << 4);
        jArr[3] = j23;
        long j24 = j22 + j22 + j23;
        jArr[3] = j24;
        jArr[3] = j24 + j22;
        long j25 = jArr[2];
        long j26 = jArr[12];
        long j27 = j25 + (j26 << 4);
        jArr[2] = j27;
        long j28 = j26 + j26 + j27;
        jArr[2] = j28;
        jArr[2] = j28 + j26;
        long j29 = jArr[1];
        long j30 = jArr[11];
        long j31 = j29 + (j30 << 4);
        jArr[1] = j31;
        long j32 = j30 + j30 + j31;
        jArr[1] = j32;
        jArr[1] = j32 + j30;
        long j33 = jArr[0];
        long j34 = jArr[10];
        long j35 = j33 + (j34 << 4);
        jArr[0] = j35;
        long j36 = j34 + j34 + j35;
        jArr[0] = j36;
        jArr[0] = j36 + j34;
        x(jArr);
        System.arraycopy(jArr, 0, jArr2, 0, 10);
    }

    public static void x(long[] jArr) {
        jArr[10] = 0;
        int i = 0;
        while (i < 10) {
            long j = jArr[i];
            long j2 = j / 67108864;
            jArr[i] = j - (j2 << 26);
            int i2 = i + 1;
            long j3 = jArr[i2] + j2;
            jArr[i2] = j3;
            long j4 = j3 / 33554432;
            jArr[i2] = j3 - (j4 << 25);
            i += 2;
            jArr[i] = jArr[i] + j4;
        }
        long j5 = jArr[0];
        long j6 = jArr[10];
        long j7 = j5 + (j6 << 4);
        jArr[0] = j7;
        long j8 = j6 + j6 + j7;
        jArr[0] = j8;
        long j9 = j8 + j6;
        jArr[0] = j9;
        jArr[10] = 0;
        long j10 = j9 / 67108864;
        jArr[0] = j9 - (j10 << 26);
        jArr[1] = jArr[1] + j10;
    }
}
