package com.example.ui.zayon;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.example.ui.zayon.BoxShadow;
import com.example.ui.zayon.td1;
import com.example.ui.zayon.CustomViewStyleables;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/com/zayon/optimize/ui/ZyBox.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/com/zayon/optimize/ui/ZyBox.smali
 *
 * Constructor attribute indexes, a(II) dash effect, b(ec1[],int,int,boolean),
 * draw/dispatchDraw/onDraw, onSizeChanged gradients and the setters were
 * checked against the Smali. One difference from the JADX output: in b() the
 * Smali adds (c / 2 * 3 + d) first and then abs(b), so the float addition
 * order was restored. ec1, td1 and CustomViewStyleables stay by reference.
 */
public class ZyBox extends FrameLayout {
    public BoxShadow[] A;
    public BoxShadow[] B;
    public float C;
    public Bitmap D;
    public Bitmap E;
    public float F;
    public float G;
    public int H;
    public int I;
    public final Paint J;
    public final Paint K;
    public final Paint L;
    public final Paint M;
    public final Path N;
    public final RectF O;
    public final RectF P;
    public float h;
    public boolean i;
    public int j;
    public final int k;
    public final int l;
    public final int m;
    public final float n;
    public final float o;
    public final boolean p;
    public final boolean q;
    public float r;
    public int s;
    public final boolean t;
    public boolean u;
    public final float v;
    public final float w;
    public final float x;
    public final float y;
    public final int z;

    public ZyBox(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A = new BoxShadow[0];
        this.B = new BoxShadow[0];
        this.J = new Paint(1);
        Paint paint = new Paint(1);
        this.K = paint;
        this.L = new Paint(1);
        this.M = new Paint(2);
        this.N = new Path();
        this.O = new RectF();
        this.P = new RectF();
        setWillNotDraw(false);
        setClipToPadding(false);
        setClipChildren(false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, CustomViewStyleables.e);
        this.h = typedArrayObtainStyledAttributes.getDimension(16, 0.0f);
        this.i = typedArrayObtainStyledAttributes.getBoolean(15, false);
        this.j = typedArrayObtainStyledAttributes.getColor(0, 0);
        this.p = typedArrayObtainStyledAttributes.hasValue(14);
        this.k = typedArrayObtainStyledAttributes.getColor(14, 0);
        this.q = typedArrayObtainStyledAttributes.hasValue(12);
        this.l = typedArrayObtainStyledAttributes.getColor(12, 0);
        this.m = typedArrayObtainStyledAttributes.getColor(11, 0);
        this.n = typedArrayObtainStyledAttributes.getFloat(13, 0.5f);
        this.o = typedArrayObtainStyledAttributes.getFloat(10, 180.0f);
        this.r = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        this.s = typedArrayObtainStyledAttributes.getColor(1, 0);
        int color = typedArrayObtainStyledAttributes.getColor(18, 0);
        if ((color >>> 24) != 0) {
            this.A = new BoxShadow[]{new BoxShadow(typedArrayObtainStyledAttributes.getDimension(20, 0.0f), typedArrayObtainStyledAttributes.getDimension(17, 0.0f), typedArrayObtainStyledAttributes.getDimension(19, 0.0f), color)};
        }
        this.t = typedArrayObtainStyledAttributes.getBoolean(4, false);
        this.u = typedArrayObtainStyledAttributes.getBoolean(2, false);
        this.v = typedArrayObtainStyledAttributes.getDimension(7, 0.0f);
        this.w = typedArrayObtainStyledAttributes.getDimension(6, 0.0f);
        this.x = typedArrayObtainStyledAttributes.getDimension(9, 0.0f);
        this.z = typedArrayObtainStyledAttributes.getColor(5, 0);
        this.y = typedArrayObtainStyledAttributes.getFloat(8, 0.7f);
        typedArrayObtainStyledAttributes.recycle();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(this.r);
    }

    public static ZyBox c(Context context, float f, boolean z, float f2) {
        ZyBox zyBox = new ZyBox(context);
        float f3 = context.getResources().getDisplayMetrics().density;
        zyBox.h = f * f3;
        zyBox.i = z;
        float f4 = f2 * f3;
        zyBox.r = f4;
        zyBox.K.setStrokeWidth(f4);
        return zyBox;
    }

