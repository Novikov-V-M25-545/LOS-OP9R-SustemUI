package com.android.wm.shell.pip;

import android.graphics.Rect;
import android.view.SurfaceControl;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.pip.phone.PipResizeGestureHandler$$ExternalSyntheticLambda2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipTaskOrganizer$$ExternalSyntheticLambda7 implements SyncTransactionQueue.TransactionRunnable {
    public /* synthetic */ PipTaskOrganizer f$0;
    public /* synthetic */ SurfaceControl f$1;
    public /* synthetic */ Rect f$2;
    public /* synthetic */ Rect f$3;

    @Override // com.android.wm.shell.common.SyncTransactionQueue.TransactionRunnable
    public final void runWithTransaction(SurfaceControl.Transaction transaction) {
        PipTaskOrganizer pipTaskOrganizer = this.f$0;
        SurfaceControl surfaceControl = this.f$1;
        Rect rect = this.f$2;
        Rect rect2 = this.f$3;
        PipResizeGestureHandler$$ExternalSyntheticLambda2 pipResizeGestureHandler$$ExternalSyntheticLambda2 = pipTaskOrganizer.mPipFinishResizeWCTRunnable;
        if (pipResizeGestureHandler$$ExternalSyntheticLambda2 != null) {
            pipResizeGestureHandler$$ExternalSyntheticLambda2.run();
            pipTaskOrganizer.mPipFinishResizeWCTRunnable = null;
        }
        PipSurfaceTransactionHelper pipSurfaceTransactionHelper = pipTaskOrganizer.mSurfaceTransactionHelper;
        pipSurfaceTransactionHelper.mTmpDestinationRectF.set(rect2);
        pipSurfaceTransactionHelper.scale(transaction, surfaceControl, rect, pipSurfaceTransactionHelper.mTmpDestinationRectF, 0.0f, true);
        pipTaskOrganizer.fadeOutAndRemoveOverlay(surfaceControl, false);
    }
}
