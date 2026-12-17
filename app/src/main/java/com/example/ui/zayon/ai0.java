package com.example.ui.zayon;

import com.example.R;

import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Objects;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/ai0.smali */
public final class ai0 extends View {
    public static final String[] F0 = {"speed", "wifi", "dns"};
    public final Paint A;
    public long A0;
    public final Paint B;
    public final long B0;
    public final Paint C;
    public boolean C0;
    public final Paint D;
    public long D0;
    public final Paint E;
    public int E0;
    public final int F;
    public final int G;
    public final int H;
    public final int I;
    public final int J;
    public final int K;
    public final int L;
    public final int M;
    public final int N;
    public final int O;
    public final int P;
    public final int Q;
    public final int R;
    public final int S;
    public final int T;
    public final int U;
    public final int V;
    public final int W;
    public final int a0;
    public final int b0;
    public final int c0;
    public final int d0;
    public final int e0;
    public final int f0;
    public final int g0;
    public final float h;
    public final String h0;
    public final qk0 i;
    public final String i0;
    public final Paint j;
    public final String j0;
    public final Paint k;
    public final String k0;
    public final Paint l;
    public final String l0;
    public final Path m;
    public final String m0;
    public final RectF n;
    public final String n0;
    public final Paint o;
    public final String o0;
    public final Paint p;
    public final String p0;
    public final Paint q;
    public final String q0;
    public final Paint r;
    public final String[] r0;
    public final Paint s;
    public final String[] s0;
    public final Paint t;
    public final String[] t0;
    public final Paint u;
    public int u0;
    public final Paint v;
    public NetworkPingSnapshot v0;
    public final Paint w;
    public boolean w0;
    public final Paint x;
    public int x0;
    public final Paint y;
    public float y0;
    public final Paint z;
    public float z0;

