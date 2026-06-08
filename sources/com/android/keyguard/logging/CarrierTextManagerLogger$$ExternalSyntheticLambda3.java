package com.android.keyguard.logging;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.TraceContextElement$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CarrierTextManagerLogger$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ CarrierTextManagerLogger$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                String str1 = logMessage.getStr1();
                if (str1 == null) {
                    str1 = "(unknown)";
                }
                return TraceContextElement$$ExternalSyntheticOutline0.m("Stop listening for satellite carrier text. Location=", str1, " Reason=", logMessage.getStr2());
            case 1:
                String str12 = logMessage.getStr1();
                if (str12 == null) {
                    str12 = "(unknown)";
                }
                return CarrierTextManagerLogger$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "updateCarrierText: location=", str12, " numSubs=");
            case 2:
                int int1 = logMessage.getInt1();
                int int2 = logMessage.getInt2();
                String str13 = logMessage.getStr1();
                StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(int1, int2, "┣ updateCarrierText: updating sub=", " simState=", " carrierName=");
                sbM.append(str13);
                return sbM.toString();
            case 3:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("┣ updateCarrierText: using satellite text. text=", logMessage.getStr1());
            case 4:
                return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(CarrierTextManagerLogger$$ExternalSyntheticOutline0.m("┗ updateCarrierText: result=(carrierText=", logMessage.getStr1(), ", anySimReady=", logMessage.getBool1(), ", airplaneMode="), logMessage.getBool2(), ")");
            case 5:
                return "onSimStateChangedCallback: subId=" + logMessage.getLong1() + " slotId=" + logMessage.getInt1() + " simState=" + logMessage.getInt2();
            case 6:
                return "┣ updateCarrierText: found WFC state";
            case 7:
                String str14 = logMessage.getStr1();
                if (str14 == null) {
                    str14 = "(unknown)";
                }
                return "Start listening for satellite carrier text. Location=".concat(str14);
            case 8:
                return TraceContextElement$$ExternalSyntheticOutline0.m("┣ updateCarrierText: getting PLMN/SPN sticky brdcst. plmn=", logMessage.getStr1(), ", spn=", logMessage.getStr1());
            default:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("New satellite text = ", logMessage.getStr1());
        }
    }
}
