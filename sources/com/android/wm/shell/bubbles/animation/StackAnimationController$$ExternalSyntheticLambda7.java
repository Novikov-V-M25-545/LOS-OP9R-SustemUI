package com.android.wm.shell.bubbles.animation;

import androidx.dynamicanimation.animation.DynamicAnimation;
import com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StackAnimationController$$ExternalSyntheticLambda7 implements PhysicsAnimationLayout.PhysicsAnimationController.ChildAnimationConfigurator {
    public /* synthetic */ StackAnimationController f$0;
    public /* synthetic */ float f$1;

    @Override // com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout.PhysicsAnimationController.ChildAnimationConfigurator
    public final void configureAnimationForChildAtIndex(int i, PhysicsAnimationLayout.PhysicsPropertyAnimator physicsPropertyAnimator) {
        StackAnimationController stackAnimationController = this.f$0;
        float f = this.f$1;
        stackAnimationController.getClass();
        physicsPropertyAnimator.property(DynamicAnimation.SCALE_X, 0.0f, new Runnable[0]);
        physicsPropertyAnimator.property(DynamicAnimation.SCALE_Y, 0.0f, new Runnable[0]);
        physicsPropertyAnimator.property(DynamicAnimation.ALPHA, 0.0f, new Runnable[0]);
        physicsPropertyAnimator.translationY(stackAnimationController.mLayout.getChildAt(i).getTranslationY() + f, new Runnable[0]);
        physicsPropertyAnimator.mStiffness = 10000.0f;
    }
}
