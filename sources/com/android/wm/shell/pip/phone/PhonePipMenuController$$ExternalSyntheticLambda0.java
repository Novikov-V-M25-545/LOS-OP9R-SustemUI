package com.android.wm.shell.pip.phone;

import com.android.wm.shell.pip.phone.PipTouchHandler;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PhonePipMenuController$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ int f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Runnable f$2;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int rotation;
        int i = this.f$0;
        boolean z = this.f$1;
        Runnable runnable = this.f$2;
        PipTouchHandler pipTouchHandler = ((PipTouchHandler.PipMenuListener) obj).this$0;
        int i2 = pipTouchHandler.mMenuState;
        if (i2 != i || z) {
            if (i == 1 && i2 != 1) {
                if (z) {
                    pipTouchHandler.animateToNormalSize(runnable);
                }
            } else if (i == 0 && i2 == 1) {
                if (!z || pipTouchHandler.mPipResizeGestureHandler.mAllowGesture) {
                    pipTouchHandler.mSavedSnapFraction = -1.0f;
                    return;
                }
                if (pipTouchHandler.mDeferResizeToNormalBoundsUntilRotation == -1 && pipTouchHandler.mDisplayRotation != (rotation = pipTouchHandler.mContext.getDisplay().getRotation())) {
                    pipTouchHandler.mDeferResizeToNormalBoundsUntilRotation = rotation;
                }
                if (pipTouchHandler.mDeferResizeToNormalBoundsUntilRotation == -1) {
                    pipTouchHandler.animateToUnexpandedState(pipTouchHandler.mPipResizeGestureHandler.mUserResizeBounds);
                }
            }
        }
    }
}
