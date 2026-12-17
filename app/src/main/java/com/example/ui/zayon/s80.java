package com.example.ui.zayon;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import com.example.R;
import com.example.ui.zayon.ZyTextView;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/s80.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/s80.smali
 *
 * Floating overlay launch banner shown during direct game open (MergedRunnable case 3).
 * Verified against s80.smali; numeric R ids replaced with named R.* constants via public.xml,
 * and FontResourcesCompat / AnimInterpolators mapped to recovered helpers. Name preserved.
 */
public final class s80 extends FrameLayout {
    public static final float[][] c0 = {
        new float[]{34.0f, 22.0f, 84.0f, 22.0f, 76.0f, 34.0f, 26.0f, 34.0f},
        new float[]{62.0f, 40.0f, 74.0f, 40.0f, 44.0f, 62.0f, 32.0f, 62.0f},
        new float[]{14.0f, 68.0f, 64.0f, 68.0f, 56.0f, 80.0f, 6.0f, 80.0f}
    };
    public static final float[][] d0 = {
        new float[]{70.0f, 68.0f, 82.0f, 68.0f, 74.0f, 80.0f, 62.0f, 80.0f},
        new float[]{88.0f, 22.0f, 94.0f, 22.0f, 86.0f, 34.0f, 80.0f, 34.0f}
    };
    public static final float[] e0 = {0.0f, 80.0f, 160.0f};
    public static final LinearInterpolator f0 = new LinearInterpolator();
    public static final float[] g0 = {300.0f, 360.0f};
    public float A;
    public final Paint B;
    public final Paint C;
    public CharSequence D;
    public final Path[] E;
    public final Path[] F;
    public final RectF[] G;
    public final RectF[] H;
    public final Bitmap[] I;
    public final Bitmap[] J;
    public float K;
    public final Paint L;
    public final int M;
    public boolean N;
    public final y4 O;
    public final y4 P;
    public final ZyTextView Q;
    public final int R;
    public float S;
    public float T;
    public final int U;
    public final int V;
    public final String W;
    public final String a0;
    public final String b0;
    public final float h;
    public final String i;
    public final b4 j;
    public float k;
    public ValueAnimator l;
    public int m;
    public int n;
    public boolean o;
    public float p;
    public final Path q;
    public final Path r;
    public final Paint s;
    public final Paint t;
    public final Paint u;
    public float v;
    public float w;
    public final Paint x;
    public float y;
    public float z;

    public s80(Context context, String str, int i, b4 b4Var) {
        super(context);
        this.q = new Path();
        this.r = new Path();
        this.s = new Paint(1);
        this.t = new Paint(1);
        this.u = new Paint(1);
        this.x = new Paint(1);
        Paint paint = new Paint(1);
        this.B = paint;
        Paint paint2 = new Paint(1);
        this.C = paint2;
        this.D = "";
        this.E = new Path[3];
        this.F = new Path[2];
        this.G = new RectF[3];
        this.H = new RectF[2];
        this.I = new Bitmap[3];
        this.J = new Bitmap[2];
        this.L = new Paint(3);
        int i2 = 12;
        this.O = new y4(i2, this);
        this.P = new y4(i2, this);
        this.S = Float.NaN;
        this.T = -1.0f;
        this.i = str == null ? "" : str;
        this.M = i;
        this.j = b4Var;
        this.h = getResources().getDisplayMetrics().density;
        setWillNotDraw(false);
        setClipChildren(false);
        int color = context.getColor(com.example.R.color.zy_accent);
        this.U = color;
        this.V = context.getColor(com.example.R.color.zy_ice);
        this.W = context.getString(com.example.R.string.hm_launch_opening);
        this.a0 = context.getString(com.example.R.string.hm_launch_mode);
        this.b0 = context.getString(com.example.R.string.hm_launch_direct);
        Typeface typefaceA = FontResourcesCompat.a(context, com.example.R.font.chakra_petch_regular);
        Typeface typefaceA2 = FontResourcesCompat.a(context, com.example.R.font.chakra_petch_bold);
        paint.setTypeface(typefaceA);
        paint.setTextSize(TypedValue.applyDimension(2, 11.0f, getResources().getDisplayMetrics()));
        paint.setLetterSpacing(0.32f);
        paint.setColor(color);
        paint2.setTypeface(typefaceA2);
        paint2.setTextSize(TypedValue.applyDimension(2, 26.0f, getResources().getDisplayMetrics()));
        paint2.setColor(context.getColor(com.example.R.color.zy_text));
        for (int i3 = 0; i3 < 3; i3++) {
            this.E[i3] = d(c0[i3]);
            this.G[i3] = new RectF();
            this.E[i3].computeBounds(this.G[i3], true);
        }
        for (int i4 = 0; i4 < 2; i4++) {
            this.F[i4] = d(d0[i4]);
            this.H[i4] = new RectF();
            this.F[i4].computeBounds(this.H[i4], true);
        }
        int iRound = Math.round(this.h * 24.0f);
        this.R = iRound;
        ZyTextView zyTextView = new ZyTextView(context);
        this.Q = zyTextView;
        zyTextView.setText("ZAYON");
        zyTextView.setTypeface(FontResourcesCompat.a(context, com.example.R.font.oxanium_bold));
        zyTextView.setTextSize(2, 28.0f);
        zyTextView.setTextColor(context.getColor(com.example.R.color.zy_text_hi));
        zyTextView.setShadowLayer(td1.s((this.h * 14.0f) / 2.0f), 0.0f, 0.0f, rg.h(this.U, Math.round(127.5f)));
        zyTextView.setPadding(iRound, iRound, iRound, iRound);
        addView(zyTextView, new FrameLayout.LayoutParams(-2, -2));
        a();
    }

