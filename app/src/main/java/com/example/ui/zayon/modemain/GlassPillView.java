package com.example.ui.zayon.modemain;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import android.widget.LinearLayout;
import com.example.R;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/com/zayon/optimize/ui/modemain/GlassPillView.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/com/zayon/optimize/ui/modemain/GlassPillView.smali
 *
 * Numeric color ids 2131034327/744 replaced by com.example.R.color.zy_glass_bg and
 * com.example.R.color.zy_white_12 (verified via public.xml).
 */
public class GlassPillView extends LinearLayout {
    public final float h;
    public final Paint i;
    public final Paint j;
    public final Paint k;
    public final Path l;
    public final RectF m;

    public GlassPillView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint(1);
        this.i = paint;
        Paint paint2 = new Paint(1);
        this.j = paint2;
        this.k = new Paint(2);
        this.l = new Path();
        this.m = new RectF();
        float f = getResources().getDisplayMetrics().density;
        this.h = f;
        setWillNotDraw(false);
        paint.setColor(context.getColor(com.example.R.color.zy_glass_bg));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(f);
        paint2.setColor(context.getColor(com.example.R.color.zy_white_12));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        int width = getWidth();
        int height = getHeight();
        ViewParent parent = getParent();
        while (parent != null && !(parent instanceof PosterView)) {
            parent = parent.getParent();
        }
        PosterView posterView = (PosterView) parent;
        Bitmap bitmap = posterView == null ? null : posterView.i;
        RectF rectF = this.m;
        if (bitmap != null) {
            float translationX = 0.0f;
            float translationY = 0.0f;
            for (View view = this; view != posterView; view = (View) view.getParent()) {
                translationX += view.getTranslationX() + view.getLeft();
                translationY += view.getTranslationY() + view.getTop();
            }
            canvas.save();
            canvas.clipPath(this.l);
            float f = -translationX;
            float f2 = -translationY;
            rectF.set(f, f2, posterView.getWidth() + f, posterView.getHeight() + f2);
            canvas.drawBitmap(bitmap, (Rect) null, rectF, this.k);
            canvas.restore();
        }
        float f3 = width;
        float f4 = height;
        rectF.set(0.0f, 0.0f, f3, f4);
        float f5 = f4 / 2.0f;
        canvas.drawRoundRect(rectF, f5, f5, this.i);
        float f6 = this.h / 2.0f;
        rectF.set(f6, f6, f3 - f6, f4 - f6);
        float f7 = f5 - f6;
        canvas.drawRoundRect(rectF, f7, f7, this.j);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Path path = this.l;
        path.reset();
        float f = i2;
        RectF rectF = new RectF(0.0f, 0.0f, i, f);
        float f2 = f / 2.0f;
        path.addRoundRect(rectF, f2, f2, Path.Direction.CW);
    }
}
