package com.example.ui.zayon.modemain;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import android.widget.TextView;
import com.example.R;
import com.example.ui.zayon.ZyBox;
import com.example.ui.zayon.rg;
import com.example.ui.zayon.td1;
import java.util.Arrays;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/com/zayon/optimize/ui/modemain/HoldButtonView.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/com/zayon/optimize/ui/modemain/HoldButtonView.smali
 *
 * No decompilation error found. Numeric color ids 2131034360/250/682 replaced
 * by com.example.R.color.zy_hold_fill_0, com.example.R.color.zy_accent_fill, com.example.R.color.zy_stripe_20
 * (verified via public.xml). Name preserved.
 *
 * Contrast fix during hold fill: renders label, subtitle, and percentage text
 * clipped against the live fill path f0 so pixels over the unfilled track use
 * zy_text_hi / zy_text_mute and pixels covered by the cyan fill use
 * zy_on_accent / zy_on_accent_70 across the entire 0%..100% animation.
 */
public class HoldButtonView extends ZyBox {
    public final float Q;
    public final int R;
    public final int S;
    public final int T;
    public final int U;
    public float fillProgress;
    public float stripeOffset;
    public float glowBlur;
    public float glowAlpha;
    public final Paint c0;
    public final Paint d0;
    public final Paint e0;
    public final Path f0;
    public final Path g0;
    public final RectF h0;
    public Bitmap i0;
    private final int j0;
    private final int k0;
    private final int l0;
    private final int m0;
    private final Paint n0;
    private final ColorMatrix o0;
    private final RectF p0;
    private View q0;
    private TextView r0;
    private TextView s0;
    private TextView t0;

