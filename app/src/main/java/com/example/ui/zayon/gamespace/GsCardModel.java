package com.example.ui.zayon.gamespace;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.view.animation.PathInterpolator;
import com.example.ui.zayon.AnimInterpolators;
import com.example.ui.zayon.FloatTweenCallback;
import com.example.ui.zayon.FloatValueTween;

/*
 * Reconstruído de APP-Guarly smali/p30.smali e smali/o30.smali.
 * Estado animado de cada card no carrossel do Game Space.
 */
public final class GsCardModel {
    public final GameEntry a;
    public Bitmap b;
    public GsCardView c;
    public final FloatValueTween d;
    public final FloatValueTween e;
    public final FloatValueTween f;
    public final FloatValueTween g;
    public final FloatValueTween h;
    public final FloatValueTween i;
    public final FloatValueTween j;
    public final FloatValueTween k;
    public float l;
    public String m;
    public String n;
    public ValueAnimator o;

    public GsCardModel(GameEntry gameEntry) {
        FloatTweenCallback cb = f2 -> a();
        this.d = new FloatValueTween(0.0f, cb);
        this.e = new FloatValueTween(0.0f, cb);
        this.f = new FloatValueTween(0.0f, cb);
        this.g = new FloatValueTween(0.0f, cb);
        this.h = new FloatValueTween(0.0f, cb);
        this.i = new FloatValueTween(0.0f, cb);
        this.j = new FloatValueTween(0.0f, cb);
        this.k = new FloatValueTween(0.0f, cb);
        this.a = gameEntry;
    }

    public final void a() {
        GsCardView gsCardView = this.c;
        if (gsCardView != null && gsCardView.D == this) {
            gsCardView.a();
        }
    }

    public final void b() {
        ValueAnimator valueAnimator = this.o;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.o.cancel();
            this.o = null;
        }
        this.l = 0.0f;
        a();
    }

    public final void c(boolean selected, boolean animate) {
        float target = selected ? 1.0f : 0.0f;
        if (!animate) {
            this.d.b(target);
            this.e.b(target);
            this.f.b(target);
            this.g.b(target);
            this.h.b(target);
            this.i.b(target);
            this.j.b(target);
            this.k.b(target);
            return;
        }
        PathInterpolator p2 = AnimInterpolators.b;
        this.d.c(target, 500L, p2);
        PathInterpolator p8 = AnimInterpolators.h;
        this.e.c(target, 350L, p8);
        this.f.c(target, 400L, p8);
        this.g.c(target, 400L, p8);
        this.h.c(target, 700L, AnimInterpolators.a);
        this.i.c(target, 450L, p2);
        this.j.c(target, 200L, p8);
        this.k.c(target, 300L, p8);
    }
}
