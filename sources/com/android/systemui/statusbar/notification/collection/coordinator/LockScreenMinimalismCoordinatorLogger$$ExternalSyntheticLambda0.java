package com.android.systemui.statusbar.notification.collection.coordinator;

import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class LockScreenMinimalismCoordinatorLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Unseen notif added: ", logMessage.getStr1());
            case 1:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Unseen notif removed: ", logMessage.getStr1());
            case 2:
                return AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Unseen notif updated: ", logMessage.getStr1());
            case 3:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("New notif is top heads up: ", logMessage.getStr1(), " wasUnseen=", logMessage.getBool1());
            case 4:
                return (logMessage.getBool1() ? "Start" : "Stop").concat(" tracking unseen notifications because of settings change.");
            case 5:
                return SubMenuBuilder$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Shade expanded. Notifications marked as seen: ");
            default:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("Heads up notif has been seen: ", logMessage.getStr1(), " wasUnseen=", logMessage.getBool1());
        }
    }
}
