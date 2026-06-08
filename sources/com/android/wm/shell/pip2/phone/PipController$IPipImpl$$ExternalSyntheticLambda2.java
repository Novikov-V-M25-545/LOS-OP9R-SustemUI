package com.android.wm.shell.pip2.phone;

import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipController$IPipImpl$$ExternalSyntheticLambda2 implements Consumer {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ int f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        boolean z = this.f$0;
        int i = this.f$1;
        PipController pipController = (PipController) obj;
        pipController.getClass();
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -3459105394737332524L, 7, Boolean.valueOf(z), Long.valueOf(i));
        }
        PipTransitionState pipTransitionState = pipController.mPipTransitionState;
        PipController$$ExternalSyntheticLambda5 pipController$$ExternalSyntheticLambda5 = new PipController$$ExternalSyntheticLambda5();
        pipController$$ExternalSyntheticLambda5.f$0 = pipController;
        pipController$$ExternalSyntheticLambda5.f$1 = z;
        pipController$$ExternalSyntheticLambda5.f$2 = i;
        VarHandle.storeStoreFence();
        pipTransitionState.setOnIdlePipTransitionStateRunnable(pipController$$ExternalSyntheticLambda5);
    }
}
