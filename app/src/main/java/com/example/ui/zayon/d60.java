package com.example.ui.zayon;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/d60.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/d60.smali
 *
 * PARTIAL, on purpose. d60 is a large R8-merged utility class combining Zayon
 * string decryption with unrelated third-party library helpers (BouncyCastle,
 * Media3 ID3 parser, Firebase, Guava, OMID, Checksums, InstantApps).
 * Rebuilt members actually referenced by Zayon and reconstructed app classes:
 *   d (int[])          -> XOR key table {90, 60, 113, 46, 107, 23, 68, 41}
 *   f (Object)         -> lock object for A/M logging
 *   f(String)          -> Zayon hex-XOR UTF-8 string decoder (SoundRunner, TouchBridge,
 *                         TouchRunner, ProfileFragment, PusatFragment, AccessRestrictionDialog, AdbShellBackend, et0, MergedRunnable, OverlaySoundController, v20)
 *   h(Context, int)    -> ResourceManagerInternal drawable lookup (AppCompatTextView)
 *   j()                -> Build.VERSION.SDK_INT >= 30 (uv0)
 *   A(String)          -> synchronized log helper delegating to M(str, null) (b60, fc1, ba3)
 *   M(String, Throwable) -> throwable/stack formatting helper (A)
 * Unrelated library fields and methods remain omitted. Name preserved.
 */
public abstract class d60 {
    public static final int[] d = {90, 60, 113, 46, 107, 23, 68, 41};
    public static final Object f = new Object();

    public static void A(String str) {
        synchronized (f) {
            M(str, null);
        }
    }

    public static void M(String str, Throwable th) {
        String strReplace;
        if (th != null) {
            synchronized (f) {
                Throwable cause = th;
                while (true) {
                    if (cause == null) {
                        strReplace = Log.getStackTraceString(th).trim().replace("\t", "    ");
                        break;
                    }
                    if (cause instanceof UnknownHostException) {
                        strReplace = "UnknownHostException (no network)";
                        break;
                    }
                    cause = cause.getCause();
                }
            }
        } else {
            strReplace = null;
        }
        if (TextUtils.isEmpty(strReplace)) {
            return;
        }
        String strReplace2 = strReplace.replace("\n", "\n  ");
        int length = str.length();
        new StringBuilder(String.valueOf(strReplace2).length() + length + 3 + 1);
    }

    public static String f(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) (Integer.parseInt(str.substring(i2, i2 + 2), 16) ^ (((i * 7) + d[i & 7]) & 255));
        }
        return new String(bArr, StandardCharsets.UTF_8);
    }

    public static Drawable h(Context context, int i) {
        return androidx.appcompat.content.res.AppCompatResources.getDrawable(context, i);
    }

    public static boolean j() {
        return Build.VERSION.SDK_INT >= 30;
    }
}
