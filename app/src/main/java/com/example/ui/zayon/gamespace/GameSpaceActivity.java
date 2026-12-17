package com.example.ui.zayon.gamespace;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.text.SpannableString;
import android.text.style.RelativeSizeSpan;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.example.MainActivity;
import com.example.R;
import com.zayon.optimize.core.ZyCore;
import com.example.ui.zayon.ZyBox;
import com.example.ui.zayon.gamespace.GameSpaceActivity;
import com.example.ui.zayon.gamespace.GsCardView;
import com.example.ui.zayon.a10;
import com.example.ui.zayon.a5;
import com.example.ui.zayon.a91;
import com.example.ui.zayon.b;
import com.example.ui.zayon.b10;
import com.example.ui.zayon.b4;
import com.example.ui.zayon.b60;
import com.example.ui.zayon.GameSpaceEntryRunnable;
import com.example.ui.zayon.d5;
import com.example.ui.zayon.GameSpaceActionRunnable;
import com.example.ui.zayon.BoxShadow;
import com.example.ui.zayon.gamespace.GameEntry;
import com.example.ui.zayon.fc1;
import com.example.ui.zayon.fg0;
import com.example.ui.zayon.fh3;
import com.example.ui.zayon.MergedRunnable;
import com.example.ui.zayon.hd;
import com.example.ui.zayon.i1;
import com.example.ui.zayon.jv4;
import com.example.ui.zayon.jz1;
import com.example.ui.zayon.k1;
import com.example.ui.zayon.p00;
import com.example.ui.zayon.GameCatalogCache;
import com.example.ui.zayon.l10;
import com.example.ui.zayon.l60;
import com.example.ui.zayon.BatterySaver;
import com.example.ui.zayon.m1;
import com.example.ui.zayon.m3;
import com.example.ui.zayon.mm0;
import com.example.ui.zayon.n30;
import com.example.ui.zayon.om0;
import com.example.ui.zayon.gamespace.GsCardModel;
import com.example.ui.zayon.q10;
import com.example.ui.zayon.q20;
import com.example.ui.zayon.TextureSheet;
import com.example.ui.zayon.ViewPropertyTweenCallback;
import com.example.ui.zayon.qm0;
import com.example.ui.zayon.r10;
import com.example.ui.zayon.rc;
import com.example.ui.zayon.s1;
import com.example.ui.zayon.s10;
import com.example.ui.zayon.t10;
import com.example.ui.zayon.GfxGameConfig;
import com.example.ui.zayon.td1;
import com.example.ui.zayon.AnimInterpolators;
import com.example.ui.zayon.u00;
import com.example.ui.zayon.GfxDeviceCapabilities;
import com.example.ui.zayon.u6;
import com.example.ui.zayon.GameSpaceClickListener;
import com.example.ui.zayon.PrivilegeManager;
import com.example.ui.zayon.v2;
import com.example.ui.zayon.GfxProfileApplier;
import com.example.ui.zayon.GameSpaceActivityBridge;
import com.example.ui.zayon.FloatValueTween;
import com.example.ui.zayon.y00;
import com.example.ui.zayon.z00;
import com.example.ui.zayon.z1;
import com.example.ui.zayon.FloatTweenCallback;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;

