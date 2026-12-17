package com.example.ui.zayon;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.zayon.optimize.core.ZyCore;
import com.example.ui.zayon.FitFrame;
import com.example.ui.zayon.ZyBox;
import com.example.ui.zayon.ZyTextView;
import com.example.ui.zayon.gamespace.GameSpaceActivity;
import com.example.ui.zayon.gamespace.GfxSlider;
import com.example.ui.zayon.gamespace.SatPreviewView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import com.example.ui.zayon.gamespace.GameEntry;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/q20.smali */
public final class q20 {
    public final ScrollView A;
    public boolean A0;
    public final GfxSlider B;
    public boolean B0;
    public final GfxSlider C;
    public final SatPreviewView D;
    public final View E;
    public final ZyBox F;
    public final ZyBox G;
    public final ZyBox H;
    public final ZyBox I;
    public final View J;
    public final View K;
    public final TextView L;
    public final TextView M;
    public final TextView N;
    public final TextView O;
    public final CharSequence P;
    public final CharSequence Q;
    public final CharSequence R;
    public final CharSequence S;
    public boolean T;
    public c90 U;
    public c90 V;
    public c90 W;
    public c90 X;
    public c90 Y;
    public c90 Z;
    public final Context a;
    public final int a0;
    public final Context b;
    public final int b0;
    public final a91 c;
    public final int c0;
    public final float d;
    public final int d0;
    public final int e0;
    public final int f0;
    public final PrivilegeManager g;
    public final int g0;
    public final View h;
    public final int h0;
    public final LayoutInflater i;
    public final int i0;
    public final ZyBox j;
    public final int j0;
    public final ZyBox k;
    public final int k0;
    public final ZyBox l;
    public final int l0;
    public final View m;
    public final int m0;
    public final View n;
    public final int n0;
    public final View o;
    public final int o0;
    public final View p;
    public final int p0;
    public final ImageView q;
    public final int q0;
    public final TextView r;
    public String r0;
    public final TextView s;
    public final TextView t;
    public s20 t0;
    public final TextView u;
    public final TextView v;
    public boolean v0;
    public final TextView w;
    public boolean w0;
    public final TextView x;
    public boolean x0;
    public final TextView y;
    public boolean y0;
    public final LinearLayout z;
    public boolean z0;
    public final Handler e = new Handler(Looper.getMainLooper());
    public final ExecutorService f = Executors.newSingleThreadExecutor();
    public GfxGameConfig s0 = new GfxGameConfig();
    public GfxDeviceCapabilities u0 = new GfxDeviceCapabilities();
    public final HashMap C0 = new HashMap();

