package com.example.ui.zayon.home;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;

import com.example.R;
import com.example.ui.zayon.GameIconView;
import com.example.ui.zayon.ZyBox;

import com.example.ui.zayon.hd;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/com/zayon/optimize/ui/home/HeroCardView.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/com/zayon/optimize/ui/home/HeroCardView.smali
 *
 * No decompilation error found. Numeric ids/colours replaced by named R
 * constants; names preserved. ZyBox/GameIconView and hd stay by reference.
 */
public class HeroCardView extends ZyBox {

    public static final /* synthetic */ int o0 = 0;

    public final float Q;
    public final int R;
    public final int S;
    public final int T;
    public final int U;
    public final int V;
    public int W;
    public Bitmap a0;
    public float b0;
    public float c0;
    public final Paint d0;
    public final Paint e0;
    public final Paint f0;
    public final Paint g0;
    public final RectF h0;
    public final RectF i0;
    public View j0;
    public GameIconView k0;
    public TextView l0;
    public ValueAnimator m0;
    public ValueAnimator n0;

    public HeroCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b0 = 0.9f;
        this.c0 = 2.6f;
        this.d0 = new Paint(1);
        this.e0 = new Paint(2);
        this.f0 = new Paint();
        this.g0 = new Paint();
        this.h0 = new RectF();
        this.i0 = new RectF();
        this.Q = getResources().getDisplayMetrics().density;
        this.R = context.getColor(com.example.R.color.zy_hero_scrim_0);
        this.S = context.getColor(com.example.R.color.zy_hero_scrim_70);
        this.T = context.getColor(com.example.R.color.zy_hero_scrim_100);
        this.U = context.getColor(com.example.R.color.zy_hero_sweep);
        this.V = context.getColor(com.example.R.color.zy_ice_0);
    }

    @Override // com.zayon.optimize.ui.ZyBox
    public final void d(Canvas canvas) {
        RectF rectF = this.h0;
        if (rectF.isEmpty()) {
            return;
        }
        canvas.drawRect(rectF, this.d0);
        if (this.a0 != null) {
            float f = this.b0;
            if (f > 0.0f) {
                int iRound = Math.round(f * 255.0f);
                Paint paint = this.e0;
                paint.setAlpha(iRound);
                canvas.drawBitmap(this.a0, (Rect) null, rectF, paint);
            }
        }
        Paint paint2 = this.f0;
        RectF rectF2 = this.i0;
        canvas.drawRect(rectF2, paint2);
        float fWidth = rectF2.width() * 0.45f;
        float f2 = (this.c0 * fWidth) + rectF2.left;
        canvas.save();
        canvas.translate(f2, rectF2.top - (rectF2.height() * 0.2f));
        canvas.drawRect(0.0f, 0.0f, fWidth, rectF2.height() * 1.4f, this.g0);
        canvas.restore();
    }

    public final void g(String str, String str2, Bitmap bitmap, int i) {
        this.W = i;
        i();
        ((TextView) findViewById(com.example.R.id.hero_name)).setText(str);
        ((TextView) findViewById(com.example.R.id.hero_time)).setText(str2);
        GameIconView gameIconView = this.k0;
        if (bitmap != null) {
            gameIconView.b(bitmap, i);
        } else {
            gameIconView.l = null;
            gameIconView.invalidate();
        }
        invalidate();
    }

    public final void h() {
        this.j0.animate().cancel();
        this.k0.animate().cancel();
        Object tag = this.j0.getTag(com.example.R.id.hero_text);
        if (tag instanceof ValueAnimator) {
            ((ValueAnimator) tag).cancel();
        }
        Object tag2 = this.k0.getTag(com.example.R.id.hero_icon);
        if (tag2 instanceof ValueAnimator) {
            ((ValueAnimator) tag2).cancel();
        }
        hd.d(this.m0);
        hd.d(this.n0);
    }

    public final void i() {
        RectF rectF = this.h0;
        if (rectF.isEmpty()) {
            return;
        }
        double radians = Math.toRadians(145.0d);
        float fSin = (float) Math.sin(radians);
        float f = (float) (-Math.cos(radians));
        float fAbs = Math.abs(rectF.height() * f) + Math.abs(rectF.width() * fSin);
        float fCenterX = rectF.centerX();
        float fCenterY = rectF.centerY();
        float f2 = (fSin * fAbs) / 2.0f;
        float f3 = (f * fAbs) / 2.0f;
        LinearGradient linearGradient = new LinearGradient(fCenterX - f2, fCenterY - f3, fCenterX + f2, fCenterY + f3, hd.o(this.W, 0.25f), hd.o(this.W, -0.4f), Shader.TileMode.CLAMP);
        Paint paint = this.d0;
        paint.setShader(linearGradient);
        paint.setAlpha(Math.round(127.5f));
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.j0 = findViewById(com.example.R.id.hero_text);
        this.k0 = (GameIconView) findViewById(com.example.R.id.hero_icon);
        this.l0 = (TextView) findViewById(com.example.R.id.hero_name);
    }

    @Override // com.zayon.optimize.ui.ZyBox, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float f = this.r;
        float f2 = i;
        float f3 = f2 - f;
        float f4 = i2 - f;
        RectF rectF = this.i0;
        rectF.set(f, f, f3, f4);
        float f5 = this.Q;
        this.h0.set(f - (f5 * 16.0f), f - (f5 * 16.0f), (f5 * 16.0f) + f3, (16.0f * f5) + f4);
        float f6 = rectF.left;
        float f7 = rectF.right;
        int i5 = this.S;
        int i6 = this.T;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.f0.setShader(new LinearGradient(f6, 0.0f, f7, 0.0f, new int[]{this.R, i5, i6}, new float[]{0.0f, 0.7f, 1.0f}, tileMode));
        float fWidth = rectF.width() * 0.45f;
        int i7 = this.V;
        this.g0.setShader(new LinearGradient(0.0f, 0.0f, fWidth, 0.0f, new int[]{i7, this.U, i7}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        i();
        TextView textView = this.l0;
        if (textView != null) {
            textView.setMaxWidth(Math.round((f2 - (f * 2.0f)) - (f5 * 146.0f)));
        }
    }

    public void setBackgroundImage(Bitmap bitmap) {
        this.a0 = bitmap;
        invalidate();
    }
}
