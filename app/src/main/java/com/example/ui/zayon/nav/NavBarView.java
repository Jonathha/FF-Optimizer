package com.example.ui.zayon.nav;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.example.R;

import com.example.ui.zayon.NavTabHolder;
import com.example.ui.zayon.hd;
import com.example.ui.zayon.q10;
import com.example.ui.zayon.td1;
import com.example.ui.zayon.AnimInterpolators;
import com.example.ui.zayon.NavTabSizeTween;
import com.example.ui.zayon.NavBarScrollListener;
import com.example.ui.zayon.NavBarLayoutListener;
import com.example.ui.zayon.NavTabColorTween;

import java.util.Objects;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/com/zayon/optimize/ui/nav/NavBarView.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/com/zayon/optimize/ui/nav/NavBarView.smali
 *
 * Differences from the JADX output, taken from the Smali:
 *  - NavBarScrollListener / NavBarLayoutListener / NavTabColorTween / NavTabSizeTween are separate classes in the original (JADX inlined
 *    them as anonymous classes). Fields p and q are typed NavBarScrollListener / NavBarLayoutListener and are
 *    created with new NavBarScrollListener(this) / new NavBarLayoutListener(this); the colour tweens use
 *    new NavTabColorTween(NavTabHolder, from, to, mode) with mode 0 = background (e) and mode 1 =
 *    icon/text (f); the size tween uses new NavTabSizeTween(NavTabHolder, g, targetWidth, h,
 *    targetMargin).
 *  - a2.* and jc.* in the Smali are R8 bridge methods that only forward to the
 *    RenderNode / RenderEffect SDK calls (checked in a2.smali and jc.smali), so
 *    the SDK calls are written directly.
 * Constructor/colour/animation values (350/300/400/300 ms, AnimInterpolators.h / AnimInterpolators.a, 80dp
 * and 8dp targets, 22dp corner radius) were checked against the Smali. Only the
 * numeric colour ids were replaced by their named R constants. Original
 * field/method names are preserved. NavTabHolder, hd, q10, td1, tr, NavTabSizeTween, NavBarScrollListener, NavBarLayoutListener and
 * NavTabColorTween stay by reference.
 */
public class NavBarView extends LinearLayout {
    public static final /* synthetic */ int s = 0;
    public final float h;
    public final Paint i;
    public final Paint j;
    public final Path k;
    public final RectF l;
    public View m;
    public Object n;
    public boolean o;
    public final NavBarScrollListener p;
    public final NavBarLayoutListener q;
    public NavTabHolder[] r;

