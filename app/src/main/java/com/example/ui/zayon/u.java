package com.example.ui.zayon;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/u.smali */
public final class u extends IllegalStateException {
    public final /* synthetic */ int h;
    public final Exception i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u(String str, Exception exc, int i) {
        super(str);
        this.h = i;
        this.i = exc;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        int i = this.h;
        return this.i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u(String str) {
        super(str);
        this.h = 0;
        this.i = null;
    }
}
