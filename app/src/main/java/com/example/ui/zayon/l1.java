package com.example.ui.zayon;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/l1.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/l1.smali
 *
 * Typeface span used in AccessRestrictionDialog / m1 rich body text. Name preserved.
 */
public final class l1 extends MetricAffectingSpan {
    public final Typeface h;

    public l1(Typeface typeface) {
        this.h = typeface;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        Typeface typeface = this.h;
        if (typeface != null) {
            textPaint.setTypeface(typeface);
        }
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        Typeface typeface = this.h;
        if (typeface != null) {
            textPaint.setTypeface(typeface);
        }
    }
}
