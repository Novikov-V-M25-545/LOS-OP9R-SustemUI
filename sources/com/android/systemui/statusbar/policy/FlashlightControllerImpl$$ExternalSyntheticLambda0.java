package com.android.systemui.statusbar.policy;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class FlashlightControllerImpl$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ FlashlightControllerImpl f$0;

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        FlashlightControllerImpl flashlightControllerImpl = this.f$0;
        if (flashlightControllerImpl.mHasFlashlight && flashlightControllerImpl.mCameraId.get() == null) {
            try {
                AtomicReference atomicReference = flashlightControllerImpl.mCameraId;
                String[] cameraIdList = flashlightControllerImpl.mCameraManager.getCameraIdList();
                int length = cameraIdList.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        str = null;
                        break;
                    }
                    str = cameraIdList[i];
                    CameraCharacteristics cameraCharacteristics = flashlightControllerImpl.mCameraManager.getCameraCharacteristics(str);
                    Boolean bool = (Boolean) cameraCharacteristics.get(CameraCharacteristics.FLASH_INFO_AVAILABLE);
                    Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING);
                    if (bool != null && bool.booleanValue() && num != null && num.intValue() == 1) {
                        break;
                    } else {
                        i++;
                    }
                }
                atomicReference.set(str);
                if (flashlightControllerImpl.mCameraId.get() != null) {
                    flashlightControllerImpl.mCameraManager.registerTorchCallback(flashlightControllerImpl.mExecutor, flashlightControllerImpl.mTorchCallback);
                }
            } catch (Throwable th) {
                Log.e("FlashlightController", "Couldn't initialize.", th);
            }
        }
    }
}
