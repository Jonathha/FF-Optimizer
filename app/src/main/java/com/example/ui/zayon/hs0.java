package com.example.ui.zayon;

import com.example.R;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Typeface;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/hs0.smali */
public final class hs0 extends View {
    public final Paint A;
    public final Paint B;
    public final Paint C;
    public final int D;
    public final int E;
    public final int F;
    public final int G;
    public final int H;
    public final int I;
    public final int J;
    public final String K;
    public final String L;
    public final String M;
    public final String N;
    public final pk0 h;
    public final boolean i;
    public final c1 j;
    public boolean k;
    public final float l;
    public final float m;
    public final float n;
    public final float o;
    public final float p;
    public final int[] q;
    public int r;
    public int s;
    public boolean t;
    public final Paint u;
    public final Paint v;
    public final Paint w;
    public final Path x;
    public final Paint y;
    public final Paint z;

    /* JADX WARN: Illegal instructions before constructor call */
    public hs0(OverlayTheme ck0Var, int[] iArr, int i, boolean z, pk0 pk0Var) {
        super(ck0Var.a);
        Context context = ck0Var.a;
        Typeface typeface = ck0Var.j;
        Typeface typeface2 = ck0Var.p;
        this.s = -2;
        this.u = new Paint(1);
        Paint paint = new Paint(1);
        this.v = paint;
        this.w = new Paint(1);
        this.x = new Path();
        this.h = pk0Var;
        this.i = z;
        this.j = z ? null : new c1(ck0Var);
        float f = ck0Var.b;
        this.l = f;
        this.m = ck0Var.f / f;
        this.n = ck0Var.g / f;
        int length = iArr.length;
        int i2 = length + 1;
        int[] iArr2 = new int[i2];
        this.q = iArr2;
        System.arraycopy(iArr, 0, iArr2, 1, iArr.length);
        int i3 = iArr.length > 0 ? iArr[0] : 0;
        this.r = i;
        this.o = Math.max(280.0f, (length * 8.0f) + (i2 * 64.0f) + 32.0f);
        this.p = 148.0f;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
        this.D = d(com.example.R.color.zy_accent);
        int iD = d(com.example.R.color.zy_text_hi);
        this.E = iD;
        int iD2 = d(com.example.R.color.zy_mc_dim);
        this.F = d(com.example.R.color.zy_mc_fill);
        this.G = d(com.example.R.color.zy_on_accent);
        this.H = d(com.example.R.color.zy_ov_hex);
        this.I = d(com.example.R.color.zy_accent_45);
        this.J = d(com.example.R.color.zy_mc_scrim);
        this.y = OverlayTheme.l(typeface2, 10.0f, 0.22f, iD2, 1.0f);
        this.z = OverlayTheme.l(typeface, 11.0f, 0.0f, iD, 1.0f);
        this.A = OverlayTheme.l(typeface2, 14.0f, 0.0f, iD, 1.0f);
        this.B = OverlayTheme.l(typeface2, 9.5f, 0.14f, iD, 1.0f);
        this.C = OverlayTheme.l(typeface, 8.5f, 0.0f, iD2, 1.0f);
        this.K = getContext().getString(com.example.R.string.hd_rr_title);
        this.L = getContext().getString(com.example.R.string.hd_rr_default);
        this.M = getContext().getString(com.example.R.string.hd_rr_note);
        this.N = i3 > 0 ? getContext().getString(com.example.R.string.hd_rr_supports, Integer.valueOf(i3)) : getContext().getString(com.example.R.string.hd_rr_unreadable);
    }

    public final float a() {
        float f = this.n;
        float f2 = this.p;
        float f3 = ((f - f2) / 2.0f) + f2 + 14.0f + 48.0f;
        return f3 > (f - 8.0f) - 48.0f ? f / 2.0f : f3;
    }

