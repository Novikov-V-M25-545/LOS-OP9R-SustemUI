package com.android.wm.shell.common.pip;

import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.common.pip.PipPerfHintController;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipPerfHintController$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ PipPerfHintController.PipHighPerfSession f$0;
    public /* synthetic */ Consumer f$1;

    @Override // java.lang.Runnable
    public final void run() {
        PipPerfHintController.PipHighPerfSession pipHighPerfSession = this.f$0;
        Consumer consumer = this.f$1;
        if (PipPerfHintController.PipHighPerfSession.sActiveSessions.containsKey(pipHighPerfSession)) {
            pipHighPerfSession.close();
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -3814674303351573385L, 0, "PipPerfHintController", pipHighPerfSession.toString());
            }
            consumer.accept(pipHighPerfSession);
        }
    }
}
