package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.desktopmode.common.ToggleTaskSizeInteraction;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopModeKeyGestureHandler$handleKeyGestureEvent$6$1 implements Runnable {
    public /* synthetic */ DisplayLayout $displayLayout;
    public /* synthetic */ ActivityManager.RunningTaskInfo $taskInfo;
    public /* synthetic */ DesktopModeKeyGestureHandler this$0;

    @Override // java.lang.Runnable
    public final void run() {
        DesktopTasksController desktopTasksController = (DesktopTasksController) this.this$0.desktopTasksController.get();
        ActivityManager.RunningTaskInfo runningTaskInfo = this.$taskInfo;
        boolean zIsTaskMaximized = DesktopModeUtils.isTaskMaximized(runningTaskInfo, this.$displayLayout);
        desktopTasksController.toggleDesktopTaskSize(runningTaskInfo, new ToggleTaskSizeInteraction(zIsTaskMaximized ? ToggleTaskSizeInteraction.Direction.RESTORE : ToggleTaskSizeInteraction.Direction.MAXIMIZE, ToggleTaskSizeInteraction.Source.KEYBOARD_SHORTCUT, DesktopModeEventLogger$Companion$InputMethod.KEYBOARD, null));
    }
}
