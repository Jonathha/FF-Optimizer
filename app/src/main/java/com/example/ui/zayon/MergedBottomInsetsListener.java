package com.example.ui.zayon;

import android.view.View;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.WindowInsetsCompat;

public final /* synthetic */ class MergedBottomInsetsListener implements OnApplyWindowInsetsListener {
    public final /* synthetic */ int h;
    public final /* synthetic */ int i;

    public /* synthetic */ MergedBottomInsetsListener(int i, int i2) {
        this.h = i2;
        this.i = i;
    }

    @Override // androidx.core.view.OnApplyWindowInsetsListener
    public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat ka1Var) {
        int i = this.h;
        int i2 = this.i;
        switch (i) {
            case 2:
                view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i2 + ka1Var.getInsets(WindowInsetsCompat.Type.ime()).bottom);
                break;
            default:
                view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i2 + ka1Var.getInsets(WindowInsetsCompat.Type.tappableElement()).bottom);
                break;
        }
        return ka1Var;
    }
}
