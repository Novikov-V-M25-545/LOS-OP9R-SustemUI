package com.android.systemui.screenshot.ui;

import com.android.internal.dynamicanimation.animation.DynamicAnimation;
import com.android.systemui.screenshot.ScreenshotShelfViewProxy$$ExternalSyntheticLambda1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenshotAnimationController$startDismissal$3 implements DynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ ScreenshotShelfViewProxy$$ExternalSyntheticLambda1 $onEnd;

    public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        this.$onEnd.invoke();
    }
}
