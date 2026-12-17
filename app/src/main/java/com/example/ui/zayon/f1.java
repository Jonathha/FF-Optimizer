package com.example.ui.zayon;

import android.content.DialogInterface;
import android.view.KeyEvent;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/f1.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/f1.smali
 *
 * PARTIAL, on purpose. R8-merged 7-case OnKeyListener. Rebuilt case:
 *   case 0 (:pswitch_5) -> m1 dialog back-key dismiss (KEYCODE_BACK + ACTION_UP)
 * Cases 1..6 (ef, fc0, uc0, io0, o61, ua1) belong to unrecovered / Group C dialogs
 * and are omitted. Name preserved.
 */
public final /* synthetic */ class f1 implements DialogInterface.OnKeyListener {
    public final /* synthetic */ int h;
    public final /* synthetic */ Object i;

    public /* synthetic */ f1(int i, Object obj) {
        this.h = i;
        this.i = obj;
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (this.h == 0 && i == 4) {
            if (keyEvent.getAction() == 1) {
                ((m1) this.i).b(null);
            }
            return true;
        }
        return false;
    }
}
