package com.example.ui.zayon;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;

public final class OverlayFpsGaugeView extends View {
    public float A;
    public float B;
    public float C;
    public String D;
    public final Paint E;
    public final Path F;
    public final RectF G;
    public final OverlayPanelView h;
    public final OverlayTheme i;
    public final Paint j;
    public final Paint k;
    public final Paint l;
    public final Paint m;
    public final Paint n;
    public final Paint o;
    public final Paint p;
    public final Paint q;
    public final RectF r;
    public Paint s;
    public Paint t;
    public Paint u;
    public float v;
    public long w;
    public Bitmap x;
    public Bitmap y;
    public float z;

    public OverlayFpsGaugeView(OverlayPanelView dm0Var) {
        super(dm0Var.getContext());
        Paint paint = new Paint(1);
        this.j = paint;
        Paint paint2 = new Paint(1);
        this.k = paint2;
        this.l = new Paint(1);
        this.m = new Paint(1);
        this.n = new Paint(1);
        this.o = new Paint(1);
        Paint paint3 = new Paint(1);
        this.p = paint3;
        this.q = new Paint(1);
        this.r = new RectF();
        this.E = new Paint(2);
        this.F = new Path();
        this.G = new RectF();
        this.h = dm0Var;
        this.i = dm0Var.s;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.BUTT;
        paint.setStrokeCap(cap);
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint3.setStyle(style);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        RectF rectF;
        Paint paint;
        RectF rectF2;
        if (this.s == null) {
            return;
        }
        OverlayTheme ck0Var = this.i;
        float f = ck0Var.c;
        OverlayPanelView dm0Var = this.h;
        float fA = dm0Var.a(640.0f);
        float fB = dm0Var.b(127.0f);
        float f2 = 65.0f * f;
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j = this.w;
        float fMin = j == 0 ? 16.667f : Math.min(64.0f, jUptimeMillis - j);
        this.w = jUptimeMillis;
        int i = dm0Var.z;
        float fMin2 = i < 0 ? 0.0f : (Math.min(i, 64) * 270.0f) / 64.0f;
        float fPow = 1.0f - ((float) Math.pow(0.9399999976158142d, fMin / 16.667f));
        if (Math.abs(fMin2 - this.v) > 0.5f) {
            float f3 = this.v;
            this.v = pj.w(fMin2, f3, fPow, f3);
            postInvalidateDelayed(33 - (SystemClock.uptimeMillis() % 33));
        } else {
            this.v = fMin2;
            this.w = 0L;
        }
        int i2 = dm0Var.z;
        int i3 = (i2 < 0 || i2 >= 58) ? ck0Var.q : i2 >= 50 ? ck0Var.J : ck0Var.F;
        int i4 = (i2 < 0 || i2 >= 58) ? ck0Var.r0 : ck0Var.K;
        float f4 = 0.89f * f2;
        float f5 = f2 * 0.2f;
        RectF rectF3 = this.r;
        rectF3.set(fA - f4, fB - f4, fA + f4, fB + f4);
        Paint paint2 = this.j;
        paint2.setStrokeWidth(f5);
        Paint paint3 = this.k;
        paint3.setStrokeWidth(f5);
        float f6 = this.v + 225.0f;
        boolean zG = OverlayTheme.g();
        Paint paint4 = this.E;
        if (zG) {
            if (this.x == null) {
                float f7 = (ck0Var.c * 9.0f) + (f5 / 2.0f) + 2.0f + f4;
                int iMax = Math.max(1, (int) Math.ceil(f7 * 2.0f));
                this.z = fA - f7;
                this.A = fB - f7;
                this.x = Bitmap.createBitmap(iMax, iMax, Bitmap.Config.ALPHA_8);
                Canvas canvas2 = new Canvas(this.x);
                canvas2.translate(-this.z, -this.A);
                paint3.setColor(-16777216);
                int i5 = 22;
                while (i5 <= 49) {
                    float f8 = i5 * 10.0f;
                    Canvas canvas3 = canvas2;
                    float fMax = Math.max(f8, 225.0f);
                    float fMin3 = Math.min(f8 + 7.0f, 495.0f) - fMax;
                    if (fMin3 > 0.01f) {
                        float f9 = fMax - 90.0f;
                        paint = paint3;
                        rectF2 = rectF3;
                        canvas3.drawArc(rectF2, f9, fMin3, false, paint);
                    } else {
                        paint = paint3;
                        rectF2 = rectF3;
                    }
                    i5++;
                    canvas2 = canvas3;
                    rectF3 = rectF2;
                    paint3 = paint;
                }
            }
            rectF = rectF3;
            int iA = OverlayTheme.a(i4, ((i4 >>> 24) / 255.0f) * 0.12f);
            if (this.v <= 0.01f) {
                paint4.setColor(iA);
                canvas.drawBitmap(this.x, this.z, this.A, paint4);
            } else {
                float f10 = (3.0f * f5) + f4;
                RectF rectF4 = this.G;
                rectF4.set(fA - f10, fB - f10, fA + f10, f10 + fB);
                Path path = this.F;
                path.reset();
                boolean z = this.v >= 269.99f;
                if (!z) {
                    path.moveTo(fA, fB);
                    path.arcTo(rectF4, f6 - 90.0f, 540.0f - f6);
                    path.close();
                }
                canvas.save();
                if (!z) {
                    canvas.clipOutPath(path);
                }
                paint4.setColor(i4);
                canvas.drawBitmap(this.x, this.z, this.A, paint4);
                canvas.restore();
                if (!z) {
                    canvas.save();
                    canvas.clipPath(path);
                    paint4.setColor(iA);
                    canvas.drawBitmap(this.x, this.z, this.A, paint4);
                    canvas.restore();
                }
            }
        } else {
            rectF = rectF3;
        }
        for (int i6 = 0; i6 < 2; i6++) {
            if (i6 == 0) {
                paint2.setColor(i3);
            } else {
                paint2.setColor(ck0Var.i0);
            }
            for (int i7 = 22; i7 <= 49; i7++) {
                float f11 = i7 * 10.0f;
                float fMax2 = Math.max(f11, 225.0f);
                float fMin4 = Math.min(f11 + 7.0f, 495.0f);
                if (fMax2 < fMin4) {
                    if (i6 == 0) {
                        fMin4 = Math.min(fMin4, f6);
                    } else {
                        fMax2 = Math.max(fMax2, f6);
                    }
                    float f12 = fMin4 - fMax2;
                    if (f12 > 0.01f) {
                        canvas.drawArc(rectF, fMax2 - 90.0f, f12, false, paint2);
                    }
                }
            }
        }
        double radians = Math.toRadians(this.v + 225.0f);
        float fSin = (((float) Math.sin(radians)) * 58.0f * f) + fA;
        float fCos = fB - ((((float) Math.cos(radians)) * 58.0f) * f);
        if (OverlayTheme.g()) {
            Paint paint5 = this.m;
            paint5.setColor(i3);
            float f13 = f * 4.0f;
            canvas.drawCircle(fSin, fCos, f13, paint5);
            canvas.drawCircle(fSin, fCos, f13, this.n);
        }
        int i8 = ck0Var.t;
        Paint paint6 = this.l;
        paint6.setColor(i8);
        canvas.drawCircle(fSin, fCos, f * 4.0f, paint6);
        float f14 = f * 45.0f;
        canvas.drawCircle(fA, fB, f14, this.o);
        Paint paint7 = this.p;
        paint7.setStrokeWidth(f);
        paint7.setColor(ck0Var.n0);
        canvas.drawCircle(fA, fB, f14 - (f / 2.0f), paint7);
        int i9 = dm0Var.z;
        String strValueOf = i9 < 0 ? "—" : String.valueOf(i9);
        int i10 = dm0Var.z;
        String str = i10 >= 0 ? i10 >= 58 ? "STABIL" : "FPS DROP" : "—";
        Paint paint8 = this.s;
        OverlayTheme.d(canvas, paint8, "FPS", fA - (paint8.measureText("FPS") / 2.0f), dm0Var.b(102.512f));
        float fB2 = dm0Var.b(140.07999f);
        if (OverlayTheme.g()) {
            Bitmap bitmap = this.y;
            Paint paint9 = this.q;
            if (bitmap == null || !strValueOf.equals(this.D)) {
                this.D = strValueOf;
                Paint paint10 = new Paint(paint9);
                paint10.setColor(-16777216);
                Paint.FontMetrics fontMetrics = paint10.getFontMetrics();
                this.C = fontMetrics.top;
                float f15 = (ck0Var.c * 27.0f) + 2.0f;
                float fMeasureText = this.t.measureText(strValueOf);
                this.B = fMeasureText;
                float f16 = f15 * 2.0f;
                this.y = Bitmap.createBitmap(Math.max(1, (int) Math.ceil(fMeasureText + f16)), Math.max(1, (int) Math.ceil((fontMetrics.bottom - fontMetrics.top) + f16)), Bitmap.Config.ALPHA_8);
                OverlayTheme.d(new Canvas(this.y), paint10, strValueOf, f15, f15 - fontMetrics.top);
            }
            float f17 = (f * 27.0f) + 2.0f;
            paint4.setColor(paint9.getColor());
            canvas.drawBitmap(this.y, (fA - (this.B / 2.0f)) - f17, (this.C + fB2) - f17, paint4);
        }
        Paint paint11 = this.t;
        OverlayTheme.d(canvas, paint11, strValueOf, fA - (paint11.measureText(strValueOf) / 2.0f), fB2);
        Paint paint12 = this.u;
        OverlayTheme.d(canvas, paint12, str, fA - (paint12.measureText(str) / 2.0f), dm0Var.b(159.04999f));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.y = null;
        this.x = null;
        this.D = null;
    }
}
