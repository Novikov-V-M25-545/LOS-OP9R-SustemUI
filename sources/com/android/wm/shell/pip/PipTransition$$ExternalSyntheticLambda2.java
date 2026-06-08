package com.android.wm.shell.pip;

import android.app.TaskInfo;
import android.graphics.Rect;
import android.view.SurfaceControl;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.pip.PipAnimationController;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.transition.Transitions;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipTransition$$ExternalSyntheticLambda2 implements Transitions.TransitionFinishCallback {
    public /* synthetic */ PipTransition f$0;
    public /* synthetic */ TaskInfo f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ WindowContainerToken f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ SurfaceControl.Transaction f$5;
    public /* synthetic */ SurfaceControl f$6;
    public /* synthetic */ Transitions.TransitionFinishCallback f$7;

    @Override // com.android.wm.shell.transition.Transitions.TransitionFinishCallback
    public final void onTransitionFinished(WindowContainerTransaction windowContainerTransaction) {
        PipTransition pipTransition = this.f$0;
        TaskInfo taskInfo = this.f$1;
        boolean z = this.f$2;
        WindowContainerToken windowContainerToken = this.f$3;
        boolean z2 = this.f$4;
        SurfaceControl.Transaction transaction = this.f$5;
        SurfaceControl surfaceControl = this.f$6;
        Transitions.TransitionFinishCallback transitionFinishCallback = this.f$7;
        PipAnimationController pipAnimationController = pipTransition.mPipAnimationController;
        pipTransition.mPipOrganizer.onExitPipFinished(taskInfo);
        if (!Transitions.SHELL_TRANSITIONS_ROTATION) {
            if (!z && ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 6254160326658898692L, 0, "PipTransition");
            }
            if (windowContainerTransaction == null) {
                windowContainerTransaction = new WindowContainerTransaction();
            }
            windowContainerTransaction.setBounds(windowContainerToken, (Rect) null);
            PipTaskOrganizer pipTaskOrganizer = pipTransition.mPipOrganizer;
            windowContainerTransaction.setWindowingMode(pipTaskOrganizer.mToken, pipTaskOrganizer.getOutPipWindowingMode());
            windowContainerTransaction.setActivityWindowingMode(pipTaskOrganizer.mToken, 0);
        }
        if (z2) {
            PipAnimationController.PipTransitionAnimator pipTransitionAnimator = pipAnimationController.mCurrentAnimator;
            if (pipTransitionAnimator != null && pipTransitionAnimator.isRunning()) {
                pipAnimationController.mCurrentAnimator.end();
            }
            pipAnimationController.mCurrentAnimator = null;
            transaction.remove(surfaceControl);
        }
        if (pipTransition.mFixedRotationState == 2) {
            transitionFinishCallback.onTransitionFinished(windowContainerTransaction);
        } else {
            pipTransition.mCleanupTransition = pipTransition.mTransitions.startTransition(1019, windowContainerTransaction, pipTransition);
            transitionFinishCallback.onTransitionFinished(null);
        }
    }
}
