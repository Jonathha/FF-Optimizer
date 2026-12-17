package com.example.ui.zayon.gamespace;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.example.R;

/*
 * Copiado de APP-Guarly com/zayon/optimize/ui/gamespace/PerfGraphView.java.
 */
public class PerfGraphView extends View {
    public final float h;
    public final Paint i;
    public final Paint j;
    public final Paint k;
    public final Paint l;
    public final Path m;
    public final Path n;
    public final Path o;
    public final RectF p;
    public int[] q;
    public int r;
    public float s;

    public PerfGraphView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint(1);
        this.i = paint;
        Paint paint2 = new Paint();
        this.j = paint2;
        Paint paint3 = new Paint(1);
        this.k = paint3;
        this.l = new Paint(1);
        this.m = new Path();
        this.n = new Path();
        this.o = new Path();
        this.p = new RectF();
        this.q = new int[0];
        this.s = 100.0f;
        float f = getResources().getDisplayMetrics().density;
        this.h = f;
        paint.setColor(context.getColor(com.example.R.color.zy_black_25));
        paint2.setColor(context.getColor(com.example.R.color.zy_white_05));
        paint2.setStrokeWidth(Math.max(1.0f, 0.5f * f));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(f * 2.0f);
        paint3.setStrokeJoin(Paint.Join.ROUND);
        paint3.setStrokeCap(Paint.Cap.ROUND);
    }

    public final void a(int[] iArr, int i, float f, int i2, int i3) {
        this.q = iArr;
        this.r = Math.min(i, 60);
        this.s = f;
        this.k.setColor(i2);
        this.l.setColor(i3);
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        float f = this.h * 10.0f;
        canvas.drawRoundRect(this.p, f, f, this.i);
        int iSave = canvas.save();
        canvas.clipPath(this.o);
        float[] fArr = {0.27f, 0.5f, 0.73f};
        for (int i = 0; i < 3; i++) {
            float f2 = height * fArr[i];
            canvas.drawLine(0.0f, f2, width, f2, this.j);
        }
        if (this.r >= 2 && this.q.length >= 60) {
            Path path = this.m;
            path.rewind();
            Path path2 = this.n;
            path2.rewind();
            float f3 = width / 59.0f;
            int i2 = 60 - this.r;
            int i3 = i2;
            float f4 = 0.0f;
            float f5 = 0.0f;
            while (i3 < 60) {
                float f6 = i3 * f3;
                float fMax = (0.96f - ((Math.max(0.0f, Math.min(this.q[i3], this.s)) / this.s) * 0.9f)) * height;
                if (i3 == i2) {
                    path.moveTo(f6, fMax);
                    path2.moveTo(f6, fMax);
                    f5 = f6;
                } else {
                    path.lineTo(f6, fMax);
                    path2.lineTo(f6, fMax);
                }
                i3++;
                f4 = f6;
            }
            float f7 = height;
            path2.lineTo(f4, f7);
            path2.lineTo(f5, f7);
            path2.close();
            canvas.drawPath(path2, this.l);
            canvas.drawPath(path, this.k);
        }
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        RectF rectF = this.p;
        rectF.set(0.0f, 0.0f, i, i2);
        Path path = this.o;
        path.reset();
        float f = this.h;
        path.addRoundRect(rectF, f * 10.0f, f * 10.0f, Path.Direction.CW);
    }
}