    public final Path b(float f, float f2, float f3, float f4, float f5) {
        Path path = this.x;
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

    public final float c(int i) {
        int length = this.q.length;
        float f = ((length - 1) * 8.0f) + (length * 64.0f);
        float f2 = this.m;
        float f3 = this.o;
        return (i * 72.0f) + ((f3 - f) / 2.0f) + ((f2 - f3) / 2.0f);
    }

    public final int d(int i) {
        return HueShiftContextWrapper.a(getContext(), i);
    }

    public final int e(float f, float f2) {
        float f3 = this.m;
        float f4 = this.o;
        float f5 = (f3 - f4) / 2.0f;
        float f6 = this.n;
        float f7 = this.p;
        float f8 = (f6 - f7) / 2.0f;
        if (f < f5) {
            return -3;
        }
        float f9 = f5 + f4;
        if (f > f9 || f2 < f8 || f2 > f8 + f7) {
            return -3;
        }
        float f10 = (f9 - 16.0f) - 26.0f;
        if (f >= f10 - 4.0f && f <= f10 + 30.0f && f2 >= 8.0f + f8 && f2 <= f8 + 42.0f) {
            return -1;
        }
        float f11 = ((f6 - f7) / 2.0f) + 14.0f + 22.0f + 6.0f + 16.0f + 12.0f;
        for (int i = 0; i < this.q.length; i++) {
            float fC = c(i);
            if (f >= fC && f <= fC + 64.0f && f2 >= f11 && f2 <= 40.0f + f11) {
                return i;
            }
        }
        return -2;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        int iSaveLayerAlpha;
        canvas.save();
        float f = this.l;
        canvas.scale(f, f);
        int i = this.J;
        Paint paint = this.u;
        paint.setColor(i);
        canvas.drawRect(0.0f, 0.0f, this.m, this.n, paint);
        if (this.i) {
            canvas2 = canvas;
            iSaveLayerAlpha = -1;
        } else {
            canvas2 = canvas;
            iSaveLayerAlpha = canvas.saveLayerAlpha(0.0f, 0.0f, this.m, this.n, 89);
        }
        float f2 = this.m;
        float f3 = this.o;
        float f4 = (f2 - f3) / 2.0f;
        float f5 = this.n;
        float f6 = this.p;
        float f7 = (f5 - f6) / 2.0f;
        paint.setColor(OverlayTheme.a(this.H, 0.96f));
        canvas2.drawPath(b(f4, f7, this.o, this.p, 12.0f), paint);
        int i2 = this.I;
        Paint paint2 = this.v;
        paint2.setColor(i2);
        canvas2.drawPath(b(f4 + 0.5f, f7 + 0.5f, f3 - 1.0f, f6 - 1.0f, 12.0f), paint2);
        float f8 = f7 + 14.0f;
        float f9 = f8 + 11.0f;
        Paint paint3 = this.w;
        int i3 = this.D;
        paint3.setColor(i3);
        float f10 = f4 + 16.0f;
        Canvas canvas3 = canvas2;
        OverlayTheme.i(canvas3, "60fps", 8.0f + f10, f9, 16.0f, paint3);
        Paint paint4 = this.y;
        OverlayTheme.d(canvas3, paint4, this.K, f10 + 22.0f, OverlayTheme.c(paint4, true, pj.d(paint4, true, 2.0f, f9)));
        float f11 = ((f4 + f3) - 16.0f) - 26.0f;
        int iSave = canvas3.save();
        if (this.s == -1) {
            canvas3.scale(0.96f, 0.96f, f11 + 13.0f, f9);
        }
        int i4 = this.F;
        paint.setColor(i4);
        canvas3.drawPath(b(f11, f9 - 11.0f, 26.0f, 22.0f, 5.0f), paint);
        int i5 = this.E;
        paint3.setColor(i5);
        hs0 hs0Var = this;
        Canvas canvas4 = canvas3;
        OverlayTheme.i(canvas4, "close", f11 + 13.0f, f9, 16.0f, paint3);
        canvas4.restoreToCount(iSave);
        Paint paint5 = hs0Var.z;
        boolean z = false;
        OverlayTheme.d(canvas4, paint5, hs0Var.N, f10, OverlayTheme.c(paint5, false, f8 + 22.0f + 6.0f));
        float f12 = ((f5 - f6) / 2.0f) + 14.0f + 22.0f + 6.0f + 16.0f;
        float f13 = 12.0f;
        float f14 = f12 + 12.0f;
        int i6 = 0;
        while (true) {
            int[] iArr = hs0Var.q;
            if (i6 >= iArr.length) {
                break;
            }
            float fC = hs0Var.c(i6);
            boolean z2 = iArr[i6] == hs0Var.r ? true : z;
            int iSave2 = canvas4.save();
            if (hs0Var.s == i6) {
                canvas4.scale(0.96f, 0.96f, 32.0f + fC, f14 + 20.0f);
            }
            paint.setColor(z2 ? i3 : i4);
            hs0 hs0Var2 = hs0Var;
            Canvas canvas5 = canvas4;
            canvas5.drawPath(hs0Var2.b(fC, f14, 64.0f, 40.0f, 7.0f), paint);
            int i7 = iArr[i6];
            int i8 = hs0Var2.G;
            if (i7 == 0) {
                if (!z2) {
                    i8 = i5;
                }
                Paint paint6 = hs0Var2.B;
                paint6.setColor(i8);
                String str = hs0Var2.L;
                OverlayTheme.d(canvas5, paint6, str, ((64.0f - paint6.measureText(str)) / 2.0f) + fC, OverlayTheme.c(paint6, true, pj.d(paint6, true, 2.0f, f14 + 20.0f)));
            } else {
                String strM = b60.m(iArr[i6], "Hz", new StringBuilder());
                if (!z2) {
                    i8 = i5;
                }
                Paint paint7 = hs0Var2.A;
                paint7.setColor(i8);
                OverlayTheme.d(canvas5, paint7, strM, ((64.0f - paint7.measureText(strM)) / 2.0f) + fC, OverlayTheme.c(paint7, true, pj.d(paint7, true, 2.0f, f14 + 20.0f)));
            }
            canvas5.restoreToCount(iSave2);
            i6++;
            hs0Var = hs0Var2;
            canvas4 = canvas5;
            f13 = f13;
            z = false;
        }
        hs0 hs0Var3 = hs0Var;
        Canvas canvas6 = canvas4;
        Paint paint8 = hs0Var3.C;
        OverlayTheme.d(canvas6, paint8, hs0Var3.M, f10, OverlayTheme.c(paint8, false, f14 + 40.0f + f13));
        if (iSaveLayerAlpha >= 0) {
            canvas6.restoreToCount(iSaveLayerAlpha);
            hs0Var3.j.b(f2 / 2.0f, hs0Var3.a(), canvas6, hs0Var3.k);
        }
        canvas6.restore();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        if (!this.t) {
            float x = motionEvent.getX();
            float f = this.l;
            float f2 = x / f;
            float y = motionEvent.getY() / f;
            int actionMasked = motionEvent.getActionMasked();
            float f3 = this.m;
            boolean z = false;
            pk0 pk0Var = this.h;
            if (actionMasked == 0) {
                int iE = e(f2, y);
                boolean z2 = this.i;
                if (!z2 && c1.c(f2, y, f3 / 2.0f, a())) {
                    z = true;
                }
                this.k = z;
                this.s = z ? -2 : iE;
                if (!z2 && !z && iE >= 0) {
                    OverlayPanelController dl0Var = pk0Var.a;
                    dl0Var.X(2, dl0Var.a.getString(com.example.R.string.hd_need_access));
                }
                if (!z2 && iE >= 0) {
                    this.s = -2;
                }
                invalidate();
                return true;
            }
            if (actionMasked == 1) {
                int i2 = this.s;
                int iE2 = e(f2, y);
                boolean z3 = this.k;
                this.s = -2;
                this.k = false;
                invalidate();
                if (z3 && c1.c(f2, y, f3 / 2.0f, a())) {
                    pk0Var.a.G();
                    return true;
                }
                if ((i2 == -1 && iE2 == -1) || (i2 == -3 && iE2 == -3)) {
                    this.t = true;
                    OverlayPanelController dl0Var2 = pk0Var.a;
                    hs0 hs0Var = dl0Var2.t0;
                    if (hs0Var != null) {
                        dl0Var2.M(hs0Var);
                        dl0Var2.t0 = null;
                        dl0Var2.S();
                        return true;
                    }
                } else if (i2 >= 0 && iE2 == i2 && (i = this.q[i2]) != this.r) {
                    this.r = i;
                    pk0Var.a.m.execute(new p00(pk0Var, i, 6));
                    return true;
                }
            } else if (actionMasked == 3) {
                this.s = -2;
                this.k = false;
                invalidate();
            }
        }
        return true;
    }
}
