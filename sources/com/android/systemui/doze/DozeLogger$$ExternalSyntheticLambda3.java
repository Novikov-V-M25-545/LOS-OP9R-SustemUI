package com.android.systemui.doze;

import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.TraceContextElement$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.CarrierTextManagerLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DozeLogger$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ DozeLogger$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return "Doze screen brightness " + (logMessage.getBool1() ? "set" : "requested") + ", brightness=" + logMessage.getDouble1();
            case 1:
                String str2 = logMessage.getStr2();
                boolean bool1 = logMessage.getBool1();
                String str1 = logMessage.getStr1();
                StringBuilder sbM = CarrierTextManagerLogger$$ExternalSyntheticOutline0.m("Unregister sensor. reason=", str2, ". Success=", bool1, " sensor=");
                sbM.append(str1);
                return sbM.toString();
            case 2:
                return "Notification pulse";
            case 3:
                String str12 = logMessage.getStr1();
                boolean bool12 = logMessage.getBool1();
                String str22 = logMessage.getStr2();
                StringBuilder sbM2 = CarrierTextManagerLogger$$ExternalSyntheticOutline0.m("Pulse-", str12, " dozing=", bool12, " pulseReason=");
                sbM2.append(str22);
                return sbM2.toString();
            case 4:
                return "Sensor triggered, type=".concat(DozeLog.reasonToString(logMessage.getInt1()));
            case 5:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Doze immediately ended due to ", logMessage.getStr1());
            case 6:
                return TraceContextElement$$ExternalSyntheticOutline0.m("Always-on state suppressed, suppressed state=", logMessage.getStr1(), " reason=", logMessage.getStr2());
            case 7:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Doze state changed to ", logMessage.getStr1());
            default:
                return "Doze aod dimming scrim opacity set, opacity=" + logMessage.getDouble1();
        }
    }
}
