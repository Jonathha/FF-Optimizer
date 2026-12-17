package com.example.ui.zayon;

public final /* synthetic */ class rf0 implements FloatTweenCallback {
    public final /* synthetic */ int h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ int j;
    public final /* synthetic */ int k;
    public final /* synthetic */ int l;
    public final /* synthetic */ int m;

    public /* synthetic */ rf0(Object obj, int i, int i2, int i3, int i4, int i5) {
        this.h = i5;
        this.i = obj;
        this.j = i;
        this.k = i2;
        this.l = i3;
        this.m = i4;
    }

    @Override // defpackage.FloatTweenCallback
    public final void h(float f) {
        int i = this.h;
        int i2 = this.m;
        int i3 = this.l;
        int i4 = this.k;
        int i5 = this.j;
        Object obj = this.i;
        switch (i) {
            case 0:
                GameLaunchSheet gameLaunchSheet = (GameLaunchSheet) obj;
                gameLaunchSheet.s.setTextColor(hd.n(f, i5, i4));
                gameLaunchSheet.t.setTextColor(hd.n(f, i3, i2));
                break;
            case 1:
                GameLaunchSheet gameLaunchSheet2 = (GameLaunchSheet) obj;
                int iN = hd.n(f, i5, i4);
                int iN2 = hd.n(f, i3, i2);
                gameLaunchSheet2.B.setTextColor(iN);
                gameLaunchSheet2.z.setColorFilter(iN);
                gameLaunchSheet2.C.setTextColor(iN2);
                gameLaunchSheet2.A.setColorFilter(iN2);
                break;
        }
    }
}
