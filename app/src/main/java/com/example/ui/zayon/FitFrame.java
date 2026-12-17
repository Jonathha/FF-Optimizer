package com.example.ui.zayon;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;

/*
 * Copiado de APP-Guarly com/zayon/optimize/ui/FitFrame.java.
 */
public class FitFrame extends FrameLayout {
    public float h;
    public float i;

    public FitFrame(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public final float a(int i, int i2) {
        float f = this.h;
        if (f > 0.0f) {
            float f2 = this.i;
            if (f2 > 0.0f && i > 0 && i2 > 0) {
                return Math.min(1.0f, Math.min(i / f, i2 / f2));
            }
        }
        return 1.0f;
    }

    public final void b(float f) {
        float f2 = getResources().getDisplayMetrics().density;
        this.h = f * f2;
        this.i = 396.0f * f2;
        requestLayout();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float fA = a(i3 - i, i4 - i2);
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                childAt.layout(0, 0, childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
                childAt.setPivotX(0.0f);
                childAt.setPivotY(0.0f);
                childAt.setScaleX(fA);
                childAt.setScaleY(fA);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        float fA = a(size, size2);
        int iRound = Math.round(size / fA);
        int iRound2 = Math.round(size2 / fA);
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(iRound, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824));
            }
        }
    }
}
