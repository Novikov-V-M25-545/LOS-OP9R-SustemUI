package com.android.systemui.statusbar.window;

import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StatusBarWindowControllerImpl$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return "ForcedVisible set to " + logMessage.getBool1();
            case 1:
                return "Status bar window state(display=" + logMessage.getInt1() + ").  ForcedVisible=" + logMessage.getBool1() + " LaunchAnimRunning=" + logMessage.getBool2() + " OngoingProcessRequiresVisible=" + logMessage.getBool3();
            case 2:
                return "OngoingProcessRequiresVisible set to " + logMessage.getBool1();
            default:
                return "LaunchAnimRunning set to " + logMessage.getBool1();
        }
    }
}
