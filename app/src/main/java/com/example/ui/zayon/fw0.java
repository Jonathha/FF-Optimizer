package com.example.ui.zayon;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.SystemClock;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/fw0.smali */
public final class fw0 extends View {
    public static final PathInterpolator B = AnimInterpolators.c;
    public static final PathInterpolator C = AnimInterpolators.d;
    public static final PathInterpolator D = AnimInterpolators.a;
    public static final PathInterpolator E = new PathInterpolator(0.0f, 0.0f, 0.58f, 1.0f);
    public static final float F = (float) Math.tan(Math.toRadians(-34.0d));
    public static final float G = (float) Math.tan(Math.toRadians(-28.0d));
    public static final float[][] H = {new float[]{34.0f, 22.0f, 84.0f, 22.0f, 76.0f, 34.0f, 26.0f, 34.0f}, new float[]{62.0f, 40.0f, 74.0f, 40.0f, 44.0f, 62.0f, 32.0f, 62.0f}, new float[]{14.0f, 68.0f, 64.0f, 68.0f, 56.0f, 80.0f, 6.0f, 80.0f}, new float[]{70.0f, 68.0f, 82.0f, 68.0f, 74.0f, 80.0f, 62.0f, 80.0f}, new float[]{88.0f, 22.0f, 94.0f, 22.0f, 86.0f, 34.0f, 80.0f, 34.0f}};
    public static final long[] I = {0, 40, 80, 140, 170};
    public static final float[][] J = {new float[]{-23.0f, 70.0f, 10.0f, 40.0f}, new float[]{-4.0f, 46.0f, 8.0f, 0.0f}, new float[]{13.0f, 70.0f, 10.0f, 80.0f}};
    public final RectF A;
    public final OverlayTheme h;
    public final float i;
    public final float j;
    public final float k;
    public final int l;
    public final boolean m;
    public final Bitmap n;
    public final OverlayDnsFailureCallback o;
    public final long p;
    public boolean q;
    public final Paint r;
    public final Paint s;
    public final Paint t;
    public final Path[] u;
    public final float[][] v;
    public final Path w;
    public final Path x;
    public final LinearGradient[] y;
    public final LinearGradient z;

