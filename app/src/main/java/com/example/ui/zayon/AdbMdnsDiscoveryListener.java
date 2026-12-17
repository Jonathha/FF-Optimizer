package com.example.ui.zayon;

import io.github.muntashirakon.adb.android.AdbMdns;
import java.io.Serializable;
import java.net.InetAddress;

public final /* synthetic */ class AdbMdnsDiscoveryListener implements AdbMdns.OnAdbDaemonDiscoveredListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Serializable c;
    public final /* synthetic */ Object d;

    public /* synthetic */ AdbMdnsDiscoveryListener(Object obj, Serializable serializable, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = serializable;
        this.d = obj2;
    }

    @Override // io.github.muntashirakon.adb.android.AdbMdns.OnAdbDaemonDiscoveredListener
    public final void onPortChanged(InetAddress inetAddress, int i) {
        Object obj = this.b;
        InetAddress[] inetAddressArr = (InetAddress[]) this.c;
        int[] iArr = (int[]) this.d;
        synchronized (obj) {
            if (i > 0) {
                inetAddressArr[0] = inetAddress;
                iArr[0] = i;
                obj.notifyAll();
            }
        }
    }
}
