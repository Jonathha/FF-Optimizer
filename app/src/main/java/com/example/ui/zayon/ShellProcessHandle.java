package com.example.ui.zayon;

/*
 * Recovered from ORIGINAIS/Zayon_v1.0.6(14)_src/smali/cc1.smali (original class name: cc1), cross-checked
 * against the smali.
 *
 * Live command process handle returned by dc1.d(...) and used by OverlaySoundController.
 */
public interface ShellProcessHandle {
    boolean alive();

    void close();
}
