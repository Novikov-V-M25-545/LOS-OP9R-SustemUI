package com.android.wm.shell.freeform;

import android.app.ActivityManager;
import android.util.SparseArray;
import android.view.SurfaceControl;
import android.window.DesktopExperienceFlags;
import android.window.DesktopModeFlags;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.core.util.SparseArrayKt;
import com.android.internal.protolog.ProtoLog;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.LaunchAdjacentController;
import com.android.wm.shell.desktopmode.DesktopModeLoggerTransitionObserver;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.windowdecor.WindowDecorViewModel;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FreeformTaskListener implements ShellTaskOrganizer.TaskListener, ShellTaskOrganizer.FocusListener {
    public DesktopModeLoggerTransitionObserver mDesktopModeLoggerTransitionObserver;
    public DesktopState mDesktopState;
    public Optional mDesktopTasksController;
    public Optional mDesktopUserRepositories;
    public LaunchAdjacentController mLaunchAdjacentController;
    public ShellTaskOrganizer mShellTaskOrganizer;
    public Optional mTaskChangeListener;
    public SparseArray mTasks;
    public WindowDecorViewModel mWindowDecorationViewModel;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class State {
        public SurfaceControl mLeash;
        public ActivityManager.RunningTaskInfo mTaskInfo;
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskListener
    public final void attachChildSurfaceToTask(int i, SurfaceControl.Builder builder) {
        builder.setParent(findTaskSurface(i));
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskListener
    public final void dump$1(String str, PrintWriter printWriter) {
        String strConcat = str.concat("  ");
        printWriter.println(str + this);
        printWriter.println(strConcat + this.mTasks.size() + " tasks");
    }

    public final SurfaceControl findTaskSurface(int i) {
        if (this.mTasks.contains(i)) {
            return ((State) this.mTasks.get(i)).mLeash;
        }
        throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "There is no surface for taskId="));
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.FocusListener
    public final void onFocusTaskChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (runningTaskInfo.getWindowingMode() != 5 || DesktopExperienceFlags.ENABLE_WINDOWING_TRANSITION_HANDLERS_OBSERVERS.isTrue()) {
            return;
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, -7439399594908437276L, 13, Long.valueOf(runningTaskInfo.taskId), Boolean.valueOf(runningTaskInfo.isFocused));
        }
        if (this.mDesktopState.canEnterDesktopMode() && runningTaskInfo.isFocused && this.mDesktopUserRepositories.isPresent()) {
            ((DesktopUserRepositories) this.mDesktopUserRepositories.get()).getProfile(runningTaskInfo.userId).addTask(runningTaskInfo.configuration.windowConfiguration.getBounds(), runningTaskInfo.displayId, runningTaskInfo.taskId, runningTaskInfo.isVisible);
        }
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskAppearedListener
    public final void onTaskAppeared(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) {
        if (this.mTasks.get(runningTaskInfo.taskId) != null) {
            throw new IllegalStateException("Task appeared more than once: #" + runningTaskInfo.taskId);
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, -522657126447760400L, 1, Long.valueOf(runningTaskInfo.taskId));
        }
        State state = new State();
        state.mTaskInfo = runningTaskInfo;
        state.mLeash = surfaceControl;
        this.mTasks.put(runningTaskInfo.taskId, state);
        if (!DesktopExperienceFlags.ENABLE_WINDOWING_TRANSITION_HANDLERS_OBSERVERS.isTrue() && this.mDesktopState.canEnterDesktopMode()) {
            Optional optional = this.mDesktopUserRepositories;
            FreeformTaskListener$$ExternalSyntheticLambda0 freeformTaskListener$$ExternalSyntheticLambda0 = new FreeformTaskListener$$ExternalSyntheticLambda0(2);
            freeformTaskListener$$ExternalSyntheticLambda0.f$0 = runningTaskInfo;
            VarHandle.storeStoreFence();
            optional.ifPresent(freeformTaskListener$$ExternalSyntheticLambda0);
        }
        updateLaunchAdjacentController$1();
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskInfoChangedListener
    public final void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        State state = (State) this.mTasks.get(runningTaskInfo.taskId);
        int i = 0;
        int i2 = 1;
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, -6374475520259048639L, 1, Long.valueOf(runningTaskInfo.taskId));
        }
        if (!DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
            Optional optional = this.mDesktopTasksController;
            FreeformTaskListener$$ExternalSyntheticLambda0 freeformTaskListener$$ExternalSyntheticLambda0 = new FreeformTaskListener$$ExternalSyntheticLambda0(i);
            freeformTaskListener$$ExternalSyntheticLambda0.f$0 = runningTaskInfo;
            VarHandle.storeStoreFence();
            optional.ifPresent(freeformTaskListener$$ExternalSyntheticLambda0);
        }
        this.mWindowDecorationViewModel.onTaskInfoChanged(runningTaskInfo);
        state.mTaskInfo = runningTaskInfo;
        if (this.mDesktopState.canEnterDesktopMode()) {
            if (DesktopExperienceFlags.ENABLE_WINDOWING_TRANSITION_HANDLERS_OBSERVERS.isTrue()) {
                Optional optional2 = this.mTaskChangeListener;
                FreeformTaskListener$$ExternalSyntheticLambda0 freeformTaskListener$$ExternalSyntheticLambda02 = new FreeformTaskListener$$ExternalSyntheticLambda0(i2);
                freeformTaskListener$$ExternalSyntheticLambda02.f$0 = runningTaskInfo;
                VarHandle.storeStoreFence();
                optional2.ifPresent(freeformTaskListener$$ExternalSyntheticLambda02);
            } else if (this.mDesktopUserRepositories.isPresent()) {
                ((DesktopUserRepositories) this.mDesktopUserRepositories.get()).getProfile(runningTaskInfo.userId).updateTask(runningTaskInfo.configuration.windowConfiguration.getBounds(), runningTaskInfo.displayId, runningTaskInfo.taskId, runningTaskInfo.isVisible);
            }
        }
        updateLaunchAdjacentController$1();
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskVanishedListener
    public final void onTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, -4742266005662387936L, 1, Long.valueOf(runningTaskInfo.taskId));
        }
        this.mTasks.remove(runningTaskInfo.taskId);
        if (!DesktopExperienceFlags.ENABLE_WINDOWING_TRANSITION_HANDLERS_OBSERVERS.isTrue() && this.mDesktopState.canEnterDesktopMode() && this.mDesktopUserRepositories.isPresent()) {
            DesktopRepository profile = ((DesktopUserRepositories) this.mDesktopUserRepositories.get()).getProfile(runningTaskInfo.userId);
            boolean zIsMinimizedTask = profile.isMinimizedTask(runningTaskInfo.taskId);
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_DESKTOP_MODE_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, -2751190845609264963L, 13, Long.valueOf(runningTaskInfo.taskId), Boolean.valueOf(zIsMinimizedTask));
            }
            if (!DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_BACK_NAVIGATION.isTrue() || !zIsMinimizedTask) {
                profile.removeClosingTask(runningTaskInfo.taskId);
                profile.removeTask(runningTaskInfo.taskId);
            }
        }
        DesktopModeLoggerTransitionObserver desktopModeLoggerTransitionObserver = this.mDesktopModeLoggerTransitionObserver;
        if (desktopModeLoggerTransitionObserver.visibleFreeformTaskChanges.indexOfKey(runningTaskInfo.taskId) >= 0) {
            SparseArray sparseArray = new SparseArray();
            SparseArrayKt.putAll(sparseArray, desktopModeLoggerTransitionObserver.visibleFreeformTaskChanges);
            sparseArray.remove(runningTaskInfo.taskId);
            ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "DesktopModeLogger: processing tasks after task vanished %s", new Object[]{Integer.valueOf(sparseArray.size())});
            desktopModeLoggerTransitionObserver.identifyLogEventAndUpdateState(null, null, desktopModeLoggerTransitionObserver.visibleFreeformTaskChanges, sparseArray, null);
        }
        this.mWindowDecorationViewModel.onTaskVanished(runningTaskInfo);
        updateLaunchAdjacentController$1();
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskListener
    public final void reparentChildSurfaceToTask(int i, SurfaceControl.Transaction transaction, SurfaceControl surfaceControl) {
        transaction.reparent(surfaceControl, findTaskSurface(i));
    }

    public final String toString() {
        return "FreeformTaskListener";
    }

    public final void updateLaunchAdjacentController$1() {
        LaunchAdjacentController launchAdjacentController = this.mLaunchAdjacentController;
        if (DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
            return;
        }
        for (int i = 0; i < this.mTasks.size(); i++) {
            if (((State) this.mTasks.valueAt(i)).mTaskInfo.isVisible) {
                launchAdjacentController.setLaunchAdjacentEnabled(false);
                return;
            }
        }
        launchAdjacentController.setLaunchAdjacentEnabled(true);
    }
}
