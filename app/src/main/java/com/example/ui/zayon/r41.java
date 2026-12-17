package com.example.ui.zayon;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.zayon.optimize.core.ZyCore;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/r41.smali */
public final class r41 {
    public static final String H = d60.f("75271e37e6150235f11adb54cb1fd6bdb0d296dc99f5aaa577884fc54c8471");
    public static final long[] I = {1000, 3000, 10000};
    public final float[] A;
    public final float[] B;
    public OverlayControlConfig C;
    public float D;
    public float E;
    public volatile String F;
    public volatile String G;
    public final Context a;
    public final ExecutorService b;
    public final PrivilegeManager c;
    public final float d;
    public TouchSensitivityState e;
    public final ArrayList f;
    public volatile ShellProcessHandle g;
    public volatile int h;
    public int i;
    public long j;
    public volatile boolean k;
    public final Handler l;
    public final cg0 m;
    public boolean n;
    public boolean o;
    public boolean p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public float v;
    public float w;
    public float x;
    public float y;
    public final OverlayControlConfig[] z;

    public r41(Context context, ExecutorService executorService, TouchSensitivityState jl0Var, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        this.f = arrayList2;
        this.l = new Handler(Looper.getMainLooper());
        cg0 cg0Var = new cg0(5, this);
        this.m = cg0Var;
        this.r = 1;
        this.s = 1;
        this.t = 1;
        this.u = 1;
        this.x = 1.0f;
        this.y = 1.0f;
        this.z = new OverlayControlConfig[2];
        this.A = new float[2];
        this.B = new float[2];
        this.a = context;
        this.b = executorService;
        this.e = jl0Var;
        arrayList2.addAll(arrayList);
        this.d = context.getResources().getDisplayMetrics().density;
        PrivilegeManager v1VarE = PrivilegeManager.e(context);
        this.c = v1VarE;
        v1VarE.b(cg0Var);
    }

    public static String a(PrivilegeManager v1Var, String str) {
        iu iuVarL = v1Var.l("pm path " + str);
        String str2 = iuVarL.a;
        if (!iuVarL.a()) {
            return null;
        }
        for (String str3 : str2.split("\n")) {
            String strTrim = str3.trim();
            if (strTrim.startsWith("package:") && strTrim.endsWith("base.apk")) {
                return strTrim.substring(8);
            }
        }
        String strTrim2 = str2.trim();
        if (strTrim2.startsWith("package:")) {
            return strTrim2.substring(8).split("\n")[0].trim();
        }
        return null;
    }

    public final void b(int i, int i2, int i3, int i4, int i5) {
        int i6;
        int i7;
        boolean z = true;
        if (i != 1 && i != 3) {
            z = false;
        }
        int i9 = z ? i5 : i4;
        if (!z) {
            i4 = i5;
        }
        if (i9 > 0 && i4 > 0 && i2 > 0 && i3 > 0) {
            long j = i3;
            long j2 = ((long) i9) * j;
            long j3 = i2;
            long j4 = ((long) i4) * j3;
            if (j2 < j4) {
                i7 = (int) (j2 / j3);
                i6 = i9;
            } else {
                i6 = (int) (j4 / j);
                i7 = i4;
            }
            int i8 = i9 - i6;
            if (i8 > 2 || i4 - i7 > 2) {
                this.t = i9;
                this.u = i4;
                this.v = i8 / 2;
                this.w = (i4 - i7) / 2;
                this.x = i6 / i2;
                this.y = i7 / i3;
                return;
            }
        }
        this.t = i2;
        this.u = i3;
        this.w = 0.0f;
        this.v = 0.0f;
        this.y = 1.0f;
        this.x = 1.0f;
    }

    public final synchronized void c() {
        this.h++;
        ShellProcessHandle cc1Var = this.g;
        this.g = null;
        e(new String[]{"1 1 1 0 1 0"});
        if (cc1Var == null) {
            return;
        }
        try {
            Thread.sleep(100L);
        } catch (InterruptedException unused) {
        }
        if (cc1Var.alive()) {
            cc1Var.close();
        }
    }

