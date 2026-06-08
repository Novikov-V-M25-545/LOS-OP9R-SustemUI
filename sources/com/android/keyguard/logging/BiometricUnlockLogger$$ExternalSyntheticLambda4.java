package com.android.keyguard.logging;

import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BiometricUnlockLogger$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String strM;
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return BiometricUnlockLogger$$ExternalSyntheticOutline0.m(BiometricUnlockLogger$$ExternalSyntheticOutline0.m("calculateModeForPassiveAuth unlockingAllowed=true deviceInteractive=", " isKeyguardShowing=", " deviceDreaming=", logMessage.getBool1(), logMessage.getBool2()), logMessage.getBool3(), " bypass=", logMessage.getBool4());
            case 1:
                return SubMenuBuilder$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "udfpsAttemptThresholdMet consecutiveFailedAttempts=");
            case 2:
                boolean bool1 = logMessage.getBool1();
                boolean bool2 = logMessage.getBool2();
                boolean bool3 = logMessage.getBool3();
                StringBuilder sbM = BiometricUnlockLogger$$ExternalSyntheticOutline0.m("calculateModeForFingerprint unlockingAllowed=true deviceInteractive=", " isKeyguardShowing=", " deviceDreaming=", bool1, bool2);
                sbM.append(bool3);
                return sbM.toString();
            case 3:
                boolean z = logMessage.getInt1() == 1;
                int int2 = logMessage.getInt2();
                boolean bool12 = logMessage.getBool1();
                boolean bool22 = logMessage.getBool2();
                boolean bool32 = logMessage.getBool3();
                boolean bool4 = logMessage.getBool4();
                StringBuilder sb = new StringBuilder("calculateModeForPassiveAuth unlockingAllowed=false strongBiometric=");
                sb.append(z);
                sb.append(" strongAuthFlags=");
                sb.append(int2);
                sb.append(" nonStrongBiometricAllowed=");
                BiometricUnlockLogger$$ExternalSyntheticOutline0.m(" deviceInteractive=", " isKeyguardShowing=", sb, bool12, bool22);
                return BiometricUnlockLogger$$ExternalSyntheticOutline0.m(sb, bool32, " bypass=", bool4);
            case 4:
                boolean bool13 = logMessage.getBool1();
                int int1 = logMessage.getInt1();
                boolean bool23 = logMessage.getBool2();
                boolean bool33 = logMessage.getBool3();
                boolean bool42 = logMessage.getBool4();
                StringBuilder sb2 = new StringBuilder("calculateModeForFingerprint unlockingAllowed=false strongBiometric=");
                sb2.append(bool13);
                sb2.append(" strongAuthFlags=");
                sb2.append(int1);
                sb2.append(" nonStrongBiometricAllowed=");
                BiometricUnlockLogger$$ExternalSyntheticOutline0.m(" deviceInteractive=", " isKeyguardShowing=", sb2, bool23, bool33);
                sb2.append(bool42);
                return sb2.toString();
            case 5:
                int int12 = logMessage.getInt1();
                switch (int12) {
                    case 0:
                        strM = "MODE_NONE";
                        break;
                    case 1:
                        strM = "MODE_WAKE_AND_UNLOCK";
                        break;
                    case 2:
                        strM = "MODE_WAKE_AND_UNLOCK_PULSING";
                        break;
                    case 3:
                        strM = "MODE_SHOW_BOUNCER";
                        break;
                    case 4:
                        strM = "MODE_ONLY_WAKE";
                        break;
                    case 5:
                        strM = "MODE_UNLOCK_COLLAPSING";
                        break;
                    case 6:
                        strM = "MODE_WAKE_AND_UNLOCK_FROM_DREAM";
                        break;
                    case 7:
                        strM = "MODE_DISMISS_BOUNCER";
                        break;
                    default:
                        strM = ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(int12, "UNKNOWN{", "}");
                        break;
                }
                return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("startWakeAndUnlock(", strM, ")");
            default:
                int int13 = logMessage.getInt1();
                String str1 = logMessage.getStr1();
                boolean bool24 = logMessage.getBool2();
                StringBuilder sbM2 = BiometricUnlockLogger$$ExternalSyntheticOutline0.m(int13, "onBiometricAuthenticated, deferring auth: userId: ", ", biometricSourceType: ", str1, ", goingToSleep: true, mPendingAuthentication != null: ");
                sbM2.append(bool24);
                return sbM2.toString();
        }
    }
}
