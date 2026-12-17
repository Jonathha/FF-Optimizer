package com.example.ui.zayon;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;

import com.example.R;

import com.example.ui.zayon.kg1;
import com.example.ui.zayon.rg;
import com.example.ui.zayon.td1;
import com.example.ui.zayon.CustomViewStyleables;

import java.util.HashMap;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/com/zayon/optimize/ui/OrbView.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/com/zayon/optimize/ui/OrbView.smali
 *
 * Differences from the JADX output, taken from the Smali:
 *  - Outer shadow condition: JADX reused one variable for "0.0f" and for the
 *    halo extent and printed "f8 > f15" (rim extent). The Smali compares
 *    r (outer alpha) against 0.0f, so the shadow is drawn whenever r > 0.
 *    The bitmap-size computation is unchanged: max(haloExtent, shadowExtent),
 *    where shadowExtent is 0 when r <= 0.
 *  - Synchronization: the Smali holds the HashMap monitor only around the cache
 *    lookup and around the final put; the drawing runs outside of it.
 * Only the numeric colour ids were replaced by their named R constants
 * (0x7f0500ed = zy_halo, 0x7f050173 = zy_orb_glow, 0x7f050172 = zy_orb).
 * Original field/method names are preserved. kg1, rg, td1 and CustomViewStyleables stay by reference.
 */
public class OrbView extends View {
    public static final HashMap x = new HashMap();
    public final float h;
    public final float i;
    public final float j;
    public final float k;
    public final float l;
    public final float m;
    public final float n;
    public final float o;
    public final float p;
    public final float q;
    public final float r;
    public final int s;
    public final int t;
    public final int u;
    public Bitmap v;
    public float w;

