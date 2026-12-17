package com.example.ui.zayon;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.example.R;
import com.example.ui.zayon.ZyBox;
import com.example.ui.zayon.ZyTextView;
import java.lang.ref.WeakReference;
import java.util.Objects;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/fc0.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/fc0.smali
 *
 * AdMob integration removed:
 * - Removed RewardedAd loading/showing, UMP consent, countdown/cancel-ad overlays,
 *   Private DNS adblocker check, Watch Ad button/strings, and ZyCore.ad* / tg4.k /
 *   wh2 / nh2 / yh2 / t23 / bc0 / ro2 / j5(2) / p00(3) calls.
 * - Preserved the local Token Balance / Premium bottom sheet (c0, f(Activity), x(...),
 *   constructor signature, Dialog l, Handler r, dismissed flag H, TokenGaugeView gauge, TokenSheetBackgroundDrawable
 *   sheet background, Premium action via e1 case 6, Later action via i(), slide
 *   animations, and window/insets setup). Numeric resource IDs replaced by R constants.
 * Name preserved.
 */
public final class TokenBalanceSheet {
    public static WeakReference c0;
    public static final PathInterpolator g0 = new PathInterpolator(0.2f, 0.0f, 0.0f, 1.0f);
    public boolean H;
    public final Activity b;
    public final Context c;
    public final float d;
    public final int e;
    public final int f;
    public final boolean h;
    public final Runnable i;
    public final Runnable j;
    public final String k;
    public final Dialog l;
    public final FrameLayout m;
    public final View n;
    public final LinearLayout o;
    public final Handler r = new Handler(Looper.getMainLooper());

