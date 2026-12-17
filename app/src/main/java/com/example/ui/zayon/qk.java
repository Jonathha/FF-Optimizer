package com.example.ui.zayon;

import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/qk.smali */
public final class qk {
    public static final int[] g = {-8398593, -1, -16711800, -11870592, -3735747, -7859, -15770, -25539, -53714, -49781, -2080517, -5011201, -11309570, -16718337, -14816842, -16777216};
    public static final float[][] h;
    public static final int i;
    public int e;
    public final Paint a = new Paint(1);
    public final Path b = new Path();
    public final DashPathEffect c = new DashPathEffect(new float[]{4.0f, 3.0f}, 0.0f);
    public final pk[] d = new pk[4];
    public final Paint f = new Paint(3);

    static {
        float[][] fArr = {new float[]{0.0f, 0.0f, 0.0f, 2.0f, 3.0f, 0.0f, 0.0f}, new float[]{1.0f, 0.0f, 9.0f, 2.0f, 0.0f, 0.0f, 0.0f}, new float[]{1.0f, 4.0f, 7.0f, 2.0f, 0.0f, 0.0f, 0.0f}, new float[]{1.0f, 5.0f, 6.0f, 2.0f, 2.0f, 0.0f, 0.0f}, new float[]{1.0f, 4.0f, 7.0f, 2.0f, 0.0f, 0.0f, 1.0f}, new float[]{1.0f, 3.0f, 7.0f, 3.5f, 0.0f, 0.0f, 0.0f}, new float[]{1.0f, 5.0f, 12.0f, 1.5f, 0.0f, 0.0f, 0.0f}, new float[]{1.0f, 0.0f, 5.0f, 2.0f, 0.0f, 0.0f, 0.0f}, new float[]{3.0f, 0.0f, 0.0f, 2.0f, 0.0f, 9.0f, 0.0f}, new float[]{3.0f, 0.0f, 0.0f, 1.5f, 2.0f, 10.0f, 0.0f}, new float[]{3.0f, 0.0f, 0.0f, 1.5f, 0.0f, 11.0f, 1.0f}, new float[]{3.0f, 0.0f, 0.0f, 2.0f, 2.0f, 10.0f, 3.0f}, new float[]{0.0f, 0.0f, 0.0f, 2.0f, 5.0f, 0.0f, 0.0f}, new float[]{0.0f, 0.0f, 0.0f, 2.0f, 4.0f, 0.0f, 1.0f}, new float[]{2.0f, 4.0f, 7.0f, 2.0f, 0.0f, 0.0f, 0.0f}, new float[]{2.0f, 5.0f, 6.0f, 2.0f, 2.0f, 0.0f, 0.0f}, new float[]{4.0f, 0.0f, 0.0f, 2.0f, 2.0f, 10.0f, 0.0f}, new float[]{5.0f, 0.0f, 0.0f, 2.0f, 0.0f, 0.0f, 0.0f}, new float[]{6.0f, 0.0f, 0.0f, 2.0f, 0.0f, 0.0f, 0.0f}, new float[]{7.0f, 0.0f, 0.0f, 2.0f, 2.0f, 8.0f, 0.0f}, new float[]{8.0f, 0.0f, 0.0f, 2.0f, 0.0f, 0.0f, 0.0f}, new float[]{3.0f, 0.0f, 0.0f, 1.2f, 0.0f, 12.0f, 2.0f}, new float[]{9.0f, 0.0f, 0.0f, 2.0f, 2.0f, 8.0f, 0.0f}, new float[]{3.0f, 0.0f, 0.0f, 1.5f, 1.5f, 4.0f, 0.0f}};
        h = fArr;
        i = fArr.length;
    }

    public static Bitmap a(Bitmap bitmap, float f, int[] iArr) {
        Paint paint = new Paint();
        paint.setMaskFilter(new BlurMaskFilter(Math.max(0.5f, ((f / 2.0f) - 0.5f) / 0.57735f), BlurMaskFilter.Blur.NORMAL));
        return bitmap.extractAlpha(paint, iArr);
    }

