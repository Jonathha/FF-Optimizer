package com.example.ui.zayon;

import io.github.muntashirakon.adb.AbsAdbConnectionManager;
import io.github.muntashirakon.adb.android.AdbMdns;
import java.io.Serializable;
import java.net.InetAddress;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/d0.smali */
public final /* synthetic */ class d0 implements AdbMdns.OnAdbDaemonDiscoveredListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Serializable c;
    public final /* synthetic */ Object d;

    public /* synthetic */ d0(Object obj, Serializable serializable, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = serializable;
        this.d = obj2;
    }

    @Override // io.github.muntashirakon.adb.android.AdbMdns.OnAdbDaemonDiscoveredListener
    public final void onPortChanged(InetAddress inetAddress, int i) {
        switch (this.a) {
            case 0:
                AbsAdbConnectionManager.lambda$autoConnect$0((AtomicReference) this.b, (AtomicInteger) this.c, (CountDownLatch) this.d, inetAddress, i);
                return;
            case 1:
                AbsAdbConnectionManager.lambda$autoConnect$1((AtomicReference) this.b, (AtomicInteger) this.c, (CountDownLatch) this.d, inetAddress, i);
                return;
            case 2:
                AbsAdbConnectionManager.lambda$autoConnect$2((AtomicReference) this.b, (AtomicInteger) this.c, (CountDownLatch) this.d, inetAddress, i);
                return;
            default:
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
                return;
        }
    }
}
