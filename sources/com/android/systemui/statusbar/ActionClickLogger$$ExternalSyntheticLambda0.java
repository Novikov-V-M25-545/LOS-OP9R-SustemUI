package com.android.systemui.statusbar;

import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.CarrierTextManagerLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ActionClickLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                String str1 = logMessage.getStr1();
                String str3 = logMessage.getStr3();
                int int1 = logMessage.getInt1();
                StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("ACTION CLICK ", str1, " for pending intent ", str3, " at index ");
                sbM.append(int1);
                return sbM.toString();
            case 1:
                return CarrierTextManagerLogger$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "  [Action click] Triggered remote input (for ", logMessage.getStr1(), ") at index ");
            case 2:
                return CarrierTextManagerLogger$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "  [Action click] Keyguard dismissed, calling default handler for intent ", logMessage.getStr1(), " at index ");
            case 3:
                return ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "  [Action click] Intent ", logMessage.getStr1(), " at index ", " launches an activity, dismissing keyguard first...");
            default:
                String str2 = logMessage.getStr2();
                String str12 = logMessage.getStr1();
                return FixedIntInsets$$ExternalSyntheticOutline0.m(TrackGroup$$ExternalSyntheticOutline0.m("  [Action click] Launching intent ", str2, " via default handler (for ", str12, " at index "), logMessage.getInt1(), ")");
        }
    }
}
