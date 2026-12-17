package com.example.ui.zayon;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.example.R;
import com.zayon.optimize.core.ZyCore;
import com.example.ui.zayon.ZyBox;
import com.example.ui.zayon.ZyTextView;
import com.example.ui.zayon.modemain.ChevronsView;
import com.example.ui.zayon.modemain.HoldButtonView;
import com.example.ui.zayon.modemain.PosterView;
import java.util.HashMap;
import com.example.ui.zayon.gamespace.GameEntry;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/vf0.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/vf0.smali
 *
 * Corrections verified against vf0.smali:
 * - Replaced JADX inline listener copies of uf0 (invalid "this.i = this")
 *   with clean anonymous View.OnClickListener instances capturing GameLaunchSheet.this.
 * - Numeric resource IDs replaced by named R constants.
 * Renamed from vf0 (R8-obfuscated name); behavior unchanged.
 */
public final class GameLaunchSheet extends FrameLayout {
    public final ImageView A;
    public final TextView B;
    public final TextView C;
    public final HoldButtonView D;
    public final ChevronsView E;
    public final int F;
    public final int G;
    public final int H;
    public final int I;
    public final int J;
    public final int K;
    public final int L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public float Q;
    public GameEntry R;
    public ValueAnimator S;
    public ValueAnimator T;
    public ValueAnimator U;
    public ValueAnimator V;
    public ValueAnimator W;
    public MergedRunnable a0;
    public GameLaunchSheetRunnable b0;
    public boolean c0;
    public boolean d0;
    public float e0;
    public final boolean[] f0;
    public final HashMap g0;
    public final float h;
    public final GameCatalogCache i;
    public final View j;
    public final View k;
    public final View l;
    public final TextView m;
    public final ImageView n;
    public final PosterView o;
    public final TextView p;
    public final TextView q;
    public final TextView r;
    public final TextView s;
    public final TextView t;
    public final TextView u;
    public final View v;
    public final ZyBox w;
    public final ZyBox x;
    public final LinearLayout y;
    public final ImageView z;

    public OnSheetVisibilityListener visibilityListener;

    public interface OnSheetVisibilityListener {
        void onVisibilityChanged(boolean open);
    }

