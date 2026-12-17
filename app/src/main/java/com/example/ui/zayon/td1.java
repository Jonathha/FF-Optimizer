package com.example.ui.zayon;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.BlurMaskFilter;
import android.graphics.Path;
import android.os.Trace;
import android.view.animation.Interpolator;
import java.util.ArrayList;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/td1.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/td1.smali
 *
 * PARTIAL, on purpose. td1 is a large merged class (final, implements zj1,
 * with unrelated static tables). Only the members called by MainActivity and
 * the reconstructed UI / Overlay / Splash / Game-tab classes are rebuilt,
 * checked against the Smali (the constant 0x3f13cd36 equals 0.57735f):
 *   m (String[]) -> touch test key prefixes (GameLabFragment)
 *   b(String) -> Trace.beginSection truncated to 127 chars (i51)
 *   c(float) -> BlurMaskFilter(s(radius), NORMAL)
 *   e(float) -> clamp [0.0f, 1.0f]
 *   f(String) -> SVG path parser (OverlayTheme) — reconstructed cleanly from td1.smali
 *   g(Context) -> fontScale=1.0f and min 360dp density scaling (MainActivity)
 *   i(Context, String) -> zayon_touch_test "<key>_has" boolean (GameLabFragment)
 *   m(float, Interpolator, float[], float[]) -> keyframe float interpolator (x5, OverlayFeatureSlotsView, OverlayToastView)
 *   o(SvgPathDataNode[], Path) -> PathDataNode renderer for f(String)
 *   p(Context, String) -> zayon_touch_test "<key>_ok" boolean (GameLabFragment)
 *   q(Context) -> zayon_touch_test SharedPreferences (i, p)
 *   r(float, float, float) -> clamp((val - start) / duration) (SplashOverlayView)
 *   s(float) -> max(0.01f, (radius - 0.5f) / 0.57735f)
 * Not rebuilt: the zj1 interface, the unrelated static fields and all other members.
 * Names preserved.
 */
public final class td1 {
    public static final String[] m = {"grid", "ghost", "multi", "samp", "jit"};

    public static void b(String str) {
        if (str.length() > 127) {
            str = str.substring(0, 127);
        }
        Trace.beginSection(str);
    }

    public static BlurMaskFilter c(float f) {
        return new BlurMaskFilter(s(f), BlurMaskFilter.Blur.NORMAL);
    }

    public static float e(float f) {
        if (f < 0.0f) {
            return 0.0f;
        }
        if (f > 1.0f) {
            return 1.0f;
        }
        return f;
    }

    public static Path f(String str) {
        float[] fArr;
        Path path = new Path();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = 1;
        while (i2 < str.length()) {
            while (i2 < str.length()) {
                char cCharAt = str.charAt(i2);
                if (((cCharAt - 'A') * (cCharAt - 'Z') <= 0 || (cCharAt - 'a') * (cCharAt - 'z') <= 0)
                        && cCharAt != 'e' && cCharAt != 'E') {
                    break;
                }
                i2++;
            }
            String strTrim = str.substring(i, i2).trim();
            if (!strTrim.isEmpty()) {
                if (strTrim.charAt(0) == 'z' || strTrim.charAt(0) == 'Z') {
                    fArr = new float[0];
                } else {
                    try {
                        int length = strTrim.length();
                        float[] fArr2 = new float[length];
                        int length2 = strTrim.length();
                        int i3 = 0;
                        int i4 = 1;
                        while (i4 < length2) {
                            boolean z = false;
                            boolean z2 = false;
                            boolean z3 = false;
                            boolean z4 = false;
                            int i5 = i4;
                            while (i5 < strTrim.length()) {
                                char cCharAt2 = strTrim.charAt(i5);
                                if (cCharAt2 != ' ') {
                                    if (cCharAt2 != 'E' && cCharAt2 != 'e') {
                                        switch (cCharAt2) {
                                            case ',':
                                                z = false;
                                                z3 = true;
                                                break;
                                            case '-':
                                                if (i5 == i4 || z) {
                                                    z = false;
                                                } else {
                                                    z = false;
                                                    z3 = true;
                                                    z4 = true;
                                                }
                                                break;
                                            case '.':
                                                if (!z2) {
                                                    z = false;
                                                    z2 = true;
                                                } else {
                                                    z = false;
                                                    z3 = true;
                                                    z4 = true;
                                                }
                                                break;
                                            default:
                                                z = false;
                                                break;
                                        }
                                    } else {
                                        z = true;
                                    }
                                } else {
                                    z = false;
                                    z3 = true;
                                }
                                if (z3) {
                                    break;
                                }
                                i5++;
                            }
                            if (i4 < i5) {
                                fArr2[i3] = Float.parseFloat(strTrim.substring(i4, i5));
                                i3++;
                            }
                            i4 = z4 ? i5 : i5 + 1;
                        }
                        if (i3 < 0) {
                            throw new IllegalArgumentException();
                        }
                        if (length < 0) {
                            throw new ArrayIndexOutOfBoundsException();
                        }
                        int iMin = Math.min(i3, length);
                        fArr = new float[i3];
                        System.arraycopy(fArr2, 0, fArr, 0, iMin);
                    } catch (NumberFormatException e) {
                        android.util.Log.e("td1", pj.n("error in parsing \"", strTrim, "\""), e);
                        return null;
                    }
                }
                arrayList.add(new SvgPathDataNode(strTrim.charAt(0), fArr));
            }
            i = i2;
            i2++;
        }
        if (i2 - i == 1 && i < str.length()) {
            arrayList.add(new SvgPathDataNode(str.charAt(i), new float[0]));
        }
        try {
            o((SvgPathDataNode[]) arrayList.toArray(new SvgPathDataNode[0]), path);
            return path;
        } catch (RuntimeException e2) {
            android.util.Log.e("td1", "Error in parsing ".concat(str), e2);
            return null;
        }
    }

