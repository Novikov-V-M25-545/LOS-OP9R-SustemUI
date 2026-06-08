package com.android.systemui.accessibility;

import android.view.accessibility.IRemoteMagnificationAnimationCallback;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MagnificationConnectionImpl$$ExternalSyntheticLambda9 implements Runnable {
    public /* synthetic */ MagnificationConnectionImpl f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ float f$3;
    public /* synthetic */ float f$4;
    public /* synthetic */ float f$5;
    public /* synthetic */ float f$6;
    public /* synthetic */ IRemoteMagnificationAnimationCallback f$7;

    @Override // java.lang.Runnable
    public final void run() {
        MagnificationConnectionImpl magnificationConnectionImpl = this.f$0;
        int i = this.f$1;
        float f = this.f$2;
        float f2 = this.f$3;
        float f3 = this.f$4;
        float f4 = this.f$5;
        float f5 = this.f$6;
        IRemoteMagnificationAnimationCallback iRemoteMagnificationAnimationCallback = this.f$7;
        WindowMagnificationController windowMagnificationController = (WindowMagnificationController) magnificationConnectionImpl.mMagnification.mWindowMagnificationControllerSupplier.get(i);
        if (windowMagnificationController != null) {
            windowMagnificationController.mAnimationController.enableWindowMagnification(f, f2, f3, f4, f5, iRemoteMagnificationAnimationCallback);
        }
    }
}
