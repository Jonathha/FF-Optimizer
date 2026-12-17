package com.example.ui.zayon;

import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Color;
import android.util.SparseIntArray;
import com.zayon.optimize.overlay.OverlayService;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/el0.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/el0.smali
 *
 * Hue-shifting ContextWrapper for overlay color theming. Cleaned duplicated
 * fallback branches from JADX output; logic matches HueShiftContextWrapper.smali. Names preserved.
 */
public final class HueShiftContextWrapper extends ContextWrapper {
    public static final float[] e = {198.0f, 150.0f, 321.0f, 32.0f, 0.0f};
    public static final float[] f = {0.0f, -1.0f, 1.0f, 1.0f, -1.0f};
    public final float a;
    public final float b;
    public final SparseIntArray c;
    public final float[] d;

    public HueShiftContextWrapper(OverlayService overlayService, float f2, float f3) {
        super(overlayService);
        this.c = new SparseIntArray();
        this.d = new float[3];
        this.a = f2;
        this.b = f3;
    }

    public static int a(Context context, int i) {
        int iHSVToColor;
        int color = context.getColor(i);
        if (!(context instanceof HueShiftContextWrapper)) {
            return color;
        }
        HueShiftContextWrapper el0Var = (HueShiftContextWrapper) context;
        synchronized (el0Var) {
            int iIndexOfKey = el0Var.c.indexOfKey(color);
            if (iIndexOfKey >= 0) {
                return el0Var.c.valueAt(iIndexOfKey);
            }
            Color.colorToHSV(color, el0Var.d);
            float[] fArr = el0Var.d;
            float f2 = fArr[1];
            if (f2 >= 0.06f && fArr[2] >= 0.02f && fArr[0] >= 175.0f && fArr[0] <= 250.0f) {
                if (fArr[2] < 0.85f || f2 < 0.25f) {
                    float fLum = ((Color.blue(color) * 0.114f) + ((Color.green(color) * 0.587f) + (Color.red(color) * 0.299f))) / 255.0f;
                    float[] fArr2 = el0Var.d;
                    fArr2[1] = fArr2[1] * 0.2f;
                    fArr2[2] = Math.min(1.0f, fLum);
                } else {
                    fArr[0] = (((((fArr[0] - 198.0f) * 0.35f) + el0Var.a) % 360.0f) + 360.0f) % 360.0f;
                    fArr[1] = Math.min(1.0f, f2 * 1.2f);
                }
                iHSVToColor = Color.HSVToColor(Color.alpha(color), el0Var.d);
            } else if (f2 >= 0.25f && fArr[2] >= 0.5f && Math.abs(((((fArr[0] - el0Var.a) % 360.0f) + 540.0f) % 360.0f) - 180.0f) < 24.0f) {
                el0Var.d[0] = ((((el0Var.b * 24.0f) + el0Var.a) % 360.0f) + 360.0f) % 360.0f;
                iHSVToColor = Color.HSVToColor(Color.alpha(color), el0Var.d);
            } else {
                iHSVToColor = color;
            }
            el0Var.c.put(color, iHSVToColor);
            return iHSVToColor;
        }
    }
}
