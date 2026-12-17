package com.example.ui.zayon;

import android.content.Context;
import android.view.Window;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import java.io.Closeable;
import java.io.IOException;
import java.util.Objects;

public abstract class l60 {
    public static final byte[] l = {0, 0, 0, 1};
    public static volatile int p = -1;

    public static boolean b(Object obj, Object obj2) {
        return Objects.equals(obj, obj2);
    }

    public static void c(Window window) {
        d(window, i(window.getContext()) == 1);
    }

    public static void d(Window window, boolean z) {
        WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(window, window.getDecorView());
        insetsController.setAppearanceLightStatusBars(z);
        insetsController.setAppearanceLightNavigationBars(z);
    }

    public static void f(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static int i(Context context) {
        int i2 = p;
        if (i2 >= 0) {
            return i2;
        }
        int i3 = 0;
        try {
            if (context.getSharedPreferences("zayon_ui", 0).getInt("theme", 0) == 1) {
                i3 = 1;
            }
        } catch (RuntimeException unused) {
        }
        p = i3;
        return i3;
    }
}
