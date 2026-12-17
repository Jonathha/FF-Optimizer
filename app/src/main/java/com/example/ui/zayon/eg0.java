package com.example.ui.zayon;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/eg0.smali */
public final class eg0 extends BroadcastReceiver {
    public final /* synthetic */ int a;
    public final /* synthetic */ fg0 b;

    public /* synthetic */ eg0(fg0 fg0Var, int i) {
        this.a = i;
        this.b = fg0Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int i = this.a;
        fg0 fg0Var = this.b;
        switch (i) {
            case 0:
                boolean[] zArr = fg0Var.g;
                if (fg0Var.j) {
                    int intExtra = intent.getIntExtra("level", -1);
                    int intExtra2 = intent.getIntExtra("scale", -1);
                    int intExtra3 = intent.getIntExtra("temperature", Integer.MIN_VALUE);
                    if (zArr[3]) {
                        fg0Var.g(3, (intExtra < 0 || intExtra2 <= 0) ? -1 : Math.round((intExtra * 100.0f) / intExtra2));
                    }
                    if (zArr[4]) {
                        fg0Var.g(4, intExtra3 != Integer.MIN_VALUE ? Math.round(intExtra3 / 10.0f) : -1);
                    }
                    break;
                }
                break;
            default:
                boolean zEquals = "android.intent.action.SCREEN_OFF".equals(intent.getAction());
                if (zEquals != fg0Var.k) {
                    fg0Var.k = zEquals;
                    if (!zEquals) {
                        fg0Var.a();
                    } else {
                        fg0Var.j();
                    }
                    break;
                }
                break;
        }
    }
}
