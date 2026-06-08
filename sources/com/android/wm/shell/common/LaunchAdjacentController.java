package com.android.wm.shell.common;

import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.protolog.ShellProtoLogGroup;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LaunchAdjacentController {
    public WindowContainerToken container;
    public boolean launchAdjacentEnabled;
    public SyncTransactionQueue syncQueue;

    public final void setLaunchAdjacentEnabled(boolean z) {
        SyncTransactionQueue syncTransactionQueue = this.syncQueue;
        if (this.launchAdjacentEnabled != z) {
            ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_TASK_ORG;
            ProtoLog.d(shellProtoLogGroup, "set launch adjacent flag root enabled=%b", new Object[]{Boolean.valueOf(z)});
            this.launchAdjacentEnabled = z;
            WindowContainerToken windowContainerToken = this.container;
            if (windowContainerToken != null) {
                if (z) {
                    ProtoLog.v(shellProtoLogGroup, "enable launch adjacent flag root container", new Object[0]);
                    WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
                    windowContainerTransaction.setLaunchAdjacentFlagRoot(windowContainerToken);
                    syncTransactionQueue.queue(windowContainerTransaction);
                    return;
                }
                ProtoLog.v(shellProtoLogGroup, "disable launch adjacent flag root container", new Object[0]);
                WindowContainerTransaction windowContainerTransaction2 = new WindowContainerTransaction();
                windowContainerTransaction2.clearLaunchAdjacentFlagRoot(windowContainerToken);
                syncTransactionQueue.queue(windowContainerTransaction2);
            }
        }
    }
}
