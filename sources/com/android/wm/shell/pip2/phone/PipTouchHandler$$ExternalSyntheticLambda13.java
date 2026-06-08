package com.android.wm.shell.pip2.phone;

import com.android.wm.shell.common.pip.PipBoundsState;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipTouchHandler$$ExternalSyntheticLambda13 implements Runnable {
    public /* synthetic */ PipTouchHandler f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.lang.Runnable
    public final void run() {
        PipTouchHandler pipTouchHandler = this.f$0;
        boolean z = this.f$1;
        PipBoundsState pipBoundsState = pipTouchHandler.mPipBoundsState;
        if (z && pipBoundsState.mMotionBoundsState.isInMotion()) {
            return;
        }
        int i = pipBoundsState.mMovementBounds.bottom - pipBoundsState.getBounds().top;
        boolean z2 = pipBoundsState.mHasUserMovedPip || pipBoundsState.mHasUserResizedPip;
        if (!z && !z2) {
            i = pipTouchHandler.mPipBoundsAlgorithm.getEntryDestinationBounds().top - pipBoundsState.getBounds().top;
        }
        if ((!z || i >= 0) && (z || z2)) {
            return;
        }
        pipTouchHandler.mMotionHelper.animateToOffset(i, pipBoundsState.getBounds());
    }
}
