package com.example.ui.zayon;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import com.example.R;

public final class er extends View {
    public final Paint i;
    public final int j;
    public final int k;
    public final Paint l;
    public final fr m;

    public er(fr frVar) {
        super(frVar.a.a);
        this.m = frVar;
        OverlayTheme ck0Var = frVar.a;
        this.i = new Paint(1);
        this.l = new Paint(1);
        this.j = HueShiftContextWrapper.a(ck0Var.a, com.example.R.color.zy_accent);
        this.k = HueShiftContextWrapper.a(ck0Var.a, com.example.R.color.zy_ov_hex);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        fr frVar = this.m;
        float f = frVar.a.b;
        canvas.save();
        canvas.scale(f, f);
        float width = (getWidth() / f) / 2.0f;
        OverlayControlConfig fl0Var = frVar.c;
        fr.d(canvas, fl0Var.a, width, width, fl0Var.d, this.j, this.k, this.i, this.l);
        canvas.restore();
    }
}
