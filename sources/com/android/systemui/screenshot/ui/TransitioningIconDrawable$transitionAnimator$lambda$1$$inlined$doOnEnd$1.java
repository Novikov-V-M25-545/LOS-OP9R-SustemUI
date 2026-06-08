package com.android.systemui.screenshot.ui;

import android.animation.Animator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TransitioningIconDrawable$transitionAnimator$lambda$1$$inlined$doOnEnd$1 implements Animator.AnimatorListener {
    public /* synthetic */ TransitioningIconDrawable this$0;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        TransitioningIconDrawable transitioningIconDrawable = this.this$0;
        transitioningIconDrawable.drawable = transitioningIconDrawable.enteringDrawable;
        transitioningIconDrawable.enteringDrawable = null;
        transitioningIconDrawable.invalidateSelf();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
