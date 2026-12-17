package com.example.ui.zayon;

import android.animation.ValueAnimator;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import android.view.animation.PathInterpolator;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/o60.java (JADX; onDraw was not decompiled)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/o60.smali (onDraw rebuilt from smali)
 *
 * View created by OverlayPanelController and driven by x5 case 14 (0..3200 linear ValueAnimator).
 */
public final class OverlayLogoEffectView extends View {
    public final OverlayTheme h;
    public final OverlayDnsFailureCallback i;
    public final Path[] j;
    public final Path[] k;
    public final RectF[] l;
    public final RectF[] m;
    public final Paint n;
    public final Paint o;
    public final RectF p;
    public float q;
    public float r;
    public float s;
    public ValueAnimator t;
    public static final float[][] u = {new float[]{34.0f, 22.0f, 84.0f, 22.0f, 76.0f, 34.0f, 26.0f, 34.0f}, new float[]{62.0f, 40.0f, 74.0f, 40.0f, 44.0f, 62.0f, 32.0f, 62.0f}, new float[]{14.0f, 68.0f, 64.0f, 68.0f, 56.0f, 80.0f, 6.0f, 80.0f}};
    public static final float[][] v = {new float[]{70.0f, 68.0f, 82.0f, 68.0f, 74.0f, 80.0f, 62.0f, 80.0f}, new float[]{88.0f, 22.0f, 94.0f, 22.0f, 86.0f, 34.0f, 80.0f, 34.0f}};
    public static final float[][] w = {new float[]{0.0f, 0.06f, 0.14f, 1.0f}, new float[]{0.0f, 0.09f, 0.17f, 1.0f}, new float[]{0.0f, 0.12f, 0.2f, 1.0f}};
    public static final float[] x = {0.0f, 0.08f, 0.62f, 0.82f, 1.0f};
    public static final float[] y = {0.0f, 1.0f, 1.0f, 0.0f, 0.0f};
    public static final float[] z = {0.0f, 0.05f, 0.15f, 1.0f};
    public static final float[] A = {0.0f, 1.0f, 0.0f, 0.0f};
    public static final float[] B = {0.0f, 0.15f, 1.0f};
    public static final float[] C = {0.0f, 1.0f, 1.0f};
    public static final float[] D = {0.0f, 0.62f, 0.8f, 1.0f};
    public static final float[] E = {0.0f, 0.0f, 1.0f, 1.0f};
    public static final float[] F = {0.0f, 0.26f, 0.36f, 0.42f, 1.0f};
    public static final float[] G = {0.0f, 0.0f, 1.12f, 1.0f, 1.0f};
    public static final float[] H = {0.0f, 0.26f, 0.4f, 1.0f};
    public static final float[] I = {1.35f, 1.35f, 1.0f, 1.0f};
    public static final float[] J = {0.0f, 0.18f, 0.24f, 1.0f};

    public OverlayLogoEffectView(OverlayTheme ck0Var, float f, float f2, OverlayDnsFailureCallback ek0Var) {
        super(ck0Var.a);
        this.j = new Path[3];
        this.k = new Path[2];
        this.l = new RectF[3];
        this.m = new RectF[2];
        this.n = new Paint(1);
        this.o = new Paint(1);
        this.p = new RectF();
        this.h = ck0Var;
        this.i = ek0Var;
        this.q = f;
        this.r = f2;
        for (int i = 0; i < 3; i++) {
            this.j[i] = a(u[i]);
            this.l[i] = new RectF();
            this.j[i].computeBounds(this.l[i], true);
        }
        for (int i2 = 0; i2 < 2; i2++) {
            this.k[i2] = a(v[i2]);
            this.m[i2] = new RectF();
            this.k[i2].computeBounds(this.m[i2], true);
        }
        Paint paint = this.o;
        int i3 = ck0Var.s;
        int i4 = 16777215 & i3;
        paint.setShader(new LinearGradient(-240.0f, 0.0f, 240.0f, 0.0f, new int[]{i4, i3, i4}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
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
    public final void onDraw(android.graphics.Canvas canvas) {
        OverlayTheme ck0Var = this.h;
        float f = ck0Var.e;
        int i = ck0Var.q;
        float f2 = this.s / 4000.0f;
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float fM = td1.m(f2, AnimInterpolators.h, x, y);
        if (fM > 0.0f) {
            int i2 = ck0Var.P;
            canvas.drawColor(OverlayTheme.a(i2, (fM * (i2 >>> 24)) / 255.0f));
        }
        PathInterpolator pathInterpolator = AnimInterpolators.c;
        float fM2 = td1.m(f2, pathInterpolator, z, A);
        if (fM2 > 0.0f) {
            float fM3 = td1.m(f2, pathInterpolator, B, C);
            float f3 = (960.0f * fM3) + (-480.0f);
            float f4 = (fM3 * 0.8f) + 0.2f;
            canvas.save();
            canvas.translate((f3 * f) + width, height);
            canvas.scale(f4 * f, f);
            this.o.setAlpha(Math.round(td1.e(fM2) * 255.0f));
            this.p.set(-240.0f, -3.0f, 240.0f, 3.0f);
            canvas.drawRoundRect(this.p, 3.0f, 3.0f, this.o);
            canvas.restore();
        }
        float fM4 = td1.m(f2, AnimInterpolators.f, D, E);
        float f5 = (((this.q * f) - width) * fM4) + width;
        float f6 = (((this.r * f) - height) * fM4) + height;
        float f7 = (fM4 * (-0.6666666f)) + 1.0f;
        canvas.save();
        canvas.translate(f5, f6);
        float f8 = f7 * f;
        canvas.scale(f8, f8);
        float fM5 = td1.m(f2, pathInterpolator, F, G);
        Paint paint = this.n;
        if (fM5 > 0.0f) {
            paint.setColor(ck0Var.z);
            paint.setAlpha(255);
            canvas.drawCircle(0.0f, 0.0f, fM5 * 96.0f, paint);
        }
        float fM6 = td1.m(f2, AnimInterpolators.a, H, I) * 1.12f;
        canvas.scale(fM6, fM6);
        canvas.translate(-50.0f, -50.0f);
        for (int i3 = 0; i3 < 3; i3++) {
            float fM7 = td1.m(f2, AnimInterpolators.c, w[i3], E);
            float fE = td1.e(fM7);
            if (fE > 0.0f) {
                RectF rectF = this.l[i3];
                canvas.save();
                float f9 = 1.0f - fM7;
                canvas.translate((f9 * (-64.0f)) + rectF.left, rectF.top);
                canvas.skew((float) Math.tan(Math.toRadians(f9 * (-30.0f))), 0.0f);
                canvas.translate(-rectF.left, -rectF.top);
                paint.setColor(i3 == 1 ? i : ck0Var.s);
                paint.setAlpha(Math.round(fE * 255.0f));
                canvas.drawPath(this.j[i3], paint);
                canvas.restore();
            }
        }
        float fM8 = td1.m(f2, AnimInterpolators.d, J, E);
        if (fM8 > 0.0f) {
            for (int i4 = 0; i4 < 2; i4++) {
                RectF rectF2 = this.m[i4];
                canvas.save();
                canvas.scale(fM8, fM8, rectF2.centerX(), rectF2.centerY());
                paint.setColor(i);
                paint.setAlpha(Math.round(td1.e(fM8) * 0.5f * 255.0f));
                canvas.drawPath(this.k[i4], paint);
                canvas.restore();
            }
        }
        canvas.restore();
    }
}
