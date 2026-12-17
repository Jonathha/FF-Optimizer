package com.example.ui.zayon;

import com.example.R;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Typeface;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/c1.smali */
public final class c1 {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public Object h;
    public final Object i;
    public Object j;
    public Object k;

    public c1(OverlayTheme ck0Var) {
        this.e = new Paint(1);
        Paint paint = new Paint(1);
        this.f = paint;
        this.g = new Paint(1);
        this.k = new Path();
        this.d = ck0Var;
        this.a = ck0Var.a.getString(com.example.R.string.tp_access_title);
        Context context = ck0Var.a;
        this.b = context.getString(com.example.R.string.tp_access_sub);
        this.c = context.getString(com.example.R.string.tp_access_btn);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.5f);
        Typeface typeface = ck0Var.p;
        this.h = OverlayTheme.l(typeface, 12.0f, 0.2f, ck0Var.F, 1.0f);
        this.i = OverlayTheme.l(ck0Var.j, 11.0f, 0.0f, ck0Var.v, 1.0f);
        this.j = OverlayTheme.l(typeface, 10.0f, 0.18f, ck0Var.y, 1.0f);
    }

    public static boolean c(float f, float f2, float f3, float f4) {
        return f >= f3 - 150.0f && f <= f3 + 150.0f && f2 >= f4 - 48.0f && f2 <= f4 + 48.0f;
    }

    public Path a(float f, float f2, float f3, float f4, float f5) {
        Path path = (Path) this.k;
        path.reset();
        path.moveTo(f + f5, f2);
        float f6 = f3 + f;
        path.lineTo(f6, f2);
        float f7 = f4 + f2;
        path.lineTo(f6, f7 - f5);
        path.lineTo(f6 - f5, f7);
        path.lineTo(f, f7);
        path.lineTo(f, f2 + f5);
        path.close();
        return path;
    }

    public void b(float f, float f2, Canvas canvas, boolean z) {
        String str = (String) this.c;
        Paint paint = (Paint) this.j;
        Paint paint2 = (Paint) this.g;
        Paint paint3 = (Paint) this.f;
        OverlayTheme ck0Var = (OverlayTheme) this.d;
        Paint paint4 = (Paint) this.e;
        float f3 = f - 150.0f;
        float f4 = f2 - 48.0f;
        int iSave = canvas.save();
        if (z) {
            canvas.scale(0.96f, 0.96f, f, f2);
        }
        int i = ck0Var.z;
        int i2 = ck0Var.F;
        paint4.setColor(i);
        canvas.drawPath(a(f3, f4, 300.0f, 96.0f, 14.0f), paint4);
        paint3.setColor(i2);
        canvas.drawPath(a(f3 + 0.75f, f4 + 0.75f, 298.5f, 94.5f, 13.25f), paint3);
        paint2.setColor(i2);
        OverlayTheme.i(canvas, "warning", f3 + 26.0f, f4 + 24.0f, 20.0f, paint2);
        Paint paint5 = (Paint) this.h;
        float f5 = f3 + 44.0f;
        OverlayTheme.d(canvas, paint5, (String) this.a, f5, OverlayTheme.c(paint5, true, f4 + 16.0f));
        Paint paint6 = (Paint) this.i;
        OverlayTheme.d(canvas, paint6, (String) this.b, f5, OverlayTheme.c(paint6, false, f4 + 36.0f));
        float fMeasureText = paint.measureText(str) + 24.0f;
        float f6 = ((f3 + 300.0f) - 14.0f) - fMeasureText;
        float f7 = ((f4 + 96.0f) - 14.0f) - 26.0f;
        paint4.setColor(i2);
        canvas.drawPath(a(f6, f7, fMeasureText, 26.0f, 6.0f), paint4);
        OverlayTheme.d(canvas, paint, str, f6 + 12.0f, OverlayTheme.c(paint, true, pj.d(paint, true, 2.0f, f7 + 13.0f)));
        canvas.restoreToCount(iSave);
    }

}