    public static Path d(float[] fArr) {
        Path path = new Path();
        path.moveTo(fArr[0], fArr[1]);
        for (int i = 2; i < fArr.length; i += 2) {
            path.lineTo(fArr[i], fArr[i + 1]);
        }
        path.close();
        return path;
    }

    public static float f(float f, float f2, float f3, Interpolator interpolator) {
        return interpolator.getInterpolation(td1.r(f, f2, f3));
    }

    public final void a() {
        RenderEffect renderEffectCreateBlurEffect;
        float f = this.k;
        PathInterpolator pathInterpolator = AnimInterpolators.c;
        float f2 = f(f, 1700.0f, 600.0f, pathInterpolator);
        float interpolation = pathInterpolator.getInterpolation(td1.r(this.k, 3100.0f, 300.0f));
        float fE = (1.0f - td1.e(interpolation)) * td1.e(f2);
        ZyTextView zyTextView = this.Q;
        zyTextView.setAlpha(fE);
        float f3 = ((-0.55999994f) * f2) + 0.9f;
        if (f3 != this.S) {
            this.S = f3;
            zyTextView.setLetterSpacing(f3);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            float f4 = (1.0f - f2) * this.h * 6.0f;
            if (f4 != this.T) {
                this.T = f4;
                if (f4 > 0.5f) {
                    float fS = td1.s(f4);
                    float fS2 = td1.s(f4);
                    renderEffectCreateBlurEffect = RenderEffect.createBlurEffect(fS, fS2, Shader.TileMode.DECAL);
                } else {
                    renderEffectCreateBlurEffect = null;
                }
                zyTextView.setRenderEffect(renderEffectCreateBlurEffect);
            }
        }
    }

    public final void b(float f, float f2, Canvas canvas, boolean z) {
        float f3;
        Paint.Align align;
        float f4;
        String str = z ? this.W : this.a0;
        CharSequence charSequence = z ? this.D : this.b0;
        Paint paint = this.B;
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        Paint paint2 = this.C;
        Paint.FontMetrics fontMetrics2 = paint2.getFontMetrics();
        float f5 = fontMetrics.descent - fontMetrics.ascent;
        float f6 = fontMetrics2.descent - fontMetrics2.ascent;
        float f7 = this.h;
        float f8 = 6.0f * f7;
        float f9 = f8 + f5 + f6;
        if (this.o) {
            Paint.Align align2 = Paint.Align.CENTER;
            f3 = this.m / 2.0f;
            float f10 = z ? this.n * 0.16f : (this.p - (this.n * 0.16f)) - f9;
            align = align2;
            f4 = f10;
        } else {
            f4 = (this.n / 2.0f) - (f9 / 2.0f);
            align = z ? Paint.Align.LEFT : Paint.Align.RIGHT;
            f3 = z ? f7 * 64.0f : this.p - (f7 * 64.0f);
        }
        float f11 = f4 + f2;
        paint.setTextAlign(align);
        paint2.setTextAlign(align);
        float f12 = 255.0f * f;
        paint.setAlpha(Math.round(f12));
        paint2.setAlpha(Math.round(f12));
        canvas.drawText(str, ((paint.getTextSize() * (-paint.getLetterSpacing())) / 2.0f) + f3, f11 - fontMetrics.ascent, paint);
        canvas.drawText(charSequence, 0, charSequence.length(), f3, ((f11 + f5) + f8) - fontMetrics2.ascent, paint2);
    }