    public HoldButtonView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c0 = new Paint(1);
        this.d0 = new Paint(1);
        this.e0 = new Paint(1);
        this.f0 = new Path();
        this.g0 = new Path();
        this.h0 = new RectF();
        this.n0 = new Paint(1);
        this.o0 = new ColorMatrix();
        this.p0 = new RectF();
        this.Q = getResources().getDisplayMetrics().density;
        this.R = context.getColor(com.example.R.color.zy_hold_fill_0);
        int color = context.getColor(com.example.R.color.zy_accent_fill);
        this.S = color;
        this.T = context.getColor(com.example.R.color.zy_stripe_20);
        this.U = color;
        this.j0 = context.getColor(com.example.R.color.zy_text_hi);
        this.k0 = context.getColor(com.example.R.color.zy_text_mute);
        this.l0 = context.getColor(com.example.R.color.zy_on_accent);
        this.m0 = context.getColor(com.example.R.color.zy_on_accent_70);
    }

    private void drawRecoloredText(Canvas canvas, TextView textView, int targetColor, int curAlpha) {
        if (textView == null || textView.getVisibility() != View.VISIBLE || textView.getWidth() <= 0 || textView.getHeight() <= 0) {
            return;
        }
        float ox = 0.0f;
        float oy = 0.0f;
        View cur = textView;
        while (cur != null && cur != this) {
            ox += cur.getLeft() + cur.getTranslationX();
            oy += cur.getTop() + cur.getTranslationY();
            ViewParent parent = cur.getParent();
            cur = parent instanceof View ? (View) parent : null;
        }
        if (cur != this) {
            return;
        }
        RectF rectF = this.p0;
        rectF.set(ox, oy, ox + textView.getWidth(), oy + textView.getHeight());
        float scaleA = (Color.alpha(targetColor) / 255.0f) * (255.0f / Math.max(1, curAlpha));
        float[] array = this.o0.getArray();
        Arrays.fill(array, 0.0f);
        array[4] = Color.red(targetColor);
        array[9] = Color.green(targetColor);
        array[14] = Color.blue(targetColor);
        array[18] = scaleA;
        this.n0.setColorFilter(new ColorMatrixColorFilter(this.o0));
        int saveCount = canvas.saveLayer(rectF, this.n0);
        canvas.translate(ox, oy);
        textView.draw(canvas);
        canvas.restoreToCount(saveCount);
    }

    private void drawClippedText(Canvas canvas, TextView textView, int outColor, int inColor) {
        if (textView == null || textView.getVisibility() != View.VISIBLE || textView.getWidth() <= 0 || textView.getHeight() <= 0) {
            return;
        }
        int curAlpha = Color.alpha(textView.getCurrentTextColor());
        canvas.save();
        canvas.clipOutPath(this.f0);
        drawRecoloredText(canvas, textView, outColor, curAlpha);
        canvas.restore();

        canvas.save();
        canvas.clipPath(this.f0);
        drawRecoloredText(canvas, textView, inColor, curAlpha);
        canvas.restore();
    }

    @Override // com.zayon.optimize.ui.ZyBox
    public final void d(Canvas canvas) {
        if (this.fillProgress <= 0.0f) {
            return;
        }
        float f = this.r;
        float f2 = f * 2.0f;
        float width = getWidth() - f2;
        float height = getHeight() - f2;
        float f3 = this.fillProgress;
        float f4 = width * f3;
        float fRound = Math.round(f3 * 22.0f);
        float f5 = this.Q;
        float f6 = f4 + (fRound * f5);
        Path path = this.f0;
        path.reset();
        path.moveTo(f, f);
        float f7 = f + f6;
        path.lineTo(f7, f);
        float f8 = f + height;
        path.lineTo(f7 - (22.0f * f5), f8);
        path.lineTo(f, f8);
        path.close();
        LinearGradient linearGradient = new LinearGradient(f, 0.0f, Math.max(1.0f, f6) + f, 0.0f, this.R, this.S, Shader.TileMode.CLAMP);
        Paint paint = this.c0;
        paint.setShader(linearGradient);
        double radians = Math.toRadians(115.0d);
        float fSin = (float) Math.sin(radians);
        float f9 = (float) (-Math.cos(radians));
        float fAbs = Math.abs(height * f9) + Math.abs(f6 * fSin);
        float f10 = (((f6 / 2.0f) + f) - ((fSin * fAbs) / 2.0f)) + this.stripeOffset;
        float f11 = ((height / 2.0f) + f) - ((fAbs * f9) / 2.0f);
        float f12 = f5 * 20.0f;
        int i = this.T;
        int i2 = 16777215 & i;
        LinearGradient linearGradient2 = new LinearGradient(f10, f11, (fSin * f12) + f10, (f9 * f12) + f11, new int[]{i, i, i2, i2}, new float[]{0.0f, 0.4f, 0.4f, 1.0f}, Shader.TileMode.REPEAT);
        Paint paint2 = this.d0;
        paint2.setShader(linearGradient2);
        canvas.drawPath(path, paint);
        canvas.drawPath(path, paint2);
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View child, long drawingTime) {
        if (this.fillProgress <= 0.0f || this.f0.isEmpty() || this.q0 == null || this.r0 == null || this.s0 == null || this.t0 == null) {
            return super.drawChild(canvas, child, drawingTime);
        }
        if (this.q0.getVisibility() == View.VISIBLE) {
            float ox = 0.0f;
            float oy = 0.0f;
            View cur = this.q0;
            while (cur != null && cur != this) {
                ox += cur.getLeft() + cur.getTranslationX();
                oy += cur.getTop() + cur.getTranslationY();
                ViewParent parent = cur.getParent();
                cur = parent instanceof View ? (View) parent : null;
            }
            if (cur == this) {
                canvas.save();
                canvas.translate(ox, oy);
                this.q0.draw(canvas);
                canvas.restore();
            }
        }
        drawClippedText(canvas, this.r0, this.j0, this.l0);
        drawClippedText(canvas, this.s0, this.k0, this.m0);
        drawClippedText(canvas, this.t0, this.j0, this.l0);
        return false;
    }

    public float getFill() {
        return this.fillProgress;
    }

    public float getGlowAlpha() {
        return this.glowAlpha;
    }

    public float getGlowBlur() {
        return this.glowBlur;
    }

    @Override // com.zayon.optimize.ui.ZyBox, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.glowAlpha > 0.0f && this.glowBlur > 0.0f) {
            canvas.save();
            canvas.clipOutPath(this.g0);
            if (this.i0 != null) {
                Paint paint = new Paint(2);
                paint.setAlpha(Math.round(td1.e(this.glowAlpha) * 255.0f));
                float f = -((this.i0.getWidth() - getWidth()) / 2);
                canvas.drawBitmap(this.i0, f, f, paint);
            } else {
                int iH = rg.h(this.U, Math.round(td1.e(this.glowAlpha) * 255.0f));
                Paint paint2 = this.e0;
                paint2.setColor(iH);
                paint2.setMaskFilter(td1.c(this.glowBlur / 2.0f));
                float fE = e(getWidth(), getHeight());
                float width = getWidth();
                float height = getHeight();
                RectF rectF = this.h0;
                rectF.set(0.0f, 0.0f, width, height);
                canvas.drawRoundRect(rectF, fE, fE, paint2);
            }
            canvas.restore();
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.q0 = findViewById(com.example.R.id.lm_hold_box);
        this.r0 = (TextView) findViewById(com.example.R.id.lm_hold_label);
        this.s0 = (TextView) findViewById(com.example.R.id.lm_hold_sub);
        this.t0 = (TextView) findViewById(com.example.R.id.lm_hold_pct);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float fE = e(getWidth(), getHeight());
        Path path = this.g0;
        path.reset();
        path.addRoundRect(new RectF(0.0f, 0.0f, i, i2), fE, fE, Path.Direction.CW);
        this.i0 = null;
        if (Build.VERSION.SDK_INT >= 28 || i <= 0 || i2 <= 0) {
            return;
        }
        float f = (this.Q * 25.0f) / 2.0f;
        int iCeil = ((int) Math.ceil(3.0f * f)) + 2;
        int i5 = iCeil * 2;
        this.i0 = Bitmap.createBitmap(i + i5, i5 + i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(this.i0);
        Paint paint = new Paint(1);
        paint.setColor(this.U);
        paint.setMaskFilter(td1.c(f));
        float f2 = iCeil;
        canvas.drawRoundRect(new RectF(f2, f2, i + iCeil, iCeil + i2), fE, fE, paint);
    }
}
