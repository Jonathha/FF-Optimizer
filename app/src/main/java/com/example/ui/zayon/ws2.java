package com.example.ui.zayon;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.util.Log;
import io.github.muntashirakon.adb.AdbInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
import java.util.logging.Logger;

/*
 * Copiado de APP-Guarly app/src/main/java/defpackage/ws2.java
 * (reconstruído de CODIGO_DESCOMPILADO/java/defpackage/ws2.java e
 * ORIGINAIS/Zayon_v1.0.6(14)_src/smali/ws2.smali; pacote defpackage ->
 * com.example.ui.zayon).
 *
 * PARCIAL, de propósito — mesmo critério do arquivo de origem, que já era
 * parcial (classe utilitária fundida pelo R8: Guava/AdMob/Coroutines/
 * ExoPlayer/Zayon). Reconstruídos aqui os helpers usados pelo projeto:
 *   - A(Object) -> toString leniente (Guava Strings; usado por y() e fc1)
 *   - e(String, String, Object...) -> log TRuntime (usado por i1, fh3)
 *   - f(Context, HashSet) -> diagnóstico de toque/overlay (PrivilegeManager
 *     + td1 + qv + pv; usado por c5 caso 2)
 *   - g(Process) -> executa e devolve iu (exit code + stdout; stderr
 *     drenado pela thread ik0 caso 21)
 *   - h(Process) -> executa e devolve os bytes brutos de stdout
 *   - i(Process, ShellLineCallback, Runnable) -> execução em streaming
 *     (linhas via a5 ramo default; fim via ik0 caso 22; handle vx2)
 *   - l(InputStream) -> lê todo o texto UTF-8
 *   - m(InputStream) -> lê todos os bytes (piso AdbProtocol.MAX_PAYLOAD_V3)
 *   - n(AdbInputStream) -> lê uma linha do stream ADB (usado por
 *     AdbConnectionKeeper.g() e u6 caso 28)
 *   - y(String, Object...) -> formatação leniente (usado por fc1)
 * Nome preservado.
 */
