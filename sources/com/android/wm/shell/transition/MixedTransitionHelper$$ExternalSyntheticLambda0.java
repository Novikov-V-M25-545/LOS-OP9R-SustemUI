package com.android.wm.shell.transition;

import android.window.WindowContainerTransaction;
import com.android.wm.shell.splitscreen.StageCoordinator;
import com.android.wm.shell.transition.DefaultMixedHandler;
import com.android.wm.shell.transition.Transitions;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MixedTransitionHelper$$ExternalSyntheticLambda0 implements Transitions.TransitionFinishCallback {
    public /* synthetic */ DefaultMixedHandler.MixedTransition f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ StageCoordinator f$2;
    public /* synthetic */ Transitions.TransitionFinishCallback f$3;

    @Override // com.android.wm.shell.transition.Transitions.TransitionFinishCallback
    public final void onTransitionFinished(WindowContainerTransaction windowContainerTransaction) {
        DefaultMixedHandler.MixedTransition mixedTransition = this.f$0;
        boolean z = this.f$1;
        StageCoordinator stageCoordinator = this.f$2;
        Transitions.TransitionFinishCallback transitionFinishCallback = this.f$3;
        mixedTransition.mInFlightSubAnimations--;
        mixedTransition.joinFinishArgs(windowContainerTransaction);
        if (mixedTransition.mInFlightSubAnimations > 0) {
            return;
        }
        if (z) {
            stageCoordinator.onTransitionAnimationComplete();
        }
        transitionFinishCallback.onTransitionFinished(mixedTransition.mFinishWCT);
    }
}
