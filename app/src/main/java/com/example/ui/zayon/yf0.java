package com.example.ui.zayon;

import com.example.R;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.PathInterpolator;
import java.util.Objects;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/yf0.smali */
public final class yf0 extends View {
    public final int A;
    public final int B;
    public final int C;
    public final int D;
    public final int E;
    public final int F;
    public boolean G;
    public final boolean[] H;
    public final InterpolatedFloat I;
    public final InterpolatedFloat J;
    public final InterpolatedFloat K;
    public final InterpolatedFloat[] L;
    public final InterpolatedFloat[] M;
    public int N;
    public boolean O;
    public final float h;
    public final vx2 i;
    public final Paint j;
    public final Paint k;
    public final Paint l;
    public final Path m;
    public final RectF n;
    public final Paint o;
    public final Paint p;
    public final Paint q;
    public final String r;
    public final String[] s;
    public final String[] t;
    public final int u;
    public final int v;
    public final int w;
    public final int x;
    public final int y;
    public final int z;

    public yf0(OverlayTheme ck0Var, boolean z, boolean[] zArr, vx2 vx2Var) {
        super(ck0Var.a);
        this.j = new Paint(1);
        Paint paint = new Paint(1);
        this.k = paint;
        this.l = new Paint(1);
        this.m = new Path();
        this.n = new RectF();
        this.H = new boolean[7];
        PathInterpolator pathInterpolator = AnimInterpolators.h;
        this.I = new InterpolatedFloat(250, pathInterpolator);
        this.J = new InterpolatedFloat(300, AnimInterpolators.b);
        this.K = new InterpolatedFloat(250, pathInterpolator);
        this.L = new InterpolatedFloat[7];
        this.M = new InterpolatedFloat[7];
        this.N = -100;
        float f = ck0Var.e;
        this.h = f;
        this.i = vx2Var;
        paint.setStyle(Paint.Style.STROKE);
        int iC = c(com.example.R.color.zy_accent);
        this.u = iC;
        this.v = c(com.example.R.color.zy_accent_25);
        this.w = c(com.example.R.color.zy_accent_55);
        this.x = c(com.example.R.color.zy_white_06);
        this.y = c(com.example.R.color.zy_white_14);
        this.z = c(com.example.R.color.zy_res_white_30);
        this.A = c(com.example.R.color.zy_ov_hex);
        this.B = c(com.example.R.color.zy_on_accent);
        int iC2 = c(com.example.R.color.zy_text);
        int iC3 = c(com.example.R.color.zy_text_hi);
        this.C = iC3;
        this.D = c(com.example.R.color.zy_text_mute);
        this.E = c(com.example.R.color.zy_mon_panel_0);
        this.F = c(com.example.R.color.zy_mon_panel_1);
        this.o = OverlayTheme.l(ck0Var.m, 22.0f, 0.0f, iC2, f);
        this.p = OverlayTheme.l(ck0Var.k, 16.0f, 0.0f, iC3, f);
        this.q = OverlayTheme.l(ck0Var.p, 9.0f, 0.0f, iC, f);
        Context context = ck0Var.a;
        this.r = context.getString(com.example.R.string.hd_mon_title);
        String[] strArr = (String[]) a91.j.clone();
        this.t = strArr;
        strArr[6] = context.getString(com.example.R.string.mo_mon_tag_clock);
        this.s = new String[]{context.getString(com.example.R.string.mo_mon_name_cpu), context.getString(com.example.R.string.mo_mon_name_gpu), context.getString(com.example.R.string.mo_mon_name_ram), context.getString(com.example.R.string.mo_mon_name_bat), context.getString(com.example.R.string.mo_mon_name_tmp), context.getString(com.example.R.string.mo_mon_name_fps), context.getString(com.example.R.string.mo_mon_name_clock)};
        for (int i = 0; i < 7; i++) {
            this.L[i] = new InterpolatedFloat(200, AnimInterpolators.h);
            this.M[i] = new InterpolatedFloat(300, AnimInterpolators.b);
        }
        g(z, zArr, false);
        setAlpha(0.0f);
        animate().alpha(1.0f).setDuration(120L).setInterpolator(AnimInterpolators.h).start();
    }

    public static void d(Path path, float f, float f2, float f3, float f4, float f5) {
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
    }

    public static void f(Path path, float f, float f2, float f3, float f4, float f5) {
        path.reset();
        float f6 = f + f5;
        path.moveTo(f6, f2);
        float f7 = f3 + f;
        float f8 = f7 - f5;
        path.lineTo(f8, f2);
        float f9 = f2 + f5;
        path.lineTo(f7, f9);
        float f10 = f2 + f4;
        float f11 = f10 - f5;
        path.lineTo(f7, f11);
        path.lineTo(f8, f10);
        path.lineTo(f6, f10);
        path.lineTo(f, f11);
        path.lineTo(f, f9);
        path.close();
    }

