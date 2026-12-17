package com.example.ui.zayon;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/b31.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/b31.smali
 */
public final class TexturePreviewView extends View {
    public static boolean A;
    public static Bitmap z;
    public final Paint h;
    public final Paint i;
    public final Rect j;
    public final Rect k;
    public final RectF l;
    public Bitmap m;
    public float n;
    public float o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public float v;
    public ValueAnimator w;
    public final HashMap x;
    public static final float[] y = {1.0f, 3.0f, 6.0f, 10.0f, 16.0f};
    public static final ArrayList B = new ArrayList();

    public TexturePreviewView(Context context) {
        super(context);
        this.h = new Paint(3);
        Paint paint = new Paint();
        this.i = paint;
        this.j = new Rect();
        this.k = new Rect();
        this.l = new RectF();
        float f = y[1];
        this.n = f;
        this.o = f;
        this.v = 0.5f;
        this.x = new HashMap();
        paint.setFilterBitmap(false);
        Runnable onReady = this::e;
        if (z != null) {
            onReady.run();
            return;
        }
        B.add(onReady);
        if (A) {
            return;
        }
        A = true;
        Handler mainHandler = new Handler(Looper.getMainLooper());
        new Thread(() -> {
            Bitmap generated;
            try {
                generated = a();
            } catch (Throwable unused) {
                generated = null;
            }
            final Bitmap bitmapA = generated;
            mainHandler.post(() -> {
                A = false;
                ArrayList pending = new ArrayList(B);
                B.clear();
                if (bitmapA == null) {
                    return;
                }
                z = bitmapA;
                for (int i = 0; i < pending.size(); i++) {
                    ((Runnable) pending.get(i)).run();
                }
            });
        }, "zayon-tex-preview").start();
    }

    public static Bitmap a() {
        double d;
        double d2;
        double d3;
        double d4;
        double d5;
        double d6;
        double d7;
        double d10;
        double d11;
        double d12;
        int[] iArr = new int[281600];
        int iRound = Math.round(176.0f);
        for (int i = 0; i < 440; i++) {
            for (int i2 = 0; i2 < 640; i2++) {
                if (i < iRound) {
                    int i4 = i / 22;
                    int i5 = i2 + ((i4 & 1) != 0 ? 23 : 0);
                    int i6 = i5 / 46;
                    int i7 = i5 - (i6 * 46);
                    int i8 = i - (i4 * 22);
                    if (i7 < 3 || i8 < 3) {
                        d10 = (d(i2, i) * 14.0d) + 40.0d;
                        d11 = d10 + 4.0d;
                        d12 = d10 + 1.0d;
                    } else {
                        double d13 = d(i6, i4);
                        boolean z2 = d(i6 + 7, i4 + 3) > 0.8d;
                        double d14 = i2;
                        double d15 = i;
                        double dH = ((h(d14 * 0.15d, d15 * 0.15d) - 0.5d) * 34.0d) + ((d(i2, i) - 0.5d) * 26.0d);
                        d11 = (d13 * 34.0d) + 112.0d + dH;
                        d12 = (24.0d * d13) + 100.0d + dH;
                        d10 = (d13 * 16.0d) + 90.0d + dH;
                        if (z2) {
                            d11 -= 18.0d;
                            d12 += 8.0d;
                            d10 -= 20.0d;
                        }
                        if (i7 < 6 || i8 < 6) {
                            d11 += 12.0d;
                            d12 += 12.0d;
                            d10 += 12.0d;
                        }
                        if (i7 > 42 || i8 > 19) {
                            d11 -= 16.0d;
                            d12 -= 16.0d;
                            d10 -= 16.0d;
                        }
                        if (c(d14 * 0.05d, d15 * 0.05d) > 0.72d) {
                            d11 -= 22.0d;
                            d12 -= 22.0d;
                            d10 -= 20.0d;
                        }
                    }
                    double dMax = (1.0d - (Math.max(0.0d, Math.min(1.0d, ((double) (i - (iRound - 34))) / 34.0d)) * 0.5d))
                            * (((((double) i) / ((double) iRound)) * 0.18d) + 0.82d);
                    d6 = d12 * dMax;
                    d7 = d10 * dMax;
                    d5 = d11 * dMax;
                } else {
                    double d17 = ((double) ((i - iRound) + 1)) / ((double) (440 - iRound));
                    double d18 = 1.0d / d17;
                    double d19 = ((((double) i2) - 320.0d) * d18 * 0.09d) + 50.0d;
                    double d20 = d18 * 6.0d;
                    if (c(d19 * 0.22d, 0.22d * d20) > 0.5d) {
                        d = 46.0d;
                        double d21 = (d((int) Math.floor(d19 * 6.0d), (int) Math.floor(d20 * 6.0d)) - 0.5d) * 40.0d;
                        d3 = (0.6d * d21) + 62.0d;
                        d4 = 98.0d + d21;
                        d2 = (d21 * 0.4d) + 46.0d;
                    } else {
                        d = 46.0d;
                        double d22 = (d(((int) Math.floor(5.0d * d19)) + 31, (int) Math.floor(5.0d * d20)) - 0.5d) * 34.0d;
                        d3 = 106.0d + d22;
                        d4 = (0.8d * d22) + 81.0d;
                        d2 = (d22 * 0.6d) + 56.0d;
                    }
                    if (d(((int) Math.floor(1.2d * d19)) + 99, (int) Math.floor(1.2d * d20)) > 0.965d) {
                        double d25 = d((int) Math.floor(d19 * 8.0d), (int) Math.floor(d20 * 8.0d)) * 20.0d;
                        d3 = d25 + 128.0d;
                        d4 = d25 + 124.0d;
                        d2 = d25 + 116.0d;
                    }
                    double d26 = (d17 * 0.45d) + 0.55d;
                    double dPow = Math.pow(1.0d - d17, 3.0d) * 0.55d;
                    double d27 = 1.0d - dPow;
                    d5 = (dPow * 34.0d) + (d3 * d26 * d27);
                    d6 = (dPow * 40.0d) + (d4 * d26 * d27);
                    d7 = (dPow * d) + (d2 * d26 * d27);
                }
                iArr[(i * 640) + i2] = (b(d5) << 16) | (-16777216) | (b(d6) << 8) | b(d7);
            }
        }
        return Bitmap.createBitmap(iArr, 640, 440, Bitmap.Config.ARGB_8888);
    }

