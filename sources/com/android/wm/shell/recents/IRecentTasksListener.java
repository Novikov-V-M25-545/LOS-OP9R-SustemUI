package com.android.wm.shell.recents;

import android.app.ActivityManager;
import android.os.IInterface;
import com.android.wm.shell.shared.GroupedTaskInfo;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface IRecentTasksListener extends IInterface {
    void onRecentTasksChanged();

    void onRunningTaskAppeared(ActivityManager.RunningTaskInfo runningTaskInfo);

    void onRunningTaskChanged(ActivityManager.RunningTaskInfo runningTaskInfo);

    void onRunningTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo);

    void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo);

    void onTaskMovedToFront(GroupedTaskInfo groupedTaskInfo);

    void onVisibleTasksChanged(GroupedTaskInfo[] groupedTaskInfoArr);
}
