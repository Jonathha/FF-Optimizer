package com.example.ui.zayon;

import android.graphics.Bitmap;
import java.util.Iterator;
import java.util.List;
import com.example.ui.zayon.gamespace.GameEntry;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/aw.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/aw.smali
 *
 * PARTIAL, on purpose. R8-merged 3-case Runnable dispatcher. Only case 1
 * (:pswitch_0, l00 icon bitmap + dominant color cache and k00 listener
 * delivery, posted by u6 case 8) is rebuilt, checked against the Smali.
 * Cases 0 (bw) and default (ek1) belong to unrelated components and are omitted.
 * Shared helpers stay by reference (l00, f00, j00, k00). Name preserved.
 */
public final /* synthetic */ class aw implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ int i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    public /* synthetic */ aw(GameCatalogCache l00Var, GameEntry f00Var, Bitmap bitmap, int i) {
        this.h = 1;
        this.j = l00Var;
        this.k = f00Var;
        this.l = bitmap;
        this.i = i;
    }

    public /* synthetic */ aw(Object obj, Object obj2, int i, Object obj3, int i2) {
        this.h = i2;
        this.j = obj;
        this.k = obj2;
        this.i = i;
        this.l = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        Object obj = this.l;
        int i2 = this.i;
        Object obj2 = this.k;
        Object obj3 = this.j;
        switch (i) {
            case 1:
                GameCatalogCache l00Var = (GameCatalogCache) obj3;
                Bitmap bitmap = (Bitmap) obj;
                BitmapKbLruCache j00Var = l00Var.k;
                String str = ((GameEntry) obj2).a;
                j00Var.put(str, bitmap);
                l00Var.l.put(str, Integer.valueOf(i2));
                List list = (List) l00Var.m.remove(str);
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((GameIconCallback) it.next()).a(bitmap, i2);
                    }
                    return;
                }
                return;
        }
    }
}
