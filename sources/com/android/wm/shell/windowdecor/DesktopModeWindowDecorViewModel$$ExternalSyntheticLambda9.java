package com.android.wm.shell.windowdecor;

import android.app.ActivityManager;
import android.app.ActivityTaskManager;
import android.app.IActivityManager;
import android.app.IActivityTaskManager;
import android.app.TaskInfo;
import android.content.ComponentName;
import android.content.Intent;
import android.os.RemoteException;
import android.window.TaskSnapshot;
import android.window.TaskSnapshotManager;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.common.ComponentUtils;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import kotlin.Pair;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda9 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ WindowDecorationWrapper f$1;

    public /* synthetic */ DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda9(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Intent intent;
        switch (this.$r8$classId) {
            case 0:
                DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel = (DesktopModeWindowDecorViewModel) this.f$0;
                WindowDecorationWrapper windowDecorationWrapper = this.f$1;
                desktopModeWindowDecorViewModel.getClass();
                ActivityManager.RunningTaskInfo taskInfo = windowDecorationWrapper.getTaskInfo();
                IActivityTaskManager service = ActivityTaskManager.getService();
                if (taskInfo != null) {
                    try {
                        intent = ((TaskInfo) taskInfo).baseIntent;
                    } catch (RemoteException e) {
                        throw new RuntimeException(e);
                    }
                } else {
                    intent = null;
                }
                String packageName = ComponentUtils.getPackageName(intent);
                Stream stream = service.getRecentTasks(Integer.MAX_VALUE, 1, taskInfo.userId).getList().stream();
                DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda12 desktopModeWindowDecorViewModel$$ExternalSyntheticLambda12 = new DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda12();
                desktopModeWindowDecorViewModel$$ExternalSyntheticLambda12.f$0 = taskInfo;
                desktopModeWindowDecorViewModel$$ExternalSyntheticLambda12.f$1 = packageName;
                VarHandle.storeStoreFence();
                int size = stream.filter(desktopModeWindowDecorViewModel$$ExternalSyntheticLambda12).toList().size();
                ShellExecutor shellExecutor = desktopModeWindowDecorViewModel.mMainExecutor;
                DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda10 desktopModeWindowDecorViewModel$$ExternalSyntheticLambda10 = new DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda10();
                desktopModeWindowDecorViewModel$$ExternalSyntheticLambda10.f$0 = windowDecorationWrapper;
                desktopModeWindowDecorViewModel$$ExternalSyntheticLambda10.f$1 = size;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor).execute(desktopModeWindowDecorViewModel$$ExternalSyntheticLambda10);
                return;
            case 1:
                DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel2 = (DesktopModeWindowDecorViewModel) this.f$0;
                WindowDecorationWrapper windowDecorationWrapper2 = this.f$1;
                desktopModeWindowDecorViewModel2.getClass();
                ActivityManager.RunningTaskInfo taskInfo2 = windowDecorationWrapper2.getTaskInfo();
                ArrayList arrayList = new ArrayList();
                IActivityManager service2 = ActivityManager.getService();
                ActivityTaskManager.getService();
                try {
                    List<ActivityManager.RecentTaskInfo> recentTasks = desktopModeWindowDecorViewModel2.mActivityTaskManager.getRecentTasks(Integer.MAX_VALUE, 1, service2.getCurrentUser().id);
                    String packageName2 = taskInfo2.baseActivity.getPackageName();
                    for (ActivityManager.RecentTaskInfo recentTaskInfo : recentTasks) {
                        ComponentName componentName = recentTaskInfo.baseActivity;
                        if (componentName != null && componentName.getPackageName().equals(packageName2)) {
                            try {
                                TaskSnapshot taskSnapshot = TaskSnapshotManager.getInstance().getTaskSnapshot(recentTaskInfo.taskId, 1);
                                if (taskSnapshot == null) {
                                    taskSnapshot = TaskSnapshotManager.getInstance().takeTaskSnapshot(recentTaskInfo.taskId, false);
                                }
                                arrayList.add(new Pair(Integer.valueOf(recentTaskInfo.taskId), taskSnapshot));
                            } catch (RemoteException e2) {
                                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_DESKTOP_MODE_enabled[4]) {
                                    ProtoLogImpl_1322769534.e(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, 7805765827156784674L, 4, "DesktopModeWindowDecorViewModel", Long.valueOf(recentTaskInfo.taskId), String.valueOf(e2));
                                }
                                arrayList = new ArrayList();
                            }
                        }
                    }
                } catch (RemoteException e3) {
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_DESKTOP_MODE_enabled[4]) {
                        ProtoLogImpl_1322769534.e(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, 7051807756433567854L, 0, "DesktopModeWindowDecorViewModel", String.valueOf(e3));
                    }
                    arrayList = new ArrayList();
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                ShellExecutor shellExecutor2 = desktopModeWindowDecorViewModel2.mMainExecutor;
                DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda9 desktopModeWindowDecorViewModel$$ExternalSyntheticLambda9 = new DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda9(2);
                desktopModeWindowDecorViewModel$$ExternalSyntheticLambda9.f$1 = windowDecorationWrapper2;
                desktopModeWindowDecorViewModel$$ExternalSyntheticLambda9.f$0 = arrayList;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor2).execute(desktopModeWindowDecorViewModel$$ExternalSyntheticLambda9);
                return;
            default:
                WindowDecorationWrapper windowDecorationWrapper3 = this.f$1;
                ArrayList arrayList2 = (ArrayList) this.f$0;
                if (windowDecorationWrapper3.getManageWindowsMenuController() == null) {
                    return;
                }
                windowDecorationWrapper3.getManageWindowsMenuController().createManageWindowsMenu(arrayList2);
                return;
        }
    }
}
