package com.zayon.optimize.ui.gamelab;

import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import com.example.R;
import com.example.ui.zayon.hd;
import com.example.ui.zayon.i1;
import com.example.ui.zayon.FontResourcesCompat;
import com.example.ui.zayon.AnimInterpolators;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/com/zayon/optimize/ui/gamelab/StepperView.java
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/com/zayon/optimize/ui/gamelab/StepperView.smali
 */
public class StepperView extends View {
    public static final /* synthetic */ int E = 0;
    public boolean A;
    public float B;
    public int C;
    public boolean D;
    public final String[] h;
    public final float i;
    public final Paint j;
    public final Paint k;
    public final Paint l;
    public final Paint m;
    public final Paint n;
    public final Paint o;
    public final Drawable p;
    public final int q;
    public final int r;
    public final int s;
    public final int t;
    public final int u;
    public final int v;
    public final int w;
    public final int x;
    public final int y;
    public int z;

    public StepperView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.j = new Paint(1);
        Paint paint = new Paint(1);
        this.k = paint;
        Paint paint2 = new Paint(1);
        this.l = paint2;
        Paint paint3 = new Paint(1);
        this.m = paint3;
        Paint paint4 = new Paint(1);
        this.n = paint4;
        Paint paint5 = new Paint(1);
        this.o = paint5;
        this.B = 1.0f;
        this.h = new String[]{
            context.getString(R.string.gl_step_measure),
            context.getString(R.string.gl_step_find),
            context.getString(R.string.gl_step_fix),
            context.getString(R.string.gl_step_remeasure)
        };
        float f = getResources().getDisplayMetrics().density;
        this.i = f;
        float f2 = getResources().getDisplayMetrics().scaledDensity;
        setLayerType(1, null);
        this.q = a(R.color.zy_accent);
        this.r = a(R.color.zy_accent_fill);
        this.s = a(R.color.zy_accent_16);
        this.t = a(R.color.zy_gl_orb);
        this.u = a(R.color.zy_white_15);
        this.v = a(R.color.zy_white_12);
        this.w = a(R.color.zy_text_dim);
        this.x = a(R.color.zy_text_hi);
        this.y = a(R.color.zy_on_accent);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.5f * f);
        paint2.setMaskFilter(new BlurMaskFilter(7.0f * f, BlurMaskFilter.Blur.OUTER));
        paint3.setStrokeWidth(f * 2.0f);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        paint4.setTypeface(FontResourcesCompat.a(context, R.font.oxanium_bold));
        paint4.setTextSize(13.0f * f2);
        Paint.Align align = Paint.Align.CENTER;
        paint4.setTextAlign(align);
        paint5.setTypeface(FontResourcesCompat.a(context, R.font.chakra_petch_semibold));
        paint5.setTextSize(f2 * 11.0f);
        paint5.setTextAlign(align);
        this.p = context.getDrawable(R.drawable.ic_check).mutate();
    }

    public static boolean b(int i, int i2, boolean z) {
        if (i2 <= i) {
            return z && i == 3;
        }
        return true;
    }

    public static boolean c(int i, int i2, boolean z) {
        return i2 == i && !b(i, i2, z);
    }

    public final int a(int i) {
        return getContext().getColor(i);
    }

    public final void d(int i, boolean z) {
        this.C = this.z;
        this.D = this.A;
        this.z = i;
        this.A = z;
        hd.t(0.0f, 1.0f, 350L, 0L, AnimInterpolators.h, new i1(21, this));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        int i;
        int i2;
        int i3;
        float width = getWidth() / 4.0f;
        float f = this.i;
        float f2 = f * 14.0f;
        int i4 = 0;
        while (i4 < 4) {
            float f3 = (width / 2.0f) + (i4 * width);
            int i5 = this.q;
            if (i4 > 0) {
                int i6 = this.C;
                int i7 = this.v;
                int i8 = i6 >= i4 ? i5 : i7;
                if (this.z >= i4) {
                    i7 = i5;
                }
                int iN = hd.n(this.B, i8, i7);
                Paint paint = this.m;
                paint.setColor(iN);
                float f4 = 22.0f * f;
                canvas2 = canvas;
                canvas2.drawLine((f3 - width) + f4, f2, f3 - f4, f2, paint);
            } else {
                canvas2 = canvas;
            }
            int i9 = this.C;
            boolean z = this.D;
            boolean zB = b(i4, i9, z);
            int i10 = this.t;
            int i11 = this.s;
            int i12 = this.r;
            if (zB) {
                i = i12;
            } else {
                i = c(i4, i9, z) ? i11 : i10;
            }
            int i13 = this.z;
            boolean z2 = this.A;
            if (b(i4, i13, z2)) {
                i10 = i12;
            } else if (c(i4, i13, z2)) {
                i10 = i11;
            }
            int iN2 = hd.n(this.B, i, i10);
            int i14 = this.C;
            boolean z3 = this.D;
            boolean zB2 = b(i4, i14, z3);
            int i15 = this.u;
            if (zB2) {
                i2 = i12;
            } else {
                i2 = c(i4, i14, z3) ? i5 : i15;
            }
            int i16 = this.z;
            boolean z4 = this.A;
            if (b(i4, i16, z4)) {
                i15 = i12;
            } else if (c(i4, i16, z4)) {
                i15 = i5;
            }
            int iN3 = hd.n(this.B, i2, i15);
            int i17 = this.C;
            boolean FloatTweenCallback = this.D;
            boolean zB3 = b(i4, i17, FloatTweenCallback);
            int i18 = this.y;
            int i19 = this.w;
            if (zB3) {
                i3 = i18;
            } else {
                i3 = c(i4, i17, FloatTweenCallback) ? i5 : i19;
            }
            int i20 = this.z;
            boolean z6 = this.A;
            if (b(i4, i20, z6)) {
                i5 = i18;
            } else if (!c(i4, i20, z6)) {
                i5 = i19;
            }
            int iN4 = hd.n(this.B, i3, i5);
            float f5 = (c(i4, this.C, this.D) ? 1.0f - this.B : 0.0f) + (c(i4, this.z, this.A) ? this.B : 0.0f);
            if (f5 > 0.0f) {
                Paint paint2 = this.l;
                paint2.setColor(i12);
                paint2.setAlpha(Math.round(f5 * 102.0f));
                canvas2.drawCircle(f3, f2, f2, paint2);
            }
            Paint paint3 = this.j;
            paint3.setColor(iN2);
            canvas2.drawCircle(f3, f2, f2, paint3);
            Paint paint4 = this.k;
            paint4.setColor(iN3);
            canvas2.drawCircle(f3, f2, f2 - (0.75f * f), paint4);
            if (b(i4, this.z, this.A)) {
                int iRound = Math.round(16.0f * f);
                Drawable drawable = this.p;
                drawable.setTint(iN4);
                float f6 = iRound / 2.0f;
                drawable.setBounds(Math.round(f3 - f6), Math.round(f2 - f6), Math.round(f3 + f6), Math.round(f6 + f2));
                drawable.draw(canvas2);
            } else {
                Paint paint5 = this.n;
                paint5.setColor(iN4);
                Paint.FontMetrics fontMetrics = paint5.getFontMetrics();
                canvas2.drawText(String.valueOf(i4 + 1), f3, f2 - ((fontMetrics.ascent + fontMetrics.descent) / 2.0f), paint5);
            }
            if (b(i4, this.z, this.A) || c(i4, this.z, this.A)) {
                i19 = this.x;
            }
            Paint paint6 = this.o;
            paint6.setColor(i19);
            canvas2.drawText(this.h[i4], f3, ((6.0f * f) + (28.0f * f)) - paint6.getFontMetrics().ascent, paint6);
            i4++;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        Paint.FontMetrics fontMetrics = this.o.getFontMetrics();
        float f = this.i;
        setMeasuredDimension(View.MeasureSpec.getSize(i), Math.round(((fontMetrics.descent - fontMetrics.ascent) * 1.25f) + (f * 6.0f) + (28.0f * f)));
    }
}