public class GameSpaceActivity extends AppCompatActivity {
    public static boolean V0;
    public static volatile boolean launchingOverlay;
    public static final int[] W0 = {com.example.R.id.gs_tab_game, com.example.R.id.gs_tab_perf, com.example.R.id.gs_tab_battery, com.example.R.id.gs_tab_settings};
    public static final int[] X0 = {com.example.R.id.gs_tab_game_icon, com.example.R.id.gs_tab_perf_icon, com.example.R.id.gs_tab_battery_icon, com.example.R.id.gs_tab_settings_icon};
    public static final int[] Y0 = {com.example.R.id.gs_tab_game_ind, com.example.R.id.gs_tab_perf_ind, com.example.R.id.gs_tab_battery_ind, com.example.R.id.gs_tab_settings_ind};
    public ZyBox A0;
    public ImageView B0;
    public TextView C0;
    public View D0;
    public TextureSheet E0;
    public boolean F0;
    public float G;
    public boolean G0;
    public View H;
    public volatile boolean H0;
    public View I;
    public GfxDeviceCapabilities I0;
    public View J;
    public View J0;
    public View K;
    public View L;
    public View[] L0;
    public RecyclerView M;
    public qm0 M0;
    public GsBackdropView N;
    public rc N0;
    public ZyBox O;
    public q20 O0;
    public TextView P;
    public TextView P0;
    public TextView Q;
    public TextView Q0;
    public TextView R;
    public TextView R0;
    public TextureView U;
    public n30 W;
    public FloatValueTween b0;
    public FloatValueTween c0;
    public FloatValueTween d0;
    public l10 e0;
    public MediaPlayer f0;
    public Surface g0;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public TextView n0;
    public TextView o0;
    public TextView p0;
    public TextView q0;
    public TextView r0;
    public fh3 s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;
    public boolean w0;
    public boolean x0;
    public long y0;
    public final Handler F = new Handler(Looper.getMainLooper());
    public String S = "";
    public int T = -1;
    public final ArrayList V = new ArrayList();
    public int X = -1;
    public int Y = -1;
    public int Z = -1;
    public final HashMap a0 = new HashMap();
    public final ExecutorService k0 = Executors.newSingleThreadExecutor();
    public final ExecutorService l0 = Executors.newSingleThreadExecutor();
    public final ExecutorService m0 = Executors.newSingleThreadExecutor();
    public final a10 z0 = new a10(this, 5);
    public int K0 = 0;
    public final a10 S0 = new a10(this, 9);
    public final t10 T0 = new t10(this, 0);
    public final t10 U0 = new t10(this, 1);

    public static void D(int i, Activity activity, String str) {
        if (activity instanceof MainActivity) {
            ((MainActivity) activity).showZayonToast(str);
        } else if (activity != null) {
            activity.runOnUiThread(() -> Toast.makeText(activity, str, Toast.LENGTH_SHORT).show());
        }
    }

    public static void E(Activity activity, String str) {
        int i = 1;
        if (Settings.canDrawOverlays(activity)) {
            if (ZyCore.featurePaid(0)) {
                GameSpaceEntryRunnable entryRunnable = new GameSpaceEntryRunnable(0, activity, str);
                if (PrivilegeManager.e(activity).n() != null) {
                    entryRunnable.run();
                    return;
                } else {
                    new m1(activity, new m3(activity, i), entryRunnable).c.show();
                    return;
                }
            }
            if (V0) {
                return;
            }
            V0 = true;
            D(com.example.R.drawable.ic_hourglass_top, activity, activity.getString(com.example.R.string.gs_checking_token));
            new Thread(new GameSpaceEntryRunnable(1, activity, str), "zayon-space").start();
            return;
        }
        if (activity instanceof MainActivity) {
            ((MainActivity) activity).requestGameSpaceOverlayPermission();
        } else if (activity != null) {
            activity.startActivity(
                new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:" + activity.getPackageName()))
                    .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            );
        }
    }

    public final void A() {
        if (this.G0) {
            this.G0 = false;
            this.D0.animate().cancel();
            this.D0.animate().alpha(0.0f).setDuration(200L).setInterpolator(AnimInterpolators.h).withEndAction(new a10(this, 7)).start();
            N(this.F0);
        }
    }

    public final void B(String str, boolean z) {
        this.w0 = true;
        Context applicationContext = getApplicationContext();
        launchingOverlay = true;
        new Thread(new d5(this, z, applicationContext, str), "zayon-gfx-launch").start();
    }

    public final void C() {
        if (this.v0 || this.G0 || this.K0 != 0 || this.E0 != null || this.V.isEmpty() || getSharedPreferences("zayon_tex_ui", 0).getBoolean("tekstur_spotlight_seen", false)) {
            return;
        }
        if (this.A0.getWidth() == 0) {
            this.F.postDelayed(new a10(this, 1), 300L);
            return;
        }
        this.G0 = true;
        getSharedPreferences("zayon_tex_ui", 0).edit().putBoolean("tekstur_spotlight_seen", true).apply();
        N(this.F0);
        this.D0.setAlpha(0.0f);
        this.D0.setVisibility(4);
        this.D0.post(new a10(this, 2));
    }

