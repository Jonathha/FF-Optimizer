package com.example.ui.zayon;

import android.app.Activity;
import android.util.Log;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import java.util.Arrays;
import java.util.HashSet;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/qv3.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/qv3.smali
 *
 * PARTIAL, on purpose. R8-merged utility class. Only the members referenced
 * by the existing codebase (PermissionPromptOverlay permission request h, AppCompatActivity/AppCompatDelegateImpl parent-activity
 * navigation d/e/f, xp3 profile version tags a..g) are rebuilt, checked
 * against the Smali:
 *   - Restored throws PackageManager.NameNotFoundException on e() and f()
 *     required by catch blocks in AppCompatDelegateImpl and AppCompatActivity.
 * Unrelated merged helpers (AdMob/Tink/etc.) are omitted. Shared helpers stay
 * by reference (AppCompatActivity, b, pj). Name preserved.
 */
public abstract class qv3 {
    public static final byte[] a = {48, 49, 53, 0};
    public static final byte[] b = {48, 49, 48, 0};
    public static final byte[] c = {48, 48, 57, 0};
    public static final byte[] d = {48, 48, 53, 0};
    public static final byte[] e = {48, 48, 49, 0};
    public static final byte[] f = {48, 48, 49, 0};
    public static final byte[] g = {48, 48, 50, 0};

    public static String f(Context context, ComponentName componentName) throws PackageManager.NameNotFoundException {
        String string;
        ActivityInfo activityInfo = context.getPackageManager().getActivityInfo(componentName, Build.VERSION.SDK_INT >= 29 ? 269222528 : 787072);
        String str = activityInfo.parentActivityName;
        if (str != null) {
            return str;
        }
        Bundle bundle = activityInfo.metaData;
        if (bundle == null || (string = bundle.getString("android.support.PARENT_ACTIVITY")) == null) {
            return null;
        }
        if (string.charAt(0) != '.') {
            return string;
        }
        return context.getPackageName() + string;
    }

    public static Intent g(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, int i2) {
        return ContextCompat.registerReceiver(context, broadcastReceiver, intentFilter, str, null, i2);
    }

    public static void h(Activity activity, String[] strArr, int i2) {
        HashSet hashSet = new HashSet();
        for (int i3 = 0; i3 < strArr.length; i3++) {
            if (TextUtils.isEmpty(strArr[i3])) {
                com.example.ui.zayon.b.o(pj.o(new StringBuilder("Permission request for permissions "), Arrays.toString(strArr), " must not contain null or empty values"));
                return;
            }
            if (Build.VERSION.SDK_INT < 33 && TextUtils.equals(strArr[i3], "android.permission.POST_NOTIFICATIONS")) {
                hashSet.add(Integer.valueOf(i3));
            }
        }
        int size = hashSet.size();
        String[] strArr2 = size > 0 ? new String[strArr.length - size] : strArr;
        if (size > 0) {
            if (size == strArr.length) {
                return;
            }
            int i4 = 0;
            for (int i5 = 0; i5 < strArr.length; i5++) {
                if (!hashSet.contains(Integer.valueOf(i5))) {
                    strArr2[i4] = strArr[i5];
                    i4++;
                }
            }
        }
        activity.requestPermissions(strArr, i2);
    }

    public static void p() {
        Log.isLoggable("InstallReferrerClient", 2);
    }
}
