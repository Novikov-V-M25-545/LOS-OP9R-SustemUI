package com.android.wm.shell.bubbles.animation;

import androidx.dynamicanimation.animation.DynamicAnimation;
import com.android.wm.shell.bubbles.BubbleStackView$$ExternalSyntheticLambda0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StackAnimationController$$ExternalSyntheticLambda1 implements DynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ StackAnimationController f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Runnable[] f$2;

    @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        StackAnimationController stackAnimationController = this.f$0;
        boolean z2 = this.f$1;
        Runnable[] runnableArr = this.f$2;
        if (!z2) {
            stackAnimationController.mPositioner.setRestingPosition(stackAnimationController.mStackPosition);
        }
        BubbleStackView$$ExternalSyntheticLambda0 bubbleStackView$$ExternalSyntheticLambda0 = stackAnimationController.mOnStackAnimationFinished;
        if (bubbleStackView$$ExternalSyntheticLambda0 != null) {
            bubbleStackView$$ExternalSyntheticLambda0.run();
        }
        for (Runnable runnable : runnableArr) {
            runnable.run();
        }
    }
}
