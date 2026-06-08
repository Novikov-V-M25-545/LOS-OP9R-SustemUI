package com.android.systemui.log;

import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.TraceContextElement$$ExternalSyntheticOutline0;
import com.android.app.viewcapture.data.ViewNode;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.CarrierTextManagerLogger$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FaceAuthenticationLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ FaceAuthenticationLogger$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                boolean bool1 = logMessage.getBool1();
                boolean bool2 = logMessage.getBool2();
                boolean bool3 = logMessage.getBool3();
                StringBuilder sbM = BiometricUnlockLogger$$ExternalSyntheticOutline0.m("skipping detection request because it is not supported, faceManager isNull: ", ", sensorPropertiesInternal isNullOrEmpty: ", ", supportsFaceDetection: ", bool1, bool2);
                sbM.append(bool3);
                return sbM.toString();
            case 1:
                return KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0.m("canFaceAuthRun value changed to ", logMessage.getBool1());
            case 2:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Requesting face auth for trigger: ", logMessage.getStr1());
            case 3:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Running authenticate for ", logMessage.getStr1());
            case 4:
                return "Face authenticated successfully: userId: " + logMessage.getInt1() + ", isStrongBiometric: " + logMessage.getBool1();
            case 5:
                return BiometricUnlockLogger$$ExternalSyntheticOutline0.m(CarrierTextManagerLogger$$ExternalSyntheticOutline0.m("Waiting to process request: reason: ", logMessage.getStr1(), ", canRunAuth: ", logMessage.getBool1(), ", canRunDetect: "), logMessage.getBool2(), ", cancelInProgress: ", logMessage.getBool3());
            case 6:
                return "Skipping running detection: isAuthRunning: " + logMessage.getBool1() + ", detectCancellationNotNull: " + logMessage.getBool2();
            case 7:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Triggering face auth because lockscreen became visible due to wake reason: ", logMessage.getStr1());
            case 8:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Ignoring off/aod/dozing -> Lockscreen transition because the last wake up reason is not allow-listed: ", logMessage.getStr1());
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                return BiometricUnlockLogger$$ExternalSyntheticOutline0.m(BiometricUnlockLogger$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Received authentication error: errorCode: ", ", errString: ", logMessage.getStr1(), ", isLockoutError: "), logMessage.getBool1(), ", isCancellationError: ", logMessage.getBool2());
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Queueing ", logMessage.getStr1(), " request for face auth, fallbackToDetection: ", logMessage.getBool1());
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                boolean bool12 = logMessage.getBool1();
                boolean bool22 = logMessage.getBool2();
                boolean bool32 = logMessage.getBool3();
                String str1 = logMessage.getStr1();
                StringBuilder sbM2 = BiometricUnlockLogger$$ExternalSyntheticOutline0.m("Cancel signal was not received, running timeout handler to reset state. State before reset: isAuthRunning: ", ", isLockedOut: ", ", cancellationInProgress: ", bool12, bool22);
                sbM2.append(bool32);
                sbM2.append(", faceAuthRequestedWhileCancellation: ");
                sbM2.append(str1);
                return sbM2.toString();
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                return SubMenuBuilder$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Attempting face auth again because of HW error: retry attempt ");
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                return TraceContextElement$$ExternalSyntheticOutline0.m("Ignoring trigger because ", logMessage.getStr2(), ", Trigger reason: ", logMessage.getStr1());
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                return CarrierTextManagerLogger$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Received face hardware error: ", logMessage.getStr1(), " , code: ");
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                String str12 = logMessage.getStr1();
                String str2 = logMessage.getStr2();
                String str3 = logMessage.getStr3();
                StringBuilder sbM3 = TrackGroup$$ExternalSyntheticOutline0.m("Clearing pending auth: ", str12, ", fallbackToDetection: ", str2, ", reason: ");
                sbM3.append(str3);
                return sbM3.toString();
            case 16:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Processing face auth request: ", logMessage.getStr1(), ", fallbackToDetect: ", logMessage.getBool1());
            default:
                return "addlockoutResetCallback done";
        }
    }
}
