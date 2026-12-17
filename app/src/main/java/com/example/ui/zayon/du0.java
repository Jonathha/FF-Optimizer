package com.example.ui.zayon;

import java.io.Serializable;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/du0.smali */
public final class du0 implements Serializable {
    public final Throwable h;

    public du0(Throwable th) {
        th.getClass();
        this.h = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof du0) {
            return l60.b(this.h, ((du0) obj).h);
        }
        return false;
    }

    public final int hashCode() {
        return this.h.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.h + ')';
    }
}
