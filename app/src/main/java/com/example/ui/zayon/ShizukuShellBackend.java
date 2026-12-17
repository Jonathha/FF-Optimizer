package com.example.ui.zayon;

import java.io.IOException;
import java.lang.reflect.Method;
import rikka.shizuku.Shizuku;

public final class ShizukuShellBackend implements ShellBackend {
    public static Process e(String str) throws Exception {
        Method declaredMethod = Shizuku.class.getDeclaredMethod("newProcess", String[].class, String[].class, String.class);
        declaredMethod.setAccessible(true);
        return (Process) declaredMethod.invoke(null, new String[]{"sh", "-c", str}, null, null);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException sneakyThrow(Throwable t) throws T {
        throw (T) t;
    }

    @Override // defpackage.ShellBackend
    public final int a() {
        return 3;
    }

    @Override // defpackage.ShellBackend
    public final iu b(String str) {
        try {
            Process processE = e(str);
            return processE == null ? new iu(-1, "") : ws2.g(processE);
        } catch (Exception e) {
            e.getMessage();
            return new iu(-1, "");
        }
    }

    @Override // defpackage.ShellBackend
    public final byte[] c(String str) {
        try {
            Process processE = e(str);
            if (processE != null) {
                try {
                    processE.getOutputStream().close();
                } catch (IOException unused) {
                }
                return ws2.h(processE);
            }
            b.m("newProcess null");
            return null;
        } catch (Throwable th) {
            throw sneakyThrow(th);
        }
    }

    @Override // defpackage.ShellBackend
    public final ShellProcessHandle d(String str, ShellLineCallback bc1Var, Runnable runnable) {
        try {
            Process processE = e(str);
            if (processE != null) {
                try {
                    processE.getOutputStream().close();
                } catch (IOException unused) {
                }
                return ws2.i(processE, bc1Var, runnable);
            }
            b.m("newProcess null");
            return null;
        } catch (Throwable th) {
            throw sneakyThrow(th);
        }
    }
}
