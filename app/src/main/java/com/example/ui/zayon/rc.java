package com.example.ui.zayon;

import android.content.Context;
import android.os.BatteryManager;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.example.ui.zayon.FitFrame;
import com.example.ui.zayon.ZyBox;
import com.example.ui.zayon.gamespace.BatteryIconView;
import com.example.ui.zayon.gamespace.TempRangeView;
import java.io.File;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/rc.smali */
public final class rc {
    public static final Locale x0 = new Locale("in", "ID");
    public static final String[] y0 = {"/sys/class/power_supply/usb/usb_type", "/sys/class/power_supply/usb/real_type", "/sys/class/power_supply/usb/type", "/sys/class/power_supply/charger/real_type"};
    public final TextView A;
    public final TextView B;
    public final TextView C;
    public final TextView D;
    public final TextView E;
    public final TextView F;
    public final TextView G;
    public final TextView H;
    public final TextView I;
    public final TextView J;
    public final BatteryIconView K;
    public final TempRangeView L;
    public final int M;
    public final int N;
    public final int O;
    public final int P;
    public final int Q;
    public final int R;
    public final int S;
    public final int T;
    public final int U;
    public final int V;
    public final int W;
    public final int X;
    public final int Y;
    public final int Z;
    public final Context a;
    public final int a0;
    public final Context b;
    public final int b0;
    public final GameSpaceActivityBridge c;
    public final int c0;
    public final float d;
    public final int d0;
    public final int e0;
    public boolean f0;
    public final PrivilegeManager g;
    public boolean g0;
    public final BatteryManager h;
    public boolean h0;
    public final ZyBox i;
    public final boolean i0;
    public final ZyBox j;
    public long j0;
    public final ZyBox k;
    public final ZyBox l;
    public float l0;
    public final ZyBox m;
    public float m0;
    public final ImageView n;
    public double n0;
    public final ImageView o;
    public int o0;
    public final ImageView p;
    public final TextView q;
    public int q0;
    public final TextView r;
    public int r0;
    public final TextView s;
    public boolean s0;
    public final TextView t;
    public String t0;
    public final TextView u;
    public long u0;
    public final TextView v;
    public boolean v0;
    public final TextView w;
    public final TextView x;
    public final TextView y;
    public final TextView z;
    public final Handler e = new Handler(Looper.getMainLooper());
    public final ExecutorService f = Executors.newSingleThreadExecutor();
    public float k0 = Float.NaN;
    public final float[] p0 = new float[60];
    public final s1 w0 = new s1(2, this);

