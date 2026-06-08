package com.android.launcher3.icons;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;
import androidx.core.graphics.ColorUtils;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class UserBadgeDrawable extends DrawableWrapper {
    static final int SHADOW_COLOR = 285212672;
    public int mBaseColor;
    public int mBgColor;
    public boolean mIsThemed;
    public Paint mPaint;
    public boolean mShouldDrawBackground;

    public UserBadgeDrawable(Drawable drawable, int i, int i2, boolean z) {
        super(drawable);
        this.mPaint = new Paint(1);
        this.mIsThemed = false;
        this.mBgColor = i;
        this.mBaseColor = i2;
        this.mShouldDrawBackground = z;
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.mShouldDrawBackground) {
            Rect bounds = getBounds();
            int iSave = canvas.save();
            canvas.translate(bounds.left, bounds.top);
            canvas.scale(bounds.width() / 24.0f, bounds.height() / 24.0f);
            this.mPaint.setColor(ColorUtils.setAlphaComponent(SHADOW_COLOR, (int) (Color.valueOf(SHADOW_COLOR).alpha() * getAlpha())));
            canvas.drawCircle(12.0f, 12.25f, 11.5f, this.mPaint);
            Paint paint = this.mPaint;
            int i = this.mBgColor;
            paint.setColor(ColorUtils.setAlphaComponent(i, (int) (Color.valueOf(i).alpha() * getAlpha())));
            canvas.drawCircle(12.0f, 12.0f, 11.0f, this.mPaint);
            canvas.restoreToCount(iSave);
        }
        super.draw(canvas);
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        Drawable.ConstantState constantState = getDrawable().getConstantState();
        int i = this.mBgColor;
        int i2 = this.mBaseColor;
        boolean z = this.mShouldDrawBackground;
        MyConstantState myConstantState = new MyConstantState();
        myConstantState.mBase = constantState;
        myConstantState.mBgColor = i;
        myConstantState.mBaseColor = i2;
        myConstantState.mShouldDrawBackground = z;
        VarHandle.storeStoreFence();
        return myConstantState;
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (colorFilter == null) {
            setTint(this.mBaseColor);
            return;
        }
        if (!(colorFilter instanceof ColorMatrixColorFilter)) {
            Paint paint = new Paint();
            paint.setColorFilter(colorFilter);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            new Canvas(bitmapCreateBitmap).drawPaint(paint);
            setTint(bitmapCreateBitmap.getPixel(0, 0));
            return;
        }
        ColorMatrix colorMatrix = new ColorMatrix();
        ((ColorMatrixColorFilter) colorFilter).getColorMatrix(colorMatrix);
        ColorMatrix colorMatrix2 = new ColorMatrix();
        float[] array = colorMatrix2.getArray();
        array[0] = Color.red(this.mBaseColor) / 255.0f;
        array[6] = Color.green(this.mBaseColor) / 255.0f;
        array[12] = Color.blue(this.mBaseColor) / 255.0f;
        array[18] = Color.alpha(this.mBaseColor) / 255.0f;
        colorMatrix2.postConcat(colorMatrix);
        super.setColorFilter(new ColorMatrixColorFilter(colorMatrix2));
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MyConstantState extends Drawable.ConstantState {
        public Drawable.ConstantState mBase;
        public int mBaseColor;
        public int mBgColor;
        public boolean mShouldDrawBackground;

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return this.mBase.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            return new UserBadgeDrawable(this.mBase.newDrawable(), this.mBgColor, this.mBaseColor, this.mShouldDrawBackground);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources) {
            return new UserBadgeDrawable(this.mBase.newDrawable(resources), this.mBgColor, this.mBaseColor, this.mShouldDrawBackground);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
            return new UserBadgeDrawable(this.mBase.newDrawable(resources, theme), this.mBgColor, this.mBaseColor, this.mShouldDrawBackground);
        }
    }
}
