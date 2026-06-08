package com.android.wm.shell.draganddrop;

import android.app.ActivityManager;
import android.app.ActivityTaskManager;
import android.app.PendingIntent;
import android.content.ClipData;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DragSession {
    public ActivityInfo activityInfo;
    public Intent appData;
    public DisplayLayout displayLayout;
    public int hideDragSourceTaskId;
    public PendingIntent launchableIntent;
    public ActivityTaskManager mActivityTaskManager;
    public ClipData mInitialDragData;
    public int mInitialDragFlags;
    public int runningTaskActType;
    public ActivityManager.RunningTaskInfo runningTaskInfo;
    public int runningTaskWinMode;

    public final void updateRunningTask() {
        int i;
        int i2 = this.hideDragSourceTaskId;
        boolean z = i2 != -1;
        List tasks = this.mActivityTaskManager.getTasks(5, false);
        for (int i3 = 0; i3 < tasks.size(); i3++) {
            ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) tasks.get(i3);
            if (!z || i2 != (i = runningTaskInfo.taskId)) {
                if (runningTaskInfo.isVisible && !runningTaskInfo.configuration.windowConfiguration.isAlwaysOnTop()) {
                    this.runningTaskInfo = runningTaskInfo;
                    this.runningTaskWinMode = runningTaskInfo.getWindowingMode();
                    this.runningTaskActType = runningTaskInfo.getActivityType();
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_DRAG_AND_DROP_enabled[0]) {
                        long j = runningTaskInfo.taskId;
                        Intent intent = runningTaskInfo.baseIntent;
                        ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_DRAG_AND_DROP, -2392824589187272349L, 1, Long.valueOf(j), String.valueOf(intent != null ? intent.getComponent() : "null"));
                        return;
                    }
                    return;
                }
            } else if (ProtoLogImpl_1322769534.Cache.WM_SHELL_DRAG_AND_DROP_enabled[0]) {
                long j2 = i;
                Intent intent2 = runningTaskInfo.baseIntent;
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_DRAG_AND_DROP, -8010626571342564658L, 1, Long.valueOf(j2), String.valueOf(intent2 != null ? intent2.getComponent() : "null"));
            }
        }
    }
}