    public final void a(int i, int i2) {
        boolean z = this.u;
        Paint paint = this.K;
        if (z) {
            float f = this.r;
            if (f > 0.0f && i > 0 && i2 > 0) {
                float f2 = f / 2.0f;
                Path path = new Path();
                path.addRoundRect(new RectF(f2, f2, i - f2, i2 - f2), e(i, i2) - f2, e(i, i2) - f2, Path.Direction.CW);
                float length = new PathMeasure(path, true).getLength();
                float f3 = this.r;
                float f4 = 3.0f * f3;
                float f5 = (f3 * 2.0f) + f4;
                float fMax = length / Math.max(1, Math.round(length / f5));
                float f6 = (f4 * fMax) / f5;
                paint.setPathEffect(new DashPathEffect(new float[]{f6, fMax - f6}, 0.0f));
                return;
            }
        }
        paint.setPathEffect(null);
    }

    public final Bitmap b(BoxShadow[] ec1VarArr, int i, int i2, boolean z) {
        BoxShadow[] ec1VarArr2 = ec1VarArr;
        if (i <= 0 || i2 <= 0 || ec1VarArr2.length == 0) {
            return null;
        }
        float f = 2.0f;
        float fMax = 2.0f;
        for (BoxShadow ec1Var : ec1VarArr2) {
            fMax = Math.max(fMax, ((float) Math.ceil(Math.abs(ec1Var.b) + (((ec1Var.c / 2.0f) * 3.0f) + ec1Var.d))) + 2.0f);
        }
        int i3 = ec1VarArr2[0].a & 16777215;
        boolean z2 = true;
        for (BoxShadow ec1Var2 : ec1VarArr2) {
            if ((ec1Var2.a & 16777215) != i3) {
                z2 = false;
            }
        }
        float f2 = i;
        float f3 = fMax * 2.0f;
        float f4 = i2;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) Math.ceil(f2 + f3), (int) Math.ceil(f3 + f4), z2 ? Bitmap.Config.ALPHA_8 : Bitmap.Config.ARGB_8888);
        if (z) {
            this.H = (z2 ? i3 : 0) | (-16777216);
        } else {
            this.I = (z2 ? i3 : 0) | (-16777216);
        }
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        float fE = e(i, i2);
        Path path = new Path();
        float f5 = f2 + fMax;
        float f6 = f4 + fMax;
        path.addRoundRect(new RectF(fMax, fMax, f5, f6), fE, fE, Path.Direction.CW);
        canvas.save();
        canvas.clipOutPath(path);
        int length = ec1VarArr2.length - 1;
        while (length >= 0) {
            BoxShadow ec1Var3 = ec1VarArr2[length];
            Path path2 = new Path();
            float f7 = ec1Var3.d + fE;
            float f8 = ec1Var3.d;
            float f9 = f;
            float f10 = fMax - f8;
            float f11 = ec1Var3.b;
            float f12 = fE;
            path2.addRoundRect(new RectF(f10, f10 + f11, f5 + f8, f8 + f6 + f11), f7, f7, Path.Direction.CW);
            Paint paint = new Paint(1);
            paint.setColor(ec1Var3.a);
            float f13 = ec1Var3.c / f9;
            if (f13 > 0.0f) {
                paint.setMaskFilter(td1.c(f13));
            }
            canvas.drawPath(path2, paint);
            length--;
            ec1VarArr2 = ec1VarArr;
            f = f9;
            fE = f12;
        }
        canvas.restore();
        if (z) {
            this.F = -fMax;
            return bitmapCreateBitmap;
        }
        this.G = -fMax;
        return bitmapCreateBitmap;
    }

    public void d(Canvas canvas) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z = this.t;
        if (z) {
            canvas.save();
            canvas.clipPath(this.N);
        }
        if (this.v > 0.0f) {
            canvas.drawOval(this.P, this.L);
        }
        d(canvas);
        super.dispatchDraw(canvas);
        if (z) {
            canvas.restore();
        }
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
        float fMax = Math.max(0.0f, Math.max(this.D != null ? -this.F : 0.0f, this.E != null ? -this.G : 0.0f));
        float f = -fMax;
        int iSaveLayerAlpha = canvas.saveLayerAlpha(f, f, getWidth() + fMax, getHeight() + fMax, iRound);
        super.draw(canvas);
        canvas.restoreToCount(iSaveLayerAlpha);
    }

    public final float e(int i, int i2) {
        return this.i ? Math.min(i, i2) / 2.0f : Math.min(this.h, Math.min(i, i2) / 2.0f);
    }

    public final void f() {
        int width = getWidth();
        int height = getHeight();
        this.D = b(this.A, width, height, true);
        this.E = b(this.B, width, height, false);
    }

    public int getBg() {
        return this.j;
    }

    public int getBorderColor() {
        return this.s;
    }

    public float getShadowMix() {
        return this.C;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int width = getWidth();
        int height = getHeight();
        float fE = e(width, height);
        Bitmap bitmap = this.D;
        Paint paint = this.M;
        if (bitmap != null && this.C < 1.0f) {
            paint.setColor(this.H);
            paint.setAlpha(Math.round((1.0f - this.C) * 255.0f));
            Bitmap bitmap2 = this.D;
            float f = this.F;
            canvas.drawBitmap(bitmap2, f, f, paint);
        }
        if (this.E != null && this.C > 0.0f) {
            paint.setColor(this.I);
            paint.setAlpha(Math.round(this.C * 255.0f));
            Bitmap bitmap3 = this.E;
            float f2 = this.G;
            canvas.drawBitmap(bitmap3, f2, f2, paint);
        }
        RectF rectF = this.O;
        boolean z = this.p;
        if (z || (this.j >>> 24) != 0) {
            Paint paint2 = this.J;
            if (!z) {
                paint2.setColor(this.j);
            }
            rectF.set(0.0f, 0.0f, width, height);
            canvas.drawRoundRect(rectF, fE, fE, paint2);
        }
        float f3 = this.r;
        if (f3 <= 0.0f || (this.s >>> 24) == 0) {
            return;
        }
        float f4 = f3 / 2.0f;
        rectF.set(f4, f4, width - f4, height - f4);
        int i = this.s;
        Paint paint3 = this.K;
        paint3.setColor(i);
        float f5 = fE - f4;
        canvas.drawRoundRect(rectF, f5, f5, paint3);
    }

    @Override // android.view.View
    public final boolean onSetAlpha(int i) {
        return true;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        char c;
        char c2;
        super.onSizeChanged(i, i2, i3, i4);
        if (this.p) {
            double radians = Math.toRadians(this.o);
            float fSin = (float) Math.sin(radians);
            float f = (float) (-Math.cos(radians));
            float f2 = i;
            float f3 = i2;
            float fAbs = Math.abs(f3 * f) + Math.abs(f2 * fSin);
            float f4 = f2 / 2.0f;
            float f5 = f3 / 2.0f;
            int i5 = this.m;
            boolean z = this.q;
            c = 1;
            int i6 = this.k;
            c2 = 0;
            float f6 = (fSin * fAbs) / 2.0f;
            float f7 = (f * fAbs) / 2.0f;
            this.J.setShader(new LinearGradient(f4 - f6, f5 - f7, f4 + f6, f5 + f7, z ? new int[]{i6, this.l, i5} : new int[]{i6, i5}, z ? new float[]{0.0f, this.n, 1.0f} : new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        } else {
            c = 1;
            c2 = 0;
        }
        float fMax = Math.max(0.0f, e(i, i2) - this.r);
        Path path = this.N;
        path.reset();
        float f8 = this.r;
        float f9 = i;
        path.addRoundRect(new RectF(f8, f8, f9 - f8, i2 - f8), fMax, fMax, Path.Direction.CW);
        a(i, i2);
        float f10 = this.v;
        if (f10 > 0.0f) {
            float f11 = this.r;
            float f12 = (f9 - f11) + this.w;
            float f13 = f11 + this.x;
            RectF rectF = this.P;
            rectF.set(f12 - f10, f13, f12, f13 + f10);
            float fSqrt = (float) (Math.sqrt(2.0d) * ((double) (f10 / 2.0f)));
            float fCenterX = rectF.centerX();
            float fCenterY = rectF.centerY();
            int i7 = this.z;
            float[] fArr = new float[2];
            fArr[c2] = 0.0f;
            fArr[c] = this.y;
            this.L.setShader(new RadialGradient(fCenterX, fCenterY, fSqrt, new int[]{i7, 16777215 & i7}, fArr, Shader.TileMode.CLAMP));
        }
        f();
    }

    public void setBg(int i) {
        this.j = i;
        invalidate();
    }

    public void setBorderColor(int i) {
        this.s = i;
        invalidate();
    }

    public void setBorderDashed(boolean z) {
        if (this.u == z) {
            return;
        }
        this.u = z;
        a(getWidth(), getHeight());
        invalidate();
    }

    public void setShadowMix(float f) {
        this.C = f;
        invalidate();
    }

    public void setShadowsA(BoxShadow... ec1VarArr) {
        this.A = ec1VarArr;
        f();
        invalidate();
    }

    public void setShadowsB(BoxShadow... ec1VarArr) {
        this.B = ec1VarArr;
        f();
        invalidate();
    }

    public ZyBox(Context context) {
        this(context, null);
    }
}
