package com.zayon.optimize.overlay;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.SystemClock;
import android.provider.Settings;
import android.view.WindowManager;
import android.widget.Toast;
import com.example.R;
import com.zayon.optimize.core.ZyCore;
import com.example.ui.zayon.al0;
import com.example.ui.zayon.ShowTouchesHelper;
import com.example.ui.zayon.OverlayTheme;
import com.example.ui.zayon.HeatMonitor;
import com.example.ui.zayon.dk0;
import com.example.ui.zayon.OverlayPanelController;
import com.example.ui.zayon.e4;
import com.example.ui.zayon.ec;
import com.example.ui.zayon.ee2;
import com.example.ui.zayon.OverlayServiceStateSupplier;
import com.example.ui.zayon.OverlayControlConfig;
import com.example.ui.zayon.fr;
import com.example.ui.zayon.EdgeDockGuideView;
import com.example.ui.zayon.g7;
import com.example.ui.zayon.gp3;
import com.example.ui.zayon.kc0;
import com.example.ui.zayon.NotificationBlocker;
import com.example.ui.zayon.OverlayServiceRunnable;
import com.example.ui.zayon.BatterySaver;
import com.example.ui.zayon.mk;
import com.example.ui.zayon.ok;
import com.example.ui.zayon.SimpleNotificationBuilder;
import com.example.ui.zayon.MergedTouchListener;
import com.example.ui.zayon.t00;
import com.example.ui.zayon.PrivilegeStateListener;
import com.example.ui.zayon.u40;
import com.example.ui.zayon.NetworkOptimizer;
import com.example.ui.zayon.PrivilegeManager;
import com.example.ui.zayon.v10;
import com.example.ui.zayon.GfxProfileApplier;
import com.example.ui.zayon.OverlayStopLog;
import com.example.ui.zayon.z21;
import java.util.Locale;

public class OverlayService extends Service {
    public static volatile boolean p;
    public static volatile boolean q;
    public static final Object r = new Object();
    public static PrivilegeStateListener s;
    public OverlayPanelController h;
    public boolean k;
    public boolean l;
    public long m;
    public String n;
    public final Handler i = new Handler(Looper.getMainLooper());
    public final OverlayServiceRunnable j = new OverlayServiceRunnable(this, 0);
    public final g7 o = new g7(6, this);

    public static boolean b(Context context) {
        return context.getSharedPreferences("zayon_hemat_baterai", 0).getBoolean("applied", false) || context.getSharedPreferences("zayon_network", 0).getBoolean("dns_applied", false) || context.getApplicationContext().getSharedPreferences("zayon_scan_guard", 0).getBoolean("saved", false) || context.getSharedPreferences("zayon_show_touches", 0).getBoolean("applied", false);
    }

    public static boolean c() {
        return p || q;
    }