    public q20(View view, a91 a91Var) {
        Context context = view.getContext();
        this.h = view;
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.b = context;
        this.c = a91Var;
        this.d = context.getResources().getDisplayMetrics().density;
        this.g = PrivilegeManager.e(applicationContext);
        this.i = LayoutInflater.from(context);
        if (view instanceof FitFrame) {
            ((FitFrame) view).b(807.0f);
        }
        this.a0 = context.getColor(com.example.R.color.zy_accent);
        this.b0 = context.getColor(com.example.R.color.zy_accent_16);
        this.c0 = context.getColor(com.example.R.color.zy_accent_10);
        this.d0 = context.getColor(com.example.R.color.zy_white_04);
        this.e0 = context.getColor(com.example.R.color.zy_text_soft);
        this.f0 = context.getColor(com.example.R.color.zy_gf_dis);
        this.g0 = context.getColor(com.example.R.color.zy_text_hi);
        this.h0 = context.getColor(com.example.R.color.zy_text_dim);
        this.i0 = context.getColor(com.example.R.color.zy_pf_green);
        this.j0 = context.getColor(com.example.R.color.zy_white_06);
        this.k0 = context.getColor(com.example.R.color.zy_white_14);
        this.l0 = context.getColor(com.example.R.color.zy_accent_25);
        this.m0 = context.getColor(com.example.R.color.zy_text_mute);
        this.n0 = context.getColor(com.example.R.color.zy_gold);
        this.o0 = context.getColor(com.example.R.color.zy_gold_12);
        this.p0 = context.getColor(com.example.R.color.zy_gold_35);
        this.q0 = context.getColor(com.example.R.color.zy_gold_locked);
        this.p = view.findViewById(com.example.R.id.gf_root);
        ZyBox zyBox = (ZyBox) view.findViewById(com.example.R.id.gf_chip);
        this.j = zyBox;
        ImageView imageView = (ImageView) view.findViewById(com.example.R.id.gf_chip_icon);
        this.q = imageView;
        this.r = (TextView) view.findViewById(com.example.R.id.gf_chip_name);
        this.o = view.findViewById(com.example.R.id.gf_chip_arrow);
        View viewFindViewById = view.findViewById(com.example.R.id.gf_drop_layer);
        this.m = viewFindViewById;
        this.k = (ZyBox) view.findViewById(com.example.R.id.gf_drop);
        this.s = (TextView) view.findViewById(com.example.R.id.gf_drop_label);
        this.z = (LinearLayout) view.findViewById(com.example.R.id.gf_drop_list);
        this.A = (ScrollView) view.findViewById(com.example.R.id.gf_drop_scroll);
        this.l = (ZyBox) view.findViewById(com.example.R.id.gf_banner);
        this.n = view.findViewById(com.example.R.id.gf_cards);
        this.t = (TextView) view.findViewById(com.example.R.id.gf_hz_sub);
        this.u = (TextView) view.findViewById(com.example.R.id.gf_cm_sub);
        this.v = (TextView) view.findViewById(com.example.R.id.gf_fps_sub);
        this.w = (TextView) view.findViewById(com.example.R.id.gf_drv_sub);
        this.x = (TextView) view.findViewById(com.example.R.id.gf_sat_txt);
        this.y = (TextView) view.findViewById(com.example.R.id.gf_res_txt);
        GfxSlider gfxSlider = (GfxSlider) view.findViewById(com.example.R.id.gf_sat);
        this.B = gfxSlider;
        this.D = (SatPreviewView) view.findViewById(com.example.R.id.gf_sat_prev);
        GfxSlider gfxSlider2 = (GfxSlider) view.findViewById(com.example.R.id.gf_res);
        this.C = gfxSlider2;
        this.E = view.findViewById(com.example.R.id.gf_res_ctrl);
        this.F = (ZyBox) view.findViewById(com.example.R.id.gf_msaa_track);
        this.G = (ZyBox) view.findViewById(com.example.R.id.gf_msaa_knob);
        this.H = (ZyBox) view.findViewById(com.example.R.id.gf_fixed_track);
        this.I = (ZyBox) view.findViewById(com.example.R.id.gf_fixed_knob);
        View viewFindViewById2 = view.findViewById(com.example.R.id.gf_msaa_row);
        this.J = viewFindViewById2;
        View viewFindViewById3 = view.findViewById(com.example.R.id.gf_fixed_row);
        this.K = viewFindViewById3;
        TextView textView = (TextView) view.findViewById(com.example.R.id.gf_sat_title);
        this.L = textView;
        TextView textView2 = (TextView) view.findViewById(com.example.R.id.gf_res_title);
        this.M = textView2;
        TextView textView3 = (TextView) view.findViewById(com.example.R.id.gf_msaa_title);
        this.N = textView3;
        TextView textView4 = (TextView) view.findViewById(com.example.R.id.gf_anim_title);
        this.O = textView4;
        this.P = textView.getText();
        this.Q = textView2.getText();
        this.R = textView3.getText();
        this.S = textView4.getText();
        final int i = 0;
        imageView.setOutlineProvider(new n20(0, this));
        final int i2 = 1;
        imageView.setClipToOutline(true);
        m(gfxSlider);
        m(gfxSlider2);
        gfxSlider.n = 0.8f;
        gfxSlider.o = 2.0f;
        gfxSlider.p = 0.1f;
        gfxSlider.invalidate();
        gfxSlider.setListener(new j20(this, 0));
        gfxSlider2.n = 50.0f;
        gfxSlider2.o = 100.0f;
        gfxSlider2.p = 5.0f;
        gfxSlider2.invalidate();
        gfxSlider2.setListener(new j20(this, 7));
        zyBox.setOnClickListener(new View.OnClickListener() { // from class: m20
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i3 = i;
                q20 q20Var = q20.this;
                switch (i3) {
                    case 0:
                        q20Var.g(!q20Var.B0);
                        break;
                    case 1:
                        q20Var.g(false);
                        break;
                    case 2:
                        Context context2 = q20Var.a;
                        String str = q20Var.r0;
                        if (str != null) {
                            GfxGameConfig t20VarN = GfxProfileApplier.n(context2, str);
                            GfxGameConfig t20Var = new GfxGameConfig();
                            q20Var.s0 = t20Var;
                            t20Var.k = t20VarN.k;
                            t20Var.l = t20VarN.l;
                            t20Var.m = t20VarN.m;
                            t20Var.n = t20VarN.n;
                            t20Var.o = t20VarN.o;
                            t20Var.p = t20VarN.p;
                            t20Var.q = t20VarN.q;
                            t20Var.r = t20VarN.r;
                            t20Var.s = t20VarN.s;
                            t20Var.t = t20VarN.t;
                            GfxProfileApplier.v(context2, q20Var.r0, t20Var);
                            q20Var.a();
                            break;
                        }
                        break;
                    case 3:
                        Context context3 = q20Var.b;
                        if (!q20Var.T) {
                            String string = context3.getString(com.example.R.string.gs_feat_msaa);
                            a91 a91Var2 = q20Var.c;
                            String string2 = context3.getString(com.example.R.string.gs_premium_only, string);
                            int i4 = q20Var.n0;
                            GameSpaceActivity gameSpaceActivity = (GameSpaceActivity) a91Var2.i;
                            boolean z = GameSpaceActivity.V0;
                            gameSpaceActivity.I(com.example.R.drawable.ic_workspace_premium, i4, string2);
                        } else {
                            GfxGameConfig t20Var2 = q20Var.s0;
                            boolean z2 = !t20Var2.f;
                            t20Var2.f = z2;
                            q20Var.l(q20Var.F, q20Var.G, z2, true);
                            q20Var.f();
                        }
                        break;
                    default:
                        s20 s20Var = q20Var.t0;
                        if (s20Var == null || s20Var.e) {
                            GfxGameConfig t20Var3 = q20Var.s0;
                            boolean z3 = !t20Var3.i;
                            t20Var3.i = z3;
                            q20Var.l(q20Var.H, q20Var.I, z3, true);
                            q20Var.f();
                        }
                        break;
                }
            }
        });
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: m20
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i3 = i2;
                q20 q20Var = q20.this;
                switch (i3) {
                    case 0:
                        q20Var.g(!q20Var.B0);
                        break;
                    case 1:
                        q20Var.g(false);
                        break;
                    case 2:
                        Context context2 = q20Var.a;
                        String str = q20Var.r0;
                        if (str != null) {
                            GfxGameConfig t20VarN = GfxProfileApplier.n(context2, str);
                            GfxGameConfig t20Var = new GfxGameConfig();
                            q20Var.s0 = t20Var;
                            t20Var.k = t20VarN.k;
                            t20Var.l = t20VarN.l;
                            t20Var.m = t20VarN.m;
                            t20Var.n = t20VarN.n;
                            t20Var.o = t20VarN.o;
                            t20Var.p = t20VarN.p;
                            t20Var.q = t20VarN.q;
                            t20Var.r = t20VarN.r;
                            t20Var.s = t20VarN.s;
                            t20Var.t = t20VarN.t;
                            GfxProfileApplier.v(context2, q20Var.r0, t20Var);
                            q20Var.a();
                            break;
                        }
                        break;
                    case 3:
                        Context context3 = q20Var.b;
                        if (!q20Var.T) {
                            String string = context3.getString(com.example.R.string.gs_feat_msaa);
                            a91 a91Var2 = q20Var.c;
                            String string2 = context3.getString(com.example.R.string.gs_premium_only, string);
                            int i4 = q20Var.n0;
                            GameSpaceActivity gameSpaceActivity = (GameSpaceActivity) a91Var2.i;
                            boolean z = GameSpaceActivity.V0;
                            gameSpaceActivity.I(com.example.R.drawable.ic_workspace_premium, i4, string2);
                        } else {
                            GfxGameConfig t20Var2 = q20Var.s0;
                            boolean z2 = !t20Var2.f;
                            t20Var2.f = z2;
                            q20Var.l(q20Var.F, q20Var.G, z2, true);
                            q20Var.f();
                        }
                        break;
                    default:
                        s20 s20Var = q20Var.t0;
                        if (s20Var == null || s20Var.e) {
                            GfxGameConfig t20Var3 = q20Var.s0;
                            boolean z3 = !t20Var3.i;
                            t20Var3.i = z3;
                            q20Var.l(q20Var.H, q20Var.I, z3, true);
                            q20Var.f();
                        }
                        break;
                }
            }
        });
        final int i3 = 2;
        view.findViewById(com.example.R.id.gf_reset).setOnClickListener(new View.OnClickListener() { // from class: m20
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i4 = i3;
                q20 q20Var = q20.this;
                switch (i4) {
                    case 0:
                        q20Var.g(!q20Var.B0);
                        break;
                    case 1:
                        q20Var.g(false);
                        break;
                    case 2:
                        Context context2 = q20Var.a;
                        String str = q20Var.r0;
                        if (str != null) {
                            GfxGameConfig t20VarN = GfxProfileApplier.n(context2, str);
                            GfxGameConfig t20Var = new GfxGameConfig();
                            q20Var.s0 = t20Var;
                            t20Var.k = t20VarN.k;
                            t20Var.l = t20VarN.l;
                            t20Var.m = t20VarN.m;
                            t20Var.n = t20VarN.n;
                            t20Var.o = t20VarN.o;
                            t20Var.p = t20VarN.p;
                            t20Var.q = t20VarN.q;
                            t20Var.r = t20VarN.r;
                            t20Var.s = t20VarN.s;
                            t20Var.t = t20VarN.t;
                            GfxProfileApplier.v(context2, q20Var.r0, t20Var);
                            q20Var.a();
                            break;
                        }
                        break;
                    case 3:
                        Context context3 = q20Var.b;
                        if (!q20Var.T) {
                            String string = context3.getString(com.example.R.string.gs_feat_msaa);
                            a91 a91Var2 = q20Var.c;
                            String string2 = context3.getString(com.example.R.string.gs_premium_only, string);
                            int i5 = q20Var.n0;
                            GameSpaceActivity gameSpaceActivity = (GameSpaceActivity) a91Var2.i;
                            boolean z = GameSpaceActivity.V0;
                            gameSpaceActivity.I(com.example.R.drawable.ic_workspace_premium, i5, string2);
                        } else {
                            GfxGameConfig t20Var2 = q20Var.s0;
                            boolean z2 = !t20Var2.f;
                            t20Var2.f = z2;
                            q20Var.l(q20Var.F, q20Var.G, z2, true);
                            q20Var.f();
                        }
                        break;
                    default:
                        s20 s20Var = q20Var.t0;
                        if (s20Var == null || s20Var.e) {
                            GfxGameConfig t20Var3 = q20Var.s0;
                            boolean z3 = !t20Var3.i;
                            t20Var3.i = z3;
                            q20Var.l(q20Var.H, q20Var.I, z3, true);
                            q20Var.f();
                        }
                        break;
                }
            }
        });
        final int i4 = 4;
        view.findViewById(com.example.R.id.gf_banner_go).setOnClickListener(new d1(i4, a91Var));
        final int i5 = 3;
        viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: m20
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i6 = i5;
                q20 q20Var = q20.this;
                switch (i6) {
                    case 0:
                        q20Var.g(!q20Var.B0);
                        break;
                    case 1:
                        q20Var.g(false);
                        break;
                    case 2:
                        Context context2 = q20Var.a;
                        String str = q20Var.r0;
                        if (str != null) {
                            GfxGameConfig t20VarN = GfxProfileApplier.n(context2, str);
                            GfxGameConfig t20Var = new GfxGameConfig();
                            q20Var.s0 = t20Var;
                            t20Var.k = t20VarN.k;
                            t20Var.l = t20VarN.l;
                            t20Var.m = t20VarN.m;
                            t20Var.n = t20VarN.n;
                            t20Var.o = t20VarN.o;
                            t20Var.p = t20VarN.p;
                            t20Var.q = t20VarN.q;
                            t20Var.r = t20VarN.r;
                            t20Var.s = t20VarN.s;
                            t20Var.t = t20VarN.t;
                            GfxProfileApplier.v(context2, q20Var.r0, t20Var);
                            q20Var.a();
                            break;
                        }
                        break;
                    case 3:
                        Context context3 = q20Var.b;
                        if (!q20Var.T) {
                            String string = context3.getString(com.example.R.string.gs_feat_msaa);
                            a91 a91Var2 = q20Var.c;
                            String string2 = context3.getString(com.example.R.string.gs_premium_only, string);
                            int i7 = q20Var.n0;
                            GameSpaceActivity gameSpaceActivity = (GameSpaceActivity) a91Var2.i;
                            boolean z = GameSpaceActivity.V0;
                            gameSpaceActivity.I(com.example.R.drawable.ic_workspace_premium, i7, string2);
                        } else {
                            GfxGameConfig t20Var2 = q20Var.s0;
                            boolean z2 = !t20Var2.f;
                            t20Var2.f = z2;
                            q20Var.l(q20Var.F, q20Var.G, z2, true);
                            q20Var.f();
                        }
                        break;
                    default:
                        s20 s20Var = q20Var.t0;
                        if (s20Var == null || s20Var.e) {
                            GfxGameConfig t20Var3 = q20Var.s0;
                            boolean z3 = !t20Var3.i;
                            t20Var3.i = z3;
                            q20Var.l(q20Var.H, q20Var.I, z3, true);
                            q20Var.f();
                        }
                        break;
                }
            }
        });
        viewFindViewById3.setOnClickListener(new View.OnClickListener() { // from class: m20
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i6 = i4;
                q20 q20Var = q20.this;
                switch (i6) {
                    case 0:
                        q20Var.g(!q20Var.B0);
                        break;
                    case 1:
                        q20Var.g(false);
                        break;
                    case 2:
                        Context context2 = q20Var.a;
                        String str = q20Var.r0;
                        if (str != null) {
                            GfxGameConfig t20VarN = GfxProfileApplier.n(context2, str);
                            GfxGameConfig t20Var = new GfxGameConfig();
                            q20Var.s0 = t20Var;
                            t20Var.k = t20VarN.k;
                            t20Var.l = t20VarN.l;
                            t20Var.m = t20VarN.m;
                            t20Var.n = t20VarN.n;
                            t20Var.o = t20VarN.o;
                            t20Var.p = t20VarN.p;
                            t20Var.q = t20VarN.q;
                            t20Var.r = t20VarN.r;
                            t20Var.s = t20VarN.s;
                            t20Var.t = t20VarN.t;
                            GfxProfileApplier.v(context2, q20Var.r0, t20Var);
                            q20Var.a();
                            break;
                        }
                        break;
                    case 3:
                        Context context3 = q20Var.b;
                        if (!q20Var.T) {
                            String string = context3.getString(com.example.R.string.gs_feat_msaa);
                            a91 a91Var2 = q20Var.c;
                            String string2 = context3.getString(com.example.R.string.gs_premium_only, string);
                            int i7 = q20Var.n0;
                            GameSpaceActivity gameSpaceActivity = (GameSpaceActivity) a91Var2.i;
                            boolean z = GameSpaceActivity.V0;
                            gameSpaceActivity.I(com.example.R.drawable.ic_workspace_premium, i7, string2);
                        } else {
                            GfxGameConfig t20Var2 = q20Var.s0;
                            boolean z2 = !t20Var2.f;
                            t20Var2.f = z2;
                            q20Var.l(q20Var.F, q20Var.G, z2, true);
                            q20Var.f();
                        }
                        break;
                    default:
                        s20 s20Var = q20Var.t0;
                        if (s20Var == null || s20Var.e) {
                            GfxGameConfig t20Var3 = q20Var.s0;
                            boolean z3 = !t20Var3.i;
                            t20Var3.i = z3;
                            q20Var.l(q20Var.H, q20Var.I, z3, true);
                            q20Var.f();
                        }
                        break;
                }
            }
        });
    }

    public static void h(View view, boolean z) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                h(viewGroup.getChildAt(i), z);
            }
        }
        view.setEnabled(z);
    }

    public static void i(TextView textView, String str) {
        textView.setText(str == null ? "" : str);
        textView.setVisibility((str == null || str.isEmpty()) ? 8 : 0);
    }

    public static ZyTextView k(Context context, String str, float f, int i) {
        ZyTextView zyTextView = new ZyTextView(context, null);
        zyTextView.setText(str);
        zyTextView.setTextSize(2, f);
        zyTextView.setSingleLine(true);
        zyTextView.setGravity(17);
        zyTextView.setTypeface(FontResourcesCompat.a(context, i));
        return zyTextView;
    }

    public static void m(GfxSlider gfxSlider) {
        View view = (View) gfxSlider.getParent();
        while (view != null && view.getId() != com.example.R.id.gf_scroll) {
            if (view instanceof ViewGroup) {
                ((ViewGroup) view).setClipChildren(false);
            }
            view = view.getParent() instanceof View ? (View) view.getParent() : null;
        }
    }

    public final void a() {
        GameEntry f00Var;
        int i;
        if (this.t0 == null) {
            return;
        }
        String str = this.r0;
        Context context = this.a;
        this.s0 = str == null ? new GfxGameConfig() : GfxProfileApplier.n(context, str);
        boolean zPremium = ZyCore.premium();
        this.T = zPremium;
        if (!zPremium) {
            GfxGameConfig t20Var = this.s0;
            int[] iArr = GfxProfileApplier.a;
            t20Var.f = false;
            t20Var.j = 0;
        }
        boolean z = this.s0.p;
        this.v0 = z && this.u0.a;
        this.w0 = z && this.u0.b;
        this.x0 = z && this.u0.c;
        this.y0 = z && this.u0.d;
        int i2 = 0;
        while (i2 < 4) {
            ((boolean[]) this.W.k)[i2] = !this.t0.c || (this.y0 && i2 >= 3);
            i2++;
        }
        String str2 = this.r0;
        if (str2 == null) {
            f00Var = null;
        } else {
            ArrayList arrayListC = this.c.c();
            int size = arrayListC.size();
            int i3 = 0;
            do {
                if (i3 >= size) {
                    f00Var = null;
                    break;
                } else {
                    Object obj = arrayListC.get(i3);
                    i3++;
                    f00Var = (GameEntry) obj;
                }
            } while (!f00Var.a.equals(str2));
        }
        this.r.setText(f00Var == null ? "—" : f00Var.b);
        c(this.r0, this.q);
        c90 c90Var = this.U;
        int i4 = this.s0.a;
        int i5 = 0;
        while (true) {
            int[] iArr2 = GfxProfileApplier.a;
            if (i5 >= 4) {
                i5 = -1;
                break;
            } else if (iArr2[i5] == i4) {
                break;
            } else {
                i5++;
            }
        }
        c90Var.i(i5);
        c90 c90Var2 = this.V;
        boolean z2 = this.x0;
        GfxGameConfig t20Var2 = this.s0;
        c90Var2.i(z2 ? t20Var2.s : t20Var2.c);
        c90 c90Var3 = this.W;
        boolean z3 = this.y0;
        GfxGameConfig t20Var3 = this.s0;
        if (z3) {
            int i6 = t20Var3.t;
            i = i6 >= 3 ? 4 : i6;
        } else {
            i = t20Var3.e;
        }
        c90Var3.i(i);
        this.X.i(this.s0.g);
        this.Y.i(this.s0.h);
        this.Z.i(this.s0.j);
        GfxSlider gfxSlider = this.B;
        gfxSlider.setLocked(null);
        GfxSlider gfxSlider2 = this.C;
        gfxSlider2.setLocked(null);
        this.L.setText(this.P);
        this.M.setText(this.Q);
        j(this.N, this.R);
        j(this.O, this.S);
        if (!this.T) {
            int i7 = 1;
            while (true) {
                TextView[] textViewArr = (TextView[]) this.Z.j;
                if (i7 >= textViewArr.length) {
                    break;
                }
                textViewArr[i7].setTextColor(this.q0);
                i7++;
            }
        }
        boolean z4 = this.w0;
        GfxGameConfig t20Var4 = this.s0;
        gfxSlider.setValue((z4 ? t20Var4.r : t20Var4.b) / 10.0f);
        boolean z5 = this.v0;
        GfxGameConfig t20Var5 = this.s0;
        gfxSlider2.setValue(z5 ? t20Var5.q : t20Var5.d);
        e();
        d();
        l(this.F, this.G, this.s0.f, false);
        l(this.H, this.I, this.s0.i, false);
        gfxSlider2.setEnabled(this.t0.c && this.g.n() != null);
        boolean zC = ll3.c(context);
        TextView textView = this.t;
        if (zC && this.t0 != null) {
            i(textView, this.b.getString(com.example.R.string.gs_limited_batt_saver));
            return;
        }
        int[] iArr3 = GfxProfileApplier.a;
        boolean[] zArr = new boolean[4];
        String[] strArr = new String[4];
        for (int i8 = 0; i8 < 4; i8++) {
            strArr[i8] = String.valueOf(GfxProfileApplier.a[i8]);
            zArr[i8] = !this.t0.a[i8];
        }
        i(textView, n(strArr, zArr, " Hz"));
    }

    public final void b() {
        float f;
        ArrayList arrayListC = this.c.c();
        Object[] objArr = {Integer.valueOf(arrayListC.size())};
        Context context = this.b;
        this.s.setText(context.getString(com.example.R.string.gs_library_count, objArr));
        LinearLayout linearLayout = this.z;
        linearLayout.removeAllViews();
        int i = 0;
        while (true) {
            int size = arrayListC.size();
            f = this.d;
            if (i >= size) {
                break;
            }
            GameEntry f00Var = (GameEntry) arrayListC.get(i);
            View viewInflate = this.i.inflate(com.example.R.layout.item_gf_game, (ViewGroup) linearLayout, false);
            if (i > 0) {
                ((ViewGroup.MarginLayoutParams) viewInflate.getLayoutParams()).topMargin = Math.round(f * 2.0f);
            }
            String str = f00Var.a;
            boolean zEquals = str.equals(this.r0);
            boolean zF = GfxProfileApplier.n(this.a, str).f();
            ((ZyBox) viewInflate).setBg(zEquals ? this.c0 : 0);
            ImageView imageView = (ImageView) viewInflate.findViewById(com.example.R.id.gf_game_icon);
            imageView.setOutlineProvider(new n20(0, this));
            imageView.setClipToOutline(true);
            c(str, imageView);
            TextView textView = (TextView) viewInflate.findViewById(com.example.R.id.gf_game_name);
            textView.setText(f00Var.b);
            textView.setTextColor(zEquals ? this.a0 : this.g0);
            TextView textView2 = (TextView) viewInflate.findViewById(com.example.R.id.gf_game_sub);
            textView2.setText(context.getString(!zF ? com.example.R.string.gs_custom_settings : com.example.R.string.gs_drv_default));
            textView2.setTextColor(!zF ? this.i0 : this.h0);
            viewInflate.findViewById(com.example.R.id.gf_game_check).setAlpha(zEquals ? 1.0f : 0.0f);
            viewInflate.setOnClickListener(new e1(this, 2, f00Var));
            linearLayout.addView(viewInflate);
            i++;
        }
        ScrollView scrollView = this.A;
        ViewGroup.LayoutParams layoutParams = scrollView.getLayoutParams();
        layoutParams.height = arrayListC.size() > 3 ? Math.round(f * 138.0f) : -2;
        scrollView.setLayoutParams(layoutParams);
    }

    public final void c(String str, ImageView imageView) {
        if (str == null) {
            imageView.setImageDrawable(null);
            return;
        }
        Drawable drawable = (Drawable) this.C0.get(str);
        if (drawable != null) {
            imageView.setImageDrawable(drawable);
            return;
        }
        imageView.setImageDrawable(null);
        imageView.setTag(str);
        this.f.execute(new a5(8, this, str, imageView));
    }

    public final void d() {
        String str;
        s20 s20Var = this.t0;
        Context context = this.b;
        TextView textView = this.y;
        if (s20Var != null && !s20Var.c) {
            textView.setText(context.getString(com.example.R.string.gs_not_supported));
            return;
        }
        boolean z = this.v0;
        GfxGameConfig t20Var = this.s0;
        int i = z ? t20Var.q : t20Var.d;
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append("%");
        if (i == 100) {
            str = " · " + context.getString(com.example.R.string.gs_res_native);
        } else {
            str = "";
        }
        sb.append(str);
        textView.setText(sb.toString());
    }

    public final void e() {
        boolean z = this.w0;
        GfxGameConfig t20Var = this.s0;
        float f = (z ? t20Var.r : t20Var.b) / 10.0f;
        this.x.setText(String.format(Locale.US, "%.1fx", Float.valueOf(f)));
        this.D.setSaturation(f);
    }

    public final void f() {
        String str = this.r0;
        if (str == null || this.t0 == null) {
            return;
        }
        GfxProfileApplier.v(this.a, str, this.s0);
        if (this.B0) {
            b();
        }
    }

    public final void g(boolean z) {
        if (z == this.B0) {
            return;
        }
        if (z && this.c.c().isEmpty()) {
            return;
        }
        this.B0 = z;
        int i = z ? this.c0 : this.d0;
        ZyBox zyBox = this.j;
        zyBox.setBg(i);
        float left = 0.0f;
        this.o.animate().rotation(z ? 180.0f : 0.0f).setDuration(250L).setInterpolator(AnimInterpolators.a).start();
        View view = this.m;
        if (!z) {
            view.setVisibility(8);
            return;
        }
        b();
        View view2 = zyBox;
        float top = 0.0f;
        while (view2 != null && view2 != this.p) {
            left += view2.getLeft();
            top += view2.getTop();
            view2 = view2.getParent() instanceof View ? (View) view2.getParent() : null;
        }
        float width = left + zyBox.getWidth();
        float f = this.d;
        ZyBox zyBox2 = this.k;
        zyBox2.setTranslationX(width - (240.0f * f));
        zyBox2.setTranslationY((f * 46.0f) + top);
        view.setVisibility(0);
    }

    public final void j(TextView textView, CharSequence charSequence) {
        if (this.T) {
            textView.setText(charSequence);
            return;
        }
        SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder(charSequence).append(' ');
        int length = spannableStringBuilderAppend.length();
        spannableStringBuilderAppend.append((CharSequence) "PREMIUM");
        spannableStringBuilderAppend.setSpan(new o20(this, textView.getContext()), length, spannableStringBuilderAppend.length(), 33);
        textView.setText(spannableStringBuilderAppend);
    }

    public final void l(ZyBox zyBox, ZyBox zyBox2, boolean z, boolean z2) {
        int i = z ? this.l0 : this.j0;
        int i2 = this.a0;
        int i3 = z ? i2 : this.k0;
        if (!z) {
            i2 = this.m0;
        }
        int i4 = i2;
        float f = z ? this.d * 18.0f : 0.0f;
        if (z2) {
            hd.t(0.0f, 1.0f, 300L, 0L, AnimInterpolators.h, new ZyBoxColorTweenCallback(zyBox, zyBox.getBg(), i, zyBox.getBorderColor(), i3, zyBox2, zyBox2.getBg(), i4, 0));
            zyBox2.animate().translationX(f).setDuration(300L).setInterpolator(AnimInterpolators.b).start();
        } else {
            zyBox.setBg(i);
            zyBox.setBorderColor(i3);
            zyBox2.setBg(i4);
            zyBox2.setTranslationX(f);
        }
    }

    public final String n(String[] strArr, boolean[] zArr, String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (int i2 = 0; i2 < strArr.length; i2++) {
            if (zArr[i2]) {
                arrayList.add(strArr[i2]);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size();
        int length = strArr.length;
        Context context = this.b;
        if (size == length) {
            return context.getString(com.example.R.string.gs_unsupported_device);
        }
        StringBuilder sb = new StringBuilder();
        while (i < arrayList.size()) {
            if (i > 0) {
                sb.append(i == arrayList.size() + (-1) ? " & " : ", ");
            }
            sb.append((String) arrayList.get(i));
            i++;
        }
        return context.getString(com.example.R.string.gs_unsupported_items, ((Object) sb) + str);
    }
}
