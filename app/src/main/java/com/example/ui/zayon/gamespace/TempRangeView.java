package com.example.ui.zayon.gamespace;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import com.example.R;

/*
 * Copiado de APP-Guarly com/zayon/optimize/ui/gamespace/TempRangeView.java.
 */
public class TempRangeView extends View {
    public static final /* synthetic */ int C = 0;
    public ValueAnimator A;
    public ValueAnimator B;
    public final float h;
    public final Paint i;
    public final Paint j;
    public final Paint k;
    public final Paint l;
    public final Paint m;
    public final RectF n;
    public final int o;
    public final int p;
    public final int q;
    public final int r;
    public final int s;
    public float t;
    public float u;
    public float v;
    public float w;
    public float x;
    public float y;
    public int z;

    public TempRangeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new Paint(1);
        Paint paint2 = new Paint(1);
        this.k = paint2;
        this.l = new Paint(1);
        Paint paint3 = new Paint(1);
        this.m = paint3;
        this.n = new RectF();
        this.t = Float.NaN;
        float f = getResources().getDisplayMetrics().density;
        this.h = f;
        setLayerType(1, null);
        int color = context.getColor(com.example.R.color.zy_pf_green);
        this.o = color;
        this.p = context.getColor(com.example.R.color.zy_pf_warm);
        this.q = context.getColor(com.example.R.color.zy_pf_hot);
        this.r = context.getColor(com.example.R.color.zy_bt_band_0);
        this.s = context.getColor(com.example.R.color.zy_bt_band_1);
        paint.setAlpha(56);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(f);
        paint2.setColor(context.getColor(com.example.R.color.zy_bt_band_bd));
        paint3.setMaskFilter(new BlurMaskFilter(f * 4.0f, BlurMaskFilter.Blur.NORMAL));
        this.z = color;
    }

    public static float a(float f) {
        return Math.max(0.0f, Math.min(1.0f, (f - 30.0f) / 20.0f));
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        ValueAnimator valueAnimator = this.A;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.B;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float width = getWidth();
        if (width <= 0.0f) {
            return;
        }
        float f = this.h;
        RectF rectF = this.n;
        rectF.set(0.0f, 9.0f * f, width, 17.0f * f);
        int iSave = canvas.save();
        Path path = new Path();
        path.addRoundRect(rectF, f * 4.0f, 4.0f * f, Path.Direction.CW);
        canvas.clipPath(path);
        int i = this.o;
        Paint paint = this.i;
        paint.setColor(i);
        paint.setAlpha(56);
        float f2 = 0.5f * width;
        canvas.drawRect(0.0f, rectF.top, f2, rectF.bottom, paint);
        paint.setColor(this.p);
        paint.setAlpha(56);
        float f3 = width * 0.75f;
        canvas.drawRect(f2, rectF.top, f3, rectF.bottom, paint);
        paint.setColor(this.q);
        paint.setAlpha(56);
        canvas.drawRect(f3, rectF.top, width, rectF.bottom, paint);
        canvas.restoreToCount(iSave);
        if (Float.isNaN(this.t)) {
            return;
        }
        float f4 = this.t;
        float f5 = width * f4;
        float fMax = Math.max(f * 2.0f, (this.u - f4) * width);
        rectF.set(f5, 7.0f * f, f5 + fMax, 19.0f * f);
        LinearGradient linearGradient = new LinearGradient(rectF.left, 0.0f, rectF.right, 0.0f, this.r, this.s, Shader.TileMode.CLAMP);
        Paint paint2 = this.j;
        paint2.setShader(linearGradient);
        float fMin = Math.min(6.0f * f, fMax / 2.0f);
        canvas.drawRoundRect(rectF, fMin, fMin, paint2);
        rectF.inset(f / 2.0f, f / 2.0f);
        canvas.drawRoundRect(rectF, fMin, fMin, this.k);
        float f6 = width * this.v;
        rectF.set(f6 - (f * 2.0f), 0.0f, (f * 2.0f) + f6, 26.0f * f);
        int i2 = this.z;
        Paint paint3 = this.m;
        paint3.setColor(i2);
        canvas.drawRoundRect(rectF, f * 2.0f, f * 2.0f, paint3);
        int i3 = this.z;
        Paint paint4 = this.l;
        paint4.setColor(i3);
        canvas.drawRoundRect(rectF, f * 2.0f, f * 2.0f, paint4);
    }
}
