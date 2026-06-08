package com.android.wm.shell.splitscreen;

import android.app.ActivityManager;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.common.split.SplitScreenUtils;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StageCoordinator$$ExternalSyntheticLambda17 implements Runnable {
    public /* synthetic */ StageCoordinator f$0;
    public /* synthetic */ StageTaskListener f$1;
    public /* synthetic */ ActivityManager.RunningTaskInfo f$2;

    @Override // java.lang.Runnable
    public final void run() {
        StageCoordinator stageCoordinator = this.f$0;
        StageTaskListener stageTaskListener = this.f$1;
        ActivityManager.RunningTaskInfo runningTaskInfo = this.f$2;
        SyncTransactionQueue syncTransactionQueue = stageCoordinator.mSyncQueue;
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        stageCoordinator.mIsExiting = false;
        stageCoordinator.deactivateSplit(stageTaskListener.mId, windowContainerTransaction);
        StageTaskListener stageTaskListener2 = stageCoordinator.mSideStage;
        stageTaskListener2.removeAllTasks(windowContainerTransaction, stageTaskListener == stageTaskListener2, SplitScreenUtils.getNewParentTokenForStage(stageTaskListener2, stageCoordinator.mRootTDAOrganizer));
        windowContainerTransaction.reorder(runningTaskInfo.token, false);
        stageCoordinator.setRootForceTranslucent(windowContainerTransaction, true);
        windowContainerTransaction.setBounds(stageTaskListener2.mRootTaskInfo.token, stageCoordinator.mTempRect1);
        syncTransactionQueue.queue(windowContainerTransaction);
        StageCoordinator$$ExternalSyntheticLambda1 stageCoordinator$$ExternalSyntheticLambda1 = new StageCoordinator$$ExternalSyntheticLambda1(1);
        stageCoordinator$$ExternalSyntheticLambda1.f$0 = stageCoordinator;
        VarHandle.storeStoreFence();
        syncTransactionQueue.runInSync(stageCoordinator$$ExternalSyntheticLambda1);
        stageCoordinator.onTransitionAnimationComplete();
    }
}
