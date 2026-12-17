package com.example.ui.zayon;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.example.ui.zayon.ZyBox;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/z00.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/z00.smali
 *
 * PARTIAL, on purpose. R8-merged OnLayoutChangeListener. Rebuilt cases checked
 * against the Smali:
 *   case 1: HomeFragment home_add_ring sizing (:pswitch_2)
 *   case 2: MainActivity pair_container horizontal offset (:pswitch_1)
 *   case 3: GameLaunchSheet lm_seg segmented indicator sizing (:pswitch_0)
 *   default: ViewGroup child positioning at {0.1f, 0.5f, 0.9f}
 * Case 0 (GameSpaceActivity) is omitted. Name preserved.
 */
public final /* synthetic */ class z00 implements View.OnLayoutChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z00(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = this.a;
        int i10 = 0;
        Object obj = this.b;
        switch (i9) {
            case 3:
                GameLaunchSheet gameLaunchSheet = (GameLaunchSheet) obj;
                float f = i3 - i;
                float f2 = gameLaunchSheet.h;
                int iRound = Math.round(((f - (f2 * 2.0f)) - (f2 * 8.0f)) / 2.0f);
                ZyBox zyBox = gameLaunchSheet.w;
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) zyBox.getLayoutParams();
                if (layoutParams2.width != iRound) {
                    layoutParams2.width = iRound;
                    zyBox.setLayoutParams(layoutParams2);
                }
                zyBox.setTranslationX(gameLaunchSheet.P ? 0.0f : iRound);
                break;
            default:
                if (obj instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) obj;
                    float[] fArr = {0.1f, 0.5f, 0.9f};
                    while (i10 < viewGroup.getChildCount() && i10 < 3) {
                        View childAt = viewGroup.getChildAt(i10);
                        childAt.setTranslationX((fArr[i10] * (i3 - i)) - (childAt.getWidth() / 2.0f));
                        i10++;
                    }
                }
                break;
        }
    }
}