    public ai0(OverlayTheme ck0Var, boolean z, int i, qk0 qk0Var) {
        super(ck0Var.a);
        this.j = new Paint(1);
        Paint paint = new Paint(1);
        this.k = paint;
        this.l = new Paint(1);
        this.m = new Path();
        this.n = new RectF();
        this.v0 = new NetworkPingSnapshot();
        this.A0 = -1L;
        this.D0 = -1L;
        this.E0 = -100;
        float f = ck0Var.e;
        this.h = f;
        this.i = qk0Var;
        this.w0 = z;
        this.x0 = i;
        paint.setStyle(Paint.Style.STROKE);
        this.F = d(com.example.R.color.zy_accent);
        this.G = d(com.example.R.color.zy_accent_25);
        this.H = d(com.example.R.color.zy_accent_12);
        this.I = d(com.example.R.color.zy_accent_16);
        this.J = d(com.example.R.color.zy_accent_50);
        this.K = d(com.example.R.color.zy_white_04);
        this.N = d(com.example.R.color.zy_white_06);
        this.L = d(com.example.R.color.zy_white_12);
        this.M = d(com.example.R.color.zy_white_14);
        this.O = d(com.example.R.color.zy_white_18);
        this.P = d(com.example.R.color.zy_ov_hex);
        int iD = d(com.example.R.color.zy_text_hi);
        this.Q = iD;
        int iD2 = d(com.example.R.color.zy_text_mute);
        this.R = iD2;
        int iD3 = d(com.example.R.color.zy_text_dim);
        int iD4 = d(com.example.R.color.zy_net_tab_off);
        this.S = iD4;
        int iD5 = d(com.example.R.color.zy_text_soft);
        this.T = iD5;
        this.U = d(com.example.R.color.zy_cx_panel);
        this.V = d(com.example.R.color.zy_net_graph_bg);
        this.W = d(com.example.R.color.zy_net_pill_bg);
        int iD6 = d(com.example.R.color.zy_res_yellow);
        this.a0 = iD6;
        this.b0 = d(com.example.R.color.zy_res_yellow_08);
        this.c0 = d(com.example.R.color.zy_res_yellow_35);
        this.d0 = d(com.example.R.color.zy_net_line_60);
        this.e0 = d(com.example.R.color.zy_net_line_120);
        this.f0 = d(com.example.R.color.zy_ov_green);
        this.g0 = d(com.example.R.color.zy_ov_red);
        Typeface typeface = ck0Var.m;
        this.o = OverlayTheme.l(typeface, 20.0f, 0.0f, iD, f);
        Typeface typeface2 = ck0Var.p;
        this.p = OverlayTheme.l(typeface2, 15.0f, 0.0f, iD2, f);
        Typeface typeface3 = ck0Var.j;
        this.q = OverlayTheme.l(typeface3, 11.0f, 0.0f, iD2, f);
        Typeface typeface4 = ck0Var.l;
        this.r = OverlayTheme.l(typeface4, 14.0f, 0.0f, iD4, f);
        this.s = OverlayTheme.l(typeface3, 13.0f, 0.0f, iD6, f);
        this.t = OverlayTheme.l(typeface3, 10.0f, 0.2f, iD3, f);
        this.u = OverlayTheme.l(typeface2, 28.0f, 0.0f, iD, f);
        Typeface typeface5 = ck0Var.n;
        this.v = OverlayTheme.l(typeface5, 11.0f, 0.0f, iD3, f);
        this.w = OverlayTheme.l(typeface3, 13.0f, 0.0f, iD5, f);
        this.x = OverlayTheme.l(typeface, 18.0f, 0.0f, iD, f);
        this.y = OverlayTheme.l(typeface5, 13.0f, 0.0f, iD2, f);
        this.z = OverlayTheme.l(typeface2, 24.0f, 0.0f, iD, f);
        this.A = OverlayTheme.l(typeface4, 14.0f, 0.0f, iD, f);
        this.B = OverlayTheme.l(typeface3, 11.5f, 0.0f, iD2, f);
        this.C = OverlayTheme.l(typeface4, 15.0f, 0.0f, iD5, f);
        this.D = OverlayTheme.l(typeface5, 12.0f, 0.0f, iD2, f);
        this.E = OverlayTheme.l(typeface3, 12.0f, 0.0f, iD2, f);
        this.h0 = h(com.example.R.string.fx_net_title);
        this.i0 = h(com.example.R.string.fx_net_dns_note);
        this.j0 = h(com.example.R.string.fx_net_graph_srv);
        this.k0 = h(com.example.R.string.fx_net_graph_srv_na);
        this.l0 = h(com.example.R.string.fx_net_search);
        this.m0 = h(com.example.R.string.fx_net_reduce_scan);
        this.n0 = h(com.example.R.string.fx_net_reduce_scan_sub);
        this.o0 = h(com.example.R.string.fx_net_access_banner);
        this.p0 = h(com.example.R.string.fx_net_speed);
        this.q0 = h(com.example.R.string.fx_net_band);
        this.r0 = new String[]{h(com.example.R.string.fx_net_tab_ping), h(com.example.R.string.fx_net_tab_conn), h(com.example.R.string.fx_net_tab_dns)};
        this.s0 = new String[]{h(com.example.R.string.fx_net_dns_default), "Cloudflare", "Google"};
        this.t0 = new String[]{h(com.example.R.string.fx_net_dns_default_sub), "1.1.1.1", "8.8.8.8"};
        float f2 = z ? 25.0f : 3.0f;
        this.z0 = f2;
        this.y0 = f2;
        this.B0 = SystemClock.uptimeMillis();
    }

    public final float a(float f) {
        float width = getWidth();
        float f2 = this.h;
        return (f * f2) + (width - (480.0f * f2));
    }

    public final float b(float f) {
        float height = getHeight() / 2.0f;
        float f2 = this.h;
        return (f * f2) + (height - (264.0f * f2));
    }

    public final void c(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        float fA = a(f);
        float fB = b(f2);
        float fA2 = a(f + f3);
        float fB2 = b(f2 + f4);
        RectF rectF = this.n;
        rectF.set(fA, fB, fA2, fB2);
        int i = this.K;
        Paint paint = this.j;
        paint.setColor(i);
        float f6 = f5 * this.h;
        canvas.drawRoundRect(rectF, f6, f6, paint);
    }

    public final int d(int i) {
        return HueShiftContextWrapper.a(getContext(), i);
    }

    public final float e() {
        return (this.v0.a ? 56.0f : 0.0f) + 120.25f;
    }

