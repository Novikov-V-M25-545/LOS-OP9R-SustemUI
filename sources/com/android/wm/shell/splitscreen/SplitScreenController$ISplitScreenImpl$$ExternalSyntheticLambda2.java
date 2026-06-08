package com.android.wm.shell.splitscreen;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import com.android.internal.logging.InstanceId;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda2 implements Consumer {
    public /* synthetic */ PendingIntent f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ Intent f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ Bundle f$4;
    public /* synthetic */ InstanceId f$5;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        PendingIntent pendingIntent = this.f$0;
        int i = this.f$1;
        Intent intent = this.f$2;
        int i2 = this.f$3;
        Bundle bundle = this.f$4;
        InstanceId instanceId = this.f$5;
        SplitScreenController splitScreenController = (SplitScreenController) obj;
        splitScreenController.getClass();
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -1752260962322402115L, 1, 3L);
        }
        SplitscreenEventLogger splitscreenEventLogger = splitScreenController.mStageCoordinator.mLogger;
        splitscreenEventLogger.mEnterSessionId = instanceId;
        splitscreenEventLogger.mEnterReason = 3;
        splitScreenController.startIntent(pendingIntent, i, intent, i2, bundle, null, -1);
    }
}
