package com.android.wm.shell.splitscreen;

import android.view.SurfaceControl;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.common.split.DividerView;
import com.android.wm.shell.splitscreen.SplitScreenTransitions;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StageCoordinator$$ExternalSyntheticLambda10 implements SplitScreenTransitions.TransitionFinishedCallback {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StageCoordinator f$0;

    public /* synthetic */ StageCoordinator$$ExternalSyntheticLambda10(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.wm.shell.splitscreen.SplitScreenTransitions.TransitionFinishedCallback
    public final void onFinished(WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction) {
        int i = this.$r8$classId;
        StageCoordinator stageCoordinator = this.f$0;
        switch (i) {
            case 0:
                DividerView dividerView = stageCoordinator.mSplitLayout.mSplitWindowManager.mDividerView;
                if (dividerView != null) {
                    dividerView.setInteractive(true, "onSplitResizeFinish", false);
                }
                stageCoordinator.mSplitLayout.populateTouchZones();
                break;
            default:
                stageCoordinator.mMainStage.mSplitDecorManager.release(transaction);
                stageCoordinator.mSideStage.mSplitDecorManager.release(transaction);
                windowContainerTransaction.setReparentLeafTaskIfRelaunch(stageCoordinator.mSplitMultiDisplayHelper.getDisplayRootTaskInfo().token, false);
                break;
        }
    }
}
