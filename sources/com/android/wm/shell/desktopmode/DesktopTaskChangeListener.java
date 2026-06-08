package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.app.ActivityTaskManager;
import android.window.DesktopExperienceFlags;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellController;
import java.util.Set;
import kotlin.jvm.internal.SpreadBuilder;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopTaskChangeListener {
    public DesktopState desktopState;
    public DesktopUserRepositories desktopUserRepositories;
    public Set perceptibleTasks;
    public ShellController shellController;

    public static void logD(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strConcat = "%s: ".concat(str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "DesktopTaskChangeListener", objArr);
        ProtoLog.d(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public static void logE(Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "DesktopTaskChangeListener", objArr);
        ProtoLog.e(shellProtoLogGroup, "%s: Trying to add freeform DesktopWallpaperActivity to DesktopRepository, returning early instead", spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public final boolean isTaskPerceptible(int i) {
        return this.perceptibleTasks.contains(Integer.valueOf(i));
    }

    public final void onTaskMovingToBack(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (!this.desktopState.isDesktopModeSupportedOnDisplay(runningTaskInfo.displayId) && DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
            logD("onTaskMovingToBack for taskId=%d, displayId=%d - desktop not supported", Integer.valueOf(runningTaskInfo.taskId), Integer.valueOf(runningTaskInfo.displayId));
            return;
        }
        DesktopRepository profile = this.desktopUserRepositories.getProfile(runningTaskInfo.userId);
        boolean zIsFreeform = runningTaskInfo.isFreeform();
        boolean zIsActiveTask = profile.isActiveTask(runningTaskInfo.taskId);
        logD("onTaskMovingToBack for taskId=%d, displayId=%d userId=%s currentUserId=%d parentTaskId=%d isFreeform=%b isActive=%b", Integer.valueOf(runningTaskInfo.taskId), Integer.valueOf(runningTaskInfo.displayId), Integer.valueOf(runningTaskInfo.userId), Integer.valueOf(this.shellController.mUserId), Integer.valueOf(runningTaskInfo.parentTaskId), Boolean.valueOf(zIsFreeform), Boolean.valueOf(zIsActiveTask));
        if (zIsActiveTask) {
            profile.updateTask(runningTaskInfo.configuration.windowConfiguration.getBounds(), runningTaskInfo.displayId, runningTaskInfo.taskId, false);
        }
    }

    public final void removeTask(DesktopRepository desktopRepository, int i, boolean z) {
        if (z) {
            desktopRepository.removeClosingTask(i);
        } else {
            desktopRepository.removeTask(i);
            ActivityTaskManager.getService().setTaskIsPerceptible(i, false);
        }
        this.perceptibleTasks.remove(Integer.valueOf(i));
    }
}
