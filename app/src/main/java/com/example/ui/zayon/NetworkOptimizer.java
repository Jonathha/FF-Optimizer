package com.example.ui.zayon;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.zayon.optimize.core.ZyCore;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/*
 * Recovered from ORIGINAIS/Zayon_v1.0.6(14)_src/smali/uh0.smali (original class name: uh0).
 *
 * Network helper of the floating panel (OverlayPanelController field "q", now network).
 * Evidence for the role, all from the smali:
 *   - SharedPreferences file "zayon_network" with the keys "scan" (boolean), "dns" (int 0..2),
 *     "dns_applied", "prev_mode" and "prev_spec";
 *   - static host table { null, "one.one.one.one", "dns.google" } indexed by the "dns" mode;
 *   - applyPrivateDns() sends ZyCore.ovCmd(8, ...) and then waits up to 8 s (0x1f40) until the active
 *     network reports Private DNS active with that host (LinkProperties.isPrivateDnsActive /
 *     getPrivateDnsServerName); on failure it restores the previous DNS and resets "dns" to 0;
 *   - restorePrivateDns() sends ZyCore.ovCmd(20, 8, ...) + ovCmd(20, 9, ...) with the saved
 *     "prev_mode" / "prev_spec" and clears the saved keys.
 *
 * Original members: a = appContext, b = prefs, c = dnsFailureCallback (th0), d = mainHandler,
 * e = workerExecutor, f = active, g = destroyed, h = appliedDnsHost, static i = DNS_HOSTS,
 * a(int) = applyPrivateDns, b() = restorePrivateDns, c() = requestSync, d() = sync.
 */
public final class NetworkOptimizer {
    public static final String[] DNS_HOSTS = {null, "one.one.one.one", "dns.google"};
    public final Context appContext;
    public final SharedPreferences prefs;
    public final DnsFailureCallback dnsFailureCallback;
    public final Handler mainHandler = new Handler(Looper.getMainLooper());
    public final ExecutorService workerExecutor = Executors.newSingleThreadExecutor(new MergedThreadFactory(0));
    /** Set by OverlayPanelController / lk0 together with the panel on/off state (smali field f, volatile). */
    public volatile boolean active;
    /** Set by OverlayPanelController / OverlayService on shutdown (smali field g, volatile). */
    public volatile boolean destroyed;
    /** Host of the Private DNS currently confirmed on the active network (smali field h). */
    public String appliedDnsHost;

    public NetworkOptimizer(Context context, DnsFailureCallback th0Var) {
        Context applicationContext = context.getApplicationContext();
        this.appContext = applicationContext;
        this.prefs = applicationContext.getSharedPreferences("zayon_network", 0);
        this.dnsFailureCallback = th0Var;
    }

    /** Original method a(int). */
    public final void applyPrivateDns(int mode) {
        ConnectivityManager connectivityManager;
        PrivilegeManager v1Instance = PrivilegeManager.e(this.appContext);
        if (v1Instance.n() == null || mode < 1) {
            return;
        }
        String[] dnsHosts = DNS_HOSTS;
        if (mode >= 3) {
            return;
        }
        String dnsHost = dnsHosts[mode];
        if (dnsHost.equals(this.appliedDnsHost)) {
            return;
        }
        String dnsCommand = ZyCore.ovCmd(8, mode, 0, !this.prefs.contains("prev_mode") ? 1 : 0, null, null);
        if (dnsCommand.isEmpty()) {
            return;
        }
        if (!this.prefs.getBoolean("dns_applied", false)) {
            this.prefs.edit().putBoolean("dns_applied", true).commit();
        }
        if (v1Instance.l(dnsCommand).b == -1) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 28 && (connectivityManager = (ConnectivityManager) this.appContext.getSystemService("connectivity")) != null) {
            long deadline = SystemClock.uptimeMillis() + 8000;
            while (SystemClock.uptimeMillis() < deadline && !this.destroyed) {
                try {
                    Network activeNetwork = connectivityManager.getActiveNetwork();
                    if (activeNetwork != null) {
                        LinkProperties linkProperties = connectivityManager.getLinkProperties(activeNetwork);
                        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
                        if (linkProperties != null && linkProperties.isPrivateDnsActive() && dnsHost.equals(linkProperties.getPrivateDnsServerName()) && networkCapabilities != null && networkCapabilities.hasCapability(16)) {
                            this.appliedDnsHost = dnsHost;
                            return;
                        }
                    } else {
                        continue;
                    }
                } catch (RuntimeException unused) {
                }
                SystemClock.sleep(500L);
            }
        }
        restorePrivateDns();
        if (this.destroyed) {
            return;
        }
        this.prefs.edit().putInt("dns", 0).commit();
        this.mainHandler.post(new y4(20, this.dnsFailureCallback));
    }

    /** Original method b(). */
    public final void restorePrivateDns() {
        this.appliedDnsHost = null;
        SharedPreferences sharedPreferences = this.prefs;
        if (sharedPreferences.getBoolean("dns_applied", false)) {
            PrivilegeManager v1Instance = PrivilegeManager.e(this.appContext);
            if (v1Instance.n() == null) {
                return;
            }
            if (v1Instance.l(ZyCore.ovCmd(20, 8, 0, 0, sharedPreferences.getString("prev_mode", null), null) + ZyCore.ovCmd(20, 9, 0, 0, sharedPreferences.getString("prev_spec", null), null)).b == -1) {
                return;
            }
            sharedPreferences.edit().remove("dns_applied").remove("prev_mode").remove("prev_spec").commit();
        }
    }

    /** Original method c(): queues NetworkOptimizerSyncRunnable(this, 1) on the worker executor. */
    public final void requestSync() {
        if (this.destroyed) {
            return;
        }
        try {
            this.workerExecutor.execute(new NetworkOptimizerSyncRunnable(this, 1));
        } catch (RuntimeException unused) {
        }
    }

    /** Original method d() (declared synchronized). */
    public final synchronized void sync() {
        try {
            boolean isActive = this.active && !this.destroyed;
            if (isActive && this.prefs.getBoolean("scan", false)) {
                uv0.a(this.appContext, "net");
            } else {
                uv0.q(this.appContext, "net");
            }
            int dnsMode = this.prefs.getInt("dns", 0);
            if (!isActive || dnsMode == 0) {
                restorePrivateDns();
            } else {
                applyPrivateDns(dnsMode);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
