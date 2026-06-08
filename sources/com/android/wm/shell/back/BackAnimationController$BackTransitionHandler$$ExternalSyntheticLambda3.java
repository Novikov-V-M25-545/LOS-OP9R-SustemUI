package com.android.wm.shell.back;

import android.view.SurfaceControl;
import com.android.wm.shell.back.BackAnimationController;
import com.android.wm.shell.transition.Transitions;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BackAnimationController$BackTransitionHandler$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ BackAnimationController.BackTransitionHandler f$0;
    public /* synthetic */ SurfaceControl.Transaction f$1;
    public /* synthetic */ Transitions.TransitionFinishCallback f$2;

    @Override // java.lang.Runnable
    public final void run() {
        BackAnimationController.BackTransitionHandler backTransitionHandler = this.f$0;
        SurfaceControl.Transaction transaction = this.f$1;
        Transitions.TransitionFinishCallback transitionFinishCallback = this.f$2;
        transaction.apply();
        transitionFinishCallback.onTransitionFinished(null);
        backTransitionHandler.mCloseTransitionRequested = false;
    }
}
