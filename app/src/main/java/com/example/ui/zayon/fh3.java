package com.example.ui.zayon;

import android.content.Context;
import android.os.PowerManager;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/fh3.smali */
public final class fh3 {
    public final Context i;
    public final PowerManager j;
    public final ik k;

    public fh3(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.i = applicationContext;
        this.j = (PowerManager) applicationContext.getSystemService("power");
        this.k = new ik(applicationContext);
    }
}
