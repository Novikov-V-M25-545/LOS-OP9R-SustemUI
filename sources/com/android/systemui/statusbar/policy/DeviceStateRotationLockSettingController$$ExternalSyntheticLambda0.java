package com.android.systemui.statusbar.policy;

import android.hardware.devicestate.DeviceState;
import android.hardware.devicestate.DeviceStateManager;
import android.os.Trace;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DeviceStateRotationLockSettingController$$ExternalSyntheticLambda0 implements DeviceStateManager.DeviceStateCallback {
    public /* synthetic */ DeviceStateRotationLockSettingController f$0;

    public final void onDeviceStateChanged(DeviceState deviceState) {
        DeviceStateRotationLockSettingController deviceStateRotationLockSettingController = this.f$0;
        DeviceStateRotationLockSettingControllerLogger deviceStateRotationLockSettingControllerLogger = deviceStateRotationLockSettingController.mLogger;
        int i = deviceStateRotationLockSettingController.mDeviceState;
        int identifier = deviceState.getIdentifier();
        LogBuffer logBuffer = deviceStateRotationLockSettingControllerLogger.logBuffer;
        LogLevel logLevel = LogLevel.VERBOSE;
        DeviceStateRotationLockSettingControllerLogger$$ExternalSyntheticLambda1 deviceStateRotationLockSettingControllerLogger$$ExternalSyntheticLambda1 = new DeviceStateRotationLockSettingControllerLogger$$ExternalSyntheticLambda1(1);
        deviceStateRotationLockSettingControllerLogger$$ExternalSyntheticLambda1.f$0 = deviceStateRotationLockSettingControllerLogger;
        VarHandle.storeStoreFence();
        LogMessage logMessageObtain = logBuffer.obtain("DSRotateLockSettingCon", logLevel, deviceStateRotationLockSettingControllerLogger$$ExternalSyntheticLambda1, null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.int1 = i;
        logMessageImpl.int2 = identifier;
        logBuffer.commit(logMessageObtain);
        try {
            if (Trace.isEnabled()) {
                Trace.traceBegin(4096L, "updateDeviceState [state=" + deviceState.getIdentifier() + "]");
            }
            if (deviceStateRotationLockSettingController.mDeviceState == deviceState.getIdentifier()) {
                return;
            }
            deviceStateRotationLockSettingController.readPersistedSetting(deviceState.getIdentifier(), "updateDeviceState");
        } finally {
            Trace.endSection();
        }
    }
}
