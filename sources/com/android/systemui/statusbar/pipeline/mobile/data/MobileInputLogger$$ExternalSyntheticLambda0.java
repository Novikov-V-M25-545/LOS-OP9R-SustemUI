package com.android.systemui.statusbar.pipeline.mobile.data;

import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import com.android.app.viewcapture.data.ViewNode;
import com.android.keyguard.logging.BiometricMessageDeferralLogger$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MobileInputLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return "Intent received: ACTION_CARRIER_CONFIG_CHANGED";
            case 1:
                return "onCarrierRoamingNtnModeChanged: subId=" + logMessage.getInt1() + " active=" + logMessage.getBool1();
            case 2:
                int int1 = logMessage.getInt1();
                int int2 = logMessage.getInt2();
                String str1 = logMessage.getStr1();
                StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(int1, int2, "onDataConnectionStateChanged: subId=", " dataState=", " networkType=");
                sbM.append(str1);
                return sbM.toString();
            case 3:
                return BiometricMessageDeferralLogger$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "onSignalStrengthsChanged: subId=", " strengths=", logMessage.getStr1());
            case 4:
                return "onDataEnabledChanged: subId=" + logMessage.getInt1() + " enabled=" + logMessage.getBool1();
            case 5:
                return "Intent: ACTION_SERVICE_PROVIDERS_UPDATED. showSpn=" + logMessage.getBool1() + " spn=" + logMessage.getStr1() + " dataSpn=" + logMessage.getStr2() + " showPlmn=" + logMessage.getBool2() + " plmn=" + logMessage.getStr3();
            case 6:
                int int12 = logMessage.getInt1();
                String str12 = logMessage.getStr1();
                boolean bool1 = logMessage.getBool1();
                StringBuilder sbM2 = BiometricUnlockLogger$$ExternalSyntheticOutline0.m(int12, "onDisplayInfoChanged: subId=", " displayInfo=", str12, " isRoaming=");
                sbM2.append(bool1);
                return sbM2.toString();
            case 7:
                return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Found prioritized network (nedId=", ")");
            case 8:
                return TextFieldBuffer$$ExternalSyntheticOutline0.m("onDataActivity: subId=", logMessage.getInt1(), logMessage.getInt2(), " direction=");
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("defaultDataSubRatConfig: ", logMessage.getStr1());
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("defaultMobileIconMapping: ", logMessage.getStr1());
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("defaultMobileIconGroup: ", logMessage.getStr1());
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                return SubMenuBuilder$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "onCarrierConfigChanged: subId=");
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                return TextFieldBuffer$$ExternalSyntheticOutline0.m("onCarrierRoamingNtnSignalStrengthChanged: subId=", logMessage.getInt2(), logMessage.getInt1(), " level=");
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                return "onSubscriptionsChanged";
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Lost prioritized network (nedId=", ")");
            case 16:
                int int13 = logMessage.getInt1();
                boolean bool12 = logMessage.getBool1();
                boolean bool2 = logMessage.getBool2();
                String str13 = logMessage.getStr1();
                StringBuilder sbM3 = KeyguardLogger$$ExternalSyntheticOutline0.m("onServiceStateChanged: subId=", int13, " emergencyOnly=", bool12, " roaming=");
                sbM3.append(bool2);
                sbM3.append(" operator=");
                sbM3.append(str13);
                return sbM3.toString();
            default:
                return "onCarrierNetworkChange: subId=" + logMessage.getInt1() + " active=" + logMessage.getBool1();
        }
    }
}
