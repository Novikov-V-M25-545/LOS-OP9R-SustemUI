package com.android.keyguard.logging;

import androidx.viewpager.widget.ViewPager$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TrustRepositoryLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return "trustManagedModel emitted: userId: " + logMessage.getInt1() + ", isTrustManaged: " + logMessage.getBool1();
            case 1:
                return KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0.m("isCurrentUserActiveUnlockRunning emitted: ", logMessage.getBool1());
            case 2:
                return "activeUnlockModel emitted: userId: " + logMessage.getInt1() + " isRunning: " + logMessage.getBool1();
            case 3:
                return KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0.m("isCurrentUserTrusted emitted: ", logMessage.getBool1());
            case 4:
                return KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0.m("isTrustManaged emitted: ", logMessage.getBool1());
            case 5:
                return "trustModel emitted: userId: " + logMessage.getInt1() + " isTrusted: " + logMessage.getBool1();
            case 6:
                return "onTrustManagedChanged isTrustManaged: " + logMessage.getBool1() + " for user: " + logMessage.getInt1();
            default:
                boolean bool1 = logMessage.getBool1();
                boolean bool2 = logMessage.getBool2();
                int int1 = logMessage.getInt1();
                int int2 = logMessage.getInt2();
                String str1 = logMessage.getStr1();
                StringBuilder sbM = BiometricUnlockLogger$$ExternalSyntheticOutline0.m("onTrustChanged enabled: ", ", newlyUnlocked: ", ", userId: ", bool1, bool2);
                ViewPager$$ExternalSyntheticOutline0.m(sbM, int1, ", flags: ", int2, ", grantMessages: ");
                sbM.append(str1);
                return sbM.toString();
        }
    }
}
