package com.android.systemui.battery;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AccessorizedBatteryDrawable extends DrawableWrapper {
    public Context context;
    public float density;
    public AccessorizedBatteryDrawable$$ExternalSyntheticLambda0 invalidateRunnable;
    public Matrix scaleMatrix;
    public Path scaledShield;
    public Paint shieldPaint;
    public Path shieldPath;
    public Paint shieldTransparentOutlinePaint;

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.saveLayer(null, null);
        super.draw(canvas);
        canvas.restore();
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) (20.0f * this.density);
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return (int) (12.0f * this.density);
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            return;
        }
        float fWidth = bounds.width();
        float fHeight = bounds.height();
        Drawable drawable = getDrawable();
        if (drawable != null) {
            int i = bounds.left;
            int i2 = bounds.top;
            drawable.setBounds(i, i2, ((int) fWidth) + i, ((int) fHeight) + i2);
        }
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(getColorFilter());
        this.shieldPaint.setColorFilter(getColorFilter());
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }
}