    public static Context g(Context context) {
        Configuration configuration = context.getResources().getConfiguration();
        Configuration configuration2 = new Configuration(configuration);
        configuration2.fontScale = 1.0f;
        int i = configuration.smallestScreenWidthDp;
        if (i > 0 && i < 360) {
            float f = i / 360.0f;
            configuration2.densityDpi = Math.max(1, Math.round(configuration.densityDpi * f));
            configuration2.smallestScreenWidthDp = 360;
            configuration2.screenWidthDp = Math.round(configuration.screenWidthDp / f);
            configuration2.screenHeightDp = Math.round(configuration.screenHeightDp / f);
        }
        return configuration2.equals(configuration) ? context : context.createConfigurationContext(configuration2);
    }

    public static boolean i(Context context, String str) {
        return q(context).getBoolean(str + "_has", false);
    }

    public static float m(float f, Interpolator interpolator, float[] fArr, float[] fArr2) {
        int i = 0;
        if (f <= fArr[0]) {
            return fArr2[0];
        }
        while (i < fArr.length - 1) {
            int i2 = i + 1;
            float f2 = fArr[i2];
            if (f <= f2) {
                float f3 = fArr[i];
                float f4 = (f - f3) / (f2 - f3);
                float f5 = fArr2[i];
                return (interpolator.getInterpolation(f4) * (fArr2[i2] - f5)) + f5;
            }
            i = i2;
        }
        return fArr2[fArr2.length - 1];
    }

