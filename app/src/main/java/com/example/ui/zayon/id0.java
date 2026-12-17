package com.example.ui.zayon;

import android.view.View;
import com.example.ui.zayon.modemain.HoldButtonView;

public final /* synthetic */ class id0 implements FloatTweenCallback {
    public final /* synthetic */ int h;
    public final /* synthetic */ float i;
    public final /* synthetic */ float j;
    public final /* synthetic */ Object k;

    public /* synthetic */ id0(Object obj, float f, float f2, int i) {
        this.h = i;
        this.k = obj;
        this.i = f;
        this.j = f2;
    }

    @Override // defpackage.FloatTweenCallback
    public final void h(float f) {
        int i = this.h;
        float f2 = this.j;
        float f3 = this.i;
        Object obj = this.k;
        switch (i) {
            case 1:
                HoldButtonView holdButtonView = ((GameLaunchSheet) obj).D;
                holdButtonView.glowBlur = f3;
                holdButtonView.glowAlpha = f2 * f;
                holdButtonView.invalidate();
                break;
            case 3:
                View view = (View) obj;
                view.setTranslationX(f3 * f);
                view.setTranslationY(f2 * f);
                break;
        }
    }
}
