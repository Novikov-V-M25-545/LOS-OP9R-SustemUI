package com.android.wm.shell.shared.animation;

import android.animation.Animator;
import android.content.Context;
import android.os.Handler;
import android.window.TransitionInfo;
import com.android.internal.jank.InteractionJankMonitor;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MinimizeAnimator$create$listener$1 implements Animator.AnimatorListener {
    public /* synthetic */ Handler $animationHandler;
    public /* synthetic */ TransitionInfo.Change $change;
    public /* synthetic */ Context $context;
    public /* synthetic */ InteractionJankMonitor $interactionJankMonitor;
    public /* synthetic */ Function1 $onAnimFinish;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.$interactionJankMonitor.cancel(109);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.$interactionJankMonitor.end(109);
        this.$onAnimFinish.invoke(animator);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.$interactionJankMonitor.begin(this.$change.getLeash(), this.$context, this.$animationHandler, 109);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }
}
