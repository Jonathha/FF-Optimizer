package com.example.ui.zayon;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.MainActivity;
import com.zayon.optimize.core.ZyCore;
import com.example.ui.zayon.FitFrame;
import com.example.ui.zayon.ZyBox;
import com.example.ui.zayon.gamespace.GameSpaceActivity;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Objects;
import java.util.function.IntConsumer;
import com.example.ui.zayon.gamespace.GameEntry;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/q31.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/q31.smali
 *
 * Fixed JADX control-flow duplications inside n(boolean) against q31.smali
 * (lines 3362-3913 and 4242-4377). Synthetics h31..l31, z21, e1 case 13,
 * l20/u6 case 24, and qc0 case 5 WindowInsetsApplyListener are implemented
 * inline using existing reconstructed classes.
 */
public final class TextureSheet {
    public static final int[] a1 = {com.example.R.string.gs_tex_l0, com.example.R.string.gs_tex_l1, com.example.R.string.gs_tex_l2, com.example.R.string.gs_tex_l3, com.example.R.string.gs_tex_l4};
    public static final int[][] b1 = {
        new int[]{com.example.R.drawable.ic_level_asli_aktif, com.example.R.drawable.ic_level_asli_mati},
        new int[]{com.example.R.drawable.ic_level_ringan_aktif, com.example.R.drawable.ic_level_ringan_mati},
        new int[]{com.example.R.drawable.ic_level_retro_aktif, com.example.R.drawable.ic_level_retro_mati},
        new int[]{com.example.R.drawable.ic_level_kotak_aktif, com.example.R.drawable.ic_level_kotak_mati},
        new int[]{com.example.R.drawable.ic_level_ekstrem_aktif, com.example.R.drawable.ic_level_ekstrem_mati}
    };
    public static final int[][] c1 = {new int[]{1, 0, 0}, new int[]{2, 1, 0}, new int[]{3, 1, 1}};
    public static final PathInterpolator d1 = new PathInterpolator(0.34f, 1.3f, 0.64f, 1.0f);
    public static final PathInterpolator e1 = new PathInterpolator(0.34f, 1.4f, 0.64f, 1.0f);
    public final PillToggleSwitch A;
    public int A0;
    public final TextureLevelSliderView B;
    public int B0;
    public final TextView C;
    public int C0;
    public final TextView D;
    public int D0;
    public final TextView E;
    public int E0;
    public final boolean F0;
    public final boolean G0;
    public final boolean H0;
    public boolean I0;
    public final View J;
    public final int J0;
    public final View K;
    public boolean K0;
    public final View L;
    public boolean L0;
    public final int M;
    public boolean M0;
    public final int N;
    public int N0;
    public final int O;
    public int O0;
    public final int P;
    public boolean P0;
    public final int Q;
    public boolean Q0;
    public final int R;
    public int R0;
    public final String S;
    public final ResolutionPreviewView T;
    public ValueAnimator T0;
    public final SteppedSliderView U;
    public ValueAnimator U0;
    public final SteppedSliderView V;
    public ValueAnimator V0;
    public final TextureSegmentedTabHelper W;
    public final TextureSegmentedTabHelper X;
    public final TextureSegmentedTabHelper Y;
    public final ZyBox Z;
    public final Activity a;
    public final TextView a0;
    public final ViewGroup b;
    public final TextView b0;
    public final ba3 c;
    public final TextView c0;
    public final String d;
    public final TextView d0;
    public final float e;
    public final TextView e0;
    public final View f;
    public final TextView f0;
    public final View g;
    public final TextView g0;
    public final View h;
    public final ImageView h0;
    public final View i;
    public final ImageView i0;
    public final View j;
    public final View j0;
    public final View k;
    public final View k0;
    public final View l;
    public final FrameLayout l0;
    public final View m;
    public final View m0;
    public final View n;
    public final View n0;
    public final View o;
    public final View o0;
    public final View p;
    public final View p0;
    public final ZyBox q;
    public final View q0;
    public final ZyBox r;
    public final View r0;
    public final ZyBox s;
    public final View s0;
    public final ZyBox t;
    public final View t0;
    public final View u;
    public final int u0;
    public final View v;
    public final int v0;
    public final View w;
    public GfxDeviceCapabilities w0;
    public final TexturePreviewView x;
    public boolean x0;
    public final PillToggleSwitch y;
    public boolean y0;
    public final PillToggleSwitch z;
    public int z0;
    public final TextView[] F = new TextView[4];
    public final ZyBox[] G = new ZyBox[5];
    public final ImageView[] H = new ImageView[5];
    public final TextView[] I = new TextView[5];
    public int S0 = -2;
    public final ValueAnimator[] W0 = new ValueAnimator[4];
    public final ValueAnimator[] X0 = new ValueAnimator[5];
    public final int[] Y0 = new int[4];
    public final int[] Z0 = {-1, -1, -1, -1, -1};

