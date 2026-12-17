package com.example.ui.zayon;

import android.graphics.Canvas;
import android.view.View;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/lk.smali */
public final class lk extends View {
    public final /* synthetic */ mk h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lk(mk mkVar) {
        super(mkVar.a.a);
        this.h = mkVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        mk mkVar = this.h;
        qk qkVar = mkVar.d;
        ok okVar = mkVar.c;
        qkVar.b(canvas, okVar.c, mkVar.i, mkVar.j, Math.round((okVar.e * 40.0f) / 10.0f) * mkVar.a.e, okVar.b(), okVar.g, okVar.h);
    }
}
