package com.example.ui.zayon;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import com.example.R;

public final class TokenGaugeView extends View {
    public final Paint h;
    public final Paint i;
    public final Paint j;
    public final RectF k;
    public final String l;
    public final /* synthetic */ TokenBalanceSheet m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TokenGaugeView(TokenBalanceSheet fc0Var, Activity activity) {
        super(activity);
        this.m = fc0Var;
        this.h = new Paint(1);
        Paint paint = new Paint(1);
        this.i = paint;
        Paint paint2 = new Paint(1);
        this.j = paint2;
        this.k = new RectF();
        Activity activity2 = fc0Var.b;
        this.l = activity2.getString(R.string.sh_ring_sub, Integer.valueOf(fc0Var.f));
        paint.setTypeface(FontResourcesCompat.a(activity2, R.font.oxanium_bold));
        paint.setTextSize(activity2.getResources().getDisplayMetrics().scaledDensity * 36.0f);
        Context context = fc0Var.c;
        paint.setColor(context.getColor(R.color.zy_text_hi));
        Paint.Align align = Paint.Align.CENTER;
        paint.setTextAlign(align);
        paint2.setTextSize(activity2.getResources().getDisplayMetrics().scaledDensity * 12.0f);
        paint2.setColor(context.getColor(R.color.zy_mc_dim));
        paint2.setTextAlign(align);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        RectF rectF;
        float width = getWidth() / 2.0f;
        TokenBalanceSheet fc0Var = this.m;
        int i = fc0Var.e;
        float f = fc0Var.d;
        float f2 = (4.0f * f) + width;
        RectF rectF2 = this.k;
        rectF2.set(width - width, f2 - width, width + width, f2 + width);
        Context context = fc0Var.c;
        int color = context.getColor(R.color.zy_lt_track);
        Paint paint = this.h;
        paint.setColor(color);
        canvas.drawOval(rectF2, paint);
        int i2 = fc0Var.f;
        float fMax = i2 > 0 ? Math.max(0.0f, Math.min(1.0f, i / i2)) : 1.0f;
        if (fMax > 0.0f) {
            paint.setColor(context.getColor(R.color.zy_lt_amber));
            rectF = rectF2;
            canvas.drawArc(rectF, -90.0f, fMax * 360.0f, true, paint);
        } else {
            rectF = rectF2;
        }
        paint.setColor(context.getColor(R.color.zy_lt_ring_in));
        canvas.drawCircle(width, f2, width - (10.0f * f), paint);
        paint.setColor(context.getColor(R.color.zy_lt_primary));
        float f3 = 1.5f * f;
        rectF.set(width - f3, 0.0f, f3 + width, 18.0f * f);
        float f4 = f * 2.0f;
        canvas.drawRoundRect(rectF, f4, f4, paint);
        Paint paint2 = this.i;
        Paint.FontMetrics fontMetrics = paint2.getFontMetrics();
        Paint paint3 = this.j;
        Paint.FontMetrics fontMetrics2 = paint3.getFontMetrics();
        float textSize = paint2.getTextSize();
        float f5 = f2 - ((((f * 2.0f) + textSize) + (fontMetrics2.descent - fontMetrics2.ascent)) / 2.0f);
        canvas.drawText(String.valueOf(i), width, ((textSize / 2.0f) + f5) - ((fontMetrics.ascent + fontMetrics.descent) / 2.0f), paint2);
        canvas.drawText(this.l, width, ((f * 2.0f) + (f5 + textSize)) - fontMetrics2.ascent, paint3);
    }
}
