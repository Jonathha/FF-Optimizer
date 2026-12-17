package com.example.ui.zayon;

import android.content.DialogInterface;
import android.view.View;
import android.widget.LinearLayout;
import java.util.Objects;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/g1.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/g1.smali
 *
 * PARTIAL, on purpose. R8-merged 5-case OnShowListener. Rebuilt case:
 *   case 0 (:pswitch_4) -> m1 dialog entrance scale/alpha/scrim animation
 * Cases 1..4 (ef, fc0, uc0, io0, ua1) belong to unrecovered / Group C dialogs
 * and are omitted. Shared helpers stay by reference (hd, m1, i1, j1,
 * AnimInterpolators, ViewPropertyTweenCallback). Name preserved.
 */
public final /* synthetic */ class g1 implements DialogInterface.OnShowListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g1(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        if (this.a == 0) {
            m1 m1Var = (m1) this.b;
            LinearLayout linearLayout = m1Var.e;
            linearLayout.setScaleX(0.92f);
            linearLayout.setScaleY(0.92f);
            linearLayout.setAlpha(0.0f);
            hd.t(0.92f, 1.0f, 280L, 0L, m1.g, new i1(0, m1Var));
            hd.t(0.0f, 1.0f, 200L, 0L, AnimInterpolators.h, new j1(linearLayout, 0));
            View view = m1Var.d;
            Objects.requireNonNull(view);
            hd.t(0.0f, 1.0f, 220L, 0L, AnimInterpolators.h, new ViewPropertyTweenCallback(view, 0));
        }
    }
}
