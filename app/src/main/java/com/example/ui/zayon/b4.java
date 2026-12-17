package com.example.ui.zayon;

import android.content.Context;
import android.graphics.Shader;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.WindowInsetsCompat;
import com.example.R;
import com.example.ui.zayon.gamespace.GameSpaceActivity;
import io.github.muntashirakon.adb.AdbStream;

public final /* synthetic */ class b4 implements ShellLineCallback, FloatTweenCallback, OnApplyWindowInsetsListener, dt0 {
    public final /* synthetic */ int h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    public /* synthetic */ b4(Object obj, int i, Object obj2) {
        this.h = i;
        this.i = obj;
        this.j = obj2;
    }

    @Override // defpackage.ShellLineCallback
    public void b(String str) {
        ShellLineCallback bc1Var = (ShellLineCallback) this.i;
        AdbStream adbStream = (AdbStream) this.j;
        int iIndexOf = str.indexOf("__ZEC__");
        if (iIndexOf < 0) {
            bc1Var.b(str);
            return;
        }
        if (iIndexOf > 0) {
            bc1Var.b(str.substring(0, iIndexOf));
        }
        try {
            adbStream.close();
        } catch (Exception unused) {
        }
    }

    @Override // androidx.core.view.OnApplyWindowInsetsListener
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat ka1Var) {
        GameSpaceActivity gameSpaceActivity = (GameSpaceActivity) this.i;
        View view2 = (View) this.j;
        boolean z = GameSpaceActivity.V0;
        Insets a60VarH = ka1Var.getInsets(WindowInsetsCompat.Type.displayCutout());
        ViewGroup.LayoutParams layoutParams = gameSpaceActivity.I.getLayoutParams();
        int iRound = Math.round(gameSpaceActivity.G * 73.0f) + a60VarH.left;
        if (layoutParams.width != iRound) {
            layoutParams.width = iRound;
            gameSpaceActivity.I.setLayoutParams(layoutParams);
        }
        int iRound2 = Math.round(gameSpaceActivity.G * 20.0f);
        View view3 = gameSpaceActivity.I;
        int i = a60VarH.left;
        int i2 = a60VarH.top;
        int iRound3 = Math.round(gameSpaceActivity.G);
        int i3 = a60VarH.bottom;
        view3.setPadding(i, iRound2 + i2, iRound3, iRound2 + i3);
        view2.setPadding(0, i2, a60VarH.right, i3);
        return ka1Var;
    }

    @Override // com.example.ui.zayon.dt0
    public void e(boolean z, boolean z2) {
        OverlayPanelController dl0Var = (OverlayPanelController) this.i;
        String str = (String) this.j;
        if (dl0Var.M) {
            return;
        }
        if (z) {
            dl0Var.X(1, str);
            return;
        }
        Context context = dl0Var.a;
        if (z2) {
            dl0Var.X(3, context.getString(com.example.R.string.hd_need_access));
        } else {
            dl0Var.X(3, context.getString(com.example.R.string.hd_res_restore_fail));
        }
    }

    @Override // defpackage.FloatTweenCallback
    public void h(float f) {
    }
}
