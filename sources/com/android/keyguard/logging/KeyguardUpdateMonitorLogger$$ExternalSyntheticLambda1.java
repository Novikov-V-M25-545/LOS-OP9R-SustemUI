package com.android.keyguard.logging;

import android.os.PowerManager;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import com.android.app.viewcapture.data.ViewNode;
import com.android.keyguard.TrustGrantFlags;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return SubMenuBuilder$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "userRemoved userId: ");
            case 1:
                int int1 = logMessage.getInt1();
                boolean bool1 = logMessage.getBool1();
                boolean bool2 = logMessage.getBool2();
                StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("onTrustChanged[user=", int1, "] wasTrusted=", bool1, " isNowTrusted=");
                sbM.append(bool2);
                return sbM.toString();
            case 2:
                return CarrierTextManagerLogger$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "userSwitchComplete: ", logMessage.getStr1(), ", userId: ");
            case 3:
                return SubMenuBuilder$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "MSG_BIOMETRIC_AUTHENTICATION_CONTINUE already queued up, ignoring updating FP listening state to ");
            case 4:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("*** register callback for ", logMessage.getStr1());
            case 5:
                int int12 = logMessage.getInt1();
                boolean bool12 = logMessage.getBool1();
                boolean bool22 = logMessage.getBool2();
                String str1 = logMessage.getStr1();
                StringBuilder sbM2 = KeyguardLogger$$ExternalSyntheticOutline0.m("trustUsuallyManaged changed for userId: ", int12, " old: ", bool12, ", new: ");
                sbM2.append(bool22);
                sbM2.append(" context: ");
                sbM2.append(str1);
                return sbM2.toString();
            case 6:
                return KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0.m("keepUnlockedOnFold changed to: ", logMessage.getBool1());
            case 7:
                String str12 = logMessage.getStr1();
                str12.getClass();
                return str12;
            case 8:
                int int2 = logMessage.getInt2();
                boolean bool13 = logMessage.getBool1();
                TrustGrantFlags trustGrantFlags = new TrustGrantFlags(logMessage.getInt1());
                String str13 = logMessage.getStr1();
                StringBuilder sbM3 = KeyguardLogger$$ExternalSyntheticOutline0.m("trustGrantedWithFlags[user=", int2, "] newlyUnlocked=", bool13, " flags=");
                sbM3.append(trustGrantFlags);
                sbM3.append(" message=");
                sbM3.append(str13);
                return sbM3.toString();
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                return SubMenuBuilder$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "fingerprintRunningState: ");
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                return SubMenuBuilder$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "handleFingerprintLockoutReset: ");
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                return BiometricUnlockLogger$$ExternalSyntheticOutline0.m(BiometricUnlockLogger$$ExternalSyntheticOutline0.m("#update secure=", " canDismissKeyguard=", " trusted=", logMessage.getBool1(), logMessage.getBool2()), logMessage.getBool3(), " trustManaged=", logMessage.getBool4());
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("*** unregister callback for ", logMessage.getStr1());
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(BiometricUnlockLogger$$ExternalSyntheticOutline0.m("keyguardShowingChanged(showing=", " occluded=", " visible=", logMessage.getBool1(), logMessage.getBool2()), logMessage.getBool3(), ")");
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                return "reporting successful biometric unlock: isStrongBiometric: " + logMessage.getBool1() + ", userId: " + logMessage.getInt1();
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                return "sendPrimaryBouncerChanged primaryBouncerIsOrWillBeShowing=" + logMessage.getBool1() + " primaryBouncerFullyShown=" + logMessage.getBool2();
            case 16:
                return SubMenuBuilder$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "userUnlocked userId: ");
            case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("handlePhoneStateChanged(", logMessage.getStr1(), ")");
            case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                return KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0.m("TaskStackChanged for ACTIVITY_TYPE_ASSISTANT, assistant visible: ", logMessage.getBool1());
            case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("handleTimeFormatUpdate timeFormat=", logMessage.getStr1());
            case 20:
                return SubMenuBuilder$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Fingerprint authenticated for wrong user: ");
            case 21:
                return CarrierTextManagerLogger$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "userCurrentlySwitching: ", logMessage.getStr1(), ", userId: ");
            case 22:
                return SubMenuBuilder$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Retrying fingerprint attempt: ");
            case 23:
                return SubMenuBuilder$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "No Profile Owner or Device Owner supervision app found for User ");
            case 24:
                return KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0.m("allowFingerprintOnCurrentOccludingActivityChanged: ", logMessage.getBool1());
            case 25:
                return "Fingerprint detected: userId: " + logMessage.getInt1() + ", isStrongBiometric: " + logMessage.getBool1();
            case 26:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Skip requesting active unlock from wake reason that doesn't trigger face auth reason=", PowerManager.wakeReasonToString(logMessage.getInt1()));
            case 27:
                return SubMenuBuilder$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "onUdfpsPointerUp, sensorId: ");
            case 28:
                int int13 = logMessage.getInt1();
                String str14 = logMessage.getStr1();
                String str2 = logMessage.getStr2();
                StringBuilder sbM4 = BiometricUnlockLogger$$ExternalSyntheticOutline0.m(int13, "action SERVICE_PROVIDERS_UPDATED subId=", " spn=", str14, " plmn=");
                sbM4.append(str2);
                return sbM4.toString();
            default:
                return SubMenuBuilder$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "fingerprint acquire message: ");
        }
    }
}