    public static int b(double d) {
        if (d <= 0.0d) {
            return 0;
        }
        if (d >= 255.0d) {
            return 255;
        }
        return (int) Math.round(d);
    }

    public static double c(double d, double d2) {
        double dH = 0.0d;
        double d3 = 1.0d;
        double d4 = 0.5d;
        for (int i = 0; i < 4; i++) {
            dH += h(d * d3, d2 * d3) * d4;
            d3 *= 2.0d;
            d4 *= 0.5d;
        }
        return dH / 0.9375d;
    }

    public static double d(int i, int i2) {
        int i3 = (i2 * 668265263) + (i * 374761393);
        int i4 = ((i3 >>> 13) ^ i3) * 1274126177;
        return (((long) (i4 ^ (i4 >>> 16))) & 4294967295L) / 4.294967296E9d;
    }

    public static double h(double d, double d2) {
        int iFloor = (int) Math.floor(d);
        int iFloor2 = (int) Math.floor(d2);
        double d3 = d - ((double) iFloor);
        double d4 = d2 - ((double) iFloor2);
        double d5 = (3.0d - (d3 * 2.0d)) * d3 * d3;
        double d6 = (3.0d - (d4 * 2.0d)) * d4 * d4;
        double d7 = d(iFloor, iFloor2);
        int i = iFloor + 1;
        double d8 = d(i, iFloor2);
        int i2 = iFloor2 + 1;
        double d9 = d(iFloor, i2);
        return ((((d7 - d8) - d9) + d(i, i2)) * d5 * d6) + ((d9 - d7) * d6) + ((d8 - d7) * d5) + d7;
    }

    public final void e() {
        if (this.u) {
            invalidate();
            return;
        }
        try {
            f();
        } catch (OutOfMemoryError unused) {
            this.u = true;
            this.m = null;
            this.x.clear();
            invalidate();
        }
    }

