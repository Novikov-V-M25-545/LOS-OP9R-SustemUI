package com.android.systemui.battery.unified;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BatteryPercentTextOnlyDrawable extends Drawable {
    public float hScale;
    public String percentText;
    public Paint textPaint;
    public float vScale;

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        float f = 2;
        canvas.drawText(this.percentText, ((getLayoutDirection() == 1 ? 2.0f : 4.0f) * this.hScale) + (((this.hScale * 18.0f) - this.textPaint.measureText(this.percentText)) / f), (this.vScale * 2.0f) + (((this.textPaint.getTextSize() + (this.vScale * 10.0f)) / f) - (this.vScale * 1.5f)), this.textPaint);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        float f = rect.bottom;
        Typeface typeface = BatteryLayersDrawable.PercentFont;
        BatteryLayersDrawable$Companion$Metrics$1 batteryLayersDrawable$Companion$Metrics$1 = BatteryLayersDrawable.Metrics;
        batteryLayersDrawable$Companion$Metrics$1.getClass();
        this.vScale = f / 14.0f;
        float f2 = rect.right;
        batteryLayersDrawable$Companion$Metrics$1.getClass();
        this.hScale = f2 / 24.0f;
        this.textPaint.setTextSize(this.vScale * 10.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        this.textPaint.setColor(i);
        super.setTint(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
