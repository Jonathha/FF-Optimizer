package com.example.ui.zayon;

import java.io.File;
import java.io.FilenameFilter;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/fq.smali */
public final /* synthetic */ class fq implements FilenameFilter {
    public final /* synthetic */ int a;

    public /* synthetic */ fq(int i) {
        this.a = i;
    }

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        switch (this.a) {
            case 0:
                return str.matches("cpu\\d+");
            default:
                return str.startsWith("thermal_zone");
        }
    }
}
