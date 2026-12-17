package com.example.ui.zayon;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.SystemClock;
import android.provider.Settings;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import com.example.R;
import com.zayon.optimize.core.ZyCore;
import com.example.ui.zayon.gamespace.GameSpaceActivity;
import java.util.ArrayList;
import com.example.ui.zayon.gamespace.GameEntry;
import com.example.ui.zayon.gamespace.GsCardModel;

public final /* synthetic */ class MergedRunnable implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ Object k;

    public /* synthetic */ MergedRunnable(int i, Object obj, Object obj2, boolean z) {
        this.h = i;
        this.i = obj;
        this.j = z;
        this.k = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x023a  */
    @Override // java.lang.Runnable
    public final void run() {
        Activity activity;
        PackageManager packageManager;
        Intent launchIntentForPackage;
        int i;
        ActivityInfo activityInfo;
        int i2 = 11;
        int i3 = 5;
        s20 s20Var = null;
        boolean z = false;
        z = false;
        boolean z2 = false;
        z = false;
        final int i4 = 1;
        switch (this.h) {
            case 0:
                GameSpaceActivity gameSpaceActivity = (GameSpaceActivity) this.i;
                boolean z3 = this.j;
                GfxDeviceCapabilities u20Var = (GfxDeviceCapabilities) this.k;
                boolean z4 = GameSpaceActivity.V0;
                if (gameSpaceActivity.v0) {
                    return;
                }
                gameSpaceActivity.H0 = z3;
                gameSpaceActivity.I0 = u20Var;
                if (gameSpaceActivity.V.isEmpty()) {
                    return;
                }
                gameSpaceActivity.w();
                return;
            case 1:
                final GameSpaceActivity gameSpaceActivity2 = (GameSpaceActivity) this.i;
                boolean restartRequired = this.j;
                final String str = (String) this.k;
                boolean z6 = GameSpaceActivity.V0;
                gameSpaceActivity2.w0 = false;
                if (gameSpaceActivity2.v0 || gameSpaceActivity2.isFinishing()) {
                    return;
                }
                if (!restartRequired) {
                    gameSpaceActivity2.B(str, false);
                    return;
                }
                if (gameSpaceActivity2.J0 != null) {
                    return;
                }
                ArrayList arrayList = gameSpaceActivity2.V;
                int size = arrayList.size();
                String str2 = str;
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList.get(i5);
                    i5++;
                    GsCardModel p30Var = (GsCardModel) obj;
                    if (p30Var.a.a.equals(str)) {
                        str2 = p30Var.a.b;
                    }
                }
                ViewGroup viewGroup = (ViewGroup) gameSpaceActivity2.findViewById(com.example.R.id.gs_root);
                View viewInflate = gameSpaceActivity2.getLayoutInflater().inflate(com.example.R.layout.gs_restart, viewGroup, false);
                ((TextView) viewInflate.findViewById(com.example.R.id.rs_body)).setText(gameSpaceActivity2.getString(com.example.R.string.gs_rs_body, str2));
                viewInflate.findViewById(com.example.R.id.rs_scrim).setOnClickListener(new GameSpaceClickListener(gameSpaceActivity2, i3));
                View viewFindViewById = viewInflate.findViewById(com.example.R.id.rs_skip);
                final int i6 = z ? 1 : 0;
                viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: p10
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i7 = i6;
                        String str3 = str;
                        GameSpaceActivity gameSpaceActivity3 = gameSpaceActivity2;
                        switch (i7) {
                            case 0:
                                boolean z7 = GameSpaceActivity.V0;
                                gameSpaceActivity3.x();
                                gameSpaceActivity3.B(str3, false);
                                break;
                            default:
                                boolean z8 = GameSpaceActivity.V0;
                                gameSpaceActivity3.x();
                                gameSpaceActivity3.B(str3, true);
                                break;
                        }
                    }
                });
                viewInflate.findViewById(com.example.R.id.rs_ok).setOnClickListener(new View.OnClickListener() { // from class: p10
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i7 = i4;
                        String str3 = str;
                        GameSpaceActivity gameSpaceActivity3 = gameSpaceActivity2;
                        switch (i7) {
                            case 0:
                                boolean z7 = GameSpaceActivity.V0;
                                gameSpaceActivity3.x();
                                gameSpaceActivity3.B(str3, false);
                                break;
                            default:
                                boolean z8 = GameSpaceActivity.V0;
                                gameSpaceActivity3.x();
                                gameSpaceActivity3.B(str3, true);
                                break;
                        }
                    }
                });
                viewInflate.setAlpha(0.0f);
                viewGroup.addView(viewInflate);
                viewInflate.animate().alpha(1.0f).setDuration(150L).setInterpolator(AnimInterpolators.h).start();
                gameSpaceActivity2.J0 = viewInflate;
                return;
            case 2:
                q20 q20Var = (q20) this.i;
                boolean z7 = this.j;
                Display display = (Display) this.k;
                if (z7) {
                    q20Var.getClass();
                    int[] iArr = GfxProfileApplier.a;
                    s20Var = new s20();
                    if (display != null) {
                        for (Display.Mode mode : display.getSupportedModes()) {
                            int i7 = 0;
                            while (true) {
                                int[] iArr2 = GfxProfileApplier.a;
                                if (i7 < 4) {
                                    if (Math.abs(mode.getRefreshRate() - iArr2[i7]) < 1.5f) {
                                        s20Var.a[i7] = true;
                                    }
                                    i7++;
                                }
                            }
                        }
                    }
                    try {
                        Resources system = Resources.getSystem();
                        int identifier = system.getIdentifier("config_availableColorModes", "array", "android");
                        if (identifier != 0) {
                            for (int i8 : system.getIntArray(identifier)) {
                                int i9 = 0;
                                while (true) {
                                    int[] iArr3 = GfxProfileApplier.c;
                                    if (i9 < 3) {
                                        if (i8 == iArr3[i9]) {
                                            s20Var.b[i9] = true;
                                        }
                                        i9++;
                                    }
                                }
                            }
                        }
                    } catch (RuntimeException unused) {
                    }
                    int i10 = Build.VERSION.SDK_INT;
                    s20Var.c = i10 >= 33;
                    s20Var.d = i10 >= 31;
                    s20Var.e = i10 >= 31;
                    s20Var.f = !GfxProfileApplier.j("ro.gfx.driver.0").isEmpty();
                    if (i10 >= 29 && "true".equals(GfxProfileApplier.j("ro.gfx.angle.supported"))) {
                        z = true;
                    }
                    s20Var.g = z;
                }
                q20Var.e.post(new a5(9, q20Var, GfxProfileApplier.o(q20Var.a), s20Var));
                return;
            case 3:
                GameLaunchSheet gameLaunchSheet = (GameLaunchSheet) this.i;
                boolean z8 = this.j;
                GameEntry f00Var = (GameEntry) this.k;
                gameLaunchSheet.d();
                if (z8) {
                    if (gameLaunchSheet.getContext() instanceof Activity) {
                        GameSpaceActivity.E((Activity) gameLaunchSheet.getContext(), f00Var != null ? f00Var.a : null);
                        return;
                    }
                    return;
                }
                String string = gameLaunchSheet.getContext().getString(com.example.R.string.gl_mm_opening_fmt, f00Var == null ? "" : f00Var.b);
                gameLaunchSheet.n.setImageResource(com.example.R.drawable.ic_sports_esports);
                gameLaunchSheet.m.setText(string);
                View view = gameLaunchSheet.l;
                view.animate().cancel();
                view.setTranslationY(gameLaunchSheet.h * (-12.0f));
                view.animate().alpha(1.0f).translationY(0.0f).setDuration(350L).setInterpolator(AnimInterpolators.a).start();
                if (f00Var == null || !(gameLaunchSheet.getContext() instanceof Activity) || (launchIntentForPackage = (packageManager = (activity = (Activity) gameLaunchSheet.getContext()).getPackageManager()).getLaunchIntentForPackage(f00Var.a)) == null) {
                    return;
                }
                ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(launchIntentForPackage, 0);
                if (resolveInfoResolveActivity == null || (activityInfo = resolveInfoResolveActivity.activityInfo) == null) {
                    i = 0;
                } else {
                    int i11 = activityInfo.screenOrientation;
                    if (i11 == 0) {
                        i = 1;
                    } else if (i11 == 1) {
                        i = 2;
                    } else if (i11 == 11) {
                        i = 1;
                    } else if (i11 != 12) {
                        switch (i11) {
                            case 6:
                            case 8:
                                i = 1;
                                break;
                            case 7:
                            case 9:
                                i = 2;
                                break;
                            default:
                                i = 0;
                                break;
                        }
                    } else {
                        i = 2;
                    }
                }
                launchIntentForPackage.addFlags(268435456);
                try {
                    activity.startActivity(launchIntentForPackage);
                } catch (ActivityNotFoundException | SecurityException unused2) {
                    return;
                }
                if (Settings.canDrawOverlays(activity)) {
                    Context contextN = ee2.n(activity.getApplicationContext());
                    Configuration configuration = new Configuration();
                    configuration.uiMode = 32;
                    int i12 = Build.VERSION.SDK_INT;
                    if (i12 < 33) {
                        configuration.setLocales(contextN.getResources().getConfiguration().getLocales());
                    }
                    Context contextCreateConfigurationContext = contextN.createConfigurationContext(configuration);
                    String str3 = f00Var.b;
                    WindowManager windowManager = (WindowManager) contextCreateConfigurationContext.getSystemService("window");
                    if (windowManager == null) {
                        return;
                    }
                    WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 2038, 16778008, -3);
                    layoutParams.gravity = 8388659;
                    if (i12 >= 28) {
                        layoutParams.layoutInDisplayCutoutMode = i12 < 30 ? 1 : 3;
                    }
                    if (i12 >= 30) {
                        layoutParams.setFitInsetsTypes(0);
                    }
                    s80[] s80VarArr = new s80[1];
                    s80 s80Var = new s80(contextCreateConfigurationContext, str3, i, new b4(windowManager, i3, s80VarArr));
                    s80VarArr[0] = s80Var;
                    try {
                        windowManager.addView(s80Var, layoutParams);
                    } catch (RuntimeException unused3) {
                        return;
                    }
                    s80 s80Var2 = s80VarArr[0];
                    s80Var2.postDelayed(s80Var2.O, 2500L);
                    s80Var2.e();
                    return;
                }
                return;
            case 4:
                UsbOtgManager ak0Var = (UsbOtgManager) this.i;
                boolean z9 = this.j;
                String str4 = (String) this.k;
                ak0Var.getClass();
                ak0Var.b(z9 ? 5 : 3, str4, !z9);
                return;
            case 5:
                ((OverlayPanelController) this.i).A(this.j, (Bitmap) this.k);
                return;
            case 6:
                final TextureSheet q31Var = (TextureSheet) this.i;
                boolean z10 = this.j;
                Context context = (Context) this.k;
                Activity activity2 = q31Var.a;
                if (z10) {
                    final GfxDeviceCapabilities u20VarO = GfxProfileApplier.o(context);
                    final int i13 = z ? 1 : 0;
                    activity2.runOnUiThread(new Runnable() { // from class: n31
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i14 = i13;
                            GfxDeviceCapabilities u20Var2 = u20VarO;
                            TextureSheet q31Var2 = q31Var;
                            switch (i14) {
                                case 0:
                                    q31Var2.i(u20Var2);
                                    break;
                                default:
                                    q31Var2.i(u20Var2);
                                    break;
                            }
                        }
                    });
                }
                final GfxDeviceCapabilities u20VarQ = GfxProfileApplier.q();
                PrivilegeManager v1VarE = PrivilegeManager.e(context);
                SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("zayon_mr_caps", 0);
                String strP = GfxProfileApplier.p(context);
                if (v1VarE.n() != null && !strP.equals(sharedPreferences.getString("sat_key", ""))) {
                    iu iuVarL = v1VarE.l(ZyCore.ovCmd(21, 0, 0, 0, null, null));
                    if (iuVarL.b != -1) {
                        String str5 = iuVarL.a;
                        sharedPreferences.edit().putString("sat_key", strP).putBoolean("sat", (!str5.contains("Parcel(") || str5.contains("Error") || str5.contains("not permitted")) ? false : true).apply();
                    }
                }
                if (sharedPreferences.getString("sat_key", "").equals(strP) && sharedPreferences.getBoolean("sat", false)) {
                    z2 = true;
                }
                u20VarQ.b = z2;
                activity2.runOnUiThread(new Runnable() { // from class: n31
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i14 = i4;
                        GfxDeviceCapabilities u20Var2 = u20VarQ;
                        TextureSheet q31Var2 = q31Var;
                        switch (i14) {
                            case 0:
                                q31Var2.i(u20Var2);
                                break;
                            default:
                                q31Var2.i(u20Var2);
                                break;
                        }
                    }
                });
                return;
            default:
                r41 r41Var = (r41) this.i;
                boolean z11 = this.j;
                String[] strArr = (String[]) this.k;
                if (r41Var.p) {
                    return;
                }
                if (!z11) {
                    r41Var.c();
                    return;
                }
                if (r41Var.c.d() && r41Var.e(strArr)) {
                    ShellProcessHandle cc1Var = r41Var.g;
                    if (cc1Var == null || !cc1Var.alive()) {
                        synchronized (r41Var) {
                            if (!r41Var.p && !r41Var.k) {
                                if (r41Var.G == null) {
                                    r41Var.G = r41.a(r41Var.c, r41Var.a.getPackageName());
                                }
                                String str6 = r41Var.G;
                                if (str6 == null) {
                                    return;
                                }
                                String str7 = "CLASSPATH=" + str6 + d60.f("7a220f33d84a1c35f11ec4089f5d86f1a5dec1c996d3b1a42c84579f468f7f785f0d2b4c127926142634e238f700f31cc4f6bdb3") + r41Var.a.getApplicationInfo().nativeLibraryDir + " " + r41.H;
                                int i14 = r41Var.h + 1;
                                r41Var.h = i14;
                                int[] iArr4 = {-1};
                                r41Var.j = SystemClock.uptimeMillis();
                                try {
                                    r41Var.g = r41Var.c.p(str7, new i1(23, iArr4), new c5(r41Var, i14, iArr4, i2));
                                    break;
                                } catch (Exception unused3) {
                                    r41Var.g = null;
                                    break;
                                }
                            }
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }
}