    public final int f(float f, float f2) {
        float width = getWidth();
        float f3 = this.h;
        float f4 = (f - (width - (480.0f * f3))) / f3;
        float height = (f2 - ((getHeight() / 2.0f) - (264.0f * f3))) / f3;
        if (f4 < 0.0f || height < 0.0f || f4 > 456.0f || height > 528.0f) {
            return -1;
        }
        if (height >= 64.25f && height <= 102.25f) {
            for (int i = 0; i < 3; i++) {
                float f5 = (i * 137.0f) + 25.5f;
                if (f4 >= f5 && f4 <= f5 + 131.0f) {
                    return i + 10;
                }
            }
        }
        if (this.v0.a && f4 >= 21.5f && f4 <= 434.5f && height >= 120.25f && height <= 162.25f) {
            return -2;
        }
        float fE = e();
        int i2 = this.u0;
        if (i2 == 1) {
            float fMax = Math.max(36.0f, 39.65f) + 16.0f + 16.0f + fE + 10.0f + 71.0f + 10.0f;
            return (f4 < 21.5f || f4 > 434.5f || height < fMax || height > fMax + 61.149998f) ? -100 : -3;
        }
        if (i2 != 2) {
            return -100;
        }
        for (int i3 = 0; i3 < 3; i3++) {
            float f6 = (i3 * 73.5f) + fE;
            if (f4 >= 21.5f && f4 <= 434.5f && height >= f6 && height <= f6 + 65.5f) {
                return i3 + 20;
            }
        }
        return -100;
    }

    public final int g() {
        NetworkPingSnapshot bi0Var = this.v0;
        int i = bi0Var.c;
        if (bi0Var.a || bi0Var.b || i < 0) {
            return this.R;
        }
        if (i < 60) {
            return this.f0;
        }
        return i <= 120 ? this.a0 : this.g0;
    }

