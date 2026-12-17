package com.example.ui.zayon;

import java.util.concurrent.ThreadFactory;

/*
 * Recovered from ORIGINAIS/Zayon_v1.0.6(14)_src/smali/rh0.smali (original class name: rh0).
 *
 * Synthetic ThreadFactory. Field a = index: 0 -> thread "zayon-net-set", otherwise "zayon-res".
 * Consumers: NetworkOptimizer.workerExecutor (new rh0(0)) and et0.d (new rh0(1)).
 * The smali constructor <init>(I)V stores a; the JADX output lost it, restored here.
 */
public final /* synthetic */ class MergedThreadFactory implements ThreadFactory {
    public final /* synthetic */ int a;

    public /* synthetic */ MergedThreadFactory(int i) {
        this.a = i;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.a) {
            case 0:
                return new Thread(runnable, "zayon-net-set");
            default:
                return new Thread(runnable, "zayon-res");
        }
    }
}
