package com.example.ui.zayon;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import androidx.core.app.NotificationManagerCompat;
import com.zayon.optimize.overlay.OverlayService;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.spec.InvalidKeySpecException;
import java.util.NoSuchElementException;

public final /* synthetic */ class u40 implements DnsFailureCallback {
    public final /* synthetic */ int h;

    public /* synthetic */ u40(int i) {
        this.h = i;
    }

    public static /* synthetic */ void c() {
        throw new NoSuchElementException();
    }

    public static /* synthetic */ void d(int i, String str) {
        throw new IllegalArgumentException(str + i);
    }

    public static /* synthetic */ void e(Object obj, Object obj2, Object obj3, Throwable th) {
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append(obj2);
        sb.append(obj3);
        throw new IllegalStateException(sb.toString(), th);
    }

    public static /* synthetic */ void f(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static /* synthetic */ void g(String str) throws InvalidKeyException {
        throw new InvalidKeyException(str);
    }

    public static /* synthetic */ void h(String str, int i, Object obj, int i2) throws IOException {
        throw new IOException(str + i + obj + i2);
    }

    public static /* synthetic */ void j(String str, Throwable th) {
        throw new RuntimeException(str, th);
    }

    public static /* synthetic */ void k(Throwable th) throws InvalidKeyException {
        throw new InvalidKeyException(th);
    }

    public static /* synthetic */ void l(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static /* synthetic */ void m(String str) {
        throw new NullPointerException(str);
    }

    public static /* synthetic */ void n(Object obj, String str) throws InvalidKeyException {
        throw new InvalidKeyException(str + obj);
    }

    public static /* synthetic */ void o(String str) {
        throw new RuntimeException(str);
    }

    public static /* synthetic */ void p(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static /* synthetic */ void q(String str) throws InvalidKeySpecException {
        throw new InvalidKeySpecException(str);
    }

    public static /* synthetic */ void r(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    public static /* synthetic */ void s(String str) throws InvalidAlgorithmParameterException {
        throw new InvalidAlgorithmParameterException(str);
    }

    public static /* synthetic */ void t(String str) {
        throw new IndexOutOfBoundsException(str);
    }

    @Override // defpackage.DnsFailureCallback
    public void a() {
        boolean z = OverlayService.p;
    }

    public boolean b(Context context) {
        switch (this.h) {
            case 17:
                return Settings.canDrawOverlays(context);
            case 18:
            case 20:
            default:
                String string = Settings.Secure.getString(context.getContentResolver(), "enabled_accessibility_services");
                if (TextUtils.isEmpty(string)) {
                    return false;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(context.getPackageName());
                sb.append("/");
                return string.contains(sb.toString());
            case 19:
                AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
                return appOpsManager != null && appOpsManager.checkOpNoThrow("android:get_usage_stats", Process.myUid(), context.getPackageName()) == 0;
            case 21:
                return NotificationManagerCompat.from(context).areNotificationsEnabled();
        }
    }
}
