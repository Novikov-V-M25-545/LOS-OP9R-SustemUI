package com.android.wm.shell.splitscreen;

import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.common.split.SplitLayout;
import com.android.wm.shell.splitscreen.SplitScreenTransitions;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StageCoordinator$$ExternalSyntheticLambda26 implements SplitScreenTransitions.TransitionFinishedCallback {
    public /* synthetic */ StageCoordinator f$0;
    public /* synthetic */ SplitScreenTransitions.EnterSession f$1;
    public /* synthetic */ WindowContainerTransaction f$10;
    public /* synthetic */ TransitionInfo.Change f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ StageTaskListener f$4;
    public /* synthetic */ Set f$5;
    public /* synthetic */ TransitionInfo.Change f$6;
    public /* synthetic */ boolean f$7;
    public /* synthetic */ StageTaskListener f$8;
    public /* synthetic */ Set f$9;

    @Override // com.android.wm.shell.splitscreen.SplitScreenTransitions.TransitionFinishedCallback
    public final void onFinished(WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction) {
        StageCoordinator stageCoordinator = this.f$0;
        SplitScreenTransitions.EnterSession enterSession = this.f$1;
        TransitionInfo.Change change = this.f$2;
        boolean z = this.f$3;
        StageTaskListener stageTaskListener = this.f$4;
        Set set = this.f$5;
        TransitionInfo.Change change2 = this.f$6;
        boolean z2 = this.f$7;
        StageTaskListener stageTaskListener2 = this.f$8;
        Set set2 = this.f$9;
        WindowContainerTransaction windowContainerTransaction2 = this.f$10;
        boolean z3 = enterSession.mResizeAnim;
        int i = enterSession.mEnteringPosition;
        if (!z3) {
            stageCoordinator.notifySplitAnimationStatus(false);
        }
        if (change != null) {
            if (z) {
                stageTaskListener.evictInvisibleChildren(windowContainerTransaction);
            } else {
                stageTaskListener.evictOtherChildren(windowContainerTransaction, set);
            }
        }
        if (change2 != null) {
            if (z2) {
                stageTaskListener2.evictInvisibleChildren(windowContainerTransaction);
            } else {
                stageTaskListener2.evictOtherChildren(windowContainerTransaction, set2);
            }
        }
        if (!windowContainerTransaction2.isEmpty()) {
            windowContainerTransaction.merge(windowContainerTransaction2, true);
        }
        if (enterSession.mResizeAnim) {
            stageCoordinator.mShowDecorImmediately = true;
            if (i == 3 || i == 4) {
                stageCoordinator.mSplitLayout.flingDividerToOtherSide(i);
            } else {
                SplitLayout splitLayout = stageCoordinator.mSplitLayout;
                StageCoordinator$$ExternalSyntheticLambda7 stageCoordinator$$ExternalSyntheticLambda7 = new StageCoordinator$$ExternalSyntheticLambda7(1);
                stageCoordinator$$ExternalSyntheticLambda7.f$0 = stageCoordinator;
                VarHandle.storeStoreFence();
                splitLayout.flingDividerToCenter(stageCoordinator$$ExternalSyntheticLambda7);
            }
        }
        windowContainerTransaction.setReparentLeafTaskIfRelaunch(stageCoordinator.mSplitMultiDisplayHelper.getDisplayRootTaskInfo().token, false);
        Optional optional = stageCoordinator.mWindowDecorViewModel;
        StageCoordinator$$ExternalSyntheticLambda29 stageCoordinator$$ExternalSyntheticLambda29 = new StageCoordinator$$ExternalSyntheticLambda29();
        stageCoordinator$$ExternalSyntheticLambda29.f$0 = change;
        stageCoordinator$$ExternalSyntheticLambda29.f$1 = change2;
        VarHandle.storeStoreFence();
        optional.ifPresent(stageCoordinator$$ExternalSyntheticLambda29);
        stageCoordinator.mPausingTasks.clear();
        if (i == 3) {
            stageCoordinator.grantFocusToPosition(true);
        } else {
            if (i != 4) {
                return;
            }
            stageCoordinator.grantFocusToPosition(false);
        }
    }
}
