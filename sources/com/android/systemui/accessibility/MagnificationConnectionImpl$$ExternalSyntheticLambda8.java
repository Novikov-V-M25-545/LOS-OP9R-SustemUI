package com.android.systemui.accessibility;

import android.view.accessibility.IRemoteMagnificationAnimationCallback;
import com.android.systemui.accessibility.WindowMagnificationAnimationController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MagnificationConnectionImpl$$ExternalSyntheticLambda8 implements Runnable {
    public /* synthetic */ MagnificationConnectionImpl f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ IRemoteMagnificationAnimationCallback f$2;

    @Override // java.lang.Runnable
    public final void run() {
        MagnificationConnectionImpl magnificationConnectionImpl = this.f$0;
        int i = this.f$1;
        IRemoteMagnificationAnimationCallback iRemoteMagnificationAnimationCallback = this.f$2;
        WindowMagnificationController windowMagnificationController = (WindowMagnificationController) magnificationConnectionImpl.mMagnification.mWindowMagnificationControllerSupplier.get(i);
        if (windowMagnificationController != null) {
            WindowMagnificationAnimationController windowMagnificationAnimationController = windowMagnificationController.mAnimationController;
            if (windowMagnificationAnimationController.mController == null) {
                return;
            }
            windowMagnificationAnimationController.sendAnimationCallback(false);
            if (iRemoteMagnificationAnimationCallback == null) {
                int i2 = windowMagnificationAnimationController.mState;
                if (i2 == 3 || i2 == 2) {
                    windowMagnificationAnimationController.mValueAnimator.cancel();
                }
                windowMagnificationAnimationController.mController.deleteWindowMagnification$1();
                windowMagnificationAnimationController.updateState();
                return;
            }
            windowMagnificationAnimationController.mAnimationCallback = iRemoteMagnificationAnimationCallback;
            int i3 = windowMagnificationAnimationController.mState;
            if (i3 == 0 || i3 == 2) {
                if (i3 == 0) {
                    windowMagnificationAnimationController.sendAnimationCallback(true);
                }
            } else {
                windowMagnificationAnimationController.mStartSpec.set(1.0f, Float.NaN, Float.NaN);
                WindowMagnificationAnimationController.AnimationSpec animationSpec = windowMagnificationAnimationController.mEndSpec;
                WindowMagnificationController windowMagnificationController2 = windowMagnificationAnimationController.mController;
                animationSpec.set(windowMagnificationController2.isActivated() ? windowMagnificationController2.mScale : Float.NaN, Float.NaN, Float.NaN);
                windowMagnificationAnimationController.mValueAnimator.reverse();
                windowMagnificationAnimationController.setState(2);
            }
        }
    }
}
