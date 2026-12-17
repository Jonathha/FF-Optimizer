package com.example.ui.zayon;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
import android.view.animation.PathInterpolator;

public final class OverlayToastView extends View {
    public static final float[] r = {0.0f, 0.12f, 0.88f, 1.0f};
    public static final float[] s = {0.0f, 1.0f, 1.0f, 0.0f};
    public static final float[] t = {12.0f, 0.0f, 0.0f, 6.0f};
    public final OverlayTheme h;
    public final Paint i;
    public final Paint j;
    public final Paint k;
    public final RectF l;
    public Paint m;
    public String n;
    public int o;
    public long p;
    public OverlayToastHideRunnable q;

    public OverlayToastView(Context context, OverlayTheme ck0Var) {
        super(context);
        this.i = new Paint(1);
        Paint paint = new Paint(1);
        this.j = paint;
        this.k = new Paint(1);
        this.l = new RectF();
        this.p = -1L;
        this.h = ck0Var;
        paint.setStyle(Paint.Style.STROKE);
    }

    public final void a(int i, String str) {
        if (this.m == null) {
            OverlayTheme ck0Var = this.h;
            this.m = OverlayTheme.l(ck0Var.l, 15.0f, 0.0f, ck0Var.r, ck0Var.c);
            invalidate();
        }
        this.n = str;
        this.o = i;
        this.p = SystemClock.uptimeMillis();
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.m == null || this.n == null || this.p < 0) {
            return;
        }
        OverlayTheme ck0Var = this.h;
        float f2 = ck0Var.c;
        int i3 = ck0Var.E;
        float fUptimeMillis = (SystemClock.uptimeMillis() - this.p) / 1900.0f;
        if (fUptimeMillis >= 1.0f) {
            this.p = -1L;
            OverlayToastHideRunnable gk0Var = this.q;
            if (gk0Var != null) {
                gk0Var.run();
                return;
            }
            return;
        }
        PathInterpolator pathInterpolator = AnimInterpolators.h;
        float[] fArr = s;
        float[] fArr2 = r;
        float fM = td1.m(fUptimeMillis, pathInterpolator, fArr2, fArr);
        float fM2 = td1.m(fUptimeMillis, pathInterpolator, fArr2, t);
        int i4 = this.o;
        int i = i4 == 1 ? ck0Var.D : (i4 == 2 || i4 == 3) ? i3 : i4 == 4 ? ck0Var.Q : ck0Var.q;
        float f = f2 * 8.0f;
        float f3 = f2 * 10.0f;
        float f4 = f2 * 18.0f;
        float f5 = (f3 * 2.0f) + (19.5f * f2);
        float fMeasureText = f4 + f + f3 + this.m.measureText(this.n) + f4;
        float width = (getWidth() / 2.0f) - (fMeasureText / 2.0f);
        float height = (getHeight() - ((28.0f - fM2) * f2)) - f5;
        float f6 = fMeasureText + width;
        float f7 = height + f5;
        int iSaveLayerAlpha = canvas.saveLayerAlpha(width - f3, height - f3, f6 + f3, f7 + f3, Math.round(td1.e(fM) * 255.0f));
        RectF rectF = this.l;
        rectF.set(width, height, f6, f7);
        float f8 = f5 / 2.0f;
        Paint paint2 = this.i;
        paint2.setColor(ck0Var.L);
        canvas.drawRoundRect(rectF, f8, f8, paint2);
        Paint paint3 = this.j;
        paint3.setStrokeWidth(f2);
        paint3.setColor(this.o == 3 ? OverlayTheme.a(i3, 0.4f) : ck0Var.n0);
        float f9 = f2 / 2.0f;
        rectF.inset(f9, f9);
        float f10 = f8 - f9;
        canvas.drawRoundRect(rectF, f10, f10, paint3);
        Paint paint = this.k;
        paint.setColor(i);
        if (OverlayTheme.g()) {
            paint.setShadowLayer(f, 0.0f, 0.0f, i);
        }
        float f11 = width + f4;
        float f12 = f / 2.0f;
        canvas.drawCircle(f11 + f12, f8 + height, f12, paint);
        Paint paint4 = this.m;
        OverlayTheme.d(canvas, paint4, this.n, f11 + f + f3, pj.c(paint4, 0.992f, height + f3));
        canvas.restoreToCount(iSaveLayerAlpha);
        postInvalidateOnAnimation();
    }
}
