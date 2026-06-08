package com.android.wm.shell.bubbles.animation;

import android.animation.ValueAnimator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ExpandedViewAnimationControllerImpl$$ExternalSyntheticLambda1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ ExpandedViewAnimationControllerImpl f$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ExpandedViewAnimationControllerImpl expandedViewAnimationControllerImpl = this.f$0;
        expandedViewAnimationControllerImpl.getClass();
        expandedViewAnimationControllerImpl.setCollapsedAmount(((Integer) valueAnimator.getAnimatedValue()).intValue());
    }
}
