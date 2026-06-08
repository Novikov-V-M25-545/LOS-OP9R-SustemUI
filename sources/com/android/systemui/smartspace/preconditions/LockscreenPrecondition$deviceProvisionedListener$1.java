package com.android.systemui.smartspace.preconditions;

import com.android.systemui.statusbar.policy.DeviceProvisionedController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LockscreenPrecondition$deviceProvisionedListener$1 implements DeviceProvisionedController.DeviceProvisionedListener {
    public /* synthetic */ LockscreenPrecondition this$0;

    @Override // com.android.systemui.statusbar.policy.DeviceProvisionedController.DeviceProvisionedListener
    public final void onDeviceProvisionedChanged() {
        this.this$0.updateDeviceReadiness();
    }

    @Override // com.android.systemui.statusbar.policy.DeviceProvisionedController.DeviceProvisionedListener
    public final void onUserSetupChanged() {
        this.this$0.updateDeviceReadiness();
    }
}
