package com.example.ui.zayon.gamespace;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;

/*
 * Copiado de APP-Guarly com/zayon/optimize/ui/gamespace/SatPreviewView.java.
 */
public class SatPreviewView extends View {
    public static final int[] l = {-3910321, -3564974, -10768781, -10707006, -7704636};
    public final float h;
    public final Paint i;
    public final ColorMatrix j;
    public final RectF k;

    public SatPreviewView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = new Paint(1);
        this.j = new ColorMatrix();
        this.k = new RectF();
        this.h = getResources().getDisplayMetrics().density;
        setSaturation(1.0f);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.k;
        rectF.set(0.0f, 0.0f, width, height);
        float f = this.h;
        canvas.drawRoundRect(rectF, f * 5.0f, f * 5.0f, this.i);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.i.setShader(new LinearGradient(0.0f, 0.0f, i, 0.0f, l, (float[]) null, Shader.TileMode.CLAMP));
    }

    public void setSaturation(float f) {
        ColorMatrix colorMatrix = this.j;
        colorMatrix.setSaturation(f);
        this.i.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        invalidate();
    }
}
