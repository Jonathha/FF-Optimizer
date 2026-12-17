package com.example.ui.zayon;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.view.View;
import com.example.R;
import java.util.ArrayList;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/hg0.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/hg0.smali
 */
public final class ResolutionPreviewView extends View {
    public static Bitmap B;
    public static String C;
    public static String D;
    public static final ArrayList E = new ArrayList();
    public ValueAnimator A;
    public final Paint h;
    public final Paint i;
    public final Rect j;
    public final Rect k;
    public final RectF l;
    public final String m;
    public final Typeface n;
    public final Typeface o;
    public Bitmap p;
    public ArrayList q;
    public float r;
    public float s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public int x;
    public int y;
    public float z;

    public ResolutionPreviewView(Context context, String str) {
        super(context);
        Typeface typefaceA;
        Typeface typefaceA2;
        this.h = new Paint(3);
        this.i = new Paint(3);
        this.j = new Rect();
        this.k = new Rect();
        this.l = new RectF();
        this.r = 100.0f;
        this.s = 100.0f;
        this.y = 10;
        this.z = 0.5f;
        this.m = str == null ? "" : str;
        try {
            typefaceA = FontResourcesCompat.a(context, com.example.R.font.oxanium_bold);
            if (typefaceA == null) {
                typefaceA = Typeface.DEFAULT_BOLD;
            }
        } catch (RuntimeException unused) {
            typefaceA = Typeface.DEFAULT_BOLD;
        }
        this.n = typefaceA;
        try {
            typefaceA2 = FontResourcesCompat.a(context, com.example.R.font.chakra_petch_bold);
            if (typefaceA2 == null) {
                typefaceA2 = Typeface.DEFAULT_BOLD;
            }
        } catch (RuntimeException unused2) {
            typefaceA2 = Typeface.DEFAULT_BOLD;
        }
        this.o = typefaceA2;
    }

