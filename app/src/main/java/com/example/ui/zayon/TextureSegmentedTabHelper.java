package com.example.ui.zayon;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.function.IntConsumer;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/p31.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/p31.smali
 */
public final class TextureSegmentedTabHelper {
    public final View a;
    public final TextView[] b;
    public final ImageView[] c;
    public final float d;
    public final ValueAnimator[] e;
    public final int[] f;
    public ValueAnimator g;
    public ValueAnimator h;
    public float i;
    public int j = -1;
    public final /* synthetic */ TextureSheet k;

    public TextureSegmentedTabHelper(TextureSheet q31Var, View view, final View view2, View[] viewArr, final TextView[] textViewArr, ImageView[] imageViewArr, float f, IntConsumer intConsumer) {
        this.k = q31Var;
        this.a = view2;
        this.b = textViewArr;
        this.c = imageViewArr;
        this.d = f * q31Var.e;
        this.e = new ValueAnimator[textViewArr.length];
        this.f = new int[textViewArr.length];
        for (int i = 0; i < viewArr.length; i++) {
            final int idx = i;
            viewArr[i].setOnClickListener(v -> intConsumer.accept(idx));
        }
        view.addOnLayoutChangeListener((view3, i2, i3, i4, i5, i6, i7, i8, i9) -> {
            int length = textViewArr.length;
            float f2 = i4 - i2;
            float f3 = this.d;
            int iRound = Math.round((f2 - ((length - 1) * f3)) / length);
            this.i = iRound + f3;
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            if (layoutParams.width != iRound) {
                layoutParams.width = iRound;
                view2.setLayoutParams(layoutParams);
            }
            if (this.j >= 0) {
                ValueAnimator valueAnimator = this.g;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    view2.setTranslationX(this.j * this.i);
                }
            }
        });
    }

    public final void a(int i, boolean z) {
        int i2 = 0;
        while (true) {
            TextView[] textViewArr = this.b;
            if (i2 >= textViewArr.length) {
                break;
            }
            TextureSheet q31Var = this.k;
            int i4 = i2 == i ? q31Var.M : q31Var.N;
            int[] iArr = this.f;
            ValueAnimator[] valueAnimatorArr = this.e;
            if (!z) {
                hd.d(valueAnimatorArr[i2]);
                textViewArr[i2].setTextColor(i4);
                ImageView[] imageViewArr = this.c;
                if (imageViewArr != null) {
                    imageViewArr[i2].setColorFilter(i4);
                }
            } else if (i4 != iArr[i2]) {
                hd.d(valueAnimatorArr[i2]);
                final int idx = i2;
                valueAnimatorArr[i2] = hd.g(textViewArr[i2].getCurrentTextColor(), i4, 250L, AnimInterpolators.h, color -> {
                    textViewArr[idx].setTextColor(color);
                    ImageView[] imageViewArr = this.c;
                    if (imageViewArr != null) {
                        imageViewArr[idx].setColorFilter(color);
                    }
                });
            }
            iArr[i2] = i4;
            i2++;
        }
        View view = this.a;
        if (!z) {
            hd.d(this.g);
            view.setTranslationX(i * this.i);
            this.j = i;
        } else {
            if (i == this.j) {
                return;
            }
            this.j = i;
            hd.d(this.g);
            this.g = hd.t(view.getTranslationX(), i * this.i, 420L, 0L, TextureSheet.d1, new ViewPropertyTweenCallback(view, 4));
        }
    }
}
