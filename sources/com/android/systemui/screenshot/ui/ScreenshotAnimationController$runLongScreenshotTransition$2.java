package com.android.systemui.screenshot.ui;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.util.MathUtils;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenshotAnimationController$runLongScreenshotTransition$2 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ Rect $destRect;
    public /* synthetic */ float $destinationScale;
    public /* synthetic */ float $startX;
    public /* synthetic */ float $startY;
    public /* synthetic */ ScreenshotAnimationController this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        float fLerp = MathUtils.lerp(1.0f, this.$destinationScale, animatedFraction);
        this.this$0.scrollTransitionPreview.setScaleX(fLerp);
        this.this$0.scrollTransitionPreview.setScaleY(fLerp);
        this.this$0.scrollTransitionPreview.setX(MathUtils.lerp(this.$startX, this.$destRect.left, animatedFraction));
        this.this$0.scrollTransitionPreview.setY(MathUtils.lerp(this.$startY, this.$destRect.top, animatedFraction));
    }
}
