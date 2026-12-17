package com.example.ui.zayon;

import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/ul0.smali */
public final class ul0 implements View.OnTouchListener {
    public float h;
    public float i;
    public int j;
    public int k;
    public boolean l;
    public final /* synthetic */ WindowManager.LayoutParams m;
    public final /* synthetic */ float n;
    public final /* synthetic */ FrameLayout o;
    public final /* synthetic */ vl0 p;

    public ul0(vl0 vl0Var, WindowManager.LayoutParams layoutParams, float f, FrameLayout frameLayout) {
        this.m = layoutParams;
        this.n = f;
        this.o = frameLayout;
        this.p = vl0Var;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0061  */
    /* JADX WARN: Code duplicated, block: B:21:0x0065  */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        WindowManager.LayoutParams layoutParams = this.m;
        if (actionMasked == 0) {
            this.h = motionEvent.getRawX();
            this.i = motionEvent.getRawY();
            this.j = layoutParams.x;
            this.k = layoutParams.y;
            this.l = false;
            return !view.isClickable();
        }
        if (actionMasked == 1) {
            if (this.l) {
                view.setPressed(false);
                return true;
            }
        } else if (actionMasked == 2) {
            float rawX = motionEvent.getRawX() - this.h;
            float rawY = motionEvent.getRawY() - this.i;
            if (this.l || Math.hypot(rawX, rawY) >= this.n) {
                this.l = true;
                layoutParams.x = Math.max(0, Math.round(this.j + rawX));
                layoutParams.y = Math.max(0, Math.round(this.k + rawY));
                FrameLayout frameLayout = this.o;
                if (frameLayout.isAttachedToWindow()) {
                    this.p.c.updateViewLayout(frameLayout, layoutParams);
                }
                return true;
            }
        } else if (actionMasked == 3) {
            if (this.l) {
                view.setPressed(false);
                return true;
            }
        }
        return false;
    }
}
