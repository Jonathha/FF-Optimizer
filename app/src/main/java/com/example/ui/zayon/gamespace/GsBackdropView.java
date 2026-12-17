package com.example.ui.zayon.gamespace;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import com.example.R;

/*
 * Copiado de APP-Guarly com/zayon/optimize/ui/gamespace/GsBackdropView.java.
 */
public class GsBackdropView extends View {
    public static final /* synthetic */ int s = 0;
    public final float h;
    public final Paint i;
    public final Paint j;
    public final Paint k;
    public final RectF l;
    public final int m;
    public final int n;
    public final int o;
    public final int p;
    public Bitmap q;
    public float r;

    public GsBackdropView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = new Paint();
        this.j = new Paint();
        Paint paint = new Paint(2);
        this.k = paint;
        this.l = new RectF();
        this.r = 1.0f;
        this.h = getResources().getDisplayMetrics().density;
        this.m = context.getColor(com.example.R.color.zy_bg_0);
        this.n = context.getColor(com.example.R.color.zy_bg_1);
        this.o = context.getColor(com.example.R.color.zy_bg_2);
        this.p = context.getColor(com.example.R.color.zy_accent_09);
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(1.4f);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        canvas.drawRect(0.0f, 0.0f, width, height, this.i);
        float f = this.r * 0.18f;
        if (this.q != null && f > 0.0f) {
            int iRound = Math.round(Math.min(1.0f, f) * 255.0f);
            Paint paint = this.k;
            paint.setAlpha(iRound);
            float f2 = this.h;
            RectF rectF = this.l;
            rectF.set(f2 * (-40.0f), (-40.0f) * f2, (f2 * 40.0f) + width, (f2 * 40.0f) + height);
            canvas.drawBitmap(this.q, (Rect) null, rectF, paint);
        }
        canvas.drawRect((width - ((0.6f * width) * 0.65f)) - 1.0f, 0.0f, width, (height * 0.5f * 0.65f) + 1.0f, this.j);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float f = i2;
        int i5 = this.n;
        int i6 = this.o;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.i.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, new int[]{this.m, i5, i6}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        float f2 = i;
        float fMax = Math.max(1.0f, 0.6f * f2);
        float fMax2 = Math.max(1.0f, f * 0.5f);
        int i7 = this.p;
        RadialGradient radialGradient = new RadialGradient(f2, 0.0f, fMax, new int[]{i7, 16777215 & i7}, new float[]{0.0f, 0.65f}, tileMode);
        Matrix matrix = new Matrix();
        matrix.setScale(1.0f, fMax2 / fMax, f2, 0.0f);
        radialGradient.setLocalMatrix(matrix);
        this.j.setShader(radialGradient);
    }

    public void setImage(Bitmap bitmap) {
        this.q = bitmap;
        invalidate();
    }

    public void setImageOpacity(float f) {
        this.r = f;
        invalidate();
    }

    public GsBackdropView(Context context) {
        this(context, null);
    }
}
