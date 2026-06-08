package com.android.launcher3.icons.mono;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Rect;
import com.android.launcher3.icons.BitmapInfo;
import com.android.launcher3.icons.FastBitmapDrawable;
import com.android.launcher3.icons.FastBitmapDrawableDelegate;
import com.android.launcher3.icons.GraphicsUtils;
import com.android.launcher3.icons.GraphicsUtils$sOnNewBitmapRunnable$1;
import com.android.launcher3.icons.IconShape;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ThemedIconInfo implements FastBitmapDrawableDelegate.DelegateFactory {
    public int colorBg;
    public int colorFg;
    public Bitmap mono;

    @Override // com.android.launcher3.icons.FastBitmapDrawableDelegate.DelegateFactory
    public final FastBitmapDrawableDelegate newDelegate(BitmapInfo bitmapInfo, IconShape iconShape, Paint paint, FastBitmapDrawable fastBitmapDrawable) {
        ThemedIconDelegate themedIconDelegate = new ThemedIconDelegate();
        int i = this.colorFg;
        themedIconDelegate.colorFg = i;
        themedIconDelegate.monoIcon = this.mono;
        Paint paint2 = new Paint(3);
        GraphicsUtils$sOnNewBitmapRunnable$1 graphicsUtils$sOnNewBitmapRunnable$1 = GraphicsUtils.sOnNewBitmapRunnable;
        paint2.setColorFilter(GraphicsUtils.getColorMultipliedFilter(i, paint.getColorFilter()));
        themedIconDelegate.monoPaint = paint2;
        themedIconDelegate.shapeBounds = new Rect(0, 0, bitmapInfo.icon.getWidth(), bitmapInfo.icon.getHeight());
        paint.setColor(this.colorBg);
        VarHandle.storeStoreFence();
        return themedIconDelegate;
    }
}
