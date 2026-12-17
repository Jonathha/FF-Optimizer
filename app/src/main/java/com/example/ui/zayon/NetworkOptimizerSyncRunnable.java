package com.example.ui.zayon;

/*
 * Recovered from ORIGINAIS/Zayon_v1.0.6(14)_src/smali/sh0.smali (original class name: sh0).
 *
 * Synthetic Runnable that calls d() on the network helper (original PrivateDnsController, now NetworkOptimizer),
 * i.e. NetworkOptimizer.sync(). Fields: h = index (stored, not used in run()), i = target.
 * Consumers: NetworkOptimizer.requestSync() (new NetworkOptimizerSyncRunnable(this, 1)) and OverlayPanelController (new NetworkOptimizerSyncRunnable(networkVar, 0)).
 */
public final /* synthetic */ class NetworkOptimizerSyncRunnable implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ NetworkOptimizer i;

    public /* synthetic */ NetworkOptimizerSyncRunnable(NetworkOptimizer networkOptimizer, int i) {
        this.h = i;
        this.i = networkOptimizer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        this.i.sync();
    }
}
