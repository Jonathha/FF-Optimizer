package com.example.ui.zayon;

import android.animation.ValueAnimator;
import android.view.animation.Interpolator;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/hd.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/hd.smali
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/y5.smali
 *
 * PARTIAL, on purpose. hd is a large merged utility class (and its static
 * initializer builds unrelated m34 / e22 / mx2 / md3 constants). Only the
 * members used by Home / NavBarView / GameIconView / HeroCardView / GameIslandSheet / GameLaunchSheet
 * are rebuilt, each checked against the Smali with no divergence from the JADX:
 *   d(ValueAnimator)                            cancel when non-null
 *   f(int,float)                                shade/tint single RGB channel
 *   g(int,int,long,Interpolator,IntColorCallback)             0..1 color animator via hd.n
 *   n(float,int,int)                            premultiplied-alpha ARGB blend
 *   o(int,float)                                opaque shade/tint ARGB color
 *   t(float,float,long,long,Interpolator,FloatTweenCallback)    ofFloat, duration, start delay,
 *                                               interpolator, new x5(0, FloatTweenCallback), start
 * Not rebuilt: every other member and the static fields. Names preserved.
 */
public abstract class hd {
    public static void d(ValueAnimator valueAnimator) {
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public static int f(int i, float f) {
        float f2;
        if (f > 0.0f) {
            f2 = ((255 - i) * f) + i;
        } else {
            f2 = i * (f + 1.0f);
        }
        return Math.max(0, Math.min(255, Math.round(f2)));
    }

    public static ValueAnimator g(final int i, final int i2, long j, Interpolator interpolator, final IntColorCallback a6Var) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(j);
        valueAnimatorOfFloat.setInterpolator(interpolator);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: y5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                a6Var.a(hd.n(((Float) valueAnimator.getAnimatedValue()).floatValue(), i, i2));
            }
        });
        valueAnimatorOfFloat.start();
        return valueAnimatorOfFloat;
    }

    public static int n(float f, int i, int i2) {
        float f2 = (i >>> 24) / 255.0f;
        float f3 = (i2 >>> 24) / 255.0f;
        float fW = pj.w(f3, f2, f, f2);
        if (fW <= 0.0f) {
            return 0;
        }
        float f4 = ((i >> 16) & 255) * f2;
        float f5 = ((((((i2 >> 16) & 255) * f3) - f4) * f) + f4) / fW;
        float f6 = ((i >> 8) & 255) * f2;
        float f7 = (i & 255) * f2;
        return (Math.round(fW * 255.0f) << 24) | (Math.max(0, Math.min(255, Math.round(f5))) << 16) | (Math.max(0, Math.min(255, Math.round(((((((i2 >> 8) & 255) * f3) - f6) * f) + f6) / fW))) << 8) | Math.max(0, Math.min(255, Math.round((((((i2 & 255) * f3) - f7) * f) + f7) / fW)));
    }

    public static int o(int i, float f) {
        return f(i & 255, f) | (-16777216) | (f((i >> 16) & 255, f) << 16) | (f((i >> 8) & 255, f) << 8);
    }

    public static ValueAnimator t(float f, float f2, long j, long j2, Interpolator interpolator, FloatTweenCallback z5Var) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.setDuration(j);
        valueAnimatorOfFloat.setStartDelay(j2);
        valueAnimatorOfFloat.setInterpolator(interpolator);
        valueAnimatorOfFloat.addUpdateListener(new x5(0, z5Var));
        valueAnimatorOfFloat.start();
        return valueAnimatorOfFloat;
    }
}
