package com.example.ui.zayon;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;

import com.example.R;

import com.example.ui.zayon.rg;
import com.example.ui.zayon.td1;
import com.example.ui.zayon.CustomViewStyleables;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/com/zayon/optimize/ui/LogoMarkView.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/com/zayon/optimize/ui/LogoMarkView.smali
 *
 * No decompilation error found: q/r polygon arrays, constructor attribute
 * indexes (getDimension(1), getFloat(0)), a([F) path building, onDraw bitmap
 * offsets, and the onSizeChanged colour selection (index 1 = k, others = j,
 * trailing alpha-128 paint uses k) were checked against the Smali.
 * Only the numeric colour ids were replaced by their named R constants
 * (0x7f0500f9 = zy_ice, 0x7f050071 = zy_accent, 0x7f050173 = zy_orb_glow).
 * Original field/method names are preserved. rg, td1 and CustomViewStyleables stay by reference.
 */
public class LogoMarkView extends View {
    public static final float[][] q = {new float[]{34.0f, 22.0f, 84.0f, 22.0f, 76.0f, 34.0f, 26.0f, 34.0f}, new float[]{62.0f, 40.0f, 74.0f, 40.0f, 44.0f, 62.0f, 32.0f, 62.0f}, new float[]{14.0f, 68.0f, 64.0f, 68.0f, 56.0f, 80.0f, 6.0f, 80.0f}};
    public static final float[][] r = {new float[]{70.0f, 68.0f, 82.0f, 68.0f, 74.0f, 80.0f, 62.0f, 80.0f}, new float[]{88.0f, 22.0f, 94.0f, 22.0f, 86.0f, 34.0f, 80.0f, 34.0f}};
    public final float h;
    public final float i;
    public final int j;
    public final int k;
    public final Paint l;
    public Bitmap m;
    public Bitmap n;
    public final int[] o;
    public float p;

    public LogoMarkView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.l = new Paint(2);
        this.o = new int[2];
        float f = getResources().getDisplayMetrics().density;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, CustomViewStyleables.c);
        this.h = typedArrayObtainStyledAttributes.getDimension(1, f * 6.0f);
        this.i = typedArrayObtainStyledAttributes.getFloat(0, 0.6f);
        typedArrayObtainStyledAttributes.recycle();
        this.j = context.getColor(com.example.R.color.zy_ice);
        this.k = context.getColor(com.example.R.color.zy_accent);
    }

    public static Path a(float[] fArr) {
        Path path = new Path();
        path.moveTo(fArr[0], fArr[1]);
        for (int i = 2; i < fArr.length; i += 2) {
            path.lineTo(fArr[i], fArr[i + 1]);
        }
        path.close();
        return path;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.m == null) {
            return;
        }
        Bitmap bitmap = this.n;
        if (bitmap != null) {
            float f = this.p;
            int[] iArr = this.o;
            canvas.drawBitmap(bitmap, (-f) + iArr[0], (-f) + iArr[1], this.l);
        }
        Bitmap bitmap2 = this.m;
        float f2 = this.p;
        canvas.drawBitmap(bitmap2, -f2, -f2, (Paint) null);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        int i5;
        super.onSizeChanged(i, i2, i3, i4);
        if (i <= 0 || i2 <= 0) {
            return;
        }
        float f = this.h / 2.0f;
        float fCeil = ((float) Math.ceil(3.0f * f)) + 2.0f;
        this.p = fCeil;
        float f2 = i;
        float f3 = i2;
        this.m = Bitmap.createBitmap((int) ((fCeil * 2.0f) + f2), (int) ((fCeil * 2.0f) + f3), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(this.m);
        float f4 = this.p;
        canvas.translate(f4, f4);
        canvas.scale(f2 / 100.0f, f3 / 100.0f);
        Paint paint = new Paint(1);
        int i6 = 0;
        while (true) {
            i5 = this.k;
            if (i6 >= 3) {
                break;
            }
            if (i6 != 1) {
                i5 = this.j;
            }
            paint.setColor(i5);
            canvas.drawPath(a(q[i6]), paint);
            i6++;
        }
        paint.setColor(rg.h(i5, 128));
        for (int i7 = 0; i7 < 2; i7++) {
            canvas.drawPath(a(r[i7]), paint);
        }
        this.n = null;
        float f5 = this.i;
        if (f5 <= 0.0f || f <= 0.0f) {
            return;
        }
        Paint paint2 = new Paint();
        paint2.setMaskFilter(td1.c(f));
        this.n = this.m.extractAlpha(paint2, this.o);
        int color = getContext().getColor(com.example.R.color.zy_orb_glow);
        this.l.setColor(rg.h(color, Math.round(f5 * Color.alpha(color))));
    }

    public LogoMarkView(Context context) {
        this(context, null);
    }
}
