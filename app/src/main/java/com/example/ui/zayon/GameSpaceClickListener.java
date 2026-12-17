package com.example.ui.zayon;

import android.view.View;
import android.view.ViewGroup;
import com.example.R;
import com.example.ui.zayon.gamespace.GameSpaceActivity;
import com.example.ui.zayon.gamespace.GsCardModel;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/v00.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/v00.smali
 */
public final /* synthetic */ class GameSpaceClickListener implements View.OnClickListener {
    public final /* synthetic */ int h;
    public final /* synthetic */ GameSpaceActivity i;

    public /* synthetic */ GameSpaceClickListener(GameSpaceActivity gameSpaceActivity, int i) {
        this.h = i;
        this.i = gameSpaceActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        switch (this.h) {
            case 0:
                GameSpaceActivity gameSpaceActivity = this.i;
                boolean z = GameSpaceActivity.V0;
                gameSpaceActivity.y(true);
                break;
            case 1:
                GameSpaceActivity gameSpaceActivity2 = this.i;
                boolean z2 = GameSpaceActivity.V0;
                gameSpaceActivity2.finish();
                break;
            case 2:
                GameSpaceActivity gameSpaceActivity3 = this.i;
                boolean z3 = GameSpaceActivity.V0;
                gameSpaceActivity3.F();
                break;
            case 3:
                GameSpaceActivity gameSpaceActivity4 = this.i;
                boolean z4 = GameSpaceActivity.V0;
                gameSpaceActivity4.A();
                if (!gameSpaceActivity4.w0 && gameSpaceActivity4.J0 == null && gameSpaceActivity4.E0 == null
                        && (i = gameSpaceActivity4.X) >= 0 && i < gameSpaceActivity4.V.size()) {
                    GsCardModel p30Var = (GsCardModel) gameSpaceActivity4.V.get(gameSpaceActivity4.X);
                    gameSpaceActivity4.E0 = new TextureSheet(
                            gameSpaceActivity4,
                            (ViewGroup) gameSpaceActivity4.findViewById(com.example.R.id.gs_root),
                            p30Var.a,
                            p30Var.b,
                            !gameSpaceActivity4.H0,
                            gameSpaceActivity4.I0,
                            new ba3(6, gameSpaceActivity4));
                    break;
                }
                break;
            case 4:
                GameSpaceActivity gameSpaceActivity5 = this.i;
                boolean FloatTweenCallback = GameSpaceActivity.V0;
                gameSpaceActivity5.A();
                break;
            default:
                GameSpaceActivity gameSpaceActivity6 = this.i;
                boolean z6 = GameSpaceActivity.V0;
                gameSpaceActivity6.x();
                break;
        }
    }
}
