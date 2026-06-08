package com.android.systemui.biometrics;

import android.util.Log;
import com.android.systemui.biometrics.UdfpsController;
import com.android.systemui.biometrics.ui.view.UdfpsTouchOverlay;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UdfpsController$UdfpsOverlayController$$ExternalSyntheticLambda4 implements Runnable {
    public /* synthetic */ UdfpsController.UdfpsOverlayController f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;

    @Override // java.lang.Runnable
    public final void run() {
        UdfpsController.UdfpsOverlayController udfpsOverlayController = this.f$0;
        int i = this.f$1;
        int i2 = this.f$2;
        UdfpsController udfpsController = UdfpsController.this;
        UdfpsControllerOverlay udfpsControllerOverlay = udfpsController.mOverlay;
        if (udfpsControllerOverlay == null) {
            Log.e("UdfpsController", "Null request when onAcquired for sensorId: " + i + " acquiredInfo=" + i2);
            return;
        }
        UdfpsTouchOverlay udfpsTouchOverlay = udfpsControllerOverlay.overlayTouchView;
        if (udfpsController.isOptical() && udfpsTouchOverlay != null && udfpsTouchOverlay.isDisplayConfigured) {
            udfpsTouchOverlay.isDisplayConfigured = false;
            UdfpsSurfaceView udfpsSurfaceView = udfpsTouchOverlay.ghbmView;
            if (udfpsSurfaceView != null) {
                udfpsSurfaceView.mGhbmIlluminationListener = null;
                udfpsSurfaceView.setVisibility(4);
            }
            UdfpsDisplayMode udfpsDisplayMode = udfpsTouchOverlay.udfpsDisplayMode;
            if (udfpsDisplayMode != null) {
                udfpsDisplayMode.disable();
            }
        }
        UdfpsController.this.tryAodSendFingerUp();
    }
}
