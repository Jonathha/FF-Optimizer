package com.example.ui.zayon;

import android.content.Context;
import com.zayon.optimize.core.ZyCore;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/ik.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/ik.smali
 *
 * PARTIAL, on purpose. R8-merged CPU sampler (ik(Context) + c()) with unrelated
 * xs1 APK-signature reader and fx4/sw4 ExoPlayer error tracker whose classes are absent.
 */
public final class ik {
    public long h;
    public long i;
    public Object j;

    public ik(Context context) {
        this.h = -1L;
        this.j = PrivilegeManager.e(context);
    }

    public float c() {
        PrivilegeManager privilegeManager = (PrivilegeManager) this.j;
        float fMax = Float.NaN;
        if (privilegeManager.n() == null) {
            this.h = -1L;
            return Float.NaN;
        }
        String strOvCmd = ZyCore.ovCmd(16, 2, 0, 0, null, null);
        if (!strOvCmd.isEmpty()) {
            iu iuVarL = privilegeManager.l(strOvCmd);
            if (iuVarL.a()) {
                String[] strArrSplit = iuVarL.a.trim().split("\\s+");
                if (strArrSplit.length >= 5 && "cpu".equals(strArrSplit[0])) {
                    long j = 0;
                    for (int i = 1; i < strArrSplit.length; i++) {
                        try {
                            j += Long.parseLong(strArrSplit[i]);
                        } catch (NumberFormatException unused) {
                        }
                    }
                    try {
                        long j2 = Long.parseLong(strArrSplit[4]) + (strArrSplit.length > 5 ? Long.parseLong(strArrSplit[5]) : 0L);
                        long j3 = this.h;
                        if (j3 >= 0) {
                            long j4 = this.i;
                            if (j > j4) {
                                fMax = Math.max(0.0f, Math.min(1.0f, 1.0f - ((j2 - j3) / (float) (j - j4))));
                            }
                        }
                        this.h = j2;
                        this.i = j;
                    } catch (NumberFormatException unused2) {
                    }
                }
            }
        }
        return fMax;
    }
}
