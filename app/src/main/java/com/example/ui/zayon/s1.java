package com.example.ui.zayon;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.telephony.CellSignalStrength;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/s1.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/s1.smali
 *
 * PARTIAL, on purpose. R8-merged Runnable dispatcher. Rebuilt cases needed by
 * existing app classes and the floating panel (OverlayPanelView):
 *   case 0  -> PrivilegeManager periodic ADB heal runnable
 *   case 10 -> FragmentManager layout refresh runnable
 *   case 14 -> NetworkPingMonitor 2s network telemetry & ping sampler (b())
 *   case 15 -> OverlayPanelView smooth expand/collapse animation loop (OverlayPanelView.R)
 * Unrelated cases remain omitted. Name preserved.
 */
public final /* synthetic */ class s1 implements Runnable {
    public final /* synthetic */ int h;
    public final Object i;

    public /* synthetic */ s1(int i, Object obj) {
        this.h = i;
        this.i = obj;
    }

    private final void b() {
        String str;
        String str2;
        String str3;
        int dbm;
        int i;
        NetworkPingMonitor pingMonitor = (NetworkPingMonitor) this.i;
        if (!pingMonitor.running) {
            return;
        }
        NetworkPingSnapshot bi0Var = new NetworkPingSnapshot();
        Context context = pingMonitor.appContext;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            Network activeNetwork = connectivityManager == null ? null : connectivityManager.getActiveNetwork();
            NetworkCapabilities networkCapabilities = activeNetwork == null ? null : connectivityManager.getNetworkCapabilities(activeNetwork);
            if (networkCapabilities == null) {
                bi0Var.g = 0;
            } else if (networkCapabilities.hasTransport(1)) {
                bi0Var.g = 1;
                WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
                WifiInfo connectionInfo = wifiManager == null ? null : wifiManager.getConnectionInfo();
                if (connectionInfo != null) {
                    int rssi = connectionInfo.getRssi();
                    int frequency = connectionInfo.getFrequency();
                    int linkSpeed = connectionInfo.getLinkSpeed();
                    if (frequency >= 5925) {
                        str3 = "6 GHz";
                    } else if (frequency >= 4900) {
                        str3 = "5 GHz";
                    } else {
                        str3 = frequency >= 2400 ? "2.4 GHz" : "\u2014";
                    }
                    bi0Var.k = str3;
                    bi0Var.i = str3 + " \u00b7 " + NetworkPingMonitor.formatSignalDbm(rssi);
                    bi0Var.j = linkSpeed > 0 ? linkSpeed + " Mbps" : "\u2014";
                    bi0Var.l = WifiManager.calculateSignalLevel(rssi, 5);
                }
            } else if (networkCapabilities.hasTransport(0)) {
                bi0Var.g = 2;
                int linkDownstreamBandwidthKbps = networkCapabilities.getLinkDownstreamBandwidthKbps();
                if (linkDownstreamBandwidthKbps > 0) {
                    str2 = Math.round(((float) linkDownstreamBandwidthKbps) / 1000.0f) + " Mbps";
                } else {
                    str2 = "\u2014";
                }
                bi0Var.j = str2;
                bi0Var.k = "\u2014";
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 28) {
                    TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                    SignalStrength signalStrength = telephonyManager == null ? null : telephonyManager.getSignalStrength();
                    if (signalStrength != null) {
                        bi0Var.l = signalStrength.getLevel();
                        if (i2 >= 29) {
                            List<CellSignalStrength> cellSignalStrengths = signalStrength.getCellSignalStrengths();
                            if (!cellSignalStrengths.isEmpty() && (dbm = cellSignalStrengths.get(0).getDbm()) < 0 && dbm > -200) {
                                bi0Var.i = NetworkPingMonitor.formatSignalDbm(dbm);
                            }
                        }
                    }
                }
            }
        } catch (RuntimeException unused) {
        }
        String str4 = "Wi-Fi";
        if (pingMonitor.privilegeManager.n() == null) {
            bi0Var.a = true;
            bi0Var.h = bi0Var.g == 2 ? "Seluler" : "Wi-Fi";
            bi0Var.k = "\u2014";
            bi0Var.j = "\u2014";
            bi0Var.i = "\u2014";
            bi0Var.l = 0;
            ShellProcessHandle cc1Var = pingMonitor.pingProcess;
            pingMonitor.pingProcess = null;
            if (cc1Var != null) {
                try {
                    cc1Var.close();
                } catch (Throwable unused2) {
                }
            }
        } else {
            if (!pingMonitor.networkInfoResolved) {
                pingMonitor.networkInfoResolved = true;
                PrivilegeManager v1Var = pingMonitor.privilegeManager;
                iu iuVarL = v1Var.l("cmd wifi status 2>/dev/null | grep -m1 -i 'connected to'");
                String str5 = iuVarL.a;
                if (iuVarL.a()) {
                    int iIndexOf = str5.indexOf(34);
                    int iLastIndexOf = str5.lastIndexOf(34);
                    if (iIndexOf >= 0) {
                        int i3 = iIndexOf + 1;
                        if (iLastIndexOf > i3) {
                            pingMonitor.wifiSsid = str5.substring(i3, iLastIndexOf);
                        }
                    }
                }
                iu iuVarL2 = v1Var.l("dumpsys telephony.registry 2>/dev/null | grep -m1 'mDataNetworkType'");
                if (iuVarL2.a()) {
                    Matcher matcher = Pattern.compile("mDataNetworkType=(\\d+)").matcher(iuVarL2.a);
                    if (matcher.find()) {
                        switch (Integer.parseInt(matcher.group(1))) {
                            case 1:
                            case 2:
                            case 4:
                            case 7:
                            case 11:
                            case 16:
                                str = "2G";
                                break;
                            case 3:
                            case 5:
                            case 6:
                            case 8:
                            case 9:
                            case 10:
                            case 12:
                            case 14:
                            case 15:
                            case 17:
                                str = "3G";
                                break;
                            case 13:
                            case 19:
                                str = "4G";
                                break;
                            case 18:
                            default:
                                str = null;
                                break;
                            case 20:
                                str = "5G";
                                break;
                        }
                        pingMonitor.mobileGeneration = str;
                    }
                }
            }
            int i4 = bi0Var.g;
            if (i4 == 1) {
                if (pingMonitor.wifiSsid != null) {
                    str4 = "Wi-Fi \u00b7 " + pingMonitor.wifiSsid;
                }
                bi0Var.h = str4;
            } else if (i4 == 2) {
                String str6 = pingMonitor.mobileGeneration;
                bi0Var.h = str6 != null ? str6 : "Seluler";
            }
            if ((pingMonitor.tickCount % 5 == 0 || pingMonitor.remoteIp == null) && (i = pingMonitor.gameUid) >= 0) {
                iu iuVarL3 = pingMonitor.privilegeManager.l("cat /proc/net/udp /proc/net/udp6 2>/dev/null; echo @T; cat /proc/net/tcp /proc/net/tcp6 2>/dev/null");
                String str7 = iuVarL3.a;
                if (iuVarL3.a() || !str7.isEmpty()) {
                    String[] strArrSplit = str7.split("\n");
                    String str8 = null;
                    String str9 = null;
                    boolean z = false;
                    for (String str10 : strArrSplit) {
                        if (str10.startsWith("@T")) {
                            z = true;
                        } else {
                            String[] strArrSplit2 = str10.trim().split("\\s+");
                            if (strArrSplit2.length >= 8 && strArrSplit2[0].endsWith(":")) {
                                try {
                                    if (Integer.parseInt(strArrSplit2[7]) == i && (!z || "01".equals(strArrSplit2[3]))) {
                                        String str11 = strArrSplit2[2];
                                        int iIndexOf2 = str11.indexOf(58);
                                        String strI = null;
                                        if (iIndexOf2 >= 0) {
                                            String strSubstring = str11.substring(0, iIndexOf2);
                                            if (strSubstring.length() == 8 || (strSubstring.length() == 32 && strSubstring.startsWith("0000000000000000") && strSubstring.substring(16, 24).equalsIgnoreCase("FFFF0000"))) {
                                                if (strSubstring.length() == 32) {
                                                    strSubstring = strSubstring.substring(24);
                                                }
                                                try {
                                                    long j = Long.parseLong(strSubstring, 16);
                                                    int i5 = (int) (j & 255L);
                                                    int i6 = (int) ((j >> 8) & 255L);
                                                    int i7 = (int) ((j >> 16) & 255L);
                                                    int i8 = (int) ((j >> 24) & 255L);
                                                    if (i5 != 0 && i5 != 10 && i5 != 127 && ((i5 != 192 || i6 != 168) && ((i5 != 172 || i6 < 16 || i6 > 31) && ((i5 != 100 || i6 < 64 || i6 > 127) && ((i5 != 169 || i6 != 254) && i5 < 224))))) {
                                                        StringBuilder sb = new StringBuilder();
                                                        sb.append(i5);
                                                        sb.append(".");
                                                        sb.append(i6);
                                                        sb.append(".");
                                                        sb.append(i7);
                                                        strI = pj.i(i8, ".", sb);
                                                    }
                                                } catch (NumberFormatException unused3) {
                                                }
                                            }
                                        }
                                        if (strI != null) {
                                            if (!z && str8 == null) {
                                                str8 = strI;
                                            }
                                            if (z && str9 == null) {
                                                str9 = strI;
                                            }
                                        }
                                    }
                                } catch (NumberFormatException unused4) {
                                }
                            }
                        }
                    }
                    if (str8 == null) {
                        str8 = str9;
                    }
                    if (str8 != null) {
                        if (!str8.equals(pingMonitor.remoteIp)) {
                            pingMonitor.remoteIp = str8;
                            Arrays.fill(pingMonitor.pingHistory, -1);
                            pingMonitor.pingHistoryCount = 0;
                            pingMonitor.restartPingProcess();
                        } else {
                            ShellProcessHandle cc1Var2 = pingMonitor.pingProcess;
                            if (cc1Var2 == null || !cc1Var2.alive()) {
                                pingMonitor.restartPingProcess();
                            }
                        }
                    }
                }
            }
            if (pingMonitor.remoteIp == null) {
                bi0Var.b = true;
            } else {
                if (pingMonitor.skipNextSample) {
                    pingMonitor.skipNextSample = false;
                } else {
                    int iRound = pingMonitor.pingSampleReady ? Math.round(pingMonitor.lastPingMs) : -1;
                    pingMonitor.pingSampleReady = false;
                    int[] iArr = pingMonitor.pingHistory;
                    System.arraycopy(iArr, 1, iArr, 0, 14);
                    pingMonitor.pingHistory[14] = iRound;
                    int i9 = pingMonitor.pingHistoryCount;
                    if (i9 < 15) {
                        pingMonitor.pingHistoryCount = i9 + 1;
                    }
                }
                System.arraycopy(pingMonitor.pingHistory, 0, bi0Var.f, 0, 15);
                int i10 = pingMonitor.pingHistoryCount;
                if (i10 != 0) {
                    int i11 = 0;
                    int iAbs = 0;
                    int i12 = 15 - i10;
                    int i13 = -1;
                    int i14 = -1;
                    int i15 = 0;
                    while (true) {
                        int[] iArr2 = pingMonitor.pingHistory;
                        if (i12 < 15) {
                            int i16 = iArr2[i12];
                            if (i16 < 0) {
                                i15++;
                            } else {
                                if (i13 >= 0) {
                                    iAbs += Math.abs(i16 - i13);
                                    i11++;
                                }
                                i13 = i16;
                                i14 = i13;
                            }
                            i12++;
                        } else {
                            int i17 = iArr2[14];
                            if (i17 < 0) {
                                i17 = i14;
                            }
                            bi0Var.c = i17;
                            int iRound2 = 0;
                            if (i11 > 0) {
                                iRound2 = Math.round(((float) iAbs) / ((float) i11));
                            } else if (i14 < 0) {
                                iRound2 = -1;
                            }
                            bi0Var.d = iRound2;
                            bi0Var.e = (((float) i15) * 100.0f) / ((float) pingMonitor.pingHistoryCount);
                            break;
                        }
                    }
                }
            }
        }
        pingMonitor.tickCount++;
        pingMonitor.mainHandler.post(new u6(pingMonitor, 27, bi0Var));
        Handler handler = pingMonitor.workerHandler;
        if (handler != null) {
            handler.postDelayed(this, 2000L);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        float f;
        switch (this.h) {
            case 0:
                if (((PrivilegeManager) this.i).g()) {
                    ((PrivilegeManager) this.i).k = SystemClock.elapsedRealtime();
                    AdbConnectionKeeper f5Var = ((PrivilegeManager) this.i).g;
                    f5Var.getClass();
                    new Thread(new r1(f5Var, false, 1), "zayon-adb-heal").start();
                    return;
                }
                return;
            case 14:
                b();
                return;
            case 15:
                long jUptimeMillis = SystemClock.uptimeMillis();
                OverlayPanelView dm0Var = (OverlayPanelView) this.i;
                long j = dm0Var.Q;
                float fMin = j == 0 ? 16.667f : Math.min(64.0f, jUptimeMillis - j);
                dm0Var.Q = jUptimeMillis;
                float f2 = dm0Var.w ? 1.0f : 0.0f;
                float fPow = 1.0f - ((float) Math.pow(0.8600000143051147d, fMin / 16.667f));
                float f3 = f2 - dm0Var.x;
                if (Math.abs(f3) <= 0.002f) {
                    dm0Var.x = f2;
                    f = f2;
                } else {
                    f = Math.abs(f3) < 0.01f ? f2 : (f3 * fPow) + dm0Var.x;
                    dm0Var.x = f;
                }
                boolean z = f > 0.03f;
                if (z && dm0Var.y < 0) {
                    dm0Var.y = jUptimeMillis;
                }
                if (!z) {
                    dm0Var.y = -1L;
                }
                dm0Var.f();
                if (dm0Var.x != f2) {
                    dm0Var.postOnAnimation(this);
                    return;
                } else {
                    if (dm0Var.w) {
                        return;
                    }
                    dm0Var.t.C();
                    return;
                }
        }
    }
}
