package com.example.ui.zayon;

import com.example.R;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/vc.smali */
public final class vc extends View {
    public static final long[] B = {0, 10, 110, 10, 110, 10, 160, 30};
    public static final float C = (float) Math.tan(Math.toRadians(-34.0d));
    public boolean A;
    public final float h;
    public final pk0 i;
    public final Paint j;
    public final Paint k;
    public final Paint l;
    public final RectF m;
    public final Path n;
    public final Paint o;
    public final Paint p;
    public final int q;
    public final int r;
    public final int s;
    public final int t;
    public Bitmap u;
    public final float v;
    public final ValueAnimator w;
    public float x;
    public boolean y;
    public boolean z;

    public vc(OverlayTheme ck0Var, pk0 pk0Var) {
        super(ck0Var.a);
        this.j = new Paint(1);
        Paint paint = new Paint(1);
        this.k = paint;
        this.l = new Paint(3);
        RectF rectF = new RectF();
        this.m = rectF;
        this.n = new Path();
        float f = ck0Var.e;
        this.h = f;
        this.i = pk0Var;
        paint.setStyle(Paint.Style.STROKE);
        int iA = HueShiftContextWrapper.a(getContext(), com.example.R.color.zy_accent);
        this.q = iA;
        this.r = HueShiftContextWrapper.a(getContext(), com.example.R.color.zy_ice);
        this.s = HueShiftContextWrapper.a(getContext(), com.example.R.color.zy_accent_12);
        this.t = HueShiftContextWrapper.a(getContext(), com.example.R.color.zy_hb_dim);
        this.o = OverlayTheme.l(ck0Var.j, 13.0f, 0.24f, iA, f);
        this.p = OverlayTheme.l(ck0Var.m, 26.0f, 0.0f, HueShiftContextWrapper.a(getContext(), com.example.R.color.zy_text), f);
        float f2 = 30.0f * f;
        float f3 = 3.0f * f2;
        this.v = f3;
        float f4 = 400.0f * f;
        float f5 = 130.0f * f;
        try {
            this.u = Bitmap.createBitmap(Math.max(1, (int) Math.ceil((f3 * 2.0f) + f4)), Math.max(1, (int) Math.ceil((this.v * 2.0f) + f5)), Bitmap.Config.ALPHA_8);
            Canvas canvas = new Canvas(this.u);
            Paint paintF = OverlayTheme.f(-1, f2 * 2.0f);
            float f6 = this.v;
            rectF.set(f6, f6, f4 + f6, f5 + f6);
            float f7 = f * 18.0f;
            canvas.drawRoundRect(rectF, f7, f7, paintF);
        } catch (OutOfMemoryError | RuntimeException unused) {
            this.u = null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 3000.0f);
        this.w = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(3000L);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new x5(2, this));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float fE;
        float f2;
        float f3;
        float f4;
        float f5 = this.x / 3000.0f;
        PathInterpolator pathInterpolator = AnimInterpolators.h;
        float fM = td1.m(f5, pathInterpolator, new float[]{0.0f, 0.12f, 0.82f, 1.0f}, new float[]{0.0f, 1.0f, 1.0f, 0.0f});
        Paint paint = this.j;
        if (fM > 0.0f) {
            int i = this.t;
            paint.setColor(i);
            paint.setAlpha(Math.round(Color.alpha(i) * fM));
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
            paint.setAlpha(255);
        }
        float f6 = this.x;
        if (f6 < 2600.0f) {
            float interpolation = AnimInterpolators.b.getInterpolation(td1.r(f6, 0.0f, 350.0f));
            fE = td1.e(interpolation);
            f = (interpolation * 0.15f) + 0.85f;
            f2 = 0.0f;
        } else {
            float interpolation2 = pathInterpolator.getInterpolation(td1.r(f6, 2600.0f, 300.0f));
            fE = 1.0f - interpolation2;
            f2 = interpolation2 * (-10.0f);
            f = 1.0f;
        }
        if (fE <= 0.0f) {
            return;
        }
        float width = getWidth() / 2.0f;
        float f7 = this.h;
        float f8 = 250.0f * f7;
        float f9 = width - f8;
        float f10 = 120.0f * f7;
        float height = (getHeight() / 2.0f) - f10;
        int iSaveLayerAlpha = canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), Math.round(fE * 255.0f));
        canvas.translate(f9, (f2 * f7) + height);
        canvas.scale(f, f, f8, f10);
        int i2 = this.q;
        if (this.u != null) {
            float fR = td1.r(this.x, 900.0f, 2800.0f) * 2.0f;
            float fFloor = fR - ((float) Math.floor(fR));
            if (fR >= 2.0f) {
                fFloor = 1.0f;
            }
            float fM2 = td1.m(fFloor, AnimInterpolators.i, new float[]{0.0f, 0.5f, 1.0f}, new float[]{0.25f, 0.7f, 0.25f});
            Paint paint2 = this.l;
            paint2.setColor(i2);
            paint2.setAlpha(Math.round(fM2 * 255.0f));
            float f11 = (f7 * 30.0f) - this.v;
            canvas.drawBitmap(this.u, f11, f11, paint2);
        }
        RectF rectF = this.m;
        rectF.set(31.5f * f7, 31.5f * f7, 428.5f * f7, 158.5f * f7);
        Paint paint3 = this.k;
        paint3.setColor(i2);
        paint3.setStrokeWidth(3.0f * f7);
        float f12 = 16.5f * f7;
        canvas.drawRoundRect(rectF, f12, f12, paint3);
        Path path = this.n;
        if (path.isEmpty()) {
            float f13 = 6.0f * f7;
            path.addRoundRect(new RectF(430.0f * f7, 72.0f * f7, 446.0f * f7, 118.0f * f7), new float[]{0.0f, 0.0f, f13, f13, f13, f13, 0.0f, 0.0f}, Path.Direction.CW);
        }
        paint.setColor(i2);
        canvas.drawPath(path, paint);
        int[] iArr = {this.r, i2, this.r, i2, this.s};
        float[] fArr = {300.0f, 420.0f, 540.0f, 700.0f, -1.0f};
        for (int i3 = 0; i3 < 5; i3++) {
            float f14 = fArr[i3];
            if (f14 < 0.0f) {
                f3 = 0.0f;
                f4 = 1.0f;
            } else {
                float f15 = this.x;
                if (f15 < f14) {
                    continue;
                }
                float interpolation3 = (i3 == 3 ? AnimInterpolators.d : AnimInterpolators.c).getInterpolation(td1.r(f15, f14, 260.0f));
                f4 = td1.e(interpolation3);
                f3 = (1.0f - interpolation3) * (-30.0f);
                if (i3 == 3) {
                    f4 *= 0.5f;
                }
            }
            canvas.save();
            canvas.translate((((i3 * 76.0f) + 56.0f + 30.0f) + f3) * f7, 95.0f * f7);
            canvas.skew(C, 0.0f);
            paint.setColor(iArr[i3]);
            if (fArr[i3] >= 0.0f) {
                paint.setAlpha(Math.round(f4 * 255.0f));
            }
            canvas.drawRect(f7 * (-30.0f), f7 * (-45.0f), 30.0f * f7, 45.0f * f7, paint);
            paint.setAlpha(255);
            canvas.restore();
        }
        float f16 = this.x;
        if (f16 >= 900.0f) {
            float interpolation4 = AnimInterpolators.h.getInterpolation(td1.r(f16, 900.0f, 300.0f));
            Paint paint4 = this.o;
            float fMeasureText = paint4.measureText("HEMAT BATERAI");
            Paint paint5 = this.p;
            float fMeasureText2 = paint5.measureText("Aktif");
            float f17 = 14.0f * f7;
            float f18 = f8 - (((fMeasureText + f17) + fMeasureText2) / 2.0f);
            float f19 = 203.792f * f7;
            float f20 = 194.9f * f7;
            int iSaveLayerAlpha2 = canvas.saveLayerAlpha(0.0f, 168.0f * f7, 500.0f * f7, 228.0f * f7, Math.round(interpolation4 * 255.0f));
            float f21 = (interpolation4 * 0.15f) + 0.85f;
            canvas.scale(f21, f21, f8, f20);
            OverlayTheme.d(canvas, paint4, "HEMAT BATERAI", f18, f19);
            OverlayTheme.d(canvas, paint5, "Aktif", f18 + fMeasureText + f17, f19);
            canvas.restoreToCount(iSaveLayerAlpha2);
        }
        canvas.restoreToCount(iSaveLayerAlpha);
    }
}
