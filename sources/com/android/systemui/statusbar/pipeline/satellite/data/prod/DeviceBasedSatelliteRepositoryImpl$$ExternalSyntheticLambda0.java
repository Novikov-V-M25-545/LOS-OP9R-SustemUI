package com.android.systemui.statusbar.pipeline.satellite.data.prod;

import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import com.android.app.viewcapture.data.ViewNode;
import com.android.keyguard.logging.KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DeviceBasedSatelliteRepositoryImpl$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return "Satellite manager is null";
            case 1:
                return PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0.m("Waiting ", " ms before checking for satellite support", logMessage.getLong1());
            case 2:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Checked for system support. support=", logMessage.getStr1());
            case 3:
                return SubMenuBuilder$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "onSatelliteModemStateChanged: state=");
            case 4:
                return "registerForCommunicationAccessStateChanged";
            case 5:
                return "unRegisterForCommunicationAccessStateChanged";
            case 6:
                return KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0.m("onSatelliteCommunicationAccessAllowedStateChanged: ", logMessage.getBool1());
            case 7:
                return "registerForSupportedStateChanged";
            case 8:
                return "unregisterForSupportedStateChanged";
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                return "registerForProvisionStateChanged";
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                return "unregisterForProvisionStateChanged";
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                return "Registered for signal strength successfully";
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                return "Unregistered for signal strength successfully";
            default:
                return SubMenuBuilder$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "onNtnSignalStrengthChanged: level=");
        }
    }
}
