package com.example.ui.zayon;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.TextPaint;
import android.util.AttributeSet;
import com.example.ui.zayon.CustomViewStyleables;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/com/zayon/optimize/ui/ZyTextView.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/com/zayon/optimize/ui/ZyTextView.smali
 *
 * No decompilation error found: the AppCompatTextView super call with 0x1010084
 * (android.R.attr.textViewStyle), CustomViewStyleables.f attribute indexes, the line-spacing and
 * padding adjustment, and the letter-spacing offset cached in o/p/q inside
 * onDraw were checked against the Smali. Original field names are preserved.
 * AppCompatTextView and CustomViewStyleables stay by reference.
 */
public class ZyTextView extends android.widget.TextView {
    public Layout o;
    public CharSequence p;
    public float q;

    public ZyTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, android.R.attr.textViewStyle);
        setIncludeFontPadding(false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, CustomViewStyleables.f);
        float f = typedArrayObtainStyledAttributes.getFloat(0, 0.0f);
        float f2 = typedArrayObtainStyledAttributes.getFloat(1, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        float textSize = getTextSize() * f;
        if (f2 > 0.0f) {
            Paint.FontMetrics fontMetrics = getPaint().getFontMetrics();
            float textSize2 = (getTextSize() * f2) - (fontMetrics.descent - fontMetrics.ascent);
            setLineSpacing(textSize2, 1.0f);
            textSize += textSize2 / 2.0f;
        }
        if (textSize != 0.0f) {
            int iRound = Math.round(textSize);
            setPadding(getPaddingLeft(), getPaddingTop() + iRound, getPaddingRight(), getPaddingBottom() + iRound);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        Layout layout;
        if (getLetterSpacing() == 0.0f || (layout = getLayout()) == null) {
            f = 0.0f;
        } else {
            CharSequence text = layout.getText();
            if (layout == this.o && text == this.p) {
                f = this.q;
            } else {
                this.o = layout;
                this.p = text;
                this.q = 0.0f;
                if (text.length() > 1 && !Character.isSurrogate(text.charAt(0))) {
                    TextPaint paint = getPaint();
                    float letterSpacing = paint.getLetterSpacing();
                    paint.setLetterSpacing(0.0f);
                    float fMeasureText = paint.measureText(text, 0, 1);
                    paint.setLetterSpacing(letterSpacing);
                    float textSize = (getTextSize() * letterSpacing) / 2.0f;
                    this.q = Math.max(Math.min(((layout.getPrimaryHorizontal(1) - layout.getPrimaryHorizontal(0)) - fMeasureText) - textSize, Math.max(textSize, 0.0f)), Math.min(textSize, 0.0f));
                }
                f = this.q;
            }
        }
        if (f == 0.0f) {
            super.onDraw(canvas);
            return;
        }
        canvas.save();
        canvas.translate(-f, 0.0f);
        super.onDraw(canvas);
        canvas.restore();
    }

    public ZyTextView(Context context) {
        this(context, null);
    }
}
