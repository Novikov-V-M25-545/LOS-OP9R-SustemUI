package com.android.wm.shell.taskview;

import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.graphics.Rect;
import android.os.Binder;
import android.os.IBinder;
import android.util.ArrayMap;
import android.util.Slog;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.keyguard.KeyguardUpdateMonitor$$ExternalSyntheticOutline0;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.taskview.TaskView;
import com.android.wm.shell.taskview.TaskViewRepository;
import com.android.wm.shell.transition.TransitionDispatchState$DummyTransitionDispatchState;
import com.android.wm.shell.transition.Transitions;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TaskViewTransitions implements Transitions.TransitionHandler, TaskViewController {
    public final ArrayList mPending = new ArrayList();
    public final boolean[] mRegistered = {false};
    public final Executor mShellExecutor;
    public final ShellTaskOrganizer mTaskOrganizer;
    public final TaskViewRepository mTaskViewRepo;
    public final Transitions mTransitions;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface ExternalTransition {
        IBinder start();
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    class PendingTransition {
        public IBinder mClaimed;
        public ExternalTransition mExternalTransition;
        public final IBinder mLaunchCookie;
        public final TaskViewTaskController mTaskView;
        public final int mType;
        public final WindowContainerTransaction mWct;

        public PendingTransition(int i, WindowContainerTransaction windowContainerTransaction, TaskViewTaskController taskViewTaskController, IBinder iBinder) {
            this.mType = i;
            this.mWct = windowContainerTransaction;
            this.mTaskView = taskViewTaskController;
            this.mLaunchCookie = iBinder;
        }
    }

    public TaskViewTransitions(Transitions transitions, TaskViewRepository taskViewRepository, ShellTaskOrganizer shellTaskOrganizer) {
        new SurfaceControl.Transaction();
        this.mTransitions = transitions;
        this.mTaskOrganizer = shellTaskOrganizer;
        this.mShellExecutor = shellTaskOrganizer.getExecutor();
        this.mTaskViewRepo = taskViewRepository;
    }

    public final void dump(PrintWriter printWriter) {
        StringBuilder sbM = KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(printWriter, "TaskViewTransitions state:", "  Pending transitions count: ");
        sbM.append(this.mPending.size());
        printWriter.println(sbM.toString());
        ArrayList arrayList = this.mPending;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            PendingTransition pendingTransition = (PendingTransition) obj;
            pendingTransition.getClass();
            printWriter.print("    ");
            printWriter.println("Pending transition:");
            printWriter.print("    ");
            printWriter.println("  task view: " + pendingTransition.mTaskView);
            printWriter.print("    ");
            printWriter.println("  transition type: " + pendingTransition.mType);
            printWriter.print("    ");
            printWriter.println("  external transition: " + pendingTransition.mExternalTransition);
            printWriter.print("    ");
            printWriter.println("  claim token: " + pendingTransition.mClaimed);
        }
        TaskViewRepository taskViewRepository = this.mTaskViewRepo;
        taskViewRepository.getClass();
        printWriter.print("  ");
        printWriter.println("TaskViewRepository state:");
        printWriter.print("  ");
        printWriter.println("  task view count: " + taskViewRepository.mTaskViews.size());
        ArrayList arrayList2 = taskViewRepository.mTaskViews;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            TaskViewRepository.TaskViewState taskViewState = (TaskViewRepository.TaskViewState) obj2;
            printWriter.print("  ");
            printWriter.println("    task view: " + ((TaskViewTaskController) taskViewState.mTaskView.get()));
            printWriter.print("  ");
            printWriter.println("      is visible: " + taskViewState.mVisible);
            printWriter.print("  ");
            printWriter.println("      bounds: " + taskViewState.mBounds);
        }
    }

    public final void enqueueExternal(TaskViewTaskController taskViewTaskController, ExternalTransition externalTransition) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, 1980701288168700420L, 20, String.valueOf(externalTransition), Long.valueOf(taskViewTaskController.hashCode()), Long.valueOf(this.mPending.size()));
        }
        PendingTransition pendingTransition = new PendingTransition(0, null, taskViewTaskController, null);
        pendingTransition.mExternalTransition = externalTransition;
        this.mPending.add(pendingTransition);
        startNextTransition();
    }

    public final void enqueueRunningExternal(TaskViewTaskController taskViewTaskController, IBinder iBinder) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, -8237223860018596425L, 20, String.valueOf(iBinder), Long.valueOf(taskViewTaskController.hashCode()), Long.valueOf(this.mPending.size()));
        }
        PendingTransition pendingTransition = new PendingTransition(0, null, taskViewTaskController, null);
        TaskViewTransitions$$ExternalSyntheticLambda0 taskViewTransitions$$ExternalSyntheticLambda0 = new TaskViewTransitions$$ExternalSyntheticLambda0();
        taskViewTransitions$$ExternalSyntheticLambda0.f$0 = iBinder;
        VarHandle.storeStoreFence();
        pendingTransition.mExternalTransition = taskViewTransitions$$ExternalSyntheticLambda0;
        pendingTransition.mClaimed = iBinder;
        this.mPending.add(pendingTransition);
    }

    public PendingTransition findPending(IBinder iBinder) {
        for (int i = 0; i < this.mPending.size(); i++) {
            if (((PendingTransition) this.mPending.get(i)).mClaimed == iBinder) {
                return (PendingTransition) this.mPending.get(i);
            }
        }
        return null;
    }

    public PendingTransition findPendingOpeningTransition(TaskViewTaskController taskViewTaskController) {
        for (int size = this.mPending.size() - 1; size >= 0; size--) {
            if (((PendingTransition) this.mPending.get(size)).mTaskView == taskViewTaskController && ((PendingTransition) this.mPending.get(size)).mExternalTransition == null && TransitionUtil.isOpeningType(((PendingTransition) this.mPending.get(size)).mType)) {
                return (PendingTransition) this.mPending.get(size);
            }
        }
        return null;
    }

    public final TaskViewTaskController findTaskView(ActivityManager.RunningTaskInfo runningTaskInfo) {
        TaskViewRepository.TaskViewState taskViewState;
        WindowContainerToken windowContainerToken = runningTaskInfo.token;
        TaskViewRepository taskViewRepository = this.mTaskViewRepo;
        int size = taskViewRepository.mTaskViews.size();
        while (true) {
            size--;
            if (size < 0) {
                taskViewState = null;
                break;
            }
            TaskViewTaskController taskViewTaskController = (TaskViewTaskController) ((TaskViewRepository.TaskViewState) taskViewRepository.mTaskViews.get(size)).mTaskView.get();
            if (taskViewTaskController == null) {
                taskViewRepository.mTaskViews.remove(size);
            } else {
                ActivityManager.RunningTaskInfo runningTaskInfo2 = taskViewTaskController.mTaskInfo;
                if (runningTaskInfo2 != null && runningTaskInfo2.token.equals(windowContainerToken)) {
                    taskViewState = (TaskViewRepository.TaskViewState) taskViewRepository.mTaskViews.get(size);
                    break;
                }
            }
        }
        if (taskViewState != null) {
            return (TaskViewTaskController) taskViewState.mTaskView.get();
        }
        return null;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        TaskViewTaskController taskViewTaskControllerFindTaskView;
        ActivityManager.RunningTaskInfo triggerTask = transitionRequestInfo.getTriggerTask();
        if (triggerTask == null || (taskViewTaskControllerFindTaskView = findTaskView(triggerTask)) == null) {
            return null;
        }
        if (!TransitionUtil.isClosingType(transitionRequestInfo.getType())) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -5939057091593423711L, 5, Long.valueOf(taskViewTaskControllerFindTaskView.hashCode()), Long.valueOf(iBinder.hashCode()));
            }
            return null;
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 462858916174118113L, 5, Long.valueOf(taskViewTaskControllerFindTaskView.hashCode()), Long.valueOf(iBinder.hashCode()));
        }
        PendingTransition pendingTransition = new PendingTransition(transitionRequestInfo.getType(), null, taskViewTaskControllerFindTaskView, null);
        pendingTransition.mClaimed = iBinder;
        this.mPending.add(pendingTransition);
        return new WindowContainerTransaction();
    }

    public final void onExternalDone(IBinder iBinder) {
        PendingTransition pendingTransitionFindPending = findPending(iBinder);
        if (pendingTransitionFindPending == null) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[3]) {
                ProtoLogImpl_1322769534.w(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 1084607812428641646L, 0, String.valueOf(iBinder));
                return;
            }
            return;
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 2492013566061525267L, 1, Long.valueOf(pendingTransitionFindPending.mTaskView.hashCode()), String.valueOf(iBinder));
        }
        this.mPending.remove(pendingTransitionFindPending);
        startNextTransition();
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final void onTransitionConsumed(IBinder iBinder, boolean z, SurfaceControl.Transaction transaction) {
        PendingTransition pendingTransitionFindPending;
        if (z && (pendingTransitionFindPending = findPending(iBinder)) != null) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 5554792260983272099L, 193, Long.valueOf(pendingTransitionFindPending.mTaskView.hashCode()), String.valueOf(Transitions.transitTypeToString(pendingTransitionFindPending.mType)), String.valueOf(iBinder), Boolean.valueOf(z));
            }
            this.mPending.remove(pendingTransitionFindPending);
            startNextTransition();
        }
    }

    public final void prepareActivityOptions(ActivityOptions activityOptions, Rect rect, TaskViewTaskController taskViewTaskController) {
        Binder binder = new Binder();
        Executor executor = this.mShellExecutor;
        TaskViewTransitions$$ExternalSyntheticLambda1 taskViewTransitions$$ExternalSyntheticLambda1 = new TaskViewTransitions$$ExternalSyntheticLambda1(2);
        taskViewTransitions$$ExternalSyntheticLambda1.f$0 = this;
        taskViewTransitions$$ExternalSyntheticLambda1.f$1 = binder;
        taskViewTransitions$$ExternalSyntheticLambda1.f$2 = taskViewTaskController;
        VarHandle.storeStoreFence();
        executor.execute(taskViewTransitions$$ExternalSyntheticLambda1);
        activityOptions.setLaunchBounds(rect);
        activityOptions.setLaunchCookie(binder);
        activityOptions.setLaunchWindowingMode(6);
        activityOptions.setRemoveWithTaskOrganizer(true);
    }

    public boolean prepareOpenAnimation(TaskViewTaskController taskViewTaskController, boolean z, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, WindowContainerTransaction windowContainerTransaction) {
        WindowContainerTransaction windowContainerTransaction2;
        Rect rectPrepareOpen = taskViewTaskController.prepareOpen(runningTaskInfo, surfaceControl);
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 5565864826739896736L, 13, Long.valueOf(taskViewTaskController.hashCode()), Boolean.valueOf(z), String.valueOf(rectPrepareOpen));
        }
        boolean z2 = rectPrepareOpen != null;
        if (z2) {
            windowContainerTransaction2 = windowContainerTransaction;
            updateBounds(taskViewTaskController, rectPrepareOpen, transaction, transaction2, runningTaskInfo, surfaceControl, windowContainerTransaction2);
        } else {
            windowContainerTransaction2 = windowContainerTransaction;
            windowContainerTransaction2.setHidden(runningTaskInfo.token, true);
            updateVisibilityState(taskViewTaskController, false);
        }
        if (z) {
            windowContainerTransaction2.setInterceptBackPressedOnTaskRoot(runningTaskInfo.token, true);
        }
        ActivityManager.TaskDescription taskDescription = runningTaskInfo.taskDescription;
        if (taskDescription != null) {
            int backgroundColor = taskDescription.getBackgroundColor();
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -6183880593455040329L, 1, Long.valueOf(taskViewTaskController.hashCode()), String.valueOf(Integer.toHexString(backgroundColor)));
            }
            TaskView taskView = taskViewTaskController.mTaskViewBase;
            if (taskView.mHandler.getLooper().isCurrentThread()) {
                TaskView$$ExternalSyntheticLambda0 taskView$$ExternalSyntheticLambda0 = new TaskView$$ExternalSyntheticLambda0();
                taskView$$ExternalSyntheticLambda0.f$0 = taskView;
                taskView$$ExternalSyntheticLambda0.f$1 = transaction;
                taskView$$ExternalSyntheticLambda0.f$2 = backgroundColor;
                VarHandle.storeStoreFence();
                taskView.runOnViewThread(taskView$$ExternalSyntheticLambda0);
            } else {
                TaskView$$ExternalSyntheticLambda1 taskView$$ExternalSyntheticLambda1 = new TaskView$$ExternalSyntheticLambda1(0);
                taskView$$ExternalSyntheticLambda1.f$0 = taskView;
                taskView$$ExternalSyntheticLambda1.f$1 = backgroundColor;
                VarHandle.storeStoreFence();
                taskView.runOnViewThread(taskView$$ExternalSyntheticLambda1);
            }
        }
        windowContainerTransaction2.setTaskTrimmableFromRecents(runningTaskInfo.token, false);
        taskViewTaskController.mTaskViewBase.getClass();
        if (taskViewTaskController.mListener != null) {
            ActivityManager.RunningTaskInfo runningTaskInfo2 = taskViewTaskController.mTaskInfo;
            int i = runningTaskInfo2.taskId;
            ComponentName componentName = runningTaskInfo2.baseActivity;
            Executor executor = taskViewTaskController.mListenerExecutor;
            TaskViewTaskController$$ExternalSyntheticLambda6 taskViewTaskController$$ExternalSyntheticLambda6 = new TaskViewTaskController$$ExternalSyntheticLambda6();
            taskViewTaskController$$ExternalSyntheticLambda6.f$0 = taskViewTaskController;
            taskViewTaskController$$ExternalSyntheticLambda6.f$1 = z;
            taskViewTaskController$$ExternalSyntheticLambda6.f$2 = i;
            taskViewTaskController$$ExternalSyntheticLambda6.f$3 = componentName;
            VarHandle.storeStoreFence();
            executor.execute(taskViewTaskController$$ExternalSyntheticLambda6);
        }
        return z2;
    }

    @Override // com.android.wm.shell.taskview.TaskViewController
    public final void registerTaskView(TaskViewTaskController taskViewTaskController) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 7362694409935663789L, 1, Long.valueOf(taskViewTaskController.hashCode()));
        }
        synchronized (this.mRegistered) {
            try {
                boolean[] zArr = this.mRegistered;
                if (!zArr[0]) {
                    zArr[0] = true;
                    this.mTransitions.addHandler(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        TaskViewRepository taskViewRepository = this.mTaskViewRepo;
        taskViewRepository.getClass();
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -2851108055160965488L, 1, Long.valueOf(taskViewTaskController.hashCode()));
        }
        if (taskViewRepository.findAndPrune(taskViewTaskController) >= 0) {
            return;
        }
        ArrayList arrayList = taskViewRepository.mTaskViews;
        TaskViewRepository.TaskViewState taskViewState = new TaskViewRepository.TaskViewState();
        taskViewState.mBounds = new Rect();
        taskViewState.mTaskView = new WeakReference(taskViewTaskController);
        VarHandle.storeStoreFence();
        arrayList.add(taskViewState);
    }

    public final void removePendingTransitions(TaskViewTaskController taskViewTaskController) {
        for (int size = this.mPending.size() - 1; size >= 0; size--) {
            if (((PendingTransition) this.mPending.get(size)).mTaskView == taskViewTaskController && ((PendingTransition) this.mPending.get(size)).mExternalTransition == null) {
                this.mPending.remove(size);
            }
        }
    }

    @Override // com.android.wm.shell.taskview.TaskViewController
    public final void removeTaskView(TaskViewTaskController taskViewTaskController, WindowContainerToken windowContainerToken) {
        if (windowContainerToken == null) {
            windowContainerToken = taskViewTaskController.mTaskToken;
        }
        if (windowContainerToken == null) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 885750383800760194L, 1, Long.valueOf(taskViewTaskController.hashCode()));
            }
            unregisterTaskView(taskViewTaskController);
            return;
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -723464216204134715L, 1, Long.valueOf(taskViewTaskController.hashCode()));
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.removeTask(windowContainerToken);
        updateVisibilityState(taskViewTaskController, false);
        Executor executor = this.mShellExecutor;
        TaskViewTransitions$$ExternalSyntheticLambda1 taskViewTransitions$$ExternalSyntheticLambda1 = new TaskViewTransitions$$ExternalSyntheticLambda1(0);
        taskViewTransitions$$ExternalSyntheticLambda1.f$0 = this;
        taskViewTransitions$$ExternalSyntheticLambda1.f$1 = windowContainerTransaction;
        taskViewTransitions$$ExternalSyntheticLambda1.f$2 = taskViewTaskController;
        VarHandle.storeStoreFence();
        executor.execute(taskViewTransitions$$ExternalSyntheticLambda1);
    }

    @Override // com.android.wm.shell.taskview.TaskViewController
    public final void setTaskBounds(TaskViewTaskController taskViewTaskController, Rect rect) {
        int i = 1;
        if (taskViewTaskController.mTaskToken == null) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -4496920626936857934L, 0, null);
                return;
            }
            return;
        }
        Executor executor = this.mShellExecutor;
        TaskViewTransitions$$ExternalSyntheticLambda1 taskViewTransitions$$ExternalSyntheticLambda1 = new TaskViewTransitions$$ExternalSyntheticLambda1(i);
        taskViewTransitions$$ExternalSyntheticLambda1.f$0 = this;
        taskViewTransitions$$ExternalSyntheticLambda1.f$2 = taskViewTaskController;
        taskViewTransitions$$ExternalSyntheticLambda1.f$1 = rect;
        VarHandle.storeStoreFence();
        executor.execute(taskViewTransitions$$ExternalSyntheticLambda1);
    }

    @Override // com.android.wm.shell.taskview.TaskViewController
    public final void setTaskViewVisible(TaskViewTaskController taskViewTaskController, boolean z) {
        TaskViewRepository.TaskViewState taskViewStateByTaskView = this.mTaskViewRepo.byTaskView(taskViewTaskController);
        if (taskViewStateByTaskView == null || taskViewStateByTaskView.mVisible == z || taskViewTaskController.mTaskInfo == null) {
            return;
        }
        taskViewStateByTaskView.mVisible = z;
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.setBounds(taskViewTaskController.mTaskInfo.token, taskViewStateByTaskView.mBounds);
        windowContainerTransaction.setHidden(taskViewTaskController.mTaskInfo.token, !z);
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 2358481667190698728L, 13, Long.valueOf(taskViewTaskController.hashCode()), Boolean.valueOf(z));
        }
        this.mPending.add(new PendingTransition(z ? 3 : 4, windowContainerTransaction, taskViewTaskController, null));
        startNextTransition();
    }

    @Override // com.android.wm.shell.taskview.TaskViewController
    public final void startActivity(TaskViewTaskController taskViewTaskController, PendingIntent pendingIntent, Intent intent, ActivityOptions activityOptions, Rect rect) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 1030203546025541488L, 1, Long.valueOf(taskViewTaskController.hashCode()), String.valueOf(pendingIntent.getIntent()));
        }
        prepareActivityOptions(activityOptions, rect, taskViewTaskController);
        Executor executor = this.mShellExecutor;
        TaskViewTransitions$$ExternalSyntheticLambda3 taskViewTransitions$$ExternalSyntheticLambda3 = new TaskViewTransitions$$ExternalSyntheticLambda3(0);
        taskViewTransitions$$ExternalSyntheticLambda3.f$0 = this;
        taskViewTransitions$$ExternalSyntheticLambda3.f$1 = pendingIntent;
        taskViewTransitions$$ExternalSyntheticLambda3.f$2 = intent;
        taskViewTransitions$$ExternalSyntheticLambda3.f$3 = activityOptions;
        taskViewTransitions$$ExternalSyntheticLambda3.f$4 = taskViewTaskController;
        VarHandle.storeStoreFence();
        executor.execute(taskViewTransitions$$ExternalSyntheticLambda3);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        boolean zIsEmpty;
        boolean z;
        int i;
        int i2;
        PendingTransition pendingTransition;
        WindowContainerTransaction windowContainerTransaction;
        TaskViewTaskController taskViewTaskControllerFindTaskView;
        int i3;
        boolean z2;
        PendingTransition pendingTransition2;
        SurfaceControl.Transaction transaction3 = transaction;
        SurfaceControl.Transaction transaction4 = transaction2;
        if (TransitionDispatchState$DummyTransitionDispatchState.sDummyInstance == null) {
            TransitionDispatchState$DummyTransitionDispatchState transitionDispatchState$DummyTransitionDispatchState = new TransitionDispatchState$DummyTransitionDispatchState();
            new ArrayMap();
            VarHandle.storeStoreFence();
            TransitionDispatchState$DummyTransitionDispatchState.sDummyInstance = transitionDispatchState$DummyTransitionDispatchState;
        }
        boolean z3 = false;
        int i4 = 4;
        if (transitionInfo == null || transitionInfo.getChanges().isEmpty()) {
            PendingTransition pendingTransitionFindPending = findPending(iBinder);
            if (pendingTransitionFindPending == null) {
                return false;
            }
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[4]) {
                ProtoLogImpl_1322769534.e(ShellProtoLogGroup.WM_SHELL_BUBBLES, -4064043408608510229L, 1, Long.valueOf(pendingTransitionFindPending.mTaskView.hashCode()), String.valueOf(Transitions.transitTypeToString(pendingTransitionFindPending.mType)), String.valueOf(iBinder));
            }
            this.mPending.remove(pendingTransitionFindPending);
            startNextTransition();
            return false;
        }
        PendingTransition pendingTransitionFindPending2 = findPending(iBinder);
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -322257272505223407L, 1, Long.valueOf(pendingTransitionFindPending2 != null ? pendingTransitionFindPending2.mTaskView.hashCode() : -1L), String.valueOf(pendingTransitionFindPending2 != null ? Transitions.transitTypeToString(pendingTransitionFindPending2.mType) : "unknown"), String.valueOf(iBinder));
        }
        if (pendingTransitionFindPending2 != null) {
            this.mPending.remove(pendingTransitionFindPending2);
        }
        TaskViewRepository taskViewRepository = this.mTaskViewRepo;
        if (taskViewRepository.mTaskViews.isEmpty()) {
            zIsEmpty = true;
        } else {
            for (int size = taskViewRepository.mTaskViews.size() - 1; size >= 0; size--) {
                if (((TaskViewRepository.TaskViewState) taskViewRepository.mTaskViews.get(size)).mTaskView.get() == null) {
                    taskViewRepository.mTaskViews.remove(size);
                }
            }
            zIsEmpty = taskViewRepository.mTaskViews.isEmpty();
        }
        if (zIsEmpty) {
            if (pendingTransitionFindPending2 == null) {
                return false;
            }
            Slog.e("TaskViewTransitions", "Pending taskview transition but no task-views");
            return false;
        }
        boolean z4 = (pendingTransitionFindPending2 == null || pendingTransitionFindPending2.mLaunchCookie == null) ? false : true;
        int i5 = 0;
        int i6 = 0;
        WindowContainerTransaction windowContainerTransaction2 = null;
        ArrayList arrayList = null;
        while (i6 < transitionInfo.getChanges().size()) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(i6);
            ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
            if (taskInfo == null) {
                windowContainerTransaction = windowContainerTransaction2;
                z = z3;
            } else {
                z = z3;
                if (TransitionUtil.isClosingType(change.getMode())) {
                    boolean z5 = change.getMode() == i4 ? true : z;
                    TaskViewTaskController taskViewTaskControllerFindTaskView2 = findTaskView(taskInfo);
                    if (taskViewTaskControllerFindTaskView2 == null && !z5) {
                        i5++;
                        i = i4;
                        pendingTransition = pendingTransitionFindPending2;
                    } else if (taskViewTaskControllerFindTaskView2 == null) {
                        if (pendingTransitionFindPending2 != null) {
                            Slog.w("TaskViewTransitions", "Found a non-TaskView task in a TaskView Transition. This shouldn't happen, so there may be a visual artifact: " + taskInfo.taskId);
                        }
                        windowContainerTransaction = windowContainerTransaction2;
                    } else {
                        if (z5) {
                            if (pendingTransitionFindPending2 != null && pendingTransitionFindPending2.mType == i4) {
                                transaction3.hide(change.getLeash());
                            }
                            if (taskViewTaskControllerFindTaskView2.mTaskToken == null) {
                                i = i4;
                                pendingTransition2 = pendingTransitionFindPending2;
                            } else {
                                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                                    i = i4;
                                    pendingTransition2 = pendingTransitionFindPending2;
                                    ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -8470060462288325707L, 1, Long.valueOf(taskViewTaskControllerFindTaskView2.hashCode()));
                                } else {
                                    i = i4;
                                    pendingTransition2 = pendingTransitionFindPending2;
                                }
                                transaction4.reparent(taskViewTaskControllerFindTaskView2.mTaskLeash, null);
                                TaskView.Listener listener = taskViewTaskControllerFindTaskView2.mListener;
                                if (listener != null) {
                                    listener.onTaskVisibilityChanged(taskViewTaskControllerFindTaskView2.mTaskInfo.taskId, taskViewTaskControllerFindTaskView2.mSurfaceCreated);
                                }
                            }
                        } else {
                            i = i4;
                            pendingTransition2 = pendingTransitionFindPending2;
                            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 7013385707382322048L, 1, Long.valueOf(taskViewTaskControllerFindTaskView2.hashCode()));
                            }
                            ActivityManager.RunningTaskInfo runningTaskInfo = taskViewTaskControllerFindTaskView2.mTaskInfo;
                            if (runningTaskInfo != null) {
                                taskViewTaskControllerFindTaskView2.notifyTaskRemovalStarted(runningTaskInfo);
                                taskViewTaskControllerFindTaskView2.mTaskViewBase.getClass();
                            }
                            taskViewTaskControllerFindTaskView2.resetTaskInfo();
                        }
                        i5++;
                        pendingTransition = pendingTransition2;
                    }
                } else {
                    i = i4;
                    PendingTransition pendingTransition3 = pendingTransitionFindPending2;
                    if (TransitionUtil.isOpeningType(change.getMode())) {
                        if (change.getMode() == 1) {
                            pendingTransition = pendingTransition3;
                            if (pendingTransition3 == null || !taskInfo.containsLaunchCookie(pendingTransition.mLaunchCookie)) {
                                Slog.e("TaskViewTransitions", "Found a launching TaskView in the wrong transition. All TaskView launches should be initiated by shell and in their own transition: " + taskInfo.taskId);
                                windowContainerTransaction = windowContainerTransaction2;
                                i2 = i5;
                                i5 = i2;
                                windowContainerTransaction2 = windowContainerTransaction;
                            } else {
                                taskViewTaskControllerFindTaskView = pendingTransition.mTaskView;
                                i3 = i5;
                                z2 = true;
                                z4 = z;
                            }
                        } else {
                            pendingTransition = pendingTransition3;
                            taskViewTaskControllerFindTaskView = findTaskView(taskInfo);
                            if (taskViewTaskControllerFindTaskView == null && pendingTransition != null) {
                                Slog.w("TaskViewTransitions", "Found a non-TaskView task in a TaskView Transition. This shouldn't happen, so there may be a visual artifact: " + taskInfo.taskId);
                            }
                            if (taskViewTaskControllerFindTaskView != null) {
                                i3 = i5;
                                z2 = z;
                            }
                        }
                        if (windowContainerTransaction2 == null) {
                            windowContainerTransaction2 = new WindowContainerTransaction();
                        }
                        TaskViewTaskController taskViewTaskController = taskViewTaskControllerFindTaskView;
                        WindowContainerTransaction windowContainerTransaction3 = windowContainerTransaction2;
                        prepareOpenAnimation(taskViewTaskController, z2, transaction3, transaction4, taskInfo, change.getLeash(), windowContainerTransaction3);
                        i5 = i3 + 1;
                        transaction3 = transaction;
                        transaction4 = transaction2;
                        windowContainerTransaction2 = windowContainerTransaction3;
                    } else {
                        i2 = i5;
                        pendingTransition = pendingTransition3;
                        if (change.getMode() == 6) {
                            windowContainerTransaction = windowContainerTransaction2;
                            TaskViewTaskController taskViewTaskControllerFindTaskView3 = findTaskView(taskInfo);
                            if (taskViewTaskControllerFindTaskView3 == null) {
                                if (pendingTransition != null) {
                                    Slog.w("TaskViewTransitions", "Found a non-TaskView task in a TaskView Transition. This shouldn't happen, so there may be a visual artifact: " + taskInfo.taskId);
                                }
                                transaction3 = transaction;
                                transaction4 = transaction2;
                            } else {
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                ArrayList arrayList2 = arrayList;
                                arrayList2.add(change);
                                Rect rectPrepareOpen = taskViewTaskControllerFindTaskView3.prepareOpen(change.getTaskInfo(), change.getLeash());
                                if (rectPrepareOpen != null) {
                                    WindowContainerTransaction windowContainerTransaction4 = windowContainerTransaction == null ? new WindowContainerTransaction() : windowContainerTransaction;
                                    transaction3 = transaction;
                                    transaction4 = transaction2;
                                    updateBounds(taskViewTaskControllerFindTaskView3, rectPrepareOpen, transaction3, transaction4, change.getTaskInfo(), change.getLeash(), windowContainerTransaction4);
                                    windowContainerTransaction2 = windowContainerTransaction4;
                                } else {
                                    transaction3 = transaction;
                                    transaction4 = transaction2;
                                    transaction3.reparent(change.getLeash(), taskViewTaskControllerFindTaskView3.mSurfaceControl);
                                    transaction4.reparent(change.getLeash(), taskViewTaskControllerFindTaskView3.mSurfaceControl).setPosition(change.getLeash(), 0.0f, 0.0f);
                                    windowContainerTransaction2 = windowContainerTransaction;
                                }
                                i5 = i2 + 1;
                                arrayList = arrayList2;
                            }
                        } else {
                            transaction3 = transaction;
                            transaction4 = transaction2;
                            windowContainerTransaction = windowContainerTransaction2;
                        }
                        i5 = i2;
                        windowContainerTransaction2 = windowContainerTransaction;
                    }
                }
                i6++;
                pendingTransitionFindPending2 = pendingTransition;
                z3 = z;
                i4 = i;
            }
            i = i4;
            pendingTransition = pendingTransitionFindPending2;
            i2 = i5;
            i5 = i2;
            windowContainerTransaction2 = windowContainerTransaction;
            i6++;
            pendingTransitionFindPending2 = pendingTransition;
            z3 = z;
            i4 = i;
        }
        WindowContainerTransaction windowContainerTransaction5 = windowContainerTransaction2;
        boolean z6 = z3;
        PendingTransition pendingTransition4 = pendingTransitionFindPending2;
        int i7 = i5;
        if (z4) {
            Slog.w("TaskViewTransitions", "Expected a TaskView launch in this transition but didn't get one, cleaning up the task view");
            pendingTransition4.mTaskView.setTaskNotFound();
        } else if (windowContainerTransaction5 == null && pendingTransition4 == null && i7 != transitionInfo.getChanges().size()) {
            return z6;
        }
        transaction3.apply();
        transitionFinishCallback.onTransitionFinished(windowContainerTransaction5);
        startNextTransition();
        return true;
    }

    public final void startNextTransition() {
        if (this.mPending.isEmpty()) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 8737288367760356642L, 0, null);
                return;
            }
            return;
        }
        PendingTransition pendingTransition = (PendingTransition) this.mPending.get(0);
        IBinder iBinder = pendingTransition.mClaimed;
        int i = pendingTransition.mType;
        TaskViewTaskController taskViewTaskController = pendingTransition.mTaskView;
        if (iBinder != null) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -4097179629432194136L, 1, Long.valueOf(taskViewTaskController.hashCode()), String.valueOf(Transitions.transitTypeToString(i)), String.valueOf(pendingTransition.mClaimed));
                return;
            }
            return;
        }
        ExternalTransition externalTransition = pendingTransition.mExternalTransition;
        if (externalTransition != null) {
            IBinder iBinderStart = externalTransition.start();
            pendingTransition.mClaimed = iBinderStart;
            if (iBinderStart == null) {
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[3]) {
                    ProtoLogImpl_1322769534.w(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -2698331033528225147L, 1, Long.valueOf(taskViewTaskController.hashCode()));
                }
                this.mPending.remove(pendingTransition);
                startNextTransition();
                return;
            }
        } else {
            pendingTransition.mClaimed = this.mTransitions.startTransition(i, pendingTransition.mWct, this);
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -6702499332597860929L, 1, Long.valueOf(taskViewTaskController.hashCode()), String.valueOf(Transitions.transitTypeToString(i)), String.valueOf(pendingTransition.mClaimed));
        }
    }

    @Override // com.android.wm.shell.taskview.TaskViewController
    public final void startShortcutActivity(TaskViewTaskController taskViewTaskController, ShortcutInfo shortcutInfo, ActivityOptions activityOptions, Rect rect) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 5405228262971356678L, 1, Long.valueOf(taskViewTaskController.hashCode()), String.valueOf(shortcutInfo), String.valueOf(rect));
        }
        prepareActivityOptions(activityOptions, rect, taskViewTaskController);
        Context context = taskViewTaskController.mContext;
        Executor executor = this.mShellExecutor;
        TaskViewTransitions$$ExternalSyntheticLambda3 taskViewTransitions$$ExternalSyntheticLambda3 = new TaskViewTransitions$$ExternalSyntheticLambda3(1);
        taskViewTransitions$$ExternalSyntheticLambda3.f$0 = this;
        taskViewTransitions$$ExternalSyntheticLambda3.f$1 = context;
        taskViewTransitions$$ExternalSyntheticLambda3.f$2 = shortcutInfo;
        taskViewTransitions$$ExternalSyntheticLambda3.f$3 = activityOptions;
        taskViewTransitions$$ExternalSyntheticLambda3.f$4 = taskViewTaskController;
        VarHandle.storeStoreFence();
        executor.execute(taskViewTransitions$$ExternalSyntheticLambda3);
    }

    public void startTaskView(WindowContainerTransaction windowContainerTransaction, TaskViewTaskController taskViewTaskController, IBinder iBinder) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 4973031001052691054L, 1, Long.valueOf(taskViewTaskController.hashCode()));
        }
        updateVisibilityState(taskViewTaskController, true);
        this.mPending.add(new PendingTransition(1, windowContainerTransaction, taskViewTaskController, iBinder));
        startNextTransition();
    }

    @Override // com.android.wm.shell.taskview.TaskViewController
    public final void unregisterTaskView(TaskViewTaskController taskViewTaskController) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 3976368634482080634L, 1, Long.valueOf(taskViewTaskController.hashCode()));
        }
        this.mTaskViewRepo.remove(taskViewTaskController);
    }

    public final void updateBounds(TaskViewTaskController taskViewTaskController, Rect rect, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, WindowContainerTransaction windowContainerTransaction) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 7787091565244398414L, 1, Long.valueOf(taskViewTaskController.hashCode()), String.valueOf(rect));
        }
        SurfaceControl surfaceControl2 = taskViewTaskController.mSurfaceControl;
        transaction.reparent(surfaceControl, surfaceControl2).show(surfaceControl);
        if (transaction2 != null) {
            transaction2.reparent(surfaceControl, surfaceControl2).setPosition(surfaceControl, 0.0f, 0.0f).setWindowCrop(surfaceControl, rect.width(), rect.height());
        }
        updateBoundsState(taskViewTaskController, rect);
        updateVisibilityState(taskViewTaskController, true);
        windowContainerTransaction.setBounds(runningTaskInfo.token, rect);
        taskViewTaskController.applyCaptionInsetsIfNeeded();
    }

    public final boolean updateBoundsForUnfold(Rect rect, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) {
        PendingTransition pendingTransition;
        TaskViewTaskController taskViewTaskControllerFindTaskView = findTaskView(runningTaskInfo);
        if (taskViewTaskControllerFindTaskView == null) {
            return false;
        }
        int size = this.mPending.size() - 1;
        while (true) {
            if (size < 0) {
                pendingTransition = null;
                break;
            }
            if (((PendingTransition) this.mPending.get(size)).mTaskView == taskViewTaskControllerFindTaskView && ((PendingTransition) this.mPending.get(size)).mExternalTransition == null && ((PendingTransition) this.mPending.get(size)).mType == 6) {
                pendingTransition = (PendingTransition) this.mPending.get(size);
                break;
            }
            size--;
        }
        if (pendingTransition == null) {
            return false;
        }
        this.mPending.remove(pendingTransition);
        int iWidth = rect.width();
        int iHeight = rect.height();
        transaction.reparent(surfaceControl, taskViewTaskControllerFindTaskView.mSurfaceControl).setPosition(surfaceControl, 0.0f, 0.0f).setWindowCrop(surfaceControl, iWidth, iHeight).show(surfaceControl);
        transaction2.reparent(surfaceControl, taskViewTaskControllerFindTaskView.mSurfaceControl).setPosition(surfaceControl, 0.0f, 0.0f).setWindowCrop(surfaceControl, iWidth, iHeight);
        updateBoundsState(taskViewTaskControllerFindTaskView, rect);
        return true;
    }

    public final void updateBoundsState(TaskViewTaskController taskViewTaskController, Rect rect) {
        TaskViewRepository.TaskViewState taskViewStateByTaskView = this.mTaskViewRepo.byTaskView(taskViewTaskController);
        if (taskViewStateByTaskView == null) {
            return;
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 16756012023101255L, 1, Long.valueOf(taskViewTaskController.hashCode()), String.valueOf(rect));
        }
        taskViewStateByTaskView.mBounds.set(rect);
    }

    public final void updateVisibilityState(TaskViewTaskController taskViewTaskController, boolean z) {
        TaskViewRepository.TaskViewState taskViewStateByTaskView = this.mTaskViewRepo.byTaskView(taskViewTaskController);
        if (taskViewStateByTaskView == null) {
            return;
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -2957363029648395361L, 13, Long.valueOf(taskViewTaskController.hashCode()), Boolean.valueOf(z));
        }
        taskViewStateByTaskView.mVisible = z;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, IBinder iBinder2, Transitions.TransitionFinishCallback transitionFinishCallback) {
    }
}
