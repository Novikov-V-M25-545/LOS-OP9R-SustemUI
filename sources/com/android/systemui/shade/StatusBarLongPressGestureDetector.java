package com.android.systemui.shade;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarLongPressGestureDetector {
    public final DeviceProvisionedController deviceProvisionedController;
    public final GestureDetector gestureDetector;
    public final ShadeController shadeController;
    public final ShadeViewController shadeViewController;

    public StatusBarLongPressGestureDetector(Context context, ShadeViewController shadeViewController, ShadeController shadeController, DeviceProvisionedController deviceProvisionedController) {
        this.shadeViewController = shadeViewController;
        this.shadeController = shadeController;
        this.deviceProvisionedController = deviceProvisionedController;
        this.gestureDetector = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: com.android.systemui.shade.StatusBarLongPressGestureDetector$gestureDetector$1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent motionEvent) {
                if (this.this$0.shadeController.isShadeEnabled() && ((DeviceProvisionedControllerImpl) this.this$0.deviceProvisionedController).deviceProvisioned.get()) {
                    this.this$0.shadeViewController.onStatusBarLongPress(motionEvent);
                }
            }
        });
    }
}
