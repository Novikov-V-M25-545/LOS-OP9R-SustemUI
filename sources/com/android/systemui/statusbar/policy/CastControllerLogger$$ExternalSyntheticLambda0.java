package com.android.systemui.statusbar.policy;

import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.TraceContextElement$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricMessageDeferralLogger$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CastControllerLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("onRouteChanged: ", logMessage.getStr1());
            case 1:
                return BiometricMessageDeferralLogger$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "onRouteUnselected(", "): ", logMessage.getStr1());
            case 2:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("stopCasting failed because projection is no longer active: ", logMessage.getStr1());
            case 3:
                return KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0.m("stopCasting. isProjection=", logMessage.getBool1());
            case 4:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("onRouteRemoved: ", logMessage.getStr1());
            case 5:
                return BiometricMessageDeferralLogger$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "onRouteSelected(", "): ", logMessage.getStr1());
            case 6:
                return TraceContextElement$$ExternalSyntheticOutline0.m("setProjection: ", logMessage.getStr1(), " -> ", logMessage.getStr2());
            case 7:
                return "stopCasting is selecting fallback route in MediaRouter";
            default:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("onRouteAdded: ", logMessage.getStr1());
        }
    }
}