    public final String h(int i) {
        return getContext().getString(i);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z;
        float f;
        int i;
        Paint paint;
        int i2;
        Canvas canvas2;
        ai0 ai0Var;
        Paint paint2;
        boolean z2;
        boolean z3;
        float f2;
        int i3;
        int i4;
        int i5;
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j = this.D0;
        if (j >= 0) {
            float interpolation = 1.0f - AnimInterpolators.a.getInterpolation(td1.e((jUptimeMillis - j) / 220.0f));
            if (jUptimeMillis - this.D0 >= 220) {
                this.D0 = -1L;
                qk0 qk0Var = this.i;
                Objects.requireNonNull(qk0Var);
                post(new y4(21, qk0Var));
                return;
            }
            f = interpolation;
            z = true;
        } else {
            float fE = td1.e((jUptimeMillis - this.B0) / 220.0f);
            float interpolation2 = AnimInterpolators.a.getInterpolation(fE);
            z = fE < 1.0f;
            f = interpolation2;
        }
        int iSaveLayerAlpha = canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), Math.round(td1.e(f) * 255.0f));
        float f3 = this.h;
        canvas.translate((1.0f - f) * 24.0f * f3, 0.0f);
        float fA = a(0.0f);
        float fB = b(0.0f);
        float fA2 = a(456.0f);
        float fB2 = b(528.0f);
        RectF rectF = this.n;
        rectF.set(fA, fB, fA2, fB2);
        int i6 = this.U;
        Paint paint3 = this.j;
        paint3.setColor(i6);
        float f4 = f3 * 22.0f;
        canvas.drawRoundRect(rectF, f4, f4, paint3);
        float f5 = 0.75f * f3;
        rectF.inset(f5, f5);
        int i7 = this.J;
        Paint paint4 = this.k;
        paint4.setColor(i7);
        float f6 = 1.5f * f3;
        paint4.setStrokeWidth(f6);
        float f7 = f4 - f5;
        canvas.drawRoundRect(rectF, f7, f7, paint4);
        Paint paint5 = this.l;
        int i8 = this.F;
        paint5.setColor(i8);
        int i9 = 0;
        float f8 = f5;
        float f9 = f3;
        OverlayTheme.i(canvas, "network_check", a(32.5f), b(32.875f), f4, paint5);
        Paint paint6 = paint5;
        Canvas canvas3 = canvas;
        wf0.b(canvas3, this.o, false, this.h0, a(53.5f), b(32.875f));
        NetworkPingSnapshot bi0Var = this.v0;
        String str = "—";
        String strValueOf = (bi0Var.a || bi0Var.b || (i5 = bi0Var.c) < 0) ? "—" : String.valueOf(i5);
        int iG = g();
        Paint paint7 = this.p;
        float fMeasureText = paint7.measureText(strValueOf) / f9;
        Paint paint8 = this.q;
        float fMeasureText2 = 434.5f - ((((fMeasureText + 22.0f) + 4.0f) + (paint8.measureText("ms") / f9)) + 10.0f);
        rectF.set(a(fMeasureText2), b(19.5f), a(434.5f), b(46.25f));
        paint3.setColor(this.W);
        float f10 = 13.375f * f9;
        canvas3.drawRoundRect(rectF, f10, f10, paint3);
        paint3.setColor(iG);
        float f11 = fMeasureText2 + 10.0f;
        float f12 = f9 * 4.0f;
        canvas3.drawCircle(a(f11 + 4.0f), b(32.875f), f12, paint3);
        paint7.setColor(iG);
        float fC = OverlayTheme.c(paint7, true, b(23.5f));
        float f13 = 8.0f;
        float f14 = f11 + 8.0f + 4.0f;
        OverlayTheme.d(canvas3, paint7, strValueOf, a(f14), fC);
        OverlayTheme.d(canvas3, paint8, "ms", a(f14 + fMeasureText + 4.0f), fC);
        rectF.set(a(21.5f), b(60.25f), a(434.5f), b(106.25f));
        paint3.setColor(this.K);
        float f15 = 14.0f;
        float f16 = f9 * 14.0f;
        canvas3.drawRoundRect(rectF, f16, f16, paint3);
        int i10 = 0;
        while (true) {
            i = this.I;
            if (i10 >= 3) {
                break;
            }
            float f17 = (i10 * 137.0f) + 25.5f;
            boolean z4 = i10 == this.u0;
            if (z4) {
                rectF.set(a(f17), b(64.25f), a(f17 + 131.0f), b(102.25f));
                paint3.setColor(i);
                float f18 = f9 * 10.0f;
                canvas3.drawRoundRect(rectF, f18, f18, paint3);
            }
            int i11 = z4 ? i8 : this.S;
            String str2 = this.r0[i10];
            Paint paint9 = this.r;
            float fMeasureText3 = ((131.0f - ((paint9.measureText(str2) / f9) + 24.0f)) / 2.0f) + f17;
            Paint paint10 = paint6;
            paint10.setColor(i11);
            OverlayTheme.i(canvas3, F0[i10], a(fMeasureText3 + 9.0f), b(83.25f), f9 * 18.0f, paint10);
            paint9.setColor(i11);
            canvas3 = canvas;
            wf0.b(canvas3, paint9, false, str2, a(fMeasureText3 + 18.0f + 6.0f), b(83.25f));
            i10++;
            f9 = f9;
            f12 = f12;
            paint6 = paint10;
            f16 = f16;
            f13 = f13;
            f15 = f15;
            f8 = f8;
        }
        float f19 = f9;
        float f20 = f12;
        float f21 = f16;
        float f22 = f13;
        float f23 = f8;
        float f24 = f15;
        Paint paint11 = paint6;
        if (this.v0.a) {
            rectF.set(a(21.5f), b(120.25f), a(434.5f), b(162.25f));
            paint3.setColor(this.b0);
            float f25 = f19 * 10.0f;
            canvas3.drawRoundRect(rectF, f25, f25, paint3);
            float f26 = f19 * 0.5f;
            rectF.inset(f26, f26);
            paint4.setColor(this.c0);
            paint4.setStrokeWidth(f19);
            float f27 = f25 - f26;
            canvas3.drawRoundRect(rectF, f27, f27, paint4);
            paint11.setColor(this.a0);
            i2 = i;
            OverlayTheme.i(canvas3, "lock", a(44.5f), b(141.25f), f19 * 20.0f, paint11);
            paint = paint11;
            wf0.b(canvas, this.s, false, this.o0, a(64.5f), b(141.25f));
        } else {
            paint = paint11;
            i2 = i;
        }
        int i12 = this.u0;
        Paint paint12 = this.t;
        if (i12 == 0) {
            float fE2 = e();
            String[] strArr = {"PING", "JITTER", "LOSS"};
            NetworkPingSnapshot bi0Var2 = this.v0;
            boolean z5 = bi0Var2.a;
            boolean z6 = (z5 || bi0Var2.b) ? false : true;
            String strValueOf2 = (z5 || bi0Var2.b || (i4 = bi0Var2.c) < 0) ? "—" : String.valueOf(i4);
            String strM = (!z6 || this.v0.d < 0) ? "—" : b60.m(this.v0.d, " ms", new StringBuilder());
            if (z6) {
                float f28 = this.v0.e;
                if (f28 >= 0.0f) {
                    str = String.format(Locale.US, "%.1f", Float.valueOf(f28)).replace('.', ',') + "%";
                }
            }
            String[] strArr2 = {strValueOf2, strM, str};
            Paint paint13 = paint12;
            int i13 = 0;
            while (i13 < 3) {
                float f29 = (i13 * 140.33333f) + 21.5f;
                int i14 = i13;
                String[] strArr3 = strArr;
                String[] strArr4 = strArr2;
                Paint paint14 = paint13;
                c(canvas, f29, fE2, 132.33333f, 72.0f, 12.0f);
                float f30 = f29 + 12.0f;
                float f31 = fE2 + 12.0f;
                float f32 = fE2;
                OverlayTheme.d(canvas, paint14, strArr3[i14], a(f30), pj.c(paint14, 0.992f, b(f31)));
                int iG2 = i14 == 0 ? g() : this.Q;
                Paint paint15 = this.u;
                paint15.setColor(iG2);
                OverlayTheme.d(canvas, paint15, strArr4[i14], a(f30), OverlayTheme.c(paint15, true, b(f31 + 13.0f)));
                i13 = i14 + 1;
                paint13 = paint14;
                strArr2 = strArr4;
                strArr = strArr3;
                fE2 = f32;
            }
            rectF.set(a(21.5f), b(fE2 + 72.0f + 12.0f), a(434.5f), b(508.5f));
            float f33 = f19 * 12.0f;
            canvas.save();
            Path path = this.m;
            path.reset();
            path.addRoundRect(rectF, f33, f33, Path.Direction.CW);
            canvas.clipPath(path);
            paint3.setColor(this.V);
            canvas.drawRect(rectF, paint3);
            float f34 = rectF.left;
            float f35 = rectF.top;
            float fWidth = rectF.width();
            float fHeight = rectF.height();
            paint4.setStrokeWidth(f19);
            paint4.setPathEffect(new DashPathEffect(new float[]{f19 * 3.0f, f20}, 0.0f));
            paint4.setColor(this.d0);
            float f36 = ((50.0f * fHeight) / 80.0f) + f35;
            float f37 = f34 + fWidth;
            canvas.drawLine(f34, f36, f37, f36, paint4);
            paint4.setColor(this.e0);
            float f38 = ((fHeight * 20.0f) / 80.0f) + f35;
            canvas.drawLine(f34, f38, f37, f38, paint4);
            float f39 = f34;
            paint4.setPathEffect(null);
            if (z6) {
                int[] iArr = this.v0.f;
                ArrayList arrayList = new ArrayList();
                int i15 = 0;
                while (i15 <= iArr.length) {
                    if (i15 >= iArr.length || (i3 = iArr[i15]) < 0) {
                        f2 = f39;
                        if (!arrayList.isEmpty()) {
                            float f40 = f35 + fHeight;
                            path.reset();
                            int i16 = i9;
                            path.moveTo(((float[]) arrayList.get(i16))[i16], ((float[]) arrayList.get(i16))[1]);
                            int i17 = 1;
                            while (i17 < arrayList.size()) {
                                path.lineTo(((float[]) arrayList.get(i17))[i9], ((float[]) arrayList.get(i17))[1]);
                                i17++;
                                i9 = 0;
                            }
                            Path path2 = new Path(path);
                            path2.lineTo(((float[]) arrayList.get(arrayList.size() - 1))[0], f40);
                            path2.lineTo(((float[]) arrayList.get(0))[0], f40);
                            path2.close();
                            paint3.setColor(this.H);
                            canvas.drawPath(path2, paint3);
                            paint4.setColor(i8);
                            paint4.setStrokeWidth(f19 * 2.0f);
                            paint4.setStrokeJoin(Paint.Join.MITER);
                            canvas.drawPath(path, paint4);
                            if (arrayList.size() == 1) {
                                paint3.setColor(i8);
                                canvas.drawCircle(((float[]) arrayList.get(0))[0], ((float[]) arrayList.get(0))[1], f19, paint3);
                            }
                            arrayList.clear();
                        }
                        i15++;
                        f39 = f2;
                        iArr = iArr;
                        i9 = 0;
                    } else {
                        f2 = f39;
                        float fMin = (((80.0f - ((Math.min(160, i3) / 160.0f) * 80.0f)) / 80.0f) * fHeight) + f35;
                        float[] fArr = new float[2];
                        fArr[i9] = (((i15 * 21.428572f) / 300.0f) * fWidth) + f2;
                        fArr[1] = fMin;
                        arrayList.add(fArr);
                    }
                    i15++;
                    f39 = f2;
                    iArr = iArr;
                    i9 = 0;
                }
            }
            float f41 = f39;
            String str3 = z6 ? this.j0 : this.k0;
            float f42 = f19 * f22;
            Paint paint16 = this.v;
            OverlayTheme.d(canvas, paint16, str3, (f19 * 10.0f) + f41, OverlayTheme.c(paint16, true, f42 + f35));
            NetworkPingSnapshot bi0Var3 = this.v0;
            if (!bi0Var3.b || bi0Var3.a) {
                z3 = false;
            } else {
                Paint paint17 = this.w;
                String str4 = this.l0;
                float f43 = f19 * 18.0f;
                float fMeasureText4 = ((fWidth / 2.0f) + f41) - (((f43 + f42) + paint17.measureText(str4)) / 2.0f);
                float f44 = (fHeight / 2.0f) + f35;
                canvas.save();
                float f45 = (f43 / 2.0f) + fMeasureText4;
                canvas.rotate(((jUptimeMillis % 1000) / 1000.0f) * 360.0f, f45, f44);
                paint.setColor(i8);
                OverlayTheme.i(canvas, "progress_activity", f45, f44, f43, paint);
                canvas.restore();
                wf0.b(canvas, paint17, false, str4, fMeasureText4 + f43 + f42, f44);
                z3 = true;
            }
            canvas.restore();
            z |= z3;
            canvas2 = canvas;
            ai0Var = this;
        } else {
            int i18 = i2;
            int i19 = this.O;
            float f46 = 16.0f;
            if (i12 == 1) {
                float fE3 = e();
                float fMax = Math.max(36.0f, 39.65f) + 16.0f + 16.0f;
                c(canvas, 21.5f, fE3, 413.0f, fMax, 14.0f);
                ai0 ai0Var2 = this;
                float f47 = (fMax / 2.0f) + fE3;
                paint.setColor(i8);
                OverlayTheme.i(canvas, ai0Var2.v0.g == 2 ? "signal_cellular_alt" : "wifi", ai0Var2.a(55.5f), ai0Var2.b(f47), f19 * 36.0f, paint);
                float f48 = f47 - 19.825f;
                String str5 = ai0Var2.v0.h;
                float fA3 = ai0Var2.a(87.5f);
                float fB3 = ai0Var2.b(f48);
                Paint paint18 = ai0Var2.x;
                OverlayTheme.d(canvas, paint18, str5, fA3, pj.c(paint18, 0.992f, fB3));
                String str6 = ai0Var2.v0.i;
                float fA4 = ai0Var2.a(87.5f);
                float fB4 = ai0Var2.b(f48 + 23.4f);
                Paint paint19 = ai0Var2.y;
                OverlayTheme.d(canvas, paint19, str6, fA4, OverlayTheme.c(paint19, true, fB4));
                float f49 = f47 + 12.0f;
                float[] fArr2 = {6.0f, 10.0f, 14.0f, 18.0f};
                int i20 = 0;
                while (i20 < 4) {
                    paint3.setColor(i20 < ai0Var2.v0.l ? i8 : i19);
                    float f50 = (i20 * 9.0f) + 385.5f;
                    Paint paint20 = paint3;
                    canvas.drawRect(ai0Var2.a(f50), ai0Var2.b(f49 - (fArr2[i20] * 1.3f)), ai0Var2.a(f50 + 6.0f), ai0Var2.b(f49), paint20);
                    i20++;
                    fArr2 = fArr2;
                    paint3 = paint20;
                }
                float f51 = fE3 + fMax + 10.0f;
                NetworkPingSnapshot bi0Var4 = ai0Var2.v0;
                String[][] strArr5 = {new String[]{ai0Var2.p0, bi0Var4.j}, new String[]{ai0Var2.q0, bi0Var4.k}};
                Paint paint21 = paint3;
                int i21 = 0;
                while (i21 < 2) {
                    float f52 = (i21 * 211.5f) + 21.5f;
                    c(canvas, f52, f51, 201.5f, 71.0f, 14.0f);
                    float f53 = f52 + f24;
                    float f54 = f51 + f24;
                    float f55 = f51;
                    OverlayTheme.d(canvas, paint12, strArr5[i21][0], a(f53), pj.c(paint12, 0.992f, b(f54)));
                    String str7 = strArr5[i21][1];
                    float fA5 = a(f53);
                    float fB5 = b(f54 + 13.0f);
                    Paint paint22 = this.z;
                    OverlayTheme.d(canvas, paint22, str7, fA5, OverlayTheme.c(paint22, true, fB5));
                    i21++;
                    ai0Var2 = this;
                    paint21 = paint21;
                    f51 = f55;
                }
                canvas2 = canvas;
                Paint paint23 = paint21;
                ai0Var = ai0Var2;
                float f56 = f51 + 71.0f + 10.0f;
                ai0Var.c(canvas2, 21.5f, f56, 413.0f, 61.149998f, 14.0f);
                float f57 = f56 + 30.574999f;
                float f58 = f57 - 16.574999f;
                float fA6 = ai0Var.a(35.5f);
                float fB6 = ai0Var.b(f58);
                Paint paint24 = ai0Var.A;
                OverlayTheme.d(canvas2, paint24, ai0Var.m0, fA6, pj.c(paint24, 0.992f, fB6));
                float fA7 = ai0Var.a(35.5f);
                float fB7 = ai0Var.b(f58 + 18.199999f);
                Paint paint25 = ai0Var.B;
                OverlayTheme.d(canvas2, paint25, ai0Var.n0, fA7, pj.c(paint25, 0.992f, fB7));
                float f59 = f57 - 15.0f;
                rectF.set(ai0Var.a(368.5f), ai0Var.b(f59), ai0Var.a(420.5f), ai0Var.b(30.0f + f59));
                paint23.setColor(ai0Var.w0 ? ai0Var.G : ai0Var.N);
                float f60 = f19 * 15.0f;
                canvas2.drawRoundRect(rectF, f60, f60, paint23);
                float f61 = f19 * 0.5f;
                rectF.inset(f61, f61);
                paint4.setColor(ai0Var.w0 ? i8 : ai0Var.M);
                paint4.setStrokeWidth(f19);
                float f62 = f19 * 14.5f;
                canvas2.drawRoundRect(rectF, f62, f62, paint4);
                float f63 = ai0Var.z0;
                long j2 = ai0Var.A0;
                if (j2 >= 0) {
                    float fE4 = td1.e((jUptimeMillis - j2) / 300.0f);
                    float f64 = ai0Var.y0;
                    float interpolation3 = f64 + (AnimInterpolators.b.getInterpolation(fE4) * (ai0Var.z0 - f64));
                    if (fE4 >= 1.0f) {
                        ai0Var.A0 = -1L;
                        f63 = interpolation3;
                        z2 = false;
                    } else {
                        f63 = interpolation3;
                        z2 = true;
                    }
                } else {
                    z2 = false;
                }
                if (!ai0Var.w0) {
                    i8 = ai0Var.R;
                }
                paint23.setColor(i8);
                canvas2.drawCircle(ai0Var.a(369.5f + f63 + 11.0f), ai0Var.b(f59 + 1.0f + 3.0f + 11.0f), 11.0f * f19, paint23);
                z |= z2;
            } else {
                canvas2 = canvas;
                ai0Var = this;
                float fE5 = ai0Var.e();
                int i22 = 0;
                while (i22 < 3) {
                    float f65 = (i22 * 73.5f) + fE5;
                    boolean z7 = i22 == ai0Var.x0;
                    float f66 = f46;
                    float f67 = fE5;
                    rectF.set(ai0Var.a(21.5f), ai0Var.b(f65), ai0Var.a(434.5f), ai0Var.b(f65 + 65.5f));
                    paint3.setColor(ai0Var.P);
                    canvas2.drawRoundRect(rectF, f21, f21, paint3);
                    if (z7) {
                        paint3.setColor(i18);
                        canvas2.drawRoundRect(rectF, f21, f21, paint3);
                    }
                    float f68 = f23;
                    rectF.inset(f68, f68);
                    paint4.setColor(z7 ? i8 : ai0Var.L);
                    paint4.setStrokeWidth(f6);
                    float f69 = f21 - f68;
                    canvas2.drawRoundRect(rectF, f69, f69, paint4);
                    float f70 = f65 + 32.75f;
                    paint4.setStrokeWidth(f19 * 2.0f);
                    canvas2.drawCircle(ai0Var.a(47.0f), ai0Var.b(f70), f19 * 9.0f, paint4);
                    paint3.setColor(z7 ? i8 : i19);
                    canvas2.drawCircle(ai0Var.a(47.0f), ai0Var.b(f70), 5.0f * f19, paint3);
                    float f71 = f70 - 17.25f;
                    int i23 = z7 ? i8 : ai0Var.T;
                    Paint paint26 = ai0Var.C;
                    paint26.setColor(i23);
                    int i24 = i22;
                    OverlayTheme.d(canvas2, paint26, ai0Var.s0[i22], ai0Var.a(69.0f), pj.c(paint26, 0.992f, ai0Var.b(f71)));
                    String str8 = ai0Var.t0[i24];
                    float fA8 = ai0Var.a(69.0f);
                    float fB8 = ai0Var.b(f71 + 19.5f);
                    Paint paint27 = ai0Var.D;
                    OverlayTheme.d(canvas2, paint27, str8, fA8, OverlayTheme.c(paint27, true, fB8));
                    f23 = f68;
                    fE5 = f67;
                    i22 = i24 + 1;
                    f46 = f66;
                }
                float f72 = fE5 + 196.5f + f46 + f22 + 4.0f;
                float f73 = f19 * 413.0f;
                ArrayList arrayList2 = new ArrayList();
                StringBuilder sb = new StringBuilder();
                String[] strArrSplit = ai0Var.i0.split(" ");
                int length = strArrSplit.length;
                StringBuilder sb2 = sb;
                int i25 = 0;
                while (true) {
                    paint2 = ai0Var.E;
                    if (i25 >= length) {
                        break;
                    }
                    String str9 = strArrSplit[i25];
                    String str10 = sb2.length() == 0 ? str9 : ((Object) sb2) + " " + str9;
                    if (paint2.measureText(str10) <= f73 || sb2.length() <= 0) {
                        sb2 = new StringBuilder(str10);
                    } else {
                        arrayList2.add(sb2.toString());
                        sb2 = new StringBuilder(str9);
                    }
                    i25++;
                }
                if (sb2.length() > 0) {
                    arrayList2.add(sb2.toString());
                }
                Paint.FontMetrics fontMetrics = paint2.getFontMetrics();
                for (int i26 = 0; i26 < arrayList2.size(); i26++) {
                    OverlayTheme.d(canvas2, paint2, (String) arrayList2.get(i26), ai0Var.a(21.5f), ai0Var.b(((i26 * 17.400002f) + f72) + 8.700001f) - ((fontMetrics.ascent + fontMetrics.descent) / 2.0f));
                }
            }
        }
        canvas2.restoreToCount(iSaveLayerAlpha);
        if (z) {
            ai0Var.postInvalidateOnAnimation();
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        if (!this.C0) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.E0 = f(motionEvent.getX(), motionEvent.getY());
                return true;
            }
            if (actionMasked == 1) {
                int iF = f(motionEvent.getX(), motionEvent.getY());
                if (iF == this.E0) {
                    if (iF != -1) {
                        qk0 qk0Var = this.i;
                        if (iF == -2) {
                            OverlayPanelController dl0Var = qk0Var.a;
                            dl0Var.m();
                            dl0Var.G();
                        } else if (iF >= 10 && iF < 13) {
                            this.u0 = iF - 10;
                            invalidate();
                        } else if (iF == -3) {
                            boolean z = this.w0;
                            this.w0 = !z;
                            this.y0 = this.A0 >= 0 ? this.y0 : this.z0;
                            this.z0 = !z ? 25.0f : 3.0f;
                            this.A0 = SystemClock.uptimeMillis();
                            invalidate();
                            boolean z2 = this.w0;
                            NetworkOptimizer uh0Var = qk0Var.a.network;
                            uh0Var.prefs.edit().putBoolean("scan", z2).apply();
                            uh0Var.requestSync();
                        } else if (iF >= 20 && iF < 23 && (i = iF - 20) != this.x0) {
                            this.x0 = i;
                            invalidate();
                            NetworkOptimizer uh0Var2 = qk0Var.a.network;
                            uh0Var2.prefs.edit().putInt("dns", i).apply();
                            uh0Var2.requestSync();
                        }
                    } else if (!this.C0) {
                        this.C0 = true;
                        this.D0 = SystemClock.uptimeMillis();
                        invalidate();
                    }
                }
                this.E0 = -100;
                return true;
            }
            if (actionMasked == 3) {
                this.E0 = -100;
                return true;
            }
        }
        return true;
    }
}
