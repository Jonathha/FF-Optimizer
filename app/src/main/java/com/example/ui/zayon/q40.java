package com.example.ui.zayon;

import android.graphics.Bitmap;
import com.example.ui.zayon.gamespace.GameEntry;
import com.example.ui.zayon.modemain.PosterView;
import java.util.function.Consumer;

/*
 * Reconstructed from APP-Guarly defpackage/q40.java (GameLaunchSheet PosterView consumer).
 */
public final /* synthetic */ class q40 implements Consumer {
    public final /* synthetic */ int a;
    public final /* synthetic */ GameEntry b;
    public final /* synthetic */ Object c;

    public /* synthetic */ q40(Object obj, GameEntry f00Var, int i) {
        this.a = i;
        this.c = obj;
        this.b = f00Var;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        if (this.a == 0) {
            return;
        }
        GameLaunchSheet gameLaunchSheet = (GameLaunchSheet) this.c;
        String str = this.b.a;
        Bitmap[] bitmapArr = (Bitmap[]) obj;
        if (bitmapArr != null) {
            gameLaunchSheet.g0.put(str, bitmapArr);
            GameEntry current = gameLaunchSheet.R;
            if (current != null && current.a.equals(str)) {
                PosterView posterView = gameLaunchSheet.o;
                posterView.h = bitmapArr[0];
                posterView.i = bitmapArr[1];
                posterView.invalidate();
                PosterView.a(posterView);
            }
        }
    }
}
