package com.example.ui.zayon;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import com.example.ui.zayon.td1;
import com.example.ui.zayon.CustomViewStyleables;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/com/zayon/optimize/ui/BarView.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/com/zayon/optimize/ui/BarView.smali
 *
 * No decompilation error found: constructor attribute indexes, a(int,int)
 * bitmap/gradient construction, onDraw clip rectangles and the setFraction /
 * setReveal conditions were checked against the Smali. Names preserved.
 * td1 and CustomViewStyleables stay by reference.
 */
public class BarView extends View {
    public float h;
    public float i;
    public final int j;
    public final int k;
    public final int l;
    public final boolean m;
    public final boolean n;
    public final float o;
    public final float p;
    public final Paint q;
    public final RectF r;
    public Bitmap s;
    public float t;
    public float u;
    public float v;

    public BarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = 1.0f;
        Paint paint = new Paint(1);
        this.q = paint;
        this.r = new RectF();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, CustomViewStyleables.a);
        this.h = typedArrayObtainStyledAttributes.getFloat(5, 0.0f);
        int color = typedArrayObtainStyledAttributes.getColor(6, 0);
        this.j = typedArrayObtainStyledAttributes.getColor(3, 0);
        this.m = typedArrayObtainStyledAttributes.hasValue(4);
        this.k = typedArrayObtainStyledAttributes.getColor(4, 0);
        this.l = typedArrayObtainStyledAttributes.getColor(1, 0);
        this.o = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        this.p = typedArrayObtainStyledAttributes.getDimension(2, 0.0f);
        this.n = typedArrayObtainStyledAttributes.getBoolean(7, false);
        typedArrayObtainStyledAttributes.recycle();
        paint.setColor(color);
    }

    public final void a(int i, int i2) {
        this.s = null;
        if (i <= 0 || i2 <= 0) {
            return;
        }
        float f = this.h;
        if (f <= 0.0f) {
            return;
        }
        boolean z = this.n;
        float f2 = i;
        if (!z) {
            f2 *= f;
        }
        float f3 = i2;
        if (z) {
            f3 *= f;
        }
        float f4 = this.o / 2.0f;
        float fCeil = ((float) Math.ceil(3.0f * f4)) + 2.0f;
        this.t = fCeil;
        this.s = Bitmap.createBitmap((int) Math.ceil((fCeil * 2.0f) + f2), (int) Math.ceil((this.t * 2.0f) + f3), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(this.s);
        float fMin = Math.min(this.p, Math.min(f2, f3) / 2.0f);
        float f5 = this.t;
        RectF rectF = new RectF(f5, f5, f2 + f5, f5 + f3);
        int i3 = this.l;
        if ((i3 >>> 24) != 0 && f4 > 0.0f) {
            Paint paint = new Paint(1);
            paint.setColor(i3);
            paint.setMaskFilter(td1.c(f4));
            canvas.drawRoundRect(rectF, fMin, fMin, paint);
        }
        Paint paint2 = new Paint(1);
        if (this.m) {
            paint2.setShader(new LinearGradient(0.0f, rectF.top, 0.0f, rectF.bottom, this.k, this.j, Shader.TileMode.CLAMP));
        } else {
            paint2.setColor(this.j);
        }
        canvas.drawRoundRect(rectF, fMin, fMin, paint2);
        float f6 = this.t;
        this.u = -f6;
        this.v = (z ? i2 - f3 : 0.0f) - f6;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int width = getWidth();
        int height = getHeight();
        float fMin = Math.min(this.p, Math.min(width, height) / 2.0f);
        float f = width;
        float f2 = height;
        RectF rectF = this.r;
        rectF.set(0.0f, 0.0f, f, f2);
        canvas.drawRoundRect(rectF, fMin, fMin, this.q);
        Bitmap bitmap = this.s;
        if (bitmap != null) {
            float f3 = this.i;
            if (f3 <= 0.0f) {
                return;
            }
            if (f3 >= 1.0f) {
                canvas.drawBitmap(bitmap, this.u, this.v, (Paint) null);
                return;
            }
            int iSave = canvas.save();
            float f4 = this.t;
            if (this.n) {
                canvas.clipRect(-f4, f2 - ((this.h * f2) * this.i), f + f4, f2 + f4);
            } else {
                canvas.clipRect(-f4, -f4, f * this.h * this.i, f2 + f4);
            }
            canvas.drawBitmap(this.s, this.u, this.v, (Paint) null);
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        a(i, i2);
    }

    public void setFraction(float f) {
        if (f != this.h || (this.s == null && f > 0.0f)) {
            this.h = f;
            a(getWidth(), getHeight());
            invalidate();
        }
    }

    public void setReveal(float f) {
        float fMax = Math.max(0.0f, Math.min(1.0f, f));
        if (fMax == this.i) {
            return;
        }
        this.i = fMax;
        invalidate();
    }
}
