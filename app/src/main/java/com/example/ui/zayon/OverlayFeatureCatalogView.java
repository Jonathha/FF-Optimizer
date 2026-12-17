package com.example.ui.zayon;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.os.SystemClock;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;

public final class OverlayFeatureCatalogView extends View {
    public final OverlayPanelView h;
    public final OverlayTheme i;
    public final int j;
    public final long[] k;
    public final boolean[] l;
    public final Paint m;
    public final Paint n;
    public final Paint o;
    public final Path p;
    public Paint q;
    public Paint r;
    public TextPaint s;
    public String[] t;

    public OverlayFeatureCatalogView(OverlayPanelView dm0Var) {
        super(dm0Var.getContext());
        int length = OverlayFeatureCatalog.c.length;
        this.j = length;
        this.k = new long[length];
        this.l = new boolean[length];
        this.m = new Paint(1);
        this.n = new Paint(1);
        this.o = new Paint();
        this.p = new Path();
        this.h = dm0Var;
        this.i = dm0Var.s;
        for (int i = 0; i < this.j; i++) {
            this.k[i] = -1;
        }
    }

    public final int a(float f, float f2) {
        OverlayPanelView dm0Var = this.h;
        if (dm0Var.x <= 0.03f) {
            return -1;
        }
        float f3 = this.i.c;
        for (int i = 0; i < this.j; i++) {
            float fA = dm0Var.a(((i % 12) * 80.0f) + 160.0f);
            float fB = dm0Var.b(((i / 12) * 76.6f) + 304.25f);
            if (f >= fA && f <= (80.0f * f3) + fA && f2 >= fB && f2 <= (64.6f * f3) + fB) {
                return i;
            }
        }
        return -1;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        int iSave;
        float interpolation;
        float f;
        int i;
        Canvas canvas3;
        float f2;
        int iSave2;
        OverlayTheme ck0Var;
        OverlayPanelView dm0Var = this.h;
        int i2 = dm0Var.v;
        if (this.q == null || dm0Var.y < 0) {
            return;
        }
        OverlayTheme ck0Var2 = this.i;
        float f3 = ck0Var2.c;
        long jUptimeMillis = SystemClock.uptimeMillis();
        int iRound = Math.round(td1.e(dm0Var.x) * 255.0f);
        if (iRound < 255) {
            canvas2 = canvas;
            iSave = canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), iRound);
        } else {
            canvas2 = canvas;
            iSave = canvas2.save();
        }
        StringBuilder sb = new StringBuilder();
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            if (dm0Var.u[i4] >= 0) {
                i3++;
            }
        }
        sb.append(i3);
        sb.append("/");
        sb.append(i2);
        sb.append(" TERPASANG");
        String string = sb.toString();
        float fMeasureText = this.q.measureText("KATALOG FITUR");
        float fMeasureText2 = this.r.measureText(string);
        float fC = pj.c(this.q, 0.915f, dm0Var.b(276.0f));
        OverlayTheme.d(canvas2, this.q, "KATALOG FITUR", dm0Var.a(170.0f), fC);
        OverlayTheme.d(canvas2, this.r, string, dm0Var.a(1110.0f) - fMeasureText2, fC);
        float fA = dm0Var.a(170.0f) + fMeasureText;
        float f4 = f3 * 14.0f;
        float f5 = fA + f4;
        float fA2 = (dm0Var.a(1110.0f) - fMeasureText2) - f4;
        float f6 = 2.0f;
        if (fA2 > f5) {
            float fB = dm0Var.b(284.125f);
            LinearGradient linearGradient = new LinearGradient(f5, 0.0f, fA2, 0.0f, ck0Var2.o0, ck0Var2.h0, Shader.TileMode.CLAMP);
            Paint paint = this.o;
            paint.setShader(linearGradient);
            float f7 = f3 / 2.0f;
            canvas2.drawRect(f5, fB - f7, fA2, fB + f7, paint);
        }
        int i5 = 0;
        boolean z = false;
        while (i5 < this.j) {
            float f8 = ck0Var2.c;
            int i6 = ck0Var2.A;
            int i7 = ck0Var2.p0;
            int i8 = ck0Var2.r;
            int i9 = ck0Var2.B;
            int i10 = ck0Var2.q;
            iu iuVar = OverlayFeatureCatalog.c[i5];
            boolean z2 = true;
            boolean z3 = dm0Var.e(i5) >= 0;
            float f9 = f6;
            float f10 = ((i5 / 12) * 76.6f) + 304.25f;
            float fA3 = dm0Var.a(((i5 % 12) * 80.0f) + 160.0f + 40.0f);
            float fB2 = dm0Var.b(f10 + 32.3f);
            float fB3 = pj.b(i5, 14.0f, jUptimeMillis - dm0Var.y, 400.0f);
            float interpolation2 = fB3 <= 0.0f ? 0.0f : fB3 >= 1.0f ? 1.0f : OverlayPanelView.a0.getInterpolation(fB3);
            boolean z4 = fB3 < 1.0f;
            float fE = td1.e(interpolation2);
            float f11 = (0.4f * interpolation2) + 0.6f;
            float f12 = (-22.0f) * (1.0f - interpolation2);
            if (fE <= 0.0f) {
                z2 = z4;
                ck0Var = ck0Var2;
            } else {
                long[] jArr = this.k;
                long j = jArr[i5];
                if (j >= 0) {
                    float f13 = (jUptimeMillis - j) / 250.0f;
                    if (f13 >= 1.0f) {
                        jArr[i5] = -1;
                        z2 = z4;
                        interpolation = 1.0f;
                    } else {
                        interpolation = AnimInterpolators.h.getInterpolation(f13);
                    }
                } else {
                    z2 = z4;
                    interpolation = 1.0f;
                }
                boolean FloatTweenCallback = jArr[i5] >= 0 ? this.l[i5] : z3;
                int iN = hd.n(interpolation, FloatTweenCallback ? i10 : i7, z3 ? i10 : i7);
                int iN2 = hd.n(interpolation, FloatTweenCallback ? i6 : i9, z3 ? i6 : i9);
                int iN3 = hd.n(interpolation, FloatTweenCallback ? i10 : i8, z3 ? i10 : i8);
                if (fE < 1.0f) {
                    float f14 = 60.0f * f8;
                    f = fB2;
                    i = iN3;
                    f2 = 0.0f;
                    canvas3 = canvas;
                    iSave2 = canvas3.saveLayerAlpha(fA3 - f14, dm0Var.b(f10 - 30.0f), f14 + fA3, dm0Var.b(f10 + 64.6f + 30.0f), Math.round(fE * 255.0f));
                } else {
                    f = fB2;
                    i = iN3;
                    canvas3 = canvas;
                    f2 = 0.0f;
                    iSave2 = canvas3.save();
                }
                canvas3.translate(f2, f12 * f8);
                canvas3.scale(f11, f11, fA3, f);
                float f15 = fA3 - (f8 * 25.0f);
                float fB4 = dm0Var.b(f10);
                float f16 = 50.0f * f8;
                float f17 = f8 * 44.0f;
                float f18 = 1.5f * f8;
                Paint paint2 = this.m;
                paint2.setColor(iN);
                Path path = this.p;
                OverlayTheme.h(path, f15, fB4, f16, f17);
                canvas3.drawPath(path, paint2);
                paint2.setColor(iN2);
                float f19 = f15 + f18;
                float f20 = fB4 + f18;
                float f21 = f18 * f9;
                OverlayTheme.h(path, f19, f20, f16 - f21, f17 - f21);
                canvas3.drawPath(path, paint2);
                int i11 = z3 ? i10 : i8;
                Paint paint3 = this.n;
                paint3.setColor(i11);
                int i12 = iSave2;
                OverlayTheme.i(canvas3, iuVar.a, fA3, (f17 / f9) + fB4, 22.0f * f8, paint3);
                float f22 = f15 + (41.0f * f8);
                float f23 = (4.0f * f8) + fB4;
                canvas3.save();
                canvas3.rotate(45.0f, f22, f23);
                paint2.setColor(i9);
                float f24 = 9.0f * f8;
                canvas3.drawRect(f22 - f24, f23 - f24, f22 + f24, f24 + f23, paint2);
                paint2.setColor(i);
                float f25 = 7.0f * f8;
                canvas.drawRect(f22 - f25, f23 - f25, f22 + f25, f23 + f25, paint2);
                canvas.restore();
                ck0Var = ck0Var2;
                paint3.setColor(ck0Var.y);
                OverlayTheme.j(canvas, z3 ? "check" : "add", f22, f23, f8 * 12.0f, paint3, 12.0f);
                this.s.setColor(z3 ? i10 : ck0Var.C);
                String string2 = TextUtils.ellipsize(this.t[i5], this.s, f8 * 78.0f, TextUtils.TruncateAt.END).toString();
                float fMeasureText3 = this.s.measureText(string2);
                TextPaint textPaint = this.s;
                OverlayTheme.d(canvas, textPaint, string2, fA3 - (fMeasureText3 / f9), (textPaint.getTextSize() * 0.992f) + (f8 * 5.0f) + fB4 + f17);
                canvas.restoreToCount(i12);
            }
            z |= z2;
            ck0Var2 = ck0Var;
            f6 = f9;
            i5++;
        }
        canvas.restoreToCount(iSave);
        if (z) {
            postInvalidateOnAnimation();
        }
    }
}
