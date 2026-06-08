package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.util.EventLog;
import com.android.internal.protolog.ProtoLog;
import com.android.internal.util.FrameworkStatsLog;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.lang.invoke.VarHandle;
import java.security.SecureRandom;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopModeEventLogger {
    public boolean wasPreviousTransitionExitByScreenOff;
    public final Random random = new SecureRandom();
    public final AtomicInteger currentSessionId = new AtomicInteger(0);
    public final Map deskToSessionId = new LinkedHashMap();
    public final Map pendingLogSessionExit = new LinkedHashMap();

    public static DesktopModeEventLogger$Companion$TaskSizeUpdate createTaskSizeUpdate(DesktopModeEventLogger$Companion$ResizeTrigger desktopModeEventLogger$Companion$ResizeTrigger, DesktopModeEventLogger$Companion$InputMethod desktopModeEventLogger$Companion$InputMethod, ActivityManager.RunningTaskInfo runningTaskInfo, Integer num, Integer num2, DisplayController displayController) {
        DisplayLayout displayLayout;
        runningTaskInfo.configuration.windowConfiguration.getBounds();
        int iIntValue = num2.intValue();
        int iIntValue2 = num.intValue();
        Integer numValueOf = (displayController == null || (displayLayout = displayController.getDisplayLayout(runningTaskInfo.displayId)) == null) ? null : Integer.valueOf(displayLayout.mHeight * displayLayout.mWidth);
        int i = runningTaskInfo.taskId;
        int i2 = runningTaskInfo.effectiveUid;
        DesktopModeEventLogger$Companion$TaskSizeUpdate desktopModeEventLogger$Companion$TaskSizeUpdate = new DesktopModeEventLogger$Companion$TaskSizeUpdate();
        desktopModeEventLogger$Companion$TaskSizeUpdate.resizeTrigger = desktopModeEventLogger$Companion$ResizeTrigger;
        desktopModeEventLogger$Companion$TaskSizeUpdate.inputMethod = desktopModeEventLogger$Companion$InputMethod;
        desktopModeEventLogger$Companion$TaskSizeUpdate.instanceId = i;
        desktopModeEventLogger$Companion$TaskSizeUpdate.uid = i2;
        desktopModeEventLogger$Companion$TaskSizeUpdate.taskHeight = iIntValue;
        desktopModeEventLogger$Companion$TaskSizeUpdate.taskWidth = iIntValue2;
        desktopModeEventLogger$Companion$TaskSizeUpdate.displayArea = numValueOf;
        VarHandle.storeStoreFence();
        return desktopModeEventLogger$Companion$TaskSizeUpdate;
    }

    public static void logTaskSizeUpdated(int i, int i2, DesktopModeEventLogger$Companion$TaskSizeUpdate desktopModeEventLogger$Companion$TaskSizeUpdate) {
        DesktopModeEventLogger$Companion$ResizeTrigger desktopModeEventLogger$Companion$ResizeTrigger = desktopModeEventLogger$Companion$TaskSizeUpdate.resizeTrigger;
        if (desktopModeEventLogger$Companion$ResizeTrigger == null) {
            desktopModeEventLogger$Companion$ResizeTrigger = DesktopModeEventLogger$Companion$ResizeTrigger.UNKNOWN_RESIZE_TRIGGER;
        }
        int trigger = desktopModeEventLogger$Companion$ResizeTrigger.getTrigger();
        DesktopModeEventLogger$Companion$InputMethod desktopModeEventLogger$Companion$InputMethod = desktopModeEventLogger$Companion$TaskSizeUpdate.inputMethod;
        if (desktopModeEventLogger$Companion$InputMethod == null) {
            desktopModeEventLogger$Companion$InputMethod = DesktopModeEventLogger$Companion$InputMethod.UNKNOWN_INPUT_METHOD;
        }
        int method = desktopModeEventLogger$Companion$InputMethod.getMethod();
        int i3 = desktopModeEventLogger$Companion$TaskSizeUpdate.instanceId;
        int i4 = desktopModeEventLogger$Companion$TaskSizeUpdate.uid;
        int i5 = desktopModeEventLogger$Companion$TaskSizeUpdate.taskHeight;
        int i6 = desktopModeEventLogger$Companion$TaskSizeUpdate.taskWidth;
        Integer num = desktopModeEventLogger$Companion$TaskSizeUpdate.displayArea;
        FrameworkStatsLog.write(935, trigger, i, method, i2, i3, i4, i5, i6, num != null ? num.intValue() : -1);
    }

    public static void logTaskUpdate(int i, int i2, DesktopModeEventLogger$Companion$TaskUpdate desktopModeEventLogger$Companion$TaskUpdate) {
        int i3 = desktopModeEventLogger$Companion$TaskUpdate.instanceId;
        DesktopModeEventLogger$Companion$FocusReason desktopModeEventLogger$Companion$FocusReason = desktopModeEventLogger$Companion$TaskUpdate.focusReason;
        DesktopModeEventLogger$Companion$UnminimizeReason desktopModeEventLogger$Companion$UnminimizeReason = desktopModeEventLogger$Companion$TaskUpdate.unminimizeReason;
        int i4 = desktopModeEventLogger$Companion$TaskUpdate.uid;
        int i5 = desktopModeEventLogger$Companion$TaskUpdate.taskHeight;
        int i6 = desktopModeEventLogger$Companion$TaskUpdate.taskWidth;
        int i7 = desktopModeEventLogger$Companion$TaskUpdate.taskX;
        int i8 = desktopModeEventLogger$Companion$TaskUpdate.taskY;
        DesktopModeEventLogger$Companion$MinimizeReason desktopModeEventLogger$Companion$MinimizeReason = desktopModeEventLogger$Companion$TaskUpdate.minimizeReason;
        FrameworkStatsLog.write(819, i, i3, i4, i5, i6, i7, i8, i2, desktopModeEventLogger$Companion$MinimizeReason != null ? desktopModeEventLogger$Companion$MinimizeReason.getReason() : 0, desktopModeEventLogger$Companion$UnminimizeReason != null ? desktopModeEventLogger$Companion$UnminimizeReason.getReason() : 0, desktopModeEventLogger$Companion$TaskUpdate.visibleTaskCount, desktopModeEventLogger$Companion$FocusReason != null ? desktopModeEventLogger$Companion$FocusReason.getReason() : 0);
        EventLog.writeEvent(38502, Integer.valueOf(i), Integer.valueOf(desktopModeEventLogger$Companion$TaskUpdate.instanceId), Integer.valueOf(desktopModeEventLogger$Companion$TaskUpdate.uid), Integer.valueOf(desktopModeEventLogger$Companion$TaskUpdate.taskHeight), Integer.valueOf(desktopModeEventLogger$Companion$TaskUpdate.taskWidth), Integer.valueOf(desktopModeEventLogger$Companion$TaskUpdate.taskX), Integer.valueOf(desktopModeEventLogger$Companion$TaskUpdate.taskY), Integer.valueOf(i2), Integer.valueOf(desktopModeEventLogger$Companion$MinimizeReason != null ? desktopModeEventLogger$Companion$MinimizeReason.getReason() : 0), Integer.valueOf(desktopModeEventLogger$Companion$UnminimizeReason != null ? desktopModeEventLogger$Companion$UnminimizeReason.getReason() : 0), Integer.valueOf(desktopModeEventLogger$Companion$TaskUpdate.visibleTaskCount), Integer.valueOf(desktopModeEventLogger$Companion$FocusReason != null ? desktopModeEventLogger$Companion$FocusReason.getReason() : 0));
    }

    public final void logPendingSessionExit(int i, DesktopModeEventLogger$Companion$ExitReason desktopModeEventLogger$Companion$ExitReason) {
        Object obj = this.deskToSessionId.get(Integer.valueOf(i));
        if (obj == null) {
            obj = 0;
        }
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue == 0) {
            ProtoLog.w(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "DesktopModeLogger: No session id found for logging exit from deskId: %s", new Object[]{Integer.valueOf(i)});
        } else {
            ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "DesktopModeLogger: Logging session pending exit, session: %s deskId: %s reason: %s", new Object[]{Integer.valueOf(iIntValue), Integer.valueOf(i), desktopModeEventLogger$Companion$ExitReason.name()});
            this.pendingLogSessionExit.put(Integer.valueOf(i), desktopModeEventLogger$Companion$ExitReason);
        }
    }

    public final void logSessionEnter(int i, DesktopModeEventLogger$Companion$EnterReason desktopModeEventLogger$Companion$EnterReason) {
        if (this.deskToSessionId.containsKey(Integer.valueOf(i))) {
            ProtoLog.w(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "DesktopModeLogger: Existing desktop session: %s found on desk: %s mode enter", new Object[]{this.deskToSessionId.get(Integer.valueOf(i)), Integer.valueOf(i)});
        }
        int iNextInt = this.random.nextInt(1048576) + 1;
        this.deskToSessionId.put(Integer.valueOf(i), Integer.valueOf(iNextInt));
        if (this.wasPreviousTransitionExitByScreenOff && desktopModeEventLogger$Companion$EnterReason == DesktopModeEventLogger$Companion$EnterReason.UNKNOWN_ENTER) {
            this.wasPreviousTransitionExitByScreenOff = false;
            desktopModeEventLogger$Companion$EnterReason = DesktopModeEventLogger$Companion$EnterReason.SCREEN_ON;
        }
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "DesktopModeLogger: Logging session enter, session: %s deskId: %s reason: %s", new Object[]{Integer.valueOf(iNextInt), Integer.valueOf(i), desktopModeEventLogger$Companion$EnterReason.name()});
        FrameworkStatsLog.write(818, 1, desktopModeEventLogger$Companion$EnterReason.getReason(), 0, iNextInt);
        EventLog.writeEvent(38500, Integer.valueOf(desktopModeEventLogger$Companion$EnterReason.getReason()), Integer.valueOf(iNextInt));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void logTaskInfoChanged(com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$TaskUpdate r4, java.lang.Integer r5) {
        /*
            r3 = this;
            r0 = 0
            if (r5 == 0) goto L27
            int r1 = r5.intValue()
            r2 = -1
            if (r1 == r2) goto Lb
            goto Lc
        Lb:
            r5 = 0
        Lc:
            if (r5 == 0) goto L27
            int r5 = r5.intValue()
            java.util.Map r3 = r3.deskToSessionId
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.Object r3 = r3.getOrDefault(r5, r1)
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            goto L2d
        L27:
            java.util.concurrent.atomic.AtomicInteger r3 = r3.currentSessionId
            int r3 = r3.get()
        L2d:
            if (r3 != 0) goto L39
            com.android.wm.shell.protolog.ShellProtoLogGroup r3 = com.android.wm.shell.protolog.ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE
            java.lang.String r4 = "DesktopModeLogger: No session id found for logging task info changed"
            java.lang.Object[] r5 = new java.lang.Object[r0]
            com.android.internal.protolog.ProtoLog.w(r3, r4, r5)
            return
        L39:
            com.android.wm.shell.protolog.ShellProtoLogGroup r5 = com.android.wm.shell.protolog.ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            int r1 = r4.instanceId
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r1}
            java.lang.String r1 = "DesktopModeLogger: Logging task info changed, session: %s taskId: %s"
            com.android.internal.protolog.ProtoLog.v(r5, r1, r0)
            r5 = 3
            logTaskUpdate(r5, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.DesktopModeEventLogger.logTaskInfoChanged(com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$TaskUpdate, java.lang.Integer):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void logTaskResizingEnded(com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$ResizeTrigger r7, com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$InputMethod r8, android.app.ActivityManager.RunningTaskInfo r9, java.lang.Integer r10, java.lang.Integer r11, com.android.wm.shell.common.DisplayController r12, java.lang.Integer r13) {
        /*
            r6 = this;
            android.window.DesktopModeFlags r0 = android.window.DesktopModeFlags.ENABLE_RESIZING_METRICS
            boolean r0 = r0.isTrue()
            if (r0 != 0) goto L9
            return
        L9:
            r0 = 0
            if (r13 == 0) goto L30
            int r1 = r13.intValue()
            r2 = -1
            if (r1 == r2) goto L14
            goto L15
        L14:
            r13 = 0
        L15:
            if (r13 == 0) goto L30
            int r13 = r13.intValue()
            java.util.Map r6 = r6.deskToSessionId
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.Object r6 = r6.getOrDefault(r13, r1)
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            goto L36
        L30:
            java.util.concurrent.atomic.AtomicInteger r6 = r6.currentSessionId
            int r6 = r6.get()
        L36:
            if (r6 != 0) goto L42
            com.android.wm.shell.protolog.ShellProtoLogGroup r6 = com.android.wm.shell.protolog.ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE
            java.lang.String r7 = "DesktopModeLogger: No session id found for logging end of task resizing"
            java.lang.Object[] r8 = new java.lang.Object[r0]
            com.android.internal.protolog.ProtoLog.w(r6, r7, r8)
            return
        L42:
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$TaskSizeUpdate r7 = createTaskSizeUpdate(r0, r1, r2, r3, r4, r5)
            com.android.wm.shell.protolog.ShellProtoLogGroup r8 = com.android.wm.shell.protolog.ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE
            java.lang.Integer r9 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r9 = new java.lang.Object[]{r9, r7}
            java.lang.String r10 = "DesktopModeLogger: Logging task resize is ending, session: %s, taskSizeUpdate: %s"
            com.android.internal.protolog.ProtoLog.v(r8, r10, r9)
            r8 = 2
            logTaskSizeUpdated(r8, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.DesktopModeEventLogger.logTaskResizingEnded(com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$ResizeTrigger, com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$InputMethod, android.app.ActivityManager$RunningTaskInfo, java.lang.Integer, java.lang.Integer, com.android.wm.shell.common.DisplayController, java.lang.Integer):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void logTaskResizingStarted(com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$ResizeTrigger r7, com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$InputMethod r8, android.app.ActivityManager.RunningTaskInfo r9, java.lang.Integer r10, java.lang.Integer r11, com.android.wm.shell.common.DisplayController r12, java.lang.Integer r13) {
        /*
            r6 = this;
            android.window.DesktopModeFlags r0 = android.window.DesktopModeFlags.ENABLE_RESIZING_METRICS
            boolean r0 = r0.isTrue()
            if (r0 != 0) goto L9
            return
        L9:
            r0 = 0
            if (r13 == 0) goto L30
            int r1 = r13.intValue()
            r2 = -1
            if (r1 == r2) goto L14
            goto L15
        L14:
            r13 = 0
        L15:
            if (r13 == 0) goto L30
            int r13 = r13.intValue()
            java.util.Map r6 = r6.deskToSessionId
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.Object r6 = r6.getOrDefault(r13, r1)
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            goto L36
        L30:
            java.util.concurrent.atomic.AtomicInteger r6 = r6.currentSessionId
            int r6 = r6.get()
        L36:
            if (r6 != 0) goto L42
            com.android.wm.shell.protolog.ShellProtoLogGroup r6 = com.android.wm.shell.protolog.ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE
            java.lang.String r7 = "DesktopModeLogger: No session id found for logging start of task resizing"
            java.lang.Object[] r8 = new java.lang.Object[r0]
            com.android.internal.protolog.ProtoLog.w(r6, r7, r8)
            return
        L42:
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$TaskSizeUpdate r7 = createTaskSizeUpdate(r0, r1, r2, r3, r4, r5)
            com.android.wm.shell.protolog.ShellProtoLogGroup r8 = com.android.wm.shell.protolog.ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE
            java.lang.Integer r9 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r9 = new java.lang.Object[]{r9, r7}
            java.lang.String r10 = "DesktopModeLogger: Logging task resize is starting, session: %s, taskSizeUpdate: %s"
            com.android.internal.protolog.ProtoLog.v(r8, r10, r9)
            r8 = 1
            logTaskSizeUpdated(r8, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.DesktopModeEventLogger.logTaskResizingStarted(com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$ResizeTrigger, com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$InputMethod, android.app.ActivityManager$RunningTaskInfo, java.lang.Integer, java.lang.Integer, com.android.wm.shell.common.DisplayController, java.lang.Integer):void");
    }

    public static /* synthetic */ void getCurrentSessionId$annotations() {
    }

    public static /* synthetic */ void getDeskToSessionId$annotations() {
    }
}
