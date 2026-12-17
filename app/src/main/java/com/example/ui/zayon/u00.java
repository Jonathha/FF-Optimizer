package com.example.ui.zayon;

import android.animation.ValueAnimator;
import android.media.MediaPlayer;
import android.view.View;
import com.example.ui.zayon.gamespace.GameSpaceActivity;
import java.util.function.Consumer;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/u00.smali */
public final /* synthetic */ class u00 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ u00(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                GameSpaceActivity gameSpaceActivity = (GameSpaceActivity) obj2;
                MediaPlayer mediaPlayer = (MediaPlayer) obj;
                boolean z = GameSpaceActivity.V0;
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gameSpaceActivity.L.setAlpha(fFloatValue);
                if (mediaPlayer != null && mediaPlayer == gameSpaceActivity.f0) {
                    try {
                        mediaPlayer.setVolume(fFloatValue, fFloatValue);
                    } catch (IllegalStateException unused) {
                        return;
                    }
                    break;
                }
                break;
            case 1:
                Float f = (Float) valueAnimator.getAnimatedValue();
                f.getClass();
                ((Consumer) obj).accept(f);
                ((SteppedSliderView) obj2).invalidate();
                break;
            case 2:
                Float f2 = (Float) valueAnimator.getAnimatedValue();
                f2.getClass();
                ((Consumer) obj).accept(f2);
                ((TextureLevelSliderView) obj2).invalidate();
                break;
        }
    }
}
