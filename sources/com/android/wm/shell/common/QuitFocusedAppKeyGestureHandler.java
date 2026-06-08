package com.android.wm.shell.common;

import android.app.ActivityManager;
import android.app.IActivityTaskManager;
import android.hardware.input.InputManager;
import android.hardware.input.KeyGestureEvent;
import android.os.IBinder;
import android.os.RemoteException;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.desktopmode.DesktopModeKeyGestureHandler;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.transition.FocusTransitionObserver;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import kotlin.jvm.internal.SpreadBuilder;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QuitFocusedAppKeyGestureHandler implements InputManager.KeyGestureEventHandler {
    public IActivityTaskManager activityTaskManagerService;
    public Optional desktopModeKeyGestureHandler;
    public FocusTransitionObserver focusTransitionObserver;
    public LockTaskChangeListener lockTaskChangeListener;

    public static void logV(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL;
        String strConcat = "%s: ".concat(str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "QuitFocusedAppKeyGestureHandler", objArr);
        ProtoLog.v(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public static void logW(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL;
        String strConcat = "%s: ".concat(str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "QuitFocusedAppKeyGestureHandler", objArr);
        ProtoLog.w(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public final void handleKeyGestureEvent(KeyGestureEvent keyGestureEvent, IBinder iBinder) {
        if (keyGestureEvent.getKeyGestureType() != 80) {
            logW("Unsupported key gesture received " + keyGestureEvent, new Object[0]);
            return;
        }
        if (keyGestureEvent.getAction() == 1 || keyGestureEvent.isCancelled()) {
            logV("Quit focused app gesture not complete or cancelled", new Object[0]);
            return;
        }
        DesktopModeKeyGestureHandler desktopModeKeyGestureHandler = (DesktopModeKeyGestureHandler) this.desktopModeKeyGestureHandler.orElse(null);
        if (desktopModeKeyGestureHandler != null) {
            ActivityManager.RunningTaskInfo globallyFocusedDesktopTask = desktopModeKeyGestureHandler.getGloballyFocusedDesktopTask();
            if (globallyFocusedDesktopTask != null) {
                DesktopModeKeyGestureHandler.logV("Found focused desktop task %d to close", Integer.valueOf(globallyFocusedDesktopTask.taskId));
                ShellExecutor shellExecutor = desktopModeKeyGestureHandler.mainExecutor;
                DesktopModeKeyGestureHandler.AnonymousClass8 anonymousClass8 = new DesktopModeKeyGestureHandler.AnonymousClass8(5);
                anonymousClass8.this$0 = desktopModeKeyGestureHandler;
                anonymousClass8.$focusedTask = globallyFocusedDesktopTask;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor).execute(anonymousClass8);
                logV("Closed focused desktop task", new Object[0]);
                return;
            }
            DesktopModeKeyGestureHandler.logV("Globally focused desktop task is not found to close. focusedDisplayId=%d", Integer.valueOf(desktopModeKeyGestureHandler.focusTransitionObserver.getGloballyFocusedDisplayId()));
        }
        if (this.lockTaskChangeListener.lockTaskMode != 0) {
            logW("Device in lock task mode: Unable to quit", new Object[0]);
            return;
        }
        try {
            int globallyFocusedTaskId = this.focusTransitionObserver.getGloballyFocusedTaskId();
            if (globallyFocusedTaskId == -1) {
                logW("The global focused task not found: Unable to quit", new Object[0]);
            } else {
                this.activityTaskManagerService.removeTask(globallyFocusedTaskId);
            }
        } catch (RemoteException e) {
            ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL;
            String strConcat = "%s: ".concat("Unable to quit focused task " + e);
            SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "QuitFocusedAppKeyGestureHandler", new Object[0]);
            ProtoLog.e(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
        }
    }
}
