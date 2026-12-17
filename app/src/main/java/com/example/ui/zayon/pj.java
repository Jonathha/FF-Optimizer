package com.example.ui.zayon;

import android.graphics.Paint;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/pj.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/pj.smali
 *
 * PARTIAL, on purpose. pj is a merged utility class; only the members used by
 * the reconstructed Home/UI and Overlay views are rebuilt (checked against the Smali):
 *   b(float, float, float, float) -> (p2 - (p0 * p1)) / p3  (ChevronsView, GameIconView, OverlayFeatureCatalogView, OverlayPanelController)
 *   c(Paint, float, float) -> (paint.getTextSize() * p1) + p2 (OverlayFeatureSlotsView, OverlayFeatureCatalogView, OverlaySlidersView, OverlayToastView)
 *   d(Paint, boolean, float, float) -> p3 - (OverlayTheme.k(paint, p1) / p2) (OverlayFeatureSlotsView)
 *   i(int, String, StringBuilder) -> sb.append(str).append(i).toString() (s1.b)
 *   n(String, String, String) -> s1 + s2 + s3 (td1.f)
 *   o(StringBuilder, String, String) -> sb.append(s1).append(s2).toString() (qv3.h)
 *   p(StringBuilder, String x4) -> sb.append(s1..s4).toString() (nd1.toString)
 *   w(float, float, float, float) -> ((p0 - p1) * p2) + p3  (NavTabSizeTween, hd.n, OverlayFpsGaugeView, OverlayPanelController)
 *   x(String, String) -> str + str2 (gp3.V, gp3.b)
 * Every other member of pj is not rebuilt because none of the reconstructed
 * classes touch it. Name preserved.
 */
public abstract class pj {
    public static float b(float f, float f2, float f3, float f4) {
        return (f3 - (f * f2)) / f4;
    }

    public static float c(Paint paint, float f, float f2) {
        return (paint.getTextSize() * f) + f2;
    }

    public static float d(Paint paint, boolean z, float f, float f2) {
        return f2 - ((paint.getTextSize() * (z ? 1.25f : 1.3f)) / f);
    }

    public static String i(int i, String str, StringBuilder sb) {
        sb.append(str);
        sb.append(i);
        return sb.toString();
    }

    public static String n(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String o(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static String p(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        return sb.toString();
    }

    public static float w(float f, float f2, float f3, float f4) {
        return ((f - f2) * f3) + f4;
    }

    public static String x(String str, String str2) {
        return str + str2;
    }
}
