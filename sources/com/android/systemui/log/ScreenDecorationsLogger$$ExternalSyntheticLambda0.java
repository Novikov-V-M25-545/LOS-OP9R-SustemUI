package com.android.systemui.log;

import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.TraceContextElement$$ExternalSyntheticOutline0;
import com.android.app.viewcapture.data.ViewNode;
import com.android.keyguard.logging.BiometricMessageDeferralLogger$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.CarrierTextManagerLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ScreenDecorationsLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ScreenDecorationsLogger$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Hwc layer present camera protection bounds: ", logMessage.getStr1());
            case 1:
                return TraceContextElement$$ExternalSyntheticOutline0.m("Resolution changed, deferring size change to ", logMessage.getStr2(), ", staying at ", logMessage.getStr1());
            case 2:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Face scanning overlay present camera protection bounds: ", logMessage.getStr1());
            case 3:
                return BiometricMessageDeferralLogger$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "DisplayCutoutView id=", " present, camera protection bounds: ", logMessage.getStr1());
            case 4:
                return TextFieldBuffer$$ExternalSyntheticOutline0.m("Rotation changed from ", logMessage.getInt1(), logMessage.getInt2(), " to ");
            case 5:
                return CarrierTextManagerLogger$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Reinflating view: Face sensor location: ", logMessage.getStr1(), ", faceScanningHeight: ");
            case 6:
                return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "UserSwitched newUserId=", ". Updating color inversion setting");
            case 7:
                return "Face scanning animation: widthMeasureSpec: " + logMessage.getLong1() + " measuredWidth: " + logMessage.getInt1() + ", heightMeasureSpec: " + logMessage.getLong2() + " measuredHeight: " + logMessage.getInt2();
            case 8:
                String str1 = logMessage.getStr1();
                boolean bool1 = logMessage.getBool1();
                boolean bool2 = logMessage.getBool2();
                String str2 = logMessage.getStr2();
                boolean bool3 = logMessage.getBool3();
                boolean bool4 = logMessage.getBool4();
                StringBuilder sbM = CarrierTextManagerLogger$$ExternalSyntheticOutline0.m("cameraProtectionShownOrHidden showAnimationNow: ", str1, ", isFaceDetectionRunning: ", bool1, ", isBiometricPromptShowing: ");
                sbM.append(bool2);
                sbM.append(", faceAuthenticated: ");
                sbM.append(str2);
                sbM.append(", isCameraActive: ");
                return BiometricUnlockLogger$$ExternalSyntheticOutline0.m(sbM, bool3, ", currentState: ", bool4);
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                return TraceContextElement$$ExternalSyntheticOutline0.m("Bounding rect ", logMessage.getStr1(), " : ", logMessage.getStr2());
            default:
                return TextFieldBuffer$$ExternalSyntheticOutline0.m("Rotation changed, deferring ", logMessage.getInt2(), logMessage.getInt2(), ", staying at ");
        }
    }
}
