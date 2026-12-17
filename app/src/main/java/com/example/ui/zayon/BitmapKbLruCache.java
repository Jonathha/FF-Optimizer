package com.example.ui.zayon;

import android.graphics.Bitmap;
import android.util.LruCache;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/j00.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/j00.smali
 *
 * Bitmap LruCache (size in KB) used by l00 field k. No decompilation error
 * found. The original smali has no declared constructor: l00 calls
 * LruCache.<init>(I)V directly on the new j00 (R8 inlined it); the Java
 * equivalent is the constructor below. Name preserved.
 */
public final class BitmapKbLruCache extends LruCache {
    public BitmapKbLruCache(int i) {
        super(i);
    }

    @Override // android.util.LruCache
    public final int sizeOf(Object obj, Object obj2) {
        return ((Bitmap) obj2).getByteCount() / 1024;
    }
}
