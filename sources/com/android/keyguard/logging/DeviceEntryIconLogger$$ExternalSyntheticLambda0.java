package com.android.keyguard.logging;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DeviceEntryIconLogger$$ExternalSyntheticLambda0 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        boolean bool4 = logMessage.getBool4();
        boolean bool1 = logMessage.getBool1();
        boolean bool2 = logMessage.getBool2();
        boolean bool3 = logMessage.getBool3();
        boolean bool5 = logMessage.getBool5();
        StringBuilder sbM = BiometricUnlockLogger$$ExternalSyntheticOutline0.m("shouldHandleTouches=", " canTouchDeviceEntryViewAlpha=", " alternateBouncerVisible=", bool4, bool1);
        BiometricUnlockLogger$$ExternalSyntheticOutline0.m(" hideAffordancesRequest=", " handleTouchesForSecureLockDeviceBiometricAuth=", sbM, bool2, bool3);
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sbM, bool5, " ");
    }
}