    public final void d() {
        boolean z;
        String str;
        OverlayControlConfig fl0Var;
        if (this.p) {
            return;
        }
        boolean z2 = this.o;
        OverlayControlConfig[] fl0VarArr = this.z;
        ArrayList arrayList = this.f;
        if (z2) {
            if (!this.e.a) {
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        if (((OverlayMacroConfig) obj).e) {
                        }
                    } else {
                        int length = fl0VarArr.length;
                        int i2 = 0;
                        while (true) {
                            if (i2 >= length) {
                                z = false;
                            } else {
                                OverlayControlConfig fl0Var2 = fl0VarArr[i2];
                                if (fl0Var2 == null || !fl0Var2.b) {
                                    i2++;
                                }
                            }
                        }
                    }
                }
            }
            z = true;
        } else {
            z = false;
        }
        TouchSensitivityState jl0Var = this.e;
        boolean z3 = jl0Var.a && !this.n;
        int i3 = jl0Var.c;
        boolean z4 = z3 && i3 == 3 && this.C != null;
        if (z3) {
            Locale locale = Locale.US;
            Float fValueOf = Float.valueOf(((jl0Var.d[i3] - 1.0f) * 0.6f) + 1.05f);
            Float fValueOf2 = Float.valueOf(((this.e.e[i3] - 1.0f) * 0.6f) + 1.05f);
            if (i3 == 3) {
                i3 = 1;
            }
            str = String.format(locale, "%.4f %.4f %d %d 0 %d", fValueOf, fValueOf2, Integer.valueOf(i3), Integer.valueOf(this.e.b ? 1 : 0), Integer.valueOf(this.q));
        } else {
            str = "1 1 1 0 0 " + this.q;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(str);
        ArrayList arrayList3 = new ArrayList();
        boolean z5 = this.n;
        float f = this.d;
        if (!z5) {
            int size2 = arrayList.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList.get(i4);
                i4++;
                OverlayMacroConfig hl0Var = (OverlayMacroConfig) obj2;
                boolean z6 = hl0Var.e;
                int[][] iArr = hl0Var.h;
                if (z6) {
                    arrayList3.add(String.format(Locale.US, "%.1f %.1f %.1f %.1f %.1f %d %d %d", Float.valueOf((hl0Var.a * f * this.x) + this.v), Float.valueOf((hl0Var.b * f * this.y) + this.w), Float.valueOf((hl0Var.f / 2.0f) * f * this.x), Float.valueOf((hl0Var.c * f * this.x) + this.v), Float.valueOf((hl0Var.d * f * this.y) + this.w), Integer.valueOf(hl0Var.g), Integer.valueOf(iArr[hl0Var.g][0]), Integer.valueOf(iArr[hl0Var.g][1])));
                }
            }
        }
        arrayList2.add(this.t + " " + this.u + " " + arrayList3.size());
        arrayList2.addAll(arrayList3);
        ArrayList arrayList4 = new ArrayList();
        if (!this.n) {
            OverlayControlConfig fl0Var3 = fl0VarArr[0];
            int i5 = (fl0Var3 == null || (fl0Var = fl0VarArr[1]) == null || fl0Var.i >= fl0Var3.i) ? 0 : 1;
            int i6 = 0;
            while (i6 < 2) {
                int i7 = i6 == 0 ? i5 : 1 - i5;
                OverlayControlConfig fl0Var4 = fl0VarArr[i7];
                if (fl0Var4 != null && fl0Var4.b) {
                    arrayList4.add(String.format(Locale.US, "%.1f %.1f %.1f %d %d %d", Float.valueOf((this.A[i7] * f * this.x) + this.v), Float.valueOf((this.B[i7] * f * this.y) + this.w), Float.valueOf((fl0Var4.d / 2.0f) * f * this.x), Integer.valueOf(fl0Var4.c), Integer.valueOf(fl0Var4.a == 0 ? -1 : 1), Integer.valueOf(fl0Var4.f)));
                }
                i6++;
            }
        }
        arrayList2.add(String.valueOf(arrayList4.size()));
        arrayList2.addAll(arrayList4);
        if (z4) {
            arrayList2.add(String.format(Locale.US, "F %.1f %.1f %.1f", Float.valueOf((this.D * f * this.x) + this.v), Float.valueOf((this.E * f * this.y) + this.w), Float.valueOf((this.C.d / 2.0f) * f * this.x)));
        }
        String strFeaturePermit = ZyCore.featurePermit(0);
        if (!strFeaturePermit.isEmpty() && strFeaturePermit.indexOf(39) < 0) {
            arrayList2.add("P ".concat(strFeaturePermit));
        }
        this.b.execute(new g10(7, this, (String[]) arrayList2.toArray(new String[0]), z));
    }

    public final boolean e(String[] strArr) {
        StringBuilder sb = new StringBuilder("printf '%s\\n'");
        for (String str : strArr) {
            sb.append(" '");
            sb.append(str);
            sb.append('\'');
        }
        sb.append(" > ");
        sb.append(H);
        String string = sb.toString();
        if (string.equals(this.F)) {
            return true;
        }
        if (!this.c.l(string).a()) {
            string = null;
        }
        this.F = string;
        return this.F != null;
    }
}
