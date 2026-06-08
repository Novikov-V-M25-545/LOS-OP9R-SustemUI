package com.android.wm.shell.sysui;

import com.android.wm.shell.sysui.ShellController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ShellController$ShellInterfaceImpl$$ExternalSyntheticLambda5 implements Runnable {
    public /* synthetic */ ShellController.ShellInterfaceImpl f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ boolean f$3;

    @Override // java.lang.Runnable
    public final void run() {
        ShellController.ShellInterfaceImpl shellInterfaceImpl = this.f$0;
        shellInterfaceImpl.this$0.onKeyguardVisibilityChanged(this.f$1, this.f$2, this.f$3);
    }
}
