package com.example.ui.zayon;

import android.app.AppOpsManager;
import android.app.usage.UsageStats;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.Drawable;
import android.os.Process;
import com.example.R;
import com.example.ui.zayon.gamespace.GameEntry;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/*
 * Merged helper recovered from APP-Guarly vx2:
 *   - vx2(Context, int): Game catalog query A() + icon rasterization B(GameEntry, int).
 *   - vx2(Object, int, Object): ShellProcessHandle wrapper (alive, close).
 */
public final class vx2 implements ShellProcessHandle {
    public final /* synthetic */ int h;
    public Object i;
    public Object j;

    public vx2(Context context, int i) {
        this.h = i;
        this.i = context.getApplicationContext();
        this.j = context.getPackageManager();
    }

    public /* synthetic */ vx2(int i, Object obj, Object obj2, boolean z) {
        this.h = i;
        this.j = obj;
        this.i = obj2;
    }

    public /* synthetic */ vx2(Object obj, int i, Object obj2) {
        this.h = i;
        this.i = obj;
        this.j = obj2;
    }

    public ArrayList<GameEntry> A() {
        Map<String, UsageStats> mapQueryAndAggregateUsageStats;
        UsageStatsManager usageStatsManager;
        Intent intentAddCategory = new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER");
        PackageManager packageManager = (PackageManager) this.j;
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intentAddCategory, 0);
        Context context = (Context) this.i;
        AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
        if (appOpsManager == null || appOpsManager.checkOpNoThrow("android:get_usage_stats", Process.myUid(), context.getPackageName()) != 0 || (usageStatsManager = (UsageStatsManager) context.getSystemService("usagestats")) == null) {
            mapQueryAndAggregateUsageStats = null;
        } else {
            try {
                mapQueryAndAggregateUsageStats = usageStatsManager.queryAndAggregateUsageStats(0L, System.currentTimeMillis());
            } catch (RuntimeException unused) {
                mapQueryAndAggregateUsageStats = null;
            }
        }
        HashSet<String> hashSet = new HashSet<>();
        ArrayList<GameEntry> arrayList = new ArrayList<>();
        String packageName = context.getPackageName();
        Context contextN = ee2.n(context);
        Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
        while (it.hasNext()) {
            ApplicationInfo applicationInfo = it.next().activityInfo.applicationInfo;
            String str = applicationInfo.packageName;
            if (!str.equals(packageName) && hashSet.add(str)) {
                String strTrim = String.valueOf(applicationInfo.loadLabel(packageManager)).trim();
                UsageStats usageStats = mapQueryAndAggregateUsageStats == null ? null : mapQueryAndAggregateUsageStats.get(str);
                boolean z = applicationInfo.category == 0 || (applicationInfo.flags & 33554432) != 0;
                long totalTimeInForeground = (usageStats == null ? 0L : usageStats.getTotalTimeInForeground()) / 60000;
                long hours = totalTimeInForeground / 60;
                long minutes = totalTimeInForeground % 60;
                String playtime = hours > 0
                        ? contextN.getString(com.example.R.string.hm_playtime_hm, Long.valueOf(hours), Long.valueOf(minutes))
                        : contextN.getString(com.example.R.string.hm_playtime_m, Long.valueOf(minutes));
                arrayList.add(new GameEntry(str, strTrim, playtime, z));
            }
        }
        final Collator collator = Collator.getInstance();
        arrayList.sort(new Comparator<GameEntry>() {
            @Override
            public int compare(GameEntry o1, GameEntry o2) {
                return collator.compare(o1.b, o2.b);
            }
        });
        return arrayList;
    }

    public Bitmap B(GameEntry entry, int i) {
        Drawable icon;
        PackageManager packageManager = (PackageManager) this.j;
        try {
            icon = packageManager.getApplicationIcon(entry.a);
        } catch (PackageManager.NameNotFoundException unused) {
            icon = packageManager.getDefaultActivityIcon();
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        if (icon instanceof AdaptiveIconDrawable) {
            AdaptiveIconDrawable adaptiveIconDrawable = (AdaptiveIconDrawable) icon;
            int iRound = Math.round(i * 0.25f);
            Drawable background = adaptiveIconDrawable.getBackground();
            Drawable foreground = adaptiveIconDrawable.getForeground();
            if (background != null) {
                int i2 = -iRound;
                int i3 = i + iRound;
                background.setBounds(i2, i2, i3, i3);
                background.draw(canvas);
            }
            if (foreground != null) {
                int i4 = -iRound;
                int i5 = i + iRound;
                foreground.setBounds(i4, i4, i5, i5);
                foreground.draw(canvas);
            }
        } else {
            icon.setBounds(0, 0, i, i);
            icon.draw(canvas);
        }
        return bitmapCreateBitmap;
    }

    @Override // com.example.ui.zayon.ShellProcessHandle
    public final boolean alive() {
        return !((AtomicBoolean) this.i).get();
    }

    @Override // com.example.ui.zayon.ShellProcessHandle
    public final void close() {
        try {
            ((java.lang.Process) this.j).destroy();
        } catch (RuntimeException unused) {
        }
    }
}
