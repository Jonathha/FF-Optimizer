package com.example.ui.zayon;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import com.example.R;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/dw0.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/dw0.smali
 *
 * No decompilation error found. Root background gradient drawable used by HomeFragment.
 * Numeric color ids replaced by named R.color constants verified via
 * public.xml: zy_bg_0, zy_bg_1, zy_bg_2, zy_bg_glow_blue, zy_bg_glow_blue_0,
 * zy_bg_glow_accent, zy_accent_0. Name preserved.
 */
public final class RootBackgroundDrawable extends Drawable {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final Paint h = new Paint();
    public final Paint i = new Paint(1);
    public final Paint j = new Paint(1);
    public final RectF k = new RectF();
    public final RectF l = new RectF();

    public RootBackgroundDrawable(Context context) {
        this.a = context.getColor(com.example.R.color.zy_bg_0);
        this.b = context.getColor(com.example.R.color.zy_bg_1);
        this.c = context.getColor(com.example.R.color.zy_bg_2);
        this.d = context.getColor(com.example.R.color.zy_bg_glow_blue);
        this.e = context.getColor(com.example.R.color.zy_bg_glow_blue_0);
        this.f = context.getColor(com.example.R.color.zy_bg_glow_accent);
        this.g = context.getColor(com.example.R.color.zy_accent_0);
    }

    public static RadialGradient a(float f, float f2, float f3, float f4, int i, int i2, float f5) {
        RadialGradient radialGradient = new RadialGradient(f, f2, f3, new int[]{i, i2}, new float[]{0.0f, f5}, Shader.TileMode.CLAMP);
        Matrix matrix = new Matrix();
        matrix.setScale(1.0f, f4 / f3, f, f2);
        radialGradient.setLocalMatrix(matrix);
        return radialGradient;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.drawRect(getBounds(), this.h);
        canvas.drawRect(this.k, this.i);
        canvas.drawRect(this.l, this.j);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        float fWidth = rect.width();
        float fHeight = rect.height();
        if (fWidth <= 0.0f || fHeight <= 0.0f) {
            return;
        }
        this.h.setShader(new LinearGradient(0.0f, rect.top, 0.0f, rect.bottom, new int[]{this.a, this.b, this.c}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
        float f = fHeight * 0.55f;
        float f2 = fWidth * 0.6f;
        float f3 = fHeight * 0.24f;
        this.i.setShader(a(rect.left, rect.top + f, f2, f3, this.d, this.e, 0.7f));
        float f4 = fWidth * 0.7f;
        float f5 = fHeight * 0.28f;
        this.j.setShader(a(rect.right, rect.top, f4, f5, this.f, this.g, 0.65f));
        float f6 = rect.top + f;
        float f7 = rect.left;
        float f8 = f3 * 0.7f;
        this.k.set(f7, (f6 - f8) - 1.0f, (f2 * 0.7f) + f7 + 1.0f, f6 + f8 + 1.0f);
        float f9 = rect.right;
        float f10 = rect.top;
        this.l.set((f9 - (f4 * 0.65f)) - 1.0f, f10, f9, (f5 * 0.65f) + f10 + 1.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
