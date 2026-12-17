package com.example.ui.zayon;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.example.ui.zayon.FitFrame;
import com.example.ui.zayon.ZyBox;
import com.example.ui.zayon.gamespace.PerfGraphView;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.lang.reflect.Array;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/qm0.smali */
public final class qm0 {
    public static final String[] o0 = {"CPU", "GPU", "RAM", "FPS"};
    public final LinearLayout A;
    public final View B;
    public final int[] C;
    public final int[] D;
    public final int F;
    public final int G;
    public final int H;
    public final int I;
    public final int J;
    public final int K;
    public final int L;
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
    public final Context b;
    public final jz1 c;
    public int c0;
    public final float d;
    public boolean e0;
    public boolean f0;
    public final PrivilegeManager h;
    public int h0;
    public final mm0 i;
    public long i0;
    public final LayoutInflater j;
    public String[] l0;
    public final om0 m0;
    public final PerfGraphView n;
    public final om0 n0;
    public final ZyBox o;
    public final ImageView p;
    public final ImageView q;
    public final TextView r;
    public final TextView s;
    public final TextView t;
    public final TextView u;
    public final TextView v;
    public final TextView w;
    public final TextView x;
    public final View y;
    public final View z;
    public final Handler e = new Handler(Looper.getMainLooper());
    public final ExecutorService f = Executors.newSingleThreadExecutor();
    public final ExecutorService g = Executors.newSingleThreadExecutor();
    public final ZyBox[] k = new ZyBox[4];
    public final TextView[] l = new TextView[4];
    public final TextView[] m = new TextView[4];
    public final float[] E = {100.0f, 100.0f, 100.0f, 120.0f};
    public final int[][] a0 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 4, 60);
    public final int[] b0 = {-1, -1, -1, -1};
    public int d0 = 0;
    public int g0 = 0;
    public List j0 = Collections.EMPTY_LIST;
    public final HashMap k0 = new HashMap();

    public qm0(View view, jz1 jz1Var) {
        int i = 1;
        int i2 = 0;
        this.m0 = new om0(this, i2);
        this.n0 = new om0(this, i);
        Context context = view.getContext();
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.b = context;
        this.c = jz1Var;
        this.B = view;
        this.d = context.getResources().getDisplayMetrics().density;
        this.h = PrivilegeManager.e(applicationContext);
        this.j = LayoutInflater.from(context);
        i1 i1Var = new i1(16, this);
        mm0 mm0Var = new mm0();
        mm0Var.i = new fg0(applicationContext, null, new i1(15, i1Var));
        this.i = mm0Var;
        if (view instanceof FitFrame) {
            ((FitFrame) view).b(807.0f);
        }
        int color = context.getColor(com.example.R.color.zy_accent);
        this.F = color;
        this.G = context.getColor(com.example.R.color.zy_accent_12);
        this.H = context.getColor(com.example.R.color.zy_accent_60);
        this.I = context.getColor(com.example.R.color.zy_white_03);
        this.J = context.getColor(com.example.R.color.zy_white_06);
        this.K = context.getColor(com.example.R.color.zy_white_08);
        this.L = context.getColor(com.example.R.color.zy_white_12);
        this.M = context.getColor(com.example.R.color.zy_text_off);
        this.N = context.getColor(com.example.R.color.zy_text_mute);
        this.O = context.getColor(com.example.R.color.zy_text_soft);
        this.P = context.getColor(com.example.R.color.zy_pf_green);
        this.Q = context.getColor(com.example.R.color.zy_pf_warm);
        this.R = context.getColor(com.example.R.color.zy_pf_hot);
        this.S = context.getColor(com.example.R.color.zy_pf_green_35);
        this.T = context.getColor(com.example.R.color.zy_pf_warm_40);
        this.U = context.getColor(com.example.R.color.zy_pf_hot_45);
        this.V = context.getColor(com.example.R.color.zy_pf_stop_bg);
        this.W = context.getColor(com.example.R.color.zy_pf_stop_bd);
        this.X = context.getColor(com.example.R.color.zy_pf_stop_tx);
        this.Y = context.getColor(com.example.R.color.zy_pf_done_bg);
        this.Z = context.getColor(com.example.R.color.zy_pf_done_bd);
        this.C = new int[]{color, context.getColor(com.example.R.color.zy_pf_gpu), context.getColor(com.example.R.color.zy_pf_ram), context.getColor(com.example.R.color.zy_text_hi)};
        this.D = new int[]{context.getColor(com.example.R.color.zy_accent_14), context.getColor(com.example.R.color.zy_pf_gpu_14), context.getColor(com.example.R.color.zy_pf_ram_12), context.getColor(com.example.R.color.zy_pf_fps_08)};
        int[] iArr = {com.example.R.id.pf_chip_cpu, com.example.R.id.pf_chip_gpu, com.example.R.id.pf_chip_ram, com.example.R.id.pf_chip_fps};
        while (i2 < 4) {
            this.k[i2] = (ZyBox) view.findViewById(iArr[i2]);
            this.l[i2] = (TextView) this.k[i2].findViewById(com.example.R.id.pf_chip_label);
            this.m[i2] = (TextView) this.k[i2].findViewById(com.example.R.id.pf_chip_value);
            this.l[i2].setText(o0[i2]);
            this.k[i2].setOnClickListener(new y00(this, i2, i));
            i2++;
        }
        PerfGraphView perfGraphView = (PerfGraphView) view.findViewById(com.example.R.id.pf_graph);
        this.n = perfGraphView;
        this.o = (ZyBox) view.findViewById(com.example.R.id.pf_temp_pill);
        this.p = (ImageView) view.findViewById(com.example.R.id.pf_temp_icon);
        this.r = (TextView) view.findViewById(com.example.R.id.pf_temp_value);
        this.s = (TextView) view.findViewById(com.example.R.id.pf_temp_state);
        this.t = (TextView) view.findViewById(com.example.R.id.pf_ram_txt);
        this.u = (TextView) view.findViewById(com.example.R.id.pf_ram_sub);
        ZyBox zyBox = (ZyBox) view.findViewById(com.example.R.id.pf_clean);
        View viewFindViewById = view.findViewById(com.example.R.id.pf_clean_fill);
        this.y = viewFindViewById;
        this.v = (TextView) view.findViewById(com.example.R.id.pf_clean_label);
        this.A = (LinearLayout) view.findViewById(com.example.R.id.pf_apps);
        this.z = view.findViewById(com.example.R.id.pf_empty);
        this.q = (ImageView) view.findViewById(com.example.R.id.pf_empty_icon);
        this.w = (TextView) view.findViewById(com.example.R.id.pf_empty_text);
        this.x = (TextView) view.findViewById(com.example.R.id.pf_freed);
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        layoutParams.width = -1;
        viewFindViewById.setLayoutParams(layoutParams);
        viewFindViewById.setPivotX(0.0f);
        viewFindViewById.setScaleX(0.0f);
        zyBox.setOnClickListener(new d1(8, this));
        h();
        c();
        int[][] iArr2 = this.a0;
        int i3 = this.d0;
        perfGraphView.a(iArr2[i3], 0, this.E[i3], this.C[i3], this.D[i3]);
    }

    public static String b(File file) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            try {
                String line = bufferedReader.readLine();
                bufferedReader.close();
                return line;
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception unused) {
            return null;
        }
    }

    public static float i(String str) {
        String strB = b(new File(str));
        if (strB == null) {
            return Float.NaN;
        }
        try {
            float f = Long.parseLong(strB.trim());
            if (f > 1000.0f) {
                f /= 1000.0f;
            }
            if (f < 10.0f || f > 130.0f) {
                return Float.NaN;
            }
            return f;
        } catch (NumberFormatException unused) {
            return Float.NaN;
        }
    }

    public final HashMap a(String str) {
        iu iuVarL = this.h.l(str);
        if (iuVarL.b != 0) {
            return null;
        }
        String[] strArrSplit = iuVarL.a.split("\n");
        if (strArrSplit.length < 2) {
            return null;
        }
        String[] strArrSplit2 = strArrSplit[0].trim().split("\\s+");
        int i = -1;
        for (int i2 = 0; i2 < strArrSplit2.length; i2++) {
            if (strArrSplit2[i2].equalsIgnoreCase("RSS")) {
                i = i2;
            }
        }
        if (i < 0) {
            return null;
        }
        HashMap map = new HashMap();
        for (int i3 = 1; i3 < strArrSplit.length; i3++) {
            String[] strArrSplit3 = strArrSplit[i3].trim().split("\\s+");
            if (strArrSplit3.length > i && strArrSplit3.length >= 2) {
                String strSubstring = strArrSplit3[strArrSplit3.length - 1];
                if (strSubstring.contains(".")) {
                    int iIndexOf = strSubstring.indexOf(58);
                    if (iIndexOf > 0) {
                        strSubstring = strSubstring.substring(0, iIndexOf);
                    }
                    try {
                        long jLongValue = Long.parseLong(strArrSplit3[i]);
                        Long l = (Long) map.get(strSubstring);
                        if (l != null) {
                            jLongValue += l.longValue();
                        }
                        map.put(strSubstring, Long.valueOf(jLongValue));
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
        return map;
    }

    public final void c() {
        for (int i = 0; i < 4; i++) {
            int i2 = this.b0[i];
            String strValueOf = "—";
            if (i == 3 && i2 < 0) {
                Display display = this.B.getDisplay();
                int iRound = display == null ? -1 : Math.round(display.getRefreshRate());
                if (iRound > 0) {
                    strValueOf = iRound + " Hz";
                }
            } else if (i2 < 0) {
                if (i == 1) {
                    strValueOf = "N/A";
                }
            } else if (i == 3) {
                strValueOf = String.valueOf(i2);
            } else {
                strValueOf = i2 + "%";
            }
            TextView[] textViewArr = this.m;
            if (!strValueOf.contentEquals(textViewArr[i].getText())) {
                textViewArr[i].setText(strValueOf);
            }
        }
    }

    public final void d() {
        String strM;
        int[] iArr = this.b0;
        if (iArr[2] < 0) {
            strM = "—";
        } else {
            strM = b60.m(iArr[2], "%", new StringBuilder());
        }
        this.t.setText(strM);
        ActivityManager activityManager = (ActivityManager) this.a.getSystemService("activity");
        if (activityManager == null) {
            return;
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        long j = memoryInfo.totalMem;
        if (j <= 0) {
            return;
        }
        String string = this.b.getString(com.example.R.string.gs_ram_used, String.format(Locale.US, "%.1f", Float.valueOf((j - memoryInfo.availMem) / 1.0737418E9f)).replace('.', ','), Integer.valueOf(Math.round(memoryInfo.totalMem / 1.0737418E9f)));
        TextView textView = this.u;
        textView.setText(string);
        textView.setTextColor(this.N);
    }

    public final void e(View view, int i) {
        String string;
        int i2;
        int i3;
        int i4;
        int i5;
        ZyBox zyBox = (ZyBox) view.findViewById(com.example.R.id.pf_app_btn);
        ImageView imageView = (ImageView) view.findViewById(com.example.R.id.pf_app_btn_icon);
        TextView textView = (TextView) view.findViewById(com.example.R.id.pf_app_btn_text);
        Context context = this.b;
        if (i == 1) {
            string = context.getString(com.example.R.string.gs_btn_processing);
            i2 = this.J;
            i3 = this.L;
            i4 = this.O;
            i5 = com.example.R.drawable.ic_hourglass_top;
        } else if (i == 2) {
            string = context.getString(com.example.R.string.gs_btn_stopped);
            i2 = this.Y;
            i3 = this.Z;
            i4 = this.P;
            i5 = com.example.R.drawable.ic_check;
        } else {
            string = context.getString(com.example.R.string.gs_btn_stop);
            i2 = this.V;
            i3 = this.W;
            i4 = this.X;
            i5 = com.example.R.drawable.ic_block;
        }
        zyBox.setBg(i2);
        zyBox.setBorderColor(i3);
        imageView.setImageResource(i5);
        imageView.setColorFilter(i4);
        textView.setText(string);
        textView.setTextColor(i4);
    }

    public final void f(boolean z) {
        if (!z) {
            this.j0 = Collections.EMPTY_LIST;
            this.A.removeAllViews();
        }
        this.z.setVisibility(0);
        int i = z ? com.example.R.drawable.ic_task_alt : com.example.R.drawable.ic_info;
        ImageView imageView = this.q;
        imageView.setImageResource(i);
        imageView.setColorFilter(z ? this.P : this.N);
        this.w.setText(this.b.getString(z ? com.example.R.string.gs_no_heavy_apps : com.example.R.string.gs_enable_access));
    }

    public final void g() {
        if (this.e0) {
            this.e0 = false;
            mm0 mm0Var = this.i;
            if (mm0Var.h) {
                mm0Var.h = false;
                ((fg0) mm0Var.i).i();
            }
            om0 om0Var = this.m0;
            Handler handler = this.e;
            handler.removeCallbacks(om0Var);
            handler.removeCallbacks(this.n0);
        }
    }

    public final void h() {
        int i = 0;
        while (i < 4) {
            boolean z = i == this.d0;
            ZyBox[] zyBoxArr = this.k;
            zyBoxArr[i].setBg(z ? this.G : this.I);
            zyBoxArr[i].setBorderColor(z ? this.H : this.K);
            this.l[i].setTextColor(z ? this.F : this.M);
            i++;
        }
    }
}
