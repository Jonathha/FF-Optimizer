package com.zayon.optimize.ui.gamelab;

import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;

import androidx.core.content.res.ResourcesCompat;


import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Locale;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/com/zayon/optimize/ui/gamelab/TouchTestView.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/com/zayon/optimize/ui/gamelab/TouchTestView.smali
 *
 * Fixes recovered from the Smali:
 * - onDraw's mode-0 tail must call postInvalidateOnAnimation() while a filled cell
 *   is younger than 250 ms; JADX emitted an empty loop.
 * - onTouchEvent had an invalid duplicated local ("z = false; boolean z = false;").
 * - the ew0/ba3/u41 R8 artifacts were replaced by a direct TouchTestActivity
 *   listener (only y() and x() were ever invoked on it).
 * - ServiceStarter.ERROR_UNKNOWN (500) and all numeric resource ids were replaced
 *   by their real values/names.
 *
 * Original field/method names are preserved. Shared deps still by reference:
 * none in this class.
 */
public class TouchTestView extends View {

    /** R8 synthetic, retained for compatibility. */
    public static final int c0 = 0;

    public final Typeface A;
    public final Paint B;
    public final Paint C;
    public final Paint D;
    public final RectF E;
    public final Path F;
    public final Drawable G;
    public int H;
    public TouchTestActivity I;
    public boolean J;
    public boolean K;
    public final boolean[] L;
    public final long[] M;
    public int N;
    public boolean O;
    public long P;
    public final ArrayList<float[]> Q;
    public boolean R;
    public final SparseArray<float[]> S;
    public int T;
    public final ArrayDeque<float[]> U;
    public final ArrayDeque<Long> V;
    public int W;
    public int a0;
    public float b0;
    public final float h;
    public final int i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;
    public final int n;
    public final int o;
    public final int p;
    public final int q;
    public final int r;
    public final int s;
    public final int t;
    public final int u;
    public final int v;
    public final int w;
    public final int x;
    public final int y;
    public final Typeface z;