    public NavBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint(1);
        this.i = paint;
        Paint paint2 = new Paint(1);
        this.j = paint2;
        this.k = new Path();
        this.l = new RectF();
        this.o = true;
        this.p = new NavBarScrollListener(this);
        this.q = new NavBarLayoutListener(this);
        float f = getResources().getDisplayMetrics().density;
        this.h = f;
        setWillNotDraw(false);
        setOrientation(0);
        paint.setColor(context.getColor(Build.VERSION.SDK_INT >= 31 ? com.example.R.color.zy_nav_bg : com.example.R.color.zy_nav_bg_fallback));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(f);
        paint2.setColor(context.getColor(com.example.R.color.zy_white_08));
    }

    public static void b(NavTabHolder ah0Var, float f, float f2) {
        ah0Var.g = f;
        ah0Var.h = f2;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ah0Var.c.getLayoutParams();
        int iRound = Math.round(Math.min(ah0Var.i, f));
        int iRound2 = Math.round(f2);
        if (layoutParams.width == iRound && layoutParams.getMarginStart() == iRound2) {
            return;
        }
        layoutParams.width = iRound;
        layoutParams.setMarginStart(iRound2);
        ah0Var.c.setLayoutParams(layoutParams);
    }

    public final void a(String str, boolean z) {
        NavTabHolder[] ah0VarArr;
        int color = getContext().getColor(com.example.R.color.zy_accent);
        int color2 = getContext().getColor(com.example.R.color.zy_text_dim);
        int color3 = getContext().getColor(com.example.R.color.zy_accent_16);
        int color4 = getContext().getColor(com.example.R.color.zy_accent_0);
        NavTabHolder[] ah0VarArr2 = this.r;
        float f = this.h;
        if (ah0VarArr2 == null) {
            this.r = new NavTabHolder[getChildCount()];
            int i3 = 0;
            while (true) {
                ah0VarArr = this.r;
                if (i3 >= ah0VarArr.length) {
                    break;
                }
                NavTabHolder ah0Var = new NavTabHolder();
                ViewGroup viewGroup = (ViewGroup) getChildAt(i3);
                ah0Var.a = viewGroup;
                ah0Var.b = (ImageView) viewGroup.getChildAt(0);
                TextView textView = (TextView) ah0Var.a.getChildAt(1);
                ah0Var.c = textView;
                textView.setHorizontallyScrolling(true);
                ah0Var.c.setEllipsize(null);
                ah0Var.i = (float) Math.ceil(ah0Var.c.getPaint().measureText(ah0Var.c.getText().toString()));
                GradientDrawable gradientDrawable = new GradientDrawable();
                ah0Var.d = gradientDrawable;
                gradientDrawable.setCornerRadius(22.0f * f);
                ah0Var.a.setBackground(ah0Var.d);
                this.r[i3] = ah0Var;
                i3++;
            }
            ah0VarArr2 = ah0VarArr;
        }
        int length = ah0VarArr2.length;
        int i4 = 0;
        while (i4 < length) {
            final NavTabHolder ah0Var2 = ah0VarArr2[i4];
            boolean zEquals = str.equals(ah0Var2.a.getTag());
            final int i5 = zEquals ? color3 : color4;
            final int i6 = zEquals ? color : color2;
            float f2 = zEquals ? 80.0f * f : 0.0f;
            float f3 = zEquals ? 8.0f * f : 0.0f;
            float f4 = zEquals ? 1.0f : 0.0f;
            hd.d(ah0Var2.j);
            hd.d(ah0Var2.k);
            hd.d(ah0Var2.l);
            hd.d(ah0Var2.m);
            if (z) {
                final int i7 = ah0Var2.e;
                final int i8 = ah0Var2.f;
                final float f5 = ah0Var2.g;
                final float f6 = ah0Var2.h;
                PathInterpolator pathInterpolator = AnimInterpolators.h;
                ah0Var2.j = hd.t(0.0f, 1.0f, 350L, 0L, pathInterpolator, new NavTabColorTween(ah0Var2, i7, i5, 0));
                ah0Var2.k = hd.t(0.0f, 1.0f, 300L, 0L, pathInterpolator, new NavTabColorTween(ah0Var2, i8, i6, 1));
                ah0Var2.l = hd.t(0.0f, 1.0f, 400L, 0L, AnimInterpolators.a, new NavTabSizeTween(ah0Var2, f5, f2, f6, f3));
                float alpha = ah0Var2.c.getAlpha();
                TextView textView2 = ah0Var2.c;
                Objects.requireNonNull(textView2);
                ah0Var2.m = hd.t(alpha, f4, 300L, 0L, pathInterpolator, new q10(textView2, 2));
            } else {
                ah0Var2.e = i5;
                ah0Var2.d.setColor(i5);
                ah0Var2.f = i6;
                ah0Var2.b.setColorFilter(i6);
                ah0Var2.c.setTextColor(i6);
                b(ah0Var2, f2, f3);
                ah0Var2.c.setAlpha(f4);
            }
            i4++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnScrollChangedListener(this.p);
        getViewTreeObserver().addOnGlobalLayoutListener(this.q);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        getViewTreeObserver().removeOnScrollChangedListener(this.p);
        getViewTreeObserver().removeOnGlobalLayoutListener(this.q);
        super.onDetachedFromWindow();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        int width = getWidth();
        int height = getHeight();
        if (Build.VERSION.SDK_INT >= 31 && this.n != null && this.m != null && canvas.isHardwareAccelerated()) {
            RenderNode renderNodeE = (RenderNode) this.n;
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            this.m.getLocationInWindow(iArr);
            getLocationInWindow(iArr2);
            renderNodeE.setPosition(0, 0, this.m.getWidth(), this.m.getHeight());
            this.m.draw(renderNodeE.beginRecording());
            renderNodeE.endRecording();
            canvas.save();
            canvas.clipPath(this.k);
            canvas.translate(iArr[0] - iArr2[0], iArr[1] - iArr2[1]);
            canvas.drawRenderNode(renderNodeE);
            canvas.restore();
        }
        float f = width;
        float f2 = height;
        RectF rectF = this.l;
        rectF.set(0.0f, 0.0f, f, f2);
        float f3 = f2 / 2.0f;
        canvas.drawRoundRect(rectF, f3, f3, this.i);
        float f4 = this.h / 2.0f;
        rectF.set(f4, f4, f - f4, f2 - f4);
        float f5 = f3 - f4;
        canvas.drawRoundRect(rectF, f5, f5, this.j);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Path path = this.k;
        path.reset();
        float f = i2;
        RectF rectF = new RectF(0.0f, 0.0f, i, f);
        float f2 = f / 2.0f;
        path.addRoundRect(rectF, f2, f2, Path.Direction.CW);
    }

    public void setBackdropLive(boolean z) {
        if (z == this.o) {
            return;
        }
        this.o = z;
        if (z) {
            invalidate();
        }
    }

    public void setBackdropSource(View view) {
        this.m = view;
        if (Build.VERSION.SDK_INT >= 31) {
            RenderNode renderNodeD = new RenderNode("navBackdrop");
            float fS = td1.s(this.h * 24.0f);
            renderNodeD.setRenderEffect(RenderEffect.createBlurEffect(fS, fS, Shader.TileMode.CLAMP));
            this.n = renderNodeD;
        }
    }
}
