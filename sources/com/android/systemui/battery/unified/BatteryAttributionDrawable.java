package com.android.systemui.battery.unified;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BatteryAttributionDrawable extends DrawableWrapper {
    public int gravity;

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable drawable = getDrawable();
        if (drawable != null) {
            drawable.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = getDrawable();
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        return 0;
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        updateBoundsInner();
    }

    @Override // android.graphics.drawable.DrawableWrapper
    public final void setDrawable(Drawable drawable) {
        super.setDrawable(drawable);
        updateBoundsInner();
    }

    public final void updateBoundsInner() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        float fMin = Math.min(getBounds().width() / drawable.getIntrinsicWidth(), getBounds().height() / drawable.getIntrinsicHeight());
        float intrinsicWidth = drawable.getIntrinsicWidth() * fMin;
        float intrinsicHeight = fMin * drawable.getIntrinsicHeight();
        int i = this.gravity;
        if (i != 17) {
            if (i == 3) {
                drawable.setBounds(getBounds().left, getBounds().top, (int) Math.ceil(getBounds().left + intrinsicWidth), (int) Math.ceil(getBounds().top + intrinsicHeight));
            }
        } else {
            float f = 2;
            float fWidth = (getBounds().width() - intrinsicWidth) / f;
            float fHeight = (getBounds().height() - intrinsicHeight) / f;
            drawable.setBounds(MathKt.roundToInt(getBounds().left + fWidth), MathKt.roundToInt(getBounds().top + fHeight), MathKt.roundToInt(getBounds().left + fWidth + intrinsicWidth), MathKt.roundToInt(getBounds().top + fHeight + intrinsicHeight));
        }
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