    public final void F() {
        int i;
        if (this.v0 || isFinishing() || this.w0 || (i = this.X) < 0) {
            return;
        }
        ArrayList arrayList = this.V;
        if (i >= arrayList.size()) {
            return;
        }
        String str = ((GsCardModel) arrayList.get(this.X)).a.a;
        Context applicationContext = getApplicationContext();
        this.w0 = true;
        new Thread(new GameSpaceActionRunnable(this, applicationContext, str, 0), "zayon-play").start();
    }

    public final void G(String str, boolean z) {
        if (z) {
            this.w0 = true;
            new Thread(new GameSpaceActionRunnable(this, getApplicationContext(), str, 1), "zayon-play").start();
        } else if (jv4.g(this, str) != 0) {
            finish();
        }
    }

    public final void H() {
        MediaPlayer mediaPlayer = this.f0;
        Surface surface = this.g0;
        this.f0 = null;
        this.g0 = null;
        if (mediaPlayer == null && surface == null) {
            return;
        }
        new Thread(new u6(mediaPlayer, 11, surface), "gs-video-release").start();
    }

    public final void I(int i, int i2, String str) {
        ImageView imageView = (ImageView) findViewById(com.example.R.id.gs_toast_icon);
        imageView.setImageResource(i);
        imageView.setColorFilter(i2);
        this.Q.setText(str);
        View view = this.K;
        a10 a10Var = this.z0;
        view.removeCallbacks(a10Var);
        this.K.animate().cancel();
        float alpha = this.K.getAlpha();
        PathInterpolator pathInterpolator = AnimInterpolators.h;
        View view2 = this.K;
        Objects.requireNonNull(view2);
        hd.t(alpha, 1.0f, 300L, 0L, pathInterpolator, new ViewPropertyTweenCallback(view2, 0));
        this.K.animate().translationY(0.0f).setDuration(350L).setInterpolator(AnimInterpolators.a).start();
        this.K.postDelayed(a10Var, 1800L);
    }

    public final void J() {
        StringBuilder sb;
        String str;
        TextView textView = (TextView) findViewById(com.example.R.id.gs_token);
        String[] strArr = ZyCore.tokenRow();
        if (strArr.length >= 3 && "1".equals(strArr[2])) {
            SpannableString spannableString = new SpannableString(strArr[0] + "  " + getString(com.example.R.string.hm_token_unlimited));
            Typeface typeface = Typeface.DEFAULT_BOLD;
            spannableString.setSpan(z1.j(), 0, strArr[0].length(), 33);
            spannableString.setSpan(new RelativeSizeSpan(1.25f), 0, strArr[0].length(), 33);
            textView.setText(spannableString);
            return;
        }
        if (strArr.length >= 2) {
            sb = new StringBuilder();
            sb.append(strArr[0]);
            sb.append(" ");
            str = strArr[1];
        } else {
            sb = new StringBuilder();
            sb.append(Math.max(0, ZyCore.balance()));
            str = " / 300";
        }
        sb.append(str);
        textView.setText(sb.toString());
    }