    public final float a(float f) {
        float width = getWidth();
        float f2 = this.h;
        return (f * f2) + (width - (460.0f * f2));
    }

    public final float b(float f) {
        float height = getHeight() / 2.0f;
        float f2 = this.h;
        return (f * f2) + ((-192.0f) * f2) + height;
    }

    public final int c(int i) {
        return HueShiftContextWrapper.a(getContext(), i);
    }

    public final int e(float f, float f2) {
        int i;
        float width = getWidth();
        float f3 = this.h;
        float f4 = (f - (width - (460.0f * f3))) / f3;
        float height = (f2 - (((-192.0f) * f3) + (getHeight() / 2.0f))) / f3;
        if (f4 < 0.0f || height < 0.0f || f4 > 420.0f || height > 448.0f) {
            return -1;
        }
        if (Math.abs(f4 - 306.0f) <= 18.0f && Math.abs(height - 44.0f) <= 18.0f) {
            return -3;
        }
        if (f4 >= 336.0f && f4 <= 394.0f && Math.abs(height - 44.0f) <= 16.0f) {
            return -4;
        }
        if (f4 < 26.0f || f4 > 394.0f || height < 76.0f || (i = (int) ((height - 76.0f) / 51.0f)) < 0 || i >= 7) {
            return -2;
        }
        return i;
    }

