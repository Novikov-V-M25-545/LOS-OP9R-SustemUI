package com.android.systemui.broadcast.logging;

import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricMessageDeferralLogger$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.CarrierTextManagerLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__IndentKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BroadcastDispatcherLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ BroadcastDispatcherLogger$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return CarrierTextManagerLogger$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Receiver ", logMessage.getStr1(), " tagged for removal from user ");
            case 1:
                return CarrierTextManagerLogger$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Receiver ", logMessage.getStr1(), " has been completely removed for user ");
            case 2:
                String str1 = logMessage.getStr1();
                String str2 = logMessage.getStr2();
                int int1 = logMessage.getInt1();
                StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("Receiver ", str1, " (", str2, ") registered for user ");
                sbM.append(int1);
                return sbM.toString();
            case 3:
                return CarrierTextManagerLogger$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Receiver ", logMessage.getStr1(), " unregistered for user ");
            case 4:
                int int12 = logMessage.getInt1();
                String str22 = logMessage.getStr2();
                String str12 = logMessage.getStr1();
                StringBuilder sbM2 = BiometricUnlockLogger$$ExternalSyntheticOutline0.m(int12, "\n                Receiver registered with Context for user ", ". Flags=", str22, "\n                ");
                sbM2.append(str12);
                sbM2.append("\n            ");
                return StringsKt__IndentKt.trimIndent(sbM2.toString());
            case 5:
                return BiometricMessageDeferralLogger$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Receiver unregistered with Context for user ", ", action ", logMessage.getStr1());
            case 6:
                int int13 = logMessage.getInt1();
                String str13 = logMessage.getStr1();
                String str23 = logMessage.getStr2();
                StringBuilder sbM3 = BiometricUnlockLogger$$ExternalSyntheticOutline0.m(int13, "Broadcast ", " (", str13, ") dispatched to ");
                sbM3.append(str23);
                return sbM3.toString();
            default:
                int int14 = logMessage.getInt1();
                int int2 = logMessage.getInt2();
                String str14 = logMessage.getStr1();
                StringBuilder sbM4 = MutableObjectList$$ExternalSyntheticOutline0.m(int14, int2, "[", "] Broadcast received for user ", ": ");
                sbM4.append(str14);
                return sbM4.toString();
        }
    }
}
