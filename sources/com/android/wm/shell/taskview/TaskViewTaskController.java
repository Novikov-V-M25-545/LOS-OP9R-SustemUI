package com.android.wm.shell.taskview;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Binder;
import android.util.CloseGuard;
import android.view.SurfaceControl;
import android.view.WindowInsets;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.taskview.TaskView;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TaskViewTaskController implements ShellTaskOrganizer.TaskListener {
    public Rect mCaptionInsets;
    public final Binder mCaptionInsetsOwner;
    public final Context mContext;
    public final CloseGuard mGuard;
    public TaskView.Listener mListener;
    public Executor mListenerExecutor;
    public boolean mNotifiedForInitialized;
    public ActivityManager.RunningTaskInfo mPendingInfo;
    public final Executor mShellExecutor;
    public SurfaceControl mSurfaceControl;
    public boolean mSurfaceCreated;
    public ActivityManager.RunningTaskInfo mTaskInfo;
    public SurfaceControl mTaskLeash;
    public boolean mTaskNotFound;
    public final ShellTaskOrganizer mTaskOrganizer;
    public WindowContainerToken mTaskToken;
    public TaskView mTaskViewBase;
    public final TaskViewController mTaskViewController;
    public final SurfaceControl.Transaction mTransaction;

    public TaskViewTaskController(Context context, ShellTaskOrganizer shellTaskOrganizer, TaskViewController taskViewController) {
        CloseGuard closeGuard = new CloseGuard();
        this.mGuard = closeGuard;
        this.mTransaction = new SurfaceControl.Transaction();
        this.mCaptionInsetsOwner = new Binder();
        this.mContext = context;
        this.mTaskOrganizer = shellTaskOrganizer;
        Executor executor = shellTaskOrganizer.getExecutor();
        this.mShellExecutor = executor;
        this.mTaskViewController = taskViewController;
        TaskViewTaskController$$ExternalSyntheticLambda1 taskViewTaskController$$ExternalSyntheticLambda1 = new TaskViewTaskController$$ExternalSyntheticLambda1(1);
        taskViewTaskController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(taskViewTaskController$$ExternalSyntheticLambda1);
        closeGuard.open("release");
    }

    public final void applyCaptionInsetsIfNeeded() {
        if (this.mTaskToken == null) {
            return;
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        if (this.mCaptionInsets != null) {
            windowContainerTransaction.addInsetsSource(this.mTaskToken, this.mCaptionInsetsOwner, 0, WindowInsets.Type.captionBar(), Insets.of(0, this.mCaptionInsets.height(), 0, 0), (Rect[]) null, 0);
        } else {
            windowContainerTransaction.removeInsetsSource(this.mTaskToken, this.mCaptionInsetsOwner, 0, WindowInsets.Type.captionBar());
        }
        this.mTaskOrganizer.applyTransaction(windowContainerTransaction);
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskListener
    public final void attachChildSurfaceToTask(int i, SurfaceControl.Builder builder) {
        builder.setParent(findTaskSurface$4(i));
    }

    public final void cleanUpPendingTask() {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -89449624313712444L, 1, Long.valueOf(hashCode()), String.valueOf(this.mPendingInfo));
        }
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mPendingInfo;
        if (runningTaskInfo != null) {
            notifyTaskRemovalStarted(runningTaskInfo);
            this.mTaskViewBase.getClass();
            this.mTaskViewController.removeTaskView(this, runningTaskInfo.token);
        }
        resetTaskInfo();
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskListener
    public final void dump$1(String str, PrintWriter printWriter) {
        printWriter.println(str + this);
    }

    public final void finalize() throws Throwable {
        try {
            CloseGuard closeGuard = this.mGuard;
            if (closeGuard != null) {
                closeGuard.warnIfOpen();
                performRelease();
            }
        } finally {
            super.finalize();
        }
    }

    public final SurfaceControl findTaskSurface$4(int i) {
        SurfaceControl surfaceControl;
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskInfo;
        if (runningTaskInfo == null || (surfaceControl = this.mTaskLeash) == null || runningTaskInfo.taskId != i) {
            throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "There is no surface for taskId="));
        }
        return surfaceControl;
    }

    public ActivityManager.RunningTaskInfo getPendingInfo() {
        return this.mPendingInfo;
    }

    public SurfaceControl getTaskLeash() {
        return this.mTaskLeash;
    }

    public final void notifyTaskRemovalStarted(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (this.mListener == null) {
            return;
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 8524812537064797310L, 1, Long.valueOf(hashCode()), String.valueOf(runningTaskInfo));
        }
        int i = runningTaskInfo.taskId;
        Executor executor = this.mListenerExecutor;
        TaskViewTaskController$$ExternalSyntheticLambda0 taskViewTaskController$$ExternalSyntheticLambda0 = new TaskViewTaskController$$ExternalSyntheticLambda0(0);
        taskViewTaskController$$ExternalSyntheticLambda0.f$0 = this;
        taskViewTaskController$$ExternalSyntheticLambda0.f$1 = i;
        VarHandle.storeStoreFence();
        executor.execute(taskViewTaskController$$ExternalSyntheticLambda0);
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskListener
    public final void onBackPressedOnTaskRoot(ActivityManager.RunningTaskInfo runningTaskInfo) {
        WindowContainerToken windowContainerToken = this.mTaskToken;
        int i = 1;
        if (windowContainerToken == null || !windowContainerToken.equals(runningTaskInfo.token)) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -6306367295389616076L, 1, Long.valueOf(hashCode()));
                return;
            }
            return;
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -6780203471343304764L, 1, Long.valueOf(hashCode()), String.valueOf(runningTaskInfo));
        }
        if (this.mListener != null) {
            int i2 = runningTaskInfo.taskId;
            Executor executor = this.mListenerExecutor;
            TaskViewTaskController$$ExternalSyntheticLambda0 taskViewTaskController$$ExternalSyntheticLambda0 = new TaskViewTaskController$$ExternalSyntheticLambda0(i);
            taskViewTaskController$$ExternalSyntheticLambda0.f$0 = this;
            taskViewTaskController$$ExternalSyntheticLambda0.f$1 = i2;
            VarHandle.storeStoreFence();
            executor.execute(taskViewTaskController$$ExternalSyntheticLambda0);
        }
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskAppearedListener
    public final void onTaskAppeared(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 8149147775891816101L, 1, Long.valueOf(hashCode()), String.valueOf(runningTaskInfo));
        }
        this.mPendingInfo = runningTaskInfo;
        if (this.mTaskNotFound) {
            cleanUpPendingTask();
        }
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskInfoChangedListener
    public final void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        TaskView taskView = this.mTaskViewBase;
        taskView.getClass();
        ActivityManager.TaskDescription taskDescription = runningTaskInfo.taskDescription;
        if (taskDescription != null) {
            int backgroundColor = taskDescription.getBackgroundColor();
            TaskView$$ExternalSyntheticLambda1 taskView$$ExternalSyntheticLambda1 = new TaskView$$ExternalSyntheticLambda1(1);
            taskView$$ExternalSyntheticLambda1.f$0 = taskView;
            taskView$$ExternalSyntheticLambda1.f$1 = backgroundColor;
            VarHandle.storeStoreFence();
            taskView.runOnViewThread(taskView$$ExternalSyntheticLambda1);
        }
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskVanishedListener
    public final void onTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 6947373302318120182L, 1, Long.valueOf(hashCode()), String.valueOf(runningTaskInfo));
        }
        WindowContainerToken windowContainerToken = this.mTaskToken;
        if (windowContainerToken == null || !windowContainerToken.equals(runningTaskInfo.token)) {
            return;
        }
        ActivityManager.RunningTaskInfo runningTaskInfo2 = this.mTaskInfo;
        if (runningTaskInfo2 != null) {
            notifyTaskRemovalStarted(runningTaskInfo2);
            this.mTaskViewBase.getClass();
        }
        resetTaskInfo();
    }

    public final void performRelease() {
        Executor executor = this.mShellExecutor;
        TaskViewTaskController$$ExternalSyntheticLambda1 taskViewTaskController$$ExternalSyntheticLambda1 = new TaskViewTaskController$$ExternalSyntheticLambda1(3);
        taskViewTaskController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(taskViewTaskController$$ExternalSyntheticLambda1);
        this.mGuard.close();
        if (this.mListener == null || !this.mNotifiedForInitialized) {
            return;
        }
        Executor executor2 = this.mListenerExecutor;
        TaskViewTaskController$$ExternalSyntheticLambda1 taskViewTaskController$$ExternalSyntheticLambda12 = new TaskViewTaskController$$ExternalSyntheticLambda1(4);
        taskViewTaskController$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        executor2.execute(taskViewTaskController$$ExternalSyntheticLambda12);
        this.mNotifiedForInitialized = false;
    }

    public final Rect prepareOpen(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -2608110745167841291L, 1, Long.valueOf(hashCode()));
        }
        this.mPendingInfo = null;
        this.mTaskInfo = runningTaskInfo;
        this.mTaskToken = runningTaskInfo.token;
        this.mTaskLeash = new SurfaceControl(surfaceControl, "TaskController.prepareOpen");
        if (!this.mSurfaceCreated) {
            return null;
        }
        TaskView taskView = this.mTaskViewBase;
        taskView.getBoundsOnScreen(taskView.mTmpRect);
        return taskView.mTmpRect;
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskListener
    public final void reparentChildSurfaceToTask(int i, SurfaceControl.Transaction transaction, SurfaceControl surfaceControl) {
        transaction.reparent(surfaceControl, findTaskSurface$4(i));
    }

    public final void resetTaskInfo() {
        this.mTaskInfo = null;
        this.mTaskToken = null;
        SurfaceControl surfaceControl = this.mTaskLeash;
        if (surfaceControl != null) {
            surfaceControl.release();
            this.mTaskLeash = null;
        }
        this.mPendingInfo = null;
        this.mTaskNotFound = false;
    }

    public final void setCaptionInsets(Rect rect) {
        Rect rect2 = this.mCaptionInsets;
        if (rect2 == null || !rect2.equals(rect)) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 9034453937711626362L, 1, Long.valueOf(hashCode()), String.valueOf(rect));
            }
            this.mCaptionInsets = rect;
            applyCaptionInsetsIfNeeded();
        }
    }

    public final void setTaskNotFound() {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -2449561390339638988L, 1, Long.valueOf(hashCode()));
        }
        this.mTaskNotFound = true;
        if (this.mPendingInfo != null) {
            cleanUpPendingTask();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TaskViewTaskController:");
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskInfo;
        sb.append(runningTaskInfo != null ? Integer.valueOf(runningTaskInfo.taskId) : "null");
        return sb.toString();
    }
}
