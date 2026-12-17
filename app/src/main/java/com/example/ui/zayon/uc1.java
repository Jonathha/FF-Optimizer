package com.example.ui.zayon;

import android.content.Context;
import android.os.SystemClock;
import com.zayon.optimize.core.ZyCore;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/uc1.smali */
public abstract class uc1 {
    public static RamCleanResult c(Context context) {
        long[] jArrF = f();
        String strOvCmd = ZyCore.ovCmd(11, 0, 0, 0, null, null);
        if (strOvCmd.isEmpty()) {
            return new RamCleanResult(h(jArrF), h(jArrF), 0L, false);
        }
        iu iuVarL = PrivilegeManager.e(context).l(strOvCmd);
        SystemClock.sleep(600L);
        long[] jArrF2 = f();
        return new RamCleanResult(h(jArrF), h(jArrF2), Math.max(0L, (jArrF2[1] - jArrF[1]) * 1024), iuVarL.a());
    }

    public static long[] f() {
        long j2 = 0;
        long j3 = 0;
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/meminfo"))) {
            String line;
            while ((line = bufferedReader.readLine()) != null && (j3 == 0 || j2 == 0)) {
                if (line.startsWith("MemTotal:")) {
                    String[] strArrSplit = line.trim().split("\\s+");
                    j3 = strArrSplit.length >= 2 ? Long.parseLong(strArrSplit[1]) : 0L;
                } else if (line.startsWith("MemAvailable:")) {
                    String[] strArrSplit2 = line.trim().split("\\s+");
                    j2 = strArrSplit2.length >= 2 ? Long.parseLong(strArrSplit2[1]) : 0L;
                }
            }
        } catch (IOException | RuntimeException unused) {
        }
        return new long[]{j3, j2};
    }

    public static int h(long[] jArr) {
        long j2 = jArr[0];
        if (j2 <= 0) {
            return 0;
        }
        return Math.round(((j2 - jArr[1]) * 100.0f) / j2);
    }
}
