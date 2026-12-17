package com.example.ui.zayon.gamespace;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.example.R;

/*
 * Copiado de APP-Guarly com/zayon/optimize/ui/gamespace/GfxSlider.java.
 */
public class GfxSlider extends View {
    public final float h;
    public final Paint i;
    public final Paint j;
    public final Paint k;
    public final Paint l;
    public final RectF m;
    public float n;
    public float o;
    public float p;
    public float q;
    public GfxSliderListener r;
    public Runnable s;
    public final int t;
    public final int u;
    public final int v;
    public final int w;

    public GfxSlider(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint(1);
        this.i = paint;
        Paint paint2 = new Paint(1);
        this.j = paint2;
        Paint paint3 = new Paint(1);
        this.k = paint3;
        Paint paint4 = new Paint(1);
        this.l = paint4;
        this.m = new RectF();
        this.n = 0.0f;
        this.o = 1.0f;
        this.p = 0.1f;
        float f = getResources().getDisplayMetrics().density;
        this.h = f;
        paint.setColor(context.getColor(com.example.R.color.zy_white_10));
        int color = context.getColor(com.example.R.color.zy_accent);
        this.v = color;
        int color2 = context.getColor(com.example.R.color.zy_accent_fill);
        this.w = color2;
        this.t = context.getColor(com.example.R.color.zy_gold_fill);
        this.u = context.getColor(com.example.R.color.zy_gold_30);
        paint2.setColor(color2);
        paint3.setColor(context.getColor(com.example.R.color.zy_slider_thumb));
        paint4.setStyle(Paint.Style.STROKE);
        paint4.setStrokeWidth(f * 3.0f);
        paint4.setColor(color);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float width = getWidth();
        if (width <= 0.0f) {
            return;
        }
        float f = this.h;
        RectF rectF = this.m;
        rectF.set(0.0f, f * 8.0f, width, f * 14.0f);
        Paint paint = this.i;
        canvas.drawRoundRect(rectF, f * 3.0f, f * 3.0f, paint);
        if (this.s != null) {
            int color = paint.getColor();
            paint.setColor(this.u);
            canvas.drawRoundRect(rectF, f * 3.0f, f * 3.0f, paint);
            paint.setColor(color);
        }
        float f2 = this.o;
        float f3 = this.n;
        float f4 = width * (f2 > f3 ? (this.q - f3) / (f2 - f3) : 0.0f);
        if (f4 > 0.0f) {
            rectF.set(0.0f, 8.0f * f, f4, 14.0f * f);
            canvas.drawRoundRect(rectF, f * 3.0f, 3.0f * f, this.j);
        }
        float f5 = 11.0f * f;
        float f6 = 9.0f * f;
        canvas.drawCircle(f4, f5, f6, this.k);
        canvas.drawCircle(f4, f5, f6 - (f * 1.5f), this.l);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (isEnabled()) {
            int actionMasked = motionEvent.getActionMasked();
            Runnable runnable = this.s;
            if (runnable == null) {
                if (actionMasked == 0) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                if (actionMasked == 0 || actionMasked == 2 || actionMasked == 1) {
                    float fMax = getWidth() > 0 ? Math.max(0.0f, Math.min(1.0f, motionEvent.getX() / getWidth())) : 0.0f;
                    float f = this.n;
                    float fRound = Math.round(((Math.round(((this.o - f) * fMax) / this.p) * this.p) + f) * 100.0f) / 100.0f;
                    boolean z = actionMasked == 1;
                    if (fRound != this.q || z) {
                        this.q = fRound;
                        invalidate();
                        GfxSliderListener listener = this.r;
                        if (listener != null) {
                            listener.a(this.q, z);
                        }
                    }
                    return true;
                } else if (actionMasked == 3) {
                    return true;
                }
            } else {
                if (actionMasked == 1) {
                    runnable.run();
                }
                if (actionMasked == 0 || actionMasked == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    public void setListener(GfxSliderListener listener) {
        this.r = listener;
    }

    public void setLocked(Runnable runnable) {
        this.s = runnable;
        int i = this.t;
        this.j.setColor(runnable != null ? i : this.w);
        if (runnable == null) {
            i = this.v;
        }
        this.l.setColor(i);
        invalidate();
    }

    public void setValue(float f) {
        this.q = Math.max(this.n, Math.min(this.o, f));
        invalidate();
    }
}