    public rc(View view, GameSpaceActivityBridge x00Var) {
        Context context = view.getContext();
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.b = context;
        this.c = x00Var;
        this.d = context.getResources().getDisplayMetrics().density;
        this.g = PrivilegeManager.e(applicationContext);
        this.h = (BatteryManager) applicationContext.getSystemService("batterymanager");
        if (view instanceof FitFrame) {
            ((FitFrame) view).b(807.0f);
        }
        this.M = context.getColor(com.example.R.color.zy_accent);
        this.N = context.getColor(com.example.R.color.zy_pf_green);
        this.O = context.getColor(com.example.R.color.zy_pf_warm);
        this.P = context.getColor(com.example.R.color.zy_pf_hot);
        this.Q = context.getColor(com.example.R.color.zy_text_mute);
        this.R = context.getColor(com.example.R.color.zy_text_soft);
        this.S = context.getColor(com.example.R.color.zy_text_hi);
        this.T = context.getColor(com.example.R.color.zy_pf_stop_tx);
        this.U = context.getColor(com.example.R.color.zy_bt_green_40);
        this.V = context.getColor(com.example.R.color.zy_accent_30);
        this.W = context.getColor(com.example.R.color.zy_accent_16);
        this.X = context.getColor(com.example.R.color.zy_white_05);
        this.Y = context.getColor(com.example.R.color.zy_white_03);
        this.Z = context.getColor(com.example.R.color.zy_white_07);
        this.a0 = context.getColor(com.example.R.color.zy_accent_08);
        this.b0 = context.getColor(com.example.R.color.zy_accent_50);
        this.c0 = context.getColor(com.example.R.color.zy_white_06);
        this.d0 = context.getColor(com.example.R.color.zy_white_14);
        this.e0 = context.getColor(com.example.R.color.zy_accent_25);
        this.i = (ZyBox) view.findViewById(com.example.R.id.bt_state_pill);
        this.n = (ImageView) view.findViewById(com.example.R.id.bt_state_icon);
        this.q = (TextView) view.findViewById(com.example.R.id.bt_state_text);
        this.K = (BatteryIconView) view.findViewById(com.example.R.id.bt_icon);
        this.r = (TextView) view.findViewById(com.example.R.id.bt_pct);
        this.s = (TextView) view.findViewById(com.example.R.id.bt_est_lbl);
        this.t = (TextView) view.findViewById(com.example.R.id.bt_est);
        this.C = a(view, com.example.R.id.bt_cell_temp, context.getString(com.example.R.string.gs_label_temp));
        this.D = a(view, com.example.R.id.bt_cell_volt, context.getString(com.example.R.string.gs_batt_voltage));
        this.E = a(view, com.example.R.id.bt_cell_cur, context.getString(com.example.R.string.gs_batt_current_out));
        TextView textView = (TextView) view.findViewById(com.example.R.id.bt_cell_cur).findViewById(com.example.R.id.bt_cell_label);
        this.F = textView;
        this.G = a(view, com.example.R.id.bt_cell_health, context.getString(com.example.R.string.gs_batt_health));
        textView.setMaxLines(2);
        this.o = (ImageView) view.findViewById(com.example.R.id.bt_t_icon);
        this.u = (TextView) view.findViewById(com.example.R.id.bt_t_title);
        this.v = (TextView) view.findViewById(com.example.R.id.bt_t_state);
        this.L = (TempRangeView) view.findViewById(com.example.R.id.bt_range);
        this.H = c(view, com.example.R.id.bt_stat_start, context.getString(com.example.R.string.gs_batt_stat_start));
        this.I = c(view, com.example.R.id.bt_stat_avg, context.getString(com.example.R.string.gs_batt_stat_avg));
        this.J = c(view, com.example.R.id.bt_stat_max, context.getString(com.example.R.string.gs_batt_stat_max));
        ZyBox zyBox = (ZyBox) view.findViewById(com.example.R.id.bt_saver);
        this.j = zyBox;
        this.k = (ZyBox) view.findViewById(com.example.R.id.bt_sv_track);
        this.l = (ZyBox) view.findViewById(com.example.R.id.bt_sv_knob);
        this.w = (TextView) view.findViewById(com.example.R.id.bt_sv_sub);
        this.m = (ZyBox) view.findViewById(com.example.R.id.bt_fc_icbox);
        this.p = (ImageView) view.findViewById(com.example.R.id.bt_fc_icon);
        this.x = (TextView) view.findViewById(com.example.R.id.bt_fc_state);
        this.y = (TextView) view.findViewById(com.example.R.id.bt_fc_watt);
        this.z = (TextView) view.findViewById(com.example.R.id.bt_fc_plug);
        this.A = (TextView) view.findViewById(com.example.R.id.bt_fc_proto);
        this.B = (TextView) view.findViewById(com.example.R.id.bt_fc_note);
        View viewFindViewById = view.findViewById(com.example.R.id.bt_scale);
        final View viewFindViewById2 = view.findViewById(com.example.R.id.bt_scale_40);
        final View viewFindViewById3 = view.findViewById(com.example.R.id.bt_scale_45);
        viewFindViewById.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: qc
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                float f = i3 - i;
                View view3 = viewFindViewById2;
                view3.setTranslationX((0.5f * f) - (view3.getWidth() / 2.0f));
                View view4 = viewFindViewById3;
                view4.setTranslationX((f * 0.75f) - (view4.getWidth() / 2.0f));
            }
        });
        this.i0 = new File("/sys/class/typec").isDirectory();
        this.h0 = ll3.c(applicationContext);
        d(false);
        zyBox.setOnClickListener(new d1(1, this));
    }

    public static TextView a(View view, int i, String str) {
        View viewFindViewById = view.findViewById(i);
        ((TextView) viewFindViewById.findViewById(com.example.R.id.bt_cell_label)).setText(str);
        return (TextView) viewFindViewById.findViewById(com.example.R.id.bt_cell_value);
    }

    public static String b(float f) {
        return String.format(Locale.US, "%.1f", Float.valueOf(f)).replace('.', ',');
    }

    public static TextView c(View view, int i, String str) {
        View viewFindViewById = view.findViewById(i);
        ((TextView) viewFindViewById.findViewById(com.example.R.id.bt_stat_label)).setText(str);
        return (TextView) viewFindViewById.findViewById(com.example.R.id.bt_stat_value);
    }

    public final void d(boolean z) {
        boolean z2 = this.h0;
        final int i = z2 ? this.a0 : this.Y;
        final int i2 = z2 ? this.b0 : this.Z;
        final int i3 = z2 ? this.e0 : this.c0;
        int i4 = this.M;
        final int i5 = z2 ? i4 : this.d0;
        int i6 = this.Q;
        final int i7 = z2 ? i4 : i6;
        float f = z2 ? this.d * 18.0f : 0.0f;
        String string = this.b.getString(z2 ? com.example.R.string.gs_state_on : com.example.R.string.gs_state_off);
        TextView textView = this.w;
        textView.setText(string);
        if (z2) {
            i6 = this.N;
        }
        textView.setTextColor(i6);
        ZyBox zyBox = this.j;
        ZyBox zyBox2 = this.l;
        ZyBox zyBox3 = this.k;
        if (!z) {
            zyBox.setBg(i);
            zyBox.setBorderColor(i2);
            zyBox3.setBg(i3);
            zyBox3.setBorderColor(i5);
            zyBox2.setBg(i7);
            zyBox2.setTranslationX(f);
            return;
        }
        final int bg = zyBox.getBg();
        final int borderColor = zyBox.getBorderColor();
        final int bg2 = zyBox3.getBg();
        final int borderColor2 = zyBox3.getBorderColor();
        final int bg3 = zyBox2.getBg();
        hd.t(0.0f, 1.0f, 300L, 0L, AnimInterpolators.h, new FloatTweenCallback() { // from class: pc
            @Override // com.example.ui.zayon.FloatTweenCallback
            public final void h(float f2) {
                rc rcVar = rc.this;
                ZyBox zyBox4 = rcVar.j;
                zyBox4.setBg(hd.n(f2, bg, i));
                zyBox4.setBorderColor(hd.n(f2, borderColor, i2));
                ZyBox zyBox5 = rcVar.k;
                zyBox5.setBg(hd.n(f2, bg2, i3));
                zyBox5.setBorderColor(hd.n(f2, borderColor2, i5));
                rcVar.l.setBg(hd.n(f2, bg3, i7));
            }
        });
        zyBox2.animate().translationX(f).setDuration(300L).setInterpolator(AnimInterpolators.b).start();
    }
}
