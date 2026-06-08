package com.android.systemui.statusbar.policy;

import android.hardware.camera2.CameraAccessException;
import android.util.Log;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class FlashlightControllerImpl$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ FlashlightControllerImpl f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.lang.Runnable
    public final void run() {
        FlashlightControllerImpl flashlightControllerImpl = this.f$0;
        boolean z = this.f$1;
        if (flashlightControllerImpl.mCameraId.get() == null) {
            return;
        }
        synchronized (flashlightControllerImpl) {
            if (flashlightControllerImpl.mFlashlightEnabled != z) {
                try {
                    flashlightControllerImpl.mCameraManager.setTorchMode((String) flashlightControllerImpl.mCameraId.get(), z);
                } catch (CameraAccessException e) {
                    Log.e("FlashlightController", "Couldn't set torch mode", e);
                    flashlightControllerImpl.dispatchListeners(1, false);
                }
            }
        }
    }
}
