package com.android.systemui.volume.shared;

import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import androidx.concurrent.futures.AbstractResolvableFuture$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.CarrierTextManagerLogger$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VolumeLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Volume map update: map=", logMessage.getStr1());
            case 1:
                return CarrierTextManagerLogger$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Set volume: stream=", logMessage.getStr1(), " volume=");
            case 2:
                return KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0.m("Audio sharing state update: state=", logMessage.getBool1());
            case 3:
                return SubMenuBuilder$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Set device volume: volume=");
            case 4:
                return SubMenuBuilder$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Secondary group id in audio sharing update: groupId=");
            case 5:
                return CarrierTextManagerLogger$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Volume update received: stream=", logMessage.getStr1(), " volume=");
            default:
                return AbstractResolvableFuture$$ExternalSyntheticOutline0.m(logMessage.getStr1(), ", fail to check audio sharing availability: e=", logMessage.getStr2());
        }
    }
}
