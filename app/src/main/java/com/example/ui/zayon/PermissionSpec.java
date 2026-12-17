package com.example.ui.zayon;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class PermissionSpec {
    public static final PermissionSpec i;
    public static final List<PermissionSpec> j;
    public final String a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final boolean f;
    public final u40 g;
    public final u40 h;

    static {
        PermissionSpec wm0Var = new PermissionSpec("overlay", com.example.R.drawable.ic_layers, com.example.R.string.sh_perm_overlay_title, com.example.R.string.sh_perm_overlay_desc, com.example.R.string.sh_perm_overlay_note, true, new u40(17), new u40(18));
        i = wm0Var;
        j = Arrays.asList(new PermissionSpec("usage", com.example.R.drawable.ic_query_stats, com.example.R.string.sh_perm_usage_title, com.example.R.string.sh_perm_usage_desc, com.example.R.string.sh_perm_restricted_note, true, new u40(19), new u40(20)), wm0Var, new PermissionSpec("notif", com.example.R.drawable.ic_notifications, com.example.R.string.sh_perm_notif_title, com.example.R.string.sh_perm_notif_desc, com.example.R.string.sh_perm_notif_note, true, new u40(21), new u40(22)), new PermissionSpec("access", com.example.R.drawable.ic_accessibility_new, com.example.R.string.sh_perm_access_title, com.example.R.string.sh_perm_access_desc, com.example.R.string.sh_perm_restricted_note, false, new u40(23), new u40(24)));
    }

    public PermissionSpec(String str, int i2, int i3, int i4, int i5, boolean z, u40 u40Var, u40 u40Var2) {
        this.a = str;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = z;
        this.g = u40Var;
        this.h = u40Var2;
    }

    public static void a(Activity activity) {
        try {
            activity.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + activity.getPackageName())));
        } catch (ActivityNotFoundException | SecurityException unused) {
        }
    }

    public static ArrayList b(Context context) {
        ActivityManager activityManager;
        ArrayList arrayList = new ArrayList();
        for (PermissionSpec wm0Var : j) {
            if (wm0Var.f && (!"overlay".equals(wm0Var.a) || Build.VERSION.SDK_INT < 29 || (activityManager = (ActivityManager) context.getSystemService("activity")) == null || !activityManager.isLowRamDevice())) {
                if (!wm0Var.g.b(context)) {
                    arrayList.add(wm0Var);
                }
            }
        }
        return arrayList;
    }
}
