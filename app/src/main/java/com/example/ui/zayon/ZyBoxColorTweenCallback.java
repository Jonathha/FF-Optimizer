package com.example.ui.zayon;

import com.example.ui.zayon.ZyBox;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/k20.smali */
public final /* synthetic */ class ZyBoxColorTweenCallback implements FloatTweenCallback {
    public final /* synthetic */ int h;
    public final /* synthetic */ ZyBox i;
    public final /* synthetic */ int j;
    public final /* synthetic */ int k;
    public final /* synthetic */ int l;
    public final /* synthetic */ int m;
    public final /* synthetic */ ZyBox n;
    public final /* synthetic */ int o;
    public final /* synthetic */ int p;

    public /* synthetic */ ZyBoxColorTweenCallback(ZyBox zyBox, int i, int i2, int i3, int i4, ZyBox zyBox2, int i5, int i6, int i7) {
        this.h = i7;
        this.i = zyBox;
        this.j = i;
        this.k = i2;
        this.l = i3;
        this.m = i4;
        this.n = zyBox2;
        this.o = i5;
        this.p = i6;
    }

    @Override // defpackage.FloatTweenCallback
    public final void h(float f) {
        int i = this.h;
        int i2 = this.p;
        int i3 = this.o;
        ZyBox zyBox = this.n;
        int i4 = this.m;
        int i5 = this.l;
        int i6 = this.k;
        int i7 = this.j;
        ZyBox zyBox2 = this.i;
        switch (i) {
            case 0:
                zyBox2.setBg(hd.n(f, i7, i6));
                zyBox2.setBorderColor(hd.n(f, i5, i4));
                zyBox.setBg(hd.n(f, i3, i2));
                break;
            default:
                zyBox2.setBg(hd.n(f, i7, i6));
                zyBox2.setBorderColor(hd.n(f, i5, i4));
                zyBox.setBorderColor(hd.n(f, i3, i2));
                break;
        }
    }
}
