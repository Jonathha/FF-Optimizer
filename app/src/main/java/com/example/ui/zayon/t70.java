package com.example.ui.zayon;

import com.zayon.optimize.core.ZyCore;
import java.util.concurrent.Callable;
import com.example.ui.zayon.PrivilegeManager;
import com.example.ui.zayon.iu;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/t70.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/t70.smali
 *
 * PARTIAL, on purpose. R8-merged Callable. ZyCore only builds t70(1, PrivilegeManager) (boot_id read through PrivilegeManager.l); case 0 (WebView JsReplyProxy, class u70) is not part of the Home flow and is omitted. Names preserved.
 */
public final /* synthetic */ class t70 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t70(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            default:
                boolean z = ZyCore.a;
                iu iuVarL = ((PrivilegeManager) obj).l("cat /proc/sys/kernel/random/boot_id");
                return iuVarL.a() ? iuVarL.a.trim() : "";
        }
    }
}
