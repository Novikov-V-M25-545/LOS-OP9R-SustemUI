package com.android.wm.shell.bubbles.animation;

import android.view.View;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringAnimation;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PhysicsAnimationLayout$$ExternalSyntheticLambda1 implements DynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ PhysicsAnimationLayout f$0;
    public /* synthetic */ View f$1;
    public /* synthetic */ DynamicAnimation.ViewProperty f$2;

    @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(DynamicAnimation dynamicAnimation, float f, float f2) {
        SpringAnimation springAnimationFromView;
        PhysicsAnimationLayout physicsAnimationLayout = this.f$0;
        View view = this.f$1;
        DynamicAnimation.ViewProperty viewProperty = this.f$2;
        int iIndexOfChild = physicsAnimationLayout.indexOfChild(view);
        int nextAnimationInChain = physicsAnimationLayout.mController.getNextAnimationInChain(viewProperty, iIndexOfChild);
        if (nextAnimationInChain == -1 || iIndexOfChild < 0) {
            return;
        }
        float offsetForChainedPropertyAnimation = physicsAnimationLayout.mController.getOffsetForChainedPropertyAnimation(viewProperty, nextAnimationInChain);
        if (nextAnimationInChain >= physicsAnimationLayout.getChildCount() || (springAnimationFromView = PhysicsAnimationLayout.getSpringAnimationFromView(viewProperty, physicsAnimationLayout.getChildAt(nextAnimationInChain))) == null) {
            return;
        }
        springAnimationFromView.animateToFinalPosition(f + offsetForChainedPropertyAnimation);
    }
}
