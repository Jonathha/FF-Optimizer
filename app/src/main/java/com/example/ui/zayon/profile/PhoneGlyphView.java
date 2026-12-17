package com.example.ui.zayon.profile;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import com.example.R;
import com.example.ui.zayon.rg;
import com.example.ui.zayon.td1;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/com/zayon/optimize/ui/profile/PhoneGlyphView.java
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/com/zayon/optimize/ui/profile/PhoneGlyphView.smali
 */
public class PhoneGlyphView extends View {
    public Bitmap h;
    public float i;

    public PhoneGlyphView(Context context, AttributeSet attributeSet) {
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
        int color = getContext().getColor(com.example.R.color.zy_accent);
        int color2 = getContext().getColor(com.example.R.color.zy_ice);
        float f2 = (10.0f * f) / 2.0f;
        float f3 = 6.0f * f;
        float fCeil = ((float) Math.ceil(3.0f * f2)) + 2.0f;
        this.i = fCeil;
        float f4 = i;
        float f5 = i2;
        this.h = Bitmap.createBitmap((int) ((fCeil * 2.0f) + f4), (int) ((fCeil * 2.0f) + f5), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(this.h);
        float f6 = this.i;
        canvas.translate(f6, f6);
        float f7 = 1.5f * f;
        RectF rectF = new RectF(0.0f, 0.0f, f4, f5);
        Path path = new Path();
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, f3, f3, direction);
        canvas.save();
        canvas.clipOutPath(path);
        Paint paint = new Paint(1);
        int color3 = getContext().getColor(com.example.R.color.zy_orb_glow);
        paint.setColor(rg.h(color3, Math.round(Color.alpha(color3) * 0.45f)));
        paint.setMaskFilter(td1.c(f2));
        canvas.drawPath(path, paint);
        canvas.restore();
        double radians = Math.toRadians(170.0d);
        float fSin = (float) Math.sin(radians);
        float f8 = (float) (-Math.cos(radians));
        float fAbs = Math.abs(f5 * f8) + Math.abs(f4 * fSin);
        Paint paint2 = new Paint(1);
        int iH = rg.h(color, Math.round(89.25f));
        int iH2 = rg.h(color, Math.round(15.299999f));
        float f9 = f4 / 2.0f;
        float f10 = (fSin * fAbs) / 2.0f;
        float f11 = f5 / 2.0f;
        float f12 = (fAbs * f8) / 2.0f;
        paint2.setShader(new LinearGradient(f9 - f10, f11 - f12, f9 + f10, f11 + f12, new int[]{iH, iH2, iH2}, new float[]{0.0f, 0.6f, 1.0f}, Shader.TileMode.CLAMP));
        canvas.drawPath(path, paint2);
        float f13 = f5 - f7;
        RectF rectF2 = new RectF(f7, f7, f4 - f7, f13);
        Path path2 = new Path();
        float f14 = f3 - f7;
        path2.addRoundRect(rectF2, f14, f14, direction);
        canvas.save();
        canvas.clipPath(path2);
        Path path3 = new Path();
        path3.setFillType(Path.FillType.EVEN_ODD);
        float f15 = this.i;
        path3.addRect(-f15, -f15, f4 + f15, f5 + f15, direction);
        path3.addRoundRect(rectF2, f14, f14, direction);
        Paint paint3 = new Paint(1);
        paint3.setColor(rg.h(color, Math.round(63.75f)));
        paint3.setMaskFilter(td1.c(f3 / 2.0f));
        canvas.drawPath(path3, paint3);
        canvas.restore();
        Paint paint4 = new Paint(1);
        paint4.setStyle(Paint.Style.STROKE);
        paint4.setStrokeWidth(f7);
        paint4.setColor(color);
        float f16 = f7 / 2.0f;
        float f17 = f3 - f16;
        canvas.drawRoundRect(new RectF(f16, f16, f4 - f16, f5 - f16), f17, f17, paint4);
        Paint paint5 = new Paint(1);
        paint5.setColor(color2);
        float f18 = 2.5f * f;
        float f19 = f * 2.0f;
        canvas.drawCircle(f9, f7 + f18 + f19, f19, paint5);
        Paint paint6 = new Paint(1);
        paint6.setColor(getContext().getColor(com.example.R.color.zy_halo_70));
        float f20 = f13 - f18;
        float f21 = 4.0f * f;
        canvas.drawRoundRect(new RectF(f9 - f21, f20 - f7, f9 + f21, f20), f, f, paint6);
    }
}
