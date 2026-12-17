package com.example.ui.zayon;

import io.github.muntashirakon.adb.AdbStream;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/ku0.smali */
/* PARTIAL, on purpose: R8 merged Zayon holder/cc1 AdbStream wrapper (h, ku0(), ku0(Object), alive, close) with GMS/RecyclerView/AdMob/Coroutines/AndroidX helpers whose dependencies are absent. Only Zayon and repo-referenced members are recovered. */
public class ku0 implements ShellProcessHandle {
    public Object h;

    public ku0() {
    }

    public /* synthetic */ ku0(Object obj) {
        this.h = obj;
    }

    @Override // defpackage.ShellProcessHandle
    public boolean alive() {
        return !((AdbStream) this.h).isClosed();
    }

    @Override // defpackage.ShellProcessHandle
    public void close() {
        try {
            ((AdbStream) this.h).close();
        } catch (Exception unused) {
        }
    }
}
