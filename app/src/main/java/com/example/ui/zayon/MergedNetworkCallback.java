package com.example.ui.zayon;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Handler;

public final class MergedNetworkCallback extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ MergedNetworkCallback(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                PrivilegeManager v1Var = (PrivilegeManager) obj;
                Handler handler = v1Var.b;
                s1 s1Var = v1Var.l;
                handler.removeCallbacks(s1Var);
                handler.postDelayed(s1Var, 2500L);
                break;
            default:
                super.onAvailable(network);
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        switch (this.a) {
            case 4:
                synchronized (jz1.class) {
                    ((jz1) this.b).i = networkCapabilities;
                }
                return;
            default:
                super.onCapabilitiesChanged(network, networkCapabilities);
                return;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        switch (this.a) {
            case 0:
                PrivilegeManager v1Var = (PrivilegeManager) this.b;
                Handler handler = v1Var.b;
                s1 s1Var = v1Var.l;
                handler.removeCallbacks(s1Var);
                handler.postDelayed(s1Var, 2500L);
                return;
            case 4:
                synchronized (jz1.class) {
                    ((jz1) this.b).i = null;
                }
                return;
            default:
                super.onLost(network);
                return;
        }
    }
}
