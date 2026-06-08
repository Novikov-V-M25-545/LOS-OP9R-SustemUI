package com.android.wm.shell.transition;

import android.window.WindowContainerTransaction;
import com.android.wm.shell.transition.Transitions;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RecentsMixedTransition$$ExternalSyntheticLambda0 implements Transitions.TransitionFinishCallback {
    public /* synthetic */ RecentsMixedTransition f$0;
    public /* synthetic */ DefaultMixedHandler$$ExternalSyntheticLambda4 f$1;

    @Override // com.android.wm.shell.transition.Transitions.TransitionFinishCallback
    public final void onTransitionFinished(WindowContainerTransaction windowContainerTransaction) {
        RecentsMixedTransition recentsMixedTransition = this.f$0;
        DefaultMixedHandler$$ExternalSyntheticLambda4 defaultMixedHandler$$ExternalSyntheticLambda4 = this.f$1;
        int i = recentsMixedTransition.mInFlightSubAnimations - 1;
        recentsMixedTransition.mInFlightSubAnimations = i;
        if (i == 0) {
            defaultMixedHandler$$ExternalSyntheticLambda4.onTransitionFinished(windowContainerTransaction);
        }
    }
}
