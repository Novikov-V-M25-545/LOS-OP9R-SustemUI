package com.android.wm.shell.desktopmode.compatui;

import android.animation.Animator;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.desktopmode.compatui.SystemModalsTransitionHandler;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SystemModalsTransitionHandler$animateSystemModal$$inlined$addListener$default$1 implements Animator.AnimatorListener {
    public /* synthetic */ Transitions.TransitionFinishCallback $finishCallback$inlined;
    public /* synthetic */ SystemModalsTransitionHandler this$0;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ShellExecutor shellExecutor = this.this$0.mainExecutor;
        Transitions.TransitionFinishCallback transitionFinishCallback = this.$finishCallback$inlined;
        SystemModalsTransitionHandler.AnonymousClass1 anonymousClass1 = new SystemModalsTransitionHandler.AnonymousClass1(1);
        anonymousClass1.this$0 = transitionFinishCallback;
        VarHandle.storeStoreFence();
        ((HandlerExecutor) shellExecutor).execute(anonymousClass1);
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
