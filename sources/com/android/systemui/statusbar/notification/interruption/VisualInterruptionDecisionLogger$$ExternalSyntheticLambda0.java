package com.android.systemui.statusbar.notification.interruption;

import androidx.compose.animation.core.TransitionKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VisualInterruptionDecisionLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return "HUN feature is now ".concat(logMessage.getBool1() ? "enabled" : "disabled");
            case 1:
                return KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0.m("Cooldown enabled: ", logMessage.getBool1());
            case 2:
                return "dismissing all HUNs since feature was disabled";
            case 3:
                String str = logMessage.getBool1() ? "allowed" : "suppressed";
                String str1 = logMessage.getStr1();
                String str2 = logMessage.getStr2();
                String str3 = logMessage.getStr3();
                StringBuilder sb = new StringBuilder();
                sb.append(str1);
                sb.append(" ");
                sb.append(str);
                sb.append(": ");
                sb.append(str2);
                return TransitionKt$$ExternalSyntheticOutline0.m(sb, " (key=", str3, ")");
            default:
                return MediaType$$ExternalSyntheticOutline0.m(TrackGroup$$ExternalSyntheticOutline0.m("FSI ", logMessage.getBool1() ? "allowed" : logMessage.getBool2() ? "suppressed only by DND" : "suppressed", ": ", logMessage.getStr1(), " (key="), logMessage.getStr2(), ")");
        }
    }
}