    public static void d(Context context) {
        Context applicationContext = context.getApplicationContext();
        synchronized (r) {
            try {
                if (c()) {
                    return;
                }
                new NotificationBlocker(applicationContext).restoreNotifications();
                PrivilegeManager v1VarE = PrivilegeManager.e(applicationContext);
                for (int i = 0; i < 20 && v1VarE.n() == null && !c(); i++) {
                    SystemClock.sleep(500L);
                }
                if (v1VarE.n() == null) {
                    if (!b(applicationContext)) {
                        int[] iArr = GfxProfileApplier.a;
                        if (applicationContext.getApplicationContext().getSharedPreferences("zayon_gfx_game", 0).getAll().isEmpty()) {
                            return;
                        }
                    }
                    f(applicationContext);
                    return;
                }
                synchronized (r) {
                    try {
                        if (c()) {
                            return;
                        }
                        new BatterySaver(applicationContext).disableBatterySaver();
                        if (c()) {
                            return;
                        }
                        new ShowTouchesHelper(applicationContext).restoreShowTouches();
                        if (c()) {
                            return;
                        }
                        NetworkOptimizer networkOptimizer = new NetworkOptimizer(applicationContext, new u40(16));
                        networkOptimizer.destroyed = true;
                        networkOptimizer.active = false;
                        networkOptimizer.sync();
                        networkOptimizer.workerExecutor.shutdown();
                        if (c()) {
                            return;
                        }
                        if (GfxProfileApplier.b(applicationContext)) {
                            GfxProfileApplier.s(applicationContext, new OverlayServiceStateSupplier(1));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void e(Context context) {
        if (PrivilegeManager.e(context).n() == null) {
            f(context);
            return;
        }
        synchronized (r) {
            try {
                if (c()) {
                    return;
                }
                new BatterySaver(context).disableBatterySaver();
                if (c()) {
                    return;
                }
                new ShowTouchesHelper(context).restoreShowTouches();
                if (c()) {
                    return;
                }
                NetworkOptimizer networkOptimizer = new NetworkOptimizer(context, new u40(16));
                networkOptimizer.destroyed = true;
                networkOptimizer.active = false;
                networkOptimizer.sync();
                networkOptimizer.workerExecutor.shutdown();
                if (c()) {
                    return;
                }
                int[] iArr = GfxProfileApplier.a;
                synchronized (GfxProfileApplier.class) {
                    if (!c()) {
                        PrivilegeManager v1VarE = PrivilegeManager.e(context);
                        if (v1VarE.n() != null) {
                            GfxProfileApplier.w(v1VarE, context);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [ll0, u1] */
    public static synchronized void f(final Context context) {
        if (s != null) {
            return;
        }
        final PrivilegeManager v1VarE = PrivilegeManager.e(context);
        PrivilegeStateListener r2 = new PrivilegeStateListener() {
            @Override // defpackage.PrivilegeStateListener
            public final void a() {
                PrivilegeManager v1Var = v1VarE;
                Context context2 = context;
                boolean z = OverlayService.p;
                synchronized (OverlayService.class) {
                    if (OverlayService.s != null && v1Var.n() != null && !OverlayService.c()) {
                        v1Var.i(OverlayService.s);
                        OverlayService.s = null;
                        new Thread(new e4(context2, 7), "zayon-restore").start();
                    }
                }
            }
        };
        s = r2;
        v1VarE.b(r2);
    }

    public final void a() {
        if (this.h == null) {
            return;
        }
        boolean zFeatureActive = ZyCore.featureActive(0);
        if (zFeatureActive) {
            this.m = 0L;
        } else if (this.m == 0) {
            this.m = SystemClock.uptimeMillis();
        }
        int i = 1;
        if (!this.l) {
            if (zFeatureActive && ZyCore.featureInfo(0)[3] > 60) {
                g();
                return;
            } else {
                if (this.k) {
                    return;
                }
                this.k = true;
                new Thread(new OverlayServiceRunnable(this, i), "zayon-renew").start();
                return;
            }
        }
        if (zFeatureActive) {
            g();
            return;
        }
        OverlayPanelController dl0Var = this.h;
        if (dl0Var != null && dl0Var.f) {
            Toast.makeText(this, getString(R.string.mo_space_expired), 1).show();
        }
        this.n = "permit_expired";
        stopSelf();
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        Context contextN = ee2.n(context);
        Configuration configuration = new Configuration();
        configuration.uiMode = 32;
        if (Build.VERSION.SDK_INT < 33) {
            configuration.setLocales(contextN.getResources().getConfiguration().getLocales());
        }
        super.attachBaseContext(contextN.createConfigurationContext(configuration));
    }

    public final void g() {
        Handler handler = this.i;
        OverlayServiceRunnable kl0Var = this.j;
        handler.removeCallbacks(kl0Var);
        int i = ZyCore.featureInfo(0)[3];
        handler.postDelayed(kl0Var, ((long) Math.max(0, this.l ? i + 1 : i - 60)) * 1000);
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        OverlayPanelController dl0Var = this.h;
        if (dl0Var != null) {
            dl0Var.f();
        }
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        registerReceiver(this.o, new IntentFilter("android.intent.action.SCREEN_ON"));
    }

    @Override // android.app.Service
    public final void onDestroy() {
        this.i.removeCallbacks(this.j);
        try {
            unregisterReceiver(this.o);
        } catch (IllegalArgumentException unused) {
        }
        OverlayPanelController dl0Var = this.h;
        if (dl0Var != null) {
            dl0Var.r(false);
        }
        boolean z = this.h == null && !q && GfxProfileApplier.b(this);
        this.h = null;
        p = false;
        String str = this.n;
        if (str == null) {
            str = "service_stopped";
        }
        OverlayStopLog.g(this, str);
        Context applicationContext = getApplicationContext();
        if (z) {
            new Thread(new e4(applicationContext, 8), "zayon-restore").start();
        } else {
            new Handler(Looper.getMainLooper()).postDelayed(new e4(applicationContext, 9), 15000L);
        }
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        int i3 = 2;
        int i4 = 0;
        if (intent != null && "com.zayon.optimize.overlay.STOP".equals(intent.getAction())) {
            q = false;
            this.n = "game_launch_failed";
            stopSelf();
            return 2;
        }
        NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
        if (notificationManager != null) {
            notificationManager.createNotificationChannel(new NotificationChannel("zayon_overlay", getString(R.string.mo_fgs_channel), 2));
        }
        SimpleNotificationBuilder pi0Var = new SimpleNotificationBuilder(this, "zayon_overlay");
        pi0Var.u.icon = R.drawable.ic_zayon_mark;
        pi0Var.e = SimpleNotificationBuilder.c(getString(R.string.mo_fgs_title));
        int i5 = 1;
        pi0Var.d(2, true);
        pi0Var.v = true;
        Notification notificationB = pi0Var.b();
        if (Build.VERSION.SDK_INT >= 34) {
            startForeground(4201, notificationB, 1073741824);
        } else {
            startForeground(4201, notificationB);
        }
        if (!Settings.canDrawOverlays(this)) {
            q = false;
            this.n = "no_overlay_perm";
            stopSelf();
            return 2;
        }
        if (!ZyCore.featureActive(0)) {
            q = false;
            this.n = "no_permit";
            stopSelf();
            return 2;
        }
        this.l = false;
        this.m = 0L;
        g();
        String stringExtra = intent == null ? null : intent.getStringExtra("com.zayon.optimize.overlay.PACKAGE");
        OverlayPanelController dl0Var = this.h;
        if (dl0Var != null) {
            dl0Var.r(true);
            OverlayStopLog.g(this, "relaunch");
        }
        p = true;
        q = false;
        this.n = null;
        OverlayPanelController dl0Var2 = new OverlayPanelController(this, stringExtra, new z21(2, this));
        this.h = dl0Var2;
        fr[] frVarArr = dl0Var2.r0;
        Handler handler = dl0Var2.l;
        dl0Var2.z();
        OverlayTheme ck0Var = dl0Var2.j;
        WindowManager windowManager = dl0Var2.i;
        String str = dl0Var2.b;
        dl0Var2.h0 = new t00(ck0Var, windowManager, str);
        dl0Var2.i0 = new v10(ck0Var, windowManager, str);
        Context context = dl0Var2.a;
        ok okVar = new ok(context);
        dl0Var2.k0 = okVar;
        dl0Var2.l0 = new mk(ck0Var, windowManager, okVar);
        gp3 gp3Var = dl0Var2.k;
        dl0Var2.q0 = new kc0(ck0Var, windowManager, gp3Var.J(), gp3Var.I());
        for (int i6 = 0; i6 < frVarArr.length; i6++) {
            OverlayControlConfig fl0VarB = gp3Var.b(i6);
            frVarArr[i6] = new fr(ck0Var, windowManager, dl0Var2.Z(fl0VarB));
            dl0Var2.J(fl0VarB);
        }
        dl0Var2.w0 = new HeatMonitor(dl0Var2.a, dl0Var2.m, handler, gp3Var.r(), dl0Var2.z0);
        dl0Var2.L();
        EdgeDockGuideView g51Var = new EdgeDockGuideView(ck0Var);
        dl0Var2.u = g51Var;
        g51Var.b();
        dl0Var2.u.setAlpha(0.0f);
        dl0Var2.u.setVisibility(4);
        WindowManager.LayoutParams layoutParamsH = dl0Var2.H(ck0Var.f, ck0Var.g, false);
        dl0Var2.v = layoutParamsH;
        layoutParamsH.alpha = 0.0f;
        dl0Var2.a(dl0Var2.u, layoutParamsH);
        if (Build.VERSION.SDK_INT == 28) {
            dl0Var2.u.post(new dk0(dl0Var2, i5));
        }
        ec ecVar = new ec(ck0Var);
        dl0Var2.w = ecVar;
        ecVar.setVisibility(4);
        dl0Var2.x = dl0Var2.H(1, 1, false);
        dl0Var2.g();
        dl0Var2.d(dl0Var2.d0());
        dl0Var2.a(dl0Var2.w, dl0Var2.x);
        dl0Var2.w.setOnTouchListener(new MergedTouchListener(i3, dl0Var2));
        if (str == null) {
            dl0Var2.I();
        } else {
            handler.post(new al0(dl0Var2, System.currentTimeMillis() + 3000, i4));
        }
        dl0Var2.m.execute(new dk0(dl0Var2, 12));
        handler.postDelayed(dl0Var2.N, 25000L);
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        if (displayManager != null) {
            displayManager.registerDisplayListener(dl0Var2.O, handler);
        }
        synchronized (OverlayStopLog.class) {
            SharedPreferences.Editor editorPutLong = getApplicationContext().getSharedPreferences("zayon_stop_log", 0).edit().putLong("live_at", System.currentTimeMillis());
            String strA = PrivilegeManager.e(this).a();
            editorPutLong.putString("path", strA == null ? "none" : strA.toLowerCase(Locale.ROOT)).remove("hidden").commit();
        }
        return 2;
    }

    @Override // android.app.Service
    public final void onTaskRemoved(Intent intent) {
        this.n = "task_removed";
        stopSelf();
        super.onTaskRemoved(intent);
    }
}
