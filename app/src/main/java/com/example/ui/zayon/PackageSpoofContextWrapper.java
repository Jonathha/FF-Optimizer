package com.example.ui.zayon;

import android.content.Context;
import android.content.ContextWrapper;

public class PackageSpoofContextWrapper extends ContextWrapper {
    public final String a;

    public PackageSpoofContextWrapper(Context context, String str) {
        super(context);
        this.a = str;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Context getApplicationContext() {
        return this;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final String getOpPackageName() {
        return this.a;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final String getPackageName() {
        return this.a;
    }
}
