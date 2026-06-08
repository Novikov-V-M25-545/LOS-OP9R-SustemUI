package com.android.wm.shell.pip.phone;

import com.android.internal.util.function.TriConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipController$$ExternalSyntheticLambda4 implements TriConsumer {
    public /* synthetic */ PipController f$0;

    public final void accept(Object obj, Object obj2, Object obj3) {
        PipController pipController = this.f$0;
        PipTouchHandler pipTouchHandler = pipController.mTouchHandler;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int iIntValue = ((Integer) obj2).intValue();
        pipTouchHandler.mIsShelfShowing = zBooleanValue;
        pipTouchHandler.mShelfHeight = iIntValue;
        if (((Boolean) obj3).booleanValue()) {
            pipController.updateMovementBounds(pipController.mPipBoundsState.getBounds(), false, false, true, null);
        }
    }
}