    public final void b(Canvas canvas, int i2, float f, float f2, float f3, int i3, int i4, float f4) {
        float f5;
        char c;
        float f6;
        float f7;
        char c2;
        pk[] pkVarArr;
        Bitmap bitmapCreateBitmap;
        pk pkVar;
        canvas.save();
        if (f4 != 0.0f) {
            canvas.rotate(f4, f, f2);
        }
        if (i4 > 0) {
            int iRound = Math.round(f3);
            pk[] pkVarArr2 = this.d;
            int length = pkVarArr2.length;
            int i5 = 0;
            while (true) {
                if (i5 >= length) {
                    f5 = 32.0f;
                    c = 0;
                    if (iRound <= 0) {
                        pkVarArr = pkVarArr2;
                        f6 = 100.0f;
                        f7 = 1.0f;
                        pkVar = null;
                        c2 = 1;
                    } else {
                        float f8 = i4 / 100.0f;
                        float f9 = iRound;
                        float f10 = ((0.03f * f8) + 0.02f) * f9;
                        float f11 = ((f8 * 0.15f) + 0.05f) * f9;
                        float f12 = ((f11 * 2.0f) + (0.56f * f9) + 2.0f) * 2.0f;
                        float fMin = Math.min(1.0f, 256.0f / f12);
                        f6 = 100.0f;
                        float f13 = f12 * fMin;
                        f7 = 1.0f;
                        c2 = 1;
                        int iMax = Math.max(2, (int) Math.ceil(f13));
                        pkVarArr = pkVarArr2;
                        bitmapCreateBitmap = null;
                        pkVar = null;
                        try {
                            bitmapCreateBitmap = Bitmap.createBitmap(iMax, iMax, Bitmap.Config.ARGB_8888);
                            Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                            float f14 = f9 / 32.0f;
                            float f15 = iMax / 2.0f;
                            canvas2.translate(f15, f15);
                            canvas2.scale(fMin, fMin);
                            float f16 = f14 * (-16.0f);
                            canvas2.translate(f16, f16);
                            canvas2.scale(f14, f14);
                            d(canvas2, i2, -1);
                            pk pkVar2 = new pk();
                            pkVar2.a = i2;
                            pkVar2.b = iRound;
                            pkVar2.c = i4;
                            pkVar2.d = fMin;
                            pkVar2.e = f15;
                            pkVar2.f = a(bitmapCreateBitmap, f10 * fMin, pkVar2.h);
                            Bitmap bitmapA = a(bitmapCreateBitmap, f11 * fMin, pkVar2.i);
                            pkVar2.g = bitmapA;
                            if (pkVar2.f != null && bitmapA != null) {
                                pkVar = pkVar2;
                            }
                        } catch (OutOfMemoryError | RuntimeException unused) {
                            pkVar = null;
                        } finally {
                            if (bitmapCreateBitmap != null) {
                                bitmapCreateBitmap.recycle();
                            }
                        }
                    }
                    if (pkVar != null) {
                        int i6 = this.e;
                        pkVarArr[i6] = pkVar;
                        this.e = (i6 + 1) % 4;
                        break;
                    }
                    pkVar = null;
                    break;
                }
                f5 = 32.0f;
                pkVar = pkVarArr2[i5];
                c = 0;
                if (pkVar != null && pkVar.a == i2 && pkVar.b == iRound && pkVar.c == i4) {
                    f6 = 100.0f;
                    f7 = 1.0f;
                    c2 = 1;
                    break;
                }
                i5++;
            }
            if (pkVar != null) {
                canvas.save();
                canvas.translate(f, f2);
                float f17 = f7 / pkVar.d;
                canvas.scale(f17, f17);
                float f18 = (i4 / f6) * 0.5f;
                int iB = OverlayTheme.b(i3, 0.3f + f18);
                Paint paint = this.f;
                paint.setColor(iB);
                Bitmap bitmap2 = pkVar.g;
                int[] iArr = pkVar.i;
                float f19 = iArr[c];
                float f20 = pkVar.e;
                canvas.drawBitmap(bitmap2, f19 - f20, iArr[c2] - f20, paint);
                paint.setColor(OverlayTheme.b(i3, f18 + 0.5f));
                Bitmap bitmap3 = pkVar.f;
                int[] iArr2 = pkVar.h;
                float f21 = iArr2[c];
                float f22 = pkVar.e;
                canvas.drawBitmap(bitmap3, f21 - f22, iArr2[c2] - f22, paint);
                canvas.restore();
            }
        } else {
            f5 = 32.0f;
        }
        float f23 = f3 / f5;
        float f24 = 16.0f * f23;
        canvas.translate(f - f24, f2 - f24);
        canvas.scale(f23, f23);
        d(canvas, i2, i3);
        canvas.restore();
    }

