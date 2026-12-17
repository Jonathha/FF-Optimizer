package com.example.ui.zayon;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import com.example.R;
import com.example.ui.zayon.gamespace.GameSpaceActivity;
import com.example.ui.zayon.gamespace.GsBackdropView;
import com.example.ui.zayon.modemain.PosterView;
import java.util.concurrent.Callable;

/*
 * Reconstructed from APP-Guarly defpackage/m10.java.
 * Case 0: GameSpaceActivity blurred GsBackdropView bitmap generation.
 * Default (case 2): GameLaunchSheet PosterView primary + blurred bitmap generation.
 */
public final /* synthetic */ class m10 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Bitmap b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ m10(Object obj, Bitmap bitmap, int i, int i2, int i3) {
        this.a = i3;
        this.e = obj;
        this.b = bitmap;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.a;
        int i2 = this.d;
        int i3 = this.c;
        Bitmap bitmap = this.b;
        Object obj = this.e;
        switch (i) {
            case 0: {
                float f = ((GameSpaceActivity) obj).G;
                int unused = GsBackdropView.s;
                if (bitmap == null || i3 <= 0 || i2 <= 0) {
                    return null;
                }
                int iMax = Math.max(1, Math.round(((i3 / f) + 80.0f) * 0.25f));
                int iMax2 = Math.max(1, Math.round(((i2 / f) + 80.0f) * 0.25f));
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMax, iMax2, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                float f2 = iMax;
                float f3 = iMax2;
                float fMax = Math.max(f2 / bitmap.getWidth(), f3 / bitmap.getHeight());
                float width = bitmap.getWidth() * fMax;
                float height = bitmap.getHeight() * fMax;
                canvas.drawBitmap(bitmap, (Rect) null, new RectF((f2 - width) / 2.0f, (f3 - height) / 2.0f, (f2 + width) / 2.0f, (f3 + height) / 2.0f), new Paint(2));
                kg1.b(bitmapCreateBitmap, 10.0f);
                return bitmapCreateBitmap;
            }
            default: {
                GameLaunchSheet gameLaunchSheet = (GameLaunchSheet) obj;
                Context context = gameLaunchSheet.getContext();
                float f9 = gameLaunchSheet.h;
                if (bitmap == null || i3 <= 0 || i2 <= 0) {
                    return null;
                }
                Bitmap bitmapCreateBitmap4 = Bitmap.createBitmap(i3, i2, Bitmap.Config.ARGB_8888);
                Canvas canvas4 = new Canvas(bitmapCreateBitmap4);
                canvas4.drawColor(context.getColor(com.example.R.color.zy_sheet));
                float f10 = i2;
                float f11 = (60.0f * f9) + f10;
                float f12 = i3;
                float fMax3 = Math.max(f12, f11);
                float f13 = (f12 - fMax3) * 0.5f;
                float fW = pj.w(f11, fMax3, 0.3f, (-30.0f) * f9);
                ColorMatrix colorMatrix3 = new ColorMatrix();
                colorMatrix3.setSaturation(1.15f);
                ColorMatrix colorMatrix4 = new ColorMatrix();
                colorMatrix4.setScale(0.8f, 0.8f, 0.8f, 1.0f);
                colorMatrix3.postConcat(colorMatrix4);
                Paint paint3 = new Paint(2);
                paint3.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                canvas4.drawBitmap(bitmap, (Rect) null, new RectF(f13, fW, f13 + fMax3, fMax3 + fW), paint3);
                Paint paint4 = new Paint();
                paint4.setShader(PosterView.b(context, i2));
                canvas4.drawRect(0.0f, 0.0f, f12, f10, paint4);
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateBitmap4, Math.max(1, Math.round(f12 * 0.5f)), Math.max(1, Math.round(f10 * 0.5f)), true);
                kg1.b(bitmapCreateScaledBitmap, f9 * 10.0f * 0.5f);
                return new Bitmap[]{bitmapCreateBitmap4, bitmapCreateScaledBitmap};
            }
        }
    }
}
