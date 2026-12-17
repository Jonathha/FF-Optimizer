package com.example.ui.zayon;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.LocaleList;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.os.LocaleListCompat;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Locale;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/ee2.smali */
/* PARTIAL, on purpose: R8 merged Zayon locale config helper (h, i, j, g, n) with ProfileInstaller binary I/O (c, j, l, m, o, p) and unrelated AdMob/Guava/RecyclerView helpers whose dependencies are absent. Only Zayon and repo-referenced members are recovered. */
public abstract class ee2 {
    public static final String[] h = {"en", "id", "pt-BR", "es", "vi", "th", "ar", "hi", "tr", "zh-CN"};
    public static final String[] i = {"English", "Indonesia", "Português", "Español", "Tiếng Việt", "ไทย", "العربية", "हिन्दी", "Türkçe", "简体中文"};
    public static final String[] j = {"EN", "ID", "PT", "ES", "VI", "TH", "AR", "HI", "TR", "ZH"};

    public static byte[] c(byte[] bArr) throws IOException {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } catch (Throwable th) {
                try {
                    deflaterOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            deflater.end();
            throw th3;
        }
    }

    public static String g() {
        LocaleListCompat za0VarB = AppCompatDelegate.getApplicationLocales();
        Locale localeB = !za0VarB.isEmpty() ? za0VarB.get(0) : Resources.getSystem().getConfiguration().getLocales().get(0);
        if (localeB == null) {
            return "en";
        }
        String language = localeB.getLanguage();
        language.getClass();
        switch (language) {
            case "ar":
                return "ar";
            case "es":
                return "es";
            case "hi":
                return "hi";
            case "id":
            case "in":
                return "id";
            case "pt":
                return "pt-BR";
            case "th":
                return "th";
            case "tr":
                return "tr";
            case "vi":
                return "vi";
            case "zh":
                String country = localeB.getCountry();
                return ("Hant".equals(localeB.getScript()) || "TW".equals(country) || "HK".equals(country) || "MO".equals(country)) ? "en" : "zh-CN";
            default:
                return "en";
        }
    }

    public static byte[] j(InputStream inputStream, int i2) throws IOException {
        byte[] bArr = new byte[i2];
        int i3 = 0;
        while (i3 < i2) {
            int i4 = inputStream.read(bArr, i3, i2 - i3);
            if (i4 < 0) {
                b.d(b60.l(i2, "Not enough bytes to read: "));
                return null;
            }
            i3 += i4;
        }
        return bArr;
    }

    public static byte[] l(FileInputStream fileInputStream, int i2, int i3) throws IOException {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i3];
            byte[] bArr2 = new byte[2048];
            int i4 = 0;
            int iInflate = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i4 < i2) {
                int i5 = fileInputStream.read(bArr2);
                if (i5 < 0) {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i2 + " bytes");
                }
                inflater.setInput(bArr2, 0, i5);
                try {
                    iInflate += inflater.inflate(bArr, iInflate, i3 - iInflate);
                    i4 += i5;
                } catch (DataFormatException e) {
                    throw new IllegalStateException(e.getMessage());
                }
            }
            if (i4 == i2) {
                if (!inflater.finished()) {
                    throw new IllegalStateException("Inflater did not finish");
                }
                inflater.end();
                return bArr;
            }
            throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i2 + " actual=" + i4);
        } catch (Throwable th) {
            inflater.end();
            throw th;
        }
    }

    public static long m(InputStream inputStream, int i2) throws IOException {
        byte[] bArrJ = j(inputStream, i2);
        long j2 = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            j2 += ((long) (bArrJ[i3] & 255)) << (i3 * 8);
        }
        return j2;
    }

    public static Context n(Context context) {
        if (Build.VERSION.SDK_INT >= 33) {
            return context;
        }
        LocaleListCompat za0VarB = AppCompatDelegate.getApplicationLocales();
        if (za0VarB.isEmpty() || za0VarB.get(0) == null) {
            return context;
        }
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        configuration.setLocales(new LocaleList(za0VarB.get(0)));
        return context.createConfigurationContext(configuration);
    }

    public static void o(OutputStream outputStream, long j2, int i2) throws IOException {
        byte[] bArr = new byte[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            bArr[i3] = (byte) ((j2 >> (i3 * 8)) & 255);
        }
        outputStream.write(bArr);
    }

    public static void p(ByteArrayOutputStream byteArrayOutputStream, int i2) throws IOException {
        o(byteArrayOutputStream, i2, 2);
    }
}
