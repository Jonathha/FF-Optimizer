package com.example.ui.zayon;

import android.app.Activity;
import com.example.MainActivity;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/m3.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/m3.smali
 *
 * PARTIAL, on purpose. R8-merged 2-case Runnable:
 *   default (case 1) -> Zayon activation navigation when MainActivity is passed
 *                       (calls mainActivity.A("profile"); mainActivity.E()).
 *   case 0           -> AndroidX AppCompatDelegateImpl activity recreate fallback;
 *                       rebuilt directly as `if (!activity.isFinishing()) activity.recreate()`
 *                       instead of pulling in AndroidX ActivityRecreator (p3/o3) and
 *                       29-case R8-merged p14/gu2 classes unrelated to Home/GameSpace.
 * Name preserved.
 */
public final /* synthetic */ class m3 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ Activity i;

    public /* synthetic */ m3(Activity activity, int i) {
        this.h = i;
        this.i = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Activity activity = this.i;
        switch (this.h) {
            case 0:
                if (!activity.isFinishing()) {
                    activity.recreate();
                }
                return;
            default:
                if (activity instanceof MainActivity) {
                    ((MainActivity) activity).navigateToProfile();
                }
                return;
        }
    }
}
