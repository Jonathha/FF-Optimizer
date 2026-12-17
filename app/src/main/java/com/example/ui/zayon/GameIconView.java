package com.example.ui.zayon;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import com.example.ui.zayon.hd;
import com.example.ui.zayon.pj;
import com.example.ui.zayon.td1;
import com.example.ui.zayon.CustomViewStyleables;
import java.util.HashMap;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/com/zayon/optimize/ui/GameIconView.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/com/zayon/optimize/ui/GameIconView.smali
 *
 * No decompilation error found: constructor attribute indexes (1,3,2 dimensions,
 * 0 boolean), shadow-bitmap cache key / size / clipOutPath / blur rect in a(II),
 * the 0x66 alpha colour in b(Bitmap,int), shader matrix and 145-degree gradient
 * in c(II), saveLayerAlpha bounds in onDraw and onSetAlpha were checked against
 * the Smali. Original field/method names are preserved. hd, pj, td1 and CustomViewStyleables stay
 * by reference.
 */
public class GameIconView extends View {
    public static final HashMap u = new HashMap();
    public final float h;
    public final float i;
    public final float j;
    public final boolean k;
    public Bitmap l;
    public int m;
    public Bitmap n;
    public float o;
    public final Paint p;
    public final Paint q;
    public final Paint r;
    public final Matrix s;
    public final RectF t;

    public GameIconView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint(0);
        this.p = paint;
        this.q = new Paint(3);
        this.r = new Paint(1);
        this.s = new Matrix();
        this.t = new RectF();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, CustomViewStyleables.b);
        this.h = typedArrayObtainStyledAttributes.getDimension(1, 0.0f);
        this.i = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        this.j = typedArrayObtainStyledAttributes.getDimension(2, 0.0f);
        this.k = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        paint.setFilterBitmap(false);
    }

    public final void a(int i, int i2) {
        this.n = null;
        if (i <= 0 || i2 <= 0) {
            return;
        }
        float f = this.j;
        if (f <= 0.0f || this.l == null) {
            return;
        }
        float f2 = f / 2.0f;
        float f3 = this.i;
        float fCeil = ((float) Math.ceil(Math.abs(f3) + (3.0f * f2))) + 2.0f;
        this.o = -fCeil;
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append("|");
        sb.append(i2);
        sb.append("|");
        float f4 = this.h;
        sb.append(f4);
        sb.append("|");
        sb.append(f3);
        sb.append("|");
        sb.append(f);
        String string = sb.toString();
        HashMap map = u;
        Bitmap bitmap = (Bitmap) map.get(string);
        this.n = bitmap;
        if (bitmap != null) {
            return;
        }
        float f5 = i;
        float f6 = 2.0f * fCeil;
        float f7 = i2;
        this.n = Bitmap.createBitmap((int) (f5 + f6), (int) (f6 + f7), Bitmap.Config.ALPHA_8);
        Canvas canvas = new Canvas(this.n);
        Path path = new Path();
        float f8 = f5 + fCeil;
        float f9 = f7 + fCeil;
        path.addRoundRect(new RectF(fCeil, fCeil, f8, f9), f4, f4, Path.Direction.CW);
        canvas.clipOutPath(path);
        Paint paint = new Paint(1);
        paint.setMaskFilter(td1.c(f2));
        canvas.drawRoundRect(new RectF(fCeil, fCeil + f3, f8, f9 + f3), f4, f4, paint);
        if (map.size() >= 8) {
            map.clear();
        }
        map.put(string, this.n);
    }

    public final void b(Bitmap bitmap, int i) {
        this.l = bitmap;
        this.m = i;
        this.p.setColor((Math.round(102.0f) << 24) | (i & 16777215));
        c(getWidth(), getHeight());
        if (this.n == null) {
            a(getWidth(), getHeight());
        }
        invalidate();
    }

    public final void c(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        if (this.l != null) {
            Bitmap bitmap = this.l;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
            float f = i;
            float f2 = i2;
            float fMax = Math.max(f / this.l.getWidth(), f2 / this.l.getHeight());
            Matrix matrix = this.s;
            matrix.setScale(fMax, fMax);
            matrix.postTranslate(pj.b(this.l.getWidth(), fMax, f, 2.0f), pj.b(this.l.getHeight(), fMax, f2, 2.0f));
            bitmapShader.setLocalMatrix(matrix);
            this.q.setShader(bitmapShader);
        }
        if (this.k) {
            double radians = Math.toRadians(145.0d);
            float fSin = (float) Math.sin(radians);
            float f3 = (float) (-Math.cos(radians));
            float f4 = i;
            float f5 = i2;
            float fAbs = Math.abs(f5 * f3) + Math.abs(f4 * fSin);
            float f6 = f4 / 2.0f;
            float f7 = (fSin * fAbs) / 2.0f;
            float f8 = f5 / 2.0f;
            float f9 = (f3 * fAbs) / 2.0f;
            this.r.setShader(new LinearGradient(f6 - f7, f8 - f9, f6 + f7, f8 + f9, hd.o(this.m, 0.25f), hd.o(this.m, -0.4f), Shader.TileMode.CLAMP));
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        int iSaveLayerAlpha;
        if (this.l == null) {
            return;
        }
        int iRound = Math.round(getAlpha() * 255.0f);
        if (iRound >= 255) {
            canvas2 = canvas;
            iSaveLayerAlpha = -1;
        } else {
            if (iRound == 0) {
                return;
            }
            float f = -this.o;
            float f2 = -f;
            canvas2 = canvas;
            iSaveLayerAlpha = canvas2.saveLayerAlpha(f2, f2, getWidth() + f, getHeight() + f, iRound);
        }
        Bitmap bitmap = this.n;
        if (bitmap != null) {
            float f3 = this.o;
            canvas2.drawBitmap(bitmap, f3, f3, this.p);
        }
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.t;
        rectF.set(0.0f, 0.0f, width, height);
        boolean z = this.k;
        float f4 = this.h;
        if (z) {
            canvas2.drawRoundRect(rectF, f4, f4, this.r);
        }
        canvas2.drawRoundRect(rectF, f4, f4, this.q);
        if (iSaveLayerAlpha >= 0) {
            canvas2.restoreToCount(iSaveLayerAlpha);
        }
    }

    @Override // android.view.View
    public final boolean onSetAlpha(int i) {
        return true;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        c(i, i2);
        a(i, i2);
    }
}
