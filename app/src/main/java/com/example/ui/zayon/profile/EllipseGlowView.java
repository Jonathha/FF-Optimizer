package com.example.ui.zayon.profile;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import com.example.R;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/com/zayon/optimize/ui/profile/EllipseGlowView.java
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/com/zayon/optimize/ui/profile/EllipseGlowView.smali
 */
public class EllipseGlowView extends View {
    public final Paint h;

    public EllipseGlowView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.h = new Paint(1);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawOval(0.0f, 0.0f, getWidth(), getHeight(), this.h);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i <= 0 || i2 <= 0) {
            return;
        }
        float f = i / 2.0f;
        float f2 = i2 / 2.0f;
        int color = getContext().getColor(com.example.R.color.zy_rglow_14);
        RadialGradient radialGradient = new RadialGradient(f, f2, f, new int[]{color, 16777215 & color}, (float[]) null, Shader.TileMode.CLAMP);
        Matrix matrix = new Matrix();
        matrix.setScale(1.0f, f2 / f, f, f2);
        radialGradient.setLocalMatrix(matrix);
        this.h.setShader(radialGradient);
    }
}