    public final void K() {
        if (this.i0) {
            return;
        }
        this.i0 = true;
        this.I.setTranslationX(this.G * (-16.0f));
        ViewPropertyAnimator duration = this.I.animate().translationX(0.0f).setDuration(400L);
        PathInterpolator pathInterpolator = AnimInterpolators.a;
        duration.setInterpolator(pathInterpolator).start();
        this.J.setAlpha(0.0f);
        this.J.setTranslationY(this.G * 10.0f);
        PathInterpolator pathInterpolator2 = AnimInterpolators.h;
        View view = this.J;
        Objects.requireNonNull(view);
        hd.t(0.0f, 1.0f, 350L, 0L, pathInterpolator2, new ViewPropertyTweenCallback(view, 0));
        this.J.animate().translationY(0.0f).setDuration(350L).setInterpolator(pathInterpolator).start();
        if (!this.V.isEmpty()) {
            z();
        }
        this.F.postDelayed(new a10(this, 12), 700L);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00da  */
    public final void L() {
        int i;
        String str;
        int i2 = 2;
        if (this.t0 && this.K0 == 1) {
            qm0 qm0Var = this.M0;
            om0 om0Var = qm0Var.n0;
            om0 om0Var2 = qm0Var.m0;
            Handler handler = qm0Var.e;
            if (!qm0Var.e0 && !qm0Var.f0) {
                qm0Var.e0 = true;
                qm0Var.c0 = 0;
                mm0 mm0Var = qm0Var.i;
                if (!mm0Var.h) {
                    mm0Var.h = true;
                    ((fg0) mm0Var.i).h(new boolean[]{true, true, true, false, false, true, false});
                }
                handler.removeCallbacks(om0Var2);
                handler.post(om0Var2);
                handler.removeCallbacks(om0Var);
                handler.post(om0Var);
            }
        } else {
            this.M0.g();
        }
        if (this.t0 && this.K0 == 2) {
            rc rcVar = this.N0;
            s1 s1Var = rcVar.w0;
            Handler handler2 = rcVar.e;
            if (!rcVar.f0 && !rcVar.g0) {
                rcVar.f0 = true;
                rcVar.h0 = BatterySaver.isBatterySaverOn(rcVar.a);
                rcVar.d(false);
                handler2.removeCallbacks(s1Var);
                handler2.post(s1Var);
            }
        } else {
            rc rcVar2 = this.N0;
            rcVar2.f0 = false;
            rcVar2.e.removeCallbacks(rcVar2.w0);
        }
        if (!this.t0 || this.K0 != 3) {
            q20 q20Var = this.O0;
            q20Var.z0 = false;
            q20Var.g(false);
            return;
        }
        q20 q20Var2 = this.O0;
        a91 a91Var = q20Var2.c;
        if (q20Var2.z0 || q20Var2.A0) {
            return;
        }
        q20Var2.z0 = true;
        String str2 = q20Var2.r0;
        if (str2 != null) {
            ArrayList arrayListC = a91Var.c();
            int size = arrayListC.size();
            boolean found = false;
            for (int i3 = 0; i3 < size; i3++) {
                if (((GameEntry) arrayListC.get(i3)).a.equals(str2)) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                GameSpaceActivity gameSpaceActivity = (GameSpaceActivity) a91Var.i;
                i = gameSpaceActivity.X;
                ArrayList arrayList = gameSpaceActivity.V;
                if (i < 0 || i >= arrayList.size()) {
                    str = null;
                } else {
                    str = ((GsCardModel) arrayList.get(i)).a.a;
                }
                q20Var2.r0 = str;
            }
        } else {
            GameSpaceActivity gameSpaceActivity2 = (GameSpaceActivity) a91Var.i;
            i = gameSpaceActivity2.X;
            ArrayList arrayList2 = gameSpaceActivity2.V;
            if (i >= 0 && i < arrayList2.size()) {
                str = ((GsCardModel) arrayList2.get(i)).a.a;
            } else {
                str = null;
            }
            q20Var2.r0 = str;
        }
        if (q20Var2.r0 == null && !a91Var.c().isEmpty()) {
            q20Var2.r0 = ((GameEntry) a91Var.c().get(0)).a;
        }
        View view = q20Var2.n;
        boolean z = q20Var2.g.n() != null;
        q20Var2.l.setVisibility(z ? 8 : 0);
        view.animate().alpha(z ? 1.0f : 0.45f).setDuration(300L).setInterpolator(AnimInterpolators.h).start();
        q20.h(view, z);
        if (q20Var2.t0 != null) {
            q20Var2.a();
        }
        q20Var2.f.execute(new MergedRunnable(i2, q20Var2, q20Var2.h.getDisplay(), q20Var2.t0 == null));
    }

    public final TextView M(int i, String str) {
        View viewFindViewById = findViewById(i);
        ((TextView) viewFindViewById.findViewById(com.example.R.id.gs_stat_label)).setText(str);
        return (TextView) viewFindViewById.findViewById(com.example.R.id.gs_stat_value);
    }

    public final void N(boolean z) {
        int i;
        this.F0 = z;
        int color = getColor(z ? com.example.R.color.zy_accent : com.example.R.color.zy_text_soft);
        this.A0.setBg(getColor(z ? com.example.R.color.zy_accent_14 : com.example.R.color.zy_white_06));
        ZyBox zyBox = this.A0;
        if (this.G0) {
            i = com.example.R.color.zy_tx_ring;
        } else {
            i = z ? com.example.R.color.zy_accent_60 : com.example.R.color.zy_white_14;
        }
        zyBox.setBorderColor(getColor(i));
        this.B0.setColorFilter(color);
        this.C0.setTextColor(color);
        if (this.G0) {
            this.A0.setShadowsB(new BoxShadow(0.0f, 0.0f, this.G * 4.0f, getColor(com.example.R.color.zy_accent_18)), new BoxShadow(0.0f, this.G * 18.0f, 0.0f, getColor(com.example.R.color.zy_glow_35)));
        } else if (z) {
            this.A0.setShadowsB(new BoxShadow(0.0f, this.G * 16.0f, 0.0f, getColor(com.example.R.color.zy_glow_25)));
        }
        this.A0.setShadowMix((this.G0 || z) ? 1.0f : 0.0f);
    }

    @Override // defpackage.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(td1.g(context));
    }

