package com.example.ui.zayon;

import android.animation.ValueAnimator;
import android.app.usage.UsageEvents;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.display.DisplayManager;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import com.example.MainActivity;
import com.example.R;
import com.zayon.optimize.overlay.OverlayService;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/dl0.smali */
public final class OverlayPanelController {
    public static final LinearInterpolator A1 = new LinearInterpolator();
    public WindowManager.LayoutParams A;
    public qt0 A0;
    public boolean B;
    public rt0 B0;
    public float C;
    public tt0 C0;
    public float D;
    public boolean D0;
    public String E;
    public boolean E0;
    public float F;
    public boolean F0;
    public float G;
    public long G0;
    public final float[] H;
    public final dk0 H0;
    public ValueAnimator I;
    public final dk0 I0;
    public final ArrayList J;
    public boolean J0;
    public int K;
    public boolean K0;
    public float L;
    public Boolean L0;
    public volatile boolean M;
    public vc M0;
    public final dk0 N;
    public ai0 N0;
    public final vk0 O;
    public NetworkPingMonitor O0;
    public final dk0 P;
    public boolean P0;
    public final HashSet Q;
    public boolean Q0;
    public float R;
    public RamCleanResult R0;
    public float S;
    public RamCleanEffectView S0;
    public boolean T;
    public OverlayResolutionView T0;
    public boolean U;
    public WindowManager.LayoutParams U0;
    public boolean V;
    public boolean V0;
    public long W;
    public int W0;
    public OverlayToastView X;
    public int[] X0;
    public boolean Y;
    public final OverlayPanelTicker Y0;
    public boolean Z;
    public final Context a;
    public boolean a0;
    public final String b;
    public Uri b0;
    public boolean b1;
    public final z21 c;
    public fw0 c0;
    public final g7 c1;
    public View d0;
    public final xk0 d1;
    public boolean e;
    public Bitmap e0;
    public boolean e1;
    public final dk0 f0;
    public long f1;
    public long g;
    public final dk0 g0;
    public ForegroundAppWatcher g1;
    public long h;
    public t00 h0;
    public boolean h1;
    public final WindowManager i;
    public v10 i0;
    public boolean i1;
    public final OverlayTheme j;
    public yf0 j0;
    public boolean j1;
    public final gp3 k;
    public ok k0;
    public final cg0 k1;
    public final Handler l;
    public mk l0;
    public final ExecutorService l1;
    public final ExecutorService m;
    public nk m0;
    public volatile boolean m1;
    public final NotificationBlocker notificationBlocker;
    public Bitmap n0;
    public final OverlayPanelTicker n1;
    public final BatterySaver batterySaver;
    public boolean o0;
    public final OverlayPanelTicker o1;
    public final ShowTouchesHelper showTouches;
    public ic0 p0;
    public final OverlayPanelTicker p1;
    public final NetworkOptimizer network;
    public kc0 q0;
    public final ExecutorService q1;
    public final AudioManager r;
    public final fr[] r0;
    public mx r1;
    public final r41 s;
    public gr s0;
    public ik s1;
    public hs0 t0;
    public volatile boolean t1;
    public EdgeDockGuideView u;
    public ml0 u0;
    public volatile boolean u1;
    public WindowManager.LayoutParams v;
    public int v0;
    public int v1;
    public ec w;
    public HeatMonitor w0;
    public int w1;
    public WindowManager.LayoutParams x;
    public e40 x0;
    public int x1;
    public OverlayLogoEffectView y;
    public ThermalToastView y0;
    public int y1;
    public OverlayPanelView z;
    public final OverlayResolutionBridge z0;
    public final OverlayPanelTicker z1;
    public final long d = System.currentTimeMillis();
    public boolean f = true;

    public OverlayPanelController(OverlayService overlayService, String str, z21 z21Var) {
        int i = 1;
        Handler handler = new Handler(Looper.getMainLooper());
        this.l = handler;
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        this.m = executorServiceNewSingleThreadExecutor;
        this.F = 64.0f;
        this.G = 1.0f;
        this.H = new float[10];
        this.J = new ArrayList();
        this.K = -1;
        this.L = -1.0f;
        this.N = new dk0(this, 16);
        this.O = new vk0(this);
        this.P = new dk0(this, 17);
        this.Q = new HashSet();
        this.f0 = new dk0(this, 18);
        this.g0 = new dk0(this, 19);
        this.r0 = new fr[3];
        this.v0 = -1;
        this.z0 = new OverlayResolutionBridge(this);
        this.H0 = new dk0(this, 20);
        int i2 = 0;
        this.I0 = new dk0(this, i2);
        this.Y0 = new OverlayPanelTicker(this, i2);
        this.c1 = new g7(5, this);
        this.d1 = new xk0(this, handler);
        this.e1 = true;
        this.f1 = Long.MAX_VALUE;
        this.k1 = new cg0(i, this);
        this.l1 = Executors.newSingleThreadExecutor();
        this.n1 = new OverlayPanelTicker(this, i);
        this.o1 = new OverlayPanelTicker(this, 2);
        this.p1 = new OverlayPanelTicker(this, 3);
        this.q1 = Executors.newSingleThreadExecutor();
        this.v1 = -1;
        this.w1 = -1;
        this.z1 = new OverlayPanelTicker(this, 4);
        int iF = fa3.f(overlayService);
        Context themedContext = iF != 0 ? new HueShiftContextWrapper(overlayService, HueShiftContextWrapper.e[iF], HueShiftContextWrapper.f[iF]) : overlayService;
        this.a = themedContext;
        this.b = str;
        this.c = z21Var;
        this.i = (WindowManager) themedContext.getSystemService("window");
        this.r = (AudioManager) themedContext.getSystemService("audio");
        this.j = new OverlayTheme(themedContext);
        gp3 gp3Var = new gp3(themedContext, 9);
        SharedPreferences sharedPreferences = (SharedPreferences) gp3Var.i;
        this.k = gp3Var;
        this.notificationBlocker = new NotificationBlocker(themedContext);
        this.batterySaver = new BatterySaver(themedContext);
        this.showTouches = new ShowTouchesHelper(themedContext);
        this.network = new NetworkOptimizer(themedContext, new OverlayDnsFailureCallback(this));
        this.C = sharedPreferences.getFloat("ball_x", 28.0f);
        this.D = sharedPreferences.getFloat("ball_y", 250.0f);
        this.E = sharedPreferences.getString("ball_dock", "");
        dy2 dy2VarF = gp3Var.F();
        this.F = (dy2VarF.a * 64.0f) / 100.0f;
        this.G = dy2VarF.b / 100.0f;
        this.s = new r41(themedContext, executorServiceNewSingleThreadExecutor, gp3Var.n0(), gp3Var.J());
    }

    public static void R(WindowManager.LayoutParams layoutParams, boolean z) {
        if (z) {
            layoutParams.flags &= -17;
        } else {
            layoutParams.flags |= 16;
        }
    }

    public static float x(float f, float f2, float f3) {
        return pj.w(f2, f, f3, f);
    }

