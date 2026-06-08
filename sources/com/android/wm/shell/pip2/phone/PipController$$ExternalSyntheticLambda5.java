package com.android.wm.shell.pip2.phone;

import android.graphics.Rect;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipController$$ExternalSyntheticLambda5 implements Runnable {
    public /* synthetic */ PipController f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ int f$2;

    @Override // java.lang.Runnable
    public final void run() {
        PipController pipController = this.f$0;
        boolean z = this.f$1;
        int i = this.f$2;
        PipBoundsState pipBoundsState = pipController.mPipBoundsState;
        PipDisplayLayoutState pipDisplayLayoutState = pipController.mPipDisplayLayoutState;
        if (z) {
            pipBoundsState.setNamedUnrestrictedKeepClearArea(0, new Rect(0, pipDisplayLayoutState.getDisplayBounds().bottom - i, pipDisplayLayoutState.getDisplayBounds().right, pipDisplayLayoutState.getDisplayBounds().bottom));
        } else {
            pipBoundsState.setNamedUnrestrictedKeepClearArea(0, null);
        }
        PipTouchHandler pipTouchHandler = pipController.mPipTouchHandler;
        pipTouchHandler.mIsShelfShowing = z;
        PipTouchHandler$$ExternalSyntheticLambda7 pipTouchHandler$$ExternalSyntheticLambda7 = pipTouchHandler.mMoveOnShelVisibilityChanged;
        pipTouchHandler.mShelfHeight = i;
        HandlerExecutor handlerExecutor = (HandlerExecutor) pipTouchHandler.mMainExecutor;
        handlerExecutor.removeCallbacks(pipTouchHandler$$ExternalSyntheticLambda7);
        handlerExecutor.executeDelayed(pipTouchHandler$$ExternalSyntheticLambda7, PipTouchHandler.PIP_KEEP_CLEAR_AREAS_DELAY);
    }
}
