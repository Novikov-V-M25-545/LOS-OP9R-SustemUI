package com.android.wm.shell.transition;

import android.window.WindowContainerTransaction;
import com.android.wm.shell.transition.DefaultMixedHandler;
import com.android.wm.shell.transition.Transitions;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DefaultMixedHandler$$ExternalSyntheticLambda4 implements Transitions.TransitionFinishCallback {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DefaultMixedHandler f$0;
    public /* synthetic */ DefaultMixedHandler.MixedTransition f$1;
    public /* synthetic */ Transitions.TransitionFinishCallback f$2;

    public /* synthetic */ DefaultMixedHandler$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionFinishCallback
    public final void onTransitionFinished(WindowContainerTransaction windowContainerTransaction) {
        switch (this.$r8$classId) {
            case 0:
                DefaultMixedHandler defaultMixedHandler = this.f$0;
                DefaultMixedTransition defaultMixedTransition = (DefaultMixedTransition) this.f$1;
                Transitions.TransitionFinishCallback transitionFinishCallback = this.f$2;
                defaultMixedHandler.getClass();
                defaultMixedTransition.mInFlightSubAnimations--;
                defaultMixedTransition.joinFinishArgs(windowContainerTransaction);
                if (defaultMixedTransition.mInFlightSubAnimations <= 0) {
                    defaultMixedHandler.mActiveTransitions.remove(defaultMixedTransition);
                    transitionFinishCallback.onTransitionFinished(defaultMixedTransition.mFinishWCT);
                    break;
                }
                break;
            case 1:
                DefaultMixedHandler defaultMixedHandler2 = this.f$0;
                DefaultMixedTransition defaultMixedTransition2 = (DefaultMixedTransition) this.f$1;
                Transitions.TransitionFinishCallback transitionFinishCallback2 = this.f$2;
                defaultMixedHandler2.mActiveTransitions.remove(defaultMixedTransition2);
                transitionFinishCallback2.onTransitionFinished(windowContainerTransaction);
                break;
            case 2:
                DefaultMixedHandler defaultMixedHandler3 = this.f$0;
                DefaultMixedTransition defaultMixedTransition3 = (DefaultMixedTransition) this.f$1;
                Transitions.TransitionFinishCallback transitionFinishCallback3 = this.f$2;
                defaultMixedHandler3.getClass();
                defaultMixedTransition3.mInFlightSubAnimations--;
                defaultMixedTransition3.joinFinishArgs(windowContainerTransaction);
                if (defaultMixedTransition3.mInFlightSubAnimations <= 0) {
                    defaultMixedHandler3.mActiveTransitions.remove(defaultMixedTransition3);
                    transitionFinishCallback3.onTransitionFinished(defaultMixedTransition3.mFinishWCT);
                    break;
                }
                break;
            case 3:
                DefaultMixedHandler defaultMixedHandler4 = this.f$0;
                DefaultMixedTransition defaultMixedTransition4 = (DefaultMixedTransition) this.f$1;
                Transitions.TransitionFinishCallback transitionFinishCallback4 = this.f$2;
                defaultMixedHandler4.mActiveTransitions.remove(defaultMixedTransition4);
                transitionFinishCallback4.onTransitionFinished(windowContainerTransaction);
                break;
            default:
                DefaultMixedHandler defaultMixedHandler5 = this.f$0;
                DefaultMixedHandler.MixedTransition mixedTransition = this.f$1;
                Transitions.TransitionFinishCallback transitionFinishCallback5 = this.f$2;
                defaultMixedHandler5.mActiveTransitions.remove(mixedTransition);
                transitionFinishCallback5.onTransitionFinished(windowContainerTransaction);
                break;
        }
    }
}
