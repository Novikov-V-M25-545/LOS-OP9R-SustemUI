package com.android.systemui.statusbar.policy;

import androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0;
import androidx.room.TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DeviceStateRotationLockSettingControllerLogger$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DeviceStateRotationLockSettingControllerLogger f$0;

    public /* synthetic */ DeviceStateRotationLockSettingControllerLogger$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        DeviceStateRotationLockSettingControllerLogger deviceStateRotationLockSettingControllerLogger = this.f$0;
        LogMessage logMessage = (LogMessage) obj;
        switch (i) {
            case 0:
                String str1 = logMessage.getStr1();
                int int1 = logMessage.getInt1();
                String devicePostureString = deviceStateRotationLockSettingControllerLogger.toDevicePostureString(logMessage.getInt1());
                int int2 = logMessage.getInt2();
                String str = int2 != 0 ? int2 != 1 ? int2 != 2 ? "Unknown" : "UNLOCKED" : "LOCKED" : "IGNORED";
                boolean bool1 = logMessage.getBool1();
                boolean bool2 = logMessage.getBool2();
                StringBuilder sbM791m = ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m791m(int1, "readPersistedSetting: caller=", str1, ", state=", " [");
                TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0.m(sbM791m, devicePostureString, "], rotationLockSettingForState: ", str, ", shouldBeLocked=");
                return BiometricUnlockLogger$$ExternalSyntheticOutline0.m(sbM791m, bool1, ", isLocked=", bool2);
            case 1:
                int int12 = logMessage.getInt1();
                String devicePostureString2 = deviceStateRotationLockSettingControllerLogger.toDevicePostureString(logMessage.getInt1());
                int int22 = logMessage.getInt2();
                String devicePostureString3 = deviceStateRotationLockSettingControllerLogger.toDevicePostureString(logMessage.getInt2());
                StringBuilder sbM = BiometricUnlockLogger$$ExternalSyntheticOutline0.m(int12, "updateDeviceState: current=", " [", devicePostureString2, "], new=");
                sbM.append(int22);
                sbM.append(" [");
                sbM.append(devicePostureString3);
                sbM.append("]");
                return sbM.toString();
            default:
                return BiometricUnlockLogger$$ExternalSyntheticOutline0.m(BiometricUnlockLogger$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "onRotationLockStateChanged: state=", " [", deviceStateRotationLockSettingControllerLogger.toDevicePostureString(logMessage.getInt1()), "], newRotationLocked="), logMessage.getBool1(), ", currentRotationLocked=", logMessage.getBool2());
        }
    }
}
