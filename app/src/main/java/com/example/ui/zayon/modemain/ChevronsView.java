package com.example.ui.zayon.modemain;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import com.example.R;
import com.example.ui.zayon.pj;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/com/zayon/optimize/ui/modemain/ChevronsView.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/com/zayon/optimize/ui/modemain/ChevronsView.smali
 *
 * No decompilation error found. Numeric color id 2131034250 replaced by
 * com.example.R.color.zy_accent_fill (verified via public.xml). Name preserved.
 */
public class ChevronsView extends View {
    public final Paint h;
    public final Path[] i;
    public final float[] j;
    public final int k;

    public ChevronsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.h = new Paint(1);
        this.i = new Path[3];
        this.j = new float[]{0.3f, 0.3f, 0.3f};
        this.k = context.getColor(com.example.R.color.zy_accent_fill);
        for (int i = 0; i < 3; i++) {
            float f = i * 10;
            Path path = new Path();
            path.moveTo(f, 0.0f);
            float f2 = 6.0f + f;
            path.lineTo(f2, 0.0f);
            path.lineTo(14.0f + f, 10.0f);
            path.lineTo(f2, 20.0f);
            path.lineTo(f, 20.0f);
            path.lineTo(f + 8.0f, 10.0f);
            path.close();
            this.i[i] = path;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float fMin = Math.min(getWidth() / 34.0f, getHeight() / 20.0f);
        canvas.save();
        canvas.translate(pj.b(fMin, 34.0f, getWidth(), 2.0f), pj.b(fMin, 20.0f, getHeight(), 2.0f));
        canvas.scale(fMin, fMin);
        for (int i = 0; i < 3; i++) {
            int i2 = this.k;
            Paint paint = this.h;
            paint.setColor(i2);
            paint.setAlpha(Math.round(this.j[i] * 255.0f));
            canvas.drawPath(this.i[i], paint);
        }
        canvas.restore();
    }
}
