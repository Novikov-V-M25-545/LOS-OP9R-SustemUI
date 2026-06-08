package com.android.systemui.accessibility;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MagnificationConnectionImpl$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ MagnificationConnectionImpl f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ float f$2;

    @Override // java.lang.Runnable
    public final void run() {
        MagnificationConnectionImpl magnificationConnectionImpl = this.f$0;
        int i = this.f$1;
        float f = this.f$2;
        WindowMagnificationController windowMagnificationController = (WindowMagnificationController) magnificationConnectionImpl.mMagnification.mWindowMagnificationControllerSupplier.get(i);
        if (windowMagnificationController == null || windowMagnificationController.mAnimationController.mValueAnimator.isRunning() || !windowMagnificationController.isActivated() || windowMagnificationController.mScale == f) {
            return;
        }
        windowMagnificationController.updateWindowMagnificationInternal(f);
        windowMagnificationController.mHandler.removeCallbacks(windowMagnificationController.mUpdateStateDescriptionRunnable);
        windowMagnificationController.mHandler.postDelayed(windowMagnificationController.mUpdateStateDescriptionRunnable, 100L);
    }
}
