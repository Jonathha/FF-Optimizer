package com.example.ui.zayon;

import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.SystemClock;
import android.view.View;
import android.view.animation.PathInterpolator;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/hm0.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/hm0.smali
 *
 * Cleaned JADX duplicated loop branches and resolved r27 -> OverlayTheme.q directly
 * from OverlayFeatureSlotsView.smali.
 */
public final class OverlayFeatureSlotsView extends View {
    public final OverlayPanelView h;
    public final OverlayTheme i;
    public final long[] j;
    public final long[] k;
    public final long[] l;
    public final long[] m;
    public final Paint n;
    public final Paint o;
    public final Paint p;
    public final Paint q;
    public final ColorMatrix r;
    public final Path s;
    public Paint t;
    public Paint u;
    public String[] v;
    public String w;

    public OverlayFeatureSlotsView(OverlayPanelView dm0Var) {
        super(dm0Var.getContext());
        this.j = new long[12];
        this.k = new long[12];
        this.l = new long[12];
        this.m = new long[12];
        this.n = new Paint(1);
        this.o = new Paint(1);
        this.p = new Paint(1);
        this.q = new Paint();
        this.r = new ColorMatrix();
        this.s = new Path();
        this.h = dm0Var;
        this.i = dm0Var.s;
        long jUptimeMillis = SystemClock.uptimeMillis();
        for (int i = 0; i < this.j.length; i++) {
            this.j[i] = -1L;
            this.k[i] = -1L;
            this.l[i] = -1L;
            this.m[i] = jUptimeMillis;
        }
    }

    public final float a(int i) {
        int i2 = this.h.v;
        int i3 = i2 / 2;
        int i4 = i2 / 4;
        return (((i % i3) % i4) * 106.0f) + (i < i3 ? 48.0f : 1112.0f - (((i4 - 1) * 8.0f) + (i4 * 98.0f)));
    }

