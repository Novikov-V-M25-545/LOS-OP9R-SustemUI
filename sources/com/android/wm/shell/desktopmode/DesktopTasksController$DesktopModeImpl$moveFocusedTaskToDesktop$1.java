package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.os.IBinder;
import com.android.wm.shell.shared.desktopmode.DesktopModeTransitionSource;
import com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopTasksController$DesktopModeImpl$moveFocusedTaskToDesktop$1 implements Runnable {
    public /* synthetic */ int $displayId;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DesktopTasksController this$0;

    public /* synthetic */ DesktopTasksController$DesktopModeImpl$moveFocusedTaskToDesktop$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                DesktopTasksController desktopTasksController = this.this$0;
                int i = this.$displayId;
                DesktopModeTransitionSource desktopModeTransitionSource = DesktopModeTransitionSource.KEYBOARD_SHORTCUT;
                List focusedNonDesktopTasks = desktopTasksController.getFocusedNonDesktopTasks(i, desktopTasksController.shellController.mUserId);
                ArrayList arrayList = (ArrayList) focusedNonDesktopTasks;
                int size = arrayList.size();
                if (size != 0) {
                    if (size != 1) {
                        if (size != 2) {
                            DesktopTasksController.logW$3("DesktopTasksController: Cannot enter desktop, expected less than 3 focused tasks but found %d", Integer.valueOf(arrayList.size()));
                            break;
                        } else {
                            IBinder iBinder = DesktopTasksController.SYNTHETIC_TRANSITION;
                            ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) arrayList.get(0);
                            ActivityManager.RunningTaskInfo runningTaskInfo2 = (ActivityManager.RunningTaskInfo) arrayList.get(1);
                            if (runningTaskInfo.taskId == runningTaskInfo2.parentTaskId) {
                                runningTaskInfo = runningTaskInfo2;
                            }
                            if (!desktopTasksController.desktopModeCompatPolicy.shouldDisableDesktopEntryPoints(runningTaskInfo)) {
                                DesktopTasksController.moveTaskToDefaultDeskAndActivate$default(desktopTasksController, runningTaskInfo.taskId, desktopModeTransitionSource, null, null, 26);
                                break;
                            }
                        }
                    } else {
                        ActivityManager.RunningTaskInfo runningTaskInfo3 = (ActivityManager.RunningTaskInfo) CollectionsKt.single(focusedNonDesktopTasks);
                        if (!desktopTasksController.desktopModeCompatPolicy.shouldDisableDesktopEntryPoints(runningTaskInfo3)) {
                            DesktopTasksController.moveTaskToDefaultDeskAndActivate$default(desktopTasksController, runningTaskInfo3.taskId, desktopModeTransitionSource, null, null, 26);
                            break;
                        }
                    }
                }
                break;
            default:
                DesktopTasksController desktopTasksController2 = this.this$0;
                int i2 = this.$displayId;
                DesktopModeTransitionSource desktopModeTransitionSource2 = DesktopModeTransitionSource.KEYBOARD_SHORTCUT;
                ActivityManager.RunningTaskInfo focusedDesktopTask = desktopTasksController2.getFocusedDesktopTask(i2, desktopTasksController2.shellController.mUserId);
                if (focusedDesktopTask != null) {
                    DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel = desktopTasksController2.snapEventHandler;
                    if (desktopModeWindowDecorViewModel == null) {
                        desktopModeWindowDecorViewModel = null;
                    }
                    desktopModeWindowDecorViewModel.removeTaskIfTiled(i2, focusedDesktopTask.taskId);
                    desktopTasksController2.moveToFullscreenWithAnimation(focusedDesktopTask, focusedDesktopTask.positionInParent, desktopModeTransitionSource2, null);
                }
                break;
        }
    }
}