    public OrbView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        float f = getResources().getDisplayMetrics().density;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, CustomViewStyleables.d);
        float f2 = 10.0f * f;
        this.h = typedArrayObtainStyledAttributes.getDimension(2, f2);
        this.i = typedArrayObtainStyledAttributes.getFloat(0, 0.55f);
        this.j = typedArrayObtainStyledAttributes.getDimension(1, 8.0f * f);
        this.k = typedArrayObtainStyledAttributes.getDimension(10, 2.0f * f);
        this.l = typedArrayObtainStyledAttributes.getFloat(9, 0.9f);
        this.m = typedArrayObtainStyledAttributes.getDimension(5, f2);
        this.n = typedArrayObtainStyledAttributes.getDimension(4, 24.0f * f);
        this.o = typedArrayObtainStyledAttributes.getFloat(3, 0.18f);
        this.p = typedArrayObtainStyledAttributes.getDimension(8, (-4.0f) * f);
        this.q = typedArrayObtainStyledAttributes.getDimension(7, f * 18.0f);
        this.r = typedArrayObtainStyledAttributes.getFloat(6, 0.35f);
        typedArrayObtainStyledAttributes.recycle();
        this.s = context.getColor(com.example.R.color.zy_halo);
        this.t = context.getColor(com.example.R.color.zy_orb_glow);
        this.u = context.getColor(com.example.R.color.zy_orb);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Bitmap bitmap = this.v;
        if (bitmap != null) {
            float f = this.w;
            canvas.drawBitmap(bitmap, -f, -f, (Paint) null);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        float fAbs;
        float f;
        super.onSizeChanged(i, i2, i3, i4);
        if (i > 0) {
            String str = i + "|" + this.h + "|" + this.i + "|" + this.j + "|" + this.k + "|" + this.l + "|" + this.m + "|" + this.n + "|" + this.o + "|" + this.p + "|" + this.q + "|" + this.r + "|" + this.s + "|" + this.t + "|" + this.u;
            HashMap map = x;
            synchronized (map) {
                Object[] objArr = (Object[]) map.get(str);
                if (objArr != null) {
                    this.v = (Bitmap) objArr[0];
                    this.w = ((Float) objArr[1]).floatValue();
                    invalidate();
                    return;
                }
            }
            float f3 = this.k;
            float f4 = this.l;
            float f5 = this.o;
            int i5 = this.t;
            float f6 = this.p;
            float f7 = this.h;
            int i6 = this.s;
            float f8 = this.r;
            float f9 = i;
            float f10 = f9 / 2.0f;
            float f11 = this.j;
            float f12 = this.q / 2.0f;
            float f13 = this.n / 2.0f;
            float f14 = this.i;
            float f15 = 0.0f;
            float f16 = 0.0f;
            if (f14 > 0.0f) {
                f15 = (f11 * 3.0f) + f7;
            }
            if (f8 > 0.0f) {
                fAbs = (3.0f * f12) + Math.abs(f6);
            } else {
                fAbs = 0.0f;
            }
            float fCeil = ((float) Math.ceil(Math.max(f15, fAbs))) + 2.0f;
            this.w = fCeil;
            int iCeil = (int) Math.ceil((fCeil * 2.0f) + f9);
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            this.v = Bitmap.createBitmap(iCeil, iCeil, config);
            Canvas canvas = new Canvas(this.v);
            f = this.w + f10;
            if (f14 > 0.0f) {
                float f17 = iCeil;
                int iMax = Math.max(1, Math.round((f11 > 4.0f ? Math.max(0.25f, 2.0f / f11) : 1.0f) * f17));
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMax, iMax, config);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                float f18 = iMax;
                float f19 = f18 / f17;
                canvas2.scale(f19, f19);
                float f20 = f7 + f10;
                float fSqrt = (float) (((double) (f20 * 2.0f)) * Math.sqrt(1.25d));
                Paint paint = new Paint(1);
                paint.setShader(new RadialGradient(f, f - f20, fSqrt, new int[]{rg.h(i6, Math.round(Color.alpha(i6) * f14)), rg.h(i6, 0)}, new float[]{0.0f, 0.6f}, Shader.TileMode.CLAMP));
                canvas2.drawCircle(f, f, f20, paint);
                kg1.b(bitmapCreateBitmap, (f11 * f18) / f17);
                canvas.drawBitmap(bitmapCreateBitmap, (Rect) null, new RectF(0.0f, 0.0f, f17, f17), new Paint(2));
                bitmapCreateBitmap.recycle();
            }
            if (f8 > f16) {
                Paint paint2 = new Paint(1);
                paint2.setColor(rg.h(i5, Math.round(f8 * Color.alpha(i5))));
                paint2.setMaskFilter(td1.c(f12));
                canvas.drawCircle(f, f + f6, f10, paint2);
            }
            Paint paint3 = new Paint(1);
            paint3.setColor(this.u);
            canvas.drawCircle(f, f, f10, paint3);
            if (f5 > f16) {
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(iCeil, iCeil, config);
                Canvas canvas3 = new Canvas(bitmapCreateBitmap2);
                Path path = new Path();
                path.setFillType(Path.FillType.EVEN_ODD);
                float f21 = iCeil;
                Path.Direction direction = Path.Direction.CW;
                path.addRect(0.0f, 0.0f, f21, f21, direction);
                path.addCircle(f, this.m + f, f10, direction);
                Paint paint4 = new Paint(1);
                paint4.setColor(rg.h(i5, Math.round(Color.alpha(i5) * f5)));
                paint4.setMaskFilter(td1.c(f13));
                canvas3.drawPath(path, paint4);
                Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap(iCeil, iCeil, config);
                Paint paint5 = new Paint(1);
                paint5.setColor(-16777216);
                new Canvas(bitmapCreateBitmap3).drawCircle(f, f, f10, paint5);
                Paint paint6 = new Paint();
                paint6.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
                canvas3.drawBitmap(bitmapCreateBitmap3, 0.0f, 0.0f, paint6);
                canvas.drawBitmap(bitmapCreateBitmap2, 0.0f, 0.0f, (Paint) null);
                bitmapCreateBitmap2.recycle();
                bitmapCreateBitmap3.recycle();
            }
            if (f4 > f16 && f3 != f16) {
                Path path2 = new Path();
                Path.Direction direction2 = Path.Direction.CW;
                path2.addCircle(f, f, f10, direction2);
                Path path3 = new Path();
                path3.addCircle(f, f + f3, f10, direction2);
                path2.op(path3, Path.Op.DIFFERENCE);
                Paint paint7 = new Paint(1);
                paint7.setColor(rg.h(i6, Math.round(f4 * Color.alpha(i6))));
                canvas.drawPath(path2, paint7);
            }
            synchronized (map) {
                map.put(str, new Object[]{this.v, Float.valueOf(this.w)});
            }
        }
    }

    public OrbView(Context context) {
        this(context, null);
    }
}
