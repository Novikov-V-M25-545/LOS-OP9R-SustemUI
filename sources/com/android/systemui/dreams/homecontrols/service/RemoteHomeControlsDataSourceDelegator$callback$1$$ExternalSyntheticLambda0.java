package com.android.systemui.dreams.homecontrols.service;

import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RemoteHomeControlsDataSourceDelegator$callback$1$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return SubMenuBuilder$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Service disconnected with reason ");
            default:
                return KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0.m("Remote service connection active: ", logMessage.getBool1());
        }
    }
}
