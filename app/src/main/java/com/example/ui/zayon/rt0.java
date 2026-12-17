package com.example.ui.zayon;

import com.example.R;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.PathInterpolator;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/rt0.smali */
public final class rt0 extends View {
    public float A;
    public float B;
    public float C;
    public int D;
    public final st0 h;
    public final ok0 i;
    public final float j;
    public final String k;
    public final String l;
    public final String m;
    public final String n;
    public final String o;
    public final Paint p;
    public final Paint q;
    public final Paint r;
    public final Paint s;
    public final float t;
    public final float u;
    public final float v;
    public final long w;
    public final PathInterpolator x;
    public final y4 y;
    public float z;

    /* JADX WARN: Illegal instructions before constructor call */
    public rt0(OverlayTheme ck0Var, String str, ok0 ok0Var) {
        super(ck0Var.a);
        Typeface typeface = ck0Var.j;
        this.w = SystemClock.uptimeMillis();
        this.x = new PathInterpolator(0.32f, 0.72f, 0.0f, 1.0f);
        Context context2 = ck0Var.a;
        st0 st0Var = new st0(context2);
        this.h = st0Var;
        this.i = ok0Var;
        this.j = ck0Var.b;
        String string = context2.getString(com.example.R.string.rest_pill_text);
        int iIndexOf = string.indexOf("%1$s");
        String strSubstring = iIndexOf < 0 ? string : string.substring(0, iIndexOf);
        this.k = strSubstring;
        String strSubstring2 = iIndexOf < 0 ? "" : string.substring(iIndexOf + 4);
        this.m = strSubstring2;
        this.l = str;
        String string2 = context2.getString(com.example.R.string.rest_pill_snooze);
        this.n = string2;
        String string3 = context2.getString(com.example.R.string.rest_pill_ok);
        this.o = string3;
        int i = st0Var.r;
        Paint paintG = st0.g(typeface, 13.5f, i);
        this.p = paintG;
        Paint paintG2 = st0.g(ck0Var.p, 13.5f, i);
        this.q = paintG2;
        Paint paintG3 = st0.g(typeface, 13.0f, i);
        this.r = paintG3;
        Paint paintG4 = st0.g(ck0Var.l, 13.0f, st0Var.H);
        this.s = paintG4;
        float fMeasureText = paintG.measureText(strSubstring2) + paintG2.measureText(str) + paintG.measureText(strSubstring);
        float fMeasureText2 = paintG3.measureText(string2) + 28.0f;
        this.t = fMeasureText2;
        float fMeasureText3 = paintG4.measureText(string3) + 28.0f;
        this.u = fMeasureText3;
        this.v = fMeasureText + 50.0f + 10.0f + fMeasureText2 + 10.0f + fMeasureText3 + 6.0f;
        this.y = new y4(29, ok0Var);
    }

    public final int a(float f, float f2) {
        if (f2 >= 20.0f && f2 <= 52.0f) {
            if (f >= this.z && f <= this.A) {
                return 1;
            }
            if (f >= this.B && f <= this.C) {
                return 2;
            }
        }
        return 0;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        postDelayed(this.y, 8000L);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.y);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float interpolation = this.x.getInterpolation(Math.min(1.0f, (SystemClock.uptimeMillis() - this.w) / 320.0f));
        canvas.save();
        float f = this.j;
        canvas.scale(f, f);
        int iSave = canvas.save();
        float f2 = this.v;
        if (interpolation < 1.0f) {
            canvas.translate(0.0f, (1.0f - interpolation) * (-14.0f));
            canvas.saveLayerAlpha(0.0f, 0.0f, f2 + 20.0f, 92.0f, Math.round(interpolation * 255.0f));
        }
        st0 st0Var = this.h;
        st0Var.b(canvas, 10.0f, f2 + 10.0f, 58.0f, 22.0f, new int[]{st0Var.e, st0Var.f}, null, st0Var.j, 12.0f, 30.0f, st0Var.y, st0Var.m, 0.0f, 0.0f);
        Paint paint = st0Var.Q;
        int i = st0Var.A;
        Paint paint2 = st0Var.Q;
        paint.setColor(i);
        paint2.setShader(st0.c(18.0f, 20.0f, 50.0f, 52.0f, new int[]{st0Var.N, st0Var.O}, null));
        canvas.drawCircle(34.0f, 36.0f, 16.0f, paint2);
        paint2.setShader(null);
        paint2.setColor(st0Var.P);
        OverlayTheme.i(canvas, "coffee", 34.0f, 36.0f, 18.0f, paint2);
        String str = this.k;
        Paint paint3 = this.p;
        st0.h(canvas, paint3, false, str, 60.0f, 36.0f);
        float fMeasureText = 60.0f + paint3.measureText(this.k);
        String str2 = this.l;
        Paint paint4 = this.q;
        st0.h(canvas, paint4, true, str2, fMeasureText, 36.0f);
        float fMeasureText2 = fMeasureText + paint4.measureText(this.l);
        st0.h(canvas, paint3, false, this.m, fMeasureText2, 36.0f);
        float fMeasureText3 = paint3.measureText(this.m) + 10.0f + fMeasureText2;
        this.z = fMeasureText3;
        this.A = fMeasureText3 + this.t;
        paint2.setColor(st0Var.w);
        canvas.drawRoundRect(this.z, 20.0f, this.A, 52.0f, 16.0f, 16.0f, paint2);
        st0.h(canvas, this.r, false, this.n, this.z + 14.0f, 36.0f);
        float f3 = this.A + 10.0f;
        this.B = f3;
        this.C = f3 + this.u;
        paint2.setColor(i);
        paint2.setShader(new LinearGradient(0.0f, 20.0f, 0.0f, 52.0f, st0Var.A, st0Var.G, Shader.TileMode.CLAMP));
        canvas.drawRoundRect(this.B, 20.0f, this.C, 52.0f, 16.0f, 16.0f, paint2);
        paint2.setShader(null);
        st0.h(canvas, this.s, false, this.o, this.B + 14.0f, 36.0f);
        canvas.restoreToCount(iSave);
        canvas.restore();
        if (interpolation < 1.0f) {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float f = this.j;
        float f2 = x / f;
        float y = motionEvent.getY() / f;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.D = a(f2, y);
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked != 3) {
                return true;
            }
            this.D = 0;
            return true;
        }
        int iA = a(f2, y);
        if (iA != 0 && iA == this.D) {
            removeCallbacks(this.y);
            ok0 ok0Var = this.i;
            if (iA == 1) {
                OverlayPanelController dl0Var = ok0Var.a;
                dl0Var.O();
                Handler handler = dl0Var.l;
                dk0 dk0Var = dl0Var.H0;
                handler.removeCallbacks(dk0Var);
                handler.postDelayed(dk0Var, 900000L);
                dl0Var.W(dl0Var.a.getString(com.example.R.string.rest_toast_snooze));
            } else {
                OverlayPanelController dl0Var2 = ok0Var.a;
                dl0Var2.O();
                if (dl0Var2.E0) {
                    Handler handler2 = dl0Var2.l;
                    dk0 dk0Var2 = dl0Var2.H0;
                    handler2.removeCallbacks(dk0Var2);
                    handler2.postDelayed(dk0Var2, 900000L);
                } else {
                    dl0Var2.c0();
                }
            }
        }
        this.D = 0;
        return true;
    }
}
