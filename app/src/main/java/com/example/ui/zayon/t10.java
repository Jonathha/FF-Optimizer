package com.example.ui.zayon;

import android.os.Handler;
import com.example.ui.zayon.gamespace.GameSpaceActivity;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/t10.smali */
public final class t10 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ GameSpaceActivity i;

    public /* synthetic */ t10(GameSpaceActivity gameSpaceActivity, int i) {
        this.h = i;
        this.i = gameSpaceActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        GameSpaceActivity gameSpaceActivity = this.i;
        switch (i) {
            case 0:
                Handler handler = gameSpaceActivity.F;
                if (gameSpaceActivity.t0) {
                    if (gameSpaceActivity.K0 == 0) {
                        gameSpaceActivity.l0.execute(new a10(gameSpaceActivity, 4));
                        if (gameSpaceActivity.s0 == null) {
                            gameSpaceActivity.s0 = new fh3(gameSpaceActivity);
                        }
                        gameSpaceActivity.k0.execute(new a10(gameSpaceActivity, 6));
                        if (System.currentTimeMillis() - gameSpaceActivity.y0 >= 3000 && !gameSpaceActivity.u0) {
                            gameSpaceActivity.u0 = true;
                            gameSpaceActivity.y0 = System.currentTimeMillis();
                            gameSpaceActivity.m0.execute(new b10(gameSpaceActivity, gameSpaceActivity.getApplicationContext(), 1));
                        }
                        handler.postDelayed(this, 1500L);
                    } else {
                        handler.postDelayed(this, 1500L);
                    }
                    break;
                }
                break;
            default:
                long jCurrentTimeMillis = System.currentTimeMillis();
                String str = new SimpleDateFormat("HH:mm", Locale.US).format(new Date(jCurrentTimeMillis));
                gameSpaceActivity.R.setText(str);
                gameSpaceActivity.P0.setText(str);
                gameSpaceActivity.Q0.setText(str);
                gameSpaceActivity.R0.setText(str);
                gameSpaceActivity.F.postDelayed(this, 60050 - (jCurrentTimeMillis % 60000));
                break;
        }
    }
}
