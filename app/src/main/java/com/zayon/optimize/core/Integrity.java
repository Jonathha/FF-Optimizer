package com.zayon.optimize.core;

import android.content.Context;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/com/zayon/optimize/core/Integrity.java
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/com/zayon/optimize/core/Integrity.smali
 */
final class Integrity {
    public static Context a = null;
    public static Object b = null;
    public static volatile String c = "";
    public static volatile long d;

    public static synchronized Object a() {
        return b;
    }

    public static String error() {
        return c;
    }

    public static String token(String str) {
        c = "no_gms";
        return "";
    }
}
