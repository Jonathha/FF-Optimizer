package com.example.ui.zayon;

import android.view.View;
import android.widget.ImageView;
import com.example.ui.zayon.ZyBox;
import com.example.ui.zayon.gamespace.GameSpaceActivity;
import com.example.ui.zayon.gamespace.PerfGraphView;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/y00.smali */
public final /* synthetic */ class y00 implements View.OnClickListener {
    public final /* synthetic */ int h;
    public final /* synthetic */ int i;
    public final /* synthetic */ Object j;

    public /* synthetic */ y00(Object obj, int i, int i2) {
        this.h = i2;
        this.j = obj;
        this.i = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.h;
        int i2 = this.i;
        Object obj = this.j;
        switch (i) {
            case 0:
                GameSpaceActivity gameSpaceActivity = (GameSpaceActivity) obj;
                boolean z = GameSpaceActivity.V0;
                if (i2 != gameSpaceActivity.K0) {
                    gameSpaceActivity.K0 = i2;
                    gameSpaceActivity.A();
                    int color = gameSpaceActivity.getColor(com.example.R.color.zy_accent);
                    int color2 = gameSpaceActivity.getColor(com.example.R.color.zy_text_dim);
                    int color3 = gameSpaceActivity.getColor(com.example.R.color.zy_accent_16);
                    int i3 = 0;
                    while (true) {
                        int[] iArr = GameSpaceActivity.W0;
                        if (i3 >= 4) {
                            int i4 = 0;
                            while (true) {
                                View[] viewArr = gameSpaceActivity.L0;
                                if (i4 >= viewArr.length) {
                                    if (i2 == 0 && !gameSpaceActivity.V.isEmpty()) {
                                        gameSpaceActivity.w();
                                    }
                                    gameSpaceActivity.L();
                                } else {
                                    View view2 = viewArr[i4];
                                    view2.animate().cancel();
                                    if (i4 == i2) {
                                        if (view2.getVisibility() != 0) {
                                            view2.setAlpha(0.0f);
                                        }
                                        view2.setVisibility(0);
                                        view2.animate().alpha(1.0f).setDuration(200L).setInterpolator(AnimInterpolators.h).withEndAction(null).start();
                                    } else if (view2.getVisibility() == 0) {
                                        view2.animate().alpha(0.0f).setDuration(200L).setInterpolator(AnimInterpolators.h).withEndAction(new y4(11, view2)).start();
                                    }
                                    i4++;
                                }
                            }
                        } else {
                            boolean z2 = i3 == i2;
                            ((ZyBox) gameSpaceActivity.findViewById(iArr[i3])).setBg(z2 ? color3 : 0);
                            ((ImageView) gameSpaceActivity.findViewById(GameSpaceActivity.X0[i3])).setColorFilter(z2 ? color : color2);
                            gameSpaceActivity.findViewById(GameSpaceActivity.Y0[i3]).setVisibility(z2 ? 0 : 8);
                            i3++;
                        }
                        break;
                    }
                }
                break;
            case 1:
                qm0 qm0Var = (qm0) obj;
                if (i2 != qm0Var.d0) {
                    qm0Var.d0 = i2;
                    qm0Var.h();
                    PerfGraphView perfGraphView = qm0Var.n;
                    int[][] iArr2 = qm0Var.a0;
                    int i5 = qm0Var.d0;
                    perfGraphView.a(iArr2[i5], qm0Var.c0, qm0Var.E[i5], qm0Var.C[i5], qm0Var.D[i5]);
                    break;
                }
                break;
            case 3:
                ((IntConsumer) obj).accept(i2);
                break;
        }
    }
}
