package com.android.wm.shell.pip.phone;

import com.android.systemui.wmshell.WMShell;
import com.android.wm.shell.pip.phone.PipController;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipController$PipImpl$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ PipController.PipImpl f$0;
    public /* synthetic */ WMShell.AnonymousClass7 f$1;
    public /* synthetic */ Executor f$2;

    @Override // java.lang.Runnable
    public final void run() {
        PipController.PipImpl pipImpl = this.f$0;
        pipImpl.this$0.mPipTransitionController.mPipTransitionCallbacks.put(this.f$1, this.f$2);
    }
}
