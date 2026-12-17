package com.example.ui.zayon.modemain;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.example.R;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/com/zayon/optimize/ui/modemain/PosterView.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/com/zayon/optimize/ui/modemain/PosterView.smali
 *
 * No decompilation error found. Numeric color ids 2131034678/77/76 replaced by
 * com.example.R.color.zy_sheet_20, com.example.R.color.zy_sheet_0, com.example.R.color.zy_sheet (verified via
 * public.xml). Name preserved.
 */
public class PosterView extends FrameLayout {
    public Bitmap h;
    public Bitmap i;
    public final Paint j;
    public final Paint k;
    public final RectF l;

    public PosterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.j = new Paint(2);
        this.k = new Paint();
        this.l = new RectF();
        setWillNotDraw(false);
        setClipChildren(false);
    }

    public static void a(ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            childAt.invalidate();
            if (childAt instanceof ViewGroup) {
                a((ViewGroup) childAt);
            }
        }
    }

    public static LinearGradient b(Context context, int i) {
        int color = context.getColor(com.example.R.color.zy_sheet_20);
        int color2 = context.getColor(com.example.R.color.zy_sheet_0);
        int color3 = context.getColor(com.example.R.color.zy_sheet);
        return new LinearGradient(0.0f, 0.0f, 0.0f, i, new int[]{color, color2, color3, color3}, new float[]{0.0f, 0.3f, 0.96f, 1.0f}, Shader.TileMode.CLAMP);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.h == null) {
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.k);
            return;
        }
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.l;
        rectF.set(0.0f, 0.0f, width, height);
        canvas.drawBitmap(this.h, (Rect) null, rectF, this.j);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.k.setShader(b(getContext(), i2));
    }
}
