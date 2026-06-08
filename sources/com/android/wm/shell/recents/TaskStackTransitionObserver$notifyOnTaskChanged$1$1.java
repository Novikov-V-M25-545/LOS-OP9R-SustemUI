package com.android.wm.shell.recents;

import android.app.ActivityManager;
import android.os.RemoteException;
import android.util.Slog;
import android.window.DesktopModeFlags;
import com.android.wm.shell.shared.GroupedTaskInfo;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TaskStackTransitionObserver$notifyOnTaskChanged$1$1 implements Runnable {
    public /* synthetic */ RecentTasksController $listener;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ActivityManager.RunningTaskInfo $taskInfo;

    public /* synthetic */ TaskStackTransitionObserver$notifyOnTaskChanged$1$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                RecentTasksController recentTasksController = this.$listener;
                ActivityManager.RunningTaskInfo runningTaskInfo = this.$taskInfo;
                if (recentTasksController.mListener != null && DesktopModeFlags.ENABLE_TASK_STACK_OBSERVER_IN_SHELL.isTrue() && runningTaskInfo.realActivity != null && !RecentTasksController.excludeTaskFromGeneratedList(runningTaskInfo)) {
                    try {
                        recentTasksController.mListener.onTaskInfoChanged(runningTaskInfo);
                    } catch (RemoteException e) {
                        Slog.w("RecentTasksController", "Failed call onTaskInfoChanged", e);
                        return;
                    }
                    break;
                }
                break;
            default:
                RecentTasksController recentTasksController2 = this.$listener;
                ActivityManager.RunningTaskInfo runningTaskInfo2 = this.$taskInfo;
                if (recentTasksController2.mListener != null && DesktopModeFlags.ENABLE_TASK_STACK_OBSERVER_IN_SHELL.isTrue() && runningTaskInfo2.realActivity != null && !RecentTasksController.excludeTaskFromGeneratedList(runningTaskInfo2)) {
                    try {
                        recentTasksController2.mListener.onTaskMovedToFront(new GroupedTaskInfo(-1, -1, List.of(runningTaskInfo2), null, 1, null));
                    } catch (RemoteException e2) {
                        Slog.w("RecentTasksController", "Failed call onTaskMovedToFront", e2);
                    }
                    break;
                }
                break;
        }
    }
}
