package com.android.systemui.navigationbar.views.buttons;

import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.CarrierTextManagerLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NavbarOrientationTrackingLogger$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ NavbarOrientationTrackingLogger f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        NavbarOrientationTrackingLogger navbarOrientationTrackingLogger = this.f$0;
        LogMessage logMessage = (LogMessage) obj;
        String str1 = logMessage.getStr1();
        boolean bool1 = logMessage.getBool1();
        boolean bool2 = logMessage.getBool2();
        boolean bool3 = logMessage.getBool3();
        int int1 = logMessage.getInt1();
        int int2 = logMessage.getInt2();
        navbarOrientationTrackingLogger.getClass();
        int i = int2 - int1;
        if (i < 0) {
            i += 4;
        }
        String str = i != 1 ? i != 2 ? i != 3 ? "0" : "270" : "180" : "90";
        int int12 = logMessage.getInt1();
        int int22 = logMessage.getInt2();
        StringBuilder sbM = CarrierTextManagerLogger$$ExternalSyntheticOutline0.m("Caller Method: ", str1, "\n\tNavbar Visible: ", bool1, "\n\tImmersive Mode: ");
        BiometricUnlockLogger$$ExternalSyntheticOutline0.m("\n\tSecondary Handle Visible: ", "\n\tDelta Rotation: ", sbM, bool2, bool3);
        sbM.append(str);
        sbM.append("\n\tStarting QuickSwitch Rotation: ");
        sbM.append(int12);
        sbM.append("\n\tCurrent Rotation: ");
        return FixedIntInsets$$ExternalSyntheticOutline0.m(sbM, int22, "\n");
    }
}
