package com.android.wm.shell.common;

import android.R;
import android.hardware.devicestate.DeviceStateManager;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DevicePostureController$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ DevicePostureController f$0;

    @Override // java.lang.Runnable
    public final void run() {
        DevicePostureController devicePostureController = this.f$0;
        for (String str : devicePostureController.mContext.getResources().getStringArray(R.array.config_displayShapeArray)) {
            String[] strArrSplit = str.split(":");
            if (strArrSplit.length == 2) {
                try {
                    devicePostureController.mDeviceStateToPostureMap.put(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]));
                } catch (NumberFormatException unused) {
                }
            }
        }
        DeviceStateManager deviceStateManager = (DeviceStateManager) devicePostureController.mContext.getSystemService(DeviceStateManager.class);
        if (deviceStateManager != null) {
            ShellExecutor shellExecutor = devicePostureController.mMainExecutor;
            DevicePostureController$$ExternalSyntheticLambda2 devicePostureController$$ExternalSyntheticLambda2 = new DevicePostureController$$ExternalSyntheticLambda2();
            devicePostureController$$ExternalSyntheticLambda2.f$0 = devicePostureController;
            VarHandle.storeStoreFence();
            deviceStateManager.registerCallback(shellExecutor, devicePostureController$$ExternalSyntheticLambda2);
        }
    }
}
