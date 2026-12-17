package com.example.ui.zayon.modemain;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.example.R;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/com/zayon/optimize/ui/modemain/SheetPanel.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/com/zayon/optimize/ui/modemain/SheetPanel.smali
 *
 * Numeric color ids 2131034676/237 replaced by com.example.R.color.zy_sheet and
 * com.example.R.color.zy_accent_18 (verified via public.xml).
 */
public class SheetPanel extends LinearLayout {
    public final float h;
    public final Paint i;
    public final Paint j;
    public final Path k;
    public final Path l;
    public final Path m;

    public SheetPanel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint(1);
        this.i = paint;
        Paint paint2 = new Paint(1);
        this.j = paint2;
        this.k = new Path();
        this.l = new Path();
        this.m = new Path();
        float f = getResources().getDisplayMetrics().density;
        this.h = f;
        setWillNotDraw(false);
        paint.setColor(context.getColor(com.example.R.color.zy_sheet));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(f);
        paint2.setColor(context.getColor(com.example.R.color.zy_accent_18));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.l);
        super.dispatchDraw(canvas);
        canvas.restore();
        canvas.drawPath(this.m, this.j);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawPath(this.k, this.i);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float f = this.h;
        float f2 = 32.0f * f;
        Path path = this.k;
        path.reset();
        float f3 = i;
        float f4 = i2;
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(new RectF(0.0f, 0.0f, f3, f4), new float[]{f2, f2, f2, f2, 0.0f, 0.0f, 0.0f, 0.0f}, direction);
        float f5 = f2 - f;
        Path path2 = this.l;
        path2.reset();
        path2.addRoundRect(new RectF(0.0f, f, f3, f4), new float[]{f5, f5, f5, f5, 0.0f, 0.0f, 0.0f, 0.0f}, direction);
        float f6 = f / 2.0f;
        Path path3 = this.m;
        path3.reset();
        path3.moveTo(f6, f2);
        float f7 = (f2 - f6) * 2.0f;
        float f8 = f6 + f7;
        path3.arcTo(new RectF(f6, f6, f8, f8), 180.0f, 90.0f);
        path3.lineTo(f3 - f2, f6);
        float f9 = f3 - f6;
        path3.arcTo(new RectF(f9 - f7, f6, f9, f8), 270.0f, 90.0f);
    }
}
