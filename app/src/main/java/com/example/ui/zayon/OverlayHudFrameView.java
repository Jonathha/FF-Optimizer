package com.example.ui.zayon;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.view.View;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public final class OverlayHudFrameView extends View {
    public final OverlayPanelView h;
    public final OverlayTheme i;
    public final Paint j;
    public final Paint k;
    public final Paint l;
    public final Paint m;
    public final Path n;
    public final SimpleDateFormat o;
    public Paint p;
    public Paint q;
    public Paint r;
    public float s;
    public static final float[] t = {0.0f, 70.0f, 30.0f, 44.0f, 430.0f, 12.0f, 476.0f, 0.0f, 684.0f, 0.0f, 730.0f, 12.0f, 1130.0f, 44.0f, 1160.0f, 70.0f};
    public static final float[] u = {1160.0f, 180.0f, 1130.0f, 210.0f, 730.0f, 244.0f, 684.0f, 256.0f, 476.0f, 256.0f, 430.0f, 244.0f, 30.0f, 210.0f, 0.0f, 180.0f};
    public static final float[] v = {430.0f, 12.0f, 476.0f, 0.0f, 684.0f, 0.0f, 730.0f, 12.0f};
    public static final float[] w = {430.0f, 244.0f, 476.0f, 256.0f, 684.0f, 256.0f, 730.0f, 244.0f};
    public static final float[] x = {150.0f, 46.0f, 434.0f, 23.0f, 480.0f, 11.0f, 680.0f, 11.0f, 726.0f, 23.0f, 1010.0f, 46.0f};
    public static final float[] y = {150.0f, 210.0f, 434.0f, 234.0f, 480.0f, 245.0f, 680.0f, 245.0f, 726.0f, 234.0f, 1010.0f, 210.0f};
    public static final float[] z = {0.0f, 103.0f, 8.0f, 111.0f, 8.0f, 139.0f, 0.0f, 147.0f};
    public static final float[] A = {1160.0f, 103.0f, 1152.0f, 111.0f, 1152.0f, 139.0f, 1160.0f, 147.0f};
    public static final float[] B = {0.0f, 0.4f, 0.7f, 0.9f, 1.0f};

    public OverlayHudFrameView(OverlayPanelView dm0Var) {
        super(dm0Var.getContext());
        this.j = new Paint(1);
        Paint paint = new Paint(1);
        this.k = paint;
        this.m = new Paint(1);
        this.n = new Path();
        this.o = new SimpleDateFormat("hh:mm a", Locale.US);
        this.s = -1.0f;
        this.h = dm0Var;
        this.i = dm0Var.s;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Join join = Paint.Join.MITER;
        paint.setStrokeJoin(join);
        paint.setStrokeCap(Paint.Cap.BUTT);
        Paint paint2 = new Paint(1);
        this.l = paint2;
        paint2.setStyle(style);
        paint2.setStrokeJoin(join);
    }

    public final void a(Canvas canvas, float f, float f2, float f3) {
        canvas.save();
        canvas.rotate(45.0f, f, f2);
        int i = this.i.q;
        Paint paint = this.m;
        paint.setColor(i);
        float f4 = f3 / 2.0f;
        canvas.drawRect(f - f4, f2 - f4, f + f4, f2 + f4, paint);
        canvas.restore();
    }

    public final void b(Canvas canvas, float f, String str, int i) {
        float fMax = Math.max(11.903999f, 15.555f);
        float fMax2 = Math.max(3.6959996f, 5.6949997f) + fMax;
        float fG = g(fMax + 194.0f);
        OverlayTheme.d(canvas, this.q, str, f(f), fG);
        String strM = b60.m(i, "%", new StringBuilder());
        OverlayTheme.d(canvas, this.r, strM, f(82.0f + f) - this.r.measureText(strM), fG);
        float f2 = fMax2 + 194.0f + 5.0f;
        int iRound = Math.round((i / 100.0f) * 10.0f);
        float fTan = ((float) Math.tan(Math.toRadians(20.0d))) * 2.0f;
        int i2 = 0;
        while (true) {
            OverlayTheme ck0Var = this.i;
            Paint paint = this.m;
            if (i2 >= 10) {
                paint.setColor(ck0Var.q);
                return;
            }
            float f3 = (i2 * 8.4f) + f;
            Path path = this.n;
            path.reset();
            path.moveTo(f(f3 + fTan), g(f2));
            float f4 = 6.4f + f3;
            path.lineTo(f(f4 + fTan), g(f2));
            float f5 = 4.0f + f2;
            path.lineTo(f(f4 - fTan), g(f5));
            path.lineTo(f(f3 - fTan), g(f5));
            path.close();
            int iA = ck0Var.q;
            if (i2 >= iRound) {
                iA = OverlayTheme.a(iA, 0.18f);
            }
            paint.setColor(iA);
            canvas.drawPath(path, paint);
            i2++;
        }
    }

    public final void c(Canvas canvas, float[] fArr, float f) {
        OverlayTheme ck0Var = this.i;
        float f2 = ck0Var.c;
        if (OverlayTheme.g()) {
            Paint paint = this.l;
            paint.setStrokeWidth(f2 * 2.5f);
            canvas.drawPath(d(fArr, f), paint);
        }
        int i = ck0Var.r;
        Paint paint2 = this.k;
        paint2.setColor(i);
        paint2.setStrokeWidth(f2 * 2.5f);
        canvas.drawPath(d(fArr, f), paint2);
    }

    public final Path d(float[] fArr, float f) {
        Path path = this.n;
        path.reset();
        path.moveTo(f(fArr[0]), g(fArr[1] + f));
        for (int i = 2; i < fArr.length; i += 2) {
            path.lineTo(f(fArr[i]), g(fArr[i + 1] + f));
        }
        return path;
    }

    public final Path e(float[] fArr, float f, float[] fArr2) {
        Path path = this.n;
        path.reset();
        path.moveTo(f(fArr[0]), g(fArr[1]));
        for (int i = 2; i < fArr.length; i += 2) {
            path.lineTo(f(fArr[i]), g(fArr[i + 1]));
        }
        if (fArr2 != null) {
            for (int i2 = 0; i2 < fArr2.length; i2 += 2) {
                path.lineTo(f(fArr2[i2]), g(fArr2[i2 + 1] + f));
            }
        }
        path.close();
        return path;
    }

    public final float f(float f) {
        return this.h.a(f + 60.0f);
    }

    public final float g(float f) {
        return this.h.b(f + 10.0f);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.p == null) {
            return;
        }
        OverlayTheme ck0Var = this.i;
        float f = ck0Var.c;
        int i = ck0Var.q;
        OverlayPanelView dm0Var = this.h;
        float f2 = dm0Var.x * 240.0f;
        float f3 = this.s;
        Paint paint = this.j;
        if (f3 != f2) {
            this.s = f2;
            paint.setShader(new LinearGradient(0.0f, g(0.0f), 0.0f, g(256.0f + f2), ck0Var.g0, B, Shader.TileMode.CLAMP));
        }
        float[] fArr = t;
        float[] fArr2 = u;
        canvas.drawPath(e(fArr, f2, fArr2), paint);
        Paint paint2 = this.k;
        paint2.setColor(i);
        paint2.setStrokeWidth(1.5f * f);
        canvas.drawPath(e(fArr, f2, fArr2), paint2);
        c(canvas, v, 0.0f);
        c(canvas, w, f2);
        paint2.setColor(ck0Var.n0);
        paint2.setStrokeWidth(f);
        canvas.drawPath(d(x, 0.0f), paint2);
        canvas.drawPath(d(y, f2), paint2);
        Paint paint3 = this.m;
        paint3.setColor(i);
        canvas.drawPath(e(z, 0.0f, null), paint3);
        canvas.drawPath(e(A, 0.0f, null), paint3);
        float f4 = ck0Var.c;
        String str = this.o.format(new Date());
        float f5 = 5.0f * f4;
        float f6 = 12.0f * f4;
        float fMeasureText = f5 + f6 + this.p.measureText(str) + f6 + f5;
        float f7 = f(580.0f) - (fMeasureText / 2.0f);
        float fG = g(20.0f);
        float fK = (OverlayTheme.k(this.p, true) / 2.0f) + fG;
        float f8 = 2.5f * f4;
        a(canvas, f7 + f8, fK, f5);
        Paint paint4 = this.p;
        OverlayTheme.d(canvas, paint4, str, (f4 * 17.0f) + f7, OverlayTheme.c(paint4, true, fG));
        a(canvas, (f7 + fMeasureText) - f8, fK, f5);
        b(canvas, 483.0f, "RAM", dm0Var.A);
        b(canvas, 595.0f, "CPU", dm0Var.B);
    }
}
