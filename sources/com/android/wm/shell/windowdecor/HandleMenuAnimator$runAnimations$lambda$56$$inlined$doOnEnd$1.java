package com.android.wm.shell.windowdecor;

import android.animation.Animator;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HandleMenuAnimator$runAnimations$lambda$56$$inlined$doOnEnd$1 implements Animator.AnimatorListener {
    public /* synthetic */ Function0 $after$inlined;
    public /* synthetic */ HandleMenuAnimator this$0;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Function0 function0 = this.$after$inlined;
        if (function0 != null) {
            function0.invoke();
        }
        this.this$0.runningAnimation = null;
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
