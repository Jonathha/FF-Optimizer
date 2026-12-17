package com.example.ui.zayon;

/*
 * Recovered from:
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/gl0.smali
 *
 * Thermal threshold configuration for overlay heat alerts (warm/hot, alert toggle, RAM boost).
 * Original class name: gl0.
 */
public final class HeatMonitorConfig {
    public int a = 41;
    public int b = 45;
    public boolean c;
    public boolean d = true;

    public HeatMonitorConfig a() {
        HeatMonitorConfig gl0Var = new HeatMonitorConfig();
        gl0Var.c = this.c;
        gl0Var.d = this.d;
        gl0Var.a = this.a;
        gl0Var.b = this.b;
        return gl0Var;
    }

    public void b(int i) {
        int iMax = Math.max(40, Math.min(50, i));
        this.b = iMax;
        int i2 = iMax - 2;
        if (this.a > i2) {
            this.a = Math.max(36, i2);
        }
    }
}
