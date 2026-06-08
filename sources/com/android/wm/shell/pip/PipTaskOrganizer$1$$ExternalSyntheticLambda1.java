package com.android.wm.shell.pip;

import android.view.SurfaceControl;
import com.android.wm.shell.pip.phone.PipResizeGestureHandler$$ExternalSyntheticLambda2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipTaskOrganizer$1$$ExternalSyntheticLambda1 implements SurfaceControl.TransactionCommittedListener {
    public /* synthetic */ PipTaskOrganizer f$0;

    @Override // android.view.SurfaceControl.TransactionCommittedListener
    public final void onTransactionCommitted() {
        PipTaskOrganizer pipTaskOrganizer = this.f$0;
        int i = PipTaskOrganizer.EXTRA_CONTENT_OVERLAY_FADE_OUT_DELAY_MS;
        PipResizeGestureHandler$$ExternalSyntheticLambda2 pipResizeGestureHandler$$ExternalSyntheticLambda2 = pipTaskOrganizer.mPipFinishResizeWCTRunnable;
        if (pipResizeGestureHandler$$ExternalSyntheticLambda2 != null) {
            pipResizeGestureHandler$$ExternalSyntheticLambda2.run();
            pipTaskOrganizer.mPipFinishResizeWCTRunnable = null;
        }
    }
}
