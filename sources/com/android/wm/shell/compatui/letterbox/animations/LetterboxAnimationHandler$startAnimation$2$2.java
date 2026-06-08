package com.android.wm.shell.compatui.letterbox.animations;

import android.animation.Animator;
import android.view.SurfaceControl;
import com.android.wm.shell.transition.Transitions;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LetterboxAnimationHandler$startAnimation$2$2 implements Animator.AnimatorListener {
    public /* synthetic */ Transitions.TransitionFinishCallback $finishCallback;
    public /* synthetic */ SurfaceControl.Transaction $finishTransaction;
    public /* synthetic */ LetterboxAnimationHandler this$0;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.$finishTransaction.apply();
        this.$finishCallback.onTransitionFinished(null);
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
