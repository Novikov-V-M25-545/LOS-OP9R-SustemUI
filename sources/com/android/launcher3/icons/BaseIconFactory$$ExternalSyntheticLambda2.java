package com.android.launcher3.icons;

import android.graphics.Canvas;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import com.android.launcher3.icons.BaseIconFactory;
import com.android.systemui.plugins.DarkIconDispatcher;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BaseIconFactory$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ int f$0;
    public /* synthetic */ BaseIconFactory.IconOptions f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ BaseIconFactory f$3;
    public /* synthetic */ Drawable f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f$0;
        BaseIconFactory.IconOptions iconOptions = this.f$1;
        boolean z = this.f$2;
        BaseIconFactory baseIconFactory = this.f$3;
        Drawable drawable = this.f$4;
        Canvas canvas = (Canvas) obj;
        GraphicsUtils$sOnNewBitmapRunnable$1 graphicsUtils$sOnNewBitmapRunnable$1 = GraphicsUtils.sOnNewBitmapRunnable;
        int iSave = canvas.save();
        float f = i;
        canvas.translate(f, f);
        if (iconOptions.addShadows && !z) {
            ((ShadowGenerator) baseIconFactory.shadowGenerator$delegate.getValue()).addPathShadow(((AdaptiveIconDrawable) drawable).getIconMask(), canvas);
        }
        if (drawable instanceof ClockDrawableWrapper) {
            ClockDrawableWrapper clockDrawableWrapper = (ClockDrawableWrapper) drawable;
            LayerDrawable layerDrawable = (LayerDrawable) clockDrawableWrapper.getForeground();
            int i2 = clockDrawableWrapper.animationInfo.hourLayerIndex;
            if (i2 != -1) {
                layerDrawable.getDrawable(i2).setLevel(0);
            }
            int i3 = clockDrawableWrapper.animationInfo.minuteLayerIndex;
            if (i3 != -1) {
                layerDrawable.getDrawable(i3).setLevel(0);
            }
            int i4 = clockDrawableWrapper.animationInfo.secondLayerIndex;
            if (i4 != -1) {
                layerDrawable.getDrawable(i4).setLevel(0);
            }
        }
        if (z) {
            canvas.drawColor(DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT);
            AdaptiveIconDrawable adaptiveIconDrawable = (AdaptiveIconDrawable) drawable;
            Drawable background = adaptiveIconDrawable.getBackground();
            if (background != null) {
                background.draw(canvas);
            }
            Drawable foreground = adaptiveIconDrawable.getForeground();
            if (foreground != null) {
                foreground.draw(canvas);
            }
        } else {
            ((AdaptiveIconDrawable) drawable).draw(canvas);
        }
        canvas.restoreToCount(iSave);
        return Unit.INSTANCE;
    }
}
