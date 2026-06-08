package com.android.wm.shell;

import android.app.ActivityManager;
import android.os.RemoteException;
import android.util.Slog;
import com.android.wm.shell.recents.RecentTasksController;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ShellTaskOrganizer$$ExternalSyntheticLambda1 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ActivityManager.RunningTaskInfo f$0;

    public /* synthetic */ ShellTaskOrganizer$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        ActivityManager.RunningTaskInfo runningTaskInfo = this.f$0;
        RecentTasksController recentTasksController = (RecentTasksController) obj;
        switch (i) {
            case 0:
                int i2 = ShellTaskOrganizer.$r8$clinit;
                recentTasksController.notifyRecentTasksChanged();
                if (recentTasksController.mListener != null && recentTasksController.shouldEnableRunningTasksForDesktopMode() && runningTaskInfo.realActivity != null && !RecentTasksController.excludeTaskFromGeneratedList(runningTaskInfo)) {
                    try {
                        recentTasksController.mListener.onRunningTaskChanged(runningTaskInfo);
                    } catch (RemoteException e) {
                        Slog.w("RecentTasksController", "Failed call onRunningTaskChanged", e);
                        return;
                    }
                    break;
                }
                break;
            default:
                int i3 = ShellTaskOrganizer.$r8$clinit;
                recentTasksController.getClass();
                recentTasksController.removeSplitPair(runningTaskInfo.taskId);
                if (recentTasksController.mListener != null && recentTasksController.shouldEnableRunningTasksForDesktopMode() && runningTaskInfo.realActivity != null && !RecentTasksController.excludeTaskFromGeneratedList(runningTaskInfo)) {
                    try {
                        recentTasksController.mListener.onRunningTaskVanished(runningTaskInfo);
                    } catch (RemoteException e2) {
                        Slog.w("RecentTasksController", "Failed call onRunningTaskVanished", e2);
                    }
                }
                recentTasksController.notifyRecentTasksChanged();
                break;
        }
    }
}
