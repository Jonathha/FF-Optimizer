package com.example.ui.zayon;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.provider.Settings;
import com.example.R;
import io.github.muntashirakon.adb.AdbStream;
import java.util.concurrent.atomic.AtomicBoolean;

public final class AdbConnectionKeeper {
    public final Context a;
    public final PrivilegeManager b;
    public volatile boolean d;
    public volatile boolean g;
    public volatile boolean h;
    public volatile long j;
    public int l;
    public final Handler c = new Handler(Looper.getMainLooper());
    public volatile int e = 1;
    public final Object f = new Object();
    public final AtomicBoolean i = new AtomicBoolean();
    public final Object k = new Object();

    public AdbConnectionKeeper(PrivilegeManager v1Var, Context context) {
        this.a = context;
        this.b = v1Var;
        this.g = context.getSharedPreferences("zayon_adb", 0).getBoolean("ever", false);
    }

    public static boolean l(Context context) {
        if (Build.VERSION.SDK_INT < 30) {
            return false;
        }
        try {
            return Settings.Global.getInt(context.getContentResolver(), "adb_wifi_enabled", 0) == 1;
        } catch (Throwable unused) {
            return false;
        }
    }

    public final boolean a() {
        int i;
        boolean z;
        synchronized (this.k) {
            i = this.l;
        }
        boolean zI = i();
        synchronized (this.k) {
            if (i != this.l || zI == this.h) {
                z = false;
            } else {
                this.h = zI;
                z = true;
            }
        }
        if (z) {
            this.c.post(new n1(this.b, 3));
        }
        return zI;
    }

    public final boolean b(ZayonAdbConnectionManager adbManager) {
        try {
            adbManager.disconnectIfStale();
            adbManager.setHostAddress("127.0.0.1");
            if (!adbManager.connect(5555)) {
                return false;
            }
            this.e = 2;
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public final void c(int i, AdbConnectCallback e5Var) {
        if (this.d) {
            return;
        }
        this.d = true;
        new Thread(new c5(this, i, e5Var, 0), "zayon-adb-tcpip").start();
    }

    public final boolean d() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            return a();
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.j >= 1000 && this.i.compareAndSet(false, true)) {
            this.j = jElapsedRealtime;
            new Thread(new y4(1, this), "zayon-adb-check").start();
        }
        return this.h;
    }

    public final void e(boolean z, String str, AdbConnectCallback e5Var) {
        j(i());
        this.c.post(new d5(this, e5Var, z, str));
    }

    public final boolean f(boolean z) {
        Handler handler;
        n1 n1Var;
        if (!this.g && (!z || !l(this.a))) {
            return false;
        }
        synchronized (this.f) {
            if (d()) {
                return true;
            }
            if (this.d) {
                return false;
            }
            this.d = true;
            int i = 3;
            try {
                ZayonAdbConnectionManager adbManager = ZayonAdbConnectionManager.getInstance(this.a);
                adbManager.disconnectIfStale();
                if ((!this.g || !b(adbManager)) && l(this.a) && adbManager.autoConnect(this.a, 15000L)) {
                    this.e = 3;
                    g(adbManager);
                }
                j(i());
                this.d = false;
                handler = this.c;
                n1Var = new n1(this.b, i);
            } catch (Throwable unused) {
                j(i());
                this.d = false;
                handler = this.c;
                n1Var = new n1(this.b, i);
            }
            handler.post(n1Var);
            return this.h;
        }
    }

    public final void g(ZayonAdbConnectionManager adbManager) {
        String strN;
        if (this.b.k() == 4 || this.b.o() == 4) {
            return;
        }
        try {
            AdbStream adbStreamOpenStream = adbManager.openStream("tcpip:5555");
            try {
                strN = ws2.n(adbStreamOpenStream.openInputStream());
                adbStreamOpenStream.close();
            } catch (Throwable th) {
                if (adbStreamOpenStream != null) {
                    try {
                        adbStreamOpenStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Exception unused) {
            strN = "";
        }
        String lowerCase = strN.toLowerCase();
        if (lowerCase.contains("fail") || lowerCase.contains("error")) {
            return;
        }
        try {
            adbManager.disconnect();
        } catch (Throwable unused2) {
        }
        this.e = 1;
        for (int i = 0; i < 8; i++) {
            try {
                Thread.sleep(700L);
                if (b(adbManager)) {
                    return;
                }
            } catch (InterruptedException unused3) {
            }
        }
        try {
            if (adbManager.autoConnect(this.a, 15000L)) {
                this.e = 3;
            }
        } catch (Throwable unused4) {
        }
    }

    public final void h(ZayonAdbConnectionManager adbManager, int i) {
        adbManager.disconnectIfStale();
        if (!adbManager.isConnectionEstablished() || this.e == i) {
            return;
        }
        try {
            adbManager.disconnect();
        } catch (Throwable unused) {
        }
        this.e = 1;
    }

    public final boolean i() {
        ZayonAdbConnectionManager adbManager;
        try {
            synchronized (ZayonAdbConnectionManager.class) {
                adbManager = ZayonAdbConnectionManager.instance;
            }
            if (adbManager != null) {
                if (adbManager.isConnectionEstablished()) {
                    if (!this.g) {
                        this.g = true;
                        this.a.getSharedPreferences("zayon_adb", 0).edit().putBoolean("ever", true).apply();
                    }
                    return true;
                }
                if (!this.d && adbManager.getAdbConnection() != null) {
                    this.e = 1;
                    new Thread(new y4(2, adbManager), "zayon-adb-stale").start();
                    return false;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public final void j(boolean z) {
        synchronized (this.k) {
            this.l++;
            this.h = z;
        }
    }

    public final String k(Throwable th) {
        String message = th.getMessage();
        if (message == null || message.isEmpty()) {
            message = th.getClass().getSimpleName();
        }
        return ee2.n(this.a).getString(com.example.R.string.pr_fail_prefix, message);
    }
}
