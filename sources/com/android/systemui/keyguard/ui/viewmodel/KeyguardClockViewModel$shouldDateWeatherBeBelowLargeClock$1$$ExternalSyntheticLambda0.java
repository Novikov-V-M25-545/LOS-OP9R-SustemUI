package com.android.systemui.keyguard.ui.viewmodel;

import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardClockViewModel$shouldDateWeatherBeBelowLargeClock$1$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return "belowLargeClock:" + logMessage.getBool1() + ", Width:" + logMessage.getInt1() + ", FontScale:" + logMessage.getDouble1();
            case 1:
                return SubMenuBuilder$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "fallBelowClock:true, FontAxesWidth:");
            default:
                boolean bool1 = logMessage.getBool1();
                boolean bool2 = logMessage.getBool2();
                int int1 = logMessage.getInt1();
                double double1 = logMessage.getDouble1();
                StringBuilder sbM = BiometricUnlockLogger$$ExternalSyntheticOutline0.m("fallBelowClock:", ", isShadeWide:", ", Width:", bool1, bool2);
                sbM.append(int1);
                sbM.append(", FontScale:");
                sbM.append(double1);
                return sbM.toString();
        }
    }
}
