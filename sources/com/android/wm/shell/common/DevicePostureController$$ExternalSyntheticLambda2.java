package com.android.wm.shell.common;

import android.hardware.devicestate.DeviceState;
import android.hardware.devicestate.DeviceStateManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DevicePostureController$$ExternalSyntheticLambda2 implements DeviceStateManager.DeviceStateCallback {
    public /* synthetic */ DevicePostureController f$0;

    public final void onDeviceStateChanged(DeviceState deviceState) {
        DevicePostureController devicePostureController = this.f$0;
        devicePostureController.onDevicePostureChanged(devicePostureController.mDeviceStateToPostureMap.get(deviceState.getIdentifier(), 0));
    }
}