    public TextureSheet(Activity activity, ViewGroup viewGroup, GameEntry f00Var, Bitmap bitmap, boolean z, GfxDeviceCapabilities u20Var, ba3 ba3Var) {
        this.a = activity;
        this.b = viewGroup;
        this.c = ba3Var;
        String str = f00Var.a;
        this.d = str;
        String str2 = f00Var.b;
        this.S = str2;
        this.e = activity.getResources().getDisplayMetrics().density;
        this.M = activity.getColor(com.example.R.color.zy_on_accent);
        this.N = activity.getColor(com.example.R.color.zy_text_soft);
        this.O = activity.getColor(com.example.R.color.zy_text_hi);
        this.P = activity.getColor(com.example.R.color.zy_text_dim);
        this.u0 = activity.getColor(com.example.R.color.zy_text_mute);
        this.Q = activity.getColor(com.example.R.color.zy_tx_hold_bd);
        this.R = activity.getColor(com.example.R.color.zy_tx_hold_bd_on);
        View viewInflate = LayoutInflater.from(activity).inflate(com.example.R.layout.gs_tex_panel, viewGroup, false);
        this.f = viewInflate;
        this.g = viewInflate.findViewById(com.example.R.id.tx_scrim);
        this.h = viewInflate.findViewById(com.example.R.id.tx_controls);
        this.i = viewInflate.findViewById(com.example.R.id.tx_info);
        this.j = viewInflate.findViewById(com.example.R.id.tx_line);
        this.k = viewInflate.findViewById(com.example.R.id.tx_handle);
        this.C = (TextView) viewInflate.findViewById(com.example.R.id.tx_tag_before);
        this.l = viewInflate.findViewById(com.example.R.id.tx_tag_after);
        ZyBox zyBox = (ZyBox) viewInflate.findViewById(com.example.R.id.tx_hold);
        this.q = zyBox;
        this.m = viewInflate.findViewById(com.example.R.id.tx_overlay);
        this.n = viewInflate.findViewById(com.example.R.id.tx_main_lock);
        this.D = (TextView) viewInflate.findViewById(com.example.R.id.tx_level_name);
        this.o = viewInflate.findViewById(com.example.R.id.tx_cost_row);
        this.E = (TextView) viewInflate.findViewById(com.example.R.id.tx_cost);
        this.r = (ZyBox) viewInflate.findViewById(com.example.R.id.tx_banner);
        this.t = (ZyBox) viewInflate.findViewById(com.example.R.id.tx_reset);
        this.s = (ZyBox) viewInflate.findViewById(com.example.R.id.tx_save);
        this.p = viewInflate.findViewById(com.example.R.id.tx_seg_ind);
        this.u = viewInflate.findViewById(com.example.R.id.tx_dlg);
        this.v = viewInflate.findViewById(com.example.R.id.tx_dlg_scrim);
        this.w = viewInflate.findViewById(com.example.R.id.tx_dlg_card);
        ((FitFrame) viewInflate.findViewById(com.example.R.id.tx_fit)).b(880.0f);
        this.j0 = viewInflate.findViewById(com.example.R.id.tx_col);
        this.k0 = viewInflate.findViewById(com.example.R.id.tx_sample);
        this.a0 = (TextView) viewInflate.findViewById(com.example.R.id.tx_game_sub);
        this.Z = (ZyBox) viewInflate.findViewById(com.example.R.id.tx_card);
        this.h0 = (ImageView) viewInflate.findViewById(com.example.R.id.tx_card_icon);
        this.b0 = (TextView) viewInflate.findViewById(com.example.R.id.tx_card_title);
        this.c0 = (TextView) viewInflate.findViewById(com.example.R.id.tx_card_text);
        this.m0 = viewInflate.findViewById(com.example.R.id.tx_card_ok);
        this.n0 = viewInflate.findViewById(com.example.R.id.tx_try);
        this.o0 = viewInflate.findViewById(com.example.R.id.mr_controls);
        this.p0 = viewInflate.findViewById(com.example.R.id.mr_res);
        this.q0 = viewInflate.findViewById(com.example.R.id.mr_sat);
        this.r0 = viewInflate.findViewById(com.example.R.id.mr_color);
        this.s0 = viewInflate.findViewById(com.example.R.id.mr_fps);
        this.t0 = viewInflate.findViewById(com.example.R.id.mr_info);
        this.f0 = (TextView) viewInflate.findViewById(com.example.R.id.mr_res_value);
        this.g0 = (TextView) viewInflate.findViewById(com.example.R.id.mr_sat_value);
        this.i0 = (ImageView) viewInflate.findViewById(com.example.R.id.tx_reset_icon);
        this.d0 = (TextView) viewInflate.findViewById(com.example.R.id.tx_reset_text);
        this.e0 = (TextView) viewInflate.findViewById(com.example.R.id.tx_save_text);
        GfxProfileApplier.A(activity);
        boolean zVxState = ZyCore.vxState();
        this.F0 = zVxState;
        GfxProfileApplier.A(activity);
        int iVxReason = ZyCore.vxReason();
        this.v0 = zVxState ? 0 : iVxReason;
        if (iVxReason == 5) {
            ((TextView) viewInflate.findViewById(com.example.R.id.tx_info_text)).setText(activity.getString(com.example.R.string.gs_tex_info) + "\n" + activity.getString(com.example.R.string.gs_tex_info_all));
        }
        this.G0 = z;
        boolean zY = GfxProfileApplier.y(activity, str);
        this.H0 = zY;
        this.x0 = u20Var != null;
        this.w0 = u20Var != null ? u20Var : new GfxDeviceCapabilities();
        this.I0 = ZyCore.premiumVerified();
        int[] iArrFeatureInfo = ZyCore.featureInfo(2);
        this.J0 = (iArrFeatureInfo == null || iArrFeatureInfo.length <= 0) ? -1 : iArrFeatureInfo[0];
        GfxGameConfig t20VarN = GfxProfileApplier.n(activity, str);
        this.K0 = t20VarN.k;
        this.N0 = t20VarN.l;
        this.O0 = t20VarN.m;
        this.L0 = t20VarN.n;
        this.M0 = t20VarN.o;
        this.y0 = t20VarN.p;
        this.z0 = t20VarN.q;
        this.A0 = t20VarN.r;
        this.B0 = t20VarN.s;
        this.C0 = t20VarN.t;
        this.D0 = (!zVxState || zY) ? 1 : 0;
        ViewGroup viewGroup2 = (ViewGroup) viewInflate.findViewById(com.example.R.id.tx_tab0);
        ViewGroup viewGroup3 = (ViewGroup) viewInflate.findViewById(com.example.R.id.tx_tab1);
        this.W = new TextureSegmentedTabHelper(
                this,
                viewInflate.findViewById(com.example.R.id.tx_tab_box),
                viewInflate.findViewById(com.example.R.id.tx_tab_ind),
                new View[]{viewGroup2, viewGroup3},
                new TextView[]{(TextView) viewGroup2.getChildAt(1), (TextView) viewGroup3.getChildAt(1)},
                new ImageView[]{(ImageView) viewGroup2.getChildAt(0), (ImageView) viewGroup3.getChildAt(0)},
                2.0f,
                this::r);
        ((TextView) viewInflate.findViewById(com.example.R.id.tx_game_name)).setText(str2);
        if (bitmap != null) {
            ((ImageView) viewInflate.findViewById(com.example.R.id.tx_game_art)).setImageBitmap(bitmap);
        }
        TexturePreviewView b31Var = new TexturePreviewView(activity);
        this.x = b31Var;
        ((FrameLayout) viewInflate.findViewById(com.example.R.id.tx_preview_slot)).addView(b31Var, new FrameLayout.LayoutParams(-1, -1));
        ResolutionPreviewView hg0Var = new ResolutionPreviewView(activity, activity.getString(com.example.R.string.gs_mr_hud_zone));
        this.T = hg0Var;
        ((FrameLayout) viewInflate.findViewById(com.example.R.id.tx_preview_slot)).addView(hg0Var, new FrameLayout.LayoutParams(-1, -1));
        View viewFindViewById = viewInflate.findViewById(com.example.R.id.tx_preview_box);
        viewFindViewById.addOnLayoutChangeListener((v, left, top, right, bottom, oldLeft, oldTop, oldRight, oldBottom) -> l());
        viewFindViewById.setOnTouchListener((view2, motionEvent) -> {
            if (!m()) {
                return false;
            }
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0 && actionMasked != 2) {
                return true;
            }
            view2.getParent().requestDisallowInterceptTouchEvent(true);
            float x = motionEvent.getX() / Math.max(1, view2.getWidth());
            this.x.v = Math.max(0.02f, Math.min(0.98f, x));
            this.x.invalidate();
            this.T.z = Math.max(0.02f, Math.min(0.98f, x));
            this.T.invalidate();
            l();
            return true;
        });
        zyBox.setOnTouchListener((view2, motionEvent) -> {
            if (!m()) {
                return false;
            }
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                q(true);
                return true;
            }
            if (actionMasked == 1 || actionMasked == 3) {
                q(false);
                return true;
            }
            return true;
        });
        PillToggleSwitch d31Var = new PillToggleSwitch(activity, 20.0f);
        this.y = d31Var;
        FrameLayout frameLayout = (FrameLayout) viewInflate.findViewById(com.example.R.id.tx_main_slot);
        frameLayout.addView(d31Var, new FrameLayout.LayoutParams(c(44.0f), c(26.0f), 17));
        frameLayout.setOnClickListener(view2 -> {
            if (this.D0 != 1) {
                if (!g() && !this.P0) {
                    if (this.K0) {
                        this.K0 = false;
                        n(true);
                    } else if (!this.a.getSharedPreferences("zayon_tex_ui", 0).getBoolean("tekstur_consent_seen", false)) {
                        j(0);
                    } else {
                        this.K0 = true;
                        n(true);
                    }
                }
            } else if (!this.P0 && s() == 3) {
                this.y0 = !this.y0;
                n(true);
            }
        });
        this.l0 = frameLayout;
        int[] iArr = {com.example.R.id.tx_seg0, com.example.R.id.tx_seg1, com.example.R.id.tx_seg2, com.example.R.id.tx_seg3};
        for (int i = 0; i < 4; i++) {
            View viewFindViewById2 = this.f.findViewById(iArr[i]);
            View childAt = ((ViewGroup) viewFindViewById2).getChildAt(0);
            if (!(childAt instanceof TextView)) {
                childAt = ((ViewGroup) childAt).getChildAt(0);
            }
            this.F[i] = (TextView) childAt;
            final int presetIdx = i;
            viewFindViewById2.setOnClickListener(view2 -> {
                if (d() && !this.Q0 && presetIdx != this.N0) {
                    this.N0 = presetIdx;
                    if (presetIdx < 3) {
                        int[] iArr3 = c1[presetIdx];
                        this.O0 = iArr3[0];
                        this.L0 = iArr3[1] == 1;
                        this.M0 = iArr3[2] == 1;
                    }
                    n(true);
                }
            });
        }
        this.J = this.f.findViewById(com.example.R.id.tx_seg2_token);
        this.f.findViewById(com.example.R.id.tx_seg).addOnLayoutChangeListener((view2, left, top, right, bottom, oldLeft, oldTop, oldRight, oldBottom) -> {
            int iRound = Math.round((right - left) / 4.0f);
            View view3 = this.p;
            ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
            if (layoutParams.width != iRound) {
                layoutParams.width = iRound;
                view3.setLayoutParams(layoutParams);
            }
            int i12 = this.N0;
            if (i12 >= 0 && i12 <= 3) {
                ValueAnimator valueAnimator = this.T0;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    view3.setTranslationX(this.N0 * iRound);
                }
            }
        });
        TextureLevelSliderView a31Var = new TextureLevelSliderView(activity);
        this.B = a31Var;
        ((FrameLayout) this.f.findViewById(com.example.R.id.tx_bar_slot)).addView(a31Var, new FrameLayout.LayoutParams(-1, -1));
        a31Var.r = new TextureScaleTweenCallback(this, 0);
        LinearLayout levelRow = (LinearLayout) this.f.findViewById(com.example.R.id.tx_levels);
        float f = this.e;
        Activity activity2 = this.a;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(activity2);
        View[] viewArr = new View[2];
        for (int i9 = 0; i9 < 5; i9++) {
            FrameLayout frameLayout2 = new FrameLayout(activity2);
            frameLayout2.setClipChildren(false);
            final int levelIdx = i9;
            frameLayout2.setOnClickListener(view2 -> k(levelIdx));
            LinearLayout linearLayout = new LinearLayout(activity2);
            linearLayout.setOrientation(0);
            linearLayout.setGravity(16);
            linearLayout.setClipChildren(false);
            ZyBox zyBoxC = ZyBox.c(activity2, 3.0f, false, 0.0f);
            zyBoxC.setShadowsA(new BoxShadow(0.0f, 0.0f, f, activity2.getColor(com.example.R.color.zy_white_08)));
            zyBoxC.setShadowsB(
                    new BoxShadow(0.0f, 0.0f, f, activity2.getColor(com.example.R.color.zy_accent_60)),
                    new BoxShadow(0.0f, f * 8.0f, 0.0f, activity2.getColor(com.example.R.color.zy_glow_45)));
            ImageView imageView = new ImageView(activity2);
            imageView.setImportantForAccessibility(2);
            zyBoxC.addView(imageView, new FrameLayout.LayoutParams(c(16.0f), c(16.0f)));
            linearLayout.addView(zyBoxC, new LinearLayout.LayoutParams(c(16.0f), c(16.0f)));
            TextView textView = new TextView(activity2);
            textView.setIncludeFontPadding(false);
            textView.setSingleLine(true);
            textView.setTextSize(10.0f);
            textView.setTypeface(FontResourcesCompat.a(activity2, com.example.R.font.chakra_petch_semibold));
            textView.setText(a1[i9]);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMarginStart(c(5.0f));
            linearLayout.addView(textView, layoutParams);
            if (i9 == 3) {
                ImageView imageView2 = new ImageView(activity2);
                imageView2.setImageResource(com.example.R.drawable.ic_token_flat);
                imageView2.setImportantForAccessibility(2);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(c(12.0f), c(12.0f));
                layoutParams2.setMarginStart(c(4.0f));
                linearLayout.addView(imageView2, layoutParams2);
                viewArr[0] = imageView2;
            }
            frameLayout2.addView(linearLayout, new FrameLayout.LayoutParams(-2, -1, 17));
            if (i9 == 4) {
                View viewInflate2 = layoutInflaterFrom.inflate(com.example.R.layout.gs_tex_premium_tag, frameLayout2, false);
                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2, 8388661);
                layoutParams3.topMargin = -c(13.0f);
                frameLayout2.addView(viewInflate2, layoutParams3);
                viewArr[1] = viewInflate2;
            }
            levelRow.addView(frameLayout2, new LinearLayout.LayoutParams(0, -1, 1.0f));
            this.G[i9] = zyBoxC;
            this.H[i9] = imageView;
            this.I[i9] = textView;
        }
        this.K = viewArr[0];
        this.L = viewArr[1];
        this.z = t(com.example.R.id.tx_sharp, com.example.R.string.gs_tex_sharp, com.example.R.string.gs_tex_sharp_sub, new TextureSheetRunnable(this, 1));
        this.A = t(com.example.R.id.tx_hard, com.example.R.string.gs_tex_hard, com.example.R.string.gs_tex_hard_sub, new TextureSheetRunnable(this, 2));
        this.t.setOnClickListener(view2 -> {
            int iS = s();
            if (iS == 0) {
                if (d()) {
                    this.O0 = 0;
                    this.L0 = false;
                    this.M0 = false;
                    this.N0 = -1;
                    n(true);
                }
            } else if (iS == 3) {
                if (!this.P0 && !this.Q0 && s() == 3 && this.y0) {
                    this.z0 = 70;
                    this.A0 = 10;
                    this.B0 = 0;
                    this.C0 = 3;
                    n(true);
                }
            } else if ((iS == 1 || iS == 4) && !this.P0 && !this.Q0) {
                try {
                    this.a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://zayon.site/grafik-ringan")));
                } catch (RuntimeException unused) {
                }
            }
        });
        this.s.setOnClickListener(view2 -> {
            int iS2 = s();
            if (iS2 == 0 || iS2 == 3) {
                o();
            } else if (iS2 == 4) {
                GfxDeviceCapabilities u20Var2 = this.w0;
                if (u20Var2.b || u20Var2.c) {
                    o();
                }
            } else if (iS2 != 1) {
                if (!this.P0) {
                    this.P0 = true;
                    b();
                    GameSpaceActivity gameSpaceActivity = (GameSpaceActivity) this.c.i;
                    Intent intent = new Intent(gameSpaceActivity, (Class<?>) MainActivity.class);
                    intent.addFlags(603979776);
                    intent.putExtra("com.zayon.optimize.OPEN_PAIR", true);
                    try {
                        gameSpaceActivity.startActivity(intent);
                    } catch (RuntimeException unused) {
                    }
                }
            } else if (this.w0.a) {
                r(1);
            }
        });
        SteppedSliderView jg0Var = new SteppedSliderView(activity, 9, 6.0f);
        this.U = jg0Var;
        ((FrameLayout) this.f.findViewById(com.example.R.id.mr_res_slot)).addView(jg0Var, new FrameLayout.LayoutParams(-1, -1));
        jg0Var.t = new TextureScaleTweenCallback(this, 2);
        ViewGroup viewGroup4 = (ViewGroup) this.f.findViewById(com.example.R.id.mr_res_scale);
        viewGroup4.addOnLayoutChangeListener(new z00(4, viewGroup4));
        SteppedSliderView jg0Var2 = new SteppedSliderView(activity, 13, 0.0f);
        this.V = jg0Var2;
        int[] iArr2 = {
            this.a.getColor(com.example.R.color.zy_tx_sat_0),
            this.a.getColor(com.example.R.color.zy_tx_sat_1),
            this.a.getColor(com.example.R.color.zy_tx_sat_2),
            this.a.getColor(com.example.R.color.zy_tx_sat_3),
            this.a.getColor(com.example.R.color.zy_tx_sat_4)
        };
        Typeface typefaceA = FontResourcesCompat.a(activity, com.example.R.font.oxanium_semibold);
        int i13 = this.P;
        jg0Var2.B = iArr2;
        jg0Var2.C = 0.8f;
        jg0Var2.D = 0.1f;
        jg0Var2.E = (jg0Var2.u * 0.1f) + 0.8f;
        jg0Var2.F = "0.8x";
        jg0Var2.G = "2.0x";
        Paint paint = jg0Var2.I;
        paint.setTypeface(typefaceA);
        paint.setTextSize(TypedValue.applyDimension(2, 10.0f, jg0Var2.getResources().getDisplayMetrics()));
        paint.setColor(i13);
        jg0Var2.a();
        jg0Var2.d(jg0Var2.getWidth());
        jg0Var2.invalidate();
        ((FrameLayout) this.f.findViewById(com.example.R.id.mr_sat_slot)).addView(jg0Var2, new FrameLayout.LayoutParams(-1, -1));
        jg0Var2.t = new TextureScaleTweenCallback(this, 3);
        this.X = p(com.example.R.id.mr_color_seg, com.example.R.id.mr_color_ind, new int[]{com.example.R.id.mr_color0, com.example.R.id.mr_color1, com.example.R.id.mr_color2}, i15 -> {
            if (h() && i15 != this.B0) {
                this.B0 = i15;
                n(true);
            }
        });
        this.Y = p(com.example.R.id.mr_fps_seg, com.example.R.id.mr_fps_ind, new int[]{com.example.R.id.mr_fps0, com.example.R.id.mr_fps1, com.example.R.id.mr_fps2, com.example.R.id.mr_fps3}, i16 -> {
            if (h() && i16 != this.C0) {
                this.C0 = i16;
                n(true);
            }
        });
        this.f.findViewById(com.example.R.id.tx_back).setOnClickListener(view2 -> {
            if (!this.P0) {
                this.P0 = true;
                b();
            }
        });
        this.g.setOnClickListener(view2 -> {
            if (this.Q0) {
                a(false);
            } else if (!this.P0) {
                this.P0 = true;
                b();
            }
        });
        this.v.setOnClickListener(view2 -> a(false));
        this.f.findViewById(com.example.R.id.tx_dlg_cancel).setOnClickListener(view2 -> a(false));
        this.f.findViewById(com.example.R.id.tx_dlg_ok).setOnClickListener(view2 -> a(true));
        n(false);
        View view2 = this.f;
        View panel = view2.findViewById(com.example.R.id.tx_fit);
        ViewCompat.setOnApplyWindowInsetsListener(view2, (view, ka1Var) -> {
            Insets a60VarH = ka1Var.getInsets(WindowInsetsCompat.Type.displayCutout());
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) panel.getLayoutParams();
            int i2 = a60VarH.left;
            int i3 = a60VarH.bottom;
            int i4 = a60VarH.right;
            int i5 = a60VarH.top;
            if (layoutParams.leftMargin == i2 && layoutParams.topMargin == i5 && layoutParams.rightMargin == i4 && layoutParams.bottomMargin == i3) {
                return ka1Var;
            }
            layoutParams.setMargins(i2, i5, i4, i3);
            panel.setLayoutParams(layoutParams);
            return ka1Var;
        });
        viewGroup.addView(this.f, new ViewGroup.LayoutParams(-1, -1));
        ViewCompat.requestApplyInsets(this.f);
        View view3 = this.f;
        view3.setAlpha(0.0f);
        view3.setLayerType(2, null);
        view3.animate().alpha(1.0f).setDuration(150L).setInterpolator(AnimInterpolators.h).withEndAction(new TextureSheetRunnable(this, 4)).start();
        new Thread(new MergedRunnable(6, this, this.a.getApplicationContext(), !this.x0), "zayon-mr-caps").start();
    }

    public static void e(View view, boolean z, float f, long j) {
        boolean z2 = view.getVisibility() == 0;
        view.setVisibility(z ? 0 : 8);
        view.animate().cancel();
        if (z) {
            if (!z2 || j == 0) {
                view.setAlpha(f);
            } else {
                view.animate().alpha(f).setDuration(j).setInterpolator(AnimInterpolators.h).start();
            }
        }
    }

    public final void a(boolean z) {
        if (this.Q0) {
            this.Q0 = false;
            Activity activity = this.a;
            if (z && this.R0 == 1) {
                new TextureSheetRunnable(this, 3).run();
            } else if (z) {
                activity.getSharedPreferences("zayon_tex_ui", 0).edit().putBoolean("tekstur_consent_seen", true).apply();
                this.K0 = true;
                n(true);
            }
            ViewPropertyAnimator duration = this.v.animate().alpha(0.0f).setDuration(220L);
            PathInterpolator pathInterpolator = AnimInterpolators.h;
            duration.setInterpolator(pathInterpolator).start();
            this.w.animate().alpha(0.0f).scaleX(0.94f).scaleY(0.94f).setDuration(220L).setInterpolator(pathInterpolator).withEndAction(new TextureSheetRunnable(this, 0)).start();
        }
    }

    public final void b() {
        this.P0 = true;
        View view = this.f;
        view.animate().cancel();
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = this.b;
        if (parent == viewGroup) {
            viewGroup.removeView(view);
            ((GameSpaceActivity) this.c.i).E0 = null;
        }
    }

    public final int c(float f) {
        return Math.round(f * this.e);
    }

    public final boolean d() {
        return this.K0 && !g();
    }

    public final void f(ViewGroup viewGroup, int i) {
        boolean z = true;
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt.getVisibility() != 8) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                int iC = z ? 0 : c(i);
                if (marginLayoutParams.topMargin != iC) {
                    marginLayoutParams.topMargin = iC;
                    childAt.setLayoutParams(marginLayoutParams);
                }
                z = false;
            }
        }
    }

    public final boolean g() {
        return !this.F0 || this.G0 || this.H0;
    }

    public final boolean h() {
        int iS = s();
        return (iS == 3 && this.y0) || iS == 4;
    }

    public final void i(GfxDeviceCapabilities u20Var) {
        boolean z;
        if (this.P0) {
            return;
        }
        if (this.x0) {
            boolean z2 = u20Var.a;
            GfxDeviceCapabilities u20Var2 = this.w0;
            z = z2 == u20Var2.a && u20Var.b == u20Var2.b && u20Var.c == u20Var2.c && u20Var.d == u20Var2.d;
        } else {
            z = false;
        }
        this.w0 = u20Var;
        this.x0 = true;
        if (z || s() == 0) {
            return;
        }
        n(false);
    }

    public final void j(int i) {
        if (this.Q0 || this.P0) {
            return;
        }
        this.Q0 = true;
        this.R0 = i;
        boolean z = i == 1;
        View view = this.f;
        ZyBox zyBox = (ZyBox) view.findViewById(com.example.R.id.tx_dlg_icon_box);
        int i2 = z ? com.example.R.color.zy_gold_12 : com.example.R.color.zy_accent_14;
        Activity activity = this.a;
        zyBox.setBg(activity.getColor(i2));
        ImageView imageView = (ImageView) view.findViewById(com.example.R.id.tx_dlg_icon);
        imageView.setImageResource(z ? com.example.R.drawable.ic_workspace_premium : com.example.R.drawable.ic_tekstur_ringan);
        imageView.setColorFilter(activity.getColor(z ? com.example.R.color.zy_gold : com.example.R.color.zy_accent));
        ((TextView) view.findViewById(com.example.R.id.tx_dlg_title)).setText(z ? com.example.R.string.gs_tex_pm_title : com.example.R.string.gs_tex_title);
        ((TextView) view.findViewById(com.example.R.id.tx_dlg_body)).setText(z ? com.example.R.string.gs_tex_pm_body : com.example.R.string.gs_tex_consent);
        ((TextView) view.findViewById(com.example.R.id.tx_dlg_ok_text)).setText(z ? com.example.R.string.gs_tex_pm_view : com.example.R.string.gs_tex_enable);
        View view2 = this.u;
        view2.animate().cancel();
        view2.setAlpha(1.0f);
        view2.setVisibility(0);
        View view3 = this.v;
        view3.setAlpha(0.0f);
        View view4 = this.w;
        view4.setAlpha(0.0f);
        view4.setScaleX(0.94f);
        view4.setScaleY(0.94f);
        ViewPropertyAnimator duration = view3.animate().alpha(1.0f).setDuration(250L);
        PathInterpolator pathInterpolator = AnimInterpolators.h;
        duration.setInterpolator(pathInterpolator).start();
        view4.animate().alpha(1.0f).setDuration(200L).setInterpolator(pathInterpolator).start();
        view4.animate().scaleX(1.0f).scaleY(1.0f).setDuration(340L).setInterpolator(e1).start();
    }

    public final void k(int i) {
        if (!d() || this.Q0) {
            return;
        }
        if (i == 4 && !this.I0) {
            j(1);
        } else if (i != this.O0) {
            this.O0 = i;
            this.N0 = 3;
            n(true);
        }
    }

    public final void l() {
        float width = this.x.v * this.f.findViewById(com.example.R.id.tx_preview_box).getWidth();
        float f = this.e;
        this.j.setTranslationX(width - f);
        this.k.setTranslationX(width - (f * 16.0f));
    }

    public final boolean m() {
        int iS = s();
        if (iS == 0) {
            return d();
        }
        if (iS == 1) {
            return true;
        }
        if (iS == 3) {
            return this.y0;
        }
        if (iS != 4) {
            return false;
        }
        GfxDeviceCapabilities u20Var = this.w0;
        return (u20Var.c && this.B0 > 0) || (u20Var.b && this.A0 != 10);
    }

    public final void n(boolean z) {
        int iS = s();
        int i23 = this.D0;
        boolean z7 = i23 == 0;
        long j = z ? 250L : 0L;
        this.W.a(i23, z);
        TexturePreviewView b31Var = this.x;
        b31Var.setVisibility(z7 ? 0 : 4);
        ResolutionPreviewView hg0Var = this.T;
        hg0Var.setVisibility(z7 ? 4 : 0);
        SteppedSliderView jg0Var3 = this.V;
        SteppedSliderView jg0Var4 = this.U;
        TextureLevelSliderView a31Var = this.B;
        View view = this.h;
        PillToggleSwitch d31Var = this.y;
        View view2 = this.o0;
        if (z7) {
            boolean zG = g();
            boolean zD = d();
            long j2 = z ? 250L : 0L;
            d31Var.a(this.K0 && !zG, zG, z);
            if (iS == 1) {
                b31Var.g(true, 2, true, false);
            } else {
                b31Var.g(zD, this.O0, this.L0, this.M0);
            }
            e(view, iS != 1, zD ? 1.0f : 0.38f, j2);
            a31Var.setEnabled(zD);
            view2.setVisibility(8);
        } else {
            boolean zH = h();
            long j3 = z ? 250L : 0L;
            boolean z8 = this.y0 && iS != 2;
            boolean z2 = iS == 2;
            d31Var.a(z8, z2, z);
            boolean zM = m();
            int i2 = iS == 4 ? 100 : this.z0;
            GfxDeviceCapabilities u20Var = this.w0;
            int i3 = u20Var.c ? this.B0 : 0;
            int i4 = u20Var.b ? this.A0 : 10;
            boolean z3 = zM != hg0Var.t || i3 != hg0Var.x || i4 != hg0Var.y;
            hg0Var.t = zM;
            hg0Var.x = i3;
            hg0Var.y = i4;
            if (z3 || !hg0Var.v) {
                Paint paint = hg0Var.i;
                if (i3 == 0 && i4 == 10) {
                    paint.setColorFilter(null);
                } else {
                    ColorMatrix colorMatrix = new ColorMatrix();
                    int i5 = hg0Var.x;
                    if (i5 == 1) {
                        ColorMatrix colorMatrix2 = new ColorMatrix();
                        colorMatrix2.setScale(1.14f, 1.14f, 1.14f, 1.0f);
                        colorMatrix.postConcat(colorMatrix2);
                        ColorMatrix colorMatrix3 = new ColorMatrix();
                        colorMatrix3.setSaturation(1.2f);
                        colorMatrix.postConcat(colorMatrix3);
                    } else if (i5 == 2) {
                        ColorMatrix colorMatrix4 = new ColorMatrix();
                        colorMatrix4.setScale(1.1f, 1.1f, 1.1f, 1.0f);
                        colorMatrix.postConcat(colorMatrix4);
                        colorMatrix.postConcat(new ColorMatrix(new float[]{
                            1.22f, 0.0f, 0.0f, 0.0f, -28.050003f,
                            0.0f, 1.22f, 0.0f, 0.0f, -28.050003f,
                            0.0f, 0.0f, 1.22f, 0.0f, -28.050003f,
                            0.0f, 0.0f, 0.0f, 1.0f, 0.0f
                        }));
                        ColorMatrix colorMatrix5 = new ColorMatrix();
                        colorMatrix5.setSaturation(1.3f);
                        colorMatrix.postConcat(colorMatrix5);
                    }
                    int i6 = hg0Var.y;
                    if (i6 != 10) {
                        ColorMatrix colorMatrix6 = new ColorMatrix();
                        colorMatrix6.setSaturation(i6 / 10.0f);
                        colorMatrix.postConcat(colorMatrix6);
                    }
                    paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                }
            }
            float fMax = Math.max(1, Math.min(100, i2));
            if (!hg0Var.v) {
                hg0Var.v = true;
                ValueAnimator valueAnimator2 = hg0Var.A;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                hg0Var.s = fMax;
                hg0Var.r = fMax;
                String str = hg0Var.m;
                Typeface typeface = hg0Var.n;
                Typeface typeface2 = hg0Var.o;
                Runnable previewReady = hg0Var::c;
                if (ResolutionPreviewView.B != null && str.equals(ResolutionPreviewView.C)) {
                    previewReady.run();
                } else {
                    ResolutionPreviewView.E.add(previewReady);
                    if (!str.equals(ResolutionPreviewView.D)) {
                        ResolutionPreviewView.D = str;
                        Handler handler = new Handler(Looper.getMainLooper());
                        new Thread(() -> {
                            Bitmap bitmapA;
                            try {
                                bitmapA = ResolutionPreviewView.a(str, typeface, typeface2);
                            } catch (Throwable unused) {
                                bitmapA = null;
                            }
                            final Bitmap resultBitmap = bitmapA;
                            handler.post(() -> {
                                if (str.equals(ResolutionPreviewView.D)) {
                                    ResolutionPreviewView.D = null;
                                    ArrayList arrayList = ResolutionPreviewView.E;
                                    ArrayList arrayListCopy = new ArrayList(arrayList);
                                    arrayList.clear();
                                    if (resultBitmap == null) {
                                        return;
                                    }
                                    ResolutionPreviewView.B = resultBitmap;
                                    ResolutionPreviewView.C = str;
                                    for (int iIdx = 0; iIdx < arrayListCopy.size(); iIdx++) {
                                        ((Runnable) arrayListCopy.get(iIdx)).run();
                                    }
                                }
                            });
                        }, "zayon-mr-preview").start();
                    }
                }
            } else if (fMax != hg0Var.s) {
                ValueAnimator valueAnimator = hg0Var.A;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                hg0Var.s = fMax;
                float f3 = hg0Var.r;
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                hg0Var.A = valueAnimatorOfFloat;
                valueAnimatorOfFloat.setDuration(340L);
                hg0Var.A.setInterpolator(new PathInterpolator(0.33f, 1.0f, 0.68f, 1.0f));
                hg0Var.A.addUpdateListener(new ViewValueAnimatorListener(hg0Var, f3, fMax, 0));
                hg0Var.A.start();
            } else if (z3) {
                hg0Var.c();
            }
            view.setVisibility(8);
            this.p0.setVisibility(iS != 4 ? 0 : 8);
            this.q0.setVisibility(this.w0.b ? 0 : 8);
            this.r0.setVisibility(this.w0.c ? 0 : 8);
            this.s0.setVisibility((this.w0.d && iS != 4) ? 0 : 8);
            boolean z5 = iS != 4 || this.w0.b || this.w0.c;
            e(view2, z5, zH ? 1.0f : 0.38f, j3);
            jg0Var4.setEnabled(zH);
            jg0Var3.setEnabled(zH);
        }
        boolean zM2 = m();
        this.C.setText(zM2 ? com.example.R.string.gs_tex_before : com.example.R.string.gs_tex_orig);
        if (!zM2) {
            q(false);
        }
        ZyBox zyBox = this.q;
        zyBox.setVisibility(iS == 1 ? 8 : 0);
        this.k0.setVisibility(iS == 1 ? 0 : 8);
        this.m.setVisibility(iS == 2 ? 0 : 8);
        View[] viewArr = {this.j, this.k, this.l, zyBox};
        for (int i28 = 0; i28 < 4; i28++) {
            View view3 = viewArr[i28];
            view3.animate().cancel();
            view3.animate().alpha(zM2 ? 1.0f : 0.0f).setDuration(j).setInterpolator(AnimInterpolators.h).start();
        }
        boolean z9 = this.F0;
        Activity activity = this.a;
        String string;
        if (iS == 0) {
            string = activity.getString(com.example.R.string.gs_tex_enable_for, this.S);
        } else {
            int i11;
            if (iS == 3) {
                i11 = com.example.R.string.gs_mr_enable;
            } else if (iS == 2) {
                i11 = com.example.R.string.gs_tex_ov_access;
            } else if (iS == 4) {
                i11 = com.example.R.string.gs_mr_na_row;
            } else {
                i11 = z9 ? com.example.R.string.gs_tx_na_game : com.example.R.string.gs_tx_na_phone;
            }
            string = activity.getString(i11);
        }
        TextView textView = this.a0;
        textView.setText(string);
        int i30 = this.N;
        textView.setTextColor((iS == 0 || iS == 3) ? i30 : this.u0);
        FrameLayout frameLayout = this.l0;
        frameLayout.setVisibility((iS == 0 || iS == 3 || iS == 2) ? 0 : 8);
        frameLayout.setContentDescription(activity.getString(z7 ? com.example.R.string.gs_tex_title : com.example.R.string.gs_mr_title));
        this.n.setVisibility(iS == 2 ? 0 : 8);
        ZyBox zyBox2 = this.Z;
        zyBox2.setVisibility((iS == 1 || iS == 4) ? 0 : 8);
        if (iS == 1 || iS == 4) {
            int i33 = com.example.R.color.zy_text_mute;
            int i13;
            int i12;
            int i14;
            boolean z6;
            if (iS == 4) {
                i13 = com.example.R.drawable.ic_bolt;
                i12 = com.example.R.string.gs_mr_na_title;
                i14 = com.example.R.string.gs_mr_na_text;
                z6 = false;
            } else if (z9) {
                i13 = com.example.R.drawable.ic_block;
                i33 = com.example.R.color.zy_tx_amber;
                i12 = com.example.R.string.gs_tx_rc_title_game;
                i14 = com.example.R.string.gs_tx_rc_game;
                z6 = true;
            } else {
                i12 = com.example.R.string.gs_tx_rc_title;
                int i34 = this.v0;
                if (i34 == 2) {
                    i13 = com.example.R.drawable.ic_memory;
                    i14 = com.example.R.string.gs_tx_rc_part;
                } else if (i34 == 3) {
                    i13 = com.example.R.drawable.ic_hourglass_top;
                    i33 = com.example.R.color.zy_accent;
                    i14 = com.example.R.string.gs_tx_rc_soon;
                } else {
                    i13 = com.example.R.drawable.ic_smartphone;
                    i14 = com.example.R.string.gs_tx_rc_old;
                }
                z6 = false;
            }
            zyBox2.setBg(activity.getColor(z6 ? com.example.R.color.zy_tx_amber_06 : com.example.R.color.zy_white_04));
            zyBox2.setBorderColor(activity.getColor(z6 ? com.example.R.color.zy_tx_amber_30 : com.example.R.color.zy_white_08));
            ImageView imageView = this.h0;
            imageView.setImageResource(i13);
            imageView.setColorFilter(activity.getColor(i33));
            this.b0.setText(i12);
            this.c0.setText(i14);
            this.m0.setVisibility(this.G0 ? 8 : 0);
        }
        this.n0.setVisibility((iS == 1 && this.w0.a) ? 0 : 8);
        this.i.setVisibility(iS == 0 ? 0 : 8);
        this.t0.setVisibility(iS == 3 ? 0 : 8);
        this.r.setVisibility(iS == 2 ? 0 : 8);
        f((ViewGroup) view2, 12);
        f((ViewGroup) this.j0, 10);
        boolean z10 = iS == 1 || iS == 4;
        int i35 = z10 ? com.example.R.drawable.ic_help : com.example.R.drawable.ic_restart_alt;
        if (i35 != this.E0) {
            this.E0 = i35;
            this.i0.setImageResource(i35);
        }
        this.d0.setText(z10 ? com.example.R.string.gs_rc_why : z7 ? com.example.R.string.gs_tex_reset : com.example.R.string.gs_mr_reset);
        boolean z11 = z10 || (iS == 0 && d()) || (iS == 3 && this.y0);
        ZyBox zyBox3 = this.t;
        zyBox3.animate().cancel();
        zyBox3.animate().alpha(z11 ? 1.0f : 0.38f).setDuration(j).setInterpolator(AnimInterpolators.h).start();
        int i19;
        if (iS == 2) {
            i19 = com.example.R.string.gs_rc_open_pair;
        } else {
            i19 = iS == 1 ? com.example.R.string.gs_mr_use : com.example.R.string.gs_tex_save;
        }
        this.e0.setText(i19);
        int i20;
        if (iS == 1) {
            i20 = this.w0.a ? 0 : 8;
        } else if (iS == 4) {
            GfxDeviceCapabilities u20Var3 = this.w0;
            i20 = (u20Var3.b || u20Var3.c) ? 0 : 8;
        } else {
            i20 = 0;
        }
        this.s.setVisibility(i20);
        boolean z12 = z && z7;
        boolean zG2 = g();
        int i36 = this.N0;
        boolean z13 = i36 >= 0 && i36 <= 3;
        for (int i37 = 0; i37 < 4; i37++) {
            int i38 = i37 == this.N0 ? this.M : i30;
            int[] iArr = this.Y0;
            TextView[] textViewArr = this.F;
            ValueAnimator[] valueAnimatorArr = this.W0;
            if (!z12) {
                hd.d(valueAnimatorArr[i37]);
                textViewArr[i37].setTextColor(i38);
            } else if (i38 != iArr[i37]) {
                hd.d(valueAnimatorArr[i37]);
                int currentTextColor = textViewArr[i37].getCurrentTextColor();
                TextView textView2 = textViewArr[i37];
                Objects.requireNonNull(textView2);
                valueAnimatorArr[i37] = hd.g(currentTextColor, i38, 250L, AnimInterpolators.h, new q10(textView2, 3));
            }
            iArr[i37] = i38;
        }
        View view4 = this.p;
        float width = view4.getWidth();
        if (!z12) {
            hd.d(this.T0);
            hd.d(this.U0);
            hd.d(this.V0);
            view4.setAlpha(z13 ? 1.0f : 0.0f);
            view4.setScaleX(1.0f);
            view4.setScaleY(1.0f);
            if (z13) {
                view4.setTranslationX(this.N0 * width);
            }
            this.S0 = this.N0;
        } else if (this.N0 != this.S0) {
            this.S0 = this.N0;
            hd.d(this.U0);
            if (z13) {
                hd.d(this.T0);
                if (view4.getAlpha() < 0.01f) {
                    view4.setTranslationX(this.N0 * width);
                }
                this.T0 = hd.t(view4.getTranslationX(), this.N0 * width, 420L, 0L, d1, new ViewPropertyTweenCallback(view4, 4));
                this.U0 = hd.t(view4.getAlpha(), 1.0f, 200L, 0L, AnimInterpolators.h, new ViewPropertyTweenCallback(view4, 0));
                hd.d(this.V0);
                this.V0 = hd.t(0.9f, 1.0f, 280L, 0L, AnimInterpolators.b, new TextureScaleTweenCallback(this, 1));
            } else {
                this.U0 = hd.t(view4.getAlpha(), 0.0f, 200L, 0L, AnimInterpolators.h, new ViewPropertyTweenCallback(view4, 0));
            }
        }
        int i40 = this.O0;
        a31Var.getClass();
        int iMax = Math.max(0, Math.min(4, i40));
        a31Var.s = iMax;
        float f5 = iMax / 4.0f;
        ValueAnimator valueAnimator3 = a31Var.w;
        if (z12) {
            a31Var.w = a31Var.a(valueAnimator3, a31Var.u, f5, TextureLevelSliderView.y, val -> a31Var.u = val);
            a31Var.x = a31Var.a(a31Var.x, a31Var.v, f5, TextureLevelSliderView.z, val -> a31Var.v = val);
        } else {
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
            }
            ValueAnimator valueAnimator4 = a31Var.x;
            if (valueAnimator4 != null) {
                valueAnimator4.cancel();
            }
            a31Var.v = f5;
            a31Var.u = f5;
            a31Var.invalidate();
        }
        this.D.setText(a1[this.O0]);
        for (int i41 = 0; i41 < 5; i41++) {
            int i43 = i41 == this.O0 ? 1 : 0;
            int[] iArr2 = this.Z0;
            if (iArr2[i41] != i43) {
                iArr2[i41] = i43;
                this.H[i41].setImageResource(b1[i41][i43 ^ 1]);
                this.I[i41].setTextColor(i43 != 0 ? this.O : this.P);
            }
            float f6 = i43 != 0 ? 1.12f : 1.0f;
            float f7 = i43 != 0 ? 1.0f : 0.0f;
            ValueAnimator[] valueAnimatorArr2 = this.X0;
            hd.d(valueAnimatorArr2[i41]);
            ZyBox[] zyBoxArr = this.G;
            if (z12) {
                zyBoxArr[i41].animate().scaleX(f6).scaleY(f6).setDuration(300L).setInterpolator(AnimInterpolators.b).start();
                if (zyBoxArr[i41].getShadowMix() != f7) {
                    float shadowMix = zyBoxArr[i41].getShadowMix();
                    ZyBox zyBox4 = zyBoxArr[i41];
                    Objects.requireNonNull(zyBox4);
                    valueAnimatorArr2[i41] = hd.t(shadowMix, f7, 250L, 0L, AnimInterpolators.h, new ZyBoxAnimationCallback(zyBox4, 5));
                }
            } else {
                zyBoxArr[i41].animate().cancel();
                zyBoxArr[i41].setScaleX(f6);
                zyBoxArr[i41].setScaleY(f6);
                zyBoxArr[i41].setShadowMix(f7);
            }
        }
        this.z.a(this.L0, false, z12);
        this.A.a(this.M0, false, z12);
        this.J.setVisibility(this.I0 ? 8 : 0);
        this.K.setVisibility(this.I0 ? 8 : 0);
        this.L.setVisibility(this.I0 ? 8 : 0);
        int i44 = this.J0;
        boolean z14 = !zG2 && this.K0 && !this.I0 && this.O0 == 3 && i44 > 0 && !ZyCore.featureActive(2);
        if (z14) {
            this.E.setText(activity.getString(com.example.R.string.gs_tex_cost, Integer.valueOf(i44)));
        }
        this.o.setVisibility(z14 ? 0 : 8);
        boolean z15 = z && !z7;
        jg0Var4.c((this.z0 - 50) / 5, z15);
        this.f0.setText(this.z0 + "%");
        jg0Var3.c(this.A0 - 8, z15);
        this.g0.setText(String.format(Locale.US, "%.1fx", Float.valueOf(this.A0 / 10.0f)));
        this.X.a(this.B0, z15);
        this.Y.a(this.C0, z15);
    }

    public final void o() {
        boolean z;
        if (this.P0) {
            return;
        }
        Activity activity = this.a;
        String str = this.d;
        GfxGameConfig t20VarN = GfxProfileApplier.n(activity, str);
        if (!g()) {
            t20VarN.k = this.K0;
            t20VarN.l = this.N0;
            t20VarN.m = this.O0;
            t20VarN.n = this.L0;
            t20VarN.o = this.M0;
        }
        if (this.x0) {
            GfxDeviceCapabilities u20Var = this.w0;
            if (u20Var.a) {
                z = this.y0;
            } else {
                z = (u20Var.c && this.B0 > 0) || (u20Var.b && this.A0 != 10);
            }
            t20VarN.p = z;
            t20VarN.q = this.z0;
            t20VarN.r = this.A0;
            t20VarN.s = this.B0;
            t20VarN.t = this.C0;
        }
        GfxProfileApplier.v(activity, str, t20VarN);
        GameSpaceActivity gameSpaceActivity = (GameSpaceActivity) this.c.i;
        gameSpaceActivity.w();
        if (this.P0) {
            return;
        }
        this.P0 = true;
        b();
    }

    public final TextureSegmentedTabHelper p(int i, int i2, int[] iArr, IntConsumer intConsumer) {
        View[] viewArr = new View[iArr.length];
        TextView[] textViewArr = new TextView[iArr.length];
        for (int i3 = 0; i3 < iArr.length; i3++) {
            View viewFindViewById = this.f.findViewById(iArr[i3]);
            viewArr[i3] = viewFindViewById;
            textViewArr[i3] = (TextView) ((ViewGroup) viewFindViewById).getChildAt(0);
        }
        return new TextureSegmentedTabHelper(
                this,
                this.f.findViewById(i),
                this.f.findViewById(i2),
                viewArr,
                textViewArr,
                null,
                0.0f,
                intConsumer);
    }

    public final void q(boolean z) {
        TexturePreviewView b31Var = this.x;
        b31Var.s = z;
        b31Var.invalidate();
        ResolutionPreviewView hg0Var = this.T;
        hg0Var.u = z;
        hg0Var.invalidate();
        this.q.setBorderColor(z ? this.R : this.Q);
    }

    public final void r(int i) {
        if (i == this.D0 || this.P0 || this.Q0) {
            return;
        }
        this.D0 = i;
        q(false);
        TextureSegmentedTabHelper p31Var = this.W;
        hd.d(p31Var.h);
        p31Var.h = hd.t(0.9f, 1.0f, 280L, 0L, AnimInterpolators.b, new i1(22, p31Var));
        n(true);
    }

    public final int s() {
        int i = this.D0;
        boolean z = this.G0;
        if (i != 0) {
            if (this.w0.a) {
                return z ? 2 : 3;
            }
            return 4;
        }
        if (!this.F0 || this.H0) {
            return 1;
        }
        return z ? 2 : 0;
    }

    public final PillToggleSwitch t(int i, int i2, int i3, Runnable runnable) {
        View viewFindViewById = this.f.findViewById(i);
        ((TextView) viewFindViewById.findViewById(com.example.R.id.tx_toggle_title)).setText(i2);
        ((TextView) viewFindViewById.findViewById(com.example.R.id.tx_toggle_sub)).setText(i3);
        PillToggleSwitch d31Var = new PillToggleSwitch(this.a, 18.0f);
        ((FrameLayout) viewFindViewById.findViewById(com.example.R.id.tx_toggle_slot)).addView(d31Var, new FrameLayout.LayoutParams(-1, -1));
        viewFindViewById.setOnClickListener(v -> {
            if (d()) {
                runnable.run();
            }
        });
        return d31Var;
    }
}
