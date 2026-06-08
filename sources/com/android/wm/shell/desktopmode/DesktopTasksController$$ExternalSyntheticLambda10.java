package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.os.IBinder;
import android.window.WindowContainerTransaction;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DesktopTasksController$$ExternalSyntheticLambda10 implements Function1 {
    public /* synthetic */ DesktopTasksController f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ WindowContainerTransaction f$2;
    public /* synthetic */ ActivityManager.RunningTaskInfo f$3;
    public /* synthetic */ int f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        DesktopTasksController desktopTasksController = this.f$0;
        int i = this.f$1;
        WindowContainerTransaction windowContainerTransaction = this.f$2;
        ActivityManager.RunningTaskInfo runningTaskInfo = this.f$3;
        int i2 = this.f$4;
        IBinder iBinder = (IBinder) obj;
        Integer numAddAndGetMinimizeChanges = desktopTasksController.addAndGetMinimizeChanges(i, windowContainerTransaction, Integer.valueOf(runningTaskInfo.taskId), false);
        if (numAddAndGetMinimizeChanges != null) {
            int iIntValue = numAddAndGetMinimizeChanges.intValue();
            DesktopModeEventLogger$Companion$MinimizeReason desktopModeEventLogger$Companion$MinimizeReason = DesktopModeEventLogger$Companion$MinimizeReason.TASK_LIMIT;
            desktopTasksController.addPendingMinimizeTransition(iBinder, iIntValue);
        }
        desktopTasksController.addPendingTaskLimitTransition(iBinder, i, Integer.valueOf(runningTaskInfo.taskId));
        desktopTasksController.addPendingAppLaunchTransition(iBinder, runningTaskInfo.taskId, numAddAndGetMinimizeChanges, desktopTasksController.closeTopTransparentFullscreenTask(windowContainerTransaction, i, Integer.valueOf(runningTaskInfo.taskId), i2));
        return Unit.INSTANCE;
    }
}
