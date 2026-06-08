package com.android.systemui.shade;

import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.CarrierTextManagerLogger$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ShadeWindowLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0.m("Updating shade, should be focusable : ", logMessage.getBool1());
            case 1:
                return KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0.m("Updating visibility, should be visible : ", logMessage.getBool1());
            case 2:
                String str1 = logMessage.getStr1();
                boolean bool1 = logMessage.getBool1();
                boolean bool2 = logMessage.getBool2();
                boolean bool3 = logMessage.getBool3();
                boolean bool4 = logMessage.getBool4();
                boolean z = logMessage.getInt1() == 1;
                boolean z2 = logMessage.getInt2() == 1;
                boolean z3 = logMessage.getLong1() == 1;
                boolean z4 = logMessage.getLong2() == 1;
                boolean z5 = logMessage.getDouble1() == 1.0d;
                StringBuilder sbM = CarrierTextManagerLogger$$ExternalSyntheticOutline0.m("Setting isExpanded to ", str1, ": forceWindowCollapsed ", bool1, ", isKeyguardShowingAndNotOccluded ");
                BiometricUnlockLogger$$ExternalSyntheticOutline0.m(", panelVisible ", ", keyguardFadingAway ", sbM, bool2, bool3);
                BiometricUnlockLogger$$ExternalSyntheticOutline0.m(", bouncerShowing ", ", headsUpNotificationShowing ", sbM, bool4, z);
                BiometricUnlockLogger$$ExternalSyntheticOutline0.m(", scrimsVisibilityNotTransparent ", ", launchingActivityFromNotification $", sbM, z2, z3);
                return BiometricUnlockLogger$$ExternalSyntheticOutline0.m(sbM, z4, ", forceHideAfterActivityLaunch $", z5);
            default:
                return KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0.m("Updating shade, should be visible and focusable: ", logMessage.getBool1());
        }
    }
}
