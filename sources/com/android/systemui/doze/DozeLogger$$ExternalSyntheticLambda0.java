package com.android.systemui.doze;

import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.TraceContextElement$$ExternalSyntheticOutline0;
import com.android.app.viewcapture.data.ViewNode;
import com.android.keyguard.logging.BiometricMessageDeferralLogger$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.CarrierTextManagerLogger$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.policy.DevicePostureController;
import java.text.SimpleDateFormat;
import java.util.Date;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DozeLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ DozeLogger$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Doze state sent to all DozeMachineParts stateSent=", logMessage.getStr1());
            case 1:
                return TraceContextElement$$ExternalSyntheticOutline0.m("Display state ", logMessage.getBool1() ? "changed" : "requested", " to ", logMessage.getStr1());
            case 2:
                return "Display wakefulness changed, isAwake=" + logMessage.getBool1() + ", reason=" + DozeLog.reasonToString(logMessage.getInt1());
            case 3:
                return KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0.m("Prox changed while pulsing. setIgnoreTouchWhilePulsing=", logMessage.getBool1());
            case 4:
                return KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0.m("Pulse touch modified by prox, disabled=", logMessage.getBool1());
            case 5:
                return "Pulse start, reason=".concat(DozeLog.reasonToString(logMessage.getInt1()));
            case 6:
                return KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0.m("Screen on, pulsing=", logMessage.getBool1());
            case 7:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Pulse dropped, why=", logMessage.getStr1());
            case 8:
                return KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0.m("Keyguard visibility change, isVisible=", logMessage.getBool1());
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                return KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0.m("Dozing=", logMessage.getBool1());
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                return KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0.m("PickupWakeup withinVibrationThreshold=", logMessage.getBool1());
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                return "Pulse finish";
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                return SubMenuBuilder$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Screen off, why=");
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Delaying display state change to: ", logMessage.getStr1(), " due to UDFPS activity");
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                return KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0.m("Keyguard bouncer changed, showing=", logMessage.getBool1());
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                return BiometricMessageDeferralLogger$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "SensorEvent [", "] dropped, reason=", logMessage.getStr1());
            case 16:
                return "Emergency call";
            case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                SimpleDateFormat simpleDateFormat = DozeLoggerKt.DATE_FORMAT;
                return TraceContextElement$$ExternalSyntheticOutline0.m("Time tick scheduledAt=", simpleDateFormat.format(new Date(logMessage.getLong1())), " triggerAt=", simpleDateFormat.format(new Date(logMessage.getLong2())));
            case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                return "Pending unschedule time tick, isPending=" + logMessage.getBool1() + ", isTimeTickScheduled:" + logMessage.getBool2();
            case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                return "Unregister sensor. Success=" + logMessage.getBool1() + " sensor=" + logMessage.getStr1();
            case 20:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Missed AOD time tick by ", logMessage.getStr1());
            case 21:
                String strReasonToString = DozeLog.reasonToString(logMessage.getInt1());
                boolean bool1 = logMessage.getBool1();
                long long1 = logMessage.getLong1();
                StringBuilder sbM = CarrierTextManagerLogger$$ExternalSyntheticOutline0.m("Proximity result reason=", strReasonToString, " near=", bool1, " millis=");
                sbM.append(long1);
                return sbM.toString();
            case 22:
                return KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0.m("Dozing changed dozing=", logMessage.getBool1());
            case 23:
                return "Always on (AOD) suppressed changed, suppressed=" + logMessage.getBool1() + " nextState=" + logMessage.getStr1();
            case 24:
                return TraceContextElement$$ExternalSyntheticOutline0.m("Pulse dropped, cannot pulse from=", logMessage.getStr1(), " state=", logMessage.getStr2());
            case 25:
                return "Register sensor. Success=" + logMessage.getBool1() + " sensor=" + logMessage.getStr1();
            case 26:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Skipping sensor registration because its already registered. sensor=", logMessage.getStr1());
            case 27:
                return TraceContextElement$$ExternalSyntheticOutline0.m("Posture changed, posture=", DevicePostureController.devicePostureToString(logMessage.getInt1()), " partUpdated=", logMessage.getStr1());
            case 28:
                return BiometricUnlockLogger$$ExternalSyntheticOutline0.m(BiometricUnlockLogger$$ExternalSyntheticOutline0.m("Fling expand=", " aboveThreshold=", " thresholdNeeded=", logMessage.getBool1(), logMessage.getBool2()), logMessage.getBool3(), " screenOnFromTouch=", logMessage.getBool4());
            default:
                return "Power save active=" + logMessage.getBool1() + " nextState=" + logMessage.getStr1();
        }
    }
}
