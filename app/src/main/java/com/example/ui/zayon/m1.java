package com.example.ui.zayon;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.Window;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.example.R;
import com.example.ui.zayon.ZyBox;
import com.example.ui.zayon.ZyTextView;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/m1.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/m1.smali
 *
 * Privilege Prompt Dialog shown before GameSpace or privileged action when no active
 * backend is available. All 32 numeric 213... IDs replaced with named R.* constants;
 * nt0.a(...) mapped to FontResourcesCompat.a(...); dismiss tween uses h1 helper class.
 * Name preserved.
 */
public final class m1 {
    public static final PathInterpolator g = new PathInterpolator(0.22f, 1.0f, 0.36f, 1.0f);
    public static final PathInterpolator h = new PathInterpolator(0.42f, 0.0f, 1.0f, 1.0f);
    public final Activity a;
    public final float b;
    public final Dialog c;
    public final View d;
    public final LinearLayout e;
    public boolean f;

    public m1(Activity activity, m3 m3Var, Runnable runnable) {
        this.a = activity;
        float f = activity.getResources().getDisplayMetrics().density;
        this.b = f;
        Dialog dialog = new Dialog(activity, android.R.style.Theme_Translucent_NoTitleBar);
        this.c = dialog;
        FrameLayout frameLayout = new FrameLayout(activity);
        View view = new View(activity);
        this.d = view;
        view.setBackgroundColor(activity.getColor(com.example.R.color.zy_ab_scrim));
        view.setAlpha(0.0f);
        view.setOnClickListener(new d1(0, this));
        frameLayout.addView(view, new FrameLayout.LayoutParams(-1, -1));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.e = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClickable(true);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{activity.getColor(com.example.R.color.zy_lt_sheet_top), activity.getColor(com.example.R.color.zy_ab_mid), activity.getColor(com.example.R.color.zy_lt_sheet_bot)});
        float f2 = f * 24.0f;
        gradientDrawable.setCornerRadius(f2);
        gradientDrawable.setStroke(c(1.0f), activity.getColor(com.example.R.color.zy_accent_18));
        linearLayout.setBackground(gradientDrawable);
        linearLayout.setElevation(f2);
        frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(Math.min(c(342.0f), activity.getResources().getDisplayMetrics().widthPixels - c(48.0f)), -2, 17));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(1);
        linearLayout2.setPadding(c(20.0f), c(22.0f), c(20.0f), 0);
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout3 = new LinearLayout(activity);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(16);
        ZyBox zyBoxC = ZyBox.c(activity, 12.0f, false, 0.0f);
        zyBoxC.setBg(activity.getColor(com.example.R.color.zy_ab_amber_14));
        zyBoxC.addView(d(com.example.R.drawable.ic_lock_open, com.example.R.color.zy_lt_amber), new FrameLayout.LayoutParams(c(22.0f), c(22.0f), 17));
        linearLayout3.addView(zyBoxC, new LinearLayout.LayoutParams(c(40.0f), c(40.0f)));
        ZyTextView zyTextViewG = g(activity.getString(com.example.R.string.sh_access_title), 17.0f, FontResourcesCompat.a(activity, com.example.R.font.oxanium_bold), com.example.R.color.zy_text_hi);
        zyTextViewG.setLineSpacing(0.0f, 1.2f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.setMarginStart(c(12.0f));
        linearLayout3.addView(zyTextViewG, layoutParams);
        linearLayout2.addView(linearLayout3);
        ZyTextView zyTextViewG2 = g("", 14.0f, FontResourcesCompat.a(activity, com.example.R.font.chakra_petch_regular), com.example.R.color.zy_lt_body);
        zyTextViewG2.setLineSpacing(0.0f, 1.55f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(activity.getString(com.example.R.string.sh_access_body_pre));
        a(spannableStringBuilder, "Root");
        spannableStringBuilder.append(", ");
        a(spannableStringBuilder, "Shizuku");
        spannableStringBuilder.append((CharSequence) activity.getString(com.example.R.string.sh_access_body_or));
        a(spannableStringBuilder, "Wireless Debugging");
        spannableStringBuilder.append((CharSequence) activity.getString(com.example.R.string.sh_access_body_tail));
        zyTextViewG2.setText(spannableStringBuilder);
        linearLayout2.addView(zyTextViewG2, e(-1, -2, 14));
        LinearLayout linearLayout4 = new LinearLayout(activity);
        linearLayout4.setOrientation(0);
        linearLayout4.addView(f(com.example.R.drawable.ic_admin_panel_settings, "ROOT"), h(0));
        linearLayout4.addView(f(com.example.R.drawable.ic_developer_mode, "SHIZUKU"), h(8));
        linearLayout4.addView(f(com.example.R.drawable.ic_wifi_tethering, "WIRELESS DEBUGGING"), h(8));
        linearLayout2.addView(linearLayout4, e(-1, -2, 16));
        LinearLayout linearLayout5 = new LinearLayout(activity);
        linearLayout5.setOrientation(1);
        linearLayout5.setPadding(c(20.0f), c(16.0f), c(20.0f), c(20.0f));
        linearLayout.addView(linearLayout5, new LinearLayout.LayoutParams(-1, -2));
        ZyBox zyBoxC2 = ZyBox.c(activity, 0.0f, true, 0.0f);
        zyBoxC2.setBg(activity.getColor(com.example.R.color.zy_lt_primary));
        LinearLayout linearLayout6 = new LinearLayout(activity);
        linearLayout6.setOrientation(0);
        linearLayout6.setGravity(16);
        linearLayout6.addView(d(com.example.R.drawable.ic_verified_user, com.example.R.color.zy_on_accent), new LinearLayout.LayoutParams(c(19.0f), c(19.0f)));
        ZyTextView zyTextViewG3 = g(activity.getString(com.example.R.string.sh_go_activation), 15.5f, Typeface.create("sans-serif-medium", 0), com.example.R.color.zy_on_accent);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.setMarginStart(c(8.0f));
        linearLayout6.addView(zyTextViewG3, layoutParams2);
        zyBoxC2.addView(linearLayout6, new FrameLayout.LayoutParams(-2, -2, 17));
        zyBoxC2.setOnTouchListener(new k1(0));
        zyBoxC2.setOnClickListener(new e1(this, 0, m3Var));
        linearLayout5.addView(zyBoxC2, new LinearLayout.LayoutParams(-1, c(50.0f)));
        ZyBox zyBoxC3 = ZyBox.c(activity, 0.0f, true, 1.0f);
        zyBoxC3.setBorderColor(activity.getColor(com.example.R.color.zy_accent_28));
        zyBoxC3.addView(g(activity.getString(com.example.R.string.sh_stay_continue), 15.0f, Typeface.create("sans-serif-medium", 0), com.example.R.color.zy_accent), new FrameLayout.LayoutParams(-2, -2, 17));
        zyBoxC3.setOnTouchListener(new k1(0));
        zyBoxC3.setOnClickListener(new e1(this, 1, runnable));
        linearLayout5.addView(zyBoxC3, e(-1, c(46.0f), 8));
        dialog.setContentView(frameLayout);
        dialog.setOnKeyListener(new f1(0, this));
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setLayout(-1, -1);
            fc1.c(window);
            l60.c(window);
        }
        dialog.setOnShowListener(new g1(0, this));
    }

    public final void a(SpannableStringBuilder spannableStringBuilder, String str) {
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) str);
        Activity activity = this.a;
        spannableStringBuilder.setSpan(new ForegroundColorSpan(activity.getColor(com.example.R.color.zy_text_hi)), length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new l1(FontResourcesCompat.a(activity, com.example.R.font.chakra_petch_semibold)), length, spannableStringBuilder.length(), 33);
    }

    public final void b(Runnable runnable) {
        if (this.f) {
            return;
        }
        this.f = true;
        hd.t(0.0f, 1.0f, 160L, 0L, h, new h1(this, this.e.getAlpha(), this.d.getAlpha(), runnable));
    }

    public final int c(float f) {
        return Math.round(f * this.b);
    }

    public final ImageView d(int i, int i2) {
        Activity activity = this.a;
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(i);
        imageView.setColorFilter(activity.getColor(i2));
        return imageView;
    }

    public final LinearLayout.LayoutParams e(int i, int i2, int i3) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i, i2);
        layoutParams.topMargin = c(i3);
        return layoutParams;
    }

    public final LinearLayout f(int i, String str) {
        Activity activity = this.a;
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(c(8.0f), c(10.0f), c(8.0f), c(10.0f));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(this.b * 14.0f);
        gradientDrawable.setColor(activity.getColor(com.example.R.color.zy_white_04));
        gradientDrawable.setStroke(c(1.0f), activity.getColor(com.example.R.color.zy_white_07));
        linearLayout.setBackground(gradientDrawable);
        linearLayout.addView(d(i, com.example.R.color.zy_ab_off), new LinearLayout.LayoutParams(c(20.0f), c(20.0f)));
        ZyTextView zyTextViewG = g(str, 9.5f, FontResourcesCompat.a(activity, com.example.R.font.oxanium_semibold), com.example.R.color.zy_ab_off);
        zyTextViewG.setLetterSpacing(0.14f);
        zyTextViewG.setGravity(17);
        linearLayout.addView(zyTextViewG, e(-1, -2, 6));
        ZyBox zyBoxC = ZyBox.c(activity, 3.0f, false, 0.0f);
        zyBoxC.setBg(activity.getColor(com.example.R.color.zy_ab_off_bar));
        linearLayout.addView(zyBoxC, e(c(20.0f), c(5.0f), 6));
        return linearLayout;
    }

    public final ZyTextView g(String str, float f, Typeface typeface, int i) {
        Activity activity = this.a;
        ZyTextView zyTextView = new ZyTextView(activity);
        zyTextView.setText(str);
        zyTextView.setTextSize(2, f);
        zyTextView.setTypeface(typeface);
        zyTextView.setTextColor(activity.getColor(i));
        return zyTextView;
    }

    public final LinearLayout.LayoutParams h(int i) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1, 1.0f);
        layoutParams.setMarginStart(c(i));
        return layoutParams;
    }
}
