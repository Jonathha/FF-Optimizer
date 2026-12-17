package com.example.ui.zayon;

import com.example.R;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/jc0.smali */
public final class jc0 extends View {
    public final Paint h;
    public final Paint i;
    public final int j;
    public final int k;
    public final float l;
    public final float m;
    public final float n;
    public final float o;
    public float p;
    public float q;
    public final /* synthetic */ kc0 r;

    /* JADX WARN: Illegal instructions before constructor call */
    public jc0(kc0 kc0Var, float f, float f2, float f3, float f4) {
        super(((OverlayTheme) kc0Var.e).a);
        this.r = kc0Var;
        OverlayTheme ck0Var = (OverlayTheme) kc0Var.e;
        this.h = new Paint(1);
        Paint paint = new Paint(1);
        this.i = paint;
        this.l = f;
        this.m = f2;
        this.n = f3;
        this.o = f4;
        int iA = HueShiftContextWrapper.a(ck0Var.a, com.example.R.color.zy_accent);
        this.j = iA;
        this.k = HueShiftContextWrapper.a(ck0Var.a, com.example.R.color.zy_ov_hex);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(iA);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f = ((OverlayTheme) this.r.e).b;
        canvas.save();
        canvas.translate(-this.p, -this.q);
        canvas.scale(f, f);
        float f2 = this.o;
        int i = this.k;
        Paint paint = this.i;
        float f3 = this.m;
        float f4 = this.l;
        Paint paint2 = this.h;
        if (f2 <= 0.0f) {
            paint2.setColor(OverlayTheme.a(i, 0.55f));
            canvas.drawCircle(f4, f3, 13.0f, paint2);
            paint.setStrokeWidth(1.5f);
            canvas.drawCircle(f4, f3, 12.25f, paint);
            paint2.setColor(this.j);
            canvas.drawCircle(f4, f3, 3.0f, paint2);
        } else {
            paint2.setColor(OverlayTheme.a(i, 0.6f));
            canvas.drawCircle(f4, f3, f2, paint2);
            paint.setStrokeWidth(2.0f);
            canvas.drawCircle(f4, f3, f2 - 1.0f, paint);
        }
        canvas.restore();
    }
}
