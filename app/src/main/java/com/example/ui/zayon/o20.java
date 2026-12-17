package com.example.ui.zayon;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;
import com.example.R;

/*
 * Copied from APP-Guarly defpackage/o20.java (ORIGINAIS/Zayon_v1.0.6(14)_src/smali/o20.smali).
 */
public final class o20 extends ReplacementSpan {
    public final Paint h;
    public final RectF i;
    public final float j;
    public final float k;
    public final /* synthetic */ q20 l;

    public o20(q20 q20Var, Context context) {
        this.l = q20Var;
        Paint paint = new Paint(1);
        this.h = paint;
        this.i = new RectF();
        float f = q20Var.d;
        this.j = 5.0f * f;
        this.k = f * 13.0f;
        paint.setTypeface(FontResourcesCompat.a(context, R.font.chakra_petch_bold));
        paint.setTextSize(context.getResources().getDisplayMetrics().scaledDensity * 8.0f);
        paint.setLetterSpacing(0.08f);
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Paint paint2 = this.h;
        float fMeasureText = paint2.measureText(charSequence, i, i2);
        float f2 = this.j;
        float f3 = (f2 * 2.0f) + fMeasureText;
        float f4 = (i3 + i5) / 2.0f;
        q20 q20Var = this.l;
        float f5 = q20Var.d;
        float f6 = (f5 * 2.0f) + f;
        float f7 = this.k / 2.0f;
        RectF rectF = this.i;
        rectF.set(f6, f4 - f7, f3 + f6, f7 + f4);
        Paint.Style style = Paint.Style.FILL;
        paint2.setStyle(style);
        paint2.setColor(q20Var.o0);
        float f8 = f5 * 4.0f;
        canvas.drawRoundRect(rectF, f8, f8, paint2);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(f5);
        paint2.setColor(q20Var.p0);
        float f9 = f5 * 4.0f;
        canvas.drawRoundRect(rectF, f9, f9, paint2);
        paint2.setStyle(style);
        paint2.setColor(q20Var.n0);
        Paint.FontMetrics fontMetrics = paint2.getFontMetrics();
        canvas.drawText(charSequence, i, i2, f6 + f2, f4 - ((fontMetrics.ascent + fontMetrics.descent) / 2.0f), paint2);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return Math.round((this.l.d * 2.0f) + (this.j * 2.0f) + this.h.measureText(charSequence, i, i2));
    }
}
