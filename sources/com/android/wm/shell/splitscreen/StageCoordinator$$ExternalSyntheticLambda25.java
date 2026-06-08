package com.android.wm.shell.splitscreen;

import android.view.SurfaceControl;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.splitscreen.SplitScreenTransitions;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StageCoordinator$$ExternalSyntheticLambda25 implements SplitScreenTransitions.TransitionFinishedCallback {
    public /* synthetic */ StageCoordinator f$0;
    public /* synthetic */ int f$1;

    @Override // com.android.wm.shell.splitscreen.SplitScreenTransitions.TransitionFinishedCallback
    public final void onFinished(WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction) {
        StageCoordinator stageCoordinator = this.f$0;
        stageCoordinator.prepareExitSplitScreen(this.f$1, 0, windowContainerTransaction);
        stageCoordinator.logExit(0);
    }
}
