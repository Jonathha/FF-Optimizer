package com.example.ui.zayon;

import android.os.Handler;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.example.ui.zayon.gamespace.GameEntry;
import com.example.ui.zayon.gamespace.GameSpaceActivity;
import com.example.ui.zayon.gamespace.GsCardModel;
import java.util.ArrayList;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/e1.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/e1.smali
 */
public final /* synthetic */ class e1 implements View.OnClickListener {
    public final /* synthetic */ int h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    public /* synthetic */ e1(Object obj, int i, Object obj2) {
        this.h = i;
        this.i = obj;
        this.j = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.h) {
            case 0:
                ((m1) this.i).b((m3) this.j);
                break;
            case 1:
                ((m1) this.i).b((Runnable) this.j);
                break;
            case 2:
                q20 q20Var = (q20) this.i;
                q20Var.r0 = ((GameEntry) this.j).a;
                q20Var.g(false);
                q20Var.a();
                break;
            case 3:
                n30 n30Var = (n30) this.i;
                m30 m30Var = (m30) this.j;
                int iG = m30Var.getBindingAdapterPosition();
                if (iG != -1) {
                    GameSpaceActivity gameSpaceActivity = n30Var.d.a;
                    Handler handler = gameSpaceActivity.F;
                    ArrayList arrayList = gameSpaceActivity.V;
                    if (iG != gameSpaceActivity.X && iG >= 0 && iG < arrayList.size()) {
                        handler.removeCallbacks(gameSpaceActivity.e0);
                        gameSpaceActivity.X = iG;
                        int i = gameSpaceActivity.Y;
                        if (i >= 0 && i < arrayList.size()) {
                            ((GsCardModel) arrayList.get(gameSpaceActivity.Y)).b();
                        }
                        gameSpaceActivity.Y = iG;
                        GsCardModel p30Var = (GsCardModel) arrayList.get(iG);
                        p30Var.b();
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            ((GsCardModel) arrayList.get(i2)).c(i2 == gameSpaceActivity.X, true);
                            i2++;
                        }
                        gameSpaceActivity.w();
                        gameSpaceActivity.M.postOnAnimation(new l10(gameSpaceActivity, iG, p30Var, 0));
                        FloatValueTween xkVar = gameSpaceActivity.c0;
                        PathInterpolator pathInterpolator = AnimInterpolators.h;
                        xkVar.c(0.0f, 160L, pathInterpolator);
                        gameSpaceActivity.d0.c(gameSpaceActivity.G * 8.0f, 250L, AnimInterpolators.a);
                        gameSpaceActivity.b0.c(0.0f, 450L, pathInterpolator);
                        l10 l10Var = new l10(gameSpaceActivity, p30Var, iG);
                        gameSpaceActivity.e0 = l10Var;
                        handler.postDelayed(l10Var, 170L);
                    }
                }
                break;
        }
    }
}
