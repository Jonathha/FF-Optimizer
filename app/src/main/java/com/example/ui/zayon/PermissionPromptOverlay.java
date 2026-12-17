package com.example.ui.zayon;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.example.MainActivity;
import com.example.ui.zayon.ZyBox;
import com.example.ui.zayon.perm.DashLineView;
import java.util.ArrayList;

public final class PermissionPromptOverlay extends FrameLayout {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public final float h;
    public final View i;
    public final View j;
    public final View k;
    public final View l;
    public final View m;
    public final View n;
    public final ZyBox o;
    public final ZyBox p;
    public final ImageView q;
    public final TextView r;
    public final TextView s;
    public final TextView t;
    public final DashLineView u;
    public final int v;
    public final int w;
    public final int x;
    public final ArrayList y;
    public PermissionSpec z;

    public PermissionPromptOverlay(MainActivity mainActivity) {
        super(mainActivity, null);
        this.y = new ArrayList();
        this.h = getResources().getDisplayMetrics().density;
        setVisibility(8);
        this.v = mainActivity.getColor(com.example.R.color.zy_accent);
        this.w = mainActivity.getColor(com.example.R.color.zy_accent_40);
        this.x = mainActivity.getColor(com.example.R.color.zy_text_soft);
        View view = new View(mainActivity);
        this.i = view;
        view.setBackgroundColor(mainActivity.getColor(com.example.R.color.zy_black_60));
        final int i = 1;
        view.setClickable(true);
        final int i2 = 0;
        view.setOnClickListener(new View.OnClickListener() { // from class: sm0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i3 = i2;
                PermissionPromptOverlay vm0Var = PermissionPromptOverlay.this;
                switch (i3) {
                    case 0:
                        if (vm0Var.D && vm0Var.A && !vm0Var.B && !vm0Var.C) {
                            vm0Var.B = true;
                            vm0Var.c();
                            break;
                        }
                        break;
                    case 1:
                        if (vm0Var.getContext() instanceof Activity) {
                            PermissionSpec.a((Activity) vm0Var.getContext());
                        }
                        break;
                    default:
                        if (vm0Var.z != null && (vm0Var.getContext() instanceof Activity)) {
                            PermissionSpec wm0Var = vm0Var.z;
                            Activity activity = (Activity) vm0Var.getContext();
                            try {
                                switch (wm0Var.h.h) {
                                    case 18:
                                        Uri uri = Uri.parse("package:" + activity.getPackageName());
                                        if (Build.VERSION.SDK_INT >= 30) {
                                            try {
                                                activity.startActivity(new Intent("android.settings.MANAGE_APP_OVERLAY_PERMISSION", uri));
                                                break;
                                            } catch (ActivityNotFoundException | SecurityException unused) {
                                            }
                                        }
                                        activity.startActivity(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", uri));
                                        break;
                                    case 19:
                                    case 21:
                                    default:
                                        activity.startActivity(new Intent("android.settings.ACCESSIBILITY_SETTINGS"));
                                        break;
                                    case 20:
                                        try {
                                            activity.startActivity(new Intent("android.settings.USAGE_ACCESS_SETTINGS", Uri.parse("package:" + activity.getPackageName())));
                                        } catch (ActivityNotFoundException | SecurityException unused2) {
                                            activity.startActivity(new Intent("android.settings.USAGE_ACCESS_SETTINGS"));
                                        }
                                        break;
                                    case 22:
                                        if (Build.VERSION.SDK_INT >= 33 && !activity.getSharedPreferences("zayon_perm", 0).getBoolean("notif_asked_twice", false)) {
                                            qv3.h(activity, new String[]{"android.permission.POST_NOTIFICATIONS"}, 4101);
                                        } else {
                                            try {
                                                activity.startActivity(new Intent("android.settings.APP_NOTIFICATION_SETTINGS").putExtra("android.provider.extra.APP_PACKAGE", activity.getPackageName()));
                                            } catch (ActivityNotFoundException unused3) {
                                                PermissionSpec.a(activity);
                                                return;
                                            }
                                        }
                                        break;
                                }
                            } catch (ActivityNotFoundException | SecurityException unused4) {
                                return;
                            }
                            break;
                        }
                        break;
                }
            }
        });
        view.setAlpha(0.0f);
        addView(view, new FrameLayout.LayoutParams(-1, -1));
        View viewInflate = LayoutInflater.from(mainActivity).inflate(com.example.R.layout.perm_sheet, (ViewGroup) this, false);
        this.j = viewInflate;
        addView(viewInflate);
        View viewFindViewById = viewInflate.findViewById(com.example.R.id.perm_g1);
        this.k = viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(com.example.R.id.perm_g2);
        this.l = viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(com.example.R.id.perm_g3);
        this.m = viewFindViewById3;
        this.o = (ZyBox) viewInflate.findViewById(com.example.R.id.perm_orb);
        this.p = (ZyBox) viewInflate.findViewById(com.example.R.id.perm_badge);
        this.q = (ImageView) viewInflate.findViewById(com.example.R.id.perm_icon);
        this.r = (TextView) viewInflate.findViewById(com.example.R.id.perm_title);
        this.s = (TextView) viewInflate.findViewById(com.example.R.id.perm_desc);
        this.t = (TextView) viewInflate.findViewById(com.example.R.id.perm_note);
        this.u = (DashLineView) viewInflate.findViewById(com.example.R.id.perm_dash);
        View[] viewArr = {viewFindViewById, viewFindViewById2, viewFindViewById3};
        for (int i3 = 0; i3 < 3; i3++) {
            viewArr[i3].forceHasOverlappingRendering(false);
        }
        int paddingBottom = this.j.getPaddingBottom();
        View view2 = this.j;
        MergedBottomInsetsListener m00Var = new MergedBottomInsetsListener(paddingBottom, 4);
        ViewCompat.setOnApplyWindowInsetsListener(view2, m00Var);
        View viewFindViewById4 = this.j.findViewById(com.example.R.id.perm_detail);
        View viewFindViewById5 = this.j.findViewById(com.example.R.id.perm_connect);
        this.n = viewFindViewById5;
        viewFindViewById4.setOnTouchListener(new k1(7));
        viewFindViewById5.setOnTouchListener(new k1(7));
        viewFindViewById4.setOnClickListener(new View.OnClickListener() { // from class: sm0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                int i4 = i;
                PermissionPromptOverlay vm0Var = PermissionPromptOverlay.this;
                switch (i4) {
                    case 0:
                        if (vm0Var.D && vm0Var.A && !vm0Var.B && !vm0Var.C) {
                            vm0Var.B = true;
                            vm0Var.c();
                            break;
                        }
                        break;
                    case 1:
                        if (vm0Var.getContext() instanceof Activity) {
                            PermissionSpec.a((Activity) vm0Var.getContext());
                        }
                        break;
                    default:
                        if (vm0Var.z != null && (vm0Var.getContext() instanceof Activity)) {
                            PermissionSpec wm0Var = vm0Var.z;
                            Activity activity = (Activity) vm0Var.getContext();
                            try {
                                switch (wm0Var.h.h) {
                                    case 18:
                                        Uri uri = Uri.parse("package:" + activity.getPackageName());
                                        if (Build.VERSION.SDK_INT >= 30) {
                                            try {
                                                activity.startActivity(new Intent("android.settings.MANAGE_APP_OVERLAY_PERMISSION", uri));
                                                break;
                                            } catch (ActivityNotFoundException | SecurityException unused) {
                                            }
                                        }
                                        activity.startActivity(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", uri));
                                        break;
                                    case 19:
                                    case 21:
                                    default:
                                        activity.startActivity(new Intent("android.settings.ACCESSIBILITY_SETTINGS"));
                                        break;
                                    case 20:
                                        try {
                                            activity.startActivity(new Intent("android.settings.USAGE_ACCESS_SETTINGS", Uri.parse("package:" + activity.getPackageName())));
                                        } catch (ActivityNotFoundException | SecurityException unused2) {
                                            activity.startActivity(new Intent("android.settings.USAGE_ACCESS_SETTINGS"));
                                        }
                                        break;
                                    case 22:
                                        if (Build.VERSION.SDK_INT >= 33 && !activity.getSharedPreferences("zayon_perm", 0).getBoolean("notif_asked_twice", false)) {
                                            qv3.h(activity, new String[]{"android.permission.POST_NOTIFICATIONS"}, 4101);
                                        } else {
                                            try {
                                                activity.startActivity(new Intent("android.settings.APP_NOTIFICATION_SETTINGS").putExtra("android.provider.extra.APP_PACKAGE", activity.getPackageName()));
                                            } catch (ActivityNotFoundException unused3) {
                                                PermissionSpec.a(activity);
                                                return;
                                            }
                                        }
                                        break;
                                }
                            } catch (ActivityNotFoundException | SecurityException unused4) {
                                return;
                            }
                            break;
                        }
                        break;
                }
            }
        });
        final int i4 = 2;
        viewFindViewById5.setOnClickListener(new View.OnClickListener() { // from class: sm0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                int i5 = i4;
                PermissionPromptOverlay vm0Var = PermissionPromptOverlay.this;
                switch (i5) {
                    case 0:
                        if (vm0Var.D && vm0Var.A && !vm0Var.B && !vm0Var.C) {
                            vm0Var.B = true;
                            vm0Var.c();
                            break;
                        }
                        break;
                    case 1:
                        if (vm0Var.getContext() instanceof Activity) {
                            PermissionSpec.a((Activity) vm0Var.getContext());
                        }
                        break;
                    default:
                        if (vm0Var.z != null && (vm0Var.getContext() instanceof Activity)) {
                            PermissionSpec wm0Var = vm0Var.z;
                            Activity activity = (Activity) vm0Var.getContext();
                            try {
                                switch (wm0Var.h.h) {
                                    case 18:
                                        Uri uri = Uri.parse("package:" + activity.getPackageName());
                                        if (Build.VERSION.SDK_INT >= 30) {
                                            try {
                                                activity.startActivity(new Intent("android.settings.MANAGE_APP_OVERLAY_PERMISSION", uri));
                                                break;
                                            } catch (ActivityNotFoundException | SecurityException unused) {
                                            }
                                        }
                                        activity.startActivity(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", uri));
                                        break;
                                    case 19:
                                    case 21:
                                    default:
                                        activity.startActivity(new Intent("android.settings.ACCESSIBILITY_SETTINGS"));
                                        break;
                                    case 20:
                                        try {
                                            activity.startActivity(new Intent("android.settings.USAGE_ACCESS_SETTINGS", Uri.parse("package:" + activity.getPackageName())));
                                        } catch (ActivityNotFoundException | SecurityException unused2) {
                                            activity.startActivity(new Intent("android.settings.USAGE_ACCESS_SETTINGS"));
                                        }
                                        break;
                                    case 22:
                                        if (Build.VERSION.SDK_INT >= 33 && !activity.getSharedPreferences("zayon_perm", 0).getBoolean("notif_asked_twice", false)) {
                                            qv3.h(activity, new String[]{"android.permission.POST_NOTIFICATIONS"}, 4101);
                                        } else {
                                            try {
                                                activity.startActivity(new Intent("android.settings.APP_NOTIFICATION_SETTINGS").putExtra("android.provider.extra.APP_PACKAGE", activity.getPackageName()));
                                            } catch (ActivityNotFoundException unused3) {
                                                PermissionSpec.a(activity);
                                                return;
                                            }
                                        }
                                        break;
                                }
                            } catch (ActivityNotFoundException | SecurityException unused4) {
                                return;
                            }
                            break;
                        }
                        break;
                }
            }
        });
    }