    public static void o(SvgPathDataNode[] lm0VarArr, Path path) {
        int i;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float[] fArr = new float[6];
        char c = 'm';
        for (SvgPathDataNode lm0Var : lm0VarArr) {
            char c2 = lm0Var.a;
            float[] fArr2 = lm0Var.b;
            float f11 = fArr[0];
            float f12 = fArr[1];
            float f13 = fArr[2];
            float f14 = fArr[3];
            float f15 = fArr[4];
            float f16 = fArr[5];
            switch (c2) {
                case 'A':
                case 'a':
                    i = 7;
                    break;
                case 'C':
                case 'c':
                    i = 6;
                    break;
                case 'H':
                case 'V':
                case 'h':
                case 'v':
                    i = 1;
                    break;
                case 'Q':
                case 'S':
                case 'q':
                case 's':
                    i = 4;
                    break;
                case 'Z':
                case 'z':
                    path.close();
                    path.moveTo(f15, f16);
                    f11 = f15;
                    f13 = f11;
                    f12 = f16;
                    f14 = f12;
                default:
                    i = 2;
                    break;
            }
            float f17 = f15;
            float f18 = f16;
            float f19 = f11;
            float f20 = f12;
            for (int i2 = 0; i2 < fArr2.length; i2 += i) {
                if (c2 == 'A') {
                    int i3 = i2 + 5;
                    int i4 = i2 + 6;
                    SvgPathDataNode.a(path, f19, f20, fArr2[i3], fArr2[i4], fArr2[i2], fArr2[i2 + 1], fArr2[i2 + 2], fArr2[i2 + 3] != 0.0f, fArr2[i2 + 4] != 0.0f);
                    f13 = fArr2[i3];
                    f = fArr2[i4];
                    f14 = f;
                    f2 = f13;
                } else if (c2 == 'C') {
                    int i5 = i2 + 2;
                    int i6 = i2 + 3;
                    int i7 = i2 + 4;
                    int i8 = i2 + 5;
                    path.cubicTo(fArr2[i2], fArr2[i2 + 1], fArr2[i5], fArr2[i6], fArr2[i7], fArr2[i8]);
                    f2 = fArr2[i7];
                    f = fArr2[i8];
                    f13 = fArr2[i5];
                    f14 = fArr2[i6];
                } else if (c2 == 'H') {
                    f = f20;
                    path.lineTo(fArr2[i2], f);
                    f2 = fArr2[i2];
                } else if (c2 == 'Q') {
                    int i9 = i2 + 1;
                    int i10 = i2 + 2;
                    int i11 = i2 + 3;
                    path.quadTo(fArr2[i2], fArr2[i9], fArr2[i10], fArr2[i11]);
                    f13 = fArr2[i2];
                    f14 = fArr2[i9];
                    f2 = fArr2[i10];
                    f = fArr2[i11];
                } else if (c2 == 'V') {
                    f2 = f19;
                    path.lineTo(f2, fArr2[i2]);
                    f = fArr2[i2];
                } else if (c2 != 'a') {
                    if (c2 == 'c') {
                        int i12 = i2 + 2;
                        int i13 = i2 + 3;
                        int i14 = i2 + 4;
                        int i15 = i2 + 5;
                        path.rCubicTo(fArr2[i2], fArr2[i2 + 1], fArr2[i12], fArr2[i13], fArr2[i14], fArr2[i15]);
                        f13 = fArr2[i12] + f19;
                        f14 = fArr2[i13] + f20;
                        f19 += fArr2[i14];
                        f20 += fArr2[i15];
                    } else if (c2 != 'h') {
                        if (c2 != 'q') {
                            if (c2 != 'v') {
                                if (c2 == 'L') {
                                    int i16 = i2 + 1;
                                    path.lineTo(fArr2[i2], fArr2[i16]);
                                    f2 = fArr2[i2];
                                    f = fArr2[i16];
                                } else if (c2 == 'M') {
                                    f2 = fArr2[i2];
                                    f = fArr2[i2 + 1];
                                    if (i2 > 0) {
                                        path.lineTo(f2, f);
                                    } else {
                                        path.moveTo(f2, f);
                                        f17 = f2;
                                        f18 = f;
                                    }
                                } else if (c2 == 'S') {
                                    if (c == 'c' || c == 's' || c == 'C' || c == 'S') {
                                        f19 = (f19 * 2.0f) - f13;
                                        f20 = (f20 * 2.0f) - f14;
                                    }
                                    int i17 = i2 + 1;
                                    int i18 = i2 + 2;
                                    int i19 = i2 + 3;
                                    path.cubicTo(f19, f20, fArr2[i2], fArr2[i17], fArr2[i18], fArr2[i19]);
                                    f13 = fArr2[i2];
                                    f14 = fArr2[i17];
                                    f2 = fArr2[i18];
                                    f = fArr2[i19];
                                } else if (c2 == 'T') {
                                    if (c == 'q' || c == 't' || c == 'Q' || c == 'T') {
                                        f19 = (f19 * 2.0f) - f13;
                                        f20 = (f20 * 2.0f) - f14;
                                    }
                                    int i20 = i2 + 1;
                                    path.quadTo(f19, f20, fArr2[i2], fArr2[i20]);
                                    f2 = fArr2[i2];
                                    f = fArr2[i20];
                                    f13 = f19;
                                    f14 = f20;
                                } else if (c2 == 'l') {
                                    int i21 = i2 + 1;
                                    path.rLineTo(fArr2[i2], fArr2[i21]);
                                    f19 += fArr2[i2];
                                    f6 = fArr2[i21];
                                    f20 += f6;
                                } else if (c2 == 'm') {
                                    float f21 = fArr2[i2];
                                    f19 += f21;
                                    float f22 = fArr2[i2 + 1];
                                    f20 += f22;
                                    if (i2 > 0) {
                                        path.rLineTo(f21, f22);
                                    } else {
                                        path.rMoveTo(f21, f22);
                                        f2 = f19;
                                        f17 = f2;
                                        f = f20;
                                        f18 = f;
                                        f19 = f2;
                                        f20 = f;
                                        c = c2;
                                        continue;
                                    }
                                } else if (c2 != 's') {
                                    if (c2 == 't') {
                                        if (c == 'q' || c == 't' || c == 'Q' || c == 'T') {
                                            f9 = f19 - f13;
                                            f10 = f20 - f14;
                                        } else {
                                            f10 = 0.0f;
                                            f9 = 0.0f;
                                        }
                                        int i22 = i2 + 1;
                                        path.rQuadTo(f9, f10, fArr2[i2], fArr2[i22]);
                                        float f23 = f9 + f19;
                                        float f24 = f10 + f20;
                                        f19 += fArr2[i2];
                                        f20 += fArr2[i22];
                                        f14 = f24;
                                        f13 = f23;
                                    }
                                } else {
                                    if (c == 'c' || c == 's' || c == 'C' || c == 'S') {
                                        f7 = f20 - f14;
                                        f8 = f19 - f13;
                                    } else {
                                        f8 = 0.0f;
                                        f7 = 0.0f;
                                    }
                                    int i23 = i2 + 1;
                                    int i24 = i2 + 2;
                                    int i25 = i2 + 3;
                                    path.rCubicTo(f8, f7, fArr2[i2], fArr2[i23], fArr2[i24], fArr2[i25]);
                                    f3 = fArr2[i2] + f19;
                                    f4 = fArr2[i23] + f20;
                                    f19 += fArr2[i24];
                                    f5 = fArr2[i25];
                                    f20 += f5;
                                    f13 = f3;
                                    f14 = f4;
                                }
                            } else {
                                path.rLineTo(0.0f, fArr2[i2]);
                                f6 = fArr2[i2];
                                f20 += f6;
                            }
                        } else {
                            int i26 = i2 + 1;
                            int i27 = i2 + 2;
                            int i28 = i2 + 3;
                            path.rQuadTo(fArr2[i2], fArr2[i26], fArr2[i27], fArr2[i28]);
                            f3 = fArr2[i2] + f19;
                            f4 = fArr2[i26] + f20;
                            f19 += fArr2[i27];
                            f5 = fArr2[i28];
                            f20 += f5;
                            f13 = f3;
                            f14 = f4;
                        }
                    } else {
                        path.rLineTo(fArr2[i2], 0.0f);
                        f19 += fArr2[i2];
                    }
                    f2 = f19;
                    f = f20;
                } else {
                    int i29 = i2 + 5;
                    float f25 = fArr2[i29] + f19;
                    int i30 = i2 + 6;
                    float f26 = fArr2[i30] + f20;
                    SvgPathDataNode.a(path, f19, f20, f25, f26, fArr2[i2], fArr2[i2 + 1], fArr2[i2 + 2], fArr2[i2 + 3] != 0.0f, fArr2[i2 + 4] != 0.0f);
                    f2 = f19 + fArr2[i29];
                    f = f20 + fArr2[i30];
                    f13 = f2;
                    f14 = f;
                }
                f19 = f2;
                f20 = f;
                c = c2;
            }
            fArr[0] = f19;
            fArr[1] = f20;
            fArr[2] = f13;
            fArr[3] = f14;
            fArr[4] = f17;
            fArr[5] = f18;
            c = lm0Var.a;
        }
    }

    public static boolean p(Context context, String str) {
        return q(context).getBoolean(str + "_ok", false);
    }

    public static SharedPreferences q(Context context) {
        return context.getSharedPreferences("zayon_touch_test", 0);
    }

    public static float r(float f, float f2, float f3) {
        return e((f - f2) / f3);
    }

    public static float s(float f) {
        return Math.max(0.01f, (f - 0.5f) / 0.57735f);
    }
}