    public fw0(OverlayTheme ck0Var, float f, float f2, boolean z, Bitmap bitmap, OverlayDnsFailureCallback ek0Var) {
        super(ck0Var.a);
        this.r = new Paint(1);
        Paint paint = new Paint(1);
        this.s = paint;
        this.t = new Paint(3);
        this.u = new Path[5];
        this.v = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 5, 2);
        this.w = new Path();
        this.x = new Path();
        this.y = new LinearGradient[3];
        this.A = new RectF();
        this.h = ck0Var;
        this.i = f;
        this.j = f2;
        this.k = ck0Var.e;
        this.l = f > ((float) ck0Var.f) / 2.0f ? -1 : 1;
        this.m = z;
        this.n = bitmap;
        this.o = ek0Var;
        paint.setStyle(Paint.Style.STROKE);
        int i = 0;
        while (true) {
            float[][] fArr = H;
            if (i >= fArr.length) {
                break;
            }
            float[] fArr2 = fArr[i];
            Path path = new Path();
            path.moveTo(fArr2[0], fArr2[1]);
            for (int i2 = 2; i2 < fArr2.length; i2 += 2) {
                path.lineTo(fArr2[i2], fArr2[i2 + 1]);
            }
            path.close();
            this.u[i] = path;
            path.computeBounds(this.A, true);
            this.v[i][0] = this.A.centerX();
            this.v[i][1] = this.A.centerY();
            i++;
        }
        int i3 = 0;
        while (i3 < 3) {
            this.y[i3] = new LinearGradient(0.0f, 0.0f, J[i3][1] * this.k, 0.0f, 0, i3 == 1 ? ck0Var.q : ck0Var.s, Shader.TileMode.CLAMP);
            i3++;
        }
        this.w.moveTo(this.k * 19.0f, 0.0f);
        this.w.lineTo(this.k * 190.0f, 0.0f);
        Path path2 = this.w;
        float f3 = this.k;
        path2.lineTo(f3 * 171.0f, f3 * 79.0f);
        this.w.lineTo(0.0f, this.k * 79.0f);
        this.w.close();
        Path path3 = this.x;
        float f4 = this.k;
        path3.moveTo(19.0f * f4, f4);
        Path path4 = this.x;
        float f5 = this.k;
        path4.lineTo(189.0f * f5, f5);
        Path path5 = this.x;
        float f6 = this.k;
        path5.lineTo(171.0f * f6, f6 * 78.0f);
        Path path6 = this.x;
        float f7 = this.k;
        path6.lineTo(f7, 78.0f * f7);
        this.x.close();
        float f8 = this.k * 57.0f;
        int[] iArr = {0, Color.argb(191, 255, 255, 255), 0};
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.z = new LinearGradient(0.0f, 0.0f, f8, 0.0f, iArr, (float[]) null, tileMode);
        if (bitmap != null) {
            BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
            float f9 = this.k;
            float f10 = 190.0f * f9;
            float f11 = f9 * 79.0f;
            float fMax = Math.max(f10 / bitmap.getWidth(), f11 / bitmap.getHeight());
            Matrix matrix = new Matrix();
            matrix.setScale(fMax, fMax);
            matrix.postTranslate(pj.b(bitmap.getWidth(), fMax, f10, 2.0f), pj.b(bitmap.getHeight(), fMax, f11, 2.0f));
            bitmapShader.setLocalMatrix(matrix);
            this.t.setShader(bitmapShader);
        }
        this.p = SystemClock.uptimeMillis();
    }

    public final void a(RectF rectF) {
        float f = this.k;
        float f2 = 190.0f * f;
        float f3 = 79.0f * f;
        int i = this.l;
        float f4 = this.i;
        float f5 = f * 44.0f;
        float f6 = i > 0 ? f5 + f4 : (f4 - f5) - f2;
        float f7 = f3 / 2.0f;
        float f8 = this.j;
        rectF.set(f6, f8 - f7, f2 + f6, f8 + f7);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        int i;
        float f2;
        float f3;
        PathInterpolator pathInterpolator;
        int i2;
        Paint paint;
        int i3;
        float f4;
        float f5;
        Paint paint2;
        int i4;
        PathInterpolator pathInterpolator2;
        int iRound;
        int i5;
        float f6;
        Canvas canvas2 = canvas;
        long jUptimeMillis = SystemClock.uptimeMillis() - this.p;
        int i6 = 0;
        int i7 = 1;
        if (jUptimeMillis >= 2600) {
            if (this.q) {
                return;
            }
            this.q = true;
            post(new ew0(0, this.o));
            return;
        }
        int i8 = 0;
        while (true) {
            f = F;
            i = this.l;
            f2 = this.j;
            f3 = this.i;
            pathInterpolator = B;
            i2 = i6;
            paint = this.r;
            i3 = i7;
            f4 = this.k;
            if (i8 >= 3) {
                break;
            }
            float[][] fArr = J;
            float f7 = (jUptimeMillis - fArr[i8][3]) / 420.0f;
            if (f7 > 0.0f && f7 < 1.0f) {
                float fM = td1.m(f7, pathInterpolator, new float[]{0.0f, 0.2f, 1.0f}, new float[]{0.0f, 1.0f, 0.0f});
                float interpolation = pathInterpolator.getInterpolation(f7);
                float[] fArr2 = fArr[i8];
                float f8 = fArr2[i3] * f4;
                float f9 = fArr2[2];
                float f10 = f9 * f4;
                float f11 = i;
                float f12 = (((f9 / 2.0f) + fArr2[i2]) * f4) + f2;
                canvas2.save();
                canvas2.translate((24.0f * f11 * f4) + f3, f12);
                canvas2.scale(f11, 1.0f);
                canvas2.translate(interpolation * 260.0f * f4, 0.0f);
                canvas2.scale((interpolation * 1.0999999f) + 0.3f, 1.0f);
                canvas2.skew(f11 * f, 0.0f);
                paint.setShader(this.y[i8]);
                paint.setAlpha(Math.round(td1.e(fM) * 255.0f));
                canvas2.drawRect(0.0f, (-f10) / 2.0f, f8, f10 / 2.0f, paint);
                paint.setShader(null);
                paint.setAlpha(255);
                canvas2.restore();
            }
            i8++;
            i6 = i2;
            i7 = i3;
        }
        float f13 = jUptimeMillis;
        float f14 = f13 / 480.0f;
        Paint paint3 = this.s;
        OverlayTheme ck0Var = this.h;
        if (f14 < 1.0f) {
            float interpolation2 = pathInterpolator.getInterpolation(td1.e(f14));
            float f15 = (3.5f * interpolation2) + 1.0f;
            paint3.setColor(ck0Var.q);
            paint3.setAlpha(Math.round(td1.e((1.0f - interpolation2) * 0.9f) * 255.0f));
            paint3.setStrokeWidth(f4 * 2.0f * f15);
            canvas2.drawCircle(f3, f2, 31.0f * f4 * f15, paint3);
            paint3.setAlpha(255);
        }
        float f16 = (jUptimeMillis - 220) / 2350.0f;
        if (f16 <= 0.0f || f16 >= 1.0f) {
            f5 = f4;
            paint2 = paint;
        } else {
            float[] fArr3 = {0.0f, 0.08f, 0.92f, 1.0f};
            f5 = f4;
            PathInterpolator pathInterpolator3 = D;
            float fM2 = td1.m(f16, pathInterpolator3, fArr3, new float[]{0.0f, 1.0f, 1.0f, 0.0f});
            float fM3 = td1.m(f16, pathInterpolator3, fArr3, new float[]{-24.0f, 0.0f, 0.0f, -12.0f}) * i;
            float fM4 = td1.m(f16, pathInterpolator3, fArr3, new float[]{0.8f, 1.0f, 1.0f, 1.0f});
            float f17 = f5 * 190.0f;
            float f18 = f5 * 79.0f;
            RectF rectF = this.A;
            a(rectF);
            float f19 = 40.0f * f5;
            float f20 = 20.0f * f5;
            int iSaveLayerAlpha = canvas.saveLayerAlpha(rectF.left - f19, rectF.top - f20, f19 + rectF.right, f20 + rectF.bottom, Math.round(td1.e(fM2) * 255.0f));
            canvas.translate((fM3 * f5) + rectF.left, rectF.top);
            float f21 = f18 / 2.0f;
            canvas.scale(fM4, fM4, f17 / 2.0f, f21);
            canvas.save();
            canvas.clipPath(this.w);
            if (this.n != null) {
                i5 = iSaveLayerAlpha;
                f6 = f18;
                canvas.drawRect(0.0f, 0.0f, f17, f6, this.t);
                canvas2 = canvas;
                paint2 = paint;
            } else {
                i5 = iSaveLayerAlpha;
                f6 = f18;
                paint.setColor(ck0Var.z);
                canvas2 = canvas;
                paint2 = paint;
                canvas2.drawRect(0.0f, 0.0f, f17, f6, paint2);
            }
            float f22 = (jUptimeMillis - 320) / 450.0f;
            if (f22 > 0.0f && f22 < 1.0f) {
                float f23 = f5 * 57.0f;
                float interpolation3 = ((pathInterpolator3.getInterpolation(f22) * 4.4f) - 1.2f) * f23;
                canvas2.save();
                canvas2.translate((f23 / 2.0f) + interpolation3, f21);
                canvas2.skew(f, 0.0f);
                canvas2.translate((-f23) / 2.0f, (-f6) / 2.0f);
                paint2.setShader(this.z);
                canvas2.drawRect(0.0f, 0.0f, f23, f6, paint2);
                paint2.setShader(null);
                canvas2.restore();
            }
            canvas2.restore();
            paint3.setColor(ck0Var.q);
            paint3.setStrokeWidth(f5 * 2.0f);
            canvas2.drawPath(this.x, paint3);
            canvas2.restoreToCount(i5);
        }
        if (this.m && jUptimeMillis < 500) {
            float fM5 = td1.m(f13 / 500.0f, E, new float[]{0.0f, 0.24f, 0.72f, 1.0f}, new float[]{1.0f, 0.86f, 1.08f, 1.0f});
            canvas2.save();
            canvas2.scale(fM5, fM5, f3, f2);
            int i9 = ck0Var.z;
            int i10 = ck0Var.q;
            paint2.setColor(i9);
            canvas2.drawCircle(f3, f2, f5 * 32.0f, paint2);
            float f24 = f5 * 38.0f;
            float f25 = f24 / 100.0f;
            float f26 = f24 / 2.0f;
            canvas2.translate(f3 - f26, f2 - f26);
            canvas2.scale(f25, f25);
            int i11 = i2;
            while (true) {
                Path[] pathArr = this.u;
                if (i11 >= pathArr.length) {
                    break;
                }
                int i12 = i11 < 3 ? i3 : i2;
                float f27 = (jUptimeMillis - I[i11]) / (i12 != 0 ? 260.0f : 200.0f);
                if (f27 <= 0.0f) {
                    i4 = i3;
                    pathInterpolator2 = pathInterpolator;
                } else {
                    float fMin = Math.min(1.0f, f27);
                    float[] fArr4 = this.v[i11];
                    float f28 = fArr4[i2];
                    float f29 = fArr4[i3];
                    canvas2.save();
                    if (i12 != 0) {
                        pathInterpolator2 = pathInterpolator;
                        float interpolation4 = pathInterpolator2.getInterpolation(fMin);
                        float f30 = 1.0f - interpolation4;
                        canvas2.translate(f28 - (22.0f * f30), f29);
                        canvas2.skew(G * f30, 0.0f);
                        canvas2.translate(-f28, -f29);
                        iRound = Math.round(td1.e(interpolation4) * 255.0f);
                        i4 = i3;
                        paint2.setColor(i11 == i4 ? i10 : ck0Var.s);
                    } else {
                        i4 = i3;
                        pathInterpolator2 = pathInterpolator;
                        float interpolation5 = C.getInterpolation(fMin);
                        canvas2.scale(Math.max(0.0f, interpolation5), Math.max(0.0f, interpolation5), f28, f29);
                        iRound = Math.round(td1.e(interpolation5) * 0.5f * 255.0f);
                        paint2.setColor(i10);
                    }
                    paint2.setAlpha(iRound);
                    canvas2.drawPath(pathArr[i11], paint2);
                    canvas2.restore();
                }
                i11++;
                pathInterpolator = pathInterpolator2;
                i3 = i4;
            }
            paint2.setAlpha(255);
            canvas2.restore();
        }
        postInvalidateOnAnimation();
    }
}
