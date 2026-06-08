package com.android.wm.shell.freeform;

import android.app.ActivityManager;
import com.android.wm.shell.desktopmode.DesktopTaskChangeListener;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class FreeformTaskListener$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ActivityManager.RunningTaskInfo f$0;

    public /* synthetic */ FreeformTaskListener$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        ActivityManager.RunningTaskInfo runningTaskInfo = this.f$0;
        switch (i) {
            case 0:
                ((DesktopTasksController) obj).onTaskInfoChanged(runningTaskInfo);
                break;
            case 1:
                ((DesktopTaskChangeListener) obj).getClass();
                DesktopTaskChangeListener.logD("onNonTransitionTaskChanging for taskId=%d, displayId=%d", Integer.valueOf(runningTaskInfo.taskId), Integer.valueOf(runningTaskInfo.displayId));
                break;
            default:
                ((DesktopUserRepositories) obj).getProfile(runningTaskInfo.userId).addTask(runningTaskInfo.configuration.windowConfiguration.getBounds(), runningTaskInfo.displayId, runningTaskInfo.taskId, runningTaskInfo.isVisible);
                break;
        }
    }
}
