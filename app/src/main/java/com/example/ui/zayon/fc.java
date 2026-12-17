package com.example.ui.zayon;

import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/fc.smali */
public abstract class fc {
    public static final gc a = new gc();

    public static byte[] a(byte[] bArr) {
        int length = bArr.length;
        gc gcVar = a;
        gcVar.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(((length + 2) / 3) * 4);
        try {
            gcVar.a(bArr, length, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (Exception e) {
            throw new u("exception encoding base64 string: " + e.getMessage(), e, 2);
        }
    }
}
