package com.example.ui.zayon;

import com.example.ui.zayon.gamespace.GameEntry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

public final /* synthetic */ class GameCatalogTask implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ GameCatalogCache i;

    public /* synthetic */ GameCatalogTask(GameCatalogCache l00Var, int i) {
        this.h = i;
        this.i = l00Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        final GameCatalogCache l00Var = this.i;
        switch (i) {
            case 0:
                final ArrayList arrayListA = l00Var.a.A();
                final int i2 = 0;
                l00Var.c.post(new Runnable() { // from class: h00
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i3 = i2;
                        int i4 = 0;
                        ArrayList arrayList = arrayListA;
                        GameCatalogCache l00Var2 = l00Var;
                        switch (i3) {
                            case 0:
                                l00Var2.f = Collections.unmodifiableList(arrayList);
                                HashMap map = l00Var2.g;
                                map.clear();
                                int size = arrayList.size();
                                int i5 = 0;
                                while (i5 < size) {
                                    Object obj = arrayList.get(i5);
                                    i5++;
                                    GameEntry f00Var = (GameEntry) obj;
                                    map.put(f00Var.a, f00Var);
                                }
                                l00Var2.o = false;
                                ArrayList arrayList2 = new ArrayList(l00Var2.n);
                                int size2 = arrayList2.size();
                                while (i4 < size2) {
                                    Object obj2 = arrayList2.get(i4);
                                    i4++;
                                    ((Runnable) obj2).run();
                                }
                                break;
                            default:
                                ArrayList arrayList3 = l00Var2.j;
                                l00Var2.f = Collections.unmodifiableList(arrayList);
                                HashMap map2 = l00Var2.g;
                                map2.clear();
                                int size3 = arrayList.size();
                                int i6 = 0;
                                while (i6 < size3) {
                                    Object obj3 = arrayList.get(i6);
                                    i6++;
                                    GameEntry f00Var2 = (GameEntry) obj3;
                                    map2.put(f00Var2.a, f00Var2);
                                }
                                l00Var2.h = true;
                                l00Var2.i = false;
                                ArrayList arrayList4 = new ArrayList(arrayList3);
                                arrayList3.clear();
                                int size4 = arrayList4.size();
                                while (i4 < size4) {
                                    Object obj4 = arrayList4.get(i4);
                                    i4++;
                                    ((Runnable) obj4).run();
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final ArrayList arrayListA2 = l00Var.a.A();
                final int i3 = 1;
                l00Var.c.post(new Runnable() { // from class: h00
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i4 = i3;
                        int i5 = 0;
                        ArrayList arrayList = arrayListA2;
                        GameCatalogCache l00Var2 = l00Var;
                        switch (i4) {
                            case 0:
                                l00Var2.f = Collections.unmodifiableList(arrayList);
                                HashMap map = l00Var2.g;
                                map.clear();
                                int size = arrayList.size();
                                int i6 = 0;
                                while (i6 < size) {
                                    Object obj = arrayList.get(i6);
                                    i6++;
                                    GameEntry f00Var = (GameEntry) obj;
                                    map.put(f00Var.a, f00Var);
                                }
                                l00Var2.o = false;
                                ArrayList arrayList2 = new ArrayList(l00Var2.n);
                                int size2 = arrayList2.size();
                                while (i5 < size2) {
                                    Object obj2 = arrayList2.get(i5);
                                    i5++;
                                    ((Runnable) obj2).run();
                                }
                                break;
                            default:
                                ArrayList arrayList3 = l00Var2.j;
                                l00Var2.f = Collections.unmodifiableList(arrayList);
                                HashMap map2 = l00Var2.g;
                                map2.clear();
                                int size3 = arrayList.size();
                                int i7 = 0;
                                while (i7 < size3) {
                                    Object obj3 = arrayList.get(i7);
                                    i7++;
                                    GameEntry f00Var2 = (GameEntry) obj3;
                                    map2.put(f00Var2.a, f00Var2);
                                }
                                l00Var2.h = true;
                                l00Var2.i = false;
                                ArrayList arrayList4 = new ArrayList(arrayList3);
                                arrayList3.clear();
                                int size4 = arrayList4.size();
                                while (i5 < size4) {
                                    Object obj4 = arrayList4.get(i5);
                                    i5++;
                                    ((Runnable) obj4).run();
                                }
                                break;
                        }
                    }
                });
                break;
        }
    }
}
