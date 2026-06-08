package com.android.wm.shell.pip2.phone;

import android.app.ActivityManager;
import android.os.IBinder;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.common.pip.PipDesktopState;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$ExitReason;
import com.android.wm.shell.desktopmode.DesktopPipTransitionController;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import java.util.function.Consumer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipTransition$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ WindowContainerTransaction f$0;
    public /* synthetic */ IBinder f$1;
    public /* synthetic */ TransitionRequestInfo f$2;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        WindowContainerTransaction windowContainerTransaction = this.f$0;
        IBinder iBinder = this.f$1;
        DesktopPipTransitionController desktopPipTransitionController = (DesktopPipTransitionController) obj;
        ActivityManager.RunningTaskInfo taskInfo = this.f$2.getPipChange().getTaskInfo();
        PipDesktopState pipDesktopState = desktopPipTransitionController.pipDesktopState;
        if (pipDesktopState.isDesktopWindowingPipEnabled()) {
            if (Intrinsics.areEqual(iBinder, DesktopTasksController.SYNTHETIC_TRANSITION)) {
                DesktopPipTransitionController.logD("handlePipTransition: SYNTHETIC_TRANSITION, not a true transition", new Object[0]);
                return;
            }
            int i = taskInfo.taskId;
            int i2 = taskInfo.displayId;
            DesktopRepository profile = desktopPipTransitionController.desktopUserRepositories.getProfile(taskInfo.userId);
            if (!pipDesktopState.isPipInDesktopMode()) {
                DesktopPipTransitionController.logD("handlePipTransition: PiP transition is not in Desktop session", new Object[0]);
                return;
            }
            int deskId = desktopPipTransitionController.getDeskId(profile, i2);
            if (deskId == -1) {
                return;
            }
            if (taskInfo.numActivities > 1) {
                DesktopPipTransitionController.logD("handlePipTransition: minimizeMultiActivityPipTask, taskId=%d deskId=%d", Integer.valueOf(taskInfo.taskId), Integer.valueOf(deskId));
                desktopPipTransitionController.desktopTasksController.minimizeMultiActivityPipTask(windowContainerTransaction, Integer.valueOf(deskId), taskInfo).invoke(iBinder);
            }
            if (!profile.isOnlyVisibleNonClosingTaskInDesk(i, deskId)) {
                DesktopPipTransitionController.logD("handlePipTransition: PiP task is not last visible task in Desk", new Object[0]);
                return;
            }
            DesktopPipTransitionController.logD("handlePipTransition: performDesktopExitCleanUp, taskId=%d deskId=%d displayId=%d", Integer.valueOf(taskInfo.taskId), Integer.valueOf(deskId), Integer.valueOf(i2));
            Function1 function1PerformDesktopExitCleanUp$default = DesktopTasksController.performDesktopExitCleanUp$default(desktopPipTransitionController.desktopTasksController, windowContainerTransaction, Integer.valueOf(deskId), i2, taskInfo.userId, true, Integer.valueOf(i), false, DesktopModeEventLogger$Companion$ExitReason.ENTER_PIP, 448);
            if (function1PerformDesktopExitCleanUp$default != null) {
                function1PerformDesktopExitCleanUp$default.invoke(iBinder);
            }
        }
    }
}
