package com.android.systemui.accessibility;

import android.R;
import android.view.accessibility.IRemoteMagnificationAnimationCallback;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MagnificationConnectionImpl$$ExternalSyntheticLambda5 implements Runnable {
    public /* synthetic */ MagnificationConnectionImpl f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ float f$3;
    public /* synthetic */ IRemoteMagnificationAnimationCallback f$4;

    @Override // java.lang.Runnable
    public final void run() {
        MagnificationConnectionImpl magnificationConnectionImpl = this.f$0;
        int i = this.f$1;
        float f = this.f$2;
        float f2 = this.f$3;
        IRemoteMagnificationAnimationCallback iRemoteMagnificationAnimationCallback = this.f$4;
        WindowMagnificationController windowMagnificationController = (WindowMagnificationController) magnificationConnectionImpl.mMagnification.mWindowMagnificationControllerSupplier.get(i);
        if (windowMagnificationController == null || windowMagnificationController.mMirrorSurfaceView == null) {
            return;
        }
        WindowMagnificationAnimationController windowMagnificationAnimationController = windowMagnificationController.mAnimationController;
        int i2 = windowMagnificationAnimationController.mState;
        if (i2 == 1) {
            windowMagnificationAnimationController.mValueAnimator.setDuration(windowMagnificationAnimationController.mContext.getResources().getInteger(R.integer.config_shortAnimTime));
            windowMagnificationAnimationController.enableWindowMagnification(Float.NaN, f, f2, Float.NaN, Float.NaN, iRemoteMagnificationAnimationCallback);
        } else if (i2 == 3) {
            windowMagnificationAnimationController.sendAnimationCallback(false);
            windowMagnificationAnimationController.mAnimationCallback = iRemoteMagnificationAnimationCallback;
            windowMagnificationAnimationController.mValueAnimator.setDuration(windowMagnificationAnimationController.mContext.getResources().getInteger(R.integer.config_shortAnimTime));
            windowMagnificationAnimationController.setupEnableAnimationSpecs(Float.NaN, f, f2);
        }
    }
}
