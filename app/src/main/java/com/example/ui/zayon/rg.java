package com.example.ui.zayon;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/rg.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/rg.smali
 *
 * PARTIAL, on purpose. R8-minified ColorUtils; only h(int, int)
 * (setAlphaComponent) used by TokenCoinView, OrbView, LogoMarkView and
 * HoldButtonView is rebuilt (checked against the Smali). In Smali, b.o(str)
 * directly throws IllegalArgumentException(str) (verified in b.smali), inlined
 * here to avoid depending on b. All other ColorUtils methods are omitted.
 *
 * ADIÇÃO (frente Game Space, 2026-11-20): a(III[F)V (RGBToHSL) + o campo
 * ThreadLocal a, recuperados de ORIGINAIS/Zayon_v1.0.6(14)_src/smali/rg.smali
 * (.method public static a(III[F)V e .field public static final
 * a:Ljava/lang/ThreadLocal;). O pg (quantizador do Palette, cadeia do
 * GameCatalogCache) usa rg.a como scratch e rg.a(r, g, b, hsl) para
 * converter cada cor; sem eles o pg não compila. Algoritmo idêntico ao
 * Smali (max/min, delta, hue % 360 com +360 se negativo, saturação
 * delta / (1 - |2L - 1|), cada saída presa em [0, 1] — hue em [0, 360]).
 * Nenhum comportamento existente foi alterado.
 * Name preserved.
 */
public abstract class rg {
    public static final ThreadLocal<float[]> a = new ThreadLocal<>();

    public static void a(int i, int i2, int i3, float[] fArr) {
        float f = i / 255.0f;
        float f2 = i2 / 255.0f;
        float f3 = i3 / 255.0f;
        float max = Math.max(f, Math.max(f2, f3));
        float min = Math.min(f, Math.min(f2, f3));
        float delta = max - min;
        float l = (max + min) / 2.0f;
        float h;
        float s;
        if (max == min) {
            h = 0.0f;
            s = 0.0f;
        } else {
            if (max == f) {
                h = ((f2 - f3) / delta) % 6.0f;
            } else if (max == f2) {
                h = ((f3 - f) / delta) + 2.0f;
            } else {
                h = ((f - f2) / delta) + 4.0f;
            }
            s = delta / (1.0f - Math.abs((2.0f * l) - 1.0f));
        }
        h = (h * 60.0f) % 360.0f;
        if (h < 0.0f) {
            h += 360.0f;
        }
        fArr[0] = h < 0.0f ? 0.0f : Math.min(h, 360.0f);
        fArr[1] = s < 0.0f ? 0.0f : Math.min(s, 1.0f);
        fArr[2] = l < 0.0f ? 0.0f : Math.min(l, 1.0f);
    }

    public static int e(float f, int i, int i2) {
        return androidx.core.graphics.ColorUtils.calculateMinimumAlpha(i, i2, f);
    }

    public static int h(int i, int i2) {
        if (i2 >= 0 && i2 <= 255) {
            return (i & 16777215) | (i2 << 24);
        }
        throw new IllegalArgumentException("alpha must be between 0 and 255.");
    }
}
