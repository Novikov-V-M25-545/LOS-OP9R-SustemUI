package com.android.wm.shell.taskview;

import android.util.Log;
import android.window.TaskAppearedInfo;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TaskViewTaskController$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TaskViewTaskController f$0;

    public /* synthetic */ TaskViewTaskController$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        TaskViewTaskController taskViewTaskController = this.f$0;
        switch (i) {
            case 0:
                if (taskViewTaskController.mTaskToken == null) {
                    return;
                }
                taskViewTaskController.mTaskViewController.setTaskViewVisible(taskViewTaskController, true);
                return;
            case 1:
                TaskViewController taskViewController = taskViewTaskController.mTaskViewController;
                if (taskViewController != null) {
                    taskViewController.registerTaskView(taskViewTaskController);
                    return;
                }
                return;
            case 2:
                if (taskViewTaskController.mTaskToken == null) {
                    return;
                }
                taskViewTaskController.mTaskViewController.setTaskViewVisible(taskViewTaskController, false);
                return;
            case 3:
                TaskViewController taskViewController2 = taskViewTaskController.mTaskViewController;
                if (taskViewController2 != null) {
                    taskViewController2.unregisterTaskView(taskViewTaskController);
                }
                ShellTaskOrganizer shellTaskOrganizer = taskViewTaskController.mTaskOrganizer;
                synchronized (shellTaskOrganizer.mLock) {
                    try {
                        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
                            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, -2293990469534138854L, 0, String.valueOf(taskViewTaskController));
                        }
                        for (int size = shellTaskOrganizer.mLaunchCookieToListener.size() - 1; size >= 0; size--) {
                            if (shellTaskOrganizer.mLaunchCookieToListener.valueAt(size) == taskViewTaskController) {
                                shellTaskOrganizer.mLaunchCookieToListener.removeAt(size);
                            }
                        }
                        for (int size2 = shellTaskOrganizer.mPendingTaskToListener.size() - 1; size2 >= 0; size2--) {
                            if (shellTaskOrganizer.mPendingTaskToListener.valueAt(size2) == taskViewTaskController) {
                                shellTaskOrganizer.mPendingTaskToListener.removeAt(size2);
                            }
                        }
                        if (shellTaskOrganizer.mTaskListeners.indexOfValue(taskViewTaskController) == -1) {
                            Log.w("ShellTaskOrganizer", "No registered listener found");
                        } else {
                            ArrayList arrayList = new ArrayList();
                            for (int size3 = shellTaskOrganizer.mTasks.size() - 1; size3 >= 0; size3--) {
                                TaskAppearedInfo taskAppearedInfo = (TaskAppearedInfo) shellTaskOrganizer.mTasks.valueAt(size3);
                                if (shellTaskOrganizer.getTaskListener(taskAppearedInfo.getTaskInfo(), false) == taskViewTaskController) {
                                    arrayList.add(taskAppearedInfo);
                                }
                            }
                            for (int size4 = shellTaskOrganizer.mTaskListeners.size() - 1; size4 >= 0; size4--) {
                                if (shellTaskOrganizer.mTaskListeners.valueAt(size4) == taskViewTaskController) {
                                    shellTaskOrganizer.mTaskListeners.removeAt(size4);
                                }
                            }
                            for (int size5 = arrayList.size() - 1; size5 >= 0; size5--) {
                                TaskAppearedInfo taskAppearedInfo2 = (TaskAppearedInfo) arrayList.get(size5);
                                ShellTaskOrganizer.updateTaskListenerIfNeeded(taskAppearedInfo2.getTaskInfo(), taskAppearedInfo2.getLeash(), null, shellTaskOrganizer.getTaskListener(taskAppearedInfo2.getTaskInfo(), false));
                            }
                        }
                    } finally {
                    }
                }
                taskViewTaskController.resetTaskInfo();
                return;
            case 4:
                taskViewTaskController.mListener.onReleased();
                return;
            case 5:
                taskViewTaskController.mListener.onSurfaceAlreadyCreated();
                return;
            default:
                taskViewTaskController.mListener.onInitialized();
                return;
        }
    }
}
