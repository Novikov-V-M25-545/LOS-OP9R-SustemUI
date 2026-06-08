package com.android.wm.shell.splitscreen;

import android.view.SurfaceControl;
import com.android.wm.shell.common.SurfaceUtils;
import com.android.wm.shell.common.SyncTransactionQueue;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StageTaskListener$$ExternalSyntheticLambda0 implements SyncTransactionQueue.TransactionRunnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StageTaskListener f$0;

    @Override // com.android.wm.shell.common.SyncTransactionQueue.TransactionRunnable
    public final void runWithTransaction(SurfaceControl.Transaction transaction) {
        int i = this.$r8$classId;
        StageTaskListener stageTaskListener = this.f$0;
        switch (i) {
            case 0:
                SurfaceControl surfaceControlMakeColorLayer = SurfaceUtils.makeColorLayer(stageTaskListener.mRootLeash, "Dim layer");
                transaction.setLayer(surfaceControlMakeColorLayer, Integer.MAX_VALUE).setColor(surfaceControlMakeColorLayer, new float[]{0.0f, 0.0f, 0.0f});
                stageTaskListener.mDimLayer = surfaceControlMakeColorLayer;
                break;
            default:
                transaction.remove(stageTaskListener.mDimLayer);
                stageTaskListener.mSplitDecorManager.release(transaction);
                break;
        }
    }
}
