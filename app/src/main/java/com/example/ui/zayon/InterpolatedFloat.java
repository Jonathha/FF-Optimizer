package com.example.ui.zayon;

import android.view.animation.Interpolator;

/*
 * Reconstructed from:
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/xf0.smali
 *
 * Frame-driven interpolated float tween helper used by OverlayResolutionView.
 * Semantically renamed from xf0 -> InterpolatedFloat.
 */
public final class InterpolatedFloat {
    public final /* synthetic */ int a;
    public final int b;
    public final Interpolator c;
    public float d;
    public float e;
    public long f;

    public InterpolatedFloat(int durationMs, Interpolator interpolator) {
        this.a = 0;
        this.f = -1L;
        this.b = durationMs;
        this.c = interpolator;
        this.e = 1.0f;
        this.d = 1.0f;
    }

    public InterpolatedFloat(int durationMs, Interpolator interpolator, float initialValue) {
        this.a = 1;
        this.f = -1L;
        this.b = durationMs;
        this.c = interpolator;
        this.e = initialValue;
        this.d = initialValue;
    }

    public final float a(long nowMs) {
        long start = this.f;
        if (start < 0) {
            return this.e;
        }
        float progress = td1.e((nowMs - start) / ((float) this.b));
        if (progress >= 1.0f) {
            this.f = -1L;
            return this.e;
        }
        float from = this.d;
        return (this.c.getInterpolation(progress) * (this.e - from)) + from;
    }

    public final boolean b() {
        return this.f >= 0;
    }

    public final void c(float target, long nowMs) {
        if (target == this.e && this.f < 0) {
            return;
        }
        this.d = a(nowMs);
        this.e = target;
        this.f = nowMs;
    }
}
