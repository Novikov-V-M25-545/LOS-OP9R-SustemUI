package com.android.launcher3.icons;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MonochromeIconFactory extends Drawable {
    public Bitmap mAlphaBitmap;
    public int mBitmapSize;
    public Paint mDrawPaint;
    public Canvas mFlatCanvas;
    public double mLuminanceDiff;
    public byte[] mPixels;
    public Rect mSrcRect;

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.drawBitmap(this.mAlphaBitmap, this.mSrcRect, getBounds(), this.mDrawPaint);
    }

    public final void drawDrawable(Drawable drawable) {
        if (drawable != null) {
            int i = this.mBitmapSize;
            drawable.setBounds(0, 0, i, i);
            drawable.draw(this.mFlatCanvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.mDrawPaint.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.mDrawPaint.setColorFilter(colorFilter);
    }
}
