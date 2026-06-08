package com.android.systemui.biometrics;

import android.graphics.Rect;
import android.view.MotionEvent;
import com.android.systemui.biometrics.UdfpsController;
import com.android.systemui.statusbar.commandline.Command;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class UdfpsShell implements Command {
    public UdfpsController.UdfpsOverlayController udfpsOverlayController;

    public UdfpsShell(CommandRegistry commandRegistry) {
        UdfpsShell$$ExternalSyntheticLambda0 udfpsShell$$ExternalSyntheticLambda0 = new UdfpsShell$$ExternalSyntheticLambda0();
        udfpsShell$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        commandRegistry.registerCommand("udfps", udfpsShell$$ExternalSyntheticLambda0);
    }

    public static MotionEvent obtainMotionEvent(int i, float f, float f2) {
        MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
        pointerProperties.id = 1;
        MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
        pointerCoords.x = f;
        pointerCoords.y = f2;
        pointerCoords.touchMinor = 10.0f;
        pointerCoords.touchMajor = 10.0f;
        return MotionEvent.obtain(0L, 0L, i, 1, new MotionEvent.PointerProperties[]{pointerProperties}, new MotionEvent.PointerCoords[]{pointerCoords}, 0, 0, 1.0f, 1.0f, 0, 0, 0, 0);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0048 A[PHI: r1
  0x0048: PHI (r1v6 int) = 
  (r1v0 int)
  (r1v0 int)
  (r1v7 int)
  (r1v0 int)
  (r1v0 int)
  (r1v8 int)
  (r1v0 int)
  (r1v9 int)
  (r1v0 int)
  (r1v0 int)
  (r1v10 int)
 binds: [B:15:0x003a, B:39:0x007c, B:41:0x007f, B:35:0x0071, B:31:0x0066, B:33:0x0069, B:27:0x005b, B:29:0x005e, B:23:0x0050, B:18:0x0044, B:20:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.android.systemui.statusbar.commandline.Command
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void execute(java.io.PrintWriter r9, java.util.List r10) {
        /*
            Method dump skipped, instruction units count: 400
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.UdfpsShell.execute(java.io.PrintWriter, java.util.List):void");
    }

    public final void onUiReady() {
        UdfpsController.UdfpsOverlayController udfpsOverlayController = this.udfpsOverlayController;
        if (udfpsOverlayController != null) {
            UdfpsController udfpsController = UdfpsController.this;
            UdfpsControllerOverlay udfpsControllerOverlay = udfpsController.mOverlay;
            udfpsController.mFingerprintManager.onUdfpsUiEvent(2, udfpsControllerOverlay != null ? udfpsControllerOverlay.requestId : 0L, 0);
        }
    }

    public final void setIgnoreDisplayTouches(boolean z) {
        UdfpsController.UdfpsOverlayController udfpsOverlayController = this.udfpsOverlayController;
        if (udfpsOverlayController != null) {
            UdfpsController udfpsController = UdfpsController.this;
            UdfpsControllerOverlay udfpsControllerOverlay = udfpsController.mOverlay;
            udfpsController.mFingerprintManager.setIgnoreDisplayTouches(udfpsControllerOverlay != null ? udfpsControllerOverlay.requestId : 0L, udfpsController.mSensorProps.sensorId, z);
        }
    }

    public final void simFingerDown() {
        UdfpsController.UdfpsOverlayController udfpsOverlayController = this.udfpsOverlayController;
        udfpsOverlayController.getClass();
        Rect rect = UdfpsController.this.mOverlayParams.sensorBounds;
        MotionEvent motionEventObtainMotionEvent = obtainMotionEvent(0, rect.exactCenterX(), rect.exactCenterY());
        UdfpsController.UdfpsOverlayController udfpsOverlayController2 = this.udfpsOverlayController;
        if (udfpsOverlayController2 != null) {
            UdfpsController udfpsController = UdfpsController.this;
            UdfpsControllerOverlay udfpsControllerOverlay = udfpsController.mOverlay;
            UdfpsController.m937$$Nest$monTouch(udfpsController, udfpsControllerOverlay != null ? udfpsControllerOverlay.requestId : 0L, motionEventObtainMotionEvent);
        }
        MotionEvent motionEventObtainMotionEvent2 = obtainMotionEvent(2, rect.exactCenterX(), rect.exactCenterY());
        UdfpsController.UdfpsOverlayController udfpsOverlayController3 = this.udfpsOverlayController;
        if (udfpsOverlayController3 != null) {
            UdfpsController udfpsController2 = UdfpsController.this;
            UdfpsControllerOverlay udfpsControllerOverlay2 = udfpsController2.mOverlay;
            UdfpsController.m937$$Nest$monTouch(udfpsController2, udfpsControllerOverlay2 != null ? udfpsControllerOverlay2.requestId : 0L, motionEventObtainMotionEvent2);
        }
        if (motionEventObtainMotionEvent != null) {
            motionEventObtainMotionEvent.recycle();
        }
        if (motionEventObtainMotionEvent2 != null) {
            motionEventObtainMotionEvent2.recycle();
        }
    }

    public final void simFingerUp() {
        UdfpsController.UdfpsOverlayController udfpsOverlayController = this.udfpsOverlayController;
        udfpsOverlayController.getClass();
        Rect rect = UdfpsController.this.mOverlayParams.sensorBounds;
        MotionEvent motionEventObtainMotionEvent = obtainMotionEvent(1, rect.exactCenterX(), rect.exactCenterY());
        UdfpsController.UdfpsOverlayController udfpsOverlayController2 = this.udfpsOverlayController;
        if (udfpsOverlayController2 != null) {
            UdfpsController udfpsController = UdfpsController.this;
            UdfpsControllerOverlay udfpsControllerOverlay = udfpsController.mOverlay;
            UdfpsController.m937$$Nest$monTouch(udfpsController, udfpsControllerOverlay != null ? udfpsControllerOverlay.requestId : 0L, motionEventObtainMotionEvent);
        }
        if (motionEventObtainMotionEvent != null) {
            motionEventObtainMotionEvent.recycle();
        }
    }
}
