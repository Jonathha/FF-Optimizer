package com.example.ui.zayon;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.media.AudioManager;
import android.view.View;
import android.view.WindowManager;

public final class OverlaySlidersView extends View {
    public final OverlayPanelView h;
    public final OverlayTheme i;
    public final Paint j;
    public final Paint k;
    public final Paint l;
    public final Paint m;
    public final Paint n;
    public final Path o;
    public Paint p;

    public OverlaySlidersView(OverlayPanelView dm0Var) {
        super(dm0Var.getContext());
        this.j = new Paint();
        this.k = new Paint(1);
        this.l = new Paint(1);
        this.m = new Paint(1);
        this.n = new Paint(1);
        this.o = new Path();
        this.h = dm0Var;
        this.i = dm0Var.s;
    }

    public final void a(float f) {
        OverlayPanelView dm0Var = this.h;
        int iRound = Math.round(td1.e((f - dm0Var.a(160.0f)) / (this.i.c * 300.0f)) * 100.0f);
        if (iRound != dm0Var.C) {
            dm0Var.C = iRound;
            OverlayPanelController dl0Var = dm0Var.t;
            dl0Var.getClass();
            float fMax = Math.max(0.01f, iRound / 100.0f);
            dl0Var.L = fMax;
            WindowManager.LayoutParams layoutParams = dl0Var.x;
            if (layoutParams != null) {
                layoutParams.screenBrightness = fMax;
                dl0Var.f0(dl0Var.w, layoutParams);
            }
            WindowManager.LayoutParams layoutParams2 = dl0Var.A;
            if (layoutParams2 != null) {
                layoutParams2.screenBrightness = dl0Var.L;
                dl0Var.f0(dl0Var.z, layoutParams2);
            }
            invalidate();
        }
    }

    public final void b(float f) {
        OverlayPanelView dm0Var = this.h;
        int iRound = Math.round(td1.e((f - dm0Var.a(820.0f)) / (this.i.c * 300.0f)) * 100.0f);
        if (iRound != dm0Var.D) {
            dm0Var.D = iRound;
            AudioManager audioManager = dm0Var.t.r;
            if (audioManager != null) {
                try {
                    audioManager.setStreamVolume(3, Math.round((iRound / 100.0f) * audioManager.getStreamMaxVolume(3)), 0);
                } catch (SecurityException unused) {
                }
            }
            invalidate();
        }
    }

    public final void c(Canvas canvas, float f, boolean z, int i) {
        float f2;
        OverlaySlidersView gm0Var = this;
        OverlayTheme ck0Var = gm0Var.i;
        float f3 = ck0Var.c;
        OverlayPanelView dm0Var = gm0Var.h;
        float f4 = (dm0Var.x * 240.0f) + 278.0f;
        float fA = dm0Var.a(f);
        float f5 = 442.0f + f;
        float fA2 = dm0Var.a(f5);
        float fB = dm0Var.b(f4);
        float fB2 = dm0Var.b(34.0f + f4);
        int i2 = ck0Var.N;
        int i3 = 16777215 & i2;
        LinearGradient linearGradient = new LinearGradient(fA, 0.0f, fA2, 0.0f, new int[]{i3, i2, i2, i3}, new float[]{0.0f, 0.18f, 0.82f, 1.0f}, Shader.TileMode.CLAMP);
        Paint paint = gm0Var.j;
        paint.setShader(linearGradient);
        canvas.drawRect(fA, fB, fA2, fB2, paint);
        float fB3 = dm0Var.b(17.0f + f4);
        float f6 = z ? 160.0f : 820.0f;
        float f7 = z ? f + 30.0f + 11.0f : (f5 - 30.0f) - 11.0f;
        int i4 = ck0Var.r;
        Paint paint2 = gm0Var.n;
        paint2.setColor(i4);
        OverlayTheme.i(canvas, z ? "light_mode" : "volume_up", dm0Var.a(f7), fB3, f3 * 22.0f, paint2);
        String strValueOf = String.valueOf(i);
        float fC = pj.c(gm0Var.p, 0.915f, dm0Var.b(8.25f + f4));
        Paint paint3 = gm0Var.p;
        if (z) {
            OverlayTheme.d(canvas, paint3, strValueOf, dm0Var.a(f6 + 300.0f + 16.0f), fC);
        } else {
            OverlayTheme.d(canvas, paint3, strValueOf, dm0Var.a((f + 30.0f) + 28.0f) - gm0Var.p.measureText(strValueOf), fC);
        }
        float f8 = f4 + 6.0f;
        float fTan = ((float) Math.tan(Math.toRadians(40.0d))) * 2.0f * (z ? 1.0f : -1.0f);
        float f9 = f8 + 9.0f;
        gm0Var.e(canvas, f6, f9, 300.0f, 4.0f, fTan, ck0Var.k0, null);
        float f10 = (i * 300.0f) / 100.0f;
        if (f10 > 0.0f) {
            if (OverlayTheme.g()) {
                gm0Var.e(canvas, f6, f9, f10, 4.0f, fTan, 0, gm0Var.l);
            }
            gm0Var = this;
            gm0Var.e(canvas, f6, f9, f10, 4.0f, fTan, ck0Var.q, null);
        }
        float f11 = (f6 + f10) - 3.0f;
        float fTan2 = ((float) Math.tan(Math.toRadians(20.0d))) * 11.0f * (z ? 1.0f : -1.0f);
        if (OverlayTheme.g()) {
            f2 = f8;
            gm0Var.e(canvas, f11, f2, 7.0f, 22.0f, fTan2, 0, gm0Var.m);
        } else {
            f2 = f8;
        }
        e(canvas, f11, f2, 7.0f, 22.0f, fTan2, ck0Var.t, null);
    }

    public final boolean d(float f, float f2, float f3) {
        OverlayPanelView dm0Var = this.h;
        return f >= dm0Var.a(f3) && f <= dm0Var.a(f3 + 300.0f) && f2 >= dm0Var.b((dm0Var.x * 240.0f) + 278.0f) && f2 <= dm0Var.b(((dm0Var.x * 240.0f) + 278.0f) + 34.0f);
    }

    public final void e(Canvas canvas, float f, float f2, float f3, float f4, float f5, int i, Paint paint) {
        Path path = this.o;
        path.reset();
        OverlayPanelView dm0Var = this.h;
        path.moveTo(dm0Var.a(f + f5), dm0Var.b(f2));
        float f6 = f3 + f;
        path.lineTo(dm0Var.a(f6 + f5), dm0Var.b(f2));
        float f7 = f2 + f4;
        path.lineTo(dm0Var.a(f6 - f5), dm0Var.b(f7));
        path.lineTo(dm0Var.a(f - f5), dm0Var.b(f7));
        path.close();
        if (paint != null) {
            canvas.drawPath(path, paint);
            return;
        }
        Paint paint2 = this.k;
        paint2.setColor(i);
        canvas.drawPath(path, paint2);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        int iSave;
        if (this.p == null) {
            return;
        }
        OverlayPanelView dm0Var = this.h;
        float fE = 1.0f - td1.e(dm0Var.x);
        if (fE <= 0.0f) {
            return;
        }
        if (fE < 1.0f) {
            canvas2 = canvas;
            iSave = canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), Math.round(fE * 255.0f));
        } else {
            canvas2 = canvas;
            iSave = canvas2.save();
        }
        c(canvas2, 92.0f, true, dm0Var.C);
        c(canvas2, 746.0f, false, dm0Var.D);
        canvas2.restoreToCount(iSave);
    }
}
