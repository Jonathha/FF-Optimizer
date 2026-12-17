package com.example.ui.zayon;

import android.view.MotionEvent;
import android.view.View;
import com.example.ui.zayon.gamespace.GameSpaceActivity;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/k1.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/k1.smali
 *
 * Correction against Smali:
 * - Restored explicit synthetic constructor k1(int) omitted by JADX.
 * Shared helpers stay by reference (GameSpaceActivity, ProfileFragment, tr). Name preserved.
 */
public final /* synthetic */ class k1 implements View.OnTouchListener {
    public final /* synthetic */ int h;

    public /* synthetic */ k1(int i) {
        this.h = i;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.h) {
            case 0:
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    view.animate().scaleX(0.97f).scaleY(0.97f).setDuration(80L).start();
                } else if (actionMasked == 1 || actionMasked == 3) {
                    view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(80L).start();
                }
                break;
            case 1:
                int actionMasked2 = motionEvent.getActionMasked();
                if (actionMasked2 == 0) {
                    view.animate().scaleX(0.97f).scaleY(0.97f).setDuration(90L).start();
                } else if (actionMasked2 == 1 || actionMasked2 == 3) {
                    view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(120L).start();
                }
                break;
            case 2:
                boolean z = GameSpaceActivity.V0;
                int actionMasked3 = motionEvent.getActionMasked();
                if (actionMasked3 == 0) {
                    view.animate().scaleX(0.97f).scaleY(0.97f).setDuration(180L).setInterpolator(AnimInterpolators.a).start();
                } else if (actionMasked3 == 1 || actionMasked3 == 3) {
                    view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(180L).setInterpolator(AnimInterpolators.a).start();
                }
                break;
            case 3:
                boolean z2 = GameSpaceActivity.V0;
                int actionMasked4 = motionEvent.getActionMasked();
                if (actionMasked4 == 0) {
                    view.animate().scaleX(0.97f).scaleY(0.97f).setDuration(180L).setInterpolator(AnimInterpolators.a).start();
                } else if (actionMasked4 == 1 || actionMasked4 == 3) {
                    view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(180L).setInterpolator(AnimInterpolators.a).start();
                }
                break;
            case 4:
                int actionMasked5 = motionEvent.getActionMasked();
                if (actionMasked5 == 0) {
                    view.animate().scaleX(0.97f).scaleY(0.97f).setDuration(80L).start();
                } else if (actionMasked5 == 1 || actionMasked5 == 3) {
                    view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(80L).start();
                }
                break;
            case 5:
                int actionMasked6 = motionEvent.getActionMasked();
                if (actionMasked6 == 0) {
                    view.animate().scaleX(0.97f).scaleY(0.97f).setDuration(80L).start();
                } else if (actionMasked6 == 1 || actionMasked6 == 3) {
                    view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(80L).start();
                }
                break;
            case 6:
                int actionMasked7 = motionEvent.getActionMasked();
                if (actionMasked7 == 0) {
                    view.animate().scaleX(0.96f).scaleY(0.96f).setDuration(150L).setInterpolator(AnimInterpolators.h).start();
                } else if (actionMasked7 == 1 || actionMasked7 == 3) {
                    view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(AnimInterpolators.h).start();
                }
                break;
            case 7:
                int actionMasked8 = motionEvent.getActionMasked();
                if (actionMasked8 == 0) {
                    view.animate().scaleX(0.97f).scaleY(0.97f).setDuration(180L).setInterpolator(AnimInterpolators.a).start();
                } else if (actionMasked8 == 1 || actionMasked8 == 3) {
                    view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(180L).setInterpolator(AnimInterpolators.a).start();
                }
                break;
            case 10:
                int actionMasked11 = motionEvent.getActionMasked();
                if (actionMasked11 == 0) {
                    view.animate().scaleX(0.97f).scaleY(0.97f).setDuration(180L).setInterpolator(AnimInterpolators.a).start();
                } else if (actionMasked11 == 1 || actionMasked11 == 3) {
                    view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(180L).setInterpolator(AnimInterpolators.a).start();
                }
                break;
            default:
                int actionMasked12 = motionEvent.getActionMasked();
                if (actionMasked12 == 0) {
                    view.animate().scaleX(0.97f).scaleY(0.97f).setDuration(80L).start();
                } else if (actionMasked12 == 1 || actionMasked12 == 3) {
                    view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(80L).start();
                }
                break;
        }
        return false;
    }
}