    public final void c(Canvas canvas, float... fArr) {
        Path path = this.b;
        path.reset();
        path.moveTo(fArr[0], fArr[1]);
        for (int i2 = 2; i2 < fArr.length; i2 += 2) {
            path.lineTo(fArr[i2], fArr[i2 + 1]);
        }
        path.close();
        canvas.drawPath(path, this.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0114, code lost:
    
        if (r2 == 2) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(Canvas canvas, int i2, int i3) {
        Canvas canvas2;
        Canvas canvas3 = canvas;
        float[] fArr = h[i2];
        int i4 = (int) fArr[0];
        float f = fArr[1];
        float f2 = fArr[2];
        float f3 = fArr[3];
        float f4 = fArr[4];
        float f5 = fArr[5];
        int i5 = (int) fArr[6];
        Paint paint = this.a;
        Path path = this.b;
        switch (i4) {
            case 0:
                if (i5 == 1) {
                    e(i3, 1.5f, Paint.Cap.BUTT);
                } else {
                    paint.setStyle(Paint.Style.FILL);
                    paint.setColor(i3);
                    paint.setPathEffect(null);
                }
                canvas3.drawCircle(16.0f, 16.0f, f4, paint);
                break;
            case 1:
                e(i3, f3, Paint.Cap.SQUARE);
                if (i5 != 1) {
                    float f6 = 16.0f - f;
                    canvas.drawLine(16.0f, f6 - f2, 16.0f, f6, paint);
                }
                float f7 = f + 16.0f;
                float f8 = f7 + f2;
                canvas2 = canvas;
                canvas2.drawLine(16.0f, f7, 16.0f, f8, paint);
                float f9 = 16.0f - f;
                canvas2.drawLine(f9 - f2, 16.0f, f9, 16.0f, paint);
                canvas2.drawLine(f7, 16.0f, f8, 16.0f, paint);
                canvas3 = canvas2;
                break;
            case 2:
                float f10 = f * 0.7f;
                float f11 = (f + f2) * 0.7f;
                e(i3, f3, Paint.Cap.SQUARE);
                float f12 = 16.0f - f11;
                float f13 = 16.0f - f10;
                canvas.drawLine(f12, f12, f13, f13, paint);
                float f14 = f10 + 16.0f;
                float f15 = f11 + 16.0f;
                canvas.drawLine(f14, f14, f15, f15, paint);
                canvas.drawLine(f12, f15, f13, f14, paint);
                canvas.drawLine(f14, f13, f15, f12, paint);
                canvas3 = canvas;
                break;
            case 3:
                e(i3, f3, Paint.Cap.BUTT);
                if (i5 == 3) {
                    paint.setPathEffect(this.c);
                }
                canvas3.drawCircle(16.0f, 16.0f, f5, paint);
                paint.setPathEffect(null);
                int i6 = i5 != 1 ? 2 : 2;
                float f16 = i5 == i6 ? f5 + 3.0f : f5;
                e(i3, 1.5f, Paint.Cap.SQUARE);
                float f17 = 16.0f - f16;
                float f18 = (16.0f - f5) + 4.0f;
                canvas.drawLine(16.0f, f17, 16.0f, f18, paint);
                float f19 = (f5 + 16.0f) - 4.0f;
                float f20 = f16 + 16.0f;
                canvas.drawLine(16.0f, f19, 16.0f, f20, paint);
                canvas.drawLine(f17, 16.0f, f18, 16.0f, paint);
                canvas.drawLine(f19, 16.0f, f20, 16.0f, paint);
                canvas3 = canvas;
                break;
            case 4:
                path.reset();
                float f21 = 16.0f - f5;
                float f22 = f21 + 3.0f;
                path.moveTo(f22, f21);
                path.lineTo(f21, f21);
                float f23 = f5 + 16.0f;
                path.lineTo(f21, f23);
                path.lineTo(f22, f23);
                float f24 = f23 - 3.0f;
                path.moveTo(f24, f21);
                path.lineTo(f23, f21);
                path.lineTo(f23, f23);
                path.lineTo(f24, f23);
                e(i3, f3, Paint.Cap.BUTT);
                canvas3.drawPath(path, paint);
                break;
            case 5:
                path.reset();
                path.moveTo(9.0f, 22.0f);
                path.lineTo(16.0f, 16.0f);
                path.lineTo(23.0f, 22.0f);
                e(i3, f3, Paint.Cap.BUTT);
                canvas3.drawPath(path, paint);
                break;
            case 6:
                path.reset();
                path.moveTo(16.0f, 9.0f);
                path.lineTo(23.0f, 22.0f);
                path.lineTo(9.0f, 22.0f);
                path.close();
                e(i3, f3, Paint.Cap.BUTT);
                canvas3.drawPath(path, paint);
                break;
            case 7:
                e(i3, f3, Paint.Cap.BUTT);
                float f25 = 16.0f - f5;
                float f26 = f5 + 16.0f;
                canvas2 = canvas;
                canvas2.drawRect(f25, f25, f26, f26, paint);
                canvas3 = canvas2;
                break;
            case 8:
                canvas3.save();
                canvas3.translate(7.0f, 7.0f);
                canvas3.scale(0.18f, 0.18f);
                paint.setStyle(Paint.Style.FILL);
                paint.setColor(i3);
                paint.setPathEffect(null);
                c(canvas3, 34.0f, 22.0f, 84.0f, 22.0f, 76.0f, 34.0f, 26.0f, 34.0f);
                c(canvas3, 62.0f, 40.0f, 74.0f, 40.0f, 44.0f, 62.0f, 32.0f, 62.0f);
                c(canvas3, 14.0f, 68.0f, 64.0f, 68.0f, 56.0f, 80.0f, 6.0f, 80.0f);
                canvas3.restore();
                break;
            case 9:
                path.reset();
                float f27 = 16.0f - f5;
                path.moveTo(16.0f, f27);
                float f28 = f5 + 16.0f;
                path.lineTo(f28, 16.0f);
                path.lineTo(16.0f, f28);
                path.lineTo(f27, 16.0f);
                path.close();
                e(i3, f3, Paint.Cap.BUTT);
                canvas3.drawPath(path, paint);
                break;
        }
        if (f4 <= 0.0f || i4 == 0) {
            return;
        }
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(i3);
        paint.setPathEffect(null);
        canvas3.drawCircle(16.0f, 16.0f, f4, paint);
    }

    public final void e(int i2, float f, Paint.Cap cap) {
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.a;
        paint.setStyle(style);
        paint.setColor(i2);
        paint.setStrokeWidth(f);
        paint.setStrokeCap(cap);
        paint.setStrokeJoin(Paint.Join.MITER);
        paint.setPathEffect(null);
    }
}