    public TouchTestView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.B = new Paint(1);
        this.C = new Paint(1);
        Paint paint = new Paint(1);
        this.D = paint;
        this.E = new RectF();
        this.F = new Path();
        this.H = 0;
        this.L = new boolean[66];
        this.M = new long[66];
        this.Q = new ArrayList<>();
        this.S = new SparseArray<>();
        this.U = new ArrayDeque<>();
        this.V = new ArrayDeque<>();
        this.b0 = -1.0f;
        this.h = getResources().getDisplayMetrics().density;
        setLayerType(View.LAYER_TYPE_SOFTWARE, null);
        int iA = a(com.example.R.color.zy_accent);
        this.i = iA;
        this.j = a(com.example.R.color.zy_ice);
        this.k = a(com.example.R.color.zy_pf_hot);
        this.l = a(com.example.R.color.zy_text_hi);
        this.m = a(com.example.R.color.zy_text_dim);
        this.n = a(com.example.R.color.zy_pf_warm);
        this.o = a(com.example.R.color.zy_gl_orb);
        this.p = a(com.example.R.color.zy_gl_cell_on);
        this.q = a(com.example.R.color.zy_gl_cell_line);
        this.r = a(com.example.R.color.zy_gl_red_45);
        this.s = a(com.example.R.color.zy_gl_red_60);
        this.t = a(com.example.R.color.zy_halo_60);
        this.u = a(com.example.R.color.zy_accent_0);
        this.v = a(com.example.R.color.zy_accent_08);
        this.w = a(com.example.R.color.zy_accent_25);
        this.x = a(com.example.R.color.zy_accent_35);
        this.y = a(com.example.R.color.zy_accent_45);
        this.z = ResourcesCompat.getFont(context, com.example.R.font.oxanium_bold);
        this.A = ResourcesCompat.getFont(context, com.example.R.font.chakra_petch_regular);
        paint.setTextAlign(Paint.Align.CENTER);
        Drawable drawableMutate = context.getDrawable(com.example.R.drawable.ic_radar).mutate();
        this.G = drawableMutate;
        drawableMutate.setTint(iA);
    }

    public final int a(int i) {
        return getContext().getColor(i);
    }

    /** Seconds left in the 16 s ghost test. */
    public final int b() {
        return (int) Math.max(0L, (15999 - (SystemClock.uptimeMillis() - this.P)) / 1000);
    }

    /** Marks the grid cell under (x, y) as touched. */
    public final void c(float f, float f2) {
        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        int iMax = (Math.max(0, Math.min(10, (int) (f2 / (height / 11.0f)))) * 6)
                + Math.max(0, Math.min(5, (int) (f / (width / 6.0f))));
        boolean[] zArr = this.L;
        if (zArr[iMax]) {
            return;
        }
        zArr[iMax] = true;
        this.M[iMax] = SystemClock.uptimeMillis();
        this.N++;
    }

    /** Appends a sample point, keeping the per-mode window bounded. */
    public final void d(float f, float f2, long j) {
        float[] fArr = {f, f2};
        ArrayDeque<float[]> arrayDeque = this.U;
        arrayDeque.addLast(fArr);
        int i = this.H == 3 ? 60 : 500;
        while (arrayDeque.size() > i) {
            arrayDeque.removeFirst();
        }
        if (this.H == 3) {
            Long lValueOf = Long.valueOf(j);
            ArrayDeque<Long> arrayDeque2 = this.V;
            arrayDeque2.addLast(lValueOf);
            while (!arrayDeque2.isEmpty() && j - arrayDeque2.peekFirst().longValue() >= 1000) {
                arrayDeque2.removeFirst();
            }
            int size = arrayDeque2.size();
            this.W = size;
            this.a0 = Math.max(this.a0, size);
        }
    }

    public final float e(float f) {
        return (getHeight() * f) / 852.0f;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        int mode = this.H;
        long[] cellTime = this.M;
        boolean[] filled = this.L;
        RectF rect = this.E;
        int outlineColor = this.j;
        Paint main = this.B;
        Paint soft = this.C;
        int accent = this.i;
        float density = this.h;

        if (mode != 0) {
            int textHi = this.l;
            int textDim = this.m;
            Typeface display = this.z;
            Typeface labelFont = this.A;
            Paint textPaint = this.D;
            if (mode == 1) {
                float centerX = width / 2.0f;
                float centerY = e(400.0f);
                float phase = ((SystemClock.uptimeMillis() - this.P) % 1600) / 1600.0f;
                main.setStyle(Paint.Style.STROKE);
                float stroke = density * 2.0f;
                main.setStrokeWidth(stroke);
                float[] phases = {phase, (phase + 0.5f) % 1.0f};
                for (int i = 0; i < 2; i++) {
                    float f5 = phases[i];
                    main.setColor(accent);
                    main.setAlpha(Math.round((1.0f - f5) * 255.0f));
                    canvas.drawCircle(centerX, centerY,
                            (((f5 * 1.6f) + 0.5f) * (90.0f * density)) - density, main);
                }
                soft.setMaskFilter(new BlurMaskFilter(15.0f * density, BlurMaskFilter.Blur.NORMAL));
                soft.setColor(accent);
                soft.setAlpha(64);
                float radius = 44.0f * density;
                canvas.drawCircle(centerX, centerY, radius, soft);
                main.setStyle(Paint.Style.FILL);
                main.setColor(this.o);
                main.setAlpha(255);
                canvas.drawCircle(centerX, centerY, radius, main);
                main.setStyle(Paint.Style.STROKE);
                main.setStrokeWidth(stroke);
                main.setColor(this.t);
                float arcRadius = 43.0f * density;
                rect.set(centerX - arcRadius, centerY - arcRadius,
                        arcRadius + centerX, arcRadius + centerY);
                canvas.drawArc(rect, 200.0f, 140.0f, false, main);
                float iconHalf = Math.round(38.0f * density) / 2.0f;
                int left = Math.round(centerX - iconHalf);
                int top = Math.round(centerY - iconHalf);
                int right = Math.round(centerX + iconHalf);
                int bottom = Math.round(centerY + iconHalf);
                Drawable drawable = this.G;
                drawable.setBounds(left, top, right, bottom);
                drawable.draw(canvas);
                float titleY = e(530.0f);
                textPaint.setTypeface(display);
                textPaint.setTextSize(getResources().getDisplayMetrics().scaledDensity * 64.0f);
                textPaint.setLetterSpacing(0.0f);
                textPaint.setColor(textHi);
                float baseline = titleY - (textPaint.getFontMetrics().ascent * 0.78f);
                canvas.drawText(String.valueOf(b()), centerX, baseline, textPaint);
                textPaint.setTypeface(labelFont);
                textPaint.setTextSize(getResources().getDisplayMetrics().scaledDensity * 13.0f);
                textPaint.setLetterSpacing(0.2f);
                textPaint.setColor(this.R ? this.n : textDim);
                canvas.drawText(getContext().getString(
                        this.R ? com.example.R.string.gl_ttv_dont_touch : com.example.R.string.gl_ttv_monitoring),
                        centerX, (density * 26.0f) + baseline, textPaint);
                for (float[] point : this.Q) {
                    main.setStyle(Paint.Style.STROKE);
                    main.setStrokeWidth(stroke);
                    main.setColor(this.s);
                    canvas.drawCircle(point[0], point[1], density * 17.0f, main);
                    soft.setMaskFilter(new BlurMaskFilter(density * 7.0f, BlurMaskFilter.Blur.NORMAL));
                    int hot = this.k;
                    soft.setColor(hot);
                    soft.setAlpha(255);
                    float dot = density * 8.0f;
                    canvas.drawCircle(point[0], point[1], dot, soft);
                    main.setStyle(Paint.Style.FILL);
                    main.setColor(hot);
                    canvas.drawCircle(point[0], point[1], dot, main);
                }
            } else if (mode != 2) {
                float scaledDensity = getResources().getDisplayMetrics().scaledDensity;
                if (this.H == 4) {
                    main.setStyle(Paint.Style.STROKE);
                    main.setStrokeWidth(density * 2.0f);
                    main.setColor(this.w);
                    float dash = density * 6.0f;
                    main.setPathEffect(new DashPathEffect(new float[]{dash, dash}, 0.0f));
                    float inset = density * 30.0f;
                    canvas.drawLine(inset, e(425.0f), width - inset, e(425.0f), main);
                    main.setPathEffect(null);
                }
                ArrayDeque<float[]> points = this.U;
                if (points.size() > 1) {
                    Path path = this.F;
                    path.rewind();
                    boolean first = true;
                    for (float[] point : points) {
                        if (first) {
                            path.moveTo(point[0], point[1]);
                        } else {
                            path.lineTo(point[0], point[1]);
                        }
                        first = false;
                    }
                    main.setStyle(Paint.Style.STROKE);
                    main.setStrokeCap(Paint.Cap.ROUND);
                    main.setStrokeJoin(Paint.Join.ROUND);
                    main.setStrokeWidth(12.0f * density);
                    main.setColor(this.x);
                    canvas.drawPath(path, main);
                    main.setStrokeWidth(4.0f * density);
                    main.setColor(outlineColor);
                    canvas.drawPath(path, main);
                }
                float centerX = width / 2.0f;
                float centerY = e(300.0f);
                String value;
                String label;
                if (this.H == 3) {
                    value = String.valueOf(this.W);
                    label = getContext().getString(com.example.R.string.gl_ttv_touch_hz_live);
                    textHi = accent;
                } else {
                    float f = this.b0;
                    value = f < 0.0f ? "\u2014" : String.format(Locale.US, "%.1f", Float.valueOf(f));
                    label = getContext().getString(com.example.R.string.gl_ttv_px_deviation);
                    if (this.b0 > 8.0f) {
                        textHi = this.n;
                    }
                }
                textPaint.setTypeface(display);
                textPaint.setTextSize(72.0f * scaledDensity);
                textPaint.setLetterSpacing(0.0f);
                textPaint.setColor(textHi);
                float baseline = centerY - (textPaint.getFontMetrics().ascent * 0.78f);
                canvas.drawText(value, centerX, baseline, textPaint);
                textPaint.setTypeface(labelFont);
                textPaint.setTextSize(scaledDensity * 13.0f);
                textPaint.setLetterSpacing(0.2f);
                textPaint.setColor(textDim);
                canvas.drawText(label, centerX, (density * 26.0f) + baseline, textPaint);
            } else {
                float centerX = width / 2.0f;
                float centerY = e(330.0f);
                float scaledDensity = getResources().getDisplayMetrics().scaledDensity;
                textPaint.setTypeface(display);
                textPaint.setTextSize(120.0f * scaledDensity);
                textPaint.setLetterSpacing(0.0f);
                textPaint.setColor(textHi);
                textPaint.setAlpha(230);
                float baseline = centerY - (textPaint.getFontMetrics().ascent * 0.78f);
                SparseArray<float[]> pointers = this.S;
                canvas.drawText(String.valueOf(pointers.size()), centerX, baseline, textPaint);
                textPaint.setAlpha(255);
                textPaint.setTypeface(labelFont);
                textPaint.setTextSize(scaledDensity * 13.0f);
                textPaint.setLetterSpacing(0.2f);
                textPaint.setColor(textDim);
                canvas.drawText(getContext().getString(com.example.R.string.gl_ttv_fingers_detected_fmt,
                        Integer.valueOf(this.T)), centerX, (density * 26.0f) + baseline, textPaint);
                for (int i = 0; i < pointers.size(); i++) {
                    float[] point = pointers.valueAt(i);
                    int number = i + 1;
                    main.setStyle(Paint.Style.FILL);
                    float radius = density * 46.0f;
                    main.setShader(new RadialGradient(point[0], point[1], radius,
                            new int[]{this.y, this.v, this.u},
                            new float[]{0.0f, 0.6f, 0.72f}, Shader.TileMode.CLAMP));
                    canvas.drawCircle(point[0], point[1], radius, main);
                    main.setShader(null);
                    soft.setMaskFilter(new BlurMaskFilter(density * 8.0f, BlurMaskFilter.Blur.NORMAL));
                    soft.setColor(accent);
                    soft.setAlpha(180);
                    soft.setStyle(Paint.Style.STROKE);
                    float stroke = density * 2.0f;
                    soft.setStrokeWidth(stroke);
                    float ring = density * 27.0f;
                    canvas.drawCircle(point[0], point[1], ring, soft);
                    soft.setStyle(Paint.Style.FILL);
                    main.setStyle(Paint.Style.STROKE);
                    main.setStrokeWidth(stroke);
                    main.setColor(accent);
                    canvas.drawCircle(point[0], point[1], ring, main);
                    textPaint.setTypeface(display);
                    textPaint.setTextSize(18.0f * scaledDensity);
                    textPaint.setLetterSpacing(0.0f);
                    textPaint.setColor(textHi);
                    Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
                    canvas.drawText(String.valueOf(number), point[0],
                            point[1] - ((fontMetrics.ascent + fontMetrics.descent) / 2.0f), textPaint);
                }
            }
        } else {
            float f25 = width / 6.0f;
            float f26 = height / 11.0f;
            long jUptimeMillis = SystemClock.uptimeMillis();
            soft.setMaskFilter(new BlurMaskFilter(density * 6.0f, BlurMaskFilter.Blur.OUTER));
            for (int i16 = 0; i16 < filled.length; i16++) {
                int i17 = i16 % 6;
                int i18 = i16 / 6;
                rect.set(i17 * f25, i18 * f26, (i17 + 1) * f25, (i18 + 1) * f26);
                if (filled[i16]) {
                    float fMin = Math.min(1.0f, (jUptimeMillis - cellTime[i16]) / 250.0f);
                    soft.setColor(accent);
                    float f28 = 128.0f * fMin;
                    soft.setAlpha(Math.round(f28));
                    canvas.drawRect(rect, soft);
                    main.setStyle(Paint.Style.FILL);
                    main.setColor(this.p);
                    main.setAlpha(Math.round(f28));
                    canvas.drawRect(rect, main);
                    main.setStyle(Paint.Style.STROKE);
                    main.setStrokeWidth(3.0f * density);
                    main.setColor(outlineColor);
                    main.setAlpha(Math.round(fMin * 110.0f));
                    float f29 = 1.5f * density;
                    rect.inset(f29, f29);
                    canvas.drawRect(rect, main);
                    float f30 = (-1.5f) * density;
                    rect.inset(f30, f30);
                } else if (this.O) {
                    main.setStyle(Paint.Style.FILL);
                    main.setColor(this.r);
                    canvas.drawRect(rect, main);
                }
                main.setStyle(Paint.Style.STROKE);
                main.setStrokeWidth(density);
                main.setColor(this.q);
                canvas.drawRect(rect, main);
            }
        }

        if (this.K) {
            if (this.H == 1) {
                postInvalidateOnAnimation();
            } else if (this.H == 0) {
                long now = SystemClock.uptimeMillis();
                for (int i20 = 0; i20 < filled.length; i20++) {
                    if (filled[i20] && now - cellTime[i20] < 250) {
                        postInvalidateOnAnimation();
                        break;
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.J) {
            return true;
        }
        int actionMasked = motionEvent.getActionMasked();
        int i = this.H;
        boolean z = false;
        if (i != 0) {
            if (i == 1) {
                if (actionMasked == MotionEvent.ACTION_DOWN
                        || actionMasked == MotionEvent.ACTION_POINTER_DOWN) {
                    int actionIndex = motionEvent.getActionIndex();
                    this.Q.add(new float[]{motionEvent.getX(actionIndex),
                            motionEvent.getY(actionIndex)});
                }
                if (actionMasked != MotionEvent.ACTION_UP
                        && actionMasked != MotionEvent.ACTION_CANCEL) {
                    z = true;
                }
                this.R = z;
            } else if (i == 2) {
                SparseArray<float[]> sparseArray = this.S;
                if (actionMasked == MotionEvent.ACTION_UP
                        || actionMasked == MotionEvent.ACTION_CANCEL) {
                    sparseArray.clear();
                } else if (actionMasked == MotionEvent.ACTION_POINTER_UP) {
                    sparseArray.remove(motionEvent.getPointerId(motionEvent.getActionIndex()));
                } else {
                    for (int i2 = 0; i2 < motionEvent.getPointerCount(); i2++) {
                        sparseArray.put(motionEvent.getPointerId(i2),
                                new float[]{motionEvent.getX(i2), motionEvent.getY(i2)});
                    }
                    this.T = Math.max(this.T, sparseArray.size());
                }
            } else if (i == 3 || i == 4) {
                ArrayDeque<float[]> arrayDeque = this.U;
                if (actionMasked == MotionEvent.ACTION_DOWN) {
                    arrayDeque.clear();
                }
                if (actionMasked == MotionEvent.ACTION_DOWN
                        || actionMasked == MotionEvent.ACTION_MOVE) {
                    for (int i3 = 0; i3 < motionEvent.getHistorySize(); i3++) {
                        d(motionEvent.getHistoricalX(0, i3),
                                motionEvent.getHistoricalY(0, i3),
                                motionEvent.getHistoricalEventTime(i3));
                    }
                    d(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getEventTime());
                }
                if (actionMasked == MotionEvent.ACTION_UP && this.H == 4
                        && arrayDeque.size() > 8) {
                    float[] fArr = arrayDeque.peekFirst();
                    float[] fArr2 = arrayDeque.peekLast();
                    float fHypot = (float) Math.hypot(fArr2[0] - fArr[0], fArr2[1] - fArr[1]);
                    if (fHypot < 1.0f) {
                        fHypot = 1.0f;
                    }
                    float fMax = 0.0f;
                    for (float[] fArr3 : arrayDeque) {
                        float f = fArr2[0];
                        float f2 = fArr[0];
                        float f3 = fArr[1];
                        fMax = Math.max(fMax, Math.abs(
                                ((f3 - fArr3[1]) * (f - f2))
                                        - ((fArr2[1] - f3) * (f2 - fArr3[0]))) / fHypot);
                    }
                    this.b0 = fMax / this.h;
                }
            }
        } else if (actionMasked == MotionEvent.ACTION_DOWN
                || actionMasked == MotionEvent.ACTION_POINTER_DOWN
                || actionMasked == MotionEvent.ACTION_MOVE) {
            for (int i4 = 0; i4 < motionEvent.getHistorySize(); i4++) {
                for (int i5 = 0; i5 < motionEvent.getPointerCount(); i5++) {
                    c(motionEvent.getHistoricalX(i5, i4), motionEvent.getHistoricalY(i5, i4));
                }
            }
            for (int i6 = 0; i6 < motionEvent.getPointerCount(); i6++) {
                c(motionEvent.getX(i6), motionEvent.getY(i6));
            }
            if (this.N == this.L.length && this.I != null) {
                postDelayed(() -> {
                    if (this.J || this.I == null) {
                        return;
                    }
                    this.I.x();
                }, 300L);
            }
        }
        TouchTestActivity listener = this.I;
        if (listener != null) {
            listener.y();
        }
        invalidate();
        return true;
    }

    public void setListener(TouchTestActivity activity) {
        this.I = activity;
    }
}
