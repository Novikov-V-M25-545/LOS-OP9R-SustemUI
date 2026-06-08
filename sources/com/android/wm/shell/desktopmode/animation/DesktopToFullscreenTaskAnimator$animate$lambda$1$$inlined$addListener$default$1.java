package com.android.wm.shell.desktopmode.animation;

import android.animation.Animator;
import com.android.wm.shell.transition.Transitions;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopToFullscreenTaskAnimator$animate$lambda$1$$inlined$addListener$default$1 implements Animator.AnimatorListener {
    public /* synthetic */ Transitions.TransitionFinishCallback $finishCallback$inlined;
    public /* synthetic */ Function0 $onAnimationEnd$inlined;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Function0 function0 = this.$onAnimationEnd$inlined;
        if (function0 != null) {
            function0.invoke();
        }
        this.$finishCallback$inlined.onTransitionFinished(null);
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