    public final void A(boolean z, Bitmap bitmap) {
        if (this.M) {
            if (bitmap != null) {
                bitmap.recycle();
                return;
            }
            return;
        }
        t00 t00Var = this.h0;
        if (t00Var != null && t00Var.l) {
            t00Var.l = false;
            t00Var.a();
        }
        v10 v10Var = this.i0;
        if (v10Var != null && v10Var.j) {
            v10Var.j = false;
            u10 u10Var = v10Var.f;
            if (u10Var != null) {
                u10Var.setVisibility(0);
            }
        }
        mk mkVar = this.l0;
        if (mkVar != null && this.m0 == null && !this.o0) {
            mkVar.c(false);
        }
        kc0 kc0Var = this.q0;
        if (kc0Var != null) {
            kc0Var.d(false);
        }
        for (fr frVar : this.r0) {
            if (frVar != null) {
                frVar.g = false;
                frVar.a();
            }
        }
        if (this.f) {
            this.w.setVisibility(0);
            R(this.x, true);
            f0(this.w, this.x);
        }
        if (!z) {
            if (bitmap != null) {
                bitmap.recycle();
            }
            this.a0 = true;
            X(2, this.a.getString(com.example.R.string.hd_screenshot_fail));
            xm.i(this.a, new long[]{0, 40});
            return;
        }
        if (!this.f) {
            if (bitmap != null) {
                bitmap.recycle();
            }
            this.Y = true;
            y();
            return;
        }
        Context context = this.a;
        Handler handler = this.l;
        float[] fArr = this.H;
        float f = (fArr[2] / 2.0f) + fArr[0];
        OverlayTheme theme = this.j;
        float f2 = theme.e;
        float f3 = f * f2;
        float f4 = ((fArr[3] / 2.0f) + fArr[1]) * f2;
        boolean z2 = "left".equals(this.E) || "right".equals(this.E);
        this.e0 = bitmap;
        fw0 fw0Var = new fw0(this.j, f3, f4, !z2, bitmap, new OverlayDnsFailureCallback(this));
        this.c0 = fw0Var;
        try {
            b(fw0Var, H(theme.f, theme.g, false));
            if (!z2) {
                this.w.setAlpha(0.0f);
                handler.postDelayed(this.f0, 500L);
            }
            RectF rectF = new RectF();
            this.c0.a(rectF);
            View view = new View(context);
            view.setOnClickListener(new d1(7, this));
            WindowManager.LayoutParams layoutParamsH = H(Math.round(rectF.width()), Math.round(rectF.height()), true);
            layoutParamsH.x = Math.round(rectF.left);
            layoutParamsH.y = Math.round(rectF.top);
            try {
                b(view, layoutParamsH);
                this.d0 = view;
            } catch (RuntimeException unused) {
            }
            xm.i(context, new long[]{0, 10, 40, 10, 40, 18});
            handler.postDelayed(this.g0, 560L);
        } catch (RuntimeException unused2) {
            this.c0 = null;
            this.Y = true;
            y();
        }
    }

    public final void B(int i) {
        if (this.s0 == null && !this.M && this.f) {
            OverlayControlConfig controlConfig = this.k.b(i);
            boolean zD = this.s.c.d();
            boolean z = controlConfig.b;
            if (z || zD) {
                controlConfig.b = !z;
                this.k.V(controlConfig);
                fr frVar = this.r0[controlConfig.a];
                if (frVar != null) {
                    frVar.g(Z(controlConfig));
                }
                J(controlConfig);
            }
            if (!z) {
                F(controlConfig, zD, null);
                return;
            }
            OverlayPanelView panelView = this.z;
            if (panelView != null) {
                panelView.l[i] = false;
                panelView.G.invalidate();
                this.z.n(2, this.a.getString(i == 0 ? com.example.R.string.hd_drag_off : com.example.R.string.hd_stable_aim_off));
            }
        }
    }

    public final void C() {
        OverlayPanelView panelView = this.z;
        if (panelView == null) {
            return;
        }
        int i = this.j.g;
        WindowManager.LayoutParams layoutParams = this.A;
        if (layoutParams.height != i) {
            layoutParams.height = i;
            f0(panelView, layoutParams);
        }
    }

    public final void D() {
        if (this.M) {
            return;
        }
        this.e = true;
        if (this.f) {
            r41 r41Var = this.s;
            if (!r41Var.o) {
                r41Var.o = true;
                r41Var.d();
            }
            OverlayLogoEffectView logoEffectView = this.y;
            if (logoEffectView != null) {
                this.y = null;
                this.w.setVisibility(0);
                R(this.x, true);
                String str = this.E;
                this.E = "";
                d(d0());
                f0(this.w, this.x);
                this.w.post(new ik0(this, 0, logoEffectView));
                if (!"".equals(str)) {
                    this.E = str;
                    c(d0());
                }
            } else {
                this.w.setVisibility(0);
                R(this.x, true);
                d(d0());
            }
            t00 t00Var = this.h0;
            if (t00Var != null && !t00Var.k) {
                t00Var.k = true;
                t00Var.f();
            }
            mk mkVar = this.l0;
            if (mkVar != null && !mkVar.g) {
                mkVar.g = true;
                mkVar.b();
            }
            kc0 kc0Var = this.q0;
            if (kc0Var != null && !kc0Var.a) {
                kc0Var.a = true;
                kc0Var.b();
            }
            for (fr frVar : this.r0) {
                if (frVar != null && !frVar.e) {
                    frVar.e = true;
                    frVar.e();
                }
            }
            v10 v10Var = this.i0;
            if (v10Var != null && !v10Var.i) {
                v10Var.i = true;
                v10Var.d();
            }
            HeatMonitor d40Var = this.w0;
            if (d40Var == null || d40Var.f) {
                return;
            }
            d40Var.f = true;
            d40Var.k = 0;
            d40Var.c();
        }
    }

    public final void E() {
        z();
        t00 t00Var = this.h0;
        if (t00Var != null) {
            OverlayTheme theme = t00Var.a;
            a91 a91Var = t00Var.c;
            if (t00Var.e != null) {
                float f = theme.e;
                t00Var.f.e(f);
                WindowManager.LayoutParams layoutParams = t00Var.g;
                int iMax = Math.max(Math.round(theme.b * 48.0f), Math.round(theme.e * 36.0f));
                layoutParams.height = iMax;
                layoutParams.width = iMax;
                WindowManager.LayoutParams layoutParams2 = t00Var.h;
                wf0 wf0Var = t00Var.f;
                layoutParams2.width = Math.max(1, (int) Math.ceil(wf0Var.a(wf0Var.E) * wf0Var.i));
                t00Var.h.height = Math.round(36.0f * f);
                t00Var.e.invalidate();
                t00Var.e(((SharedPreferences) a91Var.i).getFloat("x", 24.0f) * f, ((SharedPreferences) a91Var.i).getFloat("y", 16.0f) * f);
                t00Var.h();
            }
        }
        v10 v10Var = this.i0;
        if (v10Var != null) {
            SharedPreferences sharedPreferences = v10Var.d;
            OverlayTheme activeTheme = v10Var.a;
            u10 u10Var = v10Var.f;
            if (u10Var != null) {
                u10Var.c();
                WindowManager.LayoutParams layoutParams3 = v10Var.g;
                u10 u10Var2 = v10Var.f;
                float f2 = u10Var2.S.a.e;
                layoutParams3.width = Math.round((f2 * 41.0f) + (49.0f * f2) + u10Var2.C);
                v10Var.g.height = Math.round(activeTheme.e * 44.0f);
                v10Var.c(sharedPreferences.getFloat("x", 24.0f) * activeTheme.e, sharedPreferences.getFloat("y", v10Var.a()) * activeTheme.e);
                u10 u10Var3 = v10Var.f;
                if (u10Var3 != null) {
                    try {
                        v10Var.b.updateViewLayout(u10Var3, v10Var.g);
                    } catch (RuntimeException unused) {
                    }
                }
            }
        }
        mk mkVar = this.l0;
        if (mkVar != null && mkVar.e != null) {
            mkVar.b();
        }
        kc0 kc0Var = this.q0;
        if (kc0Var != null && !((ArrayList) kc0Var.h).isEmpty()) {
            kc0Var.c();
            kc0Var.b();
        }
        int i = 0;
        while (true) {
            fr[] frVarArr = this.r0;
            if (i >= frVarArr.length) {
                break;
            }
            fr frVar = frVarArr[i];
            if (frVar != null) {
                if (frVar.d != null) {
                    frVar.f();
                    frVar.e();
                }
                J(this.k.b(i));
            }
            i++;
        }
        EdgeDockGuideView g51Var = this.u;
        OverlayTheme panelTheme = this.j;
        if (g51Var != null) {
            g51Var.b();
            WindowManager.LayoutParams layoutParams4 = this.v;
            layoutParams4.width = panelTheme.f;
            layoutParams4.height = panelTheme.g;
            f0(this.u, layoutParams4);
        }
        g();
        OverlayLogoEffectView logoEffectView = this.y;
        if (logoEffectView != null) {
            float f3 = this.C;
            float f4 = this.F / 2.0f;
            float f5 = f3 + f4;
            float f6 = f4 + this.D;
            logoEffectView.q = f5;
            logoEffectView.r = f6;
            logoEffectView.invalidate();
        }
        if (this.w != null) {
            d(d0());
        }
        OverlayPanelView panelView = this.z;
        if (panelView != null) {
            panelView.j();
            WindowManager.LayoutParams layoutParams5 = this.A;
            layoutParams5.width = panelTheme.f;
            layoutParams5.height = panelTheme.g;
            f0(this.z, layoutParams5);
            this.z.setPivotX(panelTheme.f / 2.0f);
        }
    }

