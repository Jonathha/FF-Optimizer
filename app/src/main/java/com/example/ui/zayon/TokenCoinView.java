package com.example.ui.zayon;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;

import com.example.R;

import com.example.ui.zayon.kg1;
import com.example.ui.zayon.rg;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/com/zayon/optimize/ui/TokenCoinView.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/com/zayon/optimize/ui/TokenCoinView.smali
 *
 * No decompilation error found: density-based radii, bitmap size, drawable
 * bounds, the 1dp-offset shadow layer, the 0.35 alpha glow layer and the
 * recycle order were checked against the Smali. Only the numeric resource ids
 * were replaced by their named R constants (0x7f0700ec = drawable/ic_token_zayon,
 * 0x7f0500b7 = zy_coin_shadow, 0x7f050173 = zy_orb_glow). Original field names
 * are preserved. kg1 and rg stay by reference.
 */
public class TokenCoinView extends View {
    public Bitmap h;
    public float i;

    public TokenCoinView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Bitmap bitmap = this.h;
        if (bitmap != null) {
            float f = this.i;
            canvas.drawBitmap(bitmap, -f, -f, (Paint) null);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i <= 0 || i2 <= 0) {
            return;
        }
        float f = getResources().getDisplayMetrics().density;
        float f2 = (f * 3.0f) / 2.0f;
        float f3 = (5.0f * f) / 2.0f;
        float fCeil = ((float) Math.ceil(((f2 + f3) * 3.0f) + f)) + 2.0f;
        this.i = fCeil;
        float f4 = fCeil * 2.0f;
        int i5 = (int) (i + f4);
        int i6 = (int) (f4 + i2);
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i5, i6, config);
        Drawable drawable = getContext().getDrawable(com.example.R.drawable.ic_token_zayon);
        if (drawable == null) {
            return;
        }
        drawable.setBounds(Math.round(this.i), Math.round(this.i), Math.round(this.i) + i, Math.round(this.i) + i2);
        drawable.draw(new Canvas(bitmapCreateBitmap));
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(i5, i6, config);
        Canvas canvas = new Canvas(bitmapCreateBitmap2);
        Bitmap bitmapJ = kg1.j(bitmapCreateBitmap, f2, getContext().getColor(com.example.R.color.zy_coin_shadow));
        canvas.drawBitmap(bitmapJ, 0.0f, f * 1.0f, new Paint(2));
        bitmapJ.recycle();
        canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, (Paint) null);
        this.h = Bitmap.createBitmap(i5, i6, config);
        Canvas canvas2 = new Canvas(this.h);
        int color = getContext().getColor(com.example.R.color.zy_orb_glow);
        Bitmap bitmapJ2 = kg1.j(bitmapCreateBitmap2, f3, rg.h(color, Math.round(Color.alpha(color) * 0.35f)));
        canvas2.drawBitmap(bitmapJ2, 0.0f, 0.0f, new Paint(2));
        bitmapJ2.recycle();
        canvas2.drawBitmap(bitmapCreateBitmap2, 0.0f, 0.0f, (Paint) null);
        bitmapCreateBitmap.recycle();
        bitmapCreateBitmap2.recycle();
    }
}
