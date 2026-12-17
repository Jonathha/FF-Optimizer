package com.example.ui.zayon;

import android.content.Context;
import com.example.ui.zayon.gamespace.GameEntry;
import com.example.ui.zayon.gamespace.GameSpaceActivity;
import com.example.ui.zayon.gamespace.GsCardModel;
import java.util.ArrayList;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/a91.smali */
public final class a91 {
    public static final String[] j = {"CPU", "GPU", "RAM", "BAT", "TMP", "FPS", "JAM"};
    public static final String[] k = {"%", "%", "%", "%", "°C", "fps", ""};
    public static final boolean[] l = {true, true, true, false, true, true, false};
    public final int h;
    public Object i;

    public a91(int i, Object obj) {
        this.h = i;
        this.i = obj;
    }

    public a91() {
        this.h = 7;
    }

    public a91(Context context) {
        this.h = 1;
        this.i = context.getApplicationContext().getSharedPreferences("zayon_monitor", 0);
    }

    public ArrayList c() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = ((GameSpaceActivity) this.i).V;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(((GsCardModel) obj).a);
        }
        return arrayList;
    }
}
