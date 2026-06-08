package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Rect;
import android.os.IBinder;
import android.util.ArraySet;
import android.view.SurfaceControl;
import android.window.DesktopExperienceFlags;
import android.window.DesktopModeFlags;
import android.window.TransitionInfo;
import android.window.WindowContainerTransaction;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.desktopmode.data.Desk;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.sysui.UserChangeListener;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.tiling.SnapEventHandler;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopTasksLimiter {
    public DesksOrganizer desksOrganizer;
    public DesktopMixedTransitionHandler desktopMixedTransitionHandler;
    public DesktopUserRepositories desktopUserRepositories;
    public Integer maxTasksLimit;
    public MinimizeTransitionObserver minimizeTransitionObserver;
    public ShellTaskOrganizer shellTaskOrganizer;
    public SnapEventHandler snapEventHandler;
    public Transitions transitions;
    public int userId;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class LaunchDetails {
        public int deskId;
        public Integer taskId;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LaunchDetails)) {
                return false;
            }
            LaunchDetails launchDetails = (LaunchDetails) obj;
            return this.deskId == launchDetails.deskId && Intrinsics.areEqual(this.taskId, launchDetails.taskId);
        }

        public final int hashCode() {
            int iHashCode = Integer.hashCode(this.deskId) * 31;
            Integer num = this.taskId;
            return iHashCode + (num == null ? 0 : num.hashCode());
        }

        public final String toString() {
            return "LaunchDetails(deskId=" + this.deskId + ", taskId=" + this.taskId + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class LeftoverMinimizedTasksRemover implements DesktopRepository.ActiveTasksListener, UserChangeListener {
        public /* synthetic */ DesktopTasksLimiter this$0;

        @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.ActiveTasksListener
        public final void onActiveTasksChanged(int i) {
            DesktopTasksLimiter desktopTasksLimiter = this.this$0;
            if (DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_BACK_NAVIGATION.isTrue()) {
                return;
            }
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            DesktopUserRepositories desktopUserRepositories = desktopTasksLimiter.desktopUserRepositories;
            ShellTaskOrganizer shellTaskOrganizer = desktopTasksLimiter.shellTaskOrganizer;
            DesktopRepository current = desktopUserRepositories.getCurrent();
            if (current.getExpandedTasksOrdered(i).isEmpty()) {
                Desk activeDesk = current.desktopData.getActiveDesk(i);
                ArraySet<Integer> arraySet = new ArraySet(activeDesk != null ? activeDesk.minimizedTasks : null);
                if (!arraySet.isEmpty()) {
                    DesktopTasksLimiter.logV("Removing leftover minimized tasks: %s", arraySet);
                    for (Integer num : arraySet) {
                        num.getClass();
                        ActivityManager.RunningTaskInfo runningTaskInfo = shellTaskOrganizer.getRunningTaskInfo(num.intValue());
                        if (runningTaskInfo != null) {
                            windowContainerTransaction.removeTask(runningTaskInfo.token);
                        }
                    }
                }
            }
            shellTaskOrganizer.applyTransaction(windowContainerTransaction);
        }

        @Override // com.android.wm.shell.sysui.UserChangeListener
        public final void onUserChanged(int i, Context context) {
            DesktopTasksLimiter desktopTasksLimiter = this.this$0;
            desktopTasksLimiter.desktopUserRepositories.getProfile(desktopTasksLimiter.userId).activeTasksListeners.remove(this);
            desktopTasksLimiter.userId = i;
            desktopTasksLimiter.desktopUserRepositories.getProfile(i).activeTasksListeners.add(this);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MinimizeTransitionObserver implements Transitions.TransitionObserver {
        public Map activeTransitionTokensAndTasks;
        public Map activeUnminimizeTransitionTokensAndTasks;
        public Map pendingTaskLimitTransitionTokens;
        public Map pendingTransitionTokensAndTasks;
        public Map pendingUnminimizeTransitionTokensAndTasks;
        public /* synthetic */ DesktopTasksLimiter this$0;

        @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
        public final void onTransitionFinished(IBinder iBinder, boolean z) {
            this.pendingTransitionTokensAndTasks.remove(iBinder);
            this.activeUnminimizeTransitionTokensAndTasks.remove(iBinder);
            this.pendingUnminimizeTransitionTokensAndTasks.remove(iBinder);
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
        public final void onTransitionMerged(IBinder iBinder, IBinder iBinder2) {
            this.activeTransitionTokensAndTasks.remove(iBinder);
            TaskDetails taskDetails = (TaskDetails) this.pendingTransitionTokensAndTasks.remove(iBinder);
            if (taskDetails != null) {
                this.pendingTransitionTokensAndTasks.put(iBinder2, taskDetails);
            }
            this.activeUnminimizeTransitionTokensAndTasks.remove(iBinder);
            TaskDetails taskDetails2 = (TaskDetails) this.pendingUnminimizeTransitionTokensAndTasks.remove(iBinder);
            if (taskDetails2 != null) {
                this.pendingUnminimizeTransitionTokensAndTasks.put(iBinder2, taskDetails2);
            }
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
        public final void onTransitionReady(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
            Object next;
            Object next2;
            ActivityManager.RunningTaskInfo runningTaskInfo;
            DesktopTasksLimiter desktopTasksLimiter = this.this$0;
            DesktopUserRepositories desktopUserRepositories = desktopTasksLimiter.desktopUserRepositories;
            DesktopRepository current = desktopUserRepositories.getCurrent();
            LaunchDetails launchDetails = (LaunchDetails) this.pendingTaskLimitTransitionTokens.remove(iBinder);
            if (launchDetails != null) {
                DesktopTasksLimiter.logV("handleTaskLimitTransitionReady, transition=" + iBinder + ", info=" + transitionInfo, new Object[0]);
                if (!DesktopExperienceFlags.ENABLE_WINDOWING_TRANSITION_HANDLERS_OBSERVERS.isTrue()) {
                    for (TransitionInfo.Change change : transitionInfo.getChanges()) {
                        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
                        if (taskInfo != null && change.getMode() == 2 && taskInfo.isFreeform()) {
                            current.addClosingTask(taskInfo.displayId, taskInfo.taskId, Integer.valueOf(launchDetails.deskId));
                        }
                    }
                }
                Transitions transitions = desktopTasksLimiter.transitions;
                DesktopTasksLimiter$MinimizeTransitionObserver$handleTaskLimitTransitionReady$1 desktopTasksLimiter$MinimizeTransitionObserver$handleTaskLimitTransitionReady$1 = new DesktopTasksLimiter$MinimizeTransitionObserver$handleTaskLimitTransitionReady$1();
                desktopTasksLimiter$MinimizeTransitionObserver$handleTaskLimitTransitionReady$1.$taskRepository = current;
                desktopTasksLimiter$MinimizeTransitionObserver$handleTaskLimitTransitionReady$1.$launchDetails = launchDetails;
                desktopTasksLimiter$MinimizeTransitionObserver$handleTaskLimitTransitionReady$1.this$0 = desktopTasksLimiter;
                desktopTasksLimiter$MinimizeTransitionObserver$handleTaskLimitTransitionReady$1.$transition = iBinder;
                desktopTasksLimiter$MinimizeTransitionObserver$handleTaskLimitTransitionReady$1.this$1 = this;
                VarHandle.storeStoreFence();
                transitions.runOnIdle(desktopTasksLimiter$MinimizeTransitionObserver$handleTaskLimitTransitionReady$1);
            }
            TaskDetails taskDetails = (TaskDetails) this.pendingTransitionTokensAndTasks.remove(iBinder);
            if (taskDetails != null) {
                int i = taskDetails.taskId;
                if (current.isActiveTask(i)) {
                    Iterator it = transitionInfo.getChanges().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        ActivityManager.RunningTaskInfo taskInfo2 = ((TransitionInfo.Change) next).getTaskInfo();
                        if (taskInfo2 != null && taskInfo2.taskId == i) {
                            break;
                        }
                    }
                    TransitionInfo.Change change2 = (TransitionInfo.Change) next;
                    DesktopRepository current2 = desktopUserRepositories.getCurrent();
                    if (change2 != null ? change2.getMode() != 4 : current2.isVisibleTask(i) && (!current2.isActiveTask(i) || (runningTaskInfo = desktopTasksLimiter.shellTaskOrganizer.getRunningTaskInfo(i)) == null || runningTaskInfo.isVisible)) {
                        DesktopTasksLimiter.logV("task %d is not reordered to back nor invis", Integer.valueOf(i));
                    } else {
                        taskDetails.transitionInfo = transitionInfo;
                        this.activeTransitionTokensAndTasks.put(iBinder, taskDetails);
                        Iterator it2 = transitionInfo.getChanges().iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                next2 = null;
                                break;
                            }
                            next2 = it2.next();
                            ActivityManager.RunningTaskInfo taskInfo3 = ((TransitionInfo.Change) next2).getTaskInfo();
                            if (taskInfo3 != null && taskInfo3.taskId == i) {
                                break;
                            }
                        }
                        TransitionInfo.Change change3 = (TransitionInfo.Change) next2;
                        current.boundsBeforeMinimizeByTaskId.set(i, new Rect(change3 != null ? change3.getStartAbsBounds() : null));
                        int i2 = taskDetails.displayId;
                        DesktopTasksLimiter.logV("Minimize taskId=%d, displayId=%d", Integer.valueOf(i), Integer.valueOf(i2));
                        desktopUserRepositories.getCurrent().minimizeTask(i2, i);
                    }
                }
            }
            TaskDetails taskDetails2 = (TaskDetails) this.pendingUnminimizeTransitionTokensAndTasks.remove(iBinder);
            if (taskDetails2 == null) {
                return;
            }
            this.activeUnminimizeTransitionTokensAndTasks.put(iBinder, taskDetails2);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TaskDetails {
        public final int displayId;
        public final DesktopModeEventLogger$Companion$MinimizeReason minimizeReason;
        public final int taskId;
        public TransitionInfo transitionInfo;
        public final DesktopModeEventLogger$Companion$UnminimizeReason unminimizeReason;

        public TaskDetails(int i, int i2, DesktopModeEventLogger$Companion$MinimizeReason desktopModeEventLogger$Companion$MinimizeReason, DesktopModeEventLogger$Companion$UnminimizeReason desktopModeEventLogger$Companion$UnminimizeReason, int i3) {
            desktopModeEventLogger$Companion$MinimizeReason = (i3 & 8) != 0 ? null : desktopModeEventLogger$Companion$MinimizeReason;
            desktopModeEventLogger$Companion$UnminimizeReason = (i3 & 16) != 0 ? null : desktopModeEventLogger$Companion$UnminimizeReason;
            this.displayId = i;
            this.taskId = i2;
            this.transitionInfo = null;
            this.minimizeReason = desktopModeEventLogger$Companion$MinimizeReason;
            this.unminimizeReason = desktopModeEventLogger$Companion$UnminimizeReason;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TaskDetails)) {
                return false;
            }
            TaskDetails taskDetails = (TaskDetails) obj;
            return this.displayId == taskDetails.displayId && this.taskId == taskDetails.taskId && Intrinsics.areEqual(this.transitionInfo, taskDetails.transitionInfo) && this.minimizeReason == taskDetails.minimizeReason && this.unminimizeReason == taskDetails.unminimizeReason;
        }

        public final int hashCode() {
            int iM = KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.taskId, Integer.hashCode(this.displayId) * 31, 31);
            TransitionInfo transitionInfo = this.transitionInfo;
            int iHashCode = (iM + (transitionInfo == null ? 0 : transitionInfo.hashCode())) * 31;
            DesktopModeEventLogger$Companion$MinimizeReason desktopModeEventLogger$Companion$MinimizeReason = this.minimizeReason;
            int iHashCode2 = (iHashCode + (desktopModeEventLogger$Companion$MinimizeReason == null ? 0 : desktopModeEventLogger$Companion$MinimizeReason.hashCode())) * 31;
            DesktopModeEventLogger$Companion$UnminimizeReason desktopModeEventLogger$Companion$UnminimizeReason = this.unminimizeReason;
            return iHashCode2 + (desktopModeEventLogger$Companion$UnminimizeReason != null ? desktopModeEventLogger$Companion$UnminimizeReason.hashCode() : 0);
        }

        public final String toString() {
            TransitionInfo transitionInfo = this.transitionInfo;
            StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(this.displayId, this.taskId, "TaskDetails(displayId=", ", taskId=", ", transitionInfo=");
            sbM.append(transitionInfo);
            sbM.append(", minimizeReason=");
            sbM.append(this.minimizeReason);
            sbM.append(", unminimizeReason=");
            sbM.append(this.unminimizeReason);
            sbM.append(")");
            return sbM.toString();
        }
    }

    public static void logV(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strConcat = "%s: ".concat(str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "DesktopTasksLimiter", objArr);
        ProtoLog.v(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public final void addPendingMinimizeChange(IBinder iBinder, int i, int i2, DesktopModeEventLogger$Companion$MinimizeReason desktopModeEventLogger$Companion$MinimizeReason) {
        MinimizeTransitionObserver minimizeTransitionObserver = this.minimizeTransitionObserver;
        minimizeTransitionObserver.pendingTransitionTokensAndTasks.put(iBinder, new TaskDetails(i, i2, desktopModeEventLogger$Companion$MinimizeReason, null, 16));
    }

    public final Integer getTaskIdToMinimize(List list, Integer num, boolean z) {
        if (num != null) {
            List listSingletonList = Collections.singletonList(num);
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((Number) obj).intValue() != num.intValue()) {
                    arrayList.add(obj);
                }
            }
            list = CollectionsKt.plus((Iterable) arrayList, (Collection) listSingletonList);
        }
        return getTaskIdToMinimize(list, z);
    }

    public final Transitions.TransitionObserver getTransitionObserver() {
        return this.minimizeTransitionObserver;
    }

    public final boolean hasTaskLimitTransitionForTesting(IBinder iBinder) {
        return this.minimizeTransitionObserver.pendingTaskLimitTransitionTokens.containsKey(iBinder);
    }

    public final Integer getTaskIdToMinimize(List list, boolean z) {
        Integer num = this.maxTasksLimit;
        int iIntValue = num != null ? num.intValue() : Integer.MAX_VALUE;
        if (list.size() + (z ? 1 : 0) <= iIntValue) {
            logV("No need to minimize; tasks below limit,  visible tasks: %s, new task: %s, task limit: %s", list, Boolean.valueOf(z), Integer.valueOf(iIntValue));
            return null;
        }
        return (Integer) CollectionsKt.last(list);
    }

    public static /* synthetic */ void getLeftoverMinimizedTasksRemover$annotations() {
    }
}
