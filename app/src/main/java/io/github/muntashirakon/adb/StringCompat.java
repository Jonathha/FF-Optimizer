package io.github.muntashirakon.adb;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/io/github/muntashirakon/adb/StringCompat.smali */
final class StringCompat {
    public static byte[] getBytes(String str, String str2) {
        return str.getBytes(Charset.forName(str2));
    }
}
