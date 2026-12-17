package com.example.ui.zayon;

import java.util.Objects;

public final class iu {
    public final String a;
    public final int b;

    public iu(byte[] bArr) {
        Objects.requireNonNull(bArr);
        this.a = null;
        this.b = 1;
    }

    public iu(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public iu(String str) {
        this.a = str;
        this.b = 0;
    }

    public iu(int i, String str) {
        this.b = i;
        this.a = str;
    }

    public boolean a() {
        return this.b == 0;
    }
}