    public final int b(float f, float f2) {
        int i = 0;
        while (true) {
            OverlayPanelView dm0Var = this.h;
            if (i >= dm0Var.v) {
                return -1;
            }
            float fA = dm0Var.a(a(i) + 60.0f);
            int i2 = dm0Var.v;
            float fB = dm0Var.b((((i % (i2 / 2)) / (i2 / 4)) * 79.5f) + 54.0f + 10.0f);
            if (f >= fA) {
                float f3 = this.i.c;
                if (f <= (98.0f * f3) + fA && f2 >= fB && f2 <= (71.5f * f3) + fB) {
                    return i;
                }
            }
            i++;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.t == null) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        boolean needsInvalidate = false;
        OverlayPanelView dm0Var = this.h;
        for (int i = 0; i < dm0Var.v; i++) {
            OverlayTheme ck0Var = this.i;
            float f = ck0Var.c;
            int iWhite = ck0Var.r;
            int iDarkText = ck0Var.y;
            int iAccent = ck0Var.q;
            int[] iArr = dm0Var.u;
            boolean[] zArr = dm0Var.l;
            int iFeat = iArr[i];
            iu iuVar = (iFeat >= 0 && iFeat < OverlayFeatureCatalog.c.length) ? OverlayFeatureCatalog.c[iFeat] : null;
            boolean hasFeat = iuVar != null;
            boolean isActive = false;
            if (hasFeat) {
                isActive = (iFeat == 16 && dm0Var.h)
                        || (iFeat == 13 && dm0Var.i)
                        || (iFeat == 21 && dm0Var.j)
                        || (iFeat == 2 && dm0Var.k)
                        || (iFeat == 12 && zArr[0])
                        || (iFeat == 22 && zArr[1])
                        || (iFeat == 9 && dm0Var.m)
                        || (iFeat == 23 && dm0Var.o)
                        || (iFeat == 19 && dm0Var.p)
                        || (iFeat == 20 && dm0Var.q)
                        || (iFeat == 17 && dm0Var.r);
            }
            if (this.u == null) {
                this.u = OverlayTheme.l(ck0Var.p, 17.0f, 0.0f, iWhite, f);
            }
            float fCenterCoordX = a(i) + 60.0f + 49.0f;
            int iSlots = dm0Var.v;
            float fSlotTop = (((i % (iSlots / 2)) / (iSlots / 4)) * 79.5f) + 54.0f + 10.0f;
            float fCenterX = dm0Var.a(fCenterCoordX);
            float fCenterY = dm0Var.b(fSlotTop + 23.5f);
            float fHexW = f * 54.0f;
            float fHexH = f * 47.0f;

            canvas.save();
            boolean slotAnim = false;
            long jWiggle = this.k[i];
            if (jWiggle >= 0 && hasFeat) {
                float fElapsed = (jUptimeMillis - jWiggle) - (i * 41.0f);
                if (fElapsed >= 0.0f) {
                    int iStep = (int) (fElapsed / 300.0f);
                    float fInterp = OverlayPanelView.e0.getInterpolation((fElapsed % 300.0f) / 300.0f);
                    canvas.rotate(iStep % 2 == 0 ? (fInterp * 5.0f) - 2.5f : 2.5f - (fInterp * 5.0f), fCenterX, fCenterY);
                }
                slotAnim = true;
            }

            float fScale = 1.0f;
            float fAlpha = 1.0f;
            float fLuma = 1.0f;
            long jPop = this.j[i];
            if (jPop >= 0) {
                float fT = (jUptimeMillis - jPop) / 500.0f;
                if (fT >= 1.0f) {
                    this.j[i] = -1L;
                } else {
                    PathInterpolator pathInterpolator = OverlayPanelView.V;
                    fScale = td1.m(fT, pathInterpolator, new float[]{0.0f, 0.6f, 1.0f}, new float[]{0.3f, 1.14f, 1.0f});
                    fAlpha = td1.m(fT, pathInterpolator, new float[]{0.0f, 0.6f, 1.0f}, new float[]{0.0f, 1.0f, 1.0f});
                    fLuma = (pathInterpolator.getInterpolation(Math.max(0.0f, fT)) * -1.2f) + 2.2f;
                    slotAnim = true;
                }
            }

            canvas.save();
            canvas.scale(fScale, fScale, fCenterX, fCenterY);
            int iLayer = -1;
            if (fAlpha < 1.0f || fLuma != 1.0f) {
                ColorMatrix colorMatrix = this.r;
                colorMatrix.setScale(fLuma, fLuma, fLuma, 1.0f);
                Paint paintLayer = this.q;
                paintLayer.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                paintLayer.setAlpha(Math.round(td1.e(fAlpha) * 255.0f));
                iLayer = canvas.saveLayer(fCenterX - fHexW, fCenterY - fHexH, fCenterX + fHexW, fCenterY + fHexH, paintLayer);
            }

            float fHexL = fCenterX - (fHexW / 2.0f);
            float fHexT = fCenterY - (fHexH / 2.0f);
            Paint paintHex = this.n;
            paintHex.setColor(hasFeat ? ck0Var.q0 : ck0Var.l0);
            Path path = this.s;
            OverlayTheme.h(path, fHexL, fHexT, fHexW, fHexH);
            canvas.drawPath(path, paintHex);

            paintHex.setColor(isActive ? iAccent : ck0Var.z);
            float fInset = 1.5f * f;
            float fInset2 = fInset * 2.0f;
            OverlayTheme.h(path, fHexL + fInset, fHexT + fInset, fHexW - fInset2, fHexH - fInset2);
            canvas.drawPath(path, paintHex);

            Paint paintIcon = this.o;
            if (hasFeat && iFeat == 9 && dm0Var.n != null) {
                this.u.setColor(isActive ? iDarkText : iWhite);
                float fMeasure = this.u.measureText(dm0Var.n);
                OverlayTheme.d(canvas, this.u, dm0Var.n, fCenterX - (fMeasure / 2.0f), pj.c(this.u, 0.915f, pj.d(this.u, true, 2.0f, fCenterY)));
            } else if (hasFeat) {
                paintIcon.setColor(isActive ? iDarkText : iWhite);
                OverlayTheme.i(canvas, iuVar.a, fCenterX, fCenterY, f * 24.0f, paintIcon);
            } else {
                float fPulse = td1.m(((jUptimeMillis - this.m[i]) % 1600L) / 1600.0f, OverlayPanelView.e0, new float[]{0.0f, 0.5f, 1.0f}, new float[]{0.35f, 1.0f, 0.35f});
                paintIcon.setColor(OverlayTheme.a(iAccent, fPulse));
                OverlayTheme.i(canvas, "add", fCenterX, fCenterY, 24.0f * f, paintIcon);
                slotAnim = true;
            }

            if (iLayer >= 0) {
                canvas.restoreToCount(iLayer);
            }
            canvas.restore();

            if (dm0Var.w && hasFeat) {
                long jBadge = this.l[i];
                if (jBadge >= 0) {
                    float fMin = Math.min(1.0f, (jUptimeMillis - jBadge) / 300.0f);
                    float fBadgeScale = OverlayPanelView.W.getInterpolation(fMin);
                    if (fMin < 1.0f) {
                        slotAnim = true;
                    }
                    canvas.save();
                    canvas.translate((f * 51.0f) + fHexL, (3.0f * f) + fHexT);
                    canvas.rotate(45.0f);
                    canvas.scale(fBadgeScale, fBadgeScale);
                    float fDiamond = f * 9.0f;
                    if (OverlayTheme.g()) {
                        canvas.drawRect(-fDiamond, -fDiamond, fDiamond, fDiamond, this.p);
                    }
                    paintHex.setColor(ck0Var.F);
                    canvas.drawRect(-fDiamond, -fDiamond, fDiamond, fDiamond, paintHex);
                    canvas.rotate(-45.0f);
                    paintIcon.setColor(ck0Var.I);
                    OverlayTheme.j(canvas, "remove", 0.0f, 0.0f, f * 14.0f, paintIcon, 14.0f);
                    canvas.restore();
                }
            }
            canvas.restore();

            String strLabel = hasFeat ? this.v[iFeat] : this.w;
            this.t.setColor(isActive ? iAccent : (hasFeat ? ck0Var.w : ck0Var.x));
            OverlayTheme.d(canvas, this.t, strLabel, fCenterX - (this.t.measureText(strLabel) / 2.0f), pj.c(this.t, 0.992f, dm0Var.b(fSlotTop + 47.0f + 5.0f)));
            needsInvalidate |= slotAnim;
        }
        if (needsInvalidate) {
            postInvalidateDelayed(33L - (SystemClock.uptimeMillis() % 33L));
        }
    }
}
