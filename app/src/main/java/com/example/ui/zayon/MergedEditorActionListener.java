package com.example.ui.zayon;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class MergedEditorActionListener implements TextView.OnEditorActionListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ MergedEditorActionListener(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 1:
                a5 a5Var = (a5) obj;
                if (i == 6) {
                    a5Var.run();
                }
                return true;
            case 2:
                ((OverlayResolutionView) obj).dismissKeyboardAndClearFocus();
                return true;
            default:
                return false;
        }
    }
}
