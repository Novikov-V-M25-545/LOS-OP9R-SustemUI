package com.android.wm.shell.bubbles.animation;

import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringForce;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StackAnimationController$$ExternalSyntheticLambda4 implements DynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ StackAnimationController f$0;
    public /* synthetic */ DynamicAnimation.ViewProperty f$1;
    public /* synthetic */ SpringForce f$2;
    public /* synthetic */ Float f$3;
    public /* synthetic */ float f$4;
    public /* synthetic */ float f$5;

    @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        StackAnimationController stackAnimationController = this.f$0;
        DynamicAnimation.ViewProperty viewProperty = this.f$1;
        SpringForce springForce = this.f$2;
        Float f3 = this.f$3;
        float f4 = this.f$4;
        float f5 = this.f$5;
        if (z) {
            return;
        }
        stackAnimationController.mPositioner.setRestingPosition(stackAnimationController.mStackPosition);
        stackAnimationController.springFirstBubbleWithStackFollowing(viewProperty, springForce, f2, f3 != null ? f3.floatValue() : Math.max(f4, Math.min(f5, f)), new Runnable[0]);
    }
}
