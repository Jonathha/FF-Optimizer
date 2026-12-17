package com.example.ui.zayon;

import android.content.Context;
import android.os.Build;
import android.os.PowerManager;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.example.R;
import com.zayon.optimize.core.ZyCore;
import com.example.ui.zayon.gamespace.GameSpaceActivity;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/a10.smali */
public final /* synthetic */ class a10 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ GameSpaceActivity i;

    public /* synthetic */ a10(GameSpaceActivity gameSpaceActivity, int i) {
        this.h = i;
        this.i = gameSpaceActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float fMax;
        float f;
        int i;
        int i2 = this.h;
        int i3 = 0;
        GameSpaceActivity gameSpaceActivity = this.i;
        switch (i2) {
            case 0:
                boolean z = GameSpaceActivity.V0;
                if (!gameSpaceActivity.v0) {
                    gameSpaceActivity.J();
                }
                break;
            case 1:
                boolean z2 = GameSpaceActivity.V0;
                gameSpaceActivity.C();
                break;
            case 2:
                boolean z3 = GameSpaceActivity.V0;
                if (gameSpaceActivity.G0 && !gameSpaceActivity.v0) {
                    View view = (View) gameSpaceActivity.D0.getParent();
                    int[] iArr = new int[2];
                    int[] iArr2 = new int[2];
                    gameSpaceActivity.A0.getLocationInWindow(iArr);
                    view.getLocationInWindow(iArr2);
                    float width = (gameSpaceActivity.A0.getWidth() / 2.0f) + (iArr[0] - iArr2[0]);
                    float fMin = Math.min(width - (gameSpaceActivity.D0.getWidth() / 2.0f), (view.getWidth() - (gameSpaceActivity.G * 8.0f)) - gameSpaceActivity.D0.getWidth());
                    float height = ((gameSpaceActivity.A0.getHeight() + (iArr[1] - iArr2[1])) - (gameSpaceActivity.G * 56.0f)) - gameSpaceActivity.D0.getHeight();
                    float paddingLeft = fMin - view.getPaddingLeft();
                    float paddingTop = height - view.getPaddingTop();
                    gameSpaceActivity.D0.setTranslationX(paddingLeft);
                    gameSpaceActivity.D0.setTranslationY((gameSpaceActivity.G * 6.0f) + paddingTop);
                    gameSpaceActivity.findViewById(com.example.R.id.gs_spot_arrow).setTranslationX(width - ((gameSpaceActivity.D0.getWidth() / 2.0f) + fMin));
                    gameSpaceActivity.D0.setVisibility(0);
                    gameSpaceActivity.D0.animate().alpha(1.0f).translationY(paddingTop).setDuration(300L).setInterpolator(AnimInterpolators.a).start();
                    break;
                }
                break;
            case 3:
                boolean z4 = GameSpaceActivity.V0;
                gameSpaceActivity.z();
                break;
            case 4:
                boolean z5 = GameSpaceActivity.V0;
                float[] fArrA = gq.a(gameSpaceActivity);
                if (fArrA != null) {
                    gameSpaceActivity.F.post(new u6(gameSpaceActivity, 12, fArrA));
                    break;
                }
                break;
            case 5:
                boolean z6 = GameSpaceActivity.V0;
                float alpha = gameSpaceActivity.K.getAlpha();
                PathInterpolator pathInterpolator = AnimInterpolators.h;
                View view2 = gameSpaceActivity.K;
                Objects.requireNonNull(view2);
                hd.t(alpha, 0.0f, 300L, 0L, pathInterpolator, new ViewPropertyTweenCallback(view2, 0));
                gameSpaceActivity.K.animate().translationY(gameSpaceActivity.G * 10.0f).setDuration(350L).setInterpolator(AnimInterpolators.a).start();
                break;
            case 6:
                boolean z7 = GameSpaceActivity.V0;
                float[] fArrA2 = gq.a(gameSpaceActivity);
                float[] cpuFreq = gq.b();
                fh3 fh3Var = gameSpaceActivity.s0;
                float fMin2 = Float.NaN;
                float f2 = fArrA2 != null ? fArrA2[0] : Float.NaN;
                PowerManager powerManager = (PowerManager) fh3Var.j;
                if (powerManager != null && (i = Build.VERSION.SDK_INT) >= 29) {
                    fMin2 = new float[]{1.0f, 0.85f, 0.65f, 0.4f, 0.2f, 0.1f, 0.0f}[Math.max(0, Math.min(6, powerManager.getCurrentThermalStatus()))];
                    if (i >= 30) {
                        float thermalHeadroom = powerManager.getThermalHeadroom(10);
                        if (!Float.isNaN(thermalHeadroom)) {
                            fMin2 = Math.min(fMin2, Math.max(0.0f, Math.min(1.0f, 1.15f - thermalHeadroom)));
                        }
                    }
                }
                if (Float.isNaN(fMin2)) {
                    fMax = 0.0f;
                    f = 0.0f;
                } else {
                    f = 0.35f;
                    fMax = (fMin2 * 0.35f) + 0.0f;
                }
                int iF = gq.f((Context) fh3Var.i);
                if (iF > 0) {
                    fMax += Math.max(0.0f, Math.min(1.0f, (100 - iF) / 40.0f)) * 0.25f;
                    f += 0.25f;
                }
                if (!Float.isNaN(f2)) {
                    fMax += Math.max(0.0f, Math.min(1.0f, (45.0f - f2) / 10.0f)) * 0.2f;
                    f += 0.2f;
                }
                float fC = ((ik) fh3Var.k).c();
                if (!Float.isNaN(fC)) {
                    fMax += Math.max(0.0f, Math.min(1.0f, 1.0f - fC)) * 0.2f;
                    f += 0.2f;
                }
                gameSpaceActivity.F.post(new c5(gameSpaceActivity, (Serializable) cpuFreq, f > 0.0f ? Math.max(0, Math.min(150, Math.round(((fMax / f) * 100.0f) + 50.0f))) : 100, 5));
                break;
            case 7:
                boolean z8 = GameSpaceActivity.V0;
                if (!gameSpaceActivity.G0) {
                    gameSpaceActivity.D0.setVisibility(8);
                }
                break;
            case 8:
                boolean z9 = GameSpaceActivity.V0;
                gameSpaceActivity.v();
                break;
            case 9:
                boolean z10 = GameSpaceActivity.V0;
                gameSpaceActivity.y(true);
                break;
            case 10:
                boolean z11 = GameSpaceActivity.V0;
                ZyCore.refreshBalance(true);
                gameSpaceActivity.F.post(new a10(gameSpaceActivity, i3));
                break;
            case 11:
                boolean z12 = GameSpaceActivity.V0;
                gameSpaceActivity.F();
                break;
            default:
                boolean z13 = GameSpaceActivity.V0;
                gameSpaceActivity.C();
                break;
        }
    }
}