    @Override // androidx.activity.a, android.app.Activity
    public final void onBackPressed() {
        if (this.J0 != null) {
            x();
            return;
        }
        TextureSheet textureSheet = this.E0;
        if (textureSheet == null) {
            if (this.K0 == 3) {
                q20 q20Var = this.O0;
                if (q20Var.B0) {
                    q20Var.g(false);
                    return;
                }
            }
            super.onBackPressed();
            return;
        }
        if (textureSheet.Q0) {
            textureSheet.a(false);
        } else {
            if (textureSheet.P0) {
                return;
            }
            textureSheet.P0 = true;
            textureSheet.b();
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        int i2 = 0;
        int i3 = 1;
        if (!ZyCore.featureActive(0)) {
            this.x0 = true;
            finish();
            return;
        }
        this.G = getResources().getDisplayMetrics().density;
        fc1.c(getWindow());
        l60.c(getWindow());
        int i4 = Build.VERSION.SDK_INT;
        int i5 = 3;
        if (i4 >= 28) {
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.layoutInDisplayCutoutMode = i4 >= 30 ? 3 : 1;
            getWindow().setAttributes(attributes);
        }
        Window window = getWindow();
        WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(window, window.getDecorView());
        insetsController.setSystemBarsBehavior(WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE);
        insetsController.hide(WindowInsetsCompat.Type.systemBars());
        setContentView(com.example.R.layout.activity_game_space);
        this.H = findViewById(com.example.R.id.gs_screen);
        this.I = findViewById(com.example.R.id.gs_rail);
        this.J = findViewById(com.example.R.id.gs_dock);
        this.M = (RecyclerView) findViewById(com.example.R.id.gs_cards);
        this.N = (GsBackdropView) findViewById(com.example.R.id.gs_backdrop);
        this.O = (ZyBox) findViewById(com.example.R.id.gs_main);
        this.P = (TextView) findViewById(com.example.R.id.gs_main_label);
        this.K = findViewById(com.example.R.id.gs_toast);
        this.Q = (TextView) findViewById(com.example.R.id.gs_toast_text);
        this.R = (TextView) findViewById(com.example.R.id.gs_clock);
        this.L = findViewById(com.example.R.id.gs_video);
        this.U = (TextureView) findViewById(com.example.R.id.gs_video_view);
        this.K.setTranslationY(this.G * 10.0f);
        this.A0 = (ZyBox) findViewById(com.example.R.id.gs_tex);
        this.B0 = (ImageView) findViewById(com.example.R.id.gs_tex_icon);
        this.C0 = (TextView) findViewById(com.example.R.id.gs_tex_label);
        this.D0 = findViewById(com.example.R.id.gs_spot);
        GsBackdropView gsBackdropView = this.N;
        Objects.requireNonNull(gsBackdropView);
        int i7 = 7;
        this.b0 = new FloatValueTween(1.0f, new i1(i7, gsBackdropView));
        TextView textView = this.P;
        Objects.requireNonNull(textView);
        this.c0 = new FloatValueTween(1.0f, new q10(textView, 0));
        TextView textView2 = this.P;
        Objects.requireNonNull(textView2);
        this.d0 = new FloatValueTween(0.0f, new q10(textView2, 1));
        View viewFindViewById = findViewById(com.example.R.id.gs_content);
        ((ViewGroup) viewFindViewById).setClipToPadding(false);
        View viewFindViewById2 = findViewById(com.example.R.id.gs_root);
        b4 b4Var = new b4(this, i7, viewFindViewById);
        ViewCompat.setOnApplyWindowInsetsListener(viewFindViewById2, b4Var);
        this.L0 = new View[]{findViewById(com.example.R.id.gs_page_game), findViewById(com.example.R.id.gs_page_perf), findViewById(com.example.R.id.gs_page_batt), findViewById(com.example.R.id.gs_page_gfx)};
        this.R0 = (TextView) findViewById(com.example.R.id.gf_clock);
        this.O0 = new q20(this.L0[3], new a91(5, this));
        this.P0 = (TextView) findViewById(com.example.R.id.pf_clock);
        this.Q0 = (TextView) findViewById(com.example.R.id.bt_clock);
        int i8 = 2;
        this.N0 = new rc(this.L0[2], new GameSpaceActivityBridge(this));
        int i9 = 6;
        this.M0 = new qm0(this.L0[1], new jz1(i9, this));
        int i10 = 0;
        while (true) {
            i = 4;
            if (i10 >= 4) {
                break;
            }
            findViewById(W0[i10]).setOnClickListener(new y00(this, i10, i2));
            i10++;
        }
        findViewById(com.example.R.id.gs_exit).setOnClickListener(new GameSpaceClickListener(this, i3));
        this.n0 = M(com.example.R.id.gs_stat_temp, getString(com.example.R.string.gs_label_temp));
        this.o0 = M(com.example.R.id.gs_stat_cpu, "CPU");
        this.p0 = M(com.example.R.id.gs_stat_ping, "PING DNS");
        TextView textViewM = M(com.example.R.id.gs_stat_perf, getString(com.example.R.string.gs_label_performance));
        this.r0 = textViewM;
        textViewM.setText("–");
        this.r0.setTextColor(getColor(com.example.R.color.zy_accent));
        this.q0 = M(com.example.R.id.gs_stat_battery, getString(com.example.R.string.gs_label_battery));
        this.n0.setText("–");
        this.o0.setText("–");
        this.p0.setText("–");
        this.q0.setText("–");
        this.O.setOnTouchListener(new k1(2));
        this.O.setOnClickListener(new GameSpaceClickListener(this, i8));
        this.A0.setVisibility(0);
        this.A0.setOnTouchListener(new k1(3));
        this.A0.setOnClickListener(new GameSpaceClickListener(this, i5));
        findViewById(com.example.R.id.gs_spot_ok).setOnClickListener(new GameSpaceClickListener(this, i));
        N(false);
        findViewById(com.example.R.id.gs_dock_row).addOnLayoutChangeListener(new z00(i2, this));
        this.M.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        this.M.setClipChildren(false);
        this.M.setItemAnimator(null);
        final int iRound = Math.round(this.G * 12.0f);
        this.M.addItemDecoration(new r10(iRound));
        new LinearSnapHelper().attachToRecyclerView(this.M);
        this.M.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: w00
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
                boolean z = GameSpaceActivity.V0;
                int i19 = i13 - i11;
                view.setClipBounds(new Rect(0, 0, i19, i14 - i12));
                int iRound2 = Math.round((((i19 - view.getPaddingLeft()) - view.getPaddingRight()) - (iRound * 2)) / 3.0f);
                GameSpaceActivity gameSpaceActivity = GameSpaceActivity.this;
                if (gameSpaceActivity.W != null) {
                    view.post(new p00(gameSpaceActivity, iRound2, 1));
                }
            }
        });
        this.W = new n30(this.V, new GameSpaceActivityBridge(this));
        String stringExtra = getIntent().getStringExtra("com.zayon.optimize.GAME_ID");
        GameCatalogCache gameCatalog = GameCatalogCache.b(this);
        gameCatalog.c(new a5(i9, this, stringExtra, gameCatalog));
        Handler handler = this.F;
        if (bundle != null) {
            this.h0 = true;
            this.i0 = true;
            this.j0 = true;
            handler.postDelayed(new a10(this, 12), 700L);
            return;
        }
        this.L.setVisibility(0);
        l60.d(getWindow(), false);
        this.L.setOnClickListener(new GameSpaceClickListener(this, i2));
        handler.postDelayed(this.S0, 8000L);
        this.U.setSurfaceTextureListener(new s10(this));
    }

    @Override // defpackage.AppCompatActivity, android.app.Activity
    public final void onDestroy() {
        this.v0 = true;
        boolean z = this.x0;
        ExecutorService executorService = this.m0;
        ExecutorService executorService2 = this.l0;
        ExecutorService executorService3 = this.k0;
        if (z) {
            executorService3.shutdownNow();
            executorService2.shutdownNow();
            executorService.shutdownNow();
            super.onDestroy();
            return;
        }
        this.F.removeCallbacksAndMessages(null);
        TextureSheet textureSheet = this.E0;
        if (textureSheet != null) {
            textureSheet.b();
        }
        H();
        ArrayList arrayList = this.V;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            GsCardModel p30Var = (GsCardModel) obj;
            p30Var.b();
            p30Var.d.a();
            p30Var.e.a();
            p30Var.f.a();
            p30Var.g.a();
            p30Var.h.a();
            p30Var.i.a();
            p30Var.j.a();
            p30Var.k.a();
        }
        this.b0.a();
        this.c0.a();
        this.d0.a();
        executorService3.shutdownNow();
        executorService2.shutdownNow();
        executorService.shutdownNow();
        qm0 qm0Var = this.M0;
        qm0Var.g();
        qm0Var.f0 = true;
        qm0Var.e.removeCallbacksAndMessages(null);
        qm0Var.f.shutdownNow();
        qm0Var.g.shutdownNow();
        rc rcVar = this.N0;
        rcVar.f0 = false;
        Handler handler = rcVar.e;
        handler.removeCallbacks(rcVar.w0);
        rcVar.g0 = true;
        handler.removeCallbacksAndMessages(null);
        rcVar.f.shutdownNow();
        q20 q20Var = this.O0;
        q20Var.z0 = false;
        q20Var.g(false);
        q20Var.A0 = true;
        q20Var.e.removeCallbacksAndMessages(null);
        q20Var.f.shutdownNow();
        super.onDestroy();
    }

    @Override // defpackage.AppCompatActivity, android.app.Activity
    public final void onPause() {
        this.t0 = false;
        t10 t10Var = this.T0;
        Handler handler = this.F;
        handler.removeCallbacks(t10Var);
        handler.removeCallbacks(this.U0);
        this.M0.g();
        rc rcVar = this.N0;
        rcVar.f0 = false;
        rcVar.e.removeCallbacks(rcVar.w0);
        q20 q20Var = this.O0;
        q20Var.z0 = false;
        q20Var.g(false);
        super.onPause();
    }

    @Override // defpackage.AppCompatActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        this.t0 = true;
        Handler handler = this.F;
        t10 t10Var = this.T0;
        handler.removeCallbacks(t10Var);
        handler.post(t10Var);
        t10 t10Var2 = this.U0;
        handler.removeCallbacks(t10Var2);
        handler.post(t10Var2);
        L();
        try {
            this.k0.execute(new b10(this, getApplicationContext(), 0));
        } catch (RejectedExecutionException unused) {
        }
        J();
        new Thread(new a10(this, 10), "zayon-balance").start();
    }

    @Override // defpackage.AppCompatActivity, android.app.Activity
    public final void onStop() {
        if (!this.h0) {
            y(false);
        }
        super.onStop();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            Window window = getWindow();
            WindowCompat.getInsetsController(window, window.getDecorView()).hide(WindowInsetsCompat.Type.systemBars());
        }
    }

    public final void v() {
        this.P.setText(this.S);
        if (this.T >= 0) {
            int iMax = Math.max(this.P.getPaddingRight() + this.P.getPaddingLeft() + Math.round(this.P.getPaint().measureText("MMM…")), this.T);
            if (this.P.getMaxWidth() != iMax) {
                this.P.setMaxWidth(iMax);
            }
        }
        int i = this.S.isEmpty() ? 8 : 0;
        if (this.P.getVisibility() != i) {
            this.P.setVisibility(i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0050  */
    public final void w() {
        String upperCase;
        GfxDeviceCapabilities deviceCaps;
        GfxProfileApplier.A(this);
        boolean z = ZyCore.vxState() && this.H0;
        boolean z2 = this.H0 && (deviceCaps = this.I0) != null && deviceCaps.a;
        String string = getString(com.example.R.string.gs_mr_badge);
        ArrayList arrayList = this.V;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            GsCardModel p30Var = (GsCardModel) obj;
            String str = p30Var.a.a;
            String str2 = null;
            if (!z || GfxProfileApplier.y(this, str)) {
                upperCase = null;
            } else {
                GfxGameConfig gfxConfig = GfxProfileApplier.n(this, str);
                if (gfxConfig.k) {
                    int[] iArr = {com.example.R.string.gs_tex_p0, com.example.R.string.gs_tex_p1, com.example.R.string.gs_tex_p2, com.example.R.string.gs_tex_p3};
                    int i2 = gfxConfig.l;
                    if (i2 < 0 || i2 >= 4) {
                        i2 = 3;
                    }
                    upperCase = getString(iArr[i2]).toUpperCase(getResources().getConfiguration().getLocales().get(0));
                } else {
                    upperCase = null;
                }
            }
            GfxGameConfig mrConfig = (upperCase == null && z2) ? GfxProfileApplier.n(this, p30Var.a.a) : null;
            boolean z3 = mrConfig != null && mrConfig.p;
            p30Var.n = z3 ? b60.m(mrConfig.q, "%", new StringBuilder()) : null;
            if (upperCase != null) {
                str2 = upperCase;
            } else if (z3) {
                str2 = string;
            }
            p30Var.m = str2;
            p30Var.a();
        }
        int i3 = this.X;
        N(i3 >= 0 && i3 < this.V.size() && ((GsCardModel) this.V.get(this.X)).m != null);
    }

    public final void x() {
        View view = this.J0;
        if (view == null) {
            return;
        }
        view.animate().cancel();
        ViewGroup viewGroup = (ViewGroup) this.J0.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(this.J0);
        }
        this.J0 = null;
    }

    public final void y(boolean z) {
        if (this.h0) {
            return;
        }
        this.h0 = true;
        l60.c(getWindow());
        this.F.removeCallbacks(this.S0);
        this.L.setOnClickListener(null);
        int i = 0;
        this.L.setClickable(false);
        if (!z || this.v0) {
            this.L.setVisibility(8);
            H();
            K();
            return;
        }
        MediaPlayer mediaPlayer = this.f0;
        this.L.setLayerType(2, null);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setInterpolator(AnimInterpolators.h);
        valueAnimatorOfFloat.addUpdateListener(new u00(this, i, mediaPlayer));
        valueAnimatorOfFloat.addListener(new v2(this, 1));
        valueAnimatorOfFloat.start();
        K();
    }

    public final void z() {
        if (this.j0) {
            return;
        }
        final int i = 1;
        this.j0 = true;
        final int i2 = 0;
        int i3 = -1;
        for (int i4 = 0; i4 < this.M.getChildCount(); i4++) {
            int iG = this.M.getChildAdapterPosition(this.M.getChildAt(i4));
            if (iG != -1 && (i3 < 0 || iG < i3)) {
                i3 = iG;
            }
        }
        for (int i5 = 0; i5 < this.M.getChildCount(); i5++) {
            View childAt = this.M.getChildAt(i5);
            if (childAt instanceof GsCardView) {
                final GsCardView gsCardView = (GsCardView) childAt;
                int childPos = this.M.getChildAdapterPosition(childAt);
                long jMax = ((long) Math.max(0, childPos - i3)) * 60;
                gsCardView.setAlpha(0.0f);
                gsCardView.setEntryOffset(this.G * 14.0f);
                PathInterpolator pathInterpolator = AnimInterpolators.h;
                hd.t(0.0f, 1.0f, 300L, jMax, pathInterpolator, new FloatTweenCallback() { // from class: f10
                    @Override // defpackage.FloatTweenCallback
                    public final void h(float f) {
                        int i6 = i2;
                        GsCardView gsCardView2 = gsCardView;
                        switch (i6) {
                            case 0:
                                gsCardView2.setAlpha(f);
                                break;
                            default:
                                gsCardView2.setEntryOffset(f);
                                break;
                        }
                    }
                });
                hd.t(this.G * 14.0f, 0.0f, 300L, jMax, pathInterpolator, new FloatTweenCallback() { // from class: f10
                    @Override // defpackage.FloatTweenCallback
                    public final void h(float f) {
                        int i6 = i;
                        GsCardView gsCardView2 = gsCardView;
                        switch (i6) {
                            case 0:
                                gsCardView2.setAlpha(f);
                                break;
                            default:
                                gsCardView2.setEntryOffset(f);
                                break;
                        }
                    }
                });
            }
        }
    }
}
