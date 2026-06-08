package com.android.wm.shell.hidedisplaycutout;

import com.android.wm.shell.sysui.ShellCommandHandler;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class HideDisplayCutoutController$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ HideDisplayCutoutController f$0;

    @Override // java.lang.Runnable
    public final void run() {
        HideDisplayCutoutController hideDisplayCutoutController = this.f$0;
        ShellCommandHandler shellCommandHandler = hideDisplayCutoutController.mShellCommandHandler;
        HideDisplayCutoutController$$ExternalSyntheticLambda1 hideDisplayCutoutController$$ExternalSyntheticLambda1 = new HideDisplayCutoutController$$ExternalSyntheticLambda1();
        hideDisplayCutoutController$$ExternalSyntheticLambda1.f$0 = hideDisplayCutoutController;
        VarHandle.storeStoreFence();
        shellCommandHandler.addDumpCallback(hideDisplayCutoutController$$ExternalSyntheticLambda1, hideDisplayCutoutController);
        hideDisplayCutoutController.updateStatus();
        hideDisplayCutoutController.mShellController.addConfigurationChangeListener(hideDisplayCutoutController);
    }
}
