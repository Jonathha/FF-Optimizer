package com.example.ui.zayon;

import android.content.Context;
import android.view.View;
import com.example.R;
import com.example.ui.zayon.gamespace.GameSpaceActivity;

/*
 * Copied from APP-Guarly defpackage/p20.java case 0 (ORIGINAIS/Zayon_v1.0.6(14)_src/smali/p20.smali).
 */
public final /* synthetic */ class p20 implements View.OnClickListener {
    public final /* synthetic */ int h;
    public final /* synthetic */ int i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    public /* synthetic */ p20(Object obj, int i, Object obj2, int i2) {
        this.h = i2;
        this.j = obj;
        this.i = i;
        this.k = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.h != 0) {
            return;
        }
        c90 c90Var = (c90) this.j;
        int i2 = this.i;
        j20 j20Var = (j20) this.k;
        if (((boolean[]) c90Var.k)[i2]) {
            return;
        }
        int i3 = -1;
        int i4 = 0;
        int i5 = 4;
        switch (j20Var.a) {
            case 1: {
                q20 q20Var = j20Var.b;
                GfxGameConfig t20Var = q20Var.s0;
                int i6 = t20Var.a;
                int i7 = GfxProfileApplier.a[i2];
                if (i6 == i7) {
                    i7 = 0;
                }
                t20Var.a = i7;
                c90 c90Var2 = q20Var.U;
                int[] iArr = GfxProfileApplier.a;
                while (i4 < 4) {
                    if (iArr[i4] == i7) {
                        i3 = i4;
                        break;
                    }
                    i4++;
                }
                c90Var2.i(i3);
                q20Var.f();
                break;
            }
            case 2: {
                q20 q20Var2 = j20Var.b;
                boolean z = q20Var2.x0;
                GfxGameConfig t20Var2 = q20Var2.s0;
                if (z) {
                    if (t20Var2.s == i2) {
                        i2 = 0;
                    }
                    t20Var2.s = i2;
                    q20Var2.V.i(i2);
                } else {
                    if (t20Var2.c == i2) {
                        i2 = -1;
                    }
                    t20Var2.c = i2;
                    q20Var2.V.i(i2);
                }
                q20Var2.f();
                break;
            }
            case 3: {
                q20 q20Var3 = j20Var.b;
                boolean z2 = q20Var3.y0;
                GfxGameConfig t20Var3 = q20Var3.s0;
                if (z2) {
                    if (i2 == 4) {
                        i2 = 3;
                    }
                    t20Var3.t = i2;
                } else {
                    t20Var3.e = i2;
                }
                c90 c90Var3 = q20Var3.W;
                if (z2) {
                    int i8 = t20Var3.t;
                    if (i8 < 3) {
                        i5 = i8;
                    }
                } else {
                    i5 = t20Var3.e;
                }
                c90Var3.i(i5);
                q20Var3.f();
                break;
            }
            case 4: {
                q20 q20Var4 = j20Var.b;
                q20Var4.s0.g = i2;
                q20Var4.X.i(i2);
                q20Var4.f();
                break;
            }
            case 5: {
                q20 q20Var5 = j20Var.b;
                q20Var5.s0.h = i2;
                q20Var5.Y.i(i2);
                q20Var5.f();
                break;
            }
            default: {
                q20 q20Var6 = j20Var.b;
                boolean z3 = q20Var6.T;
                Context context = q20Var6.b;
                if (z3 || i2 == 0) {
                    q20Var6.s0.j = i2;
                    q20Var6.Z.i(i2);
                    q20Var6.f();
                } else {
                    String string = context.getString(R.string.gs_feat_anim);
                    a91 a91Var = q20Var6.c;
                    String string2 = context.getString(R.string.gs_premium_only, string);
                    int i9 = q20Var6.n0;
                    GameSpaceActivity gameSpaceActivity = (GameSpaceActivity) a91Var.i;
                    gameSpaceActivity.I(R.drawable.ic_workspace_premium, i9, string2);
                }
                break;
            }
        }
    }
}
