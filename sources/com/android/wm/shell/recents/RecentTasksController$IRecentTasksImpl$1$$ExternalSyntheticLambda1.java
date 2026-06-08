package com.android.wm.shell.recents;

import android.app.ActivityManager;
import com.android.wm.shell.common.SingleInstanceRemoteListener;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RecentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda1 implements SingleInstanceRemoteListener.RemoteCall {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ActivityManager.RunningTaskInfo f$0;

    @Override // com.android.wm.shell.common.SingleInstanceRemoteListener.RemoteCall
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        ActivityManager.RunningTaskInfo runningTaskInfo = this.f$0;
        IRecentTasksListener iRecentTasksListener = (IRecentTasksListener) obj;
        switch (i) {
            case 0:
                iRecentTasksListener.onRunningTaskAppeared(runningTaskInfo);
                break;
            case 1:
                iRecentTasksListener.onRunningTaskVanished(runningTaskInfo);
                break;
            case 2:
                iRecentTasksListener.onTaskInfoChanged(runningTaskInfo);
                break;
            default:
                iRecentTasksListener.onRunningTaskChanged(runningTaskInfo);
                break;
        }
    }
}
