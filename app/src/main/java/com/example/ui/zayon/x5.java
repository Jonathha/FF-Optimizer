package com.example.ui.zayon;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.example.R;
import com.example.ui.zayon.gamespace.BatteryIconView;
import com.example.ui.zayon.gamespace.GsCardModel;
import com.example.ui.zayon.home.HeroCardView;
import java.util.Locale;

public final /* synthetic */ class x5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ x5(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((FloatTweenCallback) obj).h(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1: {
                BatteryIconView view = (BatteryIconView) obj;
                view.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                view.invalidate();
                break;
            }
            case 3: {
                RamCleanEffectView ramCleanView = (RamCleanEffectView) obj;
                float fFloatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ramCleanView.elapsedMs = fFloatValue5;
                if (!ramCleanView.hapticTriggered && fFloatValue5 >= 476.0f) {
                    ramCleanView.hapticTriggered = true;
                    xm.i(((OverlayPanelController) ramCleanView.completionContext.j).a, RamCleanEffectView.HAPTIC_PATTERN);
                }
                if (!ramCleanView.toastShown && ramCleanView.elapsedMs >= 1400.0f) {
                    ramCleanView.toastShown = true;
                    eg2 eg2Var = ramCleanView.completionContext;
                    OverlayPanelController dl0Var = (OverlayPanelController) eg2Var.j;
                    if (!dl0Var.M) {
                        RamCleanResult xq0Var = (RamCleanResult) eg2Var.i;
                        boolean z = xq0Var.d < 52428800;
                        android.content.Context context = dl0Var.a;
                        if (z) {
                            dl0Var.X(0, context.getString(com.example.R.string.hd_ram_optimal));
                        } else {
                            dl0Var.X(1, context.getString(com.example.R.string.hd_ram_freed, String.format(Locale.US, "%.1f", Float.valueOf(xq0Var.d / 1.0737418E9f)).replace('.', ',')));
                        }
                    }
                }
                if (!ramCleanView.isFinished && ramCleanView.elapsedMs >= 2280.0f) {
                    ramCleanView.isFinished = true;
                    ((OverlayPanelController) ramCleanView.completionContext.j).s(true);
                }
                ramCleanView.invalidate();
                break;
            }
            case 6: {
                FloatValueTween tween = (FloatValueTween) obj;
                float val = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tween.b = val;
                tween.a.h(val);
                break;
            }
            case 10: {
                GsCardModel model = (GsCardModel) obj;
                model.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                model.a();
                break;
            }
            case 11: {
                ThermalToastView toastView = (ThermalToastView) obj;
                toastView.p = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                toastView.invalidate();
                break;
            }
            case 12:
                ((HeroCardView) obj).j0.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 13:
                View ring = (View) obj;
                float fFloatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ring.setScaleX((0.3f * fFloatValue4) + 1.0f);
                ring.setScaleY((fFloatValue4 * 0.8f) + 1.0f);
                break;
            case 14: {
                OverlayLogoEffectView o60Var = (OverlayLogoEffectView) obj;
                o60Var.getClass();
                o60Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o60Var.invalidate();
                break;
            }
            case 17: {
                OverlayPanelView dm0Var = (OverlayPanelView) obj;
                float fFloatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                PathInterpolator pathInterpolator = OverlayPanelView.c0;
                dm0Var.setScaleY(td1.m(fFloatValue3, pathInterpolator, new float[]{0.0f, 0.3f, 1.0f}, new float[]{1.0f, 1.06f, 0.0f}));
                dm0Var.setAlpha(td1.m(fFloatValue3, pathInterpolator, new float[]{0.0f, 1.0f}, new float[]{1.0f, 0.0f}));
                break;
            }
            case 18:
                ((OverlayPanelAnimator) obj).a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
