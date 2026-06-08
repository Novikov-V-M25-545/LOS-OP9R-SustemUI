package com.android.launcher3.icons;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import androidx.core.graphics.ColorUtils;
import com.android.launcher3.icons.FastBitmapDrawableDelegate;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PlaceHolderDrawableDelegate implements FastBitmapDrawableDelegate {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PlaceHolderDelegateFactory implements FastBitmapDrawableDelegate.DelegateFactory {
        public int loadingColor;

        @Override // com.android.launcher3.icons.FastBitmapDrawableDelegate.DelegateFactory
        public final FastBitmapDrawableDelegate newDelegate(BitmapInfo bitmapInfo, IconShape iconShape, Paint paint, FastBitmapDrawable fastBitmapDrawable) {
            int i = this.loadingColor;
            PlaceHolderDrawableDelegate placeHolderDrawableDelegate = new PlaceHolderDrawableDelegate();
            paint.setColor(ColorUtils.compositeColors(i, bitmapInfo.color));
            VarHandle.storeStoreFence();
            return placeHolderDrawableDelegate;
        }
    }

    @Override // com.android.launcher3.icons.FastBitmapDrawableDelegate
    public final void drawContent(BitmapInfo bitmapInfo, IconShape iconShape, Canvas canvas, Rect rect, Paint paint) {
        GraphicsUtils$sOnNewBitmapRunnable$1 graphicsUtils$sOnNewBitmapRunnable$1 = GraphicsUtils.sOnNewBitmapRunnable;
        float f = iconShape.pathSize;
        int iSave = canvas.save();
        canvas.translate(rect.left, rect.top);
        canvas.scale(rect.width() / f, rect.height() / f);
        float f2 = IconNormalizer.ICON_VISIBLE_AREA_FACTOR;
        float f3 = f / 2;
        canvas.scale(f2, f2, f3, f3);
        iconShape.shapeRenderer.render(canvas, paint);
        canvas.restoreToCount(iSave);
    }
}