    public final void c(Canvas canvas, Bitmap bitmap, RectF rectF, float f, Interpolator interpolator, float f2, float f3) {
        float fE;
        float f4;
        float f5;
        float f6 = 1900.0f + f;
        float f7 = this.k;
        if (f7 < f6) {
            float f8 = f(f7, f, 500.0f, interpolator);
            fE = td1.e(f8);
            float f9 = 1.0f - f8;
            f5 = (-40.0f) * f9;
            f4 = f9 * (-28.0f);
        } else {
            float f10 = f(f7, f6, 300.0f, interpolator);
            fE = 1.0f - td1.e(f10);
            f4 = f10 * (-20.0f);
            f5 = 60.0f * f10;
        }
        if (fE <= 0.0f || bitmap == null) {
            return;
        }
        float f11 = this.h * 1.12f;
        canvas.save();
        canvas.translate(((rectF.left + f5) * f11) + f2, (rectF.top * f11) + f3);
        canvas.skew((float) Math.tan(Math.toRadians(f4)), 0.0f);
        int iRound = Math.round(fE * 255.0f);
        Paint paint = this.L;
        paint.setAlpha(iRound);
        float f12 = this.K;
        canvas.drawBitmap(bitmap, -f12, -f12, paint);
        canvas.restore();
    }

    public final void e() {
        int i;
        int i2;
        if (this.N || (i = this.m) <= 0 || (i2 = this.n) <= 0) {
            return;
        }
        boolean z = i > i2;
        int i3 = this.M;
        if (i3 != 1 || z) {
            if (i3 == 2 && z) {
                return;
            }
            y4 y4Var = this.P;
            removeCallbacks(y4Var);
            postDelayed(y4Var, i3 == 0 ? 400L : 150L);
        }
    }

