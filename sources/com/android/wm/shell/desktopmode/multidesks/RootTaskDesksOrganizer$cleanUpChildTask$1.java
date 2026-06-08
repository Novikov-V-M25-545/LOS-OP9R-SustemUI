package com.android.wm.shell.desktopmode.multidesks;

import android.app.ActivityManager;
import android.window.DesktopExperienceFlags;
import com.android.wm.shell.desktopmode.DesktopTaskChangeListener;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RootTaskDesksOrganizer$cleanUpChildTask$1 implements Consumer {
    public /* synthetic */ ActivityManager.RunningTaskInfo $taskInfo;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        DesktopTaskChangeListener desktopTaskChangeListener = (DesktopTaskChangeListener) obj;
        ActivityManager.RunningTaskInfo runningTaskInfo = this.$taskInfo;
        desktopTaskChangeListener.getClass();
        DesktopTaskChangeListener.logD("onNonTransitionTaskClosing for taskId=%d, displayId=%d", Integer.valueOf(runningTaskInfo.taskId), Integer.valueOf(runningTaskInfo.displayId));
        if (DesktopExperienceFlags.ENABLE_DESKTOP_INVISIBLE_TASK_REMOVAL_CLEANUP_BUGFIX.isTrue()) {
            DesktopRepository profile = desktopTaskChangeListener.desktopUserRepositories.getProfile(runningTaskInfo.userId);
            if (profile.getDeskIdForTask(runningTaskInfo.taskId) == null || profile.isVisibleTask(runningTaskInfo.taskId)) {
                return;
            }
            profile.removeClosingTask(runningTaskInfo.taskId);
            profile.removeTask(runningTaskInfo.taskId);
        }
    }
}
