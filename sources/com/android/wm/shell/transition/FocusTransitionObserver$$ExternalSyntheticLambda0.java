package com.android.wm.shell.transition;

import com.android.wm.shell.sysui.ShellCommandHandler;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class FocusTransitionObserver$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ FocusTransitionObserver f$0;

    @Override // java.lang.Runnable
    public final void run() {
        FocusTransitionObserver focusTransitionObserver = this.f$0;
        ShellCommandHandler shellCommandHandler = focusTransitionObserver.mShellCommandHandler;
        FocusTransitionObserver$$ExternalSyntheticLambda1 focusTransitionObserver$$ExternalSyntheticLambda1 = new FocusTransitionObserver$$ExternalSyntheticLambda1(0);
        focusTransitionObserver$$ExternalSyntheticLambda1.f$0 = focusTransitionObserver;
        VarHandle.storeStoreFence();
        shellCommandHandler.addDumpCallback(focusTransitionObserver$$ExternalSyntheticLambda1, focusTransitionObserver);
    }
}
