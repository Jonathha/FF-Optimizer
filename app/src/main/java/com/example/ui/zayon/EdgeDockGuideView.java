package com.example.ui.zayon;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import com.example.R;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/EdgeDockGuideView.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/EdgeDockGuideView.smali
 *
 * Full-screen edge-dock guide overlay view shown while dragging the floating overlay ball.
 */
public final class EdgeDockGuideView extends View {
    public float A;
    public String B;
    public ValueAnimator C;
    public String h;
    public String i;
    public String j;
    public final OverlayTheme k;
    public final Paint l;
    public final Paint m;
    public final Paint n;
    public final Paint o;
    public LinearGradient p;
    public LinearGradient q;
    public LinearGradient r;
    public Paint s;
    public Paint t;
    public final RectF u;
    public final RectF v;
    public final RectF w;
    public final RectF x;
    public float y;
    public float z;

    public EdgeDockGuideView(OverlayTheme ck0Var) {
        super(ck0Var.a);
        this.l = new Paint(1);
        Paint paint = new Paint(1);
        this.m = paint;
        this.n = new Paint(1);
        this.o = new Paint();
        this.u = new RectF();
        this.v = new RectF();
        this.w = new RectF();
        this.x = new RectF();
        this.y = 0.4f;
        this.z = 0.4f;
        this.A = 0.4f;
        this.k = ck0Var;
        paint.setStyle(Paint.Style.STROKE);
        setWillNotDraw(false);
    }

    public final void a(Canvas canvas, RectF rectF, String str, String str2, float f) {
        OverlayTheme ck0Var = this.k;
        float f2 = ck0Var.e;
        int iRound = Math.round(255.0f * f);
        float f3 = rectF.left * f2;
        float f4 = rectF.top * f2;
        float f5 = rectF.right * f2;
        float f6 = rectF.bottom * f2;
        RectF rectF2 = this.u;
        rectF2.set(f3, f4, f5, f6);
        float fHeight = rectF2.height() / 2.0f;
        int i = ck0Var.M;
        Paint paint = this.l;
        paint.setColor(i);
        paint.setAlpha(Math.round((i >>> 24) * f));
        canvas.drawRoundRect(rectF2, fHeight, fHeight, paint);
        Paint paint2 = this.m;
        paint2.setStrokeWidth(f2);
        int i2 = ck0Var.p0;
        paint2.setColor(i2);
        paint2.setAlpha(Math.round((i2 >>> 24) * f));
        float f7 = f2 / 2.0f;
        rectF2.inset(f7, f7);
        float f8 = fHeight - f7;
        canvas.drawRoundRect(rectF2, f8, f8, paint2);
        float f9 = ((rectF.top + rectF.bottom) / 2.0f) * f2;
        float f10 = (rectF.left + 1.0f + 14.0f) * f2;
        int i3 = ck0Var.q;
        Paint paint3 = this.n;
        paint3.setColor(i3);
        paint3.setAlpha(iRound);
        OverlayTheme.i(canvas, str, (9.0f * f2) + f10, f9, f2 * 18.0f, paint3);
        float f11 = (f2 * 26.0f) + f10;
        this.s.setAlpha(iRound);
        float fK = OverlayTheme.k(this.s, false);
        Paint paint4 = this.s;
        OverlayTheme.d(canvas, paint4, str2, f11, OverlayTheme.c(paint4, false, f9 - (fK / 2.0f)));
        this.s.setAlpha(255);
    }

    public final void b() {
        OverlayTheme ck0Var = this.k;
        float f = ck0Var.e;
        Context context = ck0Var.a;
        this.h = context.getString(com.example.R.string.tp_tut_top);
        this.i = context.getString(com.example.R.string.tp_tut_side);
        this.j = context.getString(com.example.R.string.tp_tut_bottom);
        this.s = OverlayTheme.l(ck0Var.l, 13.0f, 0.0f, ck0Var.r, f);
        this.t = OverlayTheme.l(ck0Var.o, 12.0f, 0.2f, ck0Var.u, f);
        float f2 = ck0Var.f / f;
        float f3 = ck0Var.g / f;
        float fMeasureText = (this.s.measureText(this.h) / ck0Var.e) + 40.0f + 14.0f + 2.0f;
        float fMeasureText2 = (this.s.measureText(this.i) / ck0Var.e) + 40.0f + 14.0f + 2.0f;
        float fMax = Math.max(18.0f, 16.9f) + 8.0f + 8.0f + 2.0f;
        this.v.set((f2 - fMeasureText) / 2.0f, 20.0f, (fMeasureText + f2) / 2.0f, fMax + 20.0f);
        float f4 = (f3 - fMax) / 2.0f;
        float f5 = (f3 + fMax) / 2.0f;
        this.w.set(24.0f, f4, fMeasureText2 + 24.0f, f5);
        float f6 = f2 - 24.0f;
        this.x.set(f6 - fMeasureText2, f4, f6, f5);
        this.p = null;
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.s == null) {
            return;
        }
        OverlayTheme ck0Var = this.k;
        float f = ck0Var.e;
        int width = getWidth();
        int height = getHeight();
        canvas.drawColor(ck0Var.O);
        float f2 = 80.0f * f;
        if (this.p == null) {
            int i = ck0Var.m0;
            int i2 = i & 16777215;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.p = new LinearGradient(0.0f, 0.0f, 0.0f, f2, i, i2, tileMode);
            this.q = new LinearGradient(0.0f, 0.0f, f2, 0.0f, i, i2, tileMode);
            float f3 = width;
            this.r = new LinearGradient(f3, 0.0f, f3 - f2, 0.0f, i, i2, tileMode);
        }
        LinearGradient linearGradient = this.p;
        Paint paint = this.o;
        paint.setShader(linearGradient);
        paint.setAlpha(Math.round(this.y * 255.0f));
        float f4 = width;
        canvas.drawRect(0.0f, 0.0f, f4, f2, paint);
        paint.setShader(this.q);
        paint.setAlpha(Math.round(this.z * 255.0f));
        float f5 = height;
        canvas.drawRect(0.0f, 0.0f, f2, f5, paint);
        paint.setShader(this.r);
        paint.setAlpha(Math.round(this.A * 255.0f));
        canvas.drawRect(f4 - f2, 0.0f, f4, f5, paint);
        a(canvas, this.v, "arrow_upward", this.h, this.y);
        a(canvas, this.w, "arrow_back", this.i, this.z);
        a(canvas, this.x, "arrow_forward", this.i, this.A);
        float fMeasureText = this.t.measureText(this.j);
        float fK = OverlayTheme.k(this.t, true);
        Paint paint2 = this.t;
        OverlayTheme.d(canvas, paint2, this.j, (f4 - fMeasureText) / 2.0f, OverlayTheme.c(paint2, true, (f5 - (f * 28.0f)) - fK));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.p = null;
    }
}
