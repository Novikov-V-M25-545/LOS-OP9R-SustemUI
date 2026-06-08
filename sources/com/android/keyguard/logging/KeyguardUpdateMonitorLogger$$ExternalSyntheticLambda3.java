package com.android.keyguard.logging;

import android.support.v4.media.session.MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import com.android.app.viewcapture.data.ViewNode;
import com.android.keyguard.ClockEventController$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                String str1 = logMessage.getStr1();
                String str2 = logMessage.getStr2();
                boolean bool1 = logMessage.getBool1();
                StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("reportUserRequestedUnlock origin=", str1, " reason=", str2, " dismissKeyguard=");
                sbM.append(bool1);
                return sbM.toString();
            case 1:
                return "userStopped userId: " + logMessage.getInt1() + " isUnlocked: " + logMessage.getBool1();
            case 2:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("notifying about enrollments changed: ", logMessage.getStr1());
            case 3:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("received broadcast ", logMessage.getStr1());
            case 4:
                return "Face detected: userId: " + logMessage.getInt1() + ", isStrongBiometric: " + logMessage.getBool1();
            case 5:
                return SubMenuBuilder$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Fingerprint disabled by DPM for userId: ");
            case 6:
                return SubMenuBuilder$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "onUdfpsPointerDown, sensorId: ");
            case 7:
                boolean bool12 = logMessage.getBool1();
                int int1 = logMessage.getInt1();
                long long1 = logMessage.getLong1();
                String str12 = logMessage.getStr1();
                int int2 = logMessage.getInt2();
                long long2 = logMessage.getLong2();
                StringBuilder sb = new StringBuilder("handleBatteryUpdate: isNotNull: ");
                sb.append(bool12);
                sb.append(" BatteryStatus{status= ");
                sb.append(int1);
                sb.append(", level=");
                sb.append(long1);
                sb.append(", plugged=");
                sb.append(str12);
                sb.append(", chargingStatus=");
                sb.append(int2);
                sb.append(", maxChargingWattage= ");
                return MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(long2, "}", sb);
            case 8:
                return SubMenuBuilder$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Face authenticated for wrong user: ");
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                int int22 = logMessage.getInt2();
                int int12 = logMessage.getInt1();
                String str13 = logMessage.getStr1();
                StringBuilder sbM2 = MutableObjectList$$ExternalSyntheticOutline0.m(int22, int12, "Fingerprint scheduling retry auth after ", " ms due to(", ") -> ");
                sbM2.append(str13);
                return sbM2.toString();
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                return SubMenuBuilder$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Face auth succeeded for user ");
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                return CarrierTextManagerLogger$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Face error received: ", logMessage.getStr1(), " msgId= ");
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                return CarrierTextManagerLogger$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Fingerprint error received: ", logMessage.getStr1(), " msgId= ");
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                return "Fingerprint auth successful: userId: " + logMessage.getInt1() + ", isStrongBiometric: " + logMessage.getBool1();
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                return "userUnlockedInitialState userId: " + logMessage.getInt1() + " isUnlocked: " + logMessage.getBool1();
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                return KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0.m("DEVICE_PROVISIONED state = ", logMessage.getBool1());
            case 16:
                return ClockEventController$$ExternalSyntheticOutline0.m("onAuthInterruptDetected(", ")", logMessage.getBool1());
            case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                return "handlePrimaryBouncerChanged primaryBouncerIsOrWillBeShowing=" + logMessage.getBool1() + " primaryBouncerFullyShown=" + logMessage.getBool2();
            case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("initiate active unlock triggerReason=", logMessage.getStr1());
            case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                return KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0.m("Updating mAssistantVisible to new value: ", logMessage.getBool1());
            default:
                return "Cancellation signal is not null, high chance of bug in fp auth lifecycle management. FP state: " + logMessage.getInt1() + ", unlockPossible: " + logMessage.getBool1();
        }
    }
}