    public static void d(View view, long j) {
        view.animate().alpha(1.0f).translationY(0.0f).setDuration(300L).setStartDelay(j).setInterpolator(AnimInterpolators.h).start();
    }

    public final void a(PermissionSpec wm0Var) {
        this.z = wm0Var;
        int i = wm0Var.b;
        ImageView imageView = this.q;
        imageView.setImageResource(i);
        imageView.setColorFilter(this.x);
        this.r.setText(getContext().getString(wm0Var.c));
        this.s.setText(getContext().getString(wm0Var.d));
        this.t.setText(getContext().getString(wm0Var.e));
        this.n.setVisibility(0);
        ZyBox zyBox = this.o;
        zyBox.setBorderDashed(true);
        zyBox.setBorderColor(this.w);
    }

    public final void b() {
        int i = 1;
        this.A = true;
        this.C = true;
        setVisibility(0);
        View view = this.j;
        view.setVisibility(4);
        View[] viewArr = {this.k, this.l, this.m};
        for (int i2 = 0; i2 < 3; i2++) {
            View view2 = viewArr[i2];
            view2.animate().cancel();
            view2.setAlpha(0.0f);
            view2.setTranslationY(this.h * 14.0f);
        }
        view.post(new PermissionPromptRunnable(this, i));
    }

    public final void c() {
        View view = this.j;
        hd.t(view.getTranslationY(), view.getHeight(), 450L, 0L, AnimInterpolators.a, new ViewPropertyTweenCallback(view, 1));
        View view2 = this.i;
        hd.t(view2.getAlpha(), 0.0f, 450L, 0L, AnimInterpolators.h, new ViewPropertyTweenCallback(view2, 0));
        postDelayed(new PermissionPromptRunnable(this, 2), 450L);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.A && super.dispatchTouchEvent(motionEvent);
    }
}
