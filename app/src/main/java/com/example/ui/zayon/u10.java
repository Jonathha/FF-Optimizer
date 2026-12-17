package com.example.ui.zayon;

import com.example.R;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import java.util.Locale;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/u10.smali */
public final class u10 extends View {
    public final Matrix A;
    public float B;
    public float C;
    public long D;
    public String E;
    public float F;
    public float G;
    public float H;
    public long I;
    public float J;
    public float K;
    public float L;
    public long M;
    public float N;
    public float O;
    public float P;
    public float Q;
    public boolean R;
    public final /* synthetic */ v10 S;
    public final Paint h;
    public final Paint i;
    public final Paint j;
    public final Paint k;
    public final Paint l;
    public final ColorMatrix m;
    public final RectF n;
    public final int o;
    public final int p;
    public final int q;
    public final int r;
    public final int s;
    public final int t;
    public final int u;
    public final int v;
    public Paint w;
    public Paint x;
    public final Bitmap y;
    public BitmapShader z;

    /* JADX WARN: Illegal instructions before constructor call */
    public u10(v10 v10Var) {
        super(v10Var.a.a);
        this.S = v10Var;
        OverlayTheme ck0Var = v10Var.a;
        this.h = new Paint(1);
        Paint paint = new Paint(1);
        this.i = paint;
        Paint paint2 = new Paint(1);
        this.j = paint2;
        this.k = new Paint(1);
        this.l = new Paint(3);
        this.m = new ColorMatrix();
        this.n = new RectF();
        this.A = new Matrix();
        this.B = -1.0f;
        this.D = -1L;
        this.E = "";
        this.K = 1.0f;
        this.L = 1.0f;
        this.o = HueShiftContextWrapper.a(ck0Var.a, com.example.R.color.zy_ov_timer_bg);
        Context context = ck0Var.a;
        this.p = HueShiftContextWrapper.a(context, com.example.R.color.zy_accent_25);
        this.q = HueShiftContextWrapper.a(context, com.example.R.color.zy_accent_15);
        this.r = HueShiftContextWrapper.a(context, com.example.R.color.zy_accent);
        this.s = HueShiftContextWrapper.a(context, com.example.R.color.zy_pf_warm);
        this.t = HueShiftContextWrapper.a(context, com.example.R.color.zy_text_hi);
        this.u = HueShiftContextWrapper.a(context, com.example.R.color.zy_text_soft);
        this.v = HueShiftContextWrapper.a(context, com.example.R.color.zy_white_06);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        String str = v10Var.c;
        Bitmap appIcon = null;
        if (str != null) {
            try {
                Drawable applicationIcon = ck0Var.a.getPackageManager().getApplicationIcon(str);
                int iMax = Math.max(1, Math.round(ck0Var.e * 26.0f * 2.0f));
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMax, iMax, Bitmap.Config.ARGB_8888);
                applicationIcon.setBounds(0, 0, iMax, iMax);
                applicationIcon.draw(new Canvas(bitmapCreateBitmap));
                appIcon = bitmapCreateBitmap;
            } catch (Exception unused) {
            }
        }
        this.y = appIcon;
        c();
        int iB = (int) ((this.S.b() / 1000) % 60);
        float f = (iB == 0 ? 60 : iB) / 60.0f;
        this.G = f;
        this.F = f;
        this.H = f;
        float f2 = v10Var.m ? 1.0f : 0.45f;
        this.K = f2;
        this.J = f2;
        this.L = f2;
    }

    public final void a() {
        this.F = this.H;
        int iB = (int) ((this.S.b() / 1000) % 60);
        if (iB == 0) {
            iB = 60;
        }
        this.G = iB / 60.0f;
        this.I = SystemClock.uptimeMillis();
        invalidate();
    }

    public final void b() {
        Bitmap bitmap = this.y;
        if (bitmap == null) {
            return;
        }
        if (this.z == null) {
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
            this.z = bitmapShader;
            this.l.setShader(bitmapShader);
        }
        float f = this.S.a.e;
        float height = getHeight() > 0 ? getHeight() : 44.0f * f;
        float width = (26.0f * f) / bitmap.getWidth();
        Matrix matrix = this.A;
        matrix.setScale(width, width);
        matrix.postTranslate(10.0f * f, (f * 5.0f) + pj.b(f, 36.0f, height, 2.0f));
        this.z.setLocalMatrix(matrix);
    }

    public final void c() {
        OverlayTheme ck0Var = this.S.a;
        float f = ck0Var.e;
        this.w = OverlayTheme.l(ck0Var.j, 8.0f, 0.26f, this.r, f);
        Paint paintL = OverlayTheme.l(ck0Var.p, 17.0f, 0.03f, this.t, f);
        this.x = paintL;
        this.C = Math.max(f * 80.0f, paintL.measureText("00:00:00"));
        b();
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        v10 v10Var = this.S;
        float f2 = v10Var.a.e;
        float width = getWidth();
        float height = getHeight();
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j = this.I;
        float fMin = j == 0 ? 1.0f : Math.min(1.0f, (jUptimeMillis - j) / 950.0f);
        float f3 = this.F;
        this.H = pj.w(this.G, f3, fMin, f3);
        long j2 = this.M;
        float fMin2 = j2 == 0 ? 1.0f : Math.min(1.0f, (jUptimeMillis - j2) / 300.0f);
        float f4 = this.J;
        this.L = pj.w(this.K, f4, fMin2, f4);
        boolean z = v10Var.m;
        int i = this.s;
        int i2 = z ? this.r : i;
        RectF rectF = this.n;
        rectF.set(0.0f, 0.0f, width, height);
        int i3 = this.o;
        Paint paint = this.h;
        paint.setColor(i3);
        float f5 = height / 2.0f;
        canvas.drawRoundRect(rectF, f5, f5, paint);
        float f6 = f2 / 2.0f;
        rectF.inset(f6, f6);
        Paint paint2 = this.i;
        paint2.setStrokeWidth(f2);
        paint2.setColor(this.p);
        float f7 = f5 - f6;
        canvas.drawRoundRect(rectF, f7, f7, paint2);
        float f8 = f2 * 5.0f;
        float f9 = 36.0f * f2;
        float f10 = (height - f9) / 2.0f;
        float f11 = f9 / 2.0f;
        float f12 = f8 + f11;
        float f13 = f10 + f11;
        float f14 = f2 * 16.0f;
        Paint paint3 = this.j;
        paint3.setStrokeWidth(f2 * 2.5f);
        paint3.setColor(this.q);
        canvas.drawCircle(f12, f13, f14, paint3);
        paint3.setColor(i2);
        rectF.set(f12 - f14, f13 - f14, f12 + f14, f13 + f14);
        canvas.drawArc(rectF, -90.0f, this.H * 360.0f, false, paint3);
        if (this.z != null) {
            float f15 = f2 * 26.0f;
            float f16 = f8 + f8;
            float f17 = f10 + f8;
            float f18 = this.L;
            float f19 = this.B;
            Paint paint4 = this.l;
            if (f18 != f19) {
                this.B = f18;
                ColorMatrix colorMatrix = this.m;
                colorMatrix.setScale(f18, f18, f18, 1.0f);
                paint4.setColorFilter(this.L >= 1.0f ? null : new ColorMatrixColorFilter(colorMatrix));
            }
            float f20 = f15 / 2.0f;
            canvas.drawCircle(f16 + f20, f17 + f20, f20, paint4);
        }
        boolean z2 = v10Var.m;
        Paint paint5 = this.k;
        if (z2) {
            f = f14;
        } else {
            paint5.setColor(i);
            f = f14;
            OverlayTheme.i(canvas, "pause", f12, f13, f, paint5);
        }
        float f21 = (44.0f * f2) + f8;
        float f22 = 8.0f * f2;
        float f23 = 1.3f * f22;
        float f24 = 17.0f * f2;
        float f25 = 1.05f * f24;
        float f26 = ((height - f23) - f25) / 2.0f;
        this.w.setColor(i2);
        Paint paint6 = this.w;
        float f27 = f;
        OverlayTheme.d(canvas, paint6, v10Var.m ? "BERJALAN" : "JEDA", f21, pj.c(paint6, 0.992f, f26));
        Paint paint7 = this.x;
        if (v10Var.m) {
            i = this.t;
        }
        paint7.setColor(i);
        Paint paint8 = this.x;
        long jB = v10Var.b();
        float f28 = fMin2;
        long j3 = jB / 1000;
        float f29 = fMin;
        if (j3 != this.D) {
            this.D = j3;
            this.E = String.format(Locale.US, "%02d:%02d:%02d", Long.valueOf(j3 / 3600), Long.valueOf((j3 / 60) % 60), Long.valueOf(j3 % 60));
        }
        OverlayTheme.d(canvas, paint8, this.E, f21, OverlayTheme.c(this.x, true, 0.0f) + ((f25 - (f24 * 1.25f)) / 2.0f) + f26 + f23);
        float f30 = f21 + this.C + f22;
        float f31 = (f2 * 26.0f) / 2.0f;
        float f32 = f30 + f31;
        paint.setColor(this.v);
        canvas.drawCircle(f32, f5, f31, paint);
        paint5.setColor(this.u);
        OverlayTheme.i(canvas, "restart_alt", f32, f5, f27, paint5);
        if (f28 < 1.0f) {
            postInvalidateOnAnimation();
        } else if (f29 < 1.0f) {
            postInvalidateDelayed(66L);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        b();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        v10 v10Var = this.S;
        OverlayTheme ck0Var = v10Var.a;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.N = motionEvent.getRawX();
            this.O = motionEvent.getRawY();
            WindowManager.LayoutParams layoutParams = v10Var.g;
            this.P = layoutParams.x;
            this.Q = layoutParams.y;
            this.R = false;
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                float rawX = motionEvent.getRawX() - this.N;
                float rawY = motionEvent.getRawY() - this.O;
                if (!this.R && Math.hypot(rawX, rawY) > ck0Var.e * 6.0f) {
                    this.R = true;
                }
                if (this.R) {
                    v10Var.c(this.P + rawX, this.Q + rawY);
                    u10 u10Var = v10Var.f;
                    if (u10Var != null) {
                        try {
                            v10Var.b.updateViewLayout(u10Var, v10Var.g);
                        } catch (RuntimeException unused) {
                        }
                    }
                }
            } else if (actionMasked == 3) {
                this.R = false;
                return true;
            }
            return true;
        }
        if (this.R) {
            v10Var.d.edit().putFloat("x", v10Var.g.x / ck0Var.e).putFloat("y", v10Var.g.y / ck0Var.e).apply();
        } else {
            float f = ck0Var.e;
            float x = motionEvent.getX();
            float f2 = 41.0f * f;
            float f3 = (49.0f * f) + this.C;
            float f4 = f * 8.0f;
            float f5 = f3 + f4;
            float f6 = f4 / 2.0f;
            if (x <= f2 + f6) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (v10Var.m) {
                    v10Var.n = (jElapsedRealtime - v10Var.o) + v10Var.n;
                    v10Var.m = false;
                } else {
                    v10Var.o = jElapsedRealtime;
                    v10Var.m = true;
                }
                u10 u10Var2 = v10Var.f;
                if (u10Var2 != null) {
                    u10Var2.J = u10Var2.L;
                    u10Var2.K = u10Var2.S.m ? 1.0f : 0.45f;
                    u10Var2.M = SystemClock.uptimeMillis();
                    u10Var2.invalidate();
                }
                v10Var.f();
            } else if (x >= f5 - f6) {
                v10Var.n = 0L;
                v10Var.o = SystemClock.elapsedRealtime();
                u10 u10Var3 = v10Var.f;
                if (u10Var3 != null) {
                    u10Var3.a();
                }
                v10Var.f();
            }
        }
        this.R = false;
        return true;
    }
}
