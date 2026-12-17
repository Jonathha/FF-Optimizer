package com.zayon.optimize.ui.gamelab;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;

import com.example.R;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/com/zayon/optimize/ui/gamelab/ScoreRingView.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/com/zayon/optimize/ui/gamelab/ScoreRingView.smali
 *
 * Only the numeric colour ids were replaced by their named R constants.
 * Original field/method names are preserved.
 */
public class ScoreRingView extends View {

    public final Paint h;
    public final Paint i;
    public final Paint j;
    public final RectF k;
    public float l;

    public ScoreRingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint(1);
        this.h = paint;
        Paint paint2 = new Paint(1);
        this.i = paint2;
        Paint paint3 = new Paint(1);
        this.j = paint3;
        this.k = new RectF();
        paint.setColor(context.getColor(R.color.zy_gl_orb));
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint2.setColor(context.getColor(R.color.zy_accent_12));
        paint3.setStyle(style);
        paint3.setStrokeCap(Paint.Cap.ROUND);
    }

    public final void a(int i, float f) {
        this.l = Math.max(0.0f, Math.min(1.0f, f));
        this.j.setColor(i);
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float fMin = Math.min(getWidth(), getHeight()) / 160.0f;
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float f = 68.0f * fMin;
        float f2 = fMin * 10.0f;
        Paint paint = this.i;
        paint.setStrokeWidth(f2);
        Paint paint2 = this.j;
        paint2.setStrokeWidth(f2);
        canvas.drawCircle(width, height, f, this.h);
        canvas.drawCircle(width, height, f, paint);
        if (this.l > 0.0f) {
            RectF rectF = this.k;
            rectF.set(width - f, height - f, width + f, height + f);
            canvas.drawArc(rectF, -90.0f, this.l * 360.0f, false, paint2);
        }
    }
}
