package com.example.ui.zayon.gamespace;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import com.example.R;

/*
 * Copiado de APP-Guarly com/zayon/optimize/ui/gamespace/BatteryIconView.java.
 */
public class BatteryIconView extends View {
    public static final /* synthetic */ int u = 0;
    public final float h;
    public final Paint i;
    public final Paint j;
    public final Paint k;
    public final RectF l;
    public final Path m;
    public final Drawable n;
    public final int o;
    public final int p;
    public float q;
    public float r;
    public boolean s;
    public ValueAnimator t;

    public BatteryIconView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new Paint(1);
        Paint paint2 = new Paint(1);
        this.k = paint2;
        this.l = new RectF();
        this.m = new Path();
        float f = getResources().getDisplayMetrics().density;
        this.h = f;
        this.o = context.getColor(com.example.R.color.zy_pf_green);
        int color = context.getColor(com.example.R.color.zy_accent);
        this.p = context.getColor(com.example.R.color.zy_accent_fill);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(f * 2.5f);
        paint.setColor(color);
        paint2.setColor(color);
        Drawable drawableMutate = context.getDrawable(com.example.R.drawable.ic_bolt).mutate();
        this.n = drawableMutate;
        drawableMutate.setTint(context.getColor(com.example.R.color.zy_on_accent));
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        ValueAnimator valueAnimator = this.t;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f = this.h;
        float f2 = 74.0f * f;
        float f3 = 34.0f * f;
        float f4 = 2.5f * f;
        float f5 = f4 / 2.0f;
        float f6 = (f * 3.0f) + f4;
        float f7 = f2 - (f6 * 2.0f);
        float f8 = this.r;
        RectF rectF = this.l;
        if (f8 > 0.0f) {
            int i = this.s ? this.o : this.p;
            Paint paint = this.j;
            paint.setColor(i);
            rectF.set(f6, f6, (f7 * this.r) + f6, f3 - f6);
            canvas.drawRoundRect(rectF, f * 3.0f, f * 3.0f, paint);
        }
        rectF.set(f5, f5, f2 - f5, f3 - f5);
        float f9 = (f * 8.0f) - f5;
        canvas.drawRoundRect(rectF, f9, f9, this.i);
        float f10 = (f * 8.0f) + (f2 - f4);
        float f11 = (8.0f * f) + f4;
        float f12 = 3.0f * f;
        Path path = this.m;
        path.rewind();
        path.addRoundRect(new RectF(f10 - (5.0f * f), f11, f10, (13.0f * f) + f11), new float[]{0.0f, 0.0f, f12, f12, f12, f12, 0.0f, 0.0f}, Path.Direction.CW);
        canvas.drawPath(path, this.k);
        if (this.s) {
            int iRound = Math.round(f * 20.0f);
            int i2 = iRound / 2;
            int iRound2 = Math.round(f2 / 2.0f) - i2;
            int iRound3 = Math.round(f3 / 2.0f) - i2;
            Drawable drawable = this.n;
            drawable.setBounds(iRound2, iRound3, iRound2 + iRound, iRound + iRound3);
            drawable.draw(canvas);
        }
    }
}
