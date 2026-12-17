package com.example.ui.zayon.gamespace;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.example.R;
import com.example.ui.zayon.BoxShadow;
import com.example.ui.zayon.ZyBox;
import com.example.ui.zayon.hd;
import com.example.ui.zayon.rg;
import com.example.ui.zayon.td1;

/*
 * Copiado de APP-Guarly com/zayon/optimize/ui/gamespace/GsCardView.java.
 */
public class GsCardView extends FrameLayout {
    public static final float T = (float) Math.tan(Math.toRadians(-20.0d));
    public static Bitmap U;
    public static int V;
    public static int W;
    public static int a0;
    public static float b0;
    public final RectF A;
    public final RectF B;
    public final Rect C;
    public GsCardModel D;
    public TextView E;
    public View F;
    public ZyBox G;
    public TextView H;
    public TextView I;
    public View J;
    public final View[] K;
    public final int L;
    public final int M;
    public final int N;
    public final int O;
    public final int P;
    public boolean Q;
    public float R;
    public float S;
    public final float h;
    public final int i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;
    public final int n;
    public final int o;
    public final Paint p;
    public final Paint q;
    public final Paint r;
    public final Paint s;
    public final Paint t;
    public final Paint u;
    public final ColorMatrix v;
    public final ColorMatrix w;
    public final ColorMatrix x;
    public final Path y;
    public final Path z;