    public TokenBalanceSheet(Activity activity, int i, int i2, int i3, boolean z, String str, String str2, Runnable runnable, Runnable o40Var) {
        String string;
        this.k = str2;
        this.b = activity;
        this.c = activity;
        this.h = z;
        this.e = i;
        this.f = i2;
        this.i = runnable;
        this.j = o40Var;
        this.d = activity.getResources().getDisplayMetrics().density;
        Dialog dialog = new Dialog(activity, android.R.style.Theme_Translucent_NoTitleBar);
        this.l = dialog;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.m = frameLayout;
        View view = new View(activity);
        this.n = view;
        view.setBackgroundColor(activity.getColor(R.color.zy_lt_scrim));
        view.setAlpha(0.0f);
        view.setOnClickListener(new View.OnClickListener() {
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TokenBalanceSheet.this.i();
            }
        });
        frameLayout.addView(view, new FrameLayout.LayoutParams(-1, -1));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.o = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setClickable(true);
        linearLayout.setBackground(new TokenSheetBackgroundDrawable(activity));
        boolean z2 = activity.getResources().getDisplayMetrics().heightPixels < j(480.0f);
        int iJ2 = j(20.0f);
        int iJ3 = j(z2 ? 18.0f : 34.0f);
        linearLayout.setPadding(iJ2, j(8.0f), iJ2, iJ3);
        frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(activity.getResources().getDisplayMetrics().widthPixels > j(600.0f) ? j(520.0f) : -1, -2, 81));
        ViewCompat.setOnApplyWindowInsetsListener(linearLayout, (v, insets) -> {
            v.setPadding(iJ2, j(8.0f), iJ2, iJ3 + insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout()).bottom);
            return insets;
        });
        ZyBox zyBoxC = ZyBox.c(activity, 3.0f, false, 0.0f);
        zyBoxC.setBg(activity.getColor(R.color.zy_lt_grab));
        linearLayout.addView(zyBoxC, new LinearLayout.LayoutParams(j(36.0f), j(5.0f)));
        linearLayout.addView(new TokenGaugeView(this, activity), z2 ? m(j(108.0f), j(112.0f), 10) : m(j(132.0f), j(136.0f), 24));
        int iMax = Math.max(0, i2 - i);
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        boolean z3 = z && i >= i2;
        if (z) {
            string = activity.getString(z3 ? R.string.sh_token_full : R.string.sh_recharge_title);
        } else {
            string = iMax > 0 ? activity.getString(R.string.sh_token_short, Integer.valueOf(iMax)) : activity.getString(R.string.sh_token_enough);
        }
        ZyTextView zyTextViewC = C(string, 20.0f, Typeface.DEFAULT_BOLD, R.color.zy_text_hi);
        zyTextViewC.setGravity(17);
        linearLayout2.addView(zyTextViewC, m(-1, -2, 0));
        if (z && z3) {
            ZyTextView zyTextViewC2 = C(activity.getString(R.string.sh_recharge_full_body, Integer.valueOf(i2)), 14.0f, Typeface.DEFAULT, R.color.zy_lt_body);
            zyTextViewC2.setGravity(17);
            zyTextViewC2.setLineSpacing(0.0f, 1.45f);
            linearLayout2.addView(zyTextViewC2, m(-1, -2, 6));
        }
        linearLayout.addView(linearLayout2, m(-1, -2, z2 ? 10 : 18));
        LinearLayout linearLayout4 = new LinearLayout(activity);
        linearLayout4.setOrientation(0);
        ZyBox zyBoxS2 = s(R.drawable.ic_workspace_premium, 18.0f, activity.getString(R.string.sh_premium), 15.0f, n(), R.color.zy_lt_btn2, R.color.zy_text_hi);
        ZyBox zyBoxS3 = s(0, 0.0f, activity.getString(R.string.sh_later), 15.0f, n(), R.color.zy_lt_btn3, R.color.zy_lt_body);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, j(48.0f), 1.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, j(48.0f), 1.0f);
        layoutParams2.setMarginStart(j(10.0f));
        linearLayout4.addView(zyBoxS2, layoutParams);
        linearLayout4.addView(zyBoxS3, layoutParams2);
        linearLayout.addView(linearLayout4, m(-1, -2, z2 ? 12 : 22));
        zyBoxS2.setOnClickListener(view2 -> {
            TokenBalanceSheet.this.i();
            if (o40Var != null) {
                o40Var.run();
            }
        });
        zyBoxS3.setOnClickListener(new View.OnClickListener() {
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TokenBalanceSheet.this.i();
            }
        });
        dialog.setContentView(frameLayout);
        dialog.setOnKeyListener(new DialogInterface.OnKeyListener() {
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i4, KeyEvent keyEvent) {
                if (i4 != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1) {
                    TokenBalanceSheet.this.i();
                }
                return true;
            }
        });
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setLayout(-1, -1);
            fc1.c(window);
            l60.c(window);
            WindowInsetsCompat rootInsets = ViewCompat.getRootWindowInsets(activity.getWindow().getDecorView());
            if (rootInsets != null && !rootInsets.isVisible(WindowInsetsCompat.Type.statusBars())) {
                WindowInsetsControllerCompat controller = WindowCompat.getInsetsController(window, window.getDecorView());
                controller.setSystemBarsBehavior(WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE);
                controller.hide(WindowInsetsCompat.Type.systemBars());
            }
        }
        dialog.setOnShowListener(new DialogInterface.OnShowListener() {
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                TokenBalanceSheet.this.o.post(new Runnable() {
                    @Override // java.lang.Runnable
                    public final void run() {
                        final float height = TokenBalanceSheet.this.o.getHeight();
                        TokenBalanceSheet.this.o.setTranslationY(height);
                        hd.t(0.0f, 1.0f, 280L, 0L, TokenBalanceSheet.g0, new FloatTweenCallback() {
                            @Override // com.example.ui.zayon.FloatTweenCallback
                            public final void h(float f) {
                                TokenBalanceSheet.this.o.setTranslationY((1.0f - f) * height);
                            }
                        });
                        PathInterpolator pathInterpolator = AnimInterpolators.h;
                        View scrim = TokenBalanceSheet.this.n;
                        Objects.requireNonNull(scrim);
                        hd.t(0.0f, 1.0f, 220L, 0L, pathInterpolator, new ViewPropertyTweenCallback(scrim, 0));
                    }
                });
            }
        });
        dialog.setOnDismissListener(new DialogInterface.OnDismissListener() {
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                TokenBalanceSheet.this.H = true;
                TokenBalanceSheet.this.r.removeCallbacksAndMessages(null);
                WeakReference weakReference = TokenBalanceSheet.c0;
                if (weakReference != null && weakReference.get() == TokenBalanceSheet.this) {
                    TokenBalanceSheet.c0 = null;
                }
            }
        });
    }

    public static boolean f(Activity activity) {
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            return true;
        }
        WeakReference weakReference = c0;
        TokenBalanceSheet fc0Var = weakReference == null ? null : (TokenBalanceSheet) weakReference.get();
        if (fc0Var == null) {
            return false;
        }
        Activity activity2 = fc0Var.b;
        return (!fc0Var.l.isShowing() || activity2.isFinishing() || activity2.isDestroyed()) ? false : true;
    }

    public static Typeface n() {
        return Typeface.create("sans-serif-medium", 0);
    }

    public static void x(Activity activity, int i, int i2, int i3, String str, String str2, Runnable runnable) {
        if (f(activity)) {
            return;
        }
        TokenBalanceSheet fc0Var = new TokenBalanceSheet(activity, i, i2, i3, false, str, str2, runnable, null);
        c0 = new WeakReference(fc0Var);
        try {
            fc0Var.l.show();
        } catch (WindowManager.BadTokenException unused) {
            c0 = null;
            fc0Var.H = true;
            fc0Var.r.removeCallbacksAndMessages(null);
        }
    }

    public final ZyTextView C(String str, float f, Typeface typeface, int i) {
        ZyTextView zyTextView = new ZyTextView(this.b);
        zyTextView.setText(str);
        zyTextView.setTextSize(2, f);
        zyTextView.setTypeface(typeface);
        zyTextView.setTextColor(this.c.getColor(i));
        return zyTextView;
    }

    public final void i() {
        if (this.H) {
            return;
        }
        this.H = true;
        LinearLayout linearLayout = this.o;
        final float height = linearLayout.getHeight();
        final float translationY = linearLayout.getTranslationY();
        final float alpha = this.n.getAlpha();
        hd.t(0.0f, 1.0f, 280L, 0L, g0, new FloatTweenCallback() {
            @Override // com.example.ui.zayon.FloatTweenCallback
            public final void h(float f) {
                TokenBalanceSheet fc0Var = TokenBalanceSheet.this;
                fc0Var.o.setTranslationY(((height - translationY) * f) + translationY);
                fc0Var.n.setAlpha((1.0f - Math.min(1.0f, (280.0f * f) / 220.0f)) * alpha);
                if (f >= 1.0f) {
                    fc0Var.v();
                }
            }
        });
    }

    public final int j(float f) {
        return Math.round(f * this.d);
    }

    public final LinearLayout.LayoutParams m(int i, int i2, int i3) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i, i2);
        layoutParams.topMargin = j(i3);
        return layoutParams;
    }

    public final ZyBox s(int i, float f, String str, float f2, Typeface typeface, int i2, int i3) {
        ZyBox zyBoxC = ZyBox.c(this.b, 0.0f, true, 0.0f);
        zyBoxC.setBg(this.c.getColor(i2));
        zyBoxC.addView(u(i, f, str, f2, typeface, i3), new FrameLayout.LayoutParams(-2, -2, 17));
        zyBoxC.setOnTouchListener(new View.OnTouchListener() {
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    view.animate().scaleX(0.97f).scaleY(0.97f).setDuration(80L).start();
                } else if (actionMasked == 1 || actionMasked == 3) {
                    view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(80L).start();
                }
                return false;
            }
        });
        return zyBoxC;
    }

    public final LinearLayout u(int i, float f, String str, float f2, Typeface typeface, int i2) {
        Activity activity = this.b;
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        if (i != 0) {
            ImageView imageView = new ImageView(activity);
            imageView.setImageResource(i);
            imageView.setColorFilter(this.c.getColor(i2));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(j(f), j(f));
            layoutParams.setMarginEnd(j(f >= 20.0f ? 8.0f : 6.0f));
            linearLayout.addView(imageView, layoutParams);
        }
        linearLayout.addView(C(str, f2, typeface, i2));
        return linearLayout;
    }

    public final void v() {
        Dialog dialog = this.l;
        if (!dialog.isShowing() || this.b.isDestroyed()) {
            return;
        }
        try {
            dialog.dismiss();
        } catch (IllegalArgumentException unused) {
        }
    }
}