    public GameLaunchSheet(Context context) {
        super(context, null);
        final int i = 1;
        this.P = true;
        this.e0 = 1.0f;
        final int i2 = 3;
        this.f0 = new boolean[3];
        this.g0 = new HashMap();
        this.h = getResources().getDisplayMetrics().density;
        this.i = GameCatalogCache.b(context);

        setClipChildren(false);
        this.F = c(com.example.R.color.zy_accent);
        this.G = c(com.example.R.color.zy_on_accent);
        this.H = c(com.example.R.color.zy_text_off);
        this.I = c(com.example.R.color.zy_text_hi);
        this.J = c(com.example.R.color.zy_text_mute);
        this.K = c(com.example.R.color.zy_on_accent_70);
        this.L = c(com.example.R.color.zy_accent_12);
        View view = new View(context);
        this.j = view;
        view.setBackgroundColor(c(com.example.R.color.zy_scrim));
        view.setAlpha(0.0f);
        view.setOnClickListener(new View.OnClickListener() {
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                GameLaunchSheet.this.b();
            }
        });
        addView(view, new FrameLayout.LayoutParams(-1, -1));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        View viewInflate = layoutInflaterFrom.inflate(com.example.R.layout.mode_main_sheet, (ViewGroup) this, false);
        this.k = viewInflate;
        addView(viewInflate);
        viewInflate.setVisibility(4);
        View viewInflate2 = layoutInflaterFrom.inflate(com.example.R.layout.mode_main_toast, (ViewGroup) this, false);
        this.l = viewInflate2;
        addView(viewInflate2);
        this.m = (TextView) viewInflate2.findViewById(com.example.R.id.lm_toast_text);
        this.n = (ImageView) viewInflate2.findViewById(com.example.R.id.lm_toast_icon);
        this.o = (PosterView) viewInflate.findViewById(com.example.R.id.lm_poster);
        this.p = (TextView) viewInflate.findViewById(com.example.R.id.lm_name);
        this.q = (TextView) viewInflate.findViewById(com.example.R.id.lm_time);
        this.r = (TextView) viewInflate.findViewById(com.example.R.id.lm_cost);
        this.v = viewInflate.findViewById(com.example.R.id.lm_cost_coin);
        this.y = (LinearLayout) viewInflate.findViewById(com.example.R.id.lm_feats);
        this.w = (ZyBox) viewInflate.findViewById(com.example.R.id.lm_seg_ind);
        this.z = (ImageView) viewInflate.findViewById(com.example.R.id.lm_seg_gs_icon);
        this.A = (ImageView) viewInflate.findViewById(com.example.R.id.lm_seg_d_icon);
        this.B = (TextView) viewInflate.findViewById(com.example.R.id.lm_seg_gs_text);
        this.C = (TextView) viewInflate.findViewById(com.example.R.id.lm_seg_d_text);
        HoldButtonView holdButtonView = (HoldButtonView) viewInflate.findViewById(com.example.R.id.lm_hold);
        this.D = holdButtonView;
        this.x = (ZyBox) viewInflate.findViewById(com.example.R.id.lm_hold_box);
        this.s = (TextView) viewInflate.findViewById(com.example.R.id.lm_hold_label);
        this.t = (TextView) viewInflate.findViewById(com.example.R.id.lm_hold_sub);
        this.u = (TextView) viewInflate.findViewById(com.example.R.id.lm_hold_pct);
        this.E = (ChevronsView) viewInflate.findViewById(com.example.R.id.lm_chevrons);
        viewInflate.findViewById(com.example.R.id.lm_handle).setOnClickListener(new View.OnClickListener() {
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                GameLaunchSheet.this.b();
            }
        });
        viewInflate.findViewById(com.example.R.id.lm_seg_gs).setOnClickListener(new View.OnClickListener() {
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                GameLaunchSheet.this.f(true, true);
            }
        });
        viewInflate.findViewById(com.example.R.id.lm_seg_d).setOnClickListener(new View.OnClickListener() {
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                GameLaunchSheet.this.f(false, true);
            }
        });
        viewInflate.findViewById(com.example.R.id.lm_seg).addOnLayoutChangeListener(new z00(i2, this));
        View viewFindViewById = viewInflate.findViewById(com.example.R.id.lm_content);
        MergedBottomInsetsListener m00Var = new MergedBottomInsetsListener(viewFindViewById.getPaddingBottom(), 3);
        ViewCompat.setOnApplyWindowInsetsListener(viewFindViewById, m00Var);
        holdButtonView.setOnTouchListener(new MergedTouchListener(i, this));
        f(true, false);
        a(false);
    }

    public final void a(boolean z) {
        float f = this.N ? 1.0f : this.Q;
        int i = 1;
        boolean z2 = f > 0.0f;
        boolean z3 = this.Q > 0.0f;
        HoldButtonView holdButtonView = this.D;
        if (z) {
            hd.d(this.V);
            this.V = hd.t(holdButtonView.getFill(), 0.0f, 350L, 0L, AnimInterpolators.a, new i1(9, this));
            hd.d(this.W);
            this.W = hd.t(1.0f, 0.0f, 200L, 0L, AnimInterpolators.h, new id0(this, holdButtonView.getGlowBlur(), holdButtonView.getGlowAlpha(), 1));
        } else if (z2) {
            float fRound = Math.round(160.0f * f);
            float f2 = this.h;
            holdButtonView.fillProgress = f;
            holdButtonView.stripeOffset = fRound * f2;
            holdButtonView.invalidate();
            holdButtonView.glowBlur = Math.round((30.0f * f) + 10.0f) * f2;
            holdButtonView.glowAlpha = (0.4f * f) + 0.15f;
            holdButtonView.invalidate();
        }
        String string = getContext().getString(this.N ? com.example.R.string.gl_mm_launching : z3 ? com.example.R.string.gl_mm_keep_holding : com.example.R.string.gl_mm_hold_to_play);
        TextView textView = this.s;
        textView.setText(string);
        String str = z2 ? Math.round(100.0f * f) + "%" : "";
        TextView textView2 = this.u;
        textView2.setText(str);
        boolean z4 = this.c0;
        int i2 = this.G;
        if (z2 != z4) {
            this.c0 = z2;
            ZyBox zyBox = this.x;
            hd.g(zyBox.getBg(), z2 ? i2 : this.L, 250L, AnimInterpolators.h, new ZyBoxAnimationCallback(zyBox, 2));
        }
        boolean overHalf = f > 0.55f;
        boolean z6 = this.d0;
        int i3 = this.I;
        if (overHalf != z6) {
            this.d0 = overHalf;
            hd.t(0.0f, 1.0f, 200L, 0L, AnimInterpolators.h, new rf0(this, textView.getCurrentTextColor(), overHalf ? i2 : i3, this.t.getCurrentTextColor(), overHalf ? this.K : this.J, 0));
        }
        if (!overHalf) {
            i2 = i3;
        }
        textView2.setTextColor(i2);
        float[] fArr = {0.2f, 0.55f, 0.9f};
        for (int i4 = 0; i4 < 3; i4++) {
            boolean z7 = f >= fArr[i4];
            boolean[] zArr = this.f0;
            if (z7 != zArr[i4]) {
                zArr[i4] = z7;
                hd.t(this.E.j[i4], z7 ? 1.0f : 0.3f, 200L, 0L, AnimInterpolators.h, new r40(this, i4, i));
            }
        }
        float f3 = this.O ? 0.985f : 1.0f;
        if (f3 != this.e0) {
            this.e0 = f3;
            holdButtonView.animate().scaleX(f3).scaleY(f3).setDuration(200L).setInterpolator(AnimInterpolators.h).start();
        }
    }

    public final void b() {
        if (!this.M || this.N) {
            return;
        }
        hd.d(this.S);
        this.O = false;
        this.Q = 0.0f;
        a(true);
        d();
    }

    public final int c(int i) {
        return getContext().getColor(i);
    }

    public final void setOnSheetVisibilityListener(OnSheetVisibilityListener listener) {
        this.visibilityListener = listener;
    }

    public final void show(GameEntry entry) {
        if (entry == null || this.M) {
            return;
        }
        this.R = entry;
        this.p.setText(entry.b);
        this.q.setText(entry.d);
        Bitmap[] bitmapArr = (Bitmap[]) this.g0.get(entry.a);
        Bitmap bitmap = bitmapArr == null ? null : bitmapArr[0];
        Bitmap bitmap2 = bitmapArr != null ? bitmapArr[1] : null;
        PosterView posterView = this.o;
        posterView.h = bitmap;
        posterView.i = bitmap2;
        posterView.invalidate();
        PosterView.a(posterView);
        if (bitmapArr == null) {
            posterView.post(new u6(this, 23, entry));
        }
        f(true, false);
        this.Q = 0.0f;
        this.O = false;
        this.N = false;
        hd.d(this.V);
        hd.d(this.W);
        HoldButtonView holdButtonView = this.D;
        holdButtonView.fillProgress = 0.0f;
        holdButtonView.stripeOffset = 0.0f;
        holdButtonView.invalidate();
        holdButtonView.glowBlur = 0.0f;
        holdButtonView.glowAlpha = 0.0f;
        holdButtonView.invalidate();
        holdButtonView.animate().cancel();
        holdButtonView.setScaleX(1.0f);
        holdButtonView.setScaleY(1.0f);
        this.e0 = 1.0f;
        this.c0 = false;
        this.d0 = false;
        this.x.setBg(this.L);
        int textHi = this.I;
        this.s.setTextColor(textHi);
        this.t.setTextColor(this.J);
        this.u.setTextColor(textHi);
        this.u.setText("");
        this.s.setText(com.example.R.string.gl_mm_hold_to_play);
        for (int i = 0; i < 3; i++) {
            this.f0[i] = false;
            this.E.j[i] = 0.3f;
            this.E.invalidate();
        }
        this.M = true;
        if (this.visibilityListener != null) {
            this.visibilityListener.onVisibilityChanged(true);
        }
        hd.d(this.U);
        this.U = hd.t(this.j.getAlpha(), 1.0f, 400L, 0L, AnimInterpolators.h, new ViewPropertyTweenCallback(this.j, 2));
        if (this.k.getHeight() == 0) {
            this.k.post(new GameLaunchSheetRunnable(this, 1));
        } else {
            g();
        }
    }

    public final void d() {
        this.M = false;
        if (this.visibilityListener != null) {
            this.visibilityListener.onVisibilityChanged(false);
        }
        hd.d(this.U);
        View view = this.j;
        this.U = hd.t(view.getAlpha(), 0.0f, 400L, 0L, AnimInterpolators.h, new ViewPropertyTweenCallback(view, 0));
        hd.d(this.T);
        View view2 = this.k;
        ValueAnimator valueAnimatorT = hd.t(view2.getTranslationY(), view2.getHeight() * 1.04f, 500L, 0L, AnimInterpolators.a, new ViewPropertyTweenCallback(view2, 1));
        this.T = valueAnimatorT;
        valueAnimatorT.addListener(new v2(this, 4));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.M) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    public final void e() {
        if (this.O) {
            hd.d(this.S);
            this.O = false;
            if (this.Q < 1.0f) {
                this.Q = 0.0f;
                a(true);
            }
        }
    }

    public final void f(boolean z, boolean z2) {
        int i;
        String string;
        int i2;
        GameLaunchSheet gameLaunchSheet = this;
        if (z2 && gameLaunchSheet.P == z) {
            return;
        }
        gameLaunchSheet.P = z;
        float f = 0.0f;
        ZyBox zyBox = gameLaunchSheet.w;
        float width = z ? 0.0f : zyBox.getWidth();
        boolean z3 = gameLaunchSheet.P;
        int i3 = gameLaunchSheet.G;
        int i4 = gameLaunchSheet.H;
        int i5 = i3;
        if (!z3) {
            i3 = i4;
        }
        if (z3) {
            i5 = i4;
        }
        TextView textView = gameLaunchSheet.C;
        TextView textView2 = gameLaunchSheet.B;
        if (z2) {
            hd.t(zyBox.getTranslationX(), width, 400L, 0L, AnimInterpolators.a, new ZyBoxAnimationCallback(zyBox, 3));
            i = i4;
            hd.t(0.0f, 1.0f, 300L, 0L, AnimInterpolators.h, new rf0(gameLaunchSheet, textView2.getCurrentTextColor(), i3, textView.getCurrentTextColor(), i5, 1));
        } else {
            i = i4;
            zyBox.setTranslationX(width);
            textView2.setTextColor(i3);
            gameLaunchSheet.z.setColorFilter(i3);
            textView.setTextColor(i5);
            gameLaunchSheet.A.setColorFilter(i5);
        }
        int i6 = ZyCore.featureInfo(0)[0];
        if (ZyCore.featurePaid(0)) {
            i6 = 0;
        }
        if (gameLaunchSheet.P) {
            string = i6 >= 0 ? String.valueOf(i6) : "–";
        } else {
            string = gameLaunchSheet.getContext().getString(com.example.R.string.gl_mm_free);
        }
        gameLaunchSheet.r.setText(string);
        gameLaunchSheet.v.setVisibility(gameLaunchSheet.P ? 0 : 8);
        gameLaunchSheet.t.setText(gameLaunchSheet.getContext().getString(gameLaunchSheet.P ? com.example.R.string.gl_mm_via_gamespace : com.example.R.string.gl_mm_open_direct));
        LinearLayout linearLayout = gameLaunchSheet.y;
        linearLayout.removeAllViews();
        boolean z4 = gameLaunchSheet.P;
        boolean roundBorder = true;
        String[] strArr = z4 ? new String[]{"touch_app", "layers"} : new String[]{"block"};
        int[] iArr = z4 ? new int[]{com.example.R.string.gl_mm_feat_touch, com.example.R.string.gl_mm_feat_overlay} : new int[]{com.example.R.string.gl_mm_feat_none};
        int iC = gameLaunchSheet.c(z4 ? com.example.R.color.zy_accent_10 : com.example.R.color.zy_white_05);
        int iC2 = gameLaunchSheet.c(gameLaunchSheet.P ? com.example.R.color.zy_accent_25 : com.example.R.color.zy_white_08);
        boolean z6 = gameLaunchSheet.P;
        int i7 = z6 ? gameLaunchSheet.F : i;
        int iC3 = gameLaunchSheet.c(z6 ? com.example.R.color.zy_text_hi : com.example.R.color.zy_text_soft);
        int i8 = 0;
        while (i8 < strArr.length) {
            ZyBox zyBoxC = ZyBox.c(gameLaunchSheet.getContext(), f, roundBorder, 1.0f);
            zyBoxC.setBg(iC);
            zyBoxC.setBorderColor(iC2);
            float f2 = gameLaunchSheet.h;
            float f3 = 5.0f * f2;
            zyBoxC.setPadding(Math.round(8.0f * f2), Math.round(f3), Math.round(10.0f * f2), Math.round(f3));
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            linearLayout2.setOrientation(0);
            linearLayout2.setGravity(16);
            ImageView imageView = new ImageView(getContext());
            String str = strArr[i8];
            str.getClass();
            if (str.equals("layers")) {
                i2 = com.example.R.drawable.ic_layers;
            } else {
                i2 = !str.equals("touch_app") ? com.example.R.drawable.ic_block : com.example.R.drawable.ic_touch_app;
            }
            imageView.setImageResource(i2);
            imageView.setColorFilter(i7);
            float f4 = 14.0f * f2;
            int i9 = iC;
            linearLayout2.addView(imageView, new LinearLayout.LayoutParams(Math.round(f4), Math.round(f4)));
            ZyTextView zyTextView = new ZyTextView(getContext());
            zyTextView.setText(iArr[i8]);
            zyTextView.setTextSize(2, 12.0f);
            zyTextView.setTypeface(FontResourcesCompat.a(getContext(), com.example.R.font.chakra_petch_semibold));
            zyTextView.setTextColor(iC3);
            zyTextView.setMaxLines(1);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMarginStart(Math.round(4.0f * f2));
            linearLayout2.addView(zyTextView, layoutParams);
            zyBoxC.addView(linearLayout2, new FrameLayout.LayoutParams(-2, -2));
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            if (i8 > 0) {
                layoutParams2.setMarginStart(Math.round(f2 * 6.0f));
            }
            linearLayout.addView(zyBoxC, layoutParams2);
            i8++;
            f = 0.0f;
            gameLaunchSheet = this;
            iC = i9;
            roundBorder = true;
        }
    }

    public final void g() {
        hd.d(this.T);
        View view = this.k;
        if (view.getVisibility() != 0) {
            view.setTranslationY(view.getHeight() * 1.04f);
            view.setVisibility(0);
        }
        this.T = hd.t(view.getTranslationY(), 0.0f, 500L, 0L, AnimInterpolators.a, new ViewPropertyTweenCallback(view, 1));
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i == 0 || this.M) {
            return;
        }
        hd.d(this.T);
        hd.d(this.U);
        this.j.setAlpha(0.0f);
        this.k.setVisibility(4);
    }
}