    public GsCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint(1);
        this.p = paint;
        this.q = new Paint(3);
        this.r = new Paint();
        this.s = new Paint(1);
        this.t = new Paint(2);
        this.u = new Paint(1);
        this.v = new ColorMatrix();
        this.w = new ColorMatrix();
        this.x = new ColorMatrix();
        this.y = new Path();
        this.z = new Path();
        this.A = new RectF();
        this.B = new RectF();
        this.C = new Rect();
        this.K = new View[4];
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        float f = getResources().getDisplayMetrics().density;
        this.h = f;
        this.i = context.getColor(com.example.R.color.zy_white_08);
        this.j = context.getColor(com.example.R.color.zy_accent_60);
        this.k = context.getColor(com.example.R.color.zy_gs_time_off);
        this.l = context.getColor(com.example.R.color.zy_text_soft);
        this.m = context.getColor(com.example.R.color.zy_accent);
        this.n = context.getColor(com.example.R.color.zy_gs_card_scrim);
        this.o = context.getColor(com.example.R.color.zy_gs_shine);
        this.L = context.getColor(com.example.R.color.zy_tx_badge_text);
        this.M = context.getColor(com.example.R.color.zy_tx_tag_accent);
        this.N = context.getColor(com.example.R.color.zy_tx_badge_bd);
        this.O = context.getColor(com.example.R.color.zy_tx_badge_bd_on);
        this.P = context.getColor(com.example.R.color.zy_glow_25);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(f);
    }

    public final void a() {
        GsCardModel model = this.D;
        if (model == null) {
            return;
        }
        float f = model.d.b;
        float f2 = this.h;
        float f3 = (-4.0f) * f2 * f;
        this.S = f3;
        setTranslationY(this.R + f3);
        float f4 = (f * 0.02f) + 1.0f;
        setScaleX(f4);
        setScaleY(f4);
        this.E.setTextColor(hd.n(td1.e(this.D.k.b), this.k, this.l));
        this.F.setScaleX(this.D.i.b);
        this.F.setScaleY(this.D.i.b);
        this.F.setAlpha(td1.e(this.D.j.b));
        String str = this.D.m;
        ZyBox zyBox = this.G;
        if (str != null) {
            if (zyBox.getVisibility() != 0) {
                this.G.setVisibility(0);
            }
            if (!this.D.m.contentEquals(this.H.getText())) {
                this.H.setText(this.D.m);
            }
            boolean z = this.D.n != null;
            if (this.J.getVisibility() != (z ? 8 : 0)) {
                this.J.setVisibility(z ? 8 : 0);
            }
            if (this.I.getVisibility() != (z ? 0 : 8)) {
                this.I.setVisibility(z ? 0 : 8);
            }
            if (z && !this.D.n.contentEquals(this.I.getText())) {
                this.I.setText(this.D.n);
            }
            float fE = td1.e(this.D.e.b);
            int iN = hd.n(fE, this.L, this.M);
            this.H.setTextColor(iN);
            this.I.setTextColor(iN);
            for (View view : this.K) {
                view.setBackgroundColor(iN);
            }
            this.G.setBorderColor(hd.n(fE, this.N, this.O));
            this.G.setAlpha((fE * 0.5f) + 0.5f);
            boolean z2 = fE > 0.5f;
            if (z2 != this.Q) {
                this.Q = z2;
                ZyBox zyBox2 = this.G;
                if (z2) {
                    zyBox2.setShadowsA(new BoxShadow(0.0f, f2 * 14.0f, 0.0f, this.P));
                } else {
                    zyBox2.setShadowsA(new BoxShadow[0]);
                }
            }
        } else if (zyBox.getVisibility() != 8) {
            this.G.setVisibility(8);
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.D == null) {
            super.dispatchDraw(canvas);
            return;
        }
        int width = getWidth();
        int height = getHeight();
        float f = width;
        float f2 = this.h;
        float f3 = f2 * 2.0f;
        float f4 = f - f3;
        float f5 = height;
        float f6 = f5 - f3;
        canvas.save();
        canvas.clipPath(this.z);
        GsCardModel model = this.D;
        Bitmap bitmap = model.b;
        if (bitmap != null) {
            float f7 = model.g.b * 0.35f;
            float f8 = 0.5f + f7;
            ColorMatrix colorMatrix = this.x;
            colorMatrix.setScale(f8, f8, f8, 1.0f);
            ColorMatrix colorMatrix2 = this.w;
            colorMatrix2.setSaturation(f7 + 0.8f);
            ColorMatrix colorMatrix3 = this.v;
            colorMatrix3.setConcat(colorMatrix2, colorMatrix);
            ColorMatrixColorFilter colorMatrixColorFilter = new ColorMatrixColorFilter(colorMatrix3);
            Paint paint = this.q;
            paint.setColorFilter(colorMatrixColorFilter);
            float fMax = Math.max(f4 / bitmap.getWidth(), f6 / bitmap.getHeight());
            float f9 = f4 / fMax;
            float f10 = f6 / fMax;
            int iRound = Math.round((bitmap.getWidth() - f9) / 2.0f);
            int iRound2 = Math.round((bitmap.getHeight() - f10) / 2.0f);
            int iRound3 = Math.round(f9) + iRound;
            int iRound4 = Math.round(f10) + iRound2;
            Rect rect = this.C;
            rect.set(iRound, iRound2, iRound3, iRound4);
            float f11 = (this.D.h.b * 0.06f) + 1.0f;
            canvas.save();
            canvas.scale(f11, f11, f / 2.0f, f5 / 2.0f);
            RectF rectF = this.B;
            rectF.set(f2, f2, f - f2, f5 - f2);
            canvas.drawBitmap(bitmap, rect, rectF, paint);
            canvas.restore();
        }
        float f12 = this.h;
        canvas.drawRect(f12, f12, f - f12, f5 - f12, this.r);
        float f13 = 0.45f * f4;
        float f14 = 1.4f * f6;
        float f15 = (((this.D.l * 2.0f) - 0.6f) * f4) + f2;
        canvas.save();
        float f16 = f13 / 2.0f;
        canvas.translate(f15 + f16, (f6 / 2.0f) + f2);
        canvas.skew(T, 0.0f);
        canvas.drawRect((-f13) / 2.0f, (-f14) / 2.0f, f16, f14 / 2.0f, this.s);
        canvas.restore();
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int iRound = Math.round(getAlpha() * 255.0f);
        if (iRound >= 255) {
            super.draw(canvas);
            return;
        }
        if (iRound <= 0) {
            return;
        }
        float f = U == null ? 0.0f : b0 + (this.h * 3.0f);
        float f2 = -f;
        int iSaveLayerAlpha = canvas.saveLayerAlpha(f2, f2, getWidth() + f, getHeight() + f, iRound);
        super.draw(canvas);
        canvas.restoreToCount(iSaveLayerAlpha);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.D == null) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        float f = this.D.f.b;
        float f2 = this.h;
        RectF rectF = this.A;
        if (f > 0.0f) {
            Bitmap bitmap = U;
            int i = this.m;
            if (bitmap != null && V == width && W == height && a0 == i) {
                int iRound = Math.round(td1.e(f) * 255.0f);
                Paint paint = this.t;
                paint.setAlpha(iRound);
                float f3 = b0;
                float f4 = -f3;
                rectF.set(f4, f4, width + f3, height + f3);
                canvas.drawBitmap(U, (Rect) null, rectF, paint);
            }
            float f5 = 3.0f * f2 * f;
            float f6 = (f2 * 20.0f) + f5;
            int iH = rg.h(i, Math.round(td1.e(f) * 0.08f * 255.0f));
            Paint paint2 = this.u;
            paint2.setColor(iH);
            canvas.save();
            canvas.clipOutPath(this.y);
            float f7 = -f5;
            rectF.set(f7, f7, width + f5, height + f5);
            canvas.drawRoundRect(rectF, f6, f6, paint2);
            canvas.restore();
        }
        int iN = hd.n(td1.e(this.D.e.b), this.i, this.j);
        Paint paint3 = this.p;
        paint3.setColor(iN);
        float f8 = f2 / 2.0f;
        float f9 = (f2 * 20.0f) - f8;
        rectF.set(f8, f8, width - f8, height - f8);
        canvas.drawRoundRect(rectF, f9, f9, paint3);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.E = (TextView) findViewById(com.example.R.id.gs_card_time);
        this.F = findViewById(com.example.R.id.gs_card_badge);
        this.G = (ZyBox) findViewById(com.example.R.id.gs_card_mode);
        this.H = (TextView) findViewById(com.example.R.id.gs_card_mode_name);
        this.I = (TextView) findViewById(com.example.R.id.gs_card_mode_res);
        this.J = findViewById(com.example.R.id.gs_card_mode_px);
        int[] iArr = {com.example.R.id.gs_card_mode_p0, com.example.R.id.gs_card_mode_p1, com.example.R.id.gs_card_mode_p2, com.example.R.id.gs_card_mode_p3};
        for (int i = 0; i < 4; i++) {
            this.K[i] = findViewById(iArr[i]);
        }
    }

    @Override // android.view.View
    public final boolean onSetAlpha(int i) {
        return true;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float f = this.h;
        float f2 = f * 20.0f;
        Path path = this.y;
        path.reset();
        float f3 = i;
        float f4 = i2;
        RectF rectF = new RectF(0.0f, 0.0f, f3, f4);
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, f2, f2, direction);
        Path path2 = this.z;
        path2.reset();
        path2.addRoundRect(new RectF(f, f, f3 - f, f4 - f), f2 - f, f2 - f, direction);
        float f5 = this.h;
        int i5 = this.n;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.r.setShader(new LinearGradient(0.0f, f5, 0.0f, f4 - f5, new int[]{i5 & 16777215, i5 & 16777215, i5}, new float[]{0.0f, 0.45f, 1.0f}, tileMode));
        float f6 = (f3 - (f * 2.0f)) * 0.45f;
        float f7 = (-f6) / 2.0f;
        float f8 = f6 / 2.0f;
        int i6 = this.o;
        this.s.setShader(new LinearGradient(f7, 0.0f, f8, 0.0f, new int[]{i6 & 16777215, i6, 16777215 & i6}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        if (i <= 0 || i2 <= 0) {
            return;
        }
        Bitmap bitmap = U;
        int i7 = this.m;
        if (bitmap != null && V == i && W == i2 && a0 == i7) {
            return;
        }
        float f9 = ((26.0f * f) / 2.0f) * 0.5f;
        float fCeil = ((float) Math.ceil(3.0f * f9)) + 2.0f;
        float f10 = f3 * 0.5f;
        float f11 = 2.0f * fCeil;
        float f12 = f4 * 0.5f;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) Math.ceil(f10 + f11), (int) Math.ceil(f11 + f12), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        float f13 = f * 20.0f * 0.5f;
        Path path3 = new Path();
        path3.addRoundRect(new RectF(fCeil, fCeil, f10 + fCeil, f12 + fCeil), f13, f13, direction);
        canvas.clipOutPath(path3);
        Paint paint = new Paint(1);
        paint.setColor(rg.h(i7, Math.round(76.5f)));
        paint.setMaskFilter(td1.c(f9));
        canvas.drawPath(path3, paint);
        U = bitmapCreateBitmap;
        V = i;
        W = i2;
        a0 = i7;
        b0 = fCeil / 0.5f;
    }

    public void setEntryOffset(float f) {
        this.R = f;
        setTranslationY(f + this.S);
    }

    public GsCardView(Context context) {
        this(context, null);
    }
}
