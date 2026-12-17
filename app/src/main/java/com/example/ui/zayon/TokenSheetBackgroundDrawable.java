package com.example.ui.zayon;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import com.example.R;

public final class TokenSheetBackgroundDrawable extends Drawable {
    public final float a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final Paint f = new Paint(1);
    public final Path g = new Path();
    public final Path h = new Path();
    public final RectF i = new RectF();
    public LinearGradient j;

    public TokenSheetBackgroundDrawable(Context context) {
        this.a = context.getResources().getDisplayMetrics().density;
        this.b = context.getColor(R.color.zy_lt_sheet_top);
        this.c = context.getColor(R.color.zy_lt_sheet_mid);
        this.d = context.getColor(R.color.zy_lt_sheet_bot);
        this.e = context.getColor(R.color.zy_lt_highlight);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.j == null) {
            return;
        }
        Rect bounds = getBounds();
        canvas.save();
        canvas.clipRect(bounds);
        canvas.translate(bounds.left, bounds.top);
        Paint paint = this.f;
        paint.setColor(-16777216);
        paint.setShader(this.j);
        canvas.drawPath(this.g, paint);
        paint.setShader(null);
        paint.setColor(this.e);
        canvas.drawPath(this.h, paint);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        float fWidth = rect.width();
        float fHeight = rect.height();
        float f = this.a;
        float f2 = 28.0f * f;
        Path path = this.g;
        path.reset();
        Path path2 = this.h;
        path2.reset();
        if (fWidth <= 0.0f || fHeight <= 0.0f) {
            return;
        }
        RectF rectF = this.i;
        rectF.set(0.0f, 0.0f, fWidth, fHeight + f2);
        path.addRoundRect(rectF, new float[]{f2, f2, f2, f2, 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CW);
        this.j = new LinearGradient(0.0f, 0.0f, 0.0f, fHeight, new int[]{this.b, this.c, this.d}, new float[]{0.0f, 0.45f, 1.0f}, Shader.TileMode.CLAMP);
        Path path3 = new Path();
        path3.addPath(path, 0.0f, f);
        path2.op(path, path3, Path.Op.DIFFERENCE);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
