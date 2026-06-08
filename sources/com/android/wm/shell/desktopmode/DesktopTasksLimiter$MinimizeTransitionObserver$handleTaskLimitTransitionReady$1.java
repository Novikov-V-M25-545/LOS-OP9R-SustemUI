package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.os.IBinder;
import android.window.DesktopExperienceFlags;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.desktopmode.DesktopMixedTransitionHandler;
import com.android.wm.shell.desktopmode.DesktopTasksLimiter;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.desktopmode.multidesks.RootTaskDesksOrganizer;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel;
import com.android.wm.shell.windowdecor.tiling.SnapEventHandler;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SpreadBuilder;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopTasksLimiter$MinimizeTransitionObserver$handleTaskLimitTransitionReady$1 implements Runnable {
    public /* synthetic */ DesktopTasksLimiter.LaunchDetails $launchDetails;
    public /* synthetic */ DesktopRepository $taskRepository;
    public /* synthetic */ IBinder $transition;
    public /* synthetic */ DesktopTasksLimiter this$0;
    public /* synthetic */ DesktopTasksLimiter.MinimizeTransitionObserver this$1;

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() {
        ActivityManager.RunningTaskInfo runningTaskInfo;
        List expandedTasksIdsInDeskOrdered = this.$taskRepository.getExpandedTasksIdsInDeskOrdered(this.$launchDetails.deskId);
        DesktopRepository desktopRepository = this.$taskRepository;
        ArrayList arrayList = new ArrayList();
        for (Object obj : expandedTasksIdsInDeskOrdered) {
            if (!desktopRepository.isClosingTask(((Number) obj).intValue())) {
                arrayList.add(obj);
            }
        }
        DesktopTasksLimiter.logV("runOnIdle, expandedTasks=" + arrayList + ", after transition=" + this.$transition, new Object[0]);
        DesktopTasksLimiter.MinimizeTransitionObserver minimizeTransitionObserver = this.this$1;
        int i = this.$launchDetails.deskId;
        DesktopTasksLimiter desktopTasksLimiter = minimizeTransitionObserver.this$0;
        int size = arrayList.size();
        int i2 = 1;
        List list = arrayList;
        if (1 <= size) {
            while (true) {
                Integer taskIdToMinimize = desktopTasksLimiter.getTaskIdToMinimize(list, false);
                if (taskIdToMinimize == null) {
                    break;
                }
                runningTaskInfo = desktopTasksLimiter.shellTaskOrganizer.getRunningTaskInfo(taskIdToMinimize.intValue());
                if (runningTaskInfo != null) {
                    break;
                }
                ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
                SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "DesktopTasksLimiter", new Object[]{taskIdToMinimize});
                ProtoLog.w(shellProtoLogGroup, "%s: Tried to minimize non-running task#%s, Try next task instead.", spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
                List listMinus = CollectionsKt.minus(list, taskIdToMinimize);
                if (i2 == size) {
                    break;
                }
                i2++;
                list = listMinus;
            }
        } else {
            runningTaskInfo = null;
        }
        if (runningTaskInfo == null) {
            return;
        }
        DesktopTasksLimiter.logV("triggerMinimizeTransition, found running task -> start transition, %s", runningTaskInfo);
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        if (DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
            ((RootTaskDesksOrganizer) desktopTasksLimiter.desksOrganizer).minimizeTask(i, runningTaskInfo, windowContainerTransaction);
        } else {
            windowContainerTransaction.reorder(runningTaskInfo.token, false).getClass();
        }
        SnapEventHandler snapEventHandler = desktopTasksLimiter.snapEventHandler;
        ((DesktopModeWindowDecorViewModel) (snapEventHandler != null ? snapEventHandler : null)).removeTaskIfTiled(runningTaskInfo.displayId, runningTaskInfo.taskId);
        DesktopMixedTransitionHandler desktopMixedTransitionHandler = desktopTasksLimiter.desktopMixedTransitionHandler;
        int i3 = runningTaskInfo.taskId;
        IBinder iBinderStartTransition = desktopMixedTransitionHandler.transitions.startTransition(1113, windowContainerTransaction, desktopMixedTransitionHandler);
        List list2 = desktopMixedTransitionHandler.pendingMixedTransitions;
        iBinderStartTransition.getClass();
        list2.add(new DesktopMixedTransitionHandler.PendingMixedTransition.Minimize(iBinderStartTransition, i3, false));
        desktopTasksLimiter.addPendingMinimizeChange(iBinderStartTransition, runningTaskInfo.displayId, runningTaskInfo.taskId, DesktopModeEventLogger$Companion$MinimizeReason.TASK_LIMIT);
    }
}
