package com.android.wm.shell;

import android.os.IBinder;
import android.window.TaskAppearedInfo;
import com.android.wm.shell.ShellTaskOrganizer;
import java.io.PrintWriter;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ShellTaskOrganizer$$ExternalSyntheticLambda4 implements BiConsumer {
    public /* synthetic */ ShellTaskOrganizer f$0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        String str;
        ShellTaskOrganizer shellTaskOrganizer = this.f$0;
        PrintWriter printWriter = (PrintWriter) obj;
        String str2 = (String) obj2;
        synchronized (shellTaskOrganizer.mLock) {
            try {
                String str3 = str2 + "  ";
                String strConcat = str3.concat("  ");
                printWriter.println(str2 + "ShellTaskOrganizer");
                printWriter.println(str3 + shellTaskOrganizer.mTaskListeners.size() + " Listeners");
                for (int size = shellTaskOrganizer.mTaskListeners.size() + (-1); size >= 0; size--) {
                    int iKeyAt = shellTaskOrganizer.mTaskListeners.keyAt(size);
                    ShellTaskOrganizer.TaskListener taskListener = (ShellTaskOrganizer.TaskListener) shellTaskOrganizer.mTaskListeners.valueAt(size);
                    StringBuilder sb = new StringBuilder();
                    sb.append(str3);
                    sb.append("#");
                    sb.append(size);
                    sb.append(" ");
                    if (iKeyAt == -5) {
                        str = "TASK_LISTENER_TYPE_FREEFORM";
                    } else if (iKeyAt == -4) {
                        str = "TASK_LISTENER_TYPE_PIP";
                    } else if (iKeyAt == -3) {
                        str = "TASK_LISTENER_TYPE_MULTI_WINDOW";
                    } else if (iKeyAt == -2) {
                        str = "TASK_LISTENER_TYPE_FULLSCREEN";
                    } else if (iKeyAt != -1) {
                        str = "taskId#" + iKeyAt;
                    } else {
                        str = "TASK_LISTENER_TYPE_UNDEFINED";
                    }
                    sb.append(str);
                    printWriter.println(sb.toString());
                    taskListener.dump$1(strConcat, printWriter);
                }
                printWriter.println();
                printWriter.println(str3 + shellTaskOrganizer.mTasks.size() + " Tasks");
                for (int size2 = shellTaskOrganizer.mTasks.size() + (-1); size2 >= 0; size2 += -1) {
                    int iKeyAt2 = shellTaskOrganizer.mTasks.keyAt(size2);
                    TaskAppearedInfo taskAppearedInfo = (TaskAppearedInfo) shellTaskOrganizer.mTasks.valueAt(size2);
                    ShellTaskOrganizer.TaskListener taskListener2 = shellTaskOrganizer.getTaskListener(taskAppearedInfo.getTaskInfo(), false);
                    int windowingMode = taskAppearedInfo.getTaskInfo().getWindowingMode();
                    String packageName = "";
                    if (taskAppearedInfo.getTaskInfo().baseActivity != null) {
                        packageName = taskAppearedInfo.getTaskInfo().baseActivity.getPackageName();
                    }
                    printWriter.println(str3 + "#" + size2 + " task=" + iKeyAt2 + " listener=" + taskListener2 + " wmMode=" + windowingMode + " pkg=" + packageName + " bounds=" + taskAppearedInfo.getTaskInfo().getConfiguration().windowConfiguration.getBounds() + " running=" + taskAppearedInfo.getTaskInfo().isRunning + " visible=" + taskAppearedInfo.getTaskInfo().isVisible + " focused=" + taskAppearedInfo.getTaskInfo().isFocused);
                }
                printWriter.println();
                printWriter.println(str3 + shellTaskOrganizer.mLaunchCookieToListener.size() + " Pending launch cookies listeners");
                for (int size3 = shellTaskOrganizer.mLaunchCookieToListener.size() + (-1); size3 >= 0; size3 += -1) {
                    printWriter.println(str3 + "#" + size3 + " cookie=" + ((IBinder) shellTaskOrganizer.mLaunchCookieToListener.keyAt(size3)) + " listener=" + ((ShellTaskOrganizer.TaskListener) shellTaskOrganizer.mLaunchCookieToListener.valueAt(size3)));
                }
                printWriter.println();
                printWriter.println(str3 + shellTaskOrganizer.mPendingTaskToListener.size() + " Pending task listeners");
                for (int size4 = shellTaskOrganizer.mPendingTaskToListener.size() + (-1); size4 >= 0; size4 += -1) {
                    printWriter.println(str3 + "#" + size4 + " taskId=" + ((Integer) shellTaskOrganizer.mPendingTaskToListener.keyAt(size4)).intValue() + " listener=" + ((ShellTaskOrganizer.TaskListener) shellTaskOrganizer.mPendingTaskToListener.valueAt(size4)));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