    public final Bitmap g(Path path, RectF rectF, int i, float f, float f2, int i2) {
        float f3 = this.h * 1.12f;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) Math.ceil((this.K * 2.0f) + (rectF.width() * f3)), (int) Math.ceil((this.K * 2.0f) + (rectF.height() * f3)), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        float f4 = this.K;
        canvas.translate(f4, f4);
        canvas.scale(f3, f3);
        canvas.translate(-rectF.left, -rectF.top);
        Paint paint = new Paint(1);
        paint.setColor(i);
        paint.setAlpha(Math.round(f * 255.0f));
        canvas.drawPath(path, paint);
        Bitmap bitmapJ = kg1.j(bitmapCreateBitmap, f2, i2);
        new Canvas(bitmapJ).drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, (Paint) null);
        bitmapCreateBitmap.recycle();
        return bitmapJ;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.O);
        removeCallbacks(this.P);
        ValueAnimator valueAnimator = this.l;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        s80 s80Var = this;
        Canvas canvas2 = canvas;
        if (s80Var.m <= 0 || s80Var.n <= 0) {
            return;
        }
        float f4 = s80Var.k;
        float f5 = f4 < 3200.0f ? 1.0f - f(f4, 300.0f, 800.0f, AnimInterpolators.a) : f(f4, 3200.0f, 800.0f, AnimInterpolators.a);
        float f6 = s80Var.p * 1.06f * f5;
        float f7 = s80Var.k;
        PathInterpolator pathInterpolator = AnimInterpolators.h;
        float f8 = f(f7, 1500.0f, 500.0f, pathInterpolator);
        float interpolation = (1.0f - pathInterpolator.getInterpolation(td1.r(s80Var.k, 3100.0f, 200.0f))) * f8;
        float f9 = s80Var.h;
        float f10 = (1.0f - f8) * 8.0f * f9;
        int i = 0;
        if (f5 < 1.0f) {
            canvas2.save();
            if (s80Var.o) {
                canvas2.translate(0.0f, -f6);
            } else {
                canvas2.translate(-f6, 0.0f);
            }
            Paint paint = s80Var.s;
            Path path = s80Var.q;
            canvas2.drawPath(path, paint);
            if (interpolation > 0.0f) {
                canvas2.save();
                canvas2.clipPath(path);
                s80Var.b(interpolation, f10, canvas2, true);
                canvas2.restore();
            }
            canvas2.restore();
            canvas2.save();
            if (s80Var.o) {
                canvas2.translate(0.0f, (s80Var.n - s80Var.p) + f6);
            } else {
                canvas2.translate((s80Var.m - s80Var.p) + f6, 0.0f);
            }
            Paint paint2 = s80Var.t;
            Path path2 = s80Var.r;
            canvas2.drawPath(path2, paint2);
            if (interpolation > 0.0f) {
                canvas2.save();
                canvas2.clipPath(path2);
                s80Var.b(interpolation, f10, canvas2, false);
                canvas2.restore();
            }
            canvas2.restore();
        }
        float f11 = s80Var.k;
        LinearInterpolator linearInterpolator = f0;
        if (f11 < 3050.0f) {
            f2 = f(f11, 1000.0f, 300.0f, linearInterpolator);
            f3 = f2;
            f = 1.0f;
        } else if (f11 < 3150.0f) {
            f = (f(f11, 3050.0f, 100.0f, linearInterpolator) * 1.6f) + 1.0f;
            f2 = 1.0f;
            f3 = 1.0f;
        } else {
            float f12 = f(f11, 3150.0f, 75.0f, linearInterpolator);
            f = 2.6f - (f12 * 1.6f);
            f2 = 1.0f - f12;
            f3 = 1.0f;
        }
        if (f2 > 0.0f && f3 > 0.0f) {
            canvas2.save();
            canvas2.translate(s80Var.m / 2.0f, s80Var.n / 2.0f);
            canvas2.rotate(s80Var.w);
            canvas2.scale(f, f3);
            int iRound = Math.round(f2 * 255.0f);
            Paint paint3 = s80Var.u;
            paint3.setAlpha(iRound);
            float f13 = s80Var.v;
            canvas2.drawRect((-2.0f) * f9, (-f13) / 2.0f, f9 * 2.0f, f13 / 2.0f, paint3);
            canvas2.restore();
        }
        float f14 = 1200.0f;
        float interpolation2 = (pathInterpolator.getInterpolation(td1.r(s80Var.k, 1200.0f, 1000.0f)) * 1.5f) + 0.4f;
        float f15 = s80Var.k;
        float interpolation3 = f15 < 1500.0f ? pathInterpolator.getInterpolation(td1.r(f15, 1200.0f, 300.0f)) : 1.0f - pathInterpolator.getInterpolation(td1.r(f15, 1500.0f, 700.0f));
        if (interpolation3 > 0.0f) {
            canvas2.save();
            canvas2.translate(s80Var.y, s80Var.z);
            canvas2.scale(interpolation2, interpolation2);
            int iRound2 = Math.round(td1.e(interpolation3) * 255.0f);
            Paint paint4 = s80Var.x;
            paint4.setAlpha(iRound2);
            canvas2.drawCircle(0.0f, 0.0f, 80.0f * f9, paint4);
            canvas2.restore();
        }
        if (s80Var.k < 1200.0f) {
            return;
        }
        float f16 = f9 * 56.0f;
        float f17 = s80Var.y - f16;
        float f18 = s80Var.z - f16;
        int i2 = 0;
        while (i2 < 3) {
            s80Var.c(canvas2, s80Var.I[i2], s80Var.G[i2], e0[i2] + f14, AnimInterpolators.c, f17, f18);
            i2++;
            canvas2 = canvas;
        }
        float f19 = f14;
        while (i < 2) {
            s80Var.c(canvas, s80Var.J[i], s80Var.H[i], g0[i] + f19, AnimInterpolators.d, f17, f18);
            i++;
            s80Var = this;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ZyTextView zyTextView = this.Q;
        int measuredWidth = zyTextView.getMeasuredWidth();
        int measuredHeight = zyTextView.getMeasuredHeight();
        int iRound = Math.round((this.m / 2.0f) - (measuredWidth / 2.0f));
        int iRound2 = Math.round(this.A) - this.R;
        zyTextView.layout(iRound, iRound2, measuredWidth + iRound, measuredHeight + iRound2);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        float f;
        int i5;
        super.onSizeChanged(i, i2, i3, i4);
        this.m = i;
        this.n = i2;
        if (i <= 0 || i2 <= 0) {
            return;
        }
        this.o = i2 > i;
        int color = getContext().getColor(com.example.R.color.zy_launch_panel_0);
        int color2 = getContext().getColor(com.example.R.color.zy_launch_panel_1);
        Path path = this.q;
        path.reset();
        Path path2 = this.r;
        path2.reset();
        boolean z = this.o;
        Paint paint = this.t;
        Paint paint2 = this.s;
        float f2 = this.h;
        if (z) {
            f = f2;
            this.p = this.n * 0.55f;
            path.moveTo(0.0f, 0.0f);
            path.lineTo(this.m, 0.0f);
            path.lineTo(this.m, this.p * 0.82f);
            path.lineTo(0.0f, this.p);
            path.close();
            path2.moveTo(0.0f, this.p * 0.18f);
            path2.lineTo(this.m, 0.0f);
            path2.lineTo(this.m, this.p);
            path2.lineTo(0.0f, this.p);
            path2.close();
            float f3 = this.p;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            paint2.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f3, color, color2, tileMode));
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, this.p, color2, color, tileMode));
            int i6 = this.m;
            this.v = (f * 48.0f) + i6;
            this.w = (-90.0f) - ((float) Math.toDegrees(Math.atan((this.n * 0.099f) / i6)));
            this.y = this.m / 2.0f;
            int i7 = this.n;
            this.z = (i7 / 2.0f) - (f * 30.0f);
            this.A = (f * 54.0f) + (i7 / 2.0f);
        } else {
            this.p = this.m * 0.55f;
            path.moveTo(0.0f, 0.0f);
            path.lineTo(this.p, 0.0f);
            path.lineTo(this.p * 0.82f, this.n);
            path.lineTo(0.0f, this.n);
            path.close();
            path2.moveTo(this.p * 0.18f, 0.0f);
            path2.lineTo(this.p, 0.0f);
            path2.lineTo(this.p, this.n);
            path2.lineTo(0.0f, this.n);
            path2.close();
            float f4 = this.p;
            Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
            f = f2;
            paint2.setShader(new LinearGradient(0.0f, 0.0f, f4, 0.0f, color, color2, tileMode2));
            paint.setShader(new LinearGradient(0.0f, 0.0f, this.p, 0.0f, color2, color, tileMode2));
            int i8 = this.n;
            this.v = (f * 48.0f) + i8;
            this.w = (float) Math.toDegrees(Math.atan((this.m * 0.099f) / i8));
            this.y = this.m / 2.0f;
            int i9 = this.n;
            this.z = i9 * 0.4235f;
            this.A = i9 * 0.638f;
        }
        int[] iArr = new int[41];
        float[] fArr = new float[41];
        int i10 = 0;
        while (true) {
            i5 = this.V;
            if (i10 >= 41) {
                break;
            }
            float f5 = i10 / 40.0f;
            float f6 = 1.0f;
            float f7 = f5 < 0.3f ? f5 / 0.3f : f5 > 0.7f ? (1.0f - f5) / 0.3f : 1.0f;
            if (f5 >= 0.2f) {
                if (f5 < 0.3f) {
                    f6 = 1.0f - ((f5 - 0.2f) / 0.1f);
                } else if (f5 <= 0.7f) {
                    f6 = 0.0f;
                } else if (f5 < 0.8f) {
                    f6 = (f5 - 0.7f) / 0.1f;
                }
            }
            iArr[i10] = rg.h(i5, Math.round(td1.e(f7 * f6) * 255.0f));
            fArr[i10] = f5;
            i10++;
        }
        float f8 = this.v;
        Shader.TileMode tileMode3 = Shader.TileMode.CLAMP;
        this.u.setShader(new LinearGradient(0.0f, (-f8) / 2.0f, 0.0f, f8 / 2.0f, iArr, fArr, tileMode3));
        float fSqrt = ((float) (Math.sqrt(2.0d) * 80.0d)) * f;
        int color3 = getContext().getColor(com.example.R.color.zy_launch_flash);
        int iRound = Math.round(38.25f);
        int i11 = this.U;
        this.x.setShader(new RadialGradient(0.0f, 0.0f, fSqrt, new int[]{color3, rg.h(i11, iRound), rg.h(i11, 0)}, new float[]{0.0f, 0.45f, 0.7f}, tileMode3));
        boolean z2 = this.o;
        int i12 = this.m;
        this.D = TextUtils.ellipsize(this.i, new TextPaint(this.C), Math.max(0.0f, z2 ? i12 - (f * 128.0f) : ((i12 * 0.451f) - (f * 64.0f)) - (f * 16.0f)), TextUtils.TruncateAt.END);
        Bitmap[] bitmapArr = this.I;
        if (bitmapArr[0] == null) {
            float f9 = (f * 10.0f) / 2.0f;
            this.K = ((float) Math.ceil(3.0f * f9)) + 2.0f;
            int iH = rg.h(i11, Math.round(178.5f));
            int i13 = 0;
            while (i13 < 3) {
                Path path3 = this.E[i13];
                RectF rectF = this.G[i13];
                int i14 = i5;
                if (i13 == 1) {
                    i5 = i11;
                }
                bitmapArr[i13] = g(path3, rectF, i5, 1.0f, f9, iH);
                i13++;
                i5 = i14;
            }
            for (int i15 = 0; i15 < 2; i15++) {
                this.J[i15] = g(this.F[i15], this.H[i15], this.U, 0.5f, f9, iH);
            }
        }
        requestLayout();
        e();
    }
}
