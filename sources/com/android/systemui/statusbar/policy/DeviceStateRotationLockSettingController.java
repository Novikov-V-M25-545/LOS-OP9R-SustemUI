package com.android.systemui.statusbar.policy;

import android.hardware.devicestate.DeviceStateManager;
import android.util.IndentingPrintWriter;
import com.android.internal.view.RotationPolicy;
import com.android.settingslib.devicestate.DeviceStateAutoRotateSettingManagerImpl;
import com.android.systemui.Dumpable;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.rotation.impl.RotationPolicyWrapperImpl;
import com.android.systemui.statusbar.policy.RotationLockController;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DeviceStateRotationLockSettingController implements RotationLockController.RotationLockControllerCallback, Dumpable {
    public int mDeviceState;
    public DeviceStateAutoRotateSettingManagerImpl mDeviceStateAutoRotateSettingManager;
    public DeviceStateRotationLockSettingController$$ExternalSyntheticLambda0 mDeviceStateCallback;
    public DeviceStateManager mDeviceStateManager;
    public DeviceStateRotationLockSettingControllerLogger mLogger;
    public Executor mMainExecutor;
    public RotationPolicyWrapperImpl mRotationPolicyWrapper;

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriter = new IndentingPrintWriter(printWriter);
        this.mDeviceStateAutoRotateSettingManager.dump(printWriter, null);
        indentingPrintWriter.println("DeviceStateRotationLockSettingController");
        indentingPrintWriter.increaseIndent();
        indentingPrintWriter.println("mDeviceState: " + this.mDeviceState);
        indentingPrintWriter.decreaseIndent();
    }

    @Override // com.android.systemui.statusbar.policy.RotationLockController.RotationLockControllerCallback
    public final void onRotationLockStateChanged(boolean z) {
        Boolean boolValueOf;
        DeviceStateRotationLockSettingControllerLogger deviceStateRotationLockSettingControllerLogger = this.mLogger;
        LogBuffer logBuffer = deviceStateRotationLockSettingControllerLogger.logBuffer;
        int i = this.mDeviceState;
        DeviceStateAutoRotateSettingManagerImpl deviceStateAutoRotateSettingManagerImpl = this.mDeviceStateAutoRotateSettingManager;
        Integer rotationLockSetting = deviceStateAutoRotateSettingManagerImpl.getRotationLockSetting(i);
        if (rotationLockSetting == null) {
            boolValueOf = null;
        } else {
            boolValueOf = Boolean.valueOf(rotationLockSetting.intValue() == 1);
        }
        boolean zBooleanValue = boolValueOf.booleanValue();
        LogLevel logLevel = LogLevel.VERBOSE;
        DeviceStateRotationLockSettingControllerLogger$$ExternalSyntheticLambda1 deviceStateRotationLockSettingControllerLogger$$ExternalSyntheticLambda1 = new DeviceStateRotationLockSettingControllerLogger$$ExternalSyntheticLambda1(2);
        deviceStateRotationLockSettingControllerLogger$$ExternalSyntheticLambda1.f$0 = deviceStateRotationLockSettingControllerLogger;
        VarHandle.storeStoreFence();
        LogMessage logMessageObtain = logBuffer.obtain("DSRotateLockSettingCon", logLevel, deviceStateRotationLockSettingControllerLogger$$ExternalSyntheticLambda1, null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.int1 = i;
        logMessageImpl.bool1 = z;
        logMessageImpl.bool2 = zBooleanValue;
        logBuffer.commit(logMessageObtain);
        if (i == -1 || z == zBooleanValue) {
            return;
        }
        int i2 = this.mDeviceState;
        LogMessage logMessageObtain2 = logBuffer.obtain("DSRotateLockSettingCon", logLevel, new DeviceStateRotationLockSettingControllerLogger$$ExternalSyntheticLambda0(1), null);
        LogMessageImpl logMessageImpl2 = (LogMessageImpl) logMessageObtain2;
        logMessageImpl2.bool1 = z;
        logMessageImpl2.int1 = i2;
        logBuffer.commit(logMessageObtain2);
        deviceStateAutoRotateSettingManagerImpl.getClass();
        RotationPolicy.requestDeviceStateAutoRotateSettingChange(i2, !z);
    }

    public final void readPersistedSetting(int i, String str) {
        RotationPolicyWrapperImpl rotationPolicyWrapperImpl = this.mRotationPolicyWrapper;
        int iIntValue = this.mDeviceStateAutoRotateSettingManager.getRotationLockSetting(i).intValue();
        int i2 = 0;
        boolean z = iIntValue == 1;
        boolean zIsRotationLocked = RotationPolicy.isRotationLocked(rotationPolicyWrapperImpl.context);
        DeviceStateRotationLockSettingControllerLogger deviceStateRotationLockSettingControllerLogger = this.mLogger;
        LogBuffer logBuffer = deviceStateRotationLockSettingControllerLogger.logBuffer;
        LogLevel logLevel = LogLevel.VERBOSE;
        DeviceStateRotationLockSettingControllerLogger$$ExternalSyntheticLambda1 deviceStateRotationLockSettingControllerLogger$$ExternalSyntheticLambda1 = new DeviceStateRotationLockSettingControllerLogger$$ExternalSyntheticLambda1(i2);
        deviceStateRotationLockSettingControllerLogger$$ExternalSyntheticLambda1.f$0 = deviceStateRotationLockSettingControllerLogger;
        VarHandle.storeStoreFence();
        LogMessage logMessageObtain = logBuffer.obtain("DSRotateLockSettingCon", logLevel, deviceStateRotationLockSettingControllerLogger$$ExternalSyntheticLambda1, null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = str;
        logMessageImpl.int1 = i;
        logMessageImpl.int2 = iIntValue;
        logMessageImpl.bool1 = z;
        logMessageImpl.bool2 = zIsRotationLocked;
        logBuffer.commit(logMessageObtain);
        if (iIntValue == 0) {
            return;
        }
        this.mDeviceState = i;
        if (z != zIsRotationLocked) {
            rotationPolicyWrapperImpl.setRotationLock("DeviceStateRotationLockSettingController#readPersistedSetting", z);
        }
    }
}