    public static Bitmap a(String str, Typeface typeface, Typeface typeface2) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(640, 480, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(1);
        int iRound = Math.round(249.59999f);
        float f = iRound;
        paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, new int[]{-16049613, -13940104, -1729941}, new float[]{0.0f, 0.55f, 1.0f}, Shader.TileMode.CLAMP));
        canvas.drawRect(0.0f, 0.0f, 640.0f, f, paint);
        paint.setShader(null);
        paint.setColor(-419440982);
        canvas.drawCircle(460.80002f, iRound - 30, 26.0f, paint);
        for (int i2 = 0; i2 < 60; i2++) {
            paint.setColor((((int) Math.round(((b(i2, 3) * 0.6d) + 0.3d) * 255.0d)) << 24) | 16777215);
            float fB = (float) (b(i2, 1) * 640.0d);
            float fB2 = (float) (b(i2, 2) * ((double) iRound) * 0.45d);
            canvas.drawRect(fB, fB2, fB + 1.5f, 1.5f + fB2, paint);
        }
        e(canvas, paint, iRound, iRound - 20, 110.0f, 0.012d, -12955784, 3);
        e(canvas, paint, iRound, iRound - 4, 70.0f, 0.02d, -14272934, 9);
        double d = -10.0d;
        int i3 = 0;
        while (d < 640.0d) {
            double dB = (b(i3, 7) * 46.0d) + 34.0d;
            double dB2 = (b(i3, 8) * 120.0d) + 50.0d;
            double d2 = ((double) iRound) - dB2;
            paint.setColor(i3 % 2 != 0 ? -15590354 : -15326664);
            double d3 = d + dB;
            canvas.drawRect((float) d, (float) d2, (float) (d3 - 3.0d), (float) (d2 + dB2), paint);
            double d4 = d2 + 8.0d;
            while (d4 < iRound - 6) {
                double d5 = 5.0d + d;
                while (d5 < d3 - 8.0d) {
                    int iFloor = (int) Math.floor(d5);
                    int iFloor2 = (int) Math.floor(d4);
                    paint.setColor(b(iFloor, iFloor2) > 0.55d ? b(iFloor + 1, iFloor2) > 0.5d ? -11382 : -6298881 : -14800062);
                    canvas.drawRect((float) d5, (float) d4, (float) (d5 + 3.0d), (float) (d4 + 4.0d), paint);
                    d5 += 7.0d;
                }
                d4 += 9.0d;
            }
            i3++;
            d = d3;
        }
        paint.setShader(new LinearGradient(0.0f, f, 0.0f, 480.0f, -15064528, -14011582, Shader.TileMode.CLAMP));
        canvas.drawRect(0.0f, f, 640.0f, 480.0f, paint);
        paint.setShader(null);
        Path path = new Path();
        path.moveTo(300.8f, f);
        path.lineTo(339.19998f, f);
        path.lineTo(608.0f, 480.0f);
        path.lineTo(32.0f, 480.0f);
        path.close();
        paint.setColor(-13287858);
        canvas.drawPath(path, paint);
        paint.setColor(-858440);
        for (int i5 = 0; i5 < 14; i5++) {
            double d7 = i5;
            float fPow = (float) Math.pow(d7 / 14.0d, 1.8d);
            float fPow2 = (float) Math.pow((d7 + 0.5d) / 14.0d, 1.8d);
            float f2 = 480 - iRound;
            float f3 = (f2 * fPow) + f;
            float f4 = (f2 * fPow2) + f;
            Path path2 = new Path();
            float f5 = ((fPow * 7.0f) + 1.0f) / 2.0f;
            path2.moveTo(320.0f - f5, f3);
            path2.lineTo(f5 + 320.0f, f3);
            float f6 = ((fPow2 * 7.0f) + 1.0f) / 2.0f;
            path2.lineTo(f6 + 320.0f, f4);
            path2.lineTo(320.0f - f6, f4);
            path2.close();
            canvas.drawPath(path2, paint);
        }
        paint.setColor(-8418151);
        float[][] fArr = {new float[]{0.47f, 0.05f}, new float[]{0.53f, 0.95f}};
        for (int i6 = 0; i6 < 2; i6++) {
            float[] fArr2 = fArr[i6];
            for (int i8 = 0; i8 < 18; i8++) {
                float fPow3 = (float) Math.pow(((double) i8) / 18.0d, 1.6d);
                float f7 = fArr2[0];
                float f8 = (((fArr2[1] - f7) * fPow3) + f7) * 640.0f;
                float f9 = ((480 - iRound) * fPow3) + f;
                canvas.drawRect((f8 - 1.0f) - fPow3, f9 - ((34.0f * fPow3) + 4.0f), f8 + 1.0f + fPow3, f9, paint);
            }
        }
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(2.0f);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setColor(-419430401);
        int[][] iArr = {new int[]{0, -1}, new int[]{0, 1}, new int[]{-1, 0}, new int[]{1, 0}};
        for (int i9 = 0; i9 < 4; i9++) {
            int[] iArr2 = iArr[i9];
            int i10 = iArr2[0];
            int i11 = iArr2[1];
            canvas.drawLine((i10 * 6) + 320.0f, (i11 * 6) + 216.0f, (i10 * 16) + 320.0f, 216.0f + (i11 * 16), paint);
        }
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(1493172224);
        canvas.drawRect(0.0f, 410.0f, 640.0f, 480.0f, paint);
        paint.setColor(-1);
        paint.setTypeface(typeface);
        paint.setTextSize(30.0f);
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float f10 = (-(fontMetrics.ascent + fontMetrics.descent)) / 2.0f;
        paint.setTextAlign(Paint.Align.LEFT);
        float f11 = f10 + 445.0f;
        canvas.drawText("HP 200", 22.0f, f11, paint);
        paint.setTextAlign(Paint.Align.RIGHT);
        canvas.drawText("30 / 120", 618.0f, f11, paint);
        paint.setTypeface(typeface2);
        paint.setTextSize(22.0f);
        Paint.FontMetrics fontMetrics2 = paint.getFontMetrics();
        paint.setTextAlign(Paint.Align.CENTER);
        canvas.drawText(str + " 02:41", 320.0f, 74.0f - ((fontMetrics2.ascent + fontMetrics2.descent) / 2.0f), paint);
        return bitmapCreateBitmap;
    }

    public static double b(int i, int i2) {
        int i3 = (i2 * 668265263) + (i * 374761393);
        int i4 = ((i3 >>> 13) ^ i3) * 1274126177;
        return (((long) (i4 ^ (i4 >>> 16))) & 4294967295L) / 4.294967296E9d;
    }

    public static void e(Canvas canvas, Paint paint, int i, float f, float f2, double d, int i2, int i3) {
        Path path = new Path();
        float f3 = i;
        path.moveTo(0.0f, f3);
        for (int i4 = 0; i4 <= 640; i4 += 4) {
            float f4 = i4;
            double d2 = f;
            double d3 = i3;
            double d4 = (((double) i4) * d) + d3;
            double dB = 0.0d;
            double d5 = 1.0d;
            double d6 = 0.5d;
            for (int i6 = 0; i6 < 4; i6++) {
                double d7 = d4 * d5;
                double d8 = d3 * d5;
                int iFloor = (int) Math.floor(d7);
                int iFloor2 = (int) Math.floor(d8);
                double d9 = d7 - ((double) iFloor);
                double d10 = d8 - ((double) iFloor2);
                double d11 = (3.0d - (d9 * 2.0d)) * d9 * d9;
                double d12 = (3.0d - (d10 * 2.0d)) * d10 * d10;
                double dB2 = b(iFloor, iFloor2);
                int i8 = iFloor + 1;
                double dB3 = b(i8, iFloor2);
                int i9 = iFloor2 + 1;
                double dB4 = b(iFloor, i9);
                dB += (((((dB2 - dB3) - dB4) + b(i8, i9)) * d11 * d12) + ((dB4 - dB2) * d12) + ((dB3 - dB2) * d11) + dB2) * d6;
                d5 *= 2.0d;
                d6 *= 0.5d;
            }
            path.lineTo(f4, (float) (d2 - ((dB / 0.9375d) * ((double) f2))));
        }
        path.lineTo(640.0f, f3);
        path.close();
        paint.setColor(i2);
        canvas.drawPath(path, paint);
    }

    public final void c() {
        if (this.w) {
            invalidate();
            return;
        }
        try {
            d();
        } catch (OutOfMemoryError unused) {
            this.w = true;
            this.p = null;
            this.q = null;
            invalidate();
        }
    }

    public final void d() {
        Bitmap bitmapCreateScaledBitmap = this.m.equals(C) ? B : null;
        if (bitmapCreateScaledBitmap == null) {
            return;
        }
        if (!this.t) {
            invalidate();
            return;
        }
        if (this.p == null) {
            this.p = Bitmap.createBitmap(640, 480, Bitmap.Config.ARGB_8888);
        }
        ArrayList arrayList = this.q;
        if (arrayList == null || arrayList.get(0) != bitmapCreateScaledBitmap) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(bitmapCreateScaledBitmap);
            while (bitmapCreateScaledBitmap.getWidth() / 2 >= 8 && bitmapCreateScaledBitmap.getHeight() / 2 >= 8) {
                bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateScaledBitmap, bitmapCreateScaledBitmap.getWidth() / 2, bitmapCreateScaledBitmap.getHeight() / 2, true);
                arrayList2.add(bitmapCreateScaledBitmap);
            }
            this.q = arrayList2;
        }
        float fPow = (float) Math.pow(this.r / 100.0f, 2.2d);
        int iMax = Math.max(8, Math.round(640.0f * fPow));
        int iMax2 = Math.max(8, Math.round(fPow * 480.0f));
        Bitmap bitmap = (Bitmap) this.q.get(0);
        ArrayList arrayList3 = this.q;
        int size = arrayList3.size();
        for (int i = 0; i < size; i++) {
            Bitmap bitmap2 = (Bitmap) arrayList3.get(i);
            if (bitmap2.getWidth() >= iMax && bitmap2.getHeight() >= iMax2) {
                bitmap = bitmap2;
            }
        }
        Bitmap bitmapCreateScaledBitmap2 = (bitmap.getWidth() == iMax && bitmap.getHeight() == iMax2)
                ? bitmap
                : Bitmap.createScaledBitmap(bitmap, iMax, iMax2, true);
        Rect rect = this.j;
        rect.set(0, 0, iMax, iMax2);
        Rect rect2 = this.k;
        rect2.set(0, 0, 640, 480);
        new Canvas(this.p).drawBitmap(bitmapCreateScaledBitmap2, rect, rect2, this.i);
        if (bitmapCreateScaledBitmap2 != bitmap) {
            bitmapCreateScaledBitmap2.recycle();
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.A;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Bitmap bitmap = this.m.equals(C) ? B : null;
        if (bitmap == null) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        float f = (this.u || !this.t || this.p == null) ? 1.0f : this.z;
        float f2 = width;
        float f3 = height;
        float fMax = Math.max(f2 / 640.0f, f3 / 480.0f);
        float f4 = 640.0f * fMax;
        float f5 = (f2 - f4) / 2.0f;
        float f6 = 480.0f * fMax;
        float f7 = (f3 - f6) / 2.0f;
        int iMax = Math.max(0, Math.min(640, Math.round(((f * f2) - f5) / fMax)));
        Paint paint = this.h;
        RectF rectF = this.l;
        Rect rect = this.j;
        if (iMax > 0) {
            rect.set(0, 0, iMax, 480);
            rectF.set(f5, f7, (iMax * fMax) + f5, f7 + f6);
            canvas.drawBitmap(bitmap, rect, rectF, paint);
        }
        if (iMax >= 640 || this.p == null) {
            return;
        }
        rect.set(iMax, 0, 640, 480);
        rectF.set((iMax * fMax) + f5, f7, f5 + f4, f6 + f7);
        canvas.drawBitmap(this.p, rect, rectF, paint);
    }
}
