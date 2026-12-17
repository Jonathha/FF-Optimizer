package com.example.ui.zayon;

import android.content.Context;
import android.os.SystemClock;
import com.zayon.optimize.core.ZyCore;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/mx.smali */
public final class mx {
    public static final Pattern i = Pattern.compile("([0-9a-fA-F]{8})");
    public final PrivilegeManager a;
    public final String b;
    public String c;
    public long d;
    public int e;
    public long f;
    public long g = -1;
    public long h;

    public mx(Context context, String str) {
        this.a = PrivilegeManager.e(context);
        this.b = str;
    }

    public static long c(int i2, int i3, String str) {
        long j = -1;
        int i4 = i2;
        int i5 = 0;
        while (true) {
            if (i4 >= i3 || str.charAt(i4) > ' ') {
                if (i4 >= i3) {
                    if (i5 < 3 || j <= 0 || j == Long.MAX_VALUE) {
                        return -1L;
                    }
                    return j;
                }
                boolean z = false;
                long jCharAt = 0;
                int i6 = i4;
                while (i6 < i3 && str.charAt(i6) >= '0' && str.charAt(i6) <= '9') {
                    if (jCharAt > 922337203685477579L) {
                        z = true;
                    } else {
                        jCharAt = (jCharAt * 10) + ((long) (str.charAt(i6) - '0'));
                    }
                    i6++;
                }
                if (i6 == i4) {
                    return -1L;
                }
                if (i6 < i3 && str.charAt(i6) > ' ') {
                    return -1L;
                }
                i5++;
                if (i5 == 2) {
                    j = z ? Long.MAX_VALUE : jCharAt;
                }
                i4 = i6;
            } else {
                i4++;
            }
        }
    }

    public final void a() {
        this.d = SystemClock.elapsedRealtime() + 10000;
        String str = null;
        iu iuVarF = f(3, null);
        if (iuVarF == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : iuVarF.a.split("\n")) {
            String strTrim = str2.trim();
            if (strTrim.startsWith("RequestedLayerState{")) {
                int iIndexOf = strTrim.indexOf(" parentId=", 20);
                if (iIndexOf < 0) {
                    iIndexOf = strTrim.lastIndexOf(125);
                }
                strTrim = iIndexOf > 20 ? strTrim.substring(20, iIndexOf) : null;
            }
            if (strTrim != null && !strTrim.isEmpty() && strTrim.contains(this.b) && !strTrim.startsWith("Background")) {
                arrayList.add(strTrim);
            }
        }
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            String str3 = (String) obj;
            long[] jArrD = d(str3);
            int length = jArrD == null ? 0 : jArrD.length;
            if (length > i2) {
                str = str3;
                i2 = length;
            }
        }
        this.c = str;
    }

    public final int b(long[] jArr, int i2) {
        if (jArr != null && i2 >= 2) {
            long j = jArr[i2 - 1];
            int i3 = 0;
            if (j == this.f) {
                return 0;
            }
            this.f = j;
            long j2 = j - 1000000000;
            while (true) {
                if (i3 >= i2) {
                    i3 = -1;
                    break;
                }
                if (jArr[i3] >= j2) {
                    break;
                }
                i3++;
            }
            int i4 = i2 - i3;
            if (i3 >= 0 && i4 >= 2) {
                long j3 = j - jArr[i3];
                if (j3 <= 0) {
                    return -1;
                }
                return Math.round(((i4 - 1) * 1.0E9f) / j3);
            }
        }
        return -1;
    }

    public final long[] d(String str) {
        iu iuVarF = f(4, str);
        if (iuVarF == null) {
            return null;
        }
        String str2 = iuVarF.a;
        long[] jArrCopyOf = new long[128];
        int iIndexOf = str2.indexOf(10) + 1;
        if (iIndexOf <= 0) {
            return null;
        }
        int i2 = 0;
        while (iIndexOf < str2.length()) {
            int iIndexOf2 = str2.indexOf(10, iIndexOf);
            if (iIndexOf2 < 0) {
                iIndexOf2 = str2.length();
            }
            long jC = c(iIndexOf, iIndexOf2, str2);
            if (jC > 0) {
                if (i2 == jArrCopyOf.length) {
                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i2 * 2);
                }
                jArrCopyOf[i2] = jC;
                i2++;
            }
            iIndexOf = iIndexOf2 + 1;
        }
        if (i2 == 0) {
            return null;
        }
        Arrays.sort(jArrCopyOf, 0, i2);
        return i2 == jArrCopyOf.length ? jArrCopyOf : Arrays.copyOf(jArrCopyOf, i2);
    }

    public final int e() {
        int iRound = -1;
        if (this.a.n() != null) {
            if (this.b != null) {
                if (this.c == null && SystemClock.elapsedRealtime() >= this.d) {
                    a();
                }
                String str = this.c;
                if (str != null) {
                    long[] jArrD = d(str);
                    int iB = jArrD == null ? -1 : b(jArrD, jArrD.length);
                    if (iB >= 0) {
                        this.e = 0;
                        return iB;
                    }
                    int i2 = this.e + 1;
                    this.e = i2;
                    if (i2 >= 3) {
                        this.c = null;
                        this.e = 0;
                    }
                }
            }
            iu iuVarF = f(5, null);
            if (iuVarF != null) {
                String str2 = iuVarF.a;
                if (!str2.contains("Error")) {
                    Matcher matcher = i.matcher(str2.substring(Math.max(0, str2.indexOf(40))));
                    if (matcher.find()) {
                        long j = Long.parseLong(matcher.group(1), 16);
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        long j2 = this.g;
                        if (j2 >= 0) {
                            long j3 = this.h;
                            if (jElapsedRealtime > j3 && j >= j2) {
                                iRound = Math.round(((j - j2) * 1000.0f) / (jElapsedRealtime - j3));
                            }
                        }
                        this.g = j;
                        this.h = jElapsedRealtime;
                    }
                }
            }
        }
        return iRound;
    }

    public final iu f(int i2, String str) {
        String strOvCmd = ZyCore.ovCmd(16, i2, 0, 0, str, null);
        if (strOvCmd.isEmpty()) {
            return null;
        }
        iu iuVarL = this.a.l(strOvCmd);
        if (iuVarL.a()) {
            return iuVarL;
        }
        return null;
    }
}
