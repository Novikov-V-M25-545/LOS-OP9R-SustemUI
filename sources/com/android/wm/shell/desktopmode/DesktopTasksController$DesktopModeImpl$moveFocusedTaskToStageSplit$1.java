package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopTasksController$DesktopModeImpl$moveFocusedTaskToStageSplit$1 implements Runnable {
    public /* synthetic */ int $displayId;
    public /* synthetic */ boolean $leftOrTop;
    public /* synthetic */ DesktopTasksController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        DesktopTasksController desktopTasksController = this.this$0;
        int i = this.$displayId;
        boolean z = this.$leftOrTop;
        ActivityManager.RunningTaskInfo focusedDesktopTask = desktopTasksController.getFocusedDesktopTask(i, desktopTasksController.shellController.mUserId);
        if (focusedDesktopTask != null) {
            desktopTasksController.requestSplit(focusedDesktopTask, z);
        }
    }
}
