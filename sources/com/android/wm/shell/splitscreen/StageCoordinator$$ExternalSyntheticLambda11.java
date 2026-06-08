package com.android.wm.shell.splitscreen;

import android.window.WindowContainerTransaction;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.common.split.SplitDecorManager;
import com.android.wm.shell.common.split.SplitScreenUtils;
import com.android.wm.shell.common.split.TouchInterceptLayer;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StageCoordinator$$ExternalSyntheticLambda11 implements Consumer {
    public /* synthetic */ StageCoordinator f$0;
    public /* synthetic */ StageTaskListener f$1;
    public /* synthetic */ StageTaskListener f$2;
    public /* synthetic */ TouchInterceptLayer f$3;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        StageCoordinator stageCoordinator = this.f$0;
        StageTaskListener stageTaskListener = this.f$1;
        StageTaskListener stageTaskListener2 = this.f$2;
        TouchInterceptLayer touchInterceptLayer = this.f$3;
        stageCoordinator.getClass();
        SplitDecorManager splitDecorManager = stageTaskListener.mSplitDecorManager;
        SplitDecorManager splitDecorManager2 = stageTaskListener2.mSplitDecorManager;
        touchInterceptLayer.release();
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        stageCoordinator.setSideStagePosition(SplitScreenUtils.reverseSplitPosition(stageCoordinator.mSideStagePosition), windowContainerTransaction);
        SyncTransactionQueue syncTransactionQueue = stageCoordinator.mSyncQueue;
        syncTransactionQueue.queue(windowContainerTransaction);
        StageCoordinator$$ExternalSyntheticLambda2 stageCoordinator$$ExternalSyntheticLambda2 = new StageCoordinator$$ExternalSyntheticLambda2(1);
        stageCoordinator$$ExternalSyntheticLambda2.f$0 = stageCoordinator;
        stageCoordinator$$ExternalSyntheticLambda2.f$1 = splitDecorManager;
        stageCoordinator$$ExternalSyntheticLambda2.f$2 = splitDecorManager2;
        VarHandle.storeStoreFence();
        syncTransactionQueue.runInSync(stageCoordinator$$ExternalSyntheticLambda2);
    }
}
