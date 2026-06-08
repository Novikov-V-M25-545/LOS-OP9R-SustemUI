package com.android.systemui.accessibility;

import android.view.SurfaceControl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FullscreenMagnificationController$$ExternalSyntheticLambda2 implements SurfaceControl.TransactionCommittedListener {
    public /* synthetic */ FullscreenMagnificationController f$0;

    @Override // android.view.SurfaceControl.TransactionCommittedListener
    public final void onTransactionCommitted() {
        FullscreenMagnificationController fullscreenMagnificationController = this.f$0;
        boolean z = FullscreenMagnificationController.DEBUG;
        if (fullscreenMagnificationController.getState() == 2) {
            fullscreenMagnificationController.mShowBorderRunnable.run();
        }
    }
}
