package com.example.ui.zayon;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import rikka.shizuku.Shizuku;
import rikka.shizuku.ShizukuProvider;

public final class PrivilegeManager {
    public static PrivilegeManager m;
    public final Context a;
    public final AdbShellBackend f;
    public final AdbConnectionKeeper g;
    public final UsbOtgManager h;
    public boolean j;
    public volatile long k;
    public final s1 l;
    public final Handler b = new Handler(Looper.getMainLooper());
    public final CopyOnWriteArrayList c = new CopyOnWriteArrayList();
    public final RootShellBackend d = new RootShellBackend();
    public final ShizukuShellBackend e = new ShizukuShellBackend();
    public int i = 1;

    public PrivilegeManager(Context context) {
        int i = 0;
        this.l = new s1(i, this);
        this.a = context;
        this.f = new AdbShellBackend(context);
        AdbConnectionKeeper f5Var = new AdbConnectionKeeper(this, context);
        this.g = f5Var;
        this.h = new UsbOtgManager(context);
        new Thread(new r1(f5Var, true, 1), "zayon-adb-heal").start();
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager != null) {
            try {
                connectivityManager.registerDefaultNetworkCallback(new MergedNetworkCallback(i, this));
            } catch (RuntimeException unused) {
            }
        }
        if (context.getSharedPreferences("zayon_access", 0).getBoolean("root_ok", false) && RootShellBackend.g()) {
            j();
        }
        Shizuku.addBinderReceivedListenerSticky(new Shizuku.OnBinderReceivedListener() { // from class: o1
            @Override // rikka.shizuku.Shizuku.OnBinderReceivedListener
            public final void onBinderReceived() {
                PrivilegeManager.this.h();
            }
        });
        Shizuku.addBinderDeadListener(new Shizuku.OnBinderDeadListener() { // from class: p1
            @Override // rikka.shizuku.Shizuku.OnBinderDeadListener
            public final void onBinderDead() {
                PrivilegeManager.this.h();
            }
        });
        Shizuku.addRequestPermissionResultListener(new Shizuku.OnRequestPermissionResultListener() { // from class: q1
            @Override // rikka.shizuku.Shizuku.OnRequestPermissionResultListener
            public final void onRequestPermissionResult(int i2, int i3) {
                PrivilegeManager.this.h();
            }
        });
    }

    public static synchronized PrivilegeManager e(Context context) {
        PrivilegeManager v1Var;
        v1Var = m;
        if (v1Var == null) {
            v1Var = new PrivilegeManager(context.getApplicationContext());
            m = v1Var;
        }
        return v1Var;
    }

    public final String a() {
        ShellBackend dc1VarN = n();
        if (dc1VarN == null) {
            return null;
        }
        if (dc1VarN == this.d) {
            return "Root";
        }
        return dc1VarN == this.e ? "Shizuku" : "ADB";
    }

    public final void b(PrivilegeStateListener u1Var) {
        this.c.add(u1Var);
    }

    public final ArrayList c() {
        ArrayList arrayList = new ArrayList(3);
        if (this.i == 4) {
            arrayList.add(this.d);
        }
        if (o() == 4) {
            arrayList.add(this.e);
        }
        if (this.g.d()) {
            arrayList.add(this.f);
        }
        return arrayList;
    }

    public final boolean d() {
        return this.i == 4 || o() == 4 || this.g.d();
    }

    public final boolean f() {
        if (g()) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                this.b.post(this.l);
                return false;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime - this.k >= 8000) {
                this.k = jElapsedRealtime;
                return this.g.f(false);
            }
        }
        return false;
    }

    public final boolean g() {
        return (this.i == 4 || o() == 4) ? false : true;
    }

    public final void h() {
        bm3.d(this.a, a());
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ((PrivilegeStateListener) it.next()).a();
        }
    }

    public final void i(PrivilegeStateListener u1Var) {
        this.c.remove(u1Var);
    }

    public final void j() {
        if (this.j || k() == 2) {
            return;
        }
        this.j = true;
        new Thread(new n1(this, 2), "zayon-root-check").start();
    }

    public final int k() {
        int i = this.i;
        if (i == 1) {
            i = RootShellBackend.g() ? 3 : 2;
            this.i = i;
        }
        return i;
    }

    public final iu l(String str) {
        iu iuVar = new iu(-1, "");
        ArrayList arrayListC = c();
        int size = arrayListC.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListC.get(i);
            i++;
            iuVar = ((ShellBackend) obj).b(str);
            if (iuVar.b != -1) {
                return iuVar;
            }
        }
        return f() ? this.f.b(str) : iuVar;
    }

    public final byte[] m(String str) {
        ArrayList arrayListC = c();
        int size = arrayListC.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListC.get(i);
            i++;
            try {
                byte[] bArrC = ((ShellBackend) obj).c(str);
                if (bArrC.length > 0) {
                    return bArrC;
                }
            } catch (Throwable unused) {
            }
        }
        if (!f()) {
            return null;
        }
        try {
            return this.f.c(str);
        } catch (Throwable unused2) {
            return null;
        }
    }

    public final ShellBackend n() {
        if (this.i == 4) {
            return this.d;
        }
        if (o() == 4) {
            return this.e;
        }
        if (this.g.d()) {
            return this.f;
        }
        return null;
    }

    public final int o() {
        try {
            if (Shizuku.pingBinder()) {
                return (!Shizuku.isPreV11() && Shizuku.checkSelfPermission() == 0) ? 4 : 3;
            }
            try {
                this.a.getPackageManager().getPackageInfo(ShizukuProvider.MANAGER_APPLICATION_ID, 0);
                return 2;
            } catch (PackageManager.NameNotFoundException unused) {
                return 1;
            }
        } catch (RuntimeException unused2) {
            return 2;
        }
    }

    public final ShellProcessHandle p(String str, ShellLineCallback bc1Var, Runnable runnable) {
        ArrayList arrayListC = c();
        int size = arrayListC.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListC.get(i);
            i++;
            try {
                return ((ShellBackend) obj).d(str, bc1Var, runnable);
            } catch (Throwable unused) {
            }
        }
        if (!this.f()) {
            return null;
        }
        try {
            return this.f.d(str, bc1Var, runnable);
        } catch (Throwable unused2) {
            return null;
        }
    }
}
