package com.example.ui.zayon.perm;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.example.R;
import com.example.ui.zayon.x5;

public class DashLineView extends View {
    public static final /* synthetic */ int l = 0;
    public final float h;
    public final Paint i;
    public float j;
    public ValueAnimator k;

    public DashLineView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint();
        this.i = paint;
        this.h = getResources().getDisplayMetrics().density;
        paint.setColor(context.getColor(com.example.R.color.zy_accent_60));
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        setRunning(false);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f = this.h;
        float f2 = 11.0f * f;
        float f3 = f * 6.0f;
        float width = getWidth();
        float height = getHeight();
        float f4 = (this.j * f2) - f2;
        canvas.save();
        canvas.clipRect(0.0f, 0.0f, width, height);
        for (float f5 = f4; f5 < width; f5 += f2) {
            canvas.drawRect(f5, 0.0f, f5 + f3, height, this.i);
        }
        canvas.restore();
    }

    public void setRunning(boolean z) {
        ValueAnimator valueAnimator;
        if (!z || this.k != null) {
            if (z || (valueAnimator = this.k) == null) {
                return;
            }
            valueAnimator.cancel();
            this.k = null;
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.k = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(600L);
        this.k.setRepeatCount(-1);
        this.k.setInterpolator(new LinearInterpolator());
        this.k.addUpdateListener(new x5(7, this));
        this.k.start();
    }
}