public abstract class ws2 {
    public static String A(Object obj) {
        if (obj == null) {
            return "null";
        }
        try {
            return obj.toString();
        } catch (Exception e2) {
            String name = obj.getClass().getName();
            String hexString = Integer.toHexString(System.identityHashCode(obj));
            String strO = b60.o(new StringBuilder(name.length() + 1 + String.valueOf(hexString).length()), name, "@", hexString);
            Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(strO), (Throwable) e2);
            String name2 = e2.getClass().getName();
            StringBuilder sb = new StringBuilder(strO.length() + 8 + name2.length() + 1);
            b60.w(sb, "<", strO, " threw ", name2);
            sb.append(">");
            return sb.toString();
        }
    }

    public static void e(String str, String str2, Object... objArr) {
        String tag = "TRuntime.".concat(str);
        if (Log.isLoggable(tag, Log.DEBUG)) {
            Log.d(tag, objArr == null ? str2 : String.format(str2, objArr));
        }
    }

    public static pv f(Context context, HashSet hashSet) {
        int i;
        int i2;
        int i3;
        int iLastIndexOf;
        pv pvVar = new pv();
        boolean z = td1.i(context, "ghost") && !td1.p(context, "ghost");
        pvVar.i = z;
        pvVar.h = z && context.getSharedPreferences("zayon_touch_test", 0).getBoolean("ghost_chg", false);
        PrivilegeManager v1VarE = PrivilegeManager.e(context);
        if (v1VarE.n() != null) {
            pvVar.a = true;
            String str = v1VarE.l("echo @lp; settings get secure long_press_timeout; echo @mp; settings get secure multi_press_timeout; echo @st; settings get system show_touches; echo @pl; settings get system pointer_location; echo @vt; settings get system auto_adjust_touch").a;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Boolean boolValueOf = null;
            String strSubstring = null;
            for (String str2 : str.split("\n")) {
                String strTrim = str2.trim();
                if (strTrim.startsWith("@")) {
                    strSubstring = strTrim.substring(1);
                } else if (strSubstring != null && !linkedHashMap.containsKey(strSubstring)) {
                    linkedHashMap.put(strSubstring, strTrim);
                }
            }
            String str3 = (String) linkedHashMap.get("lp");
            int i4 = -1;
            if (str3 == null) {
                i = -1;
            } else {
                try {
                    i = Integer.parseInt(str3.trim());
                } catch (NumberFormatException unused) {
                    i = -1;
                }
            }
            pvVar.c = i;
            String str4 = (String) linkedHashMap.get("mp");
            if (str4 != null) {
                try {
                    i4 = Integer.parseInt(str4.trim());
                } catch (NumberFormatException unused2) {
                }
            }
            pvVar.d = i4;
            String str5 = (String) linkedHashMap.get("st");
            if (str5 == null) {
                i2 = 0;
            } else {
                try {
                    i2 = Integer.parseInt(str5.trim());
                } catch (NumberFormatException unused3) {
                    i2 = 0;
                }
            }
            pvVar.e = i2 == 1;
            String str6 = (String) linkedHashMap.get("pl");
            if (str6 == null) {
                i3 = 0;
            } else {
                try {
                    i3 = Integer.parseInt(str6.trim());
                } catch (NumberFormatException unused4) {
                    i3 = 0;
                }
            }
            pvVar.f = i3 == 1;
            String str7 = (String) linkedHashMap.get("vt");
            if (str7 != null && !str7.isEmpty() && !"null".equals(str7)) {
                boolValueOf = Boolean.valueOf("1".equals(str7));
            }
            pvVar.g = boolValueOf;
            iu iuVarL = v1VarE.l("dumpsys window windows | grep -E 'Window #|ty=|mHasSurface|isOnScreen|isVisible| package='");
            if (iuVarL.a()) {
                String str8 = iuVarL.a;
                LinkedHashMap<String, Boolean> linkedHashMap2 = new LinkedHashMap<>();
                for (String str9 : str8.split("\n\\s*Window #")) {
                    if (str9.contains("ty=APPLICATION_OVERLAY") && !str9.contains("NOT_TOUCHABLE") && str9.contains("mHasSurface=true") && !str9.contains("isOnScreen=false") && !str9.contains("isVisible=false") && (iLastIndexOf = str9.lastIndexOf(" package=")) >= 0) {
                        int i5 = iLastIndexOf + 9;
                        int i6 = i5;
                        while (i6 < str9.length() && !Character.isWhitespace(str9.charAt(i6))) {
                            i6++;
                        }
                        String strSubstring2 = str9.substring(i5, i6);
                        if (strSubstring2.length() <= 255 && strSubstring2.matches("[A-Za-z][A-Za-z0-9_]*(\\.[A-Za-z0-9_]+)+") && !strSubstring2.equals(context.getPackageName()) && !strSubstring2.equals("com.android.systemui") && !hashSet.contains(strSubstring2)) {
                            linkedHashMap2.put(strSubstring2, Boolean.TRUE);
                        }
                    }
                }
                PackageManager packageManager = context.getPackageManager();
                for (String str10 : linkedHashMap2.keySet()) {
                    try {
                        pvVar.b.add(new qv(str10, packageManager.getApplicationLabel(packageManager.getApplicationInfo(str10, 0)).toString()));
                    } catch (PackageManager.NameNotFoundException unused5) {
                    }
                }
            }
        }
        return pvVar;
    }

    public static iu g(Process process) throws InterruptedException, IOException {
        try {
            process.getOutputStream().close();
        } catch (IOException unused) {
        }
        Thread thread = new Thread(new ik0(new StringBuilder(), 21, process));
        thread.start();
        String strL = l(process.getInputStream());
        int iWaitFor = process.waitFor();
        thread.join();
        return new iu(iWaitFor, strL);
    }

    public static byte[] h(Process process) throws IOException, InterruptedException {
        Thread thread = new Thread(new ew0(2, process.getErrorStream()), "zayon-shell-err");
        thread.setDaemon(true);
        thread.start();
        InputStream inputStream = process.getInputStream();
        try {
            byte[] bArrM = m(inputStream);
            process.waitFor();
            inputStream.close();
            return bArrM;
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static vx2 i(Process process, ShellLineCallback bc1Var, Runnable runnable) {
        Thread thread = new Thread(new ew0(2, process.getErrorStream()), "zayon-shell-err");
        thread.setDaemon(true);
        thread.start();
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        Thread thread2 = new Thread(new a5(20, process.getInputStream(), bc1Var, new ik0(atomicBoolean, 22, runnable)), "zayon-shell-stream");
        thread2.setDaemon(true);
        thread2.start();
        return new vx2(atomicBoolean, 12, process);
    }

    public static String l(InputStream inputStream) throws IOException {
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line == null) {
                    bufferedReader.close();
                    return sb.toString();
                }
                if (sb.length() > 0) {
                    sb.append('\n');
                }
                sb.append(line);
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    public static byte[] m(InputStream inputStream) throws IOException {
        DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
        byte[] bArrCopyOf = new byte[Math.max(1048576, (displayMetrics.widthPixels * displayMetrics.heightPixels * 4) + 16)];
        int i = 0;
        while (true) {
            int i2 = inputStream.read(bArrCopyOf, i, bArrCopyOf.length - i);
            if (i2 <= 0) {
                break;
            }
            i += i2;
            if (i >= bArrCopyOf.length) {
                int i3 = inputStream.read();
                if (i3 < 0) {
                    break;
                }
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, (bArrCopyOf.length / 4) + bArrCopyOf.length);
                bArrCopyOf[i] = (byte) i3;
                i++;
            }
        }
        return i == bArrCopyOf.length ? bArrCopyOf : Arrays.copyOf(bArrCopyOf, i);
    }

    public static String n(AdbInputStream adbInputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (adbInputStream != null) {
            try {
                while (true) {
                    int i = adbInputStream.read();
                    if (i < 0 || i == 10) {
                        break;
                    }
                    byteArrayOutputStream.write(i);
                }
            } catch (Exception unused) {
            }
        }
        return new String(byteArrayOutputStream.toByteArray(), StandardCharsets.UTF_8);
    }

    public static String y(String str, Object... objArr) {
        int length;
        int iIndexOf;
        StringBuilder sb = new StringBuilder(str.length() + (objArr.length * 16));
        int i = 0;
        int i2 = 0;
        while (true) {
            length = objArr.length;
            if (i >= length || (iIndexOf = str.indexOf("%s", i2)) == -1) {
                break;
            }
            sb.append((CharSequence) str, i2, iIndexOf);
            sb.append(A(objArr[i]));
            i2 = iIndexOf + 2;
            i++;
        }
        sb.append((CharSequence) str, i2, str.length());
        if (i < length) {
            String str2 = " [";
            while (i < objArr.length) {
                sb.append(str2);
                sb.append(A(objArr[i]));
                i++;
                str2 = ", ";
            }
            sb.append(']');
        }
        return sb.toString();
    }
}