    public final void f() {
        float[][] fArr;
        List<Bitmap> list;
        Bitmap bitmapCreateScaledBitmap;
        if (z == null) {
            return;
        }
        if (!this.p) {
            invalidate();
            return;
        }
        if (this.m == null) {
            this.m = Bitmap.createBitmap(640, 440, Bitmap.Config.ARGB_8888);
        }
        Canvas canvas = new Canvas(this.m);
        float f = this.n;
        int iRound = Math.round(176.0f);
        float f2 = 440 - iRound;
        int iRound2 = Math.round(0.22f * f2) + iRound;
        int iRound3 = Math.round(f2 * 0.52f) + iRound;
        if (this.r) {
            float f3 = iRound2;
            float f4 = iRound3;
            fArr = new float[][]{
                new float[]{0.0f, f3, (2.2f * f) + 1.2f},
                new float[]{f3, f4, (1.5f * f) + 0.6f},
                new float[]{f4, 440.0f, f}
            };
        } else {
            fArr = new float[][]{new float[]{0.0f, 440.0f, f}};
        }
        Paint paint = this.q ? this.i : this.h;
        for (float[] fArr2 : fArr) {
            int i7 = (int) fArr2[0];
            int i8 = (int) fArr2[1];
            int i9 = i8 - i7;
            float fMax = Math.max(1.0f, fArr2[2]);
            int iMax = Math.max(1, Math.round(640.0f / fMax));
            int iMax2 = Math.max(1, Math.round(i9 / fMax));
            int i10 = (i7 * 10000) + i8;
            HashMap map = this.x;
            List<Bitmap> list2 = (List<Bitmap>) map.get(Integer.valueOf(i10));
            if (list2 == null) {
                ArrayList<Bitmap> arrayList = new ArrayList<>();
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(z, 0, i7, 640, i9);
                arrayList.add(bitmapCreateBitmap);
                while (bitmapCreateBitmap.getWidth() / 2 >= 1 && bitmapCreateBitmap.getHeight() / 2 >= 1) {
                    bitmapCreateBitmap = Bitmap.createScaledBitmap(bitmapCreateBitmap, bitmapCreateBitmap.getWidth() / 2, bitmapCreateBitmap.getHeight() / 2, true);
                    arrayList.add(bitmapCreateBitmap);
                }
                map.put(Integer.valueOf(i10), arrayList);
                list = arrayList;
            } else {
                list = list2;
            }
            Bitmap bitmap = list.get(0);
            for (Bitmap bitmap2 : list) {
                if (bitmap2.getWidth() >= iMax && bitmap2.getHeight() >= iMax2) {
                    bitmap = bitmap2;
                }
            }
            if (bitmap.getWidth() == iMax && bitmap.getHeight() == iMax2) {
                bitmapCreateScaledBitmap = bitmap;
            } else {
                bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, iMax, iMax2, true);
            }
            Rect rect = this.j;
            rect.set(0, 0, iMax, iMax2);
            Rect rect2 = this.k;
            rect2.set(0, i7, 640, i8);
            canvas.drawBitmap(bitmapCreateScaledBitmap, rect, rect2, paint);
            if (bitmapCreateScaledBitmap != bitmap) {
                bitmapCreateScaledBitmap.recycle();
            }
        }
        invalidate();
    }

    public final void g(boolean z2, int i, boolean z3, boolean z4) {
        boolean FloatTweenCallback = (z2 == this.p && z3 == this.q && z4 == this.r) ? false : true;
        this.p = z2;
        this.q = z3;
        this.r = z4;
        float f = y[Math.max(0, Math.min(4, i))];
        if (!this.t) {
            this.t = true;
            this.o = f;
            this.n = f;
            e();
            return;
        }
        if (f == this.o) {
            if (FloatTweenCallback) {
                e();
                return;
            }
            return;
        }
        this.o = f;
        ValueAnimator valueAnimator = this.w;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        final float f2 = this.n;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.w = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(340L);
        this.w.setInterpolator(new PathInterpolator(0.33f, 1.0f, 0.68f, 1.0f));
        this.w.addUpdateListener(anim -> {
            this.n = (((Float) anim.getAnimatedValue()).floatValue() * (f - f2)) + f2;
            e();
        });
        this.w.start();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.w;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (z == null) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        float f = (this.s || !this.p || this.m == null) ? 1.0f : this.v;
        float f2 = width;
        float f3 = height;
        float fMax = Math.max(f2 / 640.0f, f3 / 440.0f);
        float f4 = 640.0f * fMax;
        float f5 = (f2 - f4) / 2.0f;
        float f6 = 440.0f * fMax;
        float f7 = (f3 - f6) / 2.0f;
        int iMax = Math.max(0, Math.min(640, Math.round(((f * f2) - f5) / fMax)));
        Paint paint = this.h;
        RectF rectF = this.l;
        Rect rect = this.j;
        if (iMax > 0) {
            rect.set(0, 0, iMax, 440);
            rectF.set(f5, f7, (iMax * fMax) + f5, f7 + f6);
            canvas.drawBitmap(z, rect, rectF, paint);
        }
        if (iMax >= 640 || this.m == null) {
            return;
        }
        rect.set(iMax, 0, 640, 440);
        rectF.set((iMax * fMax) + f5, f7, f5 + f4, f6 + f7);
        Bitmap bitmap = this.m;
        if (this.q) {
            paint = this.i;
        }
        canvas.drawBitmap(bitmap, rect, rectF, paint);
    }
}
