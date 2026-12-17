package com.example.ui.zayon;

import android.content.Context;
import com.example.R;

public final /* synthetic */ class AdbReconnectRunnable implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ AdbConnectionKeeper i;
    public final /* synthetic */ AdbConnectCallback j;

    public /* synthetic */ AdbReconnectRunnable(AdbConnectionKeeper f5Var, AdbConnectCallback callback, int i) {
        this.h = i;
        this.i = f5Var;
        this.j = callback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strK;
        boolean zAutoConnect = false;
        switch (this.h) {
            case 0:
                AdbConnectionKeeper f5Var = this.i;
                AdbConnectCallback callback = this.j;
                f5Var.getClass();
                try {
                    ZayonAdbConnectionManager adbManager = ZayonAdbConnectionManager.getInstance(f5Var.a);
                    f5Var.h(adbManager, 3);
                    zAutoConnect = adbManager.autoConnect(f5Var.a, 30000L);
                    if (zAutoConnect) {
                        f5Var.e = 3;
                        f5Var.g(adbManager);
                    }
                    Context context = f5Var.a;
                    strK = zAutoConnect ? ee2.n(context).getString(com.example.R.string.pr_adb_connected) : ee2.n(context).getString(com.example.R.string.pr_adb_no_conn);
                } catch (Throwable th) {
                    strK = f5Var.k(th);
                }
                f5Var.e(zAutoConnect, strK, callback);
                return;
            case 1:
                AdbConnectionKeeper f5Var2 = this.i;
                AdbConnectCallback callback2 = this.j;
                if (!f5Var2.a()) {
                    f5Var2.c.post(new AdbReconnectRunnable(f5Var2, callback2, 2));
                }
                return;
            default:
                AdbConnectionKeeper f5Var3 = this.i;
                AdbConnectCallback callback3 = this.j;
                if (!f5Var3.d && !f5Var3.h) {
                    if (!f5Var3.d) {
                        f5Var3.d = true;
                        new Thread(new AdbReconnectRunnable(f5Var3, callback3, 0), "zayon-adb-reconnect").start();
                    }
                    f5Var3.b.h();
                }
                return;
        }
    }
}
