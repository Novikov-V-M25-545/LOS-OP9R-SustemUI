package com.android.wm.shell.splitscreen;

import android.os.Bundle;
import android.os.UserHandle;
import com.android.internal.logging.InstanceId;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda16 implements Consumer {
    public /* synthetic */ String f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ Bundle f$3;
    public /* synthetic */ UserHandle f$4;
    public /* synthetic */ InstanceId f$5;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        String str = this.f$0;
        String str2 = this.f$1;
        int i = this.f$2;
        Bundle bundle = this.f$3;
        UserHandle userHandle = this.f$4;
        InstanceId instanceId = this.f$5;
        SplitScreenController splitScreenController = (SplitScreenController) obj;
        splitScreenController.getClass();
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -7987057462806301533L, 1, 3L);
        }
        SplitscreenEventLogger splitscreenEventLogger = splitScreenController.mStageCoordinator.mLogger;
        splitscreenEventLogger.mEnterSessionId = instanceId;
        splitscreenEventLogger.mEnterReason = 3;
        splitScreenController.startShortcut(str, str2, i, bundle, userHandle);
    }
}
