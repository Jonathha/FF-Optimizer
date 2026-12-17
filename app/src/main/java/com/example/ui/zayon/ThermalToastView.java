package com.example.ui.zayon;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Typeface;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import com.example.R;

/*
 * Reconstructed from:
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/g40.smali
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/f40.smali
 *
 * Floating thermal/RAM cooling toast overlay view.
 * Semantically renamed from g40 -> ThermalToastView (with f40 AnimatorListenerAdapter inlined).
 */
public final class ThermalToastView extends View {
    public static final PathInterpolator A = new PathInterpolator(0.2f, 0.0f, 0.0f, 1.0f);
    public static final PathInterpolator B = new PathInterpolator(0.4f, 0.0f, 1.0f, 1.0f);
    public static final PathInterpolator C = new PathInterpolator(0.42f, 0.0f, 0.58f, 1.0f);

    public final float h;
    public final int i;
    public final int j;
    public final String k;
    public final String l;
    public final String m;
    public final boolean n;
    public final ValueAnimator o;
    public float p;
    public final Paint q;
    public final Paint r;
    public final Paint s;
    public final Path t;
    public final Paint u;
    public final Paint v;
    public final Paint w;
    public final int x;
    public final int y;
    public final int z;

    public ThermalToastView(OverlayTheme theme, int level, float tempC, boolean ramFreed, final OverlayResolutionBridge bridge) {
        super(theme.a);
        this.q = new Paint(1);
        Paint borderPaint = new Paint(1);
        this.r = borderPaint;
        this.s = new Paint(1);
        this.t = new Path();
        Typeface boldFace = theme.p;
        this.h = theme.b;
        this.i = level;

        Context context = getContext();
        int accentColor = HueShiftContextWrapper.a(context, level == 2 ? com.example.R.color.zy_mc_danger : com.example.R.color.zy_heat_warm);
        this.j = accentColor;
        this.x = HueShiftContextWrapper.a(context, com.example.R.color.zy_ov_hex);
        this.y = HueShiftContextWrapper.a(context, com.example.R.color.zy_on_accent);
        this.z = HueShiftContextWrapper.a(context, com.example.R.color.zy_accent);

        this.k = context.getString(level == 2 ? com.example.R.string.fx_toast_title_hot : com.example.R.string.fx_toast_title_warm);
        this.l = Math.round(tempC) + "°C";
        this.n = level == 2 && ramFreed;
        int msgRes;
        if (level == 1) {
            msgRes = com.example.R.string.fx_toast_msg_warm;
        } else if (ramFreed) {
            msgRes = com.example.R.string.fx_toast_msg_ram;
        } else {
            msgRes = com.example.R.string.fx_toast_msg_cool;
        }
        this.m = context.getString(msgRes);

        borderPaint.setStyle(Paint.Style.STROKE);
        borderPaint.setStrokeWidth(1.0f);

        this.u = OverlayTheme.l(boldFace, 10.5f, 0.16f, HueShiftContextWrapper.a(context, com.example.R.color.zy_text_hi), 1.0f);
        this.v = OverlayTheme.l(boldFace, 12.0f, 0.04f, accentColor, 1.0f);
        this.w = OverlayTheme.l(theme.k, 10.0f, 0.0f, HueShiftContextWrapper.a(context, com.example.R.color.zy_mc_mid), 1.0f);

        ValueAnimator animator = ValueAnimator.ofFloat(0.0f, 4400.0f);
        this.o = animator;
        animator.setDuration(4400L);
        animator.setInterpolator(new LinearInterpolator());
        animator.addUpdateListener(new x5(11, this));
        animator.addListener(new AnimatorListenerAdapter() {
            private boolean canceled;

            @Override
            public void onAnimationCancel(Animator animation) {
                this.canceled = true;
            }

            @Override
            public void onAnimationEnd(Animator animation) {
                if (!this.canceled) {
                    bridge.a.l.post(new ik0(bridge, 8, ThermalToastView.this));
                }
            }
        });
    }

