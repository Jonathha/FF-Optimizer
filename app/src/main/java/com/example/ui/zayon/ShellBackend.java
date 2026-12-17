package com.example.ui.zayon;

/*
 * Recovered from ORIGINAIS/Zayon_v1.0.6(14)_src/smali/dc1.smali (original class name: dc1), cross-checked
 * against the smali.
 *
 * Privileged command execution backend interface returned by PrivilegeManager.n() and used by az, ll3,
 * BatterySaver, NetworkOptimizer, ShowTouchesHelper, et0, OverlaySoundController, and PrivilegeManager.
 */
public interface ShellBackend {
    int a();

    iu b(String str);

    byte[] c(String str);

    ShellProcessHandle d(String str, ShellLineCallback bc1Var, Runnable runnable);
}
