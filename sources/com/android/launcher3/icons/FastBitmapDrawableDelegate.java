package com.android.launcher3.icons;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface FastBitmapDrawableDelegate {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface DelegateFactory {
        FastBitmapDrawableDelegate newDelegate(BitmapInfo bitmapInfo, IconShape iconShape, Paint paint, FastBitmapDrawable fastBitmapDrawable);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class FullBleedDrawableDelegate implements FastBitmapDrawableDelegate {
        public BitmapShader shader;

        @Override // com.android.launcher3.icons.FastBitmapDrawableDelegate
        public final void drawContent(BitmapInfo bitmapInfo, IconShape iconShape, Canvas canvas, Rect rect, Paint paint) {
            BitmapShader bitmapShader = this.shader;
            canvas.drawBitmap(iconShape.shadowLayer, (Rect) null, rect, paint);
            GraphicsUtils$sOnNewBitmapRunnable$1 graphicsUtils$sOnNewBitmapRunnable$1 = GraphicsUtils.sOnNewBitmapRunnable;
            float f = iconShape.pathSize;
            int iSave = canvas.save();
            canvas.translate(rect.left, rect.top);
            canvas.scale(rect.width() / f, rect.height() / f);
            float f2 = IconNormalizer.ICON_VISIBLE_AREA_FACTOR;
            float f3 = f / 2;
            canvas.scale(f2, f2, f3, f3);
            paint.setShader(bitmapShader);
            iconShape.shapeRenderer.render(canvas, paint);
            paint.setShader(null);
            canvas.restoreToCount(iSave);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SimpleDelegateFactory implements DelegateFactory, FastBitmapDrawableDelegate {
        public static final SimpleDelegateFactory INSTANCE = new SimpleDelegateFactory();
        public static final SimpleDelegateFactory INSTANCE$1 = new SimpleDelegateFactory();

        @Override // com.android.launcher3.icons.FastBitmapDrawableDelegate
        public void drawContent(BitmapInfo bitmapInfo, IconShape iconShape, Canvas canvas, Rect rect, Paint paint) {
            canvas.drawBitmap(bitmapInfo.icon, (Rect) null, rect, paint);
        }

        @Override // com.android.launcher3.icons.FastBitmapDrawableDelegate.DelegateFactory
        public FastBitmapDrawableDelegate newDelegate(BitmapInfo bitmapInfo, IconShape iconShape, Paint paint, FastBitmapDrawable fastBitmapDrawable) {
            if ((bitmapInfo.flags & 16) == 0) {
                return INSTANCE$1;
            }
            FullBleedDrawableDelegate fullBleedDrawableDelegate = new FullBleedDrawableDelegate();
            Bitmap bitmap = bitmapInfo.icon;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            fullBleedDrawableDelegate.shader = new BitmapShader(bitmap, tileMode, tileMode);
            VarHandle.storeStoreFence();
            return fullBleedDrawableDelegate;
        }
    }

    void drawContent(BitmapInfo bitmapInfo, IconShape iconShape, Canvas canvas, Rect rect, Paint paint);

    default void onVisibilityChanged(boolean z) {
    }

    default void setAlpha(int i) {
    }

    default void updateFilter(ColorFilter colorFilter) {
    }
}
