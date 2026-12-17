package com.example.ui.zayon;

import com.example.R;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.InputFilter;
import android.view.View;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.example.ui.zayon.ZyBox;
import com.example.ui.zayon.ZyTextView;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/vl0.smali */
public final class vl0 {
    public static vl0 r;
    public final Context a;
    public final float b;
    public final WindowManager c;
    public final FrameLayout e;
    public final FrameLayout f;
    public final WindowManager.LayoutParams g;
    public final WindowManager.LayoutParams h;
    public final EditText k;
    public final ZyTextView l;
    public final ZyTextView m;
    public final ZyBox n;
    public boolean o;
    public boolean p;
    public boolean q;
    public final Handler d = new Handler(Looper.getMainLooper());
    public final ZyBox[] i = new ZyBox[6];
    public final ZyTextView[] j = new ZyTextView[6];

    public vl0(Context context) {
        this.a = context;
        float f = context.getResources().getDisplayMetrics().density;
        this.b = f;
        this.c = (WindowManager) context.getSystemService("window");
        int i = context.getResources().getDisplayMetrics().widthPixels;
        int iA = a(16.0f);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 2038, 544, -3);
        layoutParams.gravity = 8388659;
        this.g = layoutParams;
        layoutParams.softInputMode = 32;
        layoutParams.x = Math.max(0, (i - Math.min(i - a(8.0f), a(360.0f))) / 2);
        layoutParams.y = Math.round(context.getResources().getDisplayMetrics().heightPixels * 0.28f);
        WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(-2, -2, 2038, 520, -3);
        layoutParams2.gravity = 8388659;
        this.h = layoutParams2;
        int i2 = iA * 2;
        layoutParams2.x = ((i - a(48.0f)) - i2) - a(4.0f);
        layoutParams2.y = layoutParams.y;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setPadding(iA, iA, iA, iA);
        ZyBox zyBoxC = ZyBox.c(context, 24.0f, false, 1.0f);
        zyBoxC.setBg(context.getColor(com.example.R.color.zy_sheet));
        zyBoxC.setBorderColor(context.getColor(com.example.R.color.zy_accent_28));
        float f2 = 12.0f;
        zyBoxC.setShadowsA(new BoxShadow(f * 12.0f, f * 32.0f, 0.0f, context.getColor(com.example.R.color.zy_black_40)));
        zyBoxC.setPadding(a(14.0f), a(10.0f), a(14.0f), a(16.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        ZyBox zyBoxC2 = ZyBox.c(context, 0.0f, true, 0.0f);
        zyBoxC2.setBg(context.getColor(com.example.R.color.zy_white_18));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(a(32.0f), a(4.0f));
        layoutParams3.gravity = 1;
        linearLayout2.addView(zyBoxC2, layoutParams3);
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setGravity(16);
        ZyBox zyBoxC3 = ZyBox.c(context, 0.0f, true, 0.0f);
        this.n = zyBoxC3;
        zyBoxC3.setBg(context.getColor(com.example.R.color.zy_accent));
        linearLayout3.addView(this.n, new LinearLayout.LayoutParams(a(7.0f), a(7.0f)));
        ZyTextView zyTextViewH = h("", 11.0f, com.example.R.font.chakra_petch_semibold, com.example.R.color.zy_accent);
        this.l = zyTextViewH;
        zyTextViewH.setMaxLines(2);
        final int i3 = 0;
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams4.setMarginStart(a(8.0f));
        linearLayout3.addView(this.l, layoutParams4);
        linearLayout3.addView(d(com.example.R.drawable.ic_remove, new View.OnClickListener() { // from class: tl0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WindowManager windowManager = vl0.this.c;
                vl0.this.c();
                if (vl0.this.o) {
                    windowManager.removeView(vl0.this.e);
                    vl0.this.o = false;
                }
                if (!vl0.this.p) {
                    windowManager.addView(vl0.this.f, vl0.this.h);
                    vl0.this.p = true;
                }
            }
        }));
        final int i4 = 1;
        linearLayout3.addView(d(com.example.R.drawable.ic_close, new View.OnClickListener() { // from class: tl0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                vl0.this.e();
            }
        }));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams5.topMargin = a(6.0f);
        linearLayout2.addView(linearLayout3, layoutParams5);
        linearLayout2.setOnTouchListener(new ul0(this, layoutParams, f * 8.0f, frameLayout));
        linearLayout.addView(linearLayout2);
        int i5 = com.example.R.font.chakra_petch_bold;
        int i6 = com.example.R.color.zy_text_hi;
        View viewH = h(context.getString(com.example.R.string.gl_pair_title), 16.0f, com.example.R.font.chakra_petch_bold, com.example.R.color.zy_text_hi);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams6.topMargin = a(6.0f);
        linearLayout.addView(viewH, layoutParams6);
        FrameLayout frameLayout2 = new FrameLayout(context);
        LinearLayout linearLayout4 = new LinearLayout(context);
        int i7 = 0;
        while (i7 < 6) {
            int i8 = i7;
            int i9 = i2;
            float f3 = f2;
            int i10 = i;
            ZyBox zyBoxC4 = ZyBox.c(context, f3, false, 1.0f);
            ZyTextView zyTextViewH2 = h("", 20.0f, i5, i6);
            zyBoxC4.addView(zyTextViewH2, new FrameLayout.LayoutParams(-2, -2, 17));
            LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(0, -1, 1.0f);
            if (i8 > 0) {
                layoutParams7.setMarginStart(a(6.0f));
            }
            linearLayout4.addView(zyBoxC4, layoutParams7);
            this.i[i8] = zyBoxC4;
            this.j[i8] = zyTextViewH2;
            i7 = i8 + 1;
            i = i10;
            i2 = i9;
            i5 = com.example.R.font.chakra_petch_bold;
            i6 = com.example.R.color.zy_text_hi;
            f2 = 12.0f;
        }
        int i11 = i;
        frameLayout2.addView(linearLayout4, new FrameLayout.LayoutParams(-1, -1));
        EditText editText = new EditText(context);
        this.k = editText;
        editText.setInputType(2);
        this.k.setFilters(new InputFilter[]{new InputFilter.LengthFilter(6)});
        this.k.setBackground(null);
        this.k.setTextColor(0);
        this.k.setCursorVisible(false);
        this.k.setLongClickable(false);
        this.k.setAlpha(0.0f);
        this.k.addTextChangedListener(new l70(2, this));
        frameLayout2.addView(this.k, new FrameLayout.LayoutParams(-1, -1));
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-1, a(48.0f));
        layoutParams8.topMargin = a(10.0f);
        linearLayout.addView(frameLayout2, layoutParams8);
        f("");
        ZyBox zyBoxC5 = ZyBox.c(context, 0.0f, true, 0.0f);
        zyBoxC5.setBg(context.getColor(com.example.R.color.zy_accent));
        ZyTextView zyTextViewH3 = h(context.getString(com.example.R.string.gl_pair_connect), 14.0f, com.example.R.font.chakra_petch_bold, com.example.R.color.zy_on_accent);
        this.m = zyTextViewH3;
        zyBoxC5.addView(zyTextViewH3, new FrameLayout.LayoutParams(-2, -2, 17));
        final int i12 = 2;
        zyBoxC5.setOnClickListener(new View.OnClickListener() { // from class: tl0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                vl0 vl0Var = vl0.this;
                if (!vl0Var.q && !PrivilegeManager.e(vl0Var.a).g.d) {
                    String string = vl0Var.k.getText().toString();
                    if (string.length() < 6) {
                        vl0Var.g(vl0Var.a.getString(com.example.R.string.gl_pair_need6), true);
                        return;
                    }
                    vl0Var.q = true;
                    vl0Var.m.setText(com.example.R.string.gl_pairing);
                    vl0Var.g(vl0Var.a.getString(com.example.R.string.gl_pair_finding_port), false);
                    vl0Var.c();
                    AdbConnectionKeeper f5Var = PrivilegeManager.e(vl0Var.a).g;
                    i1 i1Var = new i1(12, vl0Var);
                    if (!f5Var.d) {
                        f5Var.d = true;
                        new Thread(new a5(0, f5Var, string, i1Var), "zayon-adb-pair").start();
                    }
                }
            }
        });
        LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(-1, a(44.0f));
        layoutParams9.topMargin = a(14.0f);
        linearLayout.addView(zyBoxC5, layoutParams9);
        zyBoxC.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        g(context.getString(com.example.R.string.gl_pair_status_enter), false);
        frameLayout.addView(zyBoxC, new FrameLayout.LayoutParams(Math.min(i11 - a(8.0f), a(360.0f)) - i2, -2));
        FrameLayout frameLayout3 = new FrameLayout(this.a);
        this.f = frameLayout3;
        frameLayout3.setClipChildren(false);
        frameLayout3.setPadding(iA, iA, iA, iA);
        Context context2 = this.a;
        ZyBox zyBoxC6 = ZyBox.c(context2, 0.0f, true, 1.0f);
        zyBoxC6.setBg(context2.getColor(com.example.R.color.zy_sheet));
        zyBoxC6.setBorderColor(context2.getColor(com.example.R.color.zy_accent_40));
        int color = context2.getColor(com.example.R.color.zy_black_40);
        float f4 = this.b;
        zyBoxC6.setShadowsA(new BoxShadow(f4 * 8.0f, f4 * 20.0f, 0.0f, color));
        ImageView imageView = new ImageView(context2);
        imageView.setImageResource(com.example.R.drawable.ic_key);
        imageView.setColorFilter(context2.getColor(com.example.R.color.zy_accent));
        zyBoxC6.addView(imageView, new FrameLayout.LayoutParams(a(22.0f), a(22.0f), 17));
        final int i13 = 3;
        zyBoxC6.setOnClickListener(new View.OnClickListener() { // from class: tl0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                vl0.this.b();
            }
        });
        zyBoxC6.setOnTouchListener(new ul0(this, this.h, this.b * 8.0f, frameLayout3));
        frameLayout3.addView(zyBoxC6, new FrameLayout.LayoutParams(a(48.0f), a(48.0f)));
    }

    public final int a(float f) {
        return Math.round(f * this.b);
    }

    public final void b() {
        boolean z = this.p;
        WindowManager windowManager = this.c;
        if (z) {
            windowManager.removeView(this.f);
            this.p = false;
        }
        if (!this.o) {
            WindowManager.LayoutParams layoutParams = this.g;
            FrameLayout frameLayout = this.e;
            windowManager.addView(frameLayout, layoutParams);
            this.o = true;
            View childAt = frameLayout.getChildAt(0);
            childAt.setAlpha(0.0f);
            childAt.setScaleX(0.92f);
            childAt.setScaleY(0.92f);
            hd.t(0.0f, 1.0f, 360L, 0L, AnimInterpolators.a, new ViewPropertyTweenCallback(childAt, 3));
        }
        this.d.postDelayed(new AdbPairSheetRunnable(this, 0), 200L);
    }

    public final void c() {
        InputMethodManager inputMethodManager = (InputMethodManager) this.a.getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(this.k.getWindowToken(), 0);
        }
    }

    public final FrameLayout d(int i, View.OnClickListener onClickListener) {
        Context context = this.a;
        FrameLayout frameLayout = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(i);
        imageView.setColorFilter(context.getColor(com.example.R.color.zy_text_dim));
        frameLayout.addView(imageView, new FrameLayout.LayoutParams(a(18.0f), a(18.0f), 17));
        frameLayout.setOnClickListener(onClickListener);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(a(30.0f), a(30.0f)));
        return frameLayout;
    }

    public final void e() {
        c();
        boolean z = this.o;
        WindowManager windowManager = this.c;
        if (z) {
            windowManager.removeView(this.e);
        }
        if (this.p) {
            windowManager.removeView(this.f);
        }
        this.p = false;
        this.o = false;
        if (r == this) {
            r = null;
        }
    }

    public final void f(String str) {
        int i = 0;
        while (i < 6) {
            boolean z = i < str.length();
            boolean z2 = i == Math.min(str.length(), 5) && str.length() < 6;
            this.j[i].setText(z ? String.valueOf(str.charAt(i)) : "");
            ZyBox[] zyBoxArr = this.i;
            ZyBox zyBox = zyBoxArr[i];
            int i2 = z ? com.example.R.color.zy_accent_10 : com.example.R.color.zy_white_04;
            Context context = this.a;
            zyBox.setBg(context.getColor(i2));
            zyBoxArr[i].setBorderColor(context.getColor((z || z2) ? com.example.R.color.zy_accent_50 : com.example.R.color.zy_white_08));
            i++;
        }
    }

    public final void g(String str, boolean z) {
        int color = this.a.getColor(z ? com.example.R.color.zy_ov_coral : com.example.R.color.zy_accent);
        ZyTextView zyTextView = this.l;
        zyTextView.setText(str);
        zyTextView.setTextColor(color);
        this.n.setBg(color);
    }

    public final ZyTextView h(String str, float f, int i, int i2) {
        Context context = this.a;
        ZyTextView zyTextView = new ZyTextView(context);
        zyTextView.setText(str);
        zyTextView.setTextSize(2, f);
        zyTextView.setTypeface(FontResourcesCompat.a(context, i));
        zyTextView.setTextColor(context.getColor(i2));
        return zyTextView;
    }
}
