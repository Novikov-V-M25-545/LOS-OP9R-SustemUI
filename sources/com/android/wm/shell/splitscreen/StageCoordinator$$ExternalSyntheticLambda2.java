package com.android.wm.shell.splitscreen;

import android.app.ActivityManager;
import android.graphics.Rect;
import android.view.SurfaceControl;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.common.split.SplitDecorManager;
import com.android.wm.shell.common.split.SplitLayout;
import com.android.wm.shell.common.split.SplitState;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StageCoordinator$$ExternalSyntheticLambda2 implements SyncTransactionQueue.TransactionRunnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StageCoordinator f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ StageCoordinator$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.wm.shell.common.SyncTransactionQueue.TransactionRunnable
    public final void runWithTransaction(SurfaceControl.Transaction transaction) {
        switch (this.$r8$classId) {
            case 0:
                StageCoordinator stageCoordinator = this.f$0;
                StageTaskListener stageTaskListener = (StageTaskListener) this.f$1;
                ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) this.f$2;
                StageTaskListener stageTaskListener2 = stageCoordinator.mMainStage;
                SurfaceControl.Transaction windowCrop = transaction.setWindowCrop(stageTaskListener2.mRootLeash, null);
                StageTaskListener stageTaskListener3 = stageCoordinator.mSideStage;
                windowCrop.setWindowCrop(stageTaskListener3.mRootLeash, null);
                transaction.hide(stageTaskListener2.mDimLayer).hide(stageTaskListener3.mDimLayer);
                stageCoordinator.setDividerVisibility(transaction, false);
                if (stageTaskListener != null) {
                    StageCoordinator$$ExternalSyntheticLambda17 stageCoordinator$$ExternalSyntheticLambda17 = new StageCoordinator$$ExternalSyntheticLambda17();
                    stageCoordinator$$ExternalSyntheticLambda17.f$0 = stageCoordinator;
                    stageCoordinator$$ExternalSyntheticLambda17.f$1 = stageTaskListener;
                    stageCoordinator$$ExternalSyntheticLambda17.f$2 = runningTaskInfo;
                    VarHandle.storeStoreFence();
                    SplitDecorManager splitDecorManager = stageTaskListener.mSplitDecorManager;
                    if (splitDecorManager == null) {
                        stageCoordinator$$ExternalSyntheticLambda17.run();
                    } else {
                        splitDecorManager.fadeOutDecor(stageCoordinator$$ExternalSyntheticLambda17, false);
                    }
                } else {
                    SurfaceControl surfaceControl = stageTaskListener3.mRootLeash;
                    Rect rect = stageCoordinator.mTempRect1;
                    transaction.setPosition(surfaceControl, rect.left, rect.right);
                }
                break;
            default:
                StageCoordinator stageCoordinator2 = this.f$0;
                SplitDecorManager splitDecorManager2 = (SplitDecorManager) this.f$1;
                SplitDecorManager splitDecorManager3 = (SplitDecorManager) this.f$2;
                SplitLayout splitLayout = stageCoordinator2.mSplitLayout;
                splitLayout.mSplitState.set(splitLayout.calculateCurrentSnapPosition());
                stageCoordinator2.updateSurfaceBounds(stageCoordinator2.mSplitLayout, transaction, false);
                stageCoordinator2.mSplitLayout.populateTouchZones();
                stageCoordinator2.notifySplitAnimationStatus(false);
                SplitState splitState = stageCoordinator2.mSplitState;
                if (splitState.currentStateHasOffscreenApps()) {
                    int i = splitState.mState;
                    if (i == -1 || i == 10 || i == 100) {
                        i = -1;
                    }
                    if (i == 3) {
                        stageCoordinator2.grantFocusToPosition(true);
                    } else if (i == 4) {
                        stageCoordinator2.grantFocusToPosition(false);
                    }
                }
                splitDecorManager2.fadeOutVeilAndCleanUp(transaction);
                splitDecorManager3.fadeOutVeilAndCleanUp(transaction);
                break;
        }
    }
}
