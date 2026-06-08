package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.app.TaskInfo;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.IBinder;
import android.os.SystemProperties;
import android.util.EventLog;
import android.util.SparseArray;
import android.view.SurfaceControl;
import android.window.DesktopExperienceFlags;
import android.window.TransitionInfo;
import androidx.core.util.SparseArrayKt;
import com.android.internal.protolog.ProtoLog;
import com.android.internal.util.FrameworkStatsLog;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.desktopmode.multidesks.RootTaskDesksOrganizer;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopModeLoggerTransitionObserver implements Transitions.TransitionObserver {
    public DesksOrganizer desksOrganizer;
    public DesktopModeEventLogger desktopModeEventLogger;
    public Optional desktopTasksLimiter;
    public TaskInfo focusedFreeformTask;
    public boolean isSessionActive;
    public SparseArray tasksSavedForRecents;
    public SparseArray visibleFreeformTaskChanges;
    public boolean wasPreviousTransitionExitByScreenOff;
    public boolean wasPreviousTransitionExitToOverview;

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.DesktopModeLoggerTransitionObserver$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final /* synthetic */ class AnonymousClass1 implements Runnable {
        public /* synthetic */ DesktopModeLoggerTransitionObserver $tmp0;

        @Override // java.lang.Runnable
        public final void run() {
            DesktopModeLoggerTransitionObserver desktopModeLoggerTransitionObserver = this.$tmp0;
            SystemProperties.set("debug.tracing.desktop_mode_visible_tasks", "0");
            desktopModeLoggerTransitionObserver.desktopModeEventLogger.getClass();
            DesktopModeEventLogger.logTaskUpdate(4, 0, new DesktopModeEventLogger$Companion$TaskUpdate(0, 0, 0, 0, 0, 0, null, null, 0, null));
        }
    }

    public static DesktopModeEventLogger$Companion$TaskUpdate buildTaskUpdateForTask$default(DesktopModeLoggerTransitionObserver desktopModeLoggerTransitionObserver, TaskInfo taskInfo, int i, DesktopModeEventLogger$Companion$MinimizeReason desktopModeEventLogger$Companion$MinimizeReason, DesktopModeEventLogger$Companion$FocusReason desktopModeEventLogger$Companion$FocusReason, int i2) {
        DesktopModeEventLogger$Companion$MinimizeReason desktopModeEventLogger$Companion$MinimizeReason2 = (i2 & 4) != 0 ? null : desktopModeEventLogger$Companion$MinimizeReason;
        DesktopModeEventLogger$Companion$FocusReason desktopModeEventLogger$Companion$FocusReason2 = (i2 & 16) != 0 ? null : desktopModeEventLogger$Companion$FocusReason;
        Rect bounds = taskInfo.configuration.windowConfiguration.getBounds();
        Point point = taskInfo.positionInParent;
        return new DesktopModeEventLogger$Companion$TaskUpdate(taskInfo.taskId, taskInfo.effectiveUid, bounds.height(), bounds.width(), point.x, point.y, desktopModeEventLogger$Companion$MinimizeReason2, null, i, desktopModeEventLogger$Companion$FocusReason2);
    }

    public static boolean isExitToRecentsTransition(TransitionInfo transitionInfo) {
        return transitionInfo.getType() == 3 && transitionInfo.getFlags() == 128;
    }

    public static TaskInfo requireTaskInfo(TransitionInfo.Change change) {
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        if (taskInfo != null) {
            return taskInfo;
        }
        throw new IllegalStateException("Expected TaskInfo in the Change");
    }

    public final void addChangeToCachedMap(TransitionInfo.Change change) {
        this.visibleFreeformTaskChanges.set(requireTaskInfo(change).taskId, change);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01fd  */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v7, types: [com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$MinimizeReason] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void identifyAndLogTaskUpdates(android.os.IBinder r32, android.window.TransitionInfo r33, android.util.SparseArray r34, android.util.SparseArray r35, android.app.TaskInfo r36) {
        /*
            Method dump skipped, instruction units count: 636
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.DesktopModeLoggerTransitionObserver.identifyAndLogTaskUpdates(android.os.IBinder, android.window.TransitionInfo, android.util.SparseArray, android.util.SparseArray, android.app.TaskInfo):void");
    }

    public final void identifyLogEventAndUpdateState(IBinder iBinder, TransitionInfo transitionInfo, SparseArray sparseArray, SparseArray sparseArray2, TaskInfo taskInfo) {
        DesktopModeEventLogger$Companion$EnterReason desktopModeEventLogger$Companion$EnterReason;
        DesktopModeEventLogger$Companion$ExitReason desktopModeEventLogger$Companion$ExitReason;
        DesktopModeEventLogger desktopModeEventLogger = this.desktopModeEventLogger;
        if (DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
            identifyAndLogTaskUpdates(iBinder, transitionInfo, sparseArray, sparseArray2, taskInfo);
            if (transitionInfo != null && transitionInfo.getType() == 12) {
                desktopModeEventLogger.getClass();
                DesktopModeEventLogger$Companion$ExitReason desktopModeEventLogger$Companion$ExitReason2 = DesktopModeEventLogger$Companion$ExitReason.UNKNOWN_EXIT;
                Map map = desktopModeEventLogger.deskToSessionId;
                DesktopModeEventLogger$logScreenOff$1 desktopModeEventLogger$logScreenOff$1 = new DesktopModeEventLogger$logScreenOff$1();
                VarHandle.storeStoreFence();
                map.forEach(desktopModeEventLogger$logScreenOff$1);
                desktopModeEventLogger.wasPreviousTransitionExitByScreenOff = true;
                desktopModeEventLogger.deskToSessionId.clear();
            }
            this.visibleFreeformTaskChanges.clear();
            SparseArrayKt.putAll(this.visibleFreeformTaskChanges, sparseArray2);
            this.focusedFreeformTask = taskInfo;
            return;
        }
        if (sparseArray2.size() == 0 && sparseArray.size() != 0 && this.isSessionActive) {
            identifyAndLogTaskUpdates(iBinder, transitionInfo, sparseArray, sparseArray2, taskInfo);
            if (transitionInfo != null && transitionInfo.getType() == 12) {
                this.wasPreviousTransitionExitByScreenOff = true;
                desktopModeEventLogger$Companion$ExitReason = DesktopModeEventLogger$Companion$ExitReason.SCREEN_OFF;
            } else if (transitionInfo != null && transitionInfo.getType() == 4) {
                desktopModeEventLogger$Companion$ExitReason = DesktopModeEventLogger$Companion$ExitReason.TASK_MOVED_TO_BACK;
            } else if (transitionInfo != null && transitionInfo.getType() == 2) {
                desktopModeEventLogger$Companion$ExitReason = DesktopModeEventLogger$Companion$ExitReason.TASK_FINISHED;
            } else if (transitionInfo != null && transitionInfo.getType() == 1105) {
                desktopModeEventLogger$Companion$ExitReason = DesktopModeEventLogger$Companion$ExitReason.DRAG_TO_EXIT;
            } else if (transitionInfo != null && transitionInfo.getType() == 1106) {
                desktopModeEventLogger$Companion$ExitReason = DesktopModeEventLogger$Companion$ExitReason.APP_HANDLE_MENU_BUTTON_EXIT;
            } else if (transitionInfo != null && transitionInfo.getType() == 1107) {
                desktopModeEventLogger$Companion$ExitReason = DesktopModeEventLogger$Companion$ExitReason.KEYBOARD_SHORTCUT_EXIT;
            } else if (transitionInfo != null && isExitToRecentsTransition(transitionInfo)) {
                desktopModeEventLogger$Companion$ExitReason = DesktopModeEventLogger$Companion$ExitReason.RETURN_HOME_OR_OVERVIEW;
            } else if (transitionInfo == null || transitionInfo.getType() != 1020) {
                ProtoLog.w(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "Unknown exit reason for transition type: %s", new Object[]{transitionInfo != null ? Integer.valueOf(transitionInfo.getType()) : null});
                desktopModeEventLogger$Companion$ExitReason = DesktopModeEventLogger$Companion$ExitReason.UNKNOWN_EXIT;
            } else {
                desktopModeEventLogger$Companion$ExitReason = DesktopModeEventLogger$Companion$ExitReason.TASK_MINIMIZED;
            }
            int andSet = desktopModeEventLogger.currentSessionId.getAndSet(0);
            if (andSet == 0) {
                ProtoLog.w(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "DesktopModeLogger: No session id found for logging exit from desktop mode", new Object[0]);
            } else {
                ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "DesktopModeLogger: Logging session exit, session: %s reason: %s", new Object[]{Integer.valueOf(andSet), desktopModeEventLogger$Companion$ExitReason.name()});
                FrameworkStatsLog.write(818, 2, 0, desktopModeEventLogger$Companion$ExitReason.getReason(), andSet);
                EventLog.writeEvent(38501, Integer.valueOf(desktopModeEventLogger$Companion$ExitReason.getReason()), Integer.valueOf(andSet));
            }
            this.isSessionActive = false;
        } else if (sparseArray2.size() != 0 && sparseArray.size() == 0 && !this.isSessionActive) {
            this.isSessionActive = true;
            if ((transitionInfo != null && transitionInfo.getType() == 11) || (transitionInfo != null && transitionInfo.getType() == 4 && this.wasPreviousTransitionExitByScreenOff)) {
                desktopModeEventLogger$Companion$EnterReason = DesktopModeEventLogger$Companion$EnterReason.SCREEN_ON;
            } else if (transitionInfo != null && transitionInfo.getType() == 1110) {
                desktopModeEventLogger$Companion$EnterReason = DesktopModeEventLogger$Companion$EnterReason.APP_HANDLE_DRAG;
            } else if (transitionInfo != null && transitionInfo.getType() == 1101) {
                desktopModeEventLogger$Companion$EnterReason = DesktopModeEventLogger$Companion$EnterReason.APP_HANDLE_MENU_BUTTON;
            } else if (transitionInfo != null && transitionInfo.getType() == 1102) {
                desktopModeEventLogger$Companion$EnterReason = DesktopModeEventLogger$Companion$EnterReason.OVERVIEW_TASK_MENU;
            } else if (transitionInfo != null && transitionInfo.getType() == 1103) {
                desktopModeEventLogger$Companion$EnterReason = DesktopModeEventLogger$Companion$EnterReason.KEYBOARD_SHORTCUT_ENTER;
            } else if ((transitionInfo != null && transitionInfo.getType() == 3) || this.wasPreviousTransitionExitToOverview) {
                desktopModeEventLogger$Companion$EnterReason = DesktopModeEventLogger$Companion$EnterReason.OVERVIEW;
            } else if (transitionInfo == null || transitionInfo.getType() != 1) {
                ProtoLog.w(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "Unknown enter reason for transition type: %s", new Object[]{transitionInfo != null ? Integer.valueOf(transitionInfo.getType()) : null});
                desktopModeEventLogger$Companion$EnterReason = DesktopModeEventLogger$Companion$EnterReason.UNKNOWN_ENTER;
            } else {
                desktopModeEventLogger$Companion$EnterReason = DesktopModeEventLogger$Companion$EnterReason.APP_FREEFORM_INTENT;
            }
            this.wasPreviousTransitionExitByScreenOff = false;
            int iNextInt = desktopModeEventLogger.random.nextInt(1048576) + 1;
            int andSet2 = desktopModeEventLogger.currentSessionId.getAndSet(iNextInt);
            if (andSet2 != 0) {
                ProtoLog.w(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "DesktopModeLogger: Existing desktop mode session id: %s found on desktop mode enter", new Object[]{Integer.valueOf(andSet2)});
            }
            ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "DesktopModeLogger: Logging session enter, session: %s reason: %s", new Object[]{Integer.valueOf(iNextInt), desktopModeEventLogger$Companion$EnterReason.name()});
            FrameworkStatsLog.write(818, 1, desktopModeEventLogger$Companion$EnterReason.getReason(), 0, iNextInt);
            EventLog.writeEvent(38500, Integer.valueOf(desktopModeEventLogger$Companion$EnterReason.getReason()), Integer.valueOf(iNextInt));
            identifyAndLogTaskUpdates(iBinder, transitionInfo, sparseArray, sparseArray2, taskInfo);
        } else if (this.isSessionActive) {
            identifyAndLogTaskUpdates(iBinder, transitionInfo, sparseArray, sparseArray2, taskInfo);
        }
        this.visibleFreeformTaskChanges.clear();
        SparseArrayKt.putAll(this.visibleFreeformTaskChanges, sparseArray2);
        this.focusedFreeformTask = taskInfo;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public final void onTransitionFinished(IBinder iBinder, boolean z) {
        DesktopModeEventLogger desktopModeEventLogger = this.desktopModeEventLogger;
        Map map = desktopModeEventLogger.pendingLogSessionExit;
        DesktopModeEventLogger$logSessionExitIfNeeded$1 desktopModeEventLogger$logSessionExitIfNeeded$1 = new DesktopModeEventLogger$logSessionExitIfNeeded$1();
        desktopModeEventLogger$logSessionExitIfNeeded$1.this$0 = desktopModeEventLogger;
        VarHandle.storeStoreFence();
        map.forEach(desktopModeEventLogger$logSessionExitIfNeeded$1);
        desktopModeEventLogger.pendingLogSessionExit.clear();
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public final void onTransitionReady(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        SparseArray sparseArray;
        SparseArray sparseArray2;
        Object objPrevious;
        int i = 0;
        if (isExitToRecentsTransition(transitionInfo) && this.tasksSavedForRecents.size() == 0) {
            ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "DesktopModeLogger: Recents animation running, saving tasks for later", new Object[0]);
            SparseArrayKt.putAll(this.tasksSavedForRecents, this.visibleFreeformTaskChanges);
        }
        if (transitionInfo.getType() == 12) {
            sparseArray = new SparseArray();
        } else {
            List changes = transitionInfo.getChanges();
            ArrayList arrayList = new ArrayList();
            for (Object obj : changes) {
                TransitionInfo.Change change = (TransitionInfo.Change) obj;
                if (change.getTaskInfo() != null && requireTaskInfo(change).taskId != -1) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj2 = arrayList.get(i2);
                i2++;
                TransitionInfo.Change change2 = (TransitionInfo.Change) obj2;
                change2.getClass();
                if (requireTaskInfo(change2).getWindowingMode() == 5 || this.visibleFreeformTaskChanges.indexOfKey(requireTaskInfo(change2).taskId) >= 0) {
                    arrayList2.add(obj2);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            int size2 = arrayList2.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                TransitionInfo.Change change3 = (TransitionInfo.Change) obj3;
                DesksOrganizer desksOrganizer = this.desksOrganizer;
                change3.getClass();
                if (!((RootTaskDesksOrganizer) desksOrganizer).isDeskChange(change3, requireTaskInfo(change3).taskId)) {
                    arrayList3.add(obj3);
                }
            }
            sparseArray = new SparseArray();
            SparseArrayKt.putAll(sparseArray, this.visibleFreeformTaskChanges);
            int size3 = arrayList3.size();
            int i4 = 0;
            while (i4 < size3) {
                Object obj4 = arrayList3.get(i4);
                i4++;
                TransitionInfo.Change change4 = (TransitionInfo.Change) obj4;
                change4.getClass();
                TaskInfo taskInfoRequireTaskInfo = requireTaskInfo(change4);
                if (this.visibleFreeformTaskChanges.indexOfKey(taskInfoRequireTaskInfo.taskId) >= 0 && requireTaskInfo((TransitionInfo.Change) this.visibleFreeformTaskChanges.get(taskInfoRequireTaskInfo.taskId)).getWindowingMode() == 5 && taskInfoRequireTaskInfo.getWindowingMode() != 5) {
                    sparseArray.remove(taskInfoRequireTaskInfo.taskId);
                } else if (!TransitionUtil.isOpeningType(change4.getMode()) && (TransitionUtil.isClosingType(change4.getMode()) || change4.getMode() != 6)) {
                    sparseArray.remove(taskInfoRequireTaskInfo.taskId);
                } else {
                    sparseArray.put(taskInfoRequireTaskInfo.taskId, change4);
                }
            }
            ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "DesktopModeLogger: taskInfo map after processing changes %s", new Object[]{Integer.valueOf(sparseArray.size())});
        }
        if (transitionInfo.getType() == 0 && transitionInfo.getFlags() == 0 && this.tasksSavedForRecents.size() != 0) {
            ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "DesktopModeLogger: Canceled recents animation, restoring tasks", new Object[0]);
            SparseArray sparseArray3 = this.tasksSavedForRecents;
            SparseArray sparseArray4 = new SparseArray(sparseArray3.size() + sparseArray.size());
            SparseArrayKt.putAll(sparseArray4, sparseArray);
            SparseArrayKt.putAll(sparseArray4, sparseArray3);
            this.tasksSavedForRecents.clear();
            sparseArray2 = sparseArray4;
        } else {
            sparseArray2 = sparseArray;
        }
        SparseArray sparseArray5 = this.visibleFreeformTaskChanges;
        List changes2 = transitionInfo.getChanges();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj5 : changes2) {
            TransitionInfo.Change change5 = (TransitionInfo.Change) obj5;
            if (change5.getTaskInfo() != null && requireTaskInfo(change5).taskId != -1) {
                arrayList4.add(obj5);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        int size4 = arrayList4.size();
        while (i < size4) {
            Object obj6 = arrayList4.get(i);
            i++;
            TransitionInfo.Change change6 = (TransitionInfo.Change) obj6;
            change6.getClass();
            if (requireTaskInfo(change6).getWindowingMode() == 5) {
                arrayList5.add(obj6);
            }
        }
        ListIterator listIterator = arrayList5.listIterator(arrayList5.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            TransitionInfo.Change change7 = (TransitionInfo.Change) objPrevious;
            if (change7.hasFlags(1048576) || change7.getMode() == 1) {
                break;
            }
        }
        TransitionInfo.Change change8 = (TransitionInfo.Change) objPrevious;
        identifyLogEventAndUpdateState(iBinder, transitionInfo, sparseArray5, sparseArray2, change8 != null ? change8.getTaskInfo() : null);
        DesktopModeEventLogger desktopModeEventLogger = this.desktopModeEventLogger;
        Map map = desktopModeEventLogger.pendingLogSessionExit;
        DesktopModeEventLogger$logSessionExitIfNeeded$1 desktopModeEventLogger$logSessionExitIfNeeded$1 = new DesktopModeEventLogger$logSessionExitIfNeeded$1();
        desktopModeEventLogger$logSessionExitIfNeeded$1.this$0 = desktopModeEventLogger;
        VarHandle.storeStoreFence();
        map.forEach(desktopModeEventLogger$logSessionExitIfNeeded$1);
        desktopModeEventLogger.pendingLogSessionExit.clear();
        this.wasPreviousTransitionExitToOverview = isExitToRecentsTransition(transitionInfo);
    }

    public final void setFocusedTaskForTesting(TaskInfo taskInfo) {
        this.focusedFreeformTask = taskInfo;
    }

    public static /* synthetic */ void isSessionActive$annotations() {
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public final void onTransitionStarting(IBinder iBinder) {
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public final void onTransitionMerged(IBinder iBinder, IBinder iBinder2) {
    }
}
