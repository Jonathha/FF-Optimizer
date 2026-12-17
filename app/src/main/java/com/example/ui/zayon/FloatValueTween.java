package com.example.ui.zayon;

import android.animation.ValueAnimator;
import android.view.animation.Interpolator;

/*
 * Copiado de APP-Guarly defpackage/FloatValueTween.java (origem xk).
 */
public final class FloatValueTween {
    public final FloatTweenCallback a;
    public float b;
    public float c;
    public float d;
    public float e = 1.0f;
    public ValueAnimator f;

    public FloatValueTween(float f, FloatTweenCallback z5Var) {
        this.a = z5Var;
        this.d = f;
        this.c = f;
        this.b = f;
    }

    public final void a() {
        ValueAnimator valueAnimator = this.f;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.f.cancel();
            this.f = null;
        }
    }

    public final void b(float f) {
        a();
        this.d = f;
        this.c = f;
        this.b = f;
        this.e = 1.0f;
        this.a.h(f);
    }

    public final void c(float f, long j, Interpolator interpolator) {
        ValueAnimator valueAnimator = this.f;
        boolean z = valueAnimator != null && valueAnimator.isRunning();
        if (f == this.c && (z || this.b == f)) {
            return;
        }
        float f2 = this.b;
        float fE = 1.0f;
        if (z && f == this.d) {
            float animatedFraction = this.f.getAnimatedFraction();
            float f3 = this.e;
            fE = td1.e(Math.abs(((animatedFraction * f3) + 1.0f) - f3));
            f2 = this.c;
            j = Math.round(j * fE);
        }
        a();
        this.d = f2;
        this.e = fE;
        this.c = f;
        if (j <= 0) {
            this.b = f;
            this.a.h(f);
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.b, f);
        this.f = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(j);
        this.f.setInterpolator(interpolator);
        this.f.addUpdateListener(new x5(6, this));
        this.f.start();
    }
}
