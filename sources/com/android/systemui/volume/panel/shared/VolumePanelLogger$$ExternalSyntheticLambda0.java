package com.android.systemui.volume.panel.shared;

import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.CarrierTextManagerLogger$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VolumePanelLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return CarrierTextManagerLogger$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Set volume: stream=", logMessage.getStr1(), " volume=");
            case 1:
                return CarrierTextManagerLogger$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Volume update received: stream=", logMessage.getStr1(), " volume=");
            case 2:
                return CarrierTextManagerLogger$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Volume update received: token=", logMessage.getStr1(), " volume=");
            case 3:
                return logMessage.getStr1() + " isAvailable=" + logMessage.getBool1();
            case 4:
                return SubMenuBuilder$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Volume update received: audio-sharing volume=");
            case 5:
                return SubMenuBuilder$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Set volume: audio-sharing volume=");
            case 6:
                return KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0.m("Global state changed: isVisible=", logMessage.getBool1());
            case 7:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("State changed: ", logMessage.getStr1());
            default:
                return CarrierTextManagerLogger$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Set volume: token=", logMessage.getStr1(), " volume=");
        }
    }
}
