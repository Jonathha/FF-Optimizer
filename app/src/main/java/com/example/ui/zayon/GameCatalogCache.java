package com.example.ui.zayon;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import com.example.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import com.example.ui.zayon.gamespace.GameEntry;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/l00.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/l00.smali
 *
 * Corrections, each proven against the Smali:
 * - JADX hoists the "k" (j00 LruCache) initializer above the constructor body;
 *   in the Smali it is assigned last, after a, d and e. Order restored.
 * - numeric colour id 2131034310 (0x7f0500c6) replaced by com.example.R.color.zy_game_default.
 * Shared helpers stay by reference (vx2, j00, GameCatalogTask, u6, k00). Names preserved.
 */
public final class GameCatalogCache {
    public static GameCatalogCache p;
    public final vx2 a;
    public final int d;
    public final int e;
    public boolean h;
    public boolean i;
    public boolean o;
    public final ExecutorService b = Executors.newFixedThreadPool(2);
    public final Handler c = new Handler(Looper.getMainLooper());
    public List f = Collections.EMPTY_LIST;
    public final HashMap g = new HashMap();
    public final ArrayList j = new ArrayList();
    public final HashMap l = new HashMap();
    public final HashMap m = new HashMap();
    public final ArrayList n = new ArrayList();
    public final BitmapKbLruCache k;

    public GameCatalogCache(Context context) {
        this.a = new vx2(context, 8);
        this.d = Math.round(context.getResources().getDisplayMetrics().density * 96.0f);
        this.e = context.getColor(com.example.R.color.zy_game_default);
        this.k = new BitmapKbLruCache((int) Math.min(8192L, (Runtime.getRuntime().maxMemory() / 1024) / 8));
    }

    public static synchronized GameCatalogCache b(Context context) {
        GameCatalogCache l00Var;
        l00Var = p;
        if (l00Var == null) {
            l00Var = new GameCatalogCache(context.getApplicationContext());
            p = l00Var;
        }
        return l00Var;
    }

    public final GameEntry a(String str) {
        return (GameEntry) this.g.get(str);
    }

    public final void c(Runnable runnable) {
        if (this.h) {
            runnable.run();
            return;
        }
        this.j.add(runnable);
        if (this.i) {
            return;
        }
        this.i = true;
        this.b.execute(new GameCatalogTask(this, 1));
    }

    public final void d(GameEntry f00Var, GameIconCallback k00Var) {
        String str = f00Var.a;
        Bitmap bitmap = (Bitmap) this.k.get(str);
        Integer num = (Integer) this.l.get(str);
        if (bitmap != null && num != null) {
            k00Var.a(bitmap, num.intValue());
            return;
        }
        HashMap map = this.m;
        List list = (List) map.get(str);
        if (list != null) {
            list.add(k00Var);
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(k00Var);
        map.put(str, arrayList);
        this.b.execute(new u6(this, 8, f00Var));
    }
}
