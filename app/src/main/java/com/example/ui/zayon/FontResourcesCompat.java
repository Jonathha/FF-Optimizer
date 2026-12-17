package com.example.ui.zayon;

import android.content.Context;
import android.graphics.Typeface;
import androidx.core.content.res.ResourcesCompat;

public abstract class FontResourcesCompat {
    public static Typeface a(Context context, int i) {
        if (context.isRestricted()) {
            return null;
        }
        return ResourcesCompat.getFont(context, i);
    }
}