    public final void F(OverlayControlConfig controlConfig, boolean z, TouchSensitivityState touchState) {
        if (this.z != null) {
            this.l.removeCallbacks(this.z1);
            M(this.z);
            this.z = null;
            this.B = false;
            g0(false);
        }
        hu3 hu3Var = new hu3(this, touchState, false);
        OverlayTheme theme = this.j;
        gr grVar = new gr(theme, controlConfig, z, hu3Var);
        if (!a(grVar, H(theme.f, theme.g, true))) {
            S();
            return;
        }
        this.s0 = grVar;
        for (fr frVar : this.r0) {
            if (frVar != null && !frVar.f) {
                frVar.f = true;
                frVar.e();
            }
        }
    }

    public final void G() {
        Q(false);
        Context context = this.a;
        Intent intent = new Intent(context, (Class<?>) MainActivity.class);
        intent.addFlags(872415232);
        intent.putExtra("com.zayon.optimize.OPEN_PAIR", true);
        try {
            context.startActivity(intent);
        } catch (RuntimeException unused) {
        }
    }

    public final WindowManager.LayoutParams H(int i, int i2, boolean z) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(i, i2, 2038, !z ? 16778040 : 16778024, -3);
        layoutParams.gravity = 8388659;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 30) {
            layoutParams.layoutInDisplayCutoutMode = 3;
            layoutParams.setFitInsetsTypes(0);
        } else if (i3 >= 28) {
            layoutParams.layoutInDisplayCutoutMode = 1;
        }
        float f = this.L;
        if (f >= 0.0f) {
            layoutParams.screenBrightness = f;
        }
        if (!z) {
            layoutParams.alpha = 0.8f;
        }
        return layoutParams;
    }

    public final void I() {
        float f = this.C;
        float f2 = this.F / 2.0f;
        float f3 = f + f2;
        float f4 = f2 + this.D;
        OverlayDnsFailureCallback failureCallback = new OverlayDnsFailureCallback(this);
        OverlayTheme theme = this.j;
        this.y = new OverlayLogoEffectView(theme, f3, f4, failureCallback);
        if (!a(this.y, H(theme.f, theme.g, false))) {
            this.y = null;
            D();
            return;
        }
        OverlayLogoEffectView logoEffectView = this.y;
        logoEffectView.getClass();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 3200.0f);
        logoEffectView.t = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(3200L);
        logoEffectView.t.setInterpolator(new LinearInterpolator());
        logoEffectView.t.addUpdateListener(new x5(14, logoEffectView));
        logoEffectView.t.addListener(new v2(logoEffectView, 2));
        logoEffectView.t.start();
    }

    public final void J(OverlayControlConfig controlConfig) {
        OverlayTheme theme = this.j;
        float fB = fr.b(theme, controlConfig);
        float fC = fr.c(theme, controlConfig);
        r41 r41Var = this.s;
        r41Var.getClass();
        int i = controlConfig.a;
        if (i == 2) {
            r41Var.C = controlConfig.a();
            r41Var.D = fB;
            r41Var.E = fC;
        } else {
            r41Var.z[i] = controlConfig.a();
            r41Var.A[i] = fB;
            r41Var.B[i] = fC;
        }
        r41Var.d();
    }

    public final cl0 K() {
        cl0 cl0Var = new cl0();
        UsageStatsManager usageStatsManager = (UsageStatsManager) this.a.getSystemService("usagestats");
        if (usageStatsManager != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = this.g;
            long j2 = 0;
            long j3 = this.d;
            long jMax = Math.max(j3, j == 0 ? j3 : j - 1000);
            this.g = jCurrentTimeMillis;
            try {
                UsageEvents usageEventsQueryEvents = usageStatsManager.queryEvents(jMax, jCurrentTimeMillis);
                UsageEvents.Event event = new UsageEvents.Event();
                while (usageEventsQueryEvents.hasNextEvent()) {
                    usageEventsQueryEvents.getNextEvent(event);
                    int eventType = event.getEventType();
                    String packageName = event.getPackageName();
                    long timeStamp = event.getTimeStamp();
                    String str = this.b;
                    if (eventType == 1) {
                        if (timeStamp >= j2) {
                            cl0Var.b = packageName;
                            j2 = timeStamp;
                        }
                        if (packageName.equals(str)) {
                            this.e1 = true;
                            this.f1 = Long.MAX_VALUE;
                        } else if (this.e1) {
                            this.e1 = false;
                            this.f1 = timeStamp;
                        }
                    } else if (eventType == 24 && packageName.equals(str) && !this.e1 && timeStamp >= this.f1) {
                        cl0Var.a = true;
                    }
                }
            } catch (RuntimeException unused) {
            }
        }
        return cl0Var;
    }

    public final void L() {
        String str = fd0.a;
        int i = 0;
        int i2 = this.a.getApplicationContext().getSharedPreferences("zayon_overlay", 0).getInt("map_rev", 0);
        int i3 = this.v0;
        if (i2 == i3) {
            return;
        }
        boolean z = i3 < 0;
        this.v0 = i2;
        if (z) {
            return;
        }
        gp3 gp3Var = this.k;
        TouchSensitivityState touchState = gp3Var.n0();
        r41 r41Var = this.s;
        r41Var.e = touchState;
        r41Var.d();
        ArrayList arrayListJ = gp3Var.J();
        kc0 kc0Var = this.q0;
        if (kc0Var != null) {
            int I = gp3Var.I();
            ArrayList arrayList = (ArrayList) kc0Var.g;
            arrayList.clear();
            arrayList.addAll(arrayListJ);
            kc0Var.d = I;
            kc0Var.c();
            kc0Var.b();
        }
        ArrayList arrayList2 = r41Var.f;
        arrayList2.clear();
        arrayList2.addAll(arrayListJ);
        r41Var.d();
        while (true) {
            fr[] frVarArr = this.r0;
            if (i >= frVarArr.length) {
                break;
            }
            OverlayControlConfig controlConfig = gp3Var.b(i);
            fr frVar = frVarArr[i];
            if (frVar != null) {
                frVar.g(Z(controlConfig));
            }
            J(controlConfig);
            i++;
        }
        ok okVar = this.k0;
        if (okVar != null) {
            okVar.c();
            mk mkVar = this.l0;
            if (mkVar != null) {
                mkVar.b();
            }
        }
    }

    public final void M(View view) {
        if (view == null) {
            return;
        }
        HashSet hashSet = this.Q;
        if (hashSet.remove(view)) {
            boolean z = !hashSet.isEmpty();
            r41 r41Var = this.s;
            if (r41Var.n != z) {
                r41Var.n = z;
                r41Var.d();
            }
        }
        try {
            this.i.removeViewImmediate(view);
        } catch (RuntimeException unused) {
        }
    }

    public final void N() {
        ThermalToastView thermalToast = this.y0;
        if (thermalToast == null) {
            return;
        }
        M(thermalToast);
        this.y0 = null;
    }

    public final void O() {
        rt0 rt0Var = this.B0;
        if (rt0Var == null) {
            return;
        }
        M(rt0Var);
        this.B0 = null;
    }

    public final void P() {
        Handler handler = this.l;
        OverlayPanelTicker hideTimeoutTicker = this.o1;
        handler.removeCallbacks(hideTimeoutTicker);
        if (this.f) {
            return;
        }
        handler.postDelayed(hideTimeoutTicker, Math.max(0L, 480000 - (System.currentTimeMillis() - this.h)));
    }

    public final void Q(boolean z) {
        if (z == this.f) {
            return;
        }
        this.f = z;
        int i = 0;
        if (z && this.h > 0) {
            Context context = this.a;
            long jCurrentTimeMillis = System.currentTimeMillis() - this.h;
            synchronized (OverlayStopLog.class) {
                SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("zayon_stop_log", 0);
                if (sharedPreferences.getLong("live_at", 0L) != 0 && jCurrentTimeMillis > sharedPreferences.getLong("hidden", 0L)) {
                    sharedPreferences.edit().putLong("hidden", jCurrentTimeMillis).apply();
                }
            }
        }
        t00 t00Var = this.h0;
        if (t00Var != null) {
            boolean z2 = z && this.e;
            if (z2 != t00Var.k) {
                t00Var.k = z2;
                t00Var.f();
            }
        }
        mk mkVar = this.l0;
        if (mkVar != null) {
            boolean z3 = z && this.e;
            if (z3 != mkVar.g) {
                mkVar.g = z3;
                mkVar.b();
            }
        }
        kc0 kc0Var = this.q0;
        if (kc0Var != null) {
            boolean z4 = z && this.e;
            if (z4 != kc0Var.a) {
                kc0Var.a = z4;
                kc0Var.b();
            }
        }
        for (fr frVar : this.r0) {
            if (frVar != null) {
                boolean shouldEnable = z && this.e;
                if (shouldEnable != frVar.e) {
                    frVar.e = shouldEnable;
                    frVar.e();
                }
            }
        }
        r41 r41Var = this.s;
        boolean z6 = z && this.e;
        if (r41Var.o != z6) {
            r41Var.o = z6;
            r41Var.d();
        }
        v10 v10Var = this.i0;
        if (v10Var != null) {
            boolean z8 = z && this.e;
            if (z8 != v10Var.i) {
                v10Var.i = z8;
                v10Var.d();
            }
        }
        HeatMonitor d40Var = this.w0;
        if (d40Var != null) {
            boolean z9 = z && this.e;
            if (z9 != d40Var.f) {
                d40Var.f = z9;
                if (z9) {
                    d40Var.k = 0;
                }
                d40Var.c();
            }
        }
        if (!z) {
            this.l.removeCallbacks(this.g0);
            this.a0 = true;
            v();
            n();
            l();
            h();
            m();
            k();
            i();
            hs0 hs0Var = this.t0;
            if (hs0Var != null) {
                M(hs0Var);
                this.t0 = null;
                S();
            }
            ml0 ml0Var = this.u0;
            if (ml0Var != null) {
                M(ml0Var);
                this.u0 = null;
                S();
            }
            j();
            N();
            o();
            tt0 tt0Var = this.C0;
            if (tt0Var != null) {
                M(tt0Var);
                this.C0 = null;
            }
            if (this.B0 != null) {
                O();
                this.F0 = true;
            }
            this.l.removeCallbacks(this.I0);
            t(false);
            s(false);
        } else if (this.F0) {
            this.l.postDelayed(this.I0, 600L);
        }
        if (!this.M) {
            this.m.execute(new lk0(this, z, i));
        }
        this.l.removeCallbacks(this.n1);
        if (!z) {
            this.l.postDelayed(this.n1, 3000L);
        }
        if (z) {
            if (this.e) {
                f();
                L();
                this.w.setVisibility(0);
                R(this.x, true);
                d(d0());
                return;
            }
            return;
        }
        this.h = System.currentTimeMillis();
        OverlayLogoEffectView logoEffectView = this.y;
        if (logoEffectView != null) {
            ValueAnimator valueAnimator = logoEffectView.t;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                logoEffectView.t.removeAllUpdateListeners();
                logoEffectView.t.cancel();
            }
            M(this.y);
            this.y = null;
            this.e = true;
        }
        if (this.z != null) {
            this.l.removeCallbacks(this.z1);
            g0(false);
            M(this.z);
            this.z = null;
            this.B = false;
        }
        this.U = false;
        EdgeDockGuideView g51Var = this.u;
        if (g51Var != null) {
            g51Var.animate().cancel();
            this.u.setAlpha(0.0f);
            this.u.setVisibility(4);
            WindowManager.LayoutParams layoutParams = this.v;
            layoutParams.alpha = 0.0f;
            f0(this.u, layoutParams);
        }
        ValueAnimator valueAnimator2 = this.I;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.w.setVisibility(4);
        R(this.x, false);
        d(d0());
    }

    public final void S() {
        if (!this.M && this.f && this.z == null) {
            this.w.setAlpha(this.H[8]);
            this.w.setVisibility(0);
            R(this.x, true);
            f0(this.w, this.x);
        }
    }

    public final void T(Bitmap bitmap) {
        this.o0 = false;
        if (this.M || this.m0 != null) {
            if (bitmap != null) {
                bitmap.recycle();
                return;
            }
            return;
        }
        nk nkVar = new nk(this.j, this.k0, new nk0(this));
        nkVar.l = bitmap;
        nkVar.invalidate();
        try {
            OverlayTheme theme = this.j;
            b(nkVar, H(theme.f, theme.g, true));
            this.m0 = nkVar;
            this.n0 = bitmap;
            mk mkVar = this.l0;
            lk lkVar = mkVar.e;
            if (lkVar == null) {
                return;
            }
            try {
                mkVar.b.removeViewImmediate(lkVar);
            } catch (RuntimeException unused) {
            }
            mkVar.e = null;
            mkVar.b();
        } catch (RuntimeException unused2) {
            if (bitmap != null) {
                bitmap.recycle();
            }
            S();
        }
    }

    public final void U() {
        OverlayPanelView controlsPanelView;
        int streamMaxVolume;
        if (this.z == null && !this.M && this.f) {
            v();
            OverlayTheme theme = this.j;
            gp3 gp3Var = this.k;
            int[] iArr = new int[12];
            for (int i = 0; i < 12; i++) {
                gp3Var.getClass();
                iArr[i] = i;
            }
            String string = ((SharedPreferences) gp3Var.i).getString("slots", null);
            if (string != null) {
                String[] strArrSplit = string.split(",");
                if (strArrSplit.length == 12) {
                    for (int i2 = 0; i2 < 12; i2++) {
                        try {
                            int i3 = Integer.parseInt(strArrSplit[i2].trim());
                            iu iuVar = (i3 < 0 || i3 >= OverlayFeatureCatalog.c.length) ? null : OverlayFeatureCatalog.c[i3];
                            iArr[i2] = iuVar == null ? -1 : i3;
                        } catch (NumberFormatException unused) {
                            for (int i4 = 0; i4 < 12; i4++) {
                                iArr[i4] = i4;
                            }
                        }
                    }
                }
            }
            OverlayPanelView newPanelView = new OverlayPanelView(theme, iArr, this.k.n0(), this);
            this.z = newPanelView;
            newPanelView.C = q();
            OverlayPanelView volumePanelView = this.z;
            AudioManager audioManager = this.r;
            int iRound = 72;
            if (audioManager != null && (streamMaxVolume = audioManager.getStreamMaxVolume(3)) > 0) {
                iRound = Math.round((audioManager.getStreamVolume(3) * 100.0f) / streamMaxVolume);
            }
            volumePanelView.D = iRound;
            this.z.h = this.notificationBlocker.prefs.getBoolean("on", false);
            this.z.i = this.batterySaver.prefs.getBoolean("on", false);
            OverlayPanelView switchesPanelView = this.z;
            v10 v10Var = this.i0;
            switchesPanelView.j = v10Var != null && v10Var.h;
            int i5 = 0;
            while (true) {
                controlsPanelView = this.z;
                boolean[] zArr = controlsPanelView.l;
                if (i5 >= zArr.length) {
                    break;
                }
                zArr[i5] = this.k.b(i5).b;
                i5++;
            }
            controlsPanelView.m = GfxProfileApplier.n(this.a, this.b).a > 0;
            OverlayPanelView fpsPanelView = this.z;
            int iRound2 = GfxProfileApplier.n(this.a, this.b).a;
            if (iRound2 <= 0) {
                iRound2 = Math.round(this.i.getDefaultDisplay().getRefreshRate());
            }
            fpsPanelView.n = String.valueOf(iRound2);
            this.z.o = this.k.r().c;
            this.z.p = this.showTouches.prefs.getBoolean("on", false);
            OverlayPanelView soundPanelView = this.z;
            soundPanelView.q = this.D0;
            soundPanelView.r = false;
            this.z.j();
            OverlayFpsGaugeView fpsGauge = this.z.F;
            fpsGauge.v = 0.0f;
            fpsGauge.w = 0L;
            fpsGauge.invalidate();
            OverlayTheme activeTheme = this.j;
            WindowManager.LayoutParams layoutParamsH = H(activeTheme.f, activeTheme.g, true);
            this.A = layoutParamsH;
            if (!a(this.z, layoutParamsH)) {
                this.z = null;
                return;
            }
            this.z.setPivotX(this.j.f / 2.0f);
            this.z.setPivotY(0.0f);
            this.w.setVisibility(4);
            R(this.x, false);
            f0(this.w, this.x);
            this.B = false;
            this.l.removeCallbacks(this.z1);
            this.l.post(this.z1);
            g0(true);
        }
    }

    public final void V() {
        O();
        String strA = st0.a(this.a, (int) Math.max(1L, Math.round((SystemClock.elapsedRealtime() - this.G0) / 60000.0d)));
        ok0 ok0Var = new ok0(this);
        OverlayTheme theme = this.j;
        rt0 rt0Var = new rt0(theme, strA, ok0Var);
        float f = theme.b;
        int iRound = Math.round((rt0Var.v + 20.0f) * f);
        WindowManager.LayoutParams layoutParamsH = H(iRound, Math.round(78.0f * f), true);
        layoutParamsH.x = Math.round((theme.f - iRound) / 2.0f);
        layoutParamsH.y = 0;
        if (a(rt0Var, layoutParamsH)) {
            this.B0 = rt0Var;
        }
    }

    public final void W(String str) {
        View view = this.C0;
        if (view != null) {
            M(view);
            this.C0 = null;
        }
        OverlayDnsFailureCallback failureCallback = new OverlayDnsFailureCallback(this);
        OverlayTheme theme = this.j;
        tt0 tt0Var = new tt0(theme, str, failureCallback);
        float f = theme.b;
        int iRound = Math.round(tt0Var.l * f);
        int iRound2 = Math.round((tt0Var.m + 14.0f) * f);
        WindowManager.LayoutParams layoutParamsH = H(iRound, iRound2, false);
        layoutParamsH.x = Math.round((theme.f - iRound) / 2.0f);
        layoutParamsH.y = (theme.g - iRound2) - Math.round(f * 2.0f);
        if (a(tt0Var, layoutParamsH)) {
            this.C0 = tt0Var;
        }
    }

    public final void X(int i, String str) {
        OverlayToastView toastView = this.X;
        if (toastView == null) {
            Context context = this.a;
            OverlayTheme theme = this.j;
            toastView = new OverlayToastView(context, theme);
            toastView.q = new OverlayToastHideRunnable(this, toastView, 0);
            try {
                int iCeil = (int) Math.ceil(theme.c * 100.0f);
                WindowManager.LayoutParams layoutParamsH = H(theme.f, iCeil, false);
                layoutParamsH.y = theme.g - iCeil;
                b(toastView, layoutParamsH);
                this.X = toastView;
            } catch (RuntimeException unused) {
                return;
            }
        }
        toastView.a(i, str);
    }

    public final void Y(boolean z) {
        EdgeDockGuideView g51Var = this.u;
        if (g51Var == null) {
            return;
        }
        g51Var.animate().cancel();
        EdgeDockGuideView g51Var2 = this.u;
        if (!z) {
            g51Var2.animate().alpha(0.0f).setDuration(250L).setInterpolator(AnimInterpolators.h).withEndAction(new dk0(this, 3)).start();
            return;
        }
        hd.d(g51Var2.C);
        g51Var2.B = null;
        g51Var2.A = 0.4f;
        g51Var2.z = 0.4f;
        g51Var2.y = 0.4f;
        g51Var2.invalidate();
        this.u.setVisibility(0);
        WindowManager.LayoutParams layoutParams = this.v;
        if (layoutParams.alpha != 0.8f) {
            layoutParams.alpha = 0.8f;
            f0(this.u, layoutParams);
        }
        this.u.animate().alpha(1.0f).setDuration(250L).setInterpolator(AnimInterpolators.h).start();
    }

    public final OverlayControlConfig Z(OverlayControlConfig controlConfig) {
        if (controlConfig.a != 2) {
            return controlConfig;
        }
        TouchSensitivityState touchState = this.k.n0();
        OverlayControlConfig updatedConfig = controlConfig.a();
        updatedConfig.b = touchState.a && touchState.c == 3;
        return updatedConfig;
    }

    public final boolean a(View view, WindowManager.LayoutParams layoutParams) {
        try {
            b(view, layoutParams);
            return true;
        } catch (RuntimeException unused) {
            return false;
        }
    }

    public final void a0() {
        RamCleanResult cleanResult;
        if (this.P0 && this.Q0 && (cleanResult = this.R0) != null && this.S0 == null) {
            if (this.M || !this.f) {
                this.P0 = false;
                return;
            }
            if (!cleanResult.a) {
                this.P0 = false;
                S();
                X(3, this.a.getString(com.example.R.string.hd_ram_fail));
                return;
            }
            float[] fArrD0 = d0();
            float f = (fArrD0[2] / 2.0f) + fArrD0[0];
            float f2 = this.j.e;
            RamCleanEffectView ramCleanView = new RamCleanEffectView(this.j, cleanResult, f * f2, ((fArrD0[3] / 2.0f) + fArrD0[1]) * f2, new eg2(10, this, cleanResult, false));
            try {
                OverlayTheme theme = this.j;
                b(ramCleanView, H(theme.f, theme.g, false));
                this.S0 = ramCleanView;
                ramCleanView.animator.start();
            } catch (RuntimeException unused) {
                this.P0 = false;
                S();
            }
        }
    }

    public final void b(View view, WindowManager.LayoutParams layoutParams) {
        this.i.addView(view, layoutParams);
        boolean z = (layoutParams.flags & 16) == 0;
        int i = layoutParams.width;
        boolean z2 = i == -1 || i >= this.j.f;
        if (z && z2 && this.Q.add(view)) {
            r41 r41Var = this.s;
            if (r41Var.n) {
                return;
            }
            r41Var.n = true;
            r41Var.d();
        }
    }

    public final void b0() {
        if (this.J0 && this.K0 && this.L0 != null && this.M0 == null) {
            if (this.M || !this.f) {
                this.J0 = false;
                return;
            }
            if (!this.L0.booleanValue()) {
                this.J0 = false;
                S();
                X(3, this.a.getString(com.example.R.string.hd_batt_saver_fail));
                return;
            }
            vc vcVar = new vc(this.j, new pk0(this));
            try {
                OverlayTheme theme = this.j;
                b(vcVar, H(theme.f, theme.g, false));
                this.M0 = vcVar;
                vcVar.w.start();
            } catch (RuntimeException unused) {
                this.J0 = false;
                S();
                X(1, this.a.getString(com.example.R.string.hd_batt_saver_on));
            }
        }
    }

    public final void c(final float[] fArr) {
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        final float[] fArr2 = (float[]) this.H.clone();
        final float[] fArr3 = new float[10];
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 350.0f);
        this.I = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(350L);
        this.I.setInterpolator(A1);
        this.I.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: jk0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float fFloatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                PathInterpolator pathInterpolator = AnimInterpolators.a;
                float interpolation = pathInterpolator.getInterpolation(td1.e(fFloatValue / 350.0f));
                float f = fFloatValue / 300.0f;
                float interpolation2 = pathInterpolator.getInterpolation(td1.e(f));
                PathInterpolator pathInterpolator2 = AnimInterpolators.h;
                float interpolation3 = pathInterpolator2.getInterpolation(td1.e(f));
                float interpolation4 = pathInterpolator2.getInterpolation(td1.e(fFloatValue / 200.0f));
                float[] fArr4 = fArr2;
                float f2 = fArr4[0];
                float[] fArr5 = fArr;
                float fX = OverlayPanelController.x(f2, fArr5[0], interpolation);
                float[] fArr6 = fArr3;
                fArr6[0] = fX;
                fArr6[1] = OverlayPanelController.x(fArr4[1], fArr5[1], interpolation);
                fArr6[2] = OverlayPanelController.x(fArr4[2], fArr5[2], interpolation2);
                fArr6[3] = OverlayPanelController.x(fArr4[3], fArr5[3], interpolation2);
                for (int i = 4; i < 8; i++) {
                    fArr6[i] = OverlayPanelController.x(fArr4[i], fArr5[i], interpolation3);
                }
                fArr6[8] = OverlayPanelController.x(fArr4[8], fArr5[8], interpolation3);
                fArr6[9] = OverlayPanelController.x(fArr4[9], fArr5[9], interpolation4);
                OverlayPanelController.this.d(fArr6);
            }
        });
        this.I.start();
    }

    public final void c0() {
        this.D0 = false;
        this.F0 = false;
        dk0 dk0Var = this.H0;
        Handler handler = this.l;
        handler.removeCallbacks(dk0Var);
        handler.removeCallbacks(this.I0);
        O();
    }

    public final void d(float[] fArr) {
        System.arraycopy(fArr, 0, this.H, 0, 10);
        OverlayTheme theme = this.j;
        float f = theme.e;
        float fMin = fArr[0];
        float fMax = fArr[2] + fMin;
        if ("left".equals(this.E) || "right".equals(this.E)) {
            float f2 = theme.f / f;
            if ("left".equals(this.E)) {
                fMax = Math.max(fMax, 32.0f);
                fMin = 0.0f;
            } else {
                fMin = Math.min(fMin, f2 - 32.0f);
                fMax = Math.max(fMax, f2);
            }
        }
        this.x.x = Math.round(fMin * f);
        this.x.y = Math.round(fArr[1] * f);
        this.x.width = Math.max(1, Math.round((fMax - fMin) * f));
        this.x.height = Math.max(1, Math.round(fArr[3] * f));
        ec ecVar = this.w;
        if (ecVar != null) {
            ecVar.setAlpha(fArr[8]);
            ec ecVar2 = this.w;
            float f3 = (fArr[0] * f) - this.x.x;
            float f4 = fArr[2] * f;
            float f5 = fArr[3] * f;
            float f6 = fArr[4] * f;
            float f7 = fArr[5] * f;
            float f8 = fArr[6] * f;
            float f9 = fArr[7] * f;
            float f10 = fArr[9];
            ecVar2.l = f3;
            ecVar2.m = f4;
            ecVar2.n = f5;
            float[] fArr2 = ecVar2.o;
            fArr2[0] = f6;
            fArr2[1] = f7;
            fArr2[2] = f8;
            fArr2[3] = f9;
            ecVar2.p = f10;
            ecVar2.q = 1.0f - f10;
            ecVar2.invalidate();
            f0(this.w, this.x);
        }
    }

    public final float[] d0() {
        OverlayTheme theme = this.j;
        float f = theme.f / theme.e;
        float f2 = this.F / 2.0f;
        if ("top".equals(this.E)) {
            float f3 = this.C;
            float f4 = this.F;
            return new float[]{f3, -f2, f4, f4, f2, f2, f2, f2, this.G * 0.6f, 1.0f};
        }
        if (!"left".equals(this.E) && !"right".equals(this.E)) {
            float f5 = this.C;
            float f6 = this.D;
            float f7 = this.F;
            return new float[]{f5, f6, f7, f7, f2, f2, f2, f2, this.G, 1.0f};
        }
        boolean zEquals = "left".equals(this.E);
        float f8 = (this.D + f2) - 32.0f;
        float f9 = theme.e;
        float f10 = theme.b * 8.0f;
        float f11 = f8 * f9;
        float f12 = 64.0f * f9;
        float f13 = zEquals ? 0.0f : theme.f - (f9 * 32.0f);
        float f14 = (32.0f * f9) + f13;
        ArrayList arrayList = this.J;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Rect rect = (Rect) arrayList.get(i);
            if ((zEquals ? rect.left <= 0 : rect.right >= theme.f)
                    && rect.right >= f13
                    && rect.left <= f14
                    && f11 + f12 + f10 > rect.top
                    && f11 < rect.bottom + f10) {
                float f15 = (rect.top - f10) - f12;
                float f16 = rect.bottom + f10;
                boolean z = f15 >= 0.0f;
                boolean z2 = f16 + f12 <= ((float) theme.g);
                f11 = (((f12 / 2.0f) + f11 >= ((float) (rect.top + rect.bottom)) / 2.0f || !z) && z2) ? f16 : f15;
            }
        }
        float f17 = f11 / f9;
        float f18 = zEquals ? 4.0f : (f - 4.0f) - 7.0f;
        return new float[]{f18, f17, 7.0f, 64.0f, 3.5f, 3.5f, 3.5f, 3.5f, 0.75f, 0.0f};
    }

    public final Bitmap e() {
        Bitmap bitmapA = hw0.a(this.a);
        if (bitmapA == null) {
            return null;
        }
        try {
            float f = this.j.e;
            int iMax = Math.max(1, Math.round(111.5f * f));
            int iMax2 = Math.max(1, Math.round(194.0f * f));
            int iMin = Math.min(iMax, bitmapA.getWidth());
            int iMin2 = Math.min(iMax2, bitmapA.getHeight());
            return Bitmap.createBitmap(bitmapA, Math.max(0, Math.min(bitmapA.getWidth() - iMin, (bitmapA.getWidth() / 2) - (iMin / 2))), Math.max(0, Math.min(bitmapA.getHeight() - iMin2, (bitmapA.getHeight() / 2) - (iMin2 / 2))), iMin, iMin2);
        } finally {
            bitmapA.recycle();
        }
    }

    public final boolean e0() {
        if (this.g1 != null || this.M || this.b == null) {
            if (this.g1 != null) {
                return true;
            }
        } else if (PrivilegeManager.e(this.a).n() != null) {
            boolean z = this.i1;
            this.g1 = new ForegroundAppWatcher(this.a, this.b, z ? Math.max(System.currentTimeMillis(), this.d + 5000) : this.d, z, this.j1, new ku0(this));
            this.l.removeCallbacks(this.p1);
            ForegroundAppWatcher appWatcher = this.g1;
            long jMax = Math.max(0L, appWatcher.f - 5000);
            Thread thread = new Thread(new ForegroundAppUpdateRunnable(appWatcher, String.format(Locale.US, "logcat -b events -v brief -T %d.%03d", Long.valueOf(jMax / 1000), Long.valueOf(jMax % 1000)).concat(" -s wm_set_resumed_activity:I am_set_resumed_activity:I am_crash:I am_proc_died:I"), 0), "zayon-fg-watch");
            thread.setDaemon(true);
            thread.start();
            return true;
        }
        return false;
    }

    public final void f() {
        if (this.M) {
            return;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.i.getDefaultDisplay().getRealMetrics(displayMetrics);
        if (this.i.getDefaultDisplay().getRotation() == this.K) {
            int i = displayMetrics.widthPixels;
            OverlayTheme theme = this.j;
            if (i == theme.f && displayMetrics.heightPixels == theme.g) {
                return;
            }
        }
        E();
    }

    public final void f0(View view, WindowManager.LayoutParams layoutParams) {
        if (view == null) {
            return;
        }
        try {
            this.i.updateViewLayout(view, layoutParams);
        } catch (RuntimeException unused) {
        }
    }

    public final void g() {
        OverlayTheme theme = this.j;
        float f = theme.f;
        float f2 = theme.e;
        float f3 = theme.g / f2;
        this.C = Math.max(0.0f, Math.min((f / f2) - this.F, this.C));
        float f4 = this.F;
        this.D = Math.max((-f4) / 2.0f, Math.min(f3 - f4, this.D));
    }

    public final void g0(boolean z) {
        if (z == this.b1) {
            return;
        }
        this.b1 = z;
        xk0 xk0Var = this.d1;
        g7 g7Var = this.c1;
        Context context = this.a;
        try {
            if (z) {
                qv3.g(context, g7Var, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"), null, 4);
                context.getContentResolver().registerContentObserver(Settings.System.getUriFor("screen_brightness"), false, xk0Var);
            } else {
                context.unregisterReceiver(g7Var);
                context.getContentResolver().unregisterContentObserver(xk0Var);
            }
        } catch (RuntimeException unused) {
        }
    }

    public final void h() {
        nk nkVar = this.m0;
        if (nkVar == null) {
            return;
        }
        M(nkVar);
        this.m0 = null;
        ok okVar = this.k0;
        if (okVar != null) {
            okVar.d();
        }
        Bitmap bitmap = this.n0;
        if (bitmap != null) {
            bitmap.recycle();
            this.n0 = null;
        }
        if (!this.M && this.f && this.z == null) {
            this.w.setVisibility(0);
            R(this.x, true);
            f0(this.w, this.x);
        }
    }

    public final String h0() {
        EdgeDockGuideView g51Var = this.u;
        if (g51Var == null) {
            return null;
        }
        if (this.D < g51Var.v.bottom) {
            return "top";
        }
        float f = this.C;
        if (f < g51Var.w.right) {
            return "left";
        }
        if (f + this.F > g51Var.x.left) {
            return "right";
        }
        return null;
    }

    public final void i() {
        gr grVar = this.s0;
        if (grVar == null) {
            return;
        }
        M(grVar);
        this.s0 = null;
        for (fr frVar : this.r0) {
            if (frVar != null && frVar.f) {
                frVar.f = false;
                frVar.e();
            }
        }
        S();
    }

    public final void j() {
        e40 e40Var = this.x0;
        if (e40Var == null) {
            return;
        }
        M(e40Var);
        this.x0 = null;
        HeatMonitor d40Var = this.w0;
        if (d40Var != null) {
            d40Var.g = false;
            d40Var.c();
            d40Var.a(d40Var.j);
        }
        S();
    }

    public final void k() {
        ic0 ic0Var = this.p0;
        if (ic0Var == null) {
            return;
        }
        M(ic0Var);
        this.p0 = null;
        kc0 kc0Var = this.q0;
        if (kc0Var != null && kc0Var.b) {
            kc0Var.b = false;
            kc0Var.b();
        }
        S();
    }

    public final void l() {
        yf0 yf0Var = this.j0;
        if (yf0Var == null) {
            return;
        }
        M(yf0Var);
        this.j0 = null;
        if (!this.M && this.f && this.z == null) {
            this.w.setVisibility(0);
            R(this.x, true);
            f0(this.w, this.x);
        }
    }

    public final void m() {
        NetworkPingMonitor pingMonitor = this.O0;
        if (pingMonitor != null) {
            if (pingMonitor.running) {
                pingMonitor.running = false;
                Handler handler = pingMonitor.workerHandler;
                HandlerThread handlerThread = pingMonitor.workerThread;
                pingMonitor.workerHandler = null;
                pingMonitor.workerThread = null;
                handler.removeCallbacksAndMessages(null);
                handler.post(new u6(pingMonitor, 26, handlerThread));
            }
            this.O0 = null;
        }
        ai0 ai0Var = this.N0;
        if (ai0Var == null) {
            return;
        }
        M(ai0Var);
        this.N0 = null;
        if (!this.M && this.f && this.z == null) {
            this.w.setVisibility(0);
            R(this.x, true);
            f0(this.w, this.x);
        }
    }

    public final void n() {
        if (this.V0) {
            this.V0 = false;
            this.l.removeCallbacks(this.Y0);
            int[] iArr = this.X0;
            Context context = this.a;
            if (iArr != null) {
                DisplayResolutionApplier.l(iArr[0], iArr[1], iArr[2], null, context, true);
            } else {
                DisplayResolutionApplier.j(context, null);
            }
        }
        OverlayResolutionView resolutionView = this.T0;
        if (resolutionView == null) {
            return;
        }
        M(resolutionView);
        this.T0 = null;
        this.U0 = null;
        if (!this.M && this.f && this.z == null) {
            this.w.setVisibility(0);
            R(this.x, true);
            f0(this.w, this.x);
        }
    }

    public final void o() {
        qt0 qt0Var = this.A0;
        if (qt0Var == null) {
            return;
        }
        M(qt0Var);
        this.A0 = null;
        S();
    }

    public final int q() {
        Context context = this.a;
        float f = this.L;
        if (f >= 0.0f) {
            return Math.round(f * 100.0f);
        }
        try {
            int i = Settings.System.getInt(context.getContentResolver(), "screen_brightness");
            int identifier = context.getResources().getIdentifier("config_screenBrightnessSettingMaximum", "integer", "android");
            int i2 = 255;
            int integer = identifier != 0 ? context.getResources().getInteger(identifier) : 255;
            if (integer > 0) {
                i2 = integer;
            }
            return Math.max(0, Math.min(100, Math.round((i * 100.0f) / i2)));
        } catch (Exception unused) {
            return 64;
        }
    }

    public final void r(boolean z) {
        ValueAnimator valueAnimator;
        this.M = true;
        r41 r41Var = this.s;
        r41Var.p = true;
        r41Var.c.i(r41Var.m);
        r41Var.l.removeCallbacksAndMessages(null);
        new Thread(new q41(r41Var, 0), "zayon-touch-stop").start();
        NotificationBlocker notificationBlockerVar = this.notificationBlocker;
        synchronized (notificationBlockerVar) {
            notificationBlockerVar.destroyed = true;
            notificationBlockerVar.restoreNotifications();
        }
        new Thread(new lk0(this, z, 2), "zayon-hemat-close").start();
        m();
        NetworkOptimizer networkVar = this.network;
        networkVar.destroyed = true;
        networkVar.active = false;
        networkVar.workerExecutor.execute(new NetworkOptimizerSyncRunnable(networkVar, 0));
        networkVar.workerExecutor.shutdown();
        t(false);
        Handler handler = this.l;
        ForegroundAppWatcher appWatcher = this.g1;
        if (appWatcher != null) {
            appWatcher.h = true;
            appWatcher.d.removeCallbacks(appWatcher.k);
            ShellProcessHandle watchProcess = appWatcher.e;
            if (watchProcess != null) {
                new Thread(new ShellProcessCloseRunnable(watchProcess, 0), "zayon-fg-close").start();
            }
            appWatcher.e = null;
        }
        this.g1 = null;
        handler.removeCallbacks(this.o1);
        handler.removeCallbacks(this.n1);
        this.l1.shutdown();
        PrivilegeManager.e(this.a).i(this.k1);
        this.l.removeCallbacksAndMessages(null);
        DisplayManager displayManager = (DisplayManager) this.a.getSystemService("display");
        if (displayManager != null) {
            displayManager.unregisterDisplayListener(this.O);
        }
        OverlayLogoEffectView logoEffectView = this.y;
        if (logoEffectView != null && (valueAnimator = logoEffectView.t) != null) {
            valueAnimator.removeAllListeners();
            logoEffectView.t.removeAllUpdateListeners();
            logoEffectView.t.cancel();
        }
        ValueAnimator valueAnimator2 = this.I;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        M(this.y);
        g0(false);
        M(this.z);
        M(this.w);
        M(this.u);
        this.a0 = true;
        v();
        M(this.X);
        this.X = null;
        n();
        l();
        t00 t00Var = this.h0;
        if (t00Var != null) {
            t00Var.k = false;
            t00Var.d.i();
            t00Var.g();
        }
        v10 v10Var = this.i0;
        if (v10Var != null) {
            v10Var.i = false;
            v10Var.e.removeCallbacks(v10Var.p);
            v10Var.e(false);
            u10 u10Var = v10Var.f;
            if (u10Var != null) {
                try {
                    v10Var.b.removeViewImmediate(u10Var);
                } catch (RuntimeException unused2) {
                }
                v10Var.f = null;
            }
        }
        h();
        mk mkVar = this.l0;
        if (mkVar != null) {
            mkVar.g = false;
            lk lkVar = mkVar.e;
            if (lkVar != null) {
                try {
                    mkVar.b.removeViewImmediate(lkVar);
                } catch (RuntimeException unused3) {
                }
                mkVar.e = null;
            }
        }
        k();
        kc0 kc0Var = this.q0;
        if (kc0Var != null) {
            kc0Var.a = false;
            kc0Var.c();
        }
        i();
        for (fr frVar : this.r0) {
            if (frVar != null) {
                frVar.e = false;
                frVar.f();
            }
        }
        hs0 hs0Var = this.t0;
        if (hs0Var != null) {
            M(hs0Var);
            this.t0 = null;
            S();
        }
        ml0 ml0Var = this.u0;
        if (ml0Var != null) {
            M(ml0Var);
            this.u0 = null;
            S();
        }
        j();
        N();
        HeatMonitor d40Var = this.w0;
        if (d40Var != null) {
            d40Var.i = true;
            if (d40Var.h) {
                d40Var.h = false;
                try {
                    d40Var.a.unregisterReceiver(d40Var.n);
                } catch (IllegalArgumentException unused4) {
                }
            }
        }
        c0();
        o();
        tt0 tt0Var = this.C0;
        if (tt0Var != null) {
            M(tt0Var);
            this.C0 = null;
        }
        s(false);
        this.y = null;
        this.z = null;
        this.m.shutdownNow();
        this.q1.shutdownNow();
    }

    public final void s(boolean z) {
        this.P0 = false;
        RamCleanEffectView ramCleanView = this.S0;
        if (ramCleanView == null) {
            return;
        }
        this.S0 = null;
        ramCleanView.isFinished = true;
        ramCleanView.animator.cancel();
        if (!z) {
            M(ramCleanView);
            return;
        }
        S();
        this.l.post(new u6(this, 29, ramCleanView));
    }

    public final void t(boolean z) {
        this.J0 = false;
        vc vcVar = this.M0;
        if (vcVar == null) {
            return;
        }
        this.M0 = null;
        vcVar.A = true;
        vcVar.w.cancel();
        Bitmap bitmap = vcVar.u;
        if (bitmap != null) {
            bitmap.recycle();
            vcVar.u = null;
        }
        M(vcVar);
        if (z) {
            S();
        }
    }

    public final void u(String str, boolean z) {
        if (this.V0) {
            this.V0 = false;
            this.l.removeCallbacks(this.Y0);
            OverlayResolutionView resolutionView = this.T0;
            if (resolutionView != null && resolutionView.screenMode == 2) {
                resolutionView.setScreenMode(0);
            }
            if (z) {
                X(1, str);
                return;
            }
            b4 b4Var = new b4(this, 11, str);
            int[] iArr = this.X0;
            Context context = this.a;
            if (iArr != null) {
                DisplayResolutionApplier.l(iArr[0], iArr[1], iArr[2], b4Var, context, true);
            } else {
                DisplayResolutionApplier.j(context, b4Var);
            }
        }
    }

    public final void v() {
        fw0 fw0Var = this.c0;
        if (fw0Var == null) {
            return;
        }
        M(fw0Var);
        M(this.d0);
        this.c0 = null;
        this.d0 = null;
        this.l.removeCallbacks(this.f0);
        ec ecVar = this.w;
        if (ecVar != null) {
            ecVar.setAlpha(this.H[8]);
        }
        this.l.removeCallbacks(this.g0);
        if (!this.M && !this.a0) {
            this.Y = true;
            y();
        }
        Bitmap bitmap = this.e0;
        if (bitmap != null) {
            bitmap.recycle();
            this.e0 = null;
        }
    }

    public final void w(Runnable runnable, boolean z) {
        if (this.z == null || this.B) {
            return;
        }
        this.B = true;
        this.l.removeCallbacks(this.z1);
        OverlayPanelView panelView = this.z;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(400L);
        valueAnimatorOfFloat.setInterpolator(A1);
        valueAnimatorOfFloat.addUpdateListener(new x5(17, panelView));
        valueAnimatorOfFloat.addListener(new uk0(this, panelView, z, runnable));
        valueAnimatorOfFloat.start();
    }

    public final void y() {
        if (this.M || this.a0 || !this.Y || !this.Z) {
            return;
        }
        this.a0 = true;
        Uri uri = this.b0;
        Context context = this.a;
        if (uri != null) {
            X(1, context.getString(com.example.R.string.hd_saved_gallery, hw0.a));
        } else {
            X(2, context.getString(com.example.R.string.hd_screenshot_fail));
            xm.i(this.a, new long[]{0, 40});
        }
    }

    public final void z() {
        EdgeDockGuideView g51Var;
        DisplayCutout displayCutout;
        int safeInsetRight;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        WindowManager windowManager = this.i;
        windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
        int i = displayMetrics.widthPixels;
        OverlayTheme theme = this.j;
        theme.f = i;
        theme.g = displayMetrics.heightPixels;
        theme.e = i / 1280.0f;
        int rotation = windowManager.getDefaultDisplay().getRotation();
        this.K = rotation;
        int i2 = theme.f;
        int i3 = theme.g;
        r41 r41Var = this.s;
        int safeInsetLeft = 0;
        if (r41Var.q != rotation || r41Var.r != i2 || r41Var.s != i3) {
            r41Var.q = rotation;
            r41Var.r = i2;
            r41Var.s = i3;
            r41Var.b(rotation, i2, i3, 0, 0);
            Context context = r41Var.a;
            if (DisplayResolutionApplier.i(context).getBoolean("applied", false)) {
                DisplayManager displayManager = (DisplayManager) context.getSystemService(DisplayManager.class);
                Display display = displayManager == null ? null : displayManager.getDisplay(0);
                if (display != null) {
                    Display.Mode mode = display.getMode();
                    r41Var.b(rotation, i2, i3, mode.getPhysicalWidth(), mode.getPhysicalHeight());
                }
            }
            r41Var.d();
        }
        ArrayList arrayList = this.J;
        arrayList.clear();
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 29) {
            DisplayCutout cutout = windowManager.getDefaultDisplay().getCutout();
            if (cutout != null) {
                arrayList.addAll(cutout.getBoundingRects());
                safeInsetLeft = cutout.getSafeInsetLeft();
                safeInsetRight = cutout.getSafeInsetRight();
            } else {
                safeInsetRight = 0;
            }
        } else if (i4 < 28 || (g51Var = this.u) == null || g51Var.getRootWindowInsets() == null || (displayCutout = this.u.getRootWindowInsets().getDisplayCutout()) == null) {
            safeInsetRight = 0;
        } else {
            arrayList.addAll(displayCutout.getBoundingRects());
            safeInsetLeft = displayCutout.getSafeInsetLeft();
            safeInsetRight = displayCutout.getSafeInsetRight();
        }
        theme.h = safeInsetLeft;
        theme.i = safeInsetRight;
        float fMax = Math.max(0.0f, ((Math.max(safeInsetLeft, safeInsetRight) > 0 ? (theme.b * 8.0f) + Math.max(safeInsetLeft, safeInsetRight) : 0.0f) - ((theme.f / 1280.0f) * 28.0f)) / 0.95625f);
        theme.d = fMax;
        theme.c = pj.b(fMax, 2.0f, theme.f, 1280.0f);
    }
}
