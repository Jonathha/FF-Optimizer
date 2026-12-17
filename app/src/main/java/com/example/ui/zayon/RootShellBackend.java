package com.example.ui.zayon;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/*
 * Copiado de APP-Guarly app/src/main/java/defpackage/RootShellBackend.java
 * (pacote defpackage -> com.example.ui.zayon; sem outras alterações).
 *
 * Backend de execução privilegiada via "su": mantém uma sessão root
 * persistente (ProcessBuilder("su") + threads de leitura ik0 caso 20) e
 * executa cada comando com marcador aleatório "__ZY<hex>:" para separar
 * stdout/stderr e capturar o exit code. Implementa a interface
 * ShellBackend já existente no FF. g() detecta root pela presença do
 * binário "su" nos caminhos usuais. É a perna Root do roteador
 * PrivilegeManager (Root > Shizuku > ADB) — o roteador em si está
 * bloqueado pela lib ADB (ver relatório da frente Shizuku); este backend
 * já pode ser usado diretamente via ShellBackend.
 */
public final class RootShellBackend implements ShellBackend {
    public static final String g = new String("");
    public final Object a = new Object();
    public Process b;
    public OutputStream c;
    public LinkedBlockingQueue d;
    public LinkedBlockingQueue e;
    public String f;

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException sneakyThrow(Throwable t) throws T {
        throw (T) t;
    }

    public static String e(LinkedBlockingQueue linkedBlockingQueue, String str, StringBuilder sb, long j) throws InterruptedException {
        String str2;
        int iIndexOf;
        do {
            long jCurrentTimeMillis = j - System.currentTimeMillis();
            str2 = jCurrentTimeMillis > 0 ? (String) linkedBlockingQueue.poll(jCurrentTimeMillis, TimeUnit.MILLISECONDS) : null;
            if (str2 == null || str2 == g) {
                return null;
            }
            iIndexOf = str2.indexOf(str);
            String strSubstring = iIndexOf < 0 ? str2 : str2.substring(0, iIndexOf);
            if (iIndexOf < 0 || !strSubstring.isEmpty()) {
                if (sb.length() > 0) {
                    sb.append('\n');
                }
                sb.append(strSubstring);
            }
        } while (iIndexOf < 0);
        return str2.substring(str.length() + iIndexOf);
    }

    public static boolean g() {
        String[] strArr = {"/system/bin/", "/system/xbin/", "/sbin/", "/su/bin/", "/magisk/.core/bin/", "/debug_ramdisk/", "/system/sbin/", "/vendor/bin/"};
        for (int i = 0; i < 8; i++) {
            if (new File(pj.x(strArr[i], "su")).exists()) {
                return true;
            }
        }
        return false;
    }

    public static Process h(String str) throws IOException {
        Process processStart = new ProcessBuilder("su").start();
        OutputStream outputStream = processStart.getOutputStream();
        outputStream.write(str.concat("\n").getBytes(StandardCharsets.UTF_8));
        outputStream.flush();
        outputStream.close();
        return processStart;
    }

    @Override // com.example.ui.zayon.ShellBackend
    public final int a() {
        return 4;
    }

    @Override // com.example.ui.zayon.ShellBackend
    public final iu b(String str) {
        int i;
        synchronized (this.a) {
            try {
                if (this.b == null) {
                    f();
                }
                String str2 = this.f;
                this.c.write(("(\n" + str + "\n) </dev/null; __z=$?; echo " + str2 + "$__z; echo " + str2 + " >&2\n").getBytes(StandardCharsets.UTF_8));
                this.c.flush();
                long jCurrentTimeMillis = System.currentTimeMillis() + 30000;
                StringBuilder sb = new StringBuilder();
                String strE = e(this.d, str2, sb, jCurrentTimeMillis);
                StringBuilder sb2 = new StringBuilder();
                if (strE != null && e(this.e, str2, sb2, jCurrentTimeMillis) != null) {
                    try {
                        i = Integer.parseInt(strE.trim());
                    } catch (NumberFormatException unused) {
                        i = 1;
                    }
                    return new iu(i, sb.toString());
                }
                Process process = this.b;
                this.b = null;
                this.c = null;
                if (process != null) {
                    process.destroy();
                }
                return new iu(-1, sb.toString());
            } catch (Exception e) {
                Process process2 = this.b;
                this.b = null;
                this.c = null;
                if (process2 != null) {
                    process2.destroy();
                }
                e.getMessage();
                return new iu(-1, "");
            }
        }
    }

    @Override // com.example.ui.zayon.ShellBackend
    public final byte[] c(String str) {
        try {
            return ws2.h(h(str));
        } catch (IOException | InterruptedException e) {
            // ws2.h() declara InterruptedException (a origem, descompilada, so
            // capturava IOException — em smali nao ha excecao verificada).
            throw sneakyThrow(e);
        }
    }

    @Override // com.example.ui.zayon.ShellBackend
    public final ShellProcessHandle d(String str, ShellLineCallback bc1Var, Runnable runnable) {
        try {
            return ws2.i(h(str), bc1Var, runnable);
        } catch (IOException e) {
            throw sneakyThrow(e);
        }
    }

    public final void f() throws IOException {
        Process processStart = new ProcessBuilder("su").start();
        this.b = processStart;
        this.c = processStart.getOutputStream();
        this.d = new LinkedBlockingQueue();
        this.e = new LinkedBlockingQueue();
        this.f = "__ZY" + Long.toHexString(new SecureRandom().nextLong()) + ":";
        int i = 20;
        Thread thread = new Thread(new ik0(processStart.getInputStream(), i, this.d), "zayon-su-read");
        thread.setDaemon(true);
        thread.start();
        Thread thread2 = new Thread(new ik0(processStart.getErrorStream(), i, this.e), "zayon-su-read");
        thread2.setDaemon(true);
        thread2.start();
    }
}