    public final void g(boolean z, boolean[] zArr, boolean z2) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.G = z;
        boolean[] zArr2 = this.H;
        System.arraycopy(zArr, 0, zArr2, 0, zArr2.length);
        float f = z ? 1.0f : 0.0f;
        InterpolatedFloat xf0Var = this.K;
        InterpolatedFloat xf0Var2 = this.J;
        InterpolatedFloat xf0Var3 = this.I;
        if (z2) {
            xf0Var3.c(f, jUptimeMillis);
            xf0Var2.c(f, jUptimeMillis);
            xf0Var.c(z ? 1.0f : 0.4f, jUptimeMillis);
        } else {
            xf0Var3.e = f;
            xf0Var3.d = f;
            xf0Var3.f = -1L;
            xf0Var2.e = f;
            xf0Var2.d = f;
            xf0Var2.f = -1L;
            float f2 = z ? 1.0f : 0.4f;
            xf0Var.e = f2;
            xf0Var.d = f2;
            xf0Var.f = -1L;
        }
        for (int i = 0; i < zArr2.length; i++) {
            float f3 = zArr2[i] ? 1.0f : 0.0f;
            InterpolatedFloat[] xf0VarArr = this.M;
            InterpolatedFloat[] xf0VarArr2 = this.L;
            if (z2) {
                xf0VarArr2[i].c(f3, jUptimeMillis);
                xf0VarArr[i].c(f3, jUptimeMillis);
            } else {
                InterpolatedFloat xf0Var4 = xf0VarArr2[i];
                xf0Var4.e = f3;
                xf0Var4.d = f3;
                xf0Var4.f = -1L;
                InterpolatedFloat xf0Var5 = xf0VarArr[i];
                xf0Var5.e = f3;
                xf0Var5.d = f3;
                xf0Var5.f = -1L;
            }
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint;
        long jUptimeMillis = SystemClock.uptimeMillis();
        float fA = a(0.0f);
        float fB = b(0.0f);
        float f = this.h;
        Path path = this.m;
        f(path, fA, fB, f * 420.0f, f * 448.0f, f * 20.0f);
        LinearGradient linearGradient = new LinearGradient(0.0f, b(0.0f), 0.0f, b(448.0f), this.E, this.F, Shader.TileMode.CLAMP);
        Paint paint2 = this.j;
        paint2.setShader(linearGradient);
        canvas.drawPath(path, paint2);
        paint2.setShader(null);
        float f2 = 0.75f * f;
        float f3 = f2 * 2.0f;
        f(path, a(0.0f) + f2, b(0.0f) + f2, (f * 420.0f) - f3, (448.0f * f) - f3, (f * 20.0f) - (f2 * 0.6f));
        Paint paint3 = this.k;
        int i = this.u;
        paint3.setColor(i);
        paint3.setStrokeWidth(f * 1.5f);
        canvas.drawPath(path, paint3);
        Paint paint4 = this.l;
        paint4.setColor(i);
        float f4 = f;
        OverlayTheme.i(canvas, "monitoring", a(38.0f), b(44.0f), 24.0f * f, paint4);
        wf0.b(canvas, this.o, false, this.r, a(62.0f), b(44.0f));
        int i2 = this.D;
        paint4.setColor(i2);
        OverlayTheme.i(canvas, "restart_alt", a(306.0f), b(44.0f), f4 * 22.0f, paint4);
        InterpolatedFloat xf0Var = this.I;
        float fA2 = xf0Var.a(jUptimeMillis);
        InterpolatedFloat xf0Var2 = this.J;
        float fA3 = xf0Var2.a(jUptimeMillis);
        float fA4 = a(336.0f);
        Path path2 = path;
        float fB2 = b(28.0f);
        float fA5 = a(394.0f);
        float fB3 = b(60.0f);
        RectF rectF = this.n;
        rectF.set(fA4, fB2, fA5, fB3);
        int i3 = this.v;
        int i4 = this.x;
        paint2.setColor(hd.n(fA2, i4, i3));
        canvas.drawRoundRect(rectF, f4 * 16.0f, 16.0f * f4, paint2);
        rectF.inset(f4 * 0.5f, 0.5f * f4);
        paint3.setColor(hd.n(fA2, this.y, i));
        paint3.setStrokeWidth(f4);
        canvas.drawRoundRect(rectF, f4 * 15.5f, 15.5f * f4, paint3);
        float f5 = 26.0f;
        paint2.setColor(hd.n(fA2, i2, i));
        canvas.drawCircle(a((fA3 * 26.0f) + 4.0f + 337.0f + 11.0f), b(44.0f), 11.0f * f4, paint2);
        boolean z = xf0Var.b() || xf0Var2.b();
        InterpolatedFloat xf0Var3 = this.K;
        float fA6 = xf0Var3.a(jUptimeMillis);
        boolean zB = z | xf0Var3.b();
        Paint paint5 = paint4;
        int iSaveLayerAlpha = canvas.saveLayerAlpha(a(0.0f), b(76.0f), a(420.0f), b(433.0f), Math.round(fA6 * 255.0f));
        int i5 = 0;
        while (i5 < 7) {
            float f6 = (i5 * 51.0f) + 76.0f;
            paint2.setColor(i4);
            int i6 = iSaveLayerAlpha;
            float f7 = f6 + 1.0f;
            Paint paint6 = paint2;
            int i7 = i5;
            canvas.drawRect(a(f5), b(f6), a(394.0f), b(f7), paint6);
            float f8 = f7 + 25.0f;
            String str = this.t[i7];
            float fA7 = a(f5);
            float fB4 = b(f8);
            float f9 = fB4 - (9.0f * f4);
            float f10 = 34.0f * f4;
            float f11 = f4 * 5.0f;
            path2.reset();
            int i8 = i4;
            Path path3 = path2;
            path3.moveTo(fA7 + f11, f9);
            float f12 = fA7 + f10;
            path3.lineTo(f12, f9);
            float f13 = f9 + (18.0f * f4);
            path3.lineTo(f12 - f11, f13);
            path3.lineTo(fA7, f13);
            path3.close();
            paint6.setColor(this.w);
            canvas.drawPath(path3, paint6);
            float f14 = f4 * 1.5f;
            float f15 = f4 * 4.0f;
            path3.reset();
            float f16 = fA7 + f14;
            float f17 = f9 + f14;
            path3.moveTo(f16 + f15, f17);
            float f18 = f12 - f14;
            path3.lineTo(f18, f17);
            float f19 = f13 - f14;
            path3.lineTo(f18 - f15, f19);
            path3.lineTo(f16, f19);
            path3.close();
            int i9 = this.A;
            paint6.setColor(i9);
            canvas.drawPath(path3, paint6);
            Paint paint7 = this.q;
            float f20 = f4;
            wf0.b(canvas, paint7, true, str, ((f10 - paint7.measureText(str)) / 2.0f) + fA7, fB4);
            InterpolatedFloat[] xf0VarArr = this.L;
            float fA8 = xf0VarArr[i7].a(jUptimeMillis);
            InterpolatedFloat[] xf0VarArr2 = this.M;
            float fA9 = xf0VarArr2[i7].a(jUptimeMillis);
            boolean z2 = zB | (xf0VarArr[i7].b() || xf0VarArr2[i7].b());
            this.p.setColor(hd.n(fA8, i2, this.C));
            long j = jUptimeMillis;
            wf0.b(canvas, this.p, false, this.s[i7], a(72.0f), b(f8));
            float f21 = f8 - 14.0f;
            d(path3, a(366.0f), b(f21), f20 * 28.0f, f20 * 28.0f, f20 * 6.0f);
            paint6.setColor(hd.n(fA8, this.z, i));
            canvas.drawPath(path3, paint6);
            float f22 = f20 * 1.5f;
            float fA10 = a(366.0f) + f22;
            float fB5 = b(f21) + f22;
            float f23 = f22 * 2.0f;
            d(path3, fA10, fB5, (f20 * 28.0f) - f23, (f20 * 28.0f) - f23, f20 * 5.0f);
            paint6.setColor(hd.n(fA8, i9, i));
            canvas.drawPath(path3, paint6);
            if (fA9 > 0.001f) {
                canvas.save();
                canvas.scale(fA9, fA9, a(380.0f), b(f8));
                paint5.setColor(this.B);
                paint = paint5;
                OverlayTheme.i(canvas, "check", a(380.0f), b(f8), f20 * 20.0f, paint);
                canvas.restore();
            } else {
                paint = paint5;
            }
            i5 = i7 + 1;
            paint5 = paint;
            iSaveLayerAlpha = i6;
            paint2 = paint6;
            path2 = path3;
            i4 = i8;
            f4 = f20;
            zB = z2;
            jUptimeMillis = j;
            f5 = 26.0f;
        }
        canvas.restoreToCount(iSaveLayerAlpha);
        if (zB) {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.O) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.N = e(motionEvent.getX(), motionEvent.getY());
                return true;
            }
            if (actionMasked == 1) {
                int iE = e(motionEvent.getX(), motionEvent.getY());
                if (iE == this.N) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    vx2 vx2Var = this.i;
                    if (iE == -1) {
                        if (!this.O) {
                            this.O = true;
                            setPivotX(getWidth() / 2.0f);
                            setPivotY(getHeight() / 2.0f);
                            ViewPropertyAnimator interpolator = animate().alpha(0.0f).scaleX(0.97f).scaleY(0.97f).setDuration(160L).setInterpolator(AnimInterpolators.a);
                            Objects.requireNonNull(vx2Var);
                            interpolator.withEndAction(new y4(17, vx2Var)).start();
                        }
                    } else if (iE == -3) {
                        OverlayPanelController dl0Var = (OverlayPanelController) vx2Var.j;
                        t00 t00Var = dl0Var.h0;
                        SharedPreferences.Editor editorPutBoolean = ((SharedPreferences) t00Var.c.i).edit().putBoolean("on", false).putBoolean("collapsed", false);
                        for (int i = 0; i < 7; i++) {
                            editorPutBoolean.putBoolean(b60.l(i, "en_"), a91.l[i]);
                        }
                        editorPutBoolean.apply();
                        t00Var.c();
                        wf0 wf0Var = t00Var.f;
                        if (wf0Var != null) {
                            boolean[] zArr = t00Var.p;
                            boolean[] zArr2 = wf0Var.z;
                            System.arraycopy(zArr, 0, zArr2, 0, zArr2.length);
                            wf0Var.invalidate();
                            t00Var.b();
                        }
                        t00Var.f();
                        yf0 yf0Var = ((yf0[]) vx2Var.i)[0];
                        if (yf0Var != null) {
                            t00 t00Var2 = dl0Var.h0;
                            yf0Var.g(t00Var2.q, (boolean[]) t00Var2.p.clone(), true);
                        }
                    } else if (iE == -4) {
                        boolean z = this.G;
                        this.G = !z;
                        this.I.c(!z ? 1.0f : 0.0f, jUptimeMillis);
                        this.J.c(this.G ? 1.0f : 0.0f, jUptimeMillis);
                        this.K.c(this.G ? 1.0f : 0.4f, jUptimeMillis);
                        invalidate();
                        boolean z2 = this.G;
                        t00 t00Var3 = ((OverlayPanelController) vx2Var.j).h0;
                        t00Var3.q = z2;
                        ((SharedPreferences) t00Var3.c.i).edit().putBoolean("on", z2).apply();
                        t00Var3.f();
                    } else if (iE >= 0) {
                        boolean[] zArr3 = this.H;
                        boolean z3 = zArr3[iE];
                        zArr3[iE] = !z3;
                        this.L[iE].c(!z3 ? 1.0f : 0.0f, jUptimeMillis);
                        this.M[iE].c(zArr3[iE] ? 1.0f : 0.0f, jUptimeMillis);
                        invalidate();
                        boolean z4 = zArr3[iE];
                        t00 t00Var4 = ((OverlayPanelController) vx2Var.j).h0;
                        boolean[] zArr4 = t00Var4.p;
                        zArr4[iE] = z4;
                        ((SharedPreferences) t00Var4.c.i).edit().putBoolean("en_" + iE, z4).apply();
                        wf0 wf0Var2 = t00Var4.f;
                        if (wf0Var2 != null) {
                            boolean[] zArr5 = wf0Var2.z;
                            System.arraycopy(zArr4, 0, zArr5, 0, zArr5.length);
                            wf0Var2.invalidate();
                            t00Var4.b();
                        }
                        if (t00Var4.q && t00Var4.k && !t00Var4.m) {
                            t00Var4.d.h(zArr4);
                        }
                    }
                }
                this.N = -100;
                return true;
            }
            if (actionMasked == 3) {
                this.N = -100;
                return true;
            }
        }
        return true;
    }
}
