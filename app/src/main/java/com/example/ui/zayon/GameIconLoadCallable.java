package com.example.ui.zayon;

import com.example.ui.zayon.gamespace.GameEntry;
import java.util.concurrent.Callable;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/i00.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/i00.smali
 *
 * No decompilation error found. Exact match to Smali. Shared helpers stay by
 * reference (l00, f00, vx2). Name preserved.
 */
public final /* synthetic */ class GameIconLoadCallable implements Callable {
    public final /* synthetic */ GameCatalogCache a;
    public final /* synthetic */ GameEntry b;
    public final /* synthetic */ int c;

    public /* synthetic */ GameIconLoadCallable(GameCatalogCache l00Var, GameEntry f00Var, int i) {
        this.a = l00Var;
        this.b = f00Var;
        this.c = i;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return this.a.a.B(this.b, this.c);
    }
}
