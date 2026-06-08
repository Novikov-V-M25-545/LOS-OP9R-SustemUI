package com.android.wm.shell.sysui;

import android.content.res.Configuration;
import android.os.Bundle;
import com.android.wm.shell.sysui.ShellController;
import java.io.PrintWriter;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ShellController$ShellInterfaceImpl$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ShellController.ShellInterfaceImpl f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ ShellController$ShellInterfaceImpl$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ShellController.ShellInterfaceImpl shellInterfaceImpl = this.f$0;
                ShellController.m2646$$Nest$mhandleDump(shellInterfaceImpl.this$0, (PrintWriter) this.f$1);
                break;
            case 1:
                ShellController.ShellInterfaceImpl shellInterfaceImpl2 = this.f$0;
                shellInterfaceImpl2.this$0.onConfigurationChanged((Configuration) this.f$1);
                break;
            case 2:
                ShellController.ShellInterfaceImpl shellInterfaceImpl3 = this.f$0;
                shellInterfaceImpl3.this$0.createExternalInterfaces((Bundle) this.f$1);
                break;
            default:
                ShellController.ShellInterfaceImpl shellInterfaceImpl4 = this.f$0;
                shellInterfaceImpl4.this$0.onUserProfilesChanged((List) this.f$1);
                break;
        }
    }
}
