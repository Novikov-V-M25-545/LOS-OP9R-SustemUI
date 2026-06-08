package com.android.systemui.animation.back;

import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.animation.Interpolator;
import android.window.BackEvent;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BackAnimationSpecKt$createFloatingSurfaceAnimationSpec$1 implements BackAnimationSpec {
    public /* synthetic */ Function0 $displayMetricsProvider;
    public /* synthetic */ Interpolator $scaleEasing;
    public /* synthetic */ Interpolator $translateXEasing;
    public /* synthetic */ Interpolator $translateYEasing;

    @Override // com.android.systemui.animation.back.BackAnimationSpec
    public final void getBackTransformation(BackEvent backEvent, float f, BackTransformation backTransformation) {
        DisplayMetrics displayMetrics = (DisplayMetrics) this.$displayMetricsProvider.invoke();
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        float f2 = i;
        float f3 = 2;
        float fApplyDimension = ((f2 - (f2 * 0.9f)) / f3) - TypedValue.applyDimension(1, 8.0f, displayMetrics);
        float f4 = i2;
        float fApplyDimension2 = ((f4 - (0.9f * f4)) / f3) - TypedValue.applyDimension(1, 8.0f, displayMetrics);
        int swipeEdge = backEvent.getSwipeEdge();
        int i3 = swipeEdge != 0 ? swipeEdge != 1 ? 0 : -1 : 1;
        float progress = backEvent.getProgress();
        float interpolation = this.$translateXEasing.getInterpolation(progress);
        float interpolation2 = this.$translateYEasing.getInterpolation(f);
        float interpolation3 = this.$scaleEasing.getInterpolation(progress);
        backTransformation.translateX = interpolation * i3 * fApplyDimension;
        backTransformation.translateY = interpolation2 * fApplyDimension2;
        backTransformation.scale = 1.0f - (interpolation3 * 0.100000024f);
    }
}
