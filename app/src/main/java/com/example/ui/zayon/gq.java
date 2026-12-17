package com.example.ui.zayon;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.InputStreamReader;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/gq.smali */
public abstract class gq {
    public static final Pattern a = Pattern.compile("time[=<]([\\d.]+)");

    public static float[] a(Context context) {
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver == null) {
            return null;
        }
        int intExtra = intentRegisterReceiver.getIntExtra("temperature", Integer.MIN_VALUE);
        int intExtra2 = intentRegisterReceiver.getIntExtra("level", -1);
        int intExtra3 = intentRegisterReceiver.getIntExtra("scale", -1);
        float f = Float.NaN;
        float f2 = intExtra == Integer.MIN_VALUE ? Float.NaN : intExtra / 10.0f;
        if (intExtra2 >= 0 && intExtra3 > 0) {
            f = (intExtra2 * 100.0f) / intExtra3;
        }
        return new float[]{f2, f};
    }

    public static float[] b() {
        File[] fileArrListFiles = new File("/sys/devices/system/cpu").listFiles(new fq(0));
        if (fileArrListFiles == null) {
            return null;
        }
        long j = -1;
        long j2 = -1;
        for (File file : fileArrListFiles) {
            long jG = g(new File(file, "cpufreq/scaling_cur_freq"));
            if (jG > 0) {
                long jG2 = g(new File(file, "cpufreq/cpuinfo_max_freq"));
                if (jG2 <= 0) {
                    jG2 = g(new File(file, "cpufreq/scaling_max_freq"));
                }
                if (jG > j) {
                    j = jG;
                    j2 = jG2;
                }
            }
        }
        if (j <= 0) {
            return null;
        }
        return new float[]{j / 1000000.0f, j2 > 0 ? Math.min(1.0f, j / j2) : 1.0f};
    }

    public static boolean c(InetAddress inetAddress) {
        if (!(inetAddress instanceof Inet4Address) || inetAddress.isSiteLocalAddress() || inetAddress.isLoopbackAddress() || inetAddress.isLinkLocalAddress() || inetAddress.isAnyLocalAddress()) {
            return false;
        }
        byte[] address = inetAddress.getAddress();
        int i = address[0] & 255;
        int i2 = address[1] & 255;
        return i != 100 || i2 < 64 || i2 > 127;
    }

    public static float d(String str) {
        String str2 = str;
        Process processStart = null;
        try {
            try {
                processStart = new ProcessBuilder("/system/bin/ping", "-c", "1", "-W", "2", str2).redirectErrorStream(true).start();
                StringBuilder sb = new StringBuilder();
                try (BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processStart.getInputStream()))) {
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        sb.append(line);
                        sb.append('\n');
                    }
                }
                if (processStart.waitFor(3L, TimeUnit.SECONDS)) {
                    Matcher matcher = a.matcher(sb);
                    if (matcher.find()) {
                        return Float.parseFloat(matcher.group(1));
                    }
                }
            } catch (Exception unused) {
            }
            if (processStart != null) {
                processStart.destroy();
                processStart = null;
            }
            try (Socket socket = new Socket()) {
                long jNanoTime = System.nanoTime();
                socket.connect(new InetSocketAddress(str2, 53), 2000);
                return (System.nanoTime() - jNanoTime) / 1000000.0f;
            } catch (Exception unused2) {
                return -1.0f;
            }
        } finally {
            if (processStart != null) {
                processStart.destroy();
            }
        }
    }

    public static String e(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                return "8.8.8.8";
            }
            Network activeNetwork = connectivityManager.getActiveNetwork();
            LinkProperties linkProperties = activeNetwork == null ? null : connectivityManager.getLinkProperties(activeNetwork);
            if (linkProperties == null) {
                return "8.8.8.8";
            }
            if (Build.VERSION.SDK_INT >= 28 && linkProperties.isPrivateDnsActive() && linkProperties.getPrivateDnsServerName() != null) {
                for (InetAddress inetAddress : InetAddress.getAllByName(linkProperties.getPrivateDnsServerName())) {
                    if (c(inetAddress)) {
                        return inetAddress.getHostAddress();
                    }
                }
            }
            for (InetAddress inetAddress2 : linkProperties.getDnsServers()) {
                if (c(inetAddress2)) {
                    return inetAddress2.getHostAddress();
                }
            }
            return "8.8.8.8";
        } catch (Exception unused) {
            return "8.8.8.8";
        }
    }

    public static int f(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null) {
            return 0;
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        long j = memoryInfo.totalMem;
        if (j <= 0) {
            return 0;
        }
        return Math.round(((j - memoryInfo.availMem) * 100.0f) / j);
    }

    public static long g(File file) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            try {
                String line = bufferedReader.readLine();
                long j = line == null ? -1L : Long.parseLong(line.trim());
                bufferedReader.close();
                return j;
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception unused) {
            return -1L;
        }
    }

    public static int h() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            long totalBytes = statFs.getTotalBytes();
            long availableBytes = statFs.getAvailableBytes();
            if (totalBytes <= 0) {
                return 0;
            }
            return Math.round(((totalBytes - availableBytes) * 100.0f) / totalBytes);
        } catch (RuntimeException unused) {
            return 0;
        }
    }
}
