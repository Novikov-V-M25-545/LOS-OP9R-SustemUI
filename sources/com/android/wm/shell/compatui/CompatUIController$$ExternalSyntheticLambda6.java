package com.android.wm.shell.compatui;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CompatUIController$$ExternalSyntheticLambda6 implements Runnable {
    public /* synthetic */ CompatUIController f$0;

    @Override // java.lang.Runnable
    public final void run() {
        CompatUIController compatUIController = this.f$0;
        compatUIController.mShellController.addKeyguardChangeListener(compatUIController);
        compatUIController.mDisplayController.addDisplayWindowListener(compatUIController);
        compatUIController.mImeController.addPositionProcessor(compatUIController);
        CompatUIShellCommandHandler compatUIShellCommandHandler = compatUIController.mCompatUIShellCommandHandler;
        compatUIShellCommandHandler.mShellCommandHandler.addCommandCallback("compatui", compatUIShellCommandHandler, compatUIShellCommandHandler);
    }
}
