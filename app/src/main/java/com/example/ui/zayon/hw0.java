package com.example.ui.zayon;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import com.zayon.optimize.core.ZyCore;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/hw0.smali */
public abstract class hw0 {
    public static final String a = d60.f("0002260cc9173d39e01ed215cc1ac9e6");

    /* JADX WARN: Code duplicated, block: B:27:0x0078  */
    public static Bitmap a(Context context) {
        Bitmap bitmapCreateBitmap;
        byte[] bArrM;
        PrivilegeManager v1VarE = PrivilegeManager.e(context);
        String strOvCmd = ZyCore.ovCmd(16, 0, 0, 0, null, null);
        if (!strOvCmd.isEmpty()) {
            byte[] bArrM2 = v1VarE.m(strOvCmd);
            if (bArrM2 == null || bArrM2.length < 16) {
                bitmapCreateBitmap = null;
            } else {
                ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArrM2).order(ByteOrder.LITTLE_ENDIAN);
                int i = byteBufferOrder.getInt(0);
                int i2 = byteBufferOrder.getInt(4);
                int i3 = byteBufferOrder.getInt(8);
                if (i <= 0 || i2 <= 0 || i > 8192 || i2 > 8192) {
                    bitmapCreateBitmap = null;
                } else {
                    long j = ((long) i) * ((long) i2) * 4;
                    long length = ((long) bArrM2.length) - j;
                    if ((i3 == 1 || i3 == 2) && length >= 12 && length <= 32) {
                        bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                        bitmapCreateBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(bArrM2, (int) length, (int) j));
                        bitmapCreateBitmap.setHasAlpha(false);
                    } else {
                        bitmapCreateBitmap = null;
                    }
                }
            }
            if (bitmapCreateBitmap != null) {
                return bitmapCreateBitmap;
            }
            String strOvCmd2 = ZyCore.ovCmd(16, 1, 0, 0, null, null);
            if (!strOvCmd2.isEmpty() && (bArrM = v1VarE.m(strOvCmd2)) != null && bArrM.length >= 64) {
                return BitmapFactory.decodeByteArray(bArrM, 0, bArrM.length);
            }
        }
        return null;
    }

    public static Uri b(Context context, Bitmap bitmap, String str) throws IOException, InterruptedException {
        String str2 = "Game";
        boolean z = false;
        if (str != null) {
            try {
                PackageManager packageManager = context.getPackageManager();
                String strReplaceAll = String.valueOf(packageManager.getApplicationLabel(packageManager.getApplicationInfo(str, 0))).replaceAll("[^A-Za-z0-9]", "");
                if (!strReplaceAll.isEmpty()) {
                    str2 = strReplaceAll;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        String strP = pj.p(new StringBuilder(d60.f("0002260cc965")), str2, "_", new SimpleDateFormat("yyyyMMdd_HHmmss_SSS", Locale.US).format(new Date()), ".jpg");
        if (Build.VERSION.SDK_INT >= 29) {
            ContentResolver contentResolver = context.getContentResolver();
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", strP);
            contentValues.put("mime_type", "image/jpeg");
            contentValues.put("relative_path", Environment.DIRECTORY_PICTURES + "/" + a);
            contentValues.put("is_pending", (Integer) 1);
            Uri uriInsert = contentResolver.insert(MediaStore.Images.Media.getContentUri("external_primary"), contentValues);
            if (uriInsert == null) {
                return null;
            }
            try {
                OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert);
                if (outputStreamOpenOutputStream != null) {
                    try {
                        if (bitmap.compress(Bitmap.CompressFormat.JPEG, 90, outputStreamOpenOutputStream)) {
                            z = true;
                        }
                    } catch (Throwable th) {
                        try {
                            outputStreamOpenOutputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                if (outputStreamOpenOutputStream != null) {
                    outputStreamOpenOutputStream.close();
                }
                if (z) {
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("is_pending", (Integer) 0);
                    contentResolver.update(uriInsert, contentValues2, null, null);
                } else {
                    contentResolver.delete(uriInsert, null, null);
                }
                if (z) {
                    return uriInsert;
                }
                return null;
            } catch (Throwable th3) {
                if (0 != 0) {
                    ContentValues contentValues3 = new ContentValues();
                    contentValues3.put("is_pending", (Integer) 0);
                    contentResolver.update(uriInsert, contentValues3, null, null);
                } else {
                    contentResolver.delete(uriInsert, null, null);
                }
                throw th3;
            }
        }
        File externalCacheDir = context.getExternalCacheDir();
        if (externalCacheDir == null) {
            return null;
        }
        File file = new File(externalCacheDir, strP);
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            if (!bitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream)) {
                fileOutputStream.close();
                return null;
            }
            fileOutputStream.close();
            String str3 = Environment.getExternalStorageDirectory().getAbsolutePath() + "/" + Environment.DIRECTORY_PICTURES + "/" + a;
            String strN = pj.n(str3, "/", strP);
            PrivilegeManager.e(context).l("mkdir -p '" + str3 + "' && cp '" + file.getAbsolutePath() + "' '" + strN + "'");
            file.delete();
            if (!new File(strN).exists()) {
                return null;
            }
            final Uri[] uriArr = {null};
            final Object obj = new Object();
            MediaScannerConnection.scanFile(context, new String[]{strN}, new String[]{"image/jpeg"}, new MediaScannerConnection.OnScanCompletedListener() { // from class: gw0
                @Override // android.media.MediaScannerConnection.OnScanCompletedListener
                public final void onScanCompleted(String str4, Uri uri) {
                    Object obj2 = obj;
                    Uri[] uriArr2 = uriArr;
                    synchronized (obj2) {
                        uriArr2[0] = uri;
                        obj2.notifyAll();
                    }
                }
            });
            synchronized (obj) {
                try {
                    if (uriArr[0] == null) {
                        obj.wait(3000L);
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            Uri uri = uriArr[0];
            return uri != null ? uri : Uri.fromFile(new File(strN));
        } catch (Throwable th5) {
            try {
                fileOutputStream.close();
            } catch (Throwable th6) {
                th5.addSuppressed(th6);
            }
            throw th5;
        }
    }
}
