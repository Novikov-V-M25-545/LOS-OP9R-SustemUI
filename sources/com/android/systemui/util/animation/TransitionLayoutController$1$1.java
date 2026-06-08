package com.android.systemui.util.animation;

import android.animation.ValueAnimator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TransitionLayoutController$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ TransitionLayoutController this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        TransitionLayoutController transitionLayoutController = this.this$0;
        if (transitionLayoutController.animationStartState == null || !transitionLayoutController.animator.isRunning()) {
            return;
        }
        TransitionViewState transitionViewState = transitionLayoutController.animationStartState;
        transitionViewState.getClass();
        TransitionViewState interpolatedState = transitionLayoutController.getInterpolatedState(transitionViewState, transitionLayoutController.state, transitionLayoutController.animator.getAnimatedFraction(), transitionLayoutController.currentState);
        transitionLayoutController.currentState = interpolatedState;
        transitionLayoutController.applyStateToLayout(interpolatedState);
    }
}
