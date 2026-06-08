package com.android.wm.shell.dagger;

import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.ProtoLogController;
import com.android.wm.shell.ProtoLogController$$ExternalSyntheticLambda0;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellBaseModule_ProvideProtoLogControllerFactory implements Provider {
    public static ProtoLogController provideProtoLogController(ShellInit shellInit, ShellCommandHandler shellCommandHandler) {
        ProtoLogController protoLogController = new ProtoLogController();
        ProtoLogController$$ExternalSyntheticLambda0 protoLogController$$ExternalSyntheticLambda0 = new ProtoLogController$$ExternalSyntheticLambda0();
        protoLogController$$ExternalSyntheticLambda0.f$0 = protoLogController;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(protoLogController$$ExternalSyntheticLambda0, protoLogController);
        protoLogController.mShellCommandHandler = shellCommandHandler;
        protoLogController.mShellProtoLog = ProtoLogImpl_1322769534.getSingleInstance();
        VarHandle.storeStoreFence();
        return protoLogController;
    }
}
