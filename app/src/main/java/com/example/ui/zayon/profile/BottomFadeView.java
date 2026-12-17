package com.example.ui.zayon.profile;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import com.example.R;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/com/zayon/optimize/ui/profile/BottomFadeView.java
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/com/zayon/optimize/ui/profile/BottomFadeView.smali
 */
public class BottomFadeView extends View {
    public final Paint h;

    public BottomFadeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.h = new Paint();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.h);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int color = getContext().getColor(com.example.R.color.zy_profile_fade);
        this.h.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, i2, new int[]{16777215 & color, color, color}, new float[]{0.0f, 0.6f, 1.0f}, Shader.TileMode.CLAMP));
    }
}