    public final Path a(float left, float top, float width, float height, float chamfer) {
        Path path = this.t;
        path.reset();
        path.moveTo(left + chamfer, top);
        float right = left + width;
        path.lineTo(right, top);
        float bottom = top + height;
        path.lineTo(right, bottom - chamfer);
        path.lineTo(right - chamfer, bottom);
        path.lineTo(left, bottom);
        path.lineTo(left, top + chamfer);
        path.close();
        return path;
    }

    @Override
    protected void onDetachedFromWindow() {
        this.o.cancel();
        super.onDetachedFromWindow();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        float t = this.p;
        float alphaFactor;
        float yOffset;
        if (t < 220.0f) {
            float interp = A.getInterpolation(t / 220.0f);
            yOffset = (1.0f - interp) * (-12.0f);
            alphaFactor = interp;
        } else if (t < 4220.0f) {
            yOffset = 0.0f;
            alphaFactor = 1.0f;
        } else {
            float interp = B.getInterpolation(Math.min(1.0f, ((t - 220.0f) - 4000.0f) / 180.0f));
            alphaFactor = 1.0f - interp;
            yOffset = (-8.0f) * interp;
        }
        if (alphaFactor <= 0.0f) {
            return;
        }

        canvas.save();
        float scale = this.h;
        canvas.scale(scale, scale);
        canvas.translate(1.0f, yOffset + 12.0f);
        int saveCount = canvas.saveLayerAlpha(-1.0f, -1.0f, 237.0f, 45.0f, Math.round(alphaFactor * 255.0f));

        Paint fillPaint = this.q;
        fillPaint.setColor(OverlayTheme.a(this.x, 0.94f));
        canvas.drawPath(a(0.0f, 0.0f, 236.0f, 44.0f, 10.0f), fillPaint);

        int level = this.i;
        float borderAlpha = level == 2 ? 1.0f : 0.55f;
        if (level == 2) {
            float cur = this.p;
            if (cur > 220.0f && cur < 820.0f) {
                float pulse = C.getInterpolation((cur - 220.0f) / 600.0f);
                float tri = pulse < 0.5f ? pulse * 2.0f : (1.0f - pulse) * 2.0f;
                borderAlpha = 1.0f - (tri * 0.6f);
            }
        }
        int baseAccent = this.j;
        Paint strokePaint = this.r;
        strokePaint.setColor(OverlayTheme.a(baseAccent, borderAlpha));
        canvas.drawPath(a(0.5f, 0.5f, 235.0f, 43.0f, 10.0f), strokePaint);

        fillPaint.setColor(level == 2 ? baseAccent : OverlayTheme.a(baseAccent, 0.16f));
        canvas.drawPath(a(8.0f, 8.0f, 28.0f, 28.0f, 5.0f), fillPaint);

        Paint iconPaint = this.s;
        iconPaint.setColor(level == 2 ? this.y : baseAccent);
        OverlayTheme.i(canvas, "device_thermostat", 22.0f, 22.0f, 18.0f, iconPaint);

        canvas.save();
        canvas.clipRect(46.0f, 0.0f, 224.0f, 44.0f);
        OverlayTheme.d(canvas, this.u, this.k, 46.0f, 19.98f);
        float tempX = 46.0f + this.u.measureText(this.k) + 6.0f;
        OverlayTheme.d(canvas, this.v, this.l, tempX, 19.98f);
        float msgX = 46.0f;
        if (this.n) {
            iconPaint.setColor(this.z);
            OverlayTheme.i(canvas, "check_circle", 52.0f, 29.5f, 12.0f, iconPaint);
            msgX = 62.0f;
        }
        OverlayTheme.d(canvas, this.w, this.m, msgX, 33.42f);
        canvas.restore();

        float cur = this.p;
        float barRatio;
        if (cur <= 220.0f) {
            barRatio = 1.0f;
        } else if (cur >= 4220.0f) {
            barRatio = 0.0f;
        } else {
            barRatio = 1.0f - ((cur - 220.0f) / 4000.0f);
        }
        if (barRatio > 0.0f) {
            fillPaint.setColor(OverlayTheme.a(baseAccent, 0.6f));
            canvas.drawRect(10.0f, 38.5f, (barRatio * 216.0f) + 10.0f, 40.0f, fillPaint);
        }

        canvas.restoreToCount(saveCount);
        canvas.restore();
    }
}
