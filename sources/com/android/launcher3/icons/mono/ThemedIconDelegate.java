package com.android.launcher3.icons.mono;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import com.android.launcher3.icons.BitmapInfo;
import com.android.launcher3.icons.FastBitmapDrawableDelegate;
import com.android.launcher3.icons.GraphicsUtils;
import com.android.launcher3.icons.GraphicsUtils$sOnNewBitmapRunnable$1;
import com.android.launcher3.icons.IconNormalizer;
import com.android.launcher3.icons.IconShape;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ThemedIconDelegate implements FastBitmapDrawableDelegate {
    public int colorFg;
    public Bitmap monoIcon;
    public Paint monoPaint;
    public Rect shapeBounds;

    @Override // com.android.launcher3.icons.FastBitmapDrawableDelegate
    public final void drawContent(BitmapInfo bitmapInfo, IconShape iconShape, Canvas canvas, Rect rect, Paint paint) {
        canvas.drawBitmap(iconShape.shadowLayer, (Rect) null, rect, paint);
        GraphicsUtils$sOnNewBitmapRunnable$1 graphicsUtils$sOnNewBitmapRunnable$1 = GraphicsUtils.sOnNewBitmapRunnable;
        float f = iconShape.pathSize;
        int iSave = canvas.save();
        canvas.translate(rect.left, rect.top);
        canvas.scale(rect.width() / f, rect.height() / f);
        float f2 = IconNormalizer.ICON_VISIBLE_AREA_FACTOR;
        float f3 = f / 2;
        canvas.scale(f2, f2, f3, f3);
        canvas.clipPath(iconShape.path);
        canvas.drawPaint(paint);
        canvas.drawBitmap(this.monoIcon, (Rect) null, this.shapeBounds, this.monoPaint);
        canvas.restoreToCount(iSave);
    }

    @Override // com.android.launcher3.icons.FastBitmapDrawableDelegate
    public final void setAlpha(int i) {
        this.monoPaint.setAlpha(i);
    }

    @Override // com.android.launcher3.icons.FastBitmapDrawableDelegate
    public final void updateFilter(ColorFilter colorFilter) {
        Paint paint = this.monoPaint;
        GraphicsUtils$sOnNewBitmapRunnable$1 graphicsUtils$sOnNewBitmapRunnable$1 = GraphicsUtils.sOnNewBitmapRunnable;
        paint.setColorFilter(GraphicsUtils.getColorMultipliedFilter(this.colorFg, colorFilter));
    }
}
