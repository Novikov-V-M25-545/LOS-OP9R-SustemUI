package com.android.systemui.screenshot.ui;

import android.util.MathUtils;
import com.android.internal.dynamicanimation.animation.DynamicAnimation;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenshotAnimationController$startDismissal$2 implements DynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ float $maxDistanceFadeout;
    public /* synthetic */ float $startingTranslation;
    public /* synthetic */ ScreenshotAnimationController this$0;

    public final void onAnimationUpdate(DynamicAnimation dynamicAnimation, float f, float f2) {
        this.this$0.view.setAlpha(MathUtils.lerp(1.0f, 0.0f, Math.abs(f - this.$startingTranslation) / this.$maxDistanceFadeout));
    }
}
