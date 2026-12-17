package com.example.ui.zayon;

import com.example.R;

import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/s00.smali */
public final class s00 extends View {
    public final Paint h;
    public final int i;
    public final int j;
    public final int k;
    public float l;
    public float m;
    public float n;
    public float o;
    public boolean p;
    public final /* synthetic */ t00 q;

    /* JADX WARN: Illegal instructions before constructor call */
    public s00(t00 t00Var) {
        super(t00Var.a.a);
        this.q = t00Var;
        OverlayTheme ck0Var = t00Var.a;
        this.h = new Paint(1);
        this.i = HueShiftContextWrapper.a(ck0Var.a, com.example.R.color.zy_mon_handle);
        this.j = HueShiftContextWrapper.a(ck0Var.a, com.example.R.color.zy_mon_handle_ink);
        this.k = ViewConfiguration.get(ck0Var.a).getScaledTouchSlop();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f = this.q.a.e;
        float width = getWidth();
        float height = getHeight();
        float f2 = 36.0f * f;
        float f3 = f * 10.0f;
        float f4 = (width - f2) / 2.0f;
        float f5 = (height - f2) / 2.0f;
        int i = this.i;
        Paint paint = this.h;
        paint.setColor(i);
        canvas.drawRoundRect(f4, f5, f4 + f2, f5 + f2, f3, f3, paint);
        paint.setColor(this.j);
        OverlayTheme.i(canvas, "r_open_with", width / 2.0f, height / 2.0f, f * 22.0f, paint);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        t00 t00Var = this.q;
        OverlayTheme ck0Var = t00Var.a;
        a91 a91Var = t00Var.c;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.l = motionEvent.getRawX();
            this.m = motionEvent.getRawY();
            this.n = t00Var.i;
            this.o = t00Var.j;
            this.p = false;
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                float rawX = motionEvent.getRawX() - this.l;
                float rawY = motionEvent.getRawY() - this.m;
                if (!this.p && Math.hypot(rawX, rawY) > this.k) {
                    this.p = true;
                }
                if (this.p) {
                    t00Var.e(this.n + rawX, this.o + rawY);
                    t00Var.h();
                    return true;
                }
            } else if (actionMasked == 3 && this.p) {
                this.p = false;
                float f = t00Var.i;
                float f2 = ck0Var.e;
                ((SharedPreferences) a91Var.i).edit().putFloat("x", f / f2).putFloat("y", t00Var.j / f2).apply();
                return true;
            }
            return true;
        }
        if (this.p) {
            this.p = false;
            float f3 = t00Var.i;
            float f4 = ck0Var.e;
            ((SharedPreferences) a91Var.i).edit().putFloat("x", f3 / f4).putFloat("y", t00Var.j / f4).apply();
            return true;
        }
        fg0 fg0Var = t00Var.d;
        boolean z = !t00Var.m;
        t00Var.m = z;
        ((SharedPreferences) a91Var.i).edit().putBoolean("collapsed", z).apply();
        hd.d(t00Var.n);
        hd.d(t00Var.o);
        wf0 wf0Var = t00Var.f;
        if (t00Var.m) {
            fg0Var.i();
        } else {
            t00Var.e(t00Var.i, t00Var.j);
            t00Var.h();
            t00Var.a();
            fg0Var.h(t00Var.p);
        }
        t00Var.n = hd.t(wf0Var.x, t00Var.m ? 0.0f : 1.0f, 500L, 0L, AnimInterpolators.a, new b4(t00Var, 6, wf0Var));
        t00Var.o = hd.t(wf0Var.getAlpha(), t00Var.m ? 0.0f : 1.0f, 300L, 0L, AnimInterpolators.h, new i1(6, wf0Var));
        return true;
    }
}
