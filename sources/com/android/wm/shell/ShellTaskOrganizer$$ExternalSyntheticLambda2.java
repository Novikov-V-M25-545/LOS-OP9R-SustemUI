package com.android.wm.shell;

import com.android.wm.shell.compatui.CompatUIController;
import com.android.wm.shell.compatui.api.CompatUIHandler;
import com.android.wm.shell.sysui.ShellCommandHandler;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ShellTaskOrganizer$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ ShellTaskOrganizer f$0;

    @Override // java.lang.Runnable
    public final void run() {
        ShellTaskOrganizer shellTaskOrganizer = this.f$0;
        ShellCommandHandler shellCommandHandler = shellTaskOrganizer.mShellCommandHandler;
        ShellTaskOrganizer$$ExternalSyntheticLambda4 shellTaskOrganizer$$ExternalSyntheticLambda4 = new ShellTaskOrganizer$$ExternalSyntheticLambda4();
        shellTaskOrganizer$$ExternalSyntheticLambda4.f$0 = shellTaskOrganizer;
        VarHandle.storeStoreFence();
        shellCommandHandler.addDumpCallback(shellTaskOrganizer$$ExternalSyntheticLambda4, shellTaskOrganizer);
        CompatUIHandler compatUIHandler = shellTaskOrganizer.mCompatUI;
        if (compatUIHandler != null) {
            ShellTaskOrganizer$$ExternalSyntheticLambda0 shellTaskOrganizer$$ExternalSyntheticLambda0 = new ShellTaskOrganizer$$ExternalSyntheticLambda0(1);
            shellTaskOrganizer$$ExternalSyntheticLambda0.f$0 = shellTaskOrganizer;
            VarHandle.storeStoreFence();
            ((CompatUIController) compatUIHandler).mCallback = shellTaskOrganizer$$ExternalSyntheticLambda0;
        }
        shellTaskOrganizer.registerOrganizer();
    }
}
