package com.android.wm.shell.fullscreen;

import android.app.ActivityManager;
import android.graphics.Point;
import android.util.SparseArray;
import android.view.SurfaceControl;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.windowdecor.WindowDecorViewModel;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FullscreenTaskListener implements ShellTaskOrganizer.TaskListener {
    public Optional mDesktopWallpaperActivityTokenProviderOptional;
    public ShellTaskOrganizer mShellTaskOrganizer;
    public SparseArray mTasks;
    public Optional mWindowDecorViewModelOptional;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class State {
        public SurfaceControl mLeash;
        public ActivityManager.RunningTaskInfo mTaskInfo;
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskListener
    public final void attachChildSurfaceToTask(int i, SurfaceControl.Builder builder) {
        SurfaceControl surfaceControlFindTaskSurface$1 = findTaskSurface$1(i);
        if (surfaceControlFindTaskSurface$1 != null) {
            builder.setParent(surfaceControlFindTaskSurface$1);
        }
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskListener
    public final void dump$1(String str, PrintWriter printWriter) {
        String strConcat = str.concat("  ");
        printWriter.println(str + this);
        printWriter.println(strConcat + this.mTasks.size() + " Tasks");
    }

    public final SurfaceControl findTaskSurface$1(int i) {
        State state = (State) this.mTasks.get(i);
        if (state != null) {
            return state.mLeash;
        }
        if (!ProtoLogImpl_1322769534.Cache.WM_SHELL_TASK_ORG_enabled[3]) {
            return null;
        }
        ProtoLogImpl_1322769534.w(ShellProtoLogGroup.WM_SHELL_TASK_ORG, -3720826526861609285L, 1, Long.valueOf(i));
        return null;
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskAppearedListener
    public final void onTaskAppeared(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) {
        if (this.mTasks.get(runningTaskInfo.taskId) != null) {
            throw new IllegalStateException("Task appeared more than once: #" + runningTaskInfo.taskId);
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, 1427696159067159186L, 1, Long.valueOf(runningTaskInfo.taskId));
        }
        State state = new State();
        state.mLeash = surfaceControl;
        state.mTaskInfo = runningTaskInfo;
        this.mTasks.put(runningTaskInfo.taskId, state);
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskInfoChangedListener
    public final void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        State state = (State) this.mTasks.get(runningTaskInfo.taskId);
        Point point = state.mTaskInfo.positionInParent;
        if (this.mWindowDecorViewModelOptional.isPresent()) {
            ((WindowDecorViewModel) this.mWindowDecorViewModelOptional.get()).onTaskInfoChanged(runningTaskInfo);
        }
        state.mTaskInfo = runningTaskInfo;
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskVanishedListener
    public final void onTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
        int i = 0;
        int i2 = 1;
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, 2639626852593250505L, 1, Long.valueOf(runningTaskInfo.taskId));
        }
        this.mTasks.remove(runningTaskInfo.taskId);
        Optional optional = this.mWindowDecorViewModelOptional;
        FullscreenTaskListener$$ExternalSyntheticLambda1 fullscreenTaskListener$$ExternalSyntheticLambda1 = new FullscreenTaskListener$$ExternalSyntheticLambda1(i);
        fullscreenTaskListener$$ExternalSyntheticLambda1.f$0 = runningTaskInfo;
        VarHandle.storeStoreFence();
        optional.ifPresent(fullscreenTaskListener$$ExternalSyntheticLambda1);
        Optional optional2 = this.mDesktopWallpaperActivityTokenProviderOptional;
        FullscreenTaskListener$$ExternalSyntheticLambda1 fullscreenTaskListener$$ExternalSyntheticLambda12 = new FullscreenTaskListener$$ExternalSyntheticLambda1(i2);
        fullscreenTaskListener$$ExternalSyntheticLambda12.f$0 = runningTaskInfo;
        VarHandle.storeStoreFence();
        optional2.ifPresent(fullscreenTaskListener$$ExternalSyntheticLambda12);
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskListener
    public final void reparentChildSurfaceToTask(int i, SurfaceControl.Transaction transaction, SurfaceControl surfaceControl) {
        SurfaceControl surfaceControlFindTaskSurface$1 = findTaskSurface$1(i);
        if (surfaceControlFindTaskSurface$1 != null) {
            transaction.reparent(surfaceControl, surfaceControlFindTaskSurface$1);
        }
    }

    public final String toString() {
        return "FullscreenTaskListener";
    }
}
