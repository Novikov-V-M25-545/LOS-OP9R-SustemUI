package com.android.wm.shell.transition;

import android.window.WindowContainerTransaction;
import com.android.wm.shell.transition.Transitions;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DefaultMixedTransition$$ExternalSyntheticLambda1 implements Transitions.TransitionFinishCallback {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DefaultMixedTransition f$0;
    public /* synthetic */ Transitions.TransitionFinishCallback f$1;

    public /* synthetic */ DefaultMixedTransition$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionFinishCallback
    public final void onTransitionFinished(WindowContainerTransaction windowContainerTransaction) {
        switch (this.$r8$classId) {
            case 0:
                DefaultMixedTransition defaultMixedTransition = this.f$0;
                Transitions.TransitionFinishCallback transitionFinishCallback = this.f$1;
                defaultMixedTransition.mInFlightSubAnimations--;
                defaultMixedTransition.joinFinishArgs(windowContainerTransaction);
                if (defaultMixedTransition.mInFlightSubAnimations <= 0) {
                    transitionFinishCallback.onTransitionFinished(defaultMixedTransition.mFinishWCT);
                    break;
                }
                break;
            case 1:
                DefaultMixedTransition defaultMixedTransition2 = this.f$0;
                Transitions.TransitionFinishCallback transitionFinishCallback2 = this.f$1;
                defaultMixedTransition2.mInFlightSubAnimations--;
                defaultMixedTransition2.joinFinishArgs(windowContainerTransaction);
                if (defaultMixedTransition2.mInFlightSubAnimations <= 0) {
                    transitionFinishCallback2.onTransitionFinished(defaultMixedTransition2.mFinishWCT);
                    break;
                }
                break;
            case 2:
                DefaultMixedTransition defaultMixedTransition3 = this.f$0;
                Transitions.TransitionFinishCallback transitionFinishCallback3 = this.f$1;
                defaultMixedTransition3.mInFlightSubAnimations--;
                defaultMixedTransition3.joinFinishArgs(windowContainerTransaction);
                if (defaultMixedTransition3.mInFlightSubAnimations <= 0) {
                    transitionFinishCallback3.onTransitionFinished(defaultMixedTransition3.mFinishWCT);
                    break;
                }
                break;
            default:
                DefaultMixedTransition defaultMixedTransition4 = this.f$0;
                Transitions.TransitionFinishCallback transitionFinishCallback4 = this.f$1;
                defaultMixedTransition4.mBubbleTransitions.getClass();
                int i = defaultMixedTransition4.mInFlightSubAnimations - 1;
                defaultMixedTransition4.mInFlightSubAnimations = i;
                if (i <= 0) {
                    transitionFinishCallback4.onTransitionFinished(windowContainerTransaction);
                    break;
                }
                break;
        }
    }
}
