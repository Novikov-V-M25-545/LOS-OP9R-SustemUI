package com.android.systemui.statusbar.policy;

import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BatteryControllerLogger$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Received intent ", logMessage.getStr1());
            case 1:
                return "Detected test intent. Will not execute battery level callbacks.";
            case 2:
                return "Entering test mode for BATTERY_LEVEL_TEST intent";
            case 3:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("BatteryController INIT (", Integer.toHexString(logMessage.getInt1()), ") hasReceivedBattery=", logMessage.getBool1());
            case 4:
                return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("BatteryController CREATE (", Integer.toHexString(logMessage.getInt1()), ")");
            case 5:
                return KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0.m("Sending onPowerSaveChanged callback with powerSave=", logMessage.getBool1());
            case 6:
                int int1 = logMessage.getInt1();
                boolean bool1 = logMessage.getBool1();
                boolean bool2 = logMessage.getBool2();
                StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("Sending onBatteryLevelChanged callbacks with level=", int1, ", plugged=", bool1, ", charging=");
                sbM.append(bool2);
                return sbM.toString();
            case 7:
                return KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0.m("Sending onBatteryStateUnknown callback with isUnknown=", logMessage.getBool1());
            default:
                return "Exiting test mode";
        }
    }
}
