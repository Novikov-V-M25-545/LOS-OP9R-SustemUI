package com.android.wm.shell;

import android.app.ActivityManager;
import android.app.TaskInfo;
import android.content.LocusId;
import android.content.pm.ActivityInfo;
import android.os.Binder;
import android.os.Debug;
import android.os.IBinder;
import android.util.ArrayMap;
import android.util.SparseArray;
import android.view.SurfaceControl;
import android.window.ITaskOrganizerController;
import android.window.StartingWindowInfo;
import android.window.StartingWindowRemovalInfo;
import android.window.TaskAppearedInfo;
import android.window.TaskOrganizer;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import android.window.WindowContainerTransactionCallback;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.internal.util.FrameworkStatsLog;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.compatui.CompatUIController;
import com.android.wm.shell.compatui.api.CompatUIHandler;
import com.android.wm.shell.compatui.api.CompatUIInfo;
import com.android.wm.shell.compatui.impl.CompatUIEvents;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.startingsurface.StartingWindowController;
import com.android.wm.shell.startingsurface.StartingWindowController$$ExternalSyntheticLambda0;
import com.android.wm.shell.startingsurface.StartingWindowController$$ExternalSyntheticLambda3;
import com.android.wm.shell.startingsurface.StartingWindowController$$ExternalSyntheticLambda4;
import com.android.wm.shell.startingsurface.StartingWindowController$$ExternalSyntheticLambda7;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.unfold.UnfoldAnimationController;
import com.android.wm.shell.unfold.animation.UnfoldTaskAnimator;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class ShellTaskOrganizer extends TaskOrganizer {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final CompatUIHandler mCompatUI;
    public final CopyOnWriteArrayList mFocusListeners;
    public final SurfaceControl mHomeTaskOverlayContainer;
    public ActivityManager.RunningTaskInfo mLastFocusedTaskInfo;
    public final ArrayMap mLaunchCookieToListener;
    public final Object mLock;
    public final CopyOnWriteArrayList mLocusIdListeners;
    public final SparseArray mOverviewOverlayLeashes;
    public final ArrayMap mPendingTaskToListener;
    public final Optional mRecentTasks;
    public final RootTaskDisplayAreaOrganizer mRootTaskDisplayAreaOrganizer;
    public final ShellCommandHandler mShellCommandHandler;
    public StartingWindowController mStartingWindow;
    public final CopyOnWriteArrayList mTaskAppearedListeners;
    public final CopyOnWriteArrayList mTaskInfoChangedListeners;
    public final SparseArray mTaskListeners;
    public final CopyOnWriteArrayList mTaskVanishedListeners;
    public final SparseArray mTasks;
    public final UnfoldAnimationController mUnfoldAnimationController;
    public final SparseArray mVisibleTasksWithLocusId;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface FocusListener {
        void onFocusTaskChanged(ActivityManager.RunningTaskInfo runningTaskInfo);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface LocusIdListener {
        void onVisibilityChanged(int i, LocusId locusId, boolean z);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public @interface TaskListenerType {
    }

    public ShellTaskOrganizer(ShellInit shellInit, ShellCommandHandler shellCommandHandler, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, ITaskOrganizerController iTaskOrganizerController, CompatUIHandler compatUIHandler, Optional optional, Optional optional2, ShellExecutor shellExecutor) {
        super(iTaskOrganizerController, shellExecutor);
        this.mTaskListeners = new SparseArray();
        this.mTasks = new SparseArray();
        this.mLaunchCookieToListener = new ArrayMap();
        this.mPendingTaskToListener = new ArrayMap();
        this.mVisibleTasksWithLocusId = new SparseArray();
        this.mLocusIdListeners = new CopyOnWriteArrayList();
        this.mFocusListeners = new CopyOnWriteArrayList();
        this.mTaskVanishedListeners = new CopyOnWriteArrayList();
        this.mTaskAppearedListeners = new CopyOnWriteArrayList();
        this.mTaskInfoChangedListeners = new CopyOnWriteArrayList();
        this.mLock = new Object();
        this.mHomeTaskOverlayContainer = new SurfaceControl.Builder().setName("home_task_overlay_container").setContainerLayer().setHidden(false).setCallsite("ShellTaskOrganizer.mHomeTaskOverlayContainer").build();
        this.mOverviewOverlayLeashes = new SparseArray();
        this.mShellCommandHandler = shellCommandHandler;
        this.mRootTaskDisplayAreaOrganizer = rootTaskDisplayAreaOrganizer;
        this.mCompatUI = compatUIHandler;
        this.mRecentTasks = optional2;
        this.mUnfoldAnimationController = (UnfoldAnimationController) optional.orElse(null);
        if (shellInit != null) {
            ShellTaskOrganizer$$ExternalSyntheticLambda2 shellTaskOrganizer$$ExternalSyntheticLambda2 = new ShellTaskOrganizer$$ExternalSyntheticLambda2();
            shellTaskOrganizer$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            shellInit.addInitCallback(shellTaskOrganizer$$ExternalSyntheticLambda2, this);
        }
    }

    public static boolean isHomeTaskOnDefaultDisplay(ActivityManager.RunningTaskInfo runningTaskInfo) {
        return runningTaskInfo.getActivityType() == 2 && runningTaskInfo.displayId == 0;
    }

    public static int taskInfoToTaskListenerType(ActivityManager.RunningTaskInfo runningTaskInfo) {
        int windowingMode = runningTaskInfo.getWindowingMode();
        if (windowingMode == 1) {
            return -2;
        }
        if (windowingMode == 2) {
            return -4;
        }
        if (windowingMode != 5) {
            return windowingMode != 6 ? -1 : -3;
        }
        return -5;
    }

    public static boolean updateTaskListenerIfNeeded(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, TaskListener taskListener, TaskListener taskListener2) {
        if (taskListener == taskListener2) {
            return false;
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, -7000712128350831278L, 0, String.valueOf(taskListener), String.valueOf(taskListener2));
        }
        if (taskListener != null) {
            taskListener.onTaskVanished(runningTaskInfo);
        }
        if (taskListener2 == null) {
            return true;
        }
        taskListener2.onTaskAppeared(runningTaskInfo, surfaceControl);
        return true;
    }

    public final void addFocusListener(FocusListener focusListener) {
        synchronized (this.mLock) {
            try {
                this.mFocusListeners.add(focusListener);
                ActivityManager.RunningTaskInfo runningTaskInfo = this.mLastFocusedTaskInfo;
                if (runningTaskInfo != null) {
                    focusListener.onFocusTaskChanged(runningTaskInfo);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void addListenerForType(TaskListener taskListener, int... iArr) {
        synchronized (this.mLock) {
            try {
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
                    ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, -3661524279245587623L, 0, String.valueOf(Arrays.toString(iArr)), String.valueOf(taskListener));
                }
                for (int i : iArr) {
                    if (this.mTaskListeners.get(i) != null) {
                        throw new IllegalArgumentException("Listener for listenerType=" + i + " already exists");
                    }
                    this.mTaskListeners.put(i, taskListener);
                }
                for (int size = this.mTasks.size() - 1; size >= 0; size--) {
                    TaskAppearedInfo taskAppearedInfo = (TaskAppearedInfo) this.mTasks.valueAt(size);
                    if (getTaskListener(taskAppearedInfo.getTaskInfo(), false) == taskListener) {
                        taskListener.onTaskAppeared(taskAppearedInfo.getTaskInfo(), taskAppearedInfo.getLeash());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void addStartingWindow(StartingWindowInfo startingWindowInfo) {
        StartingWindowController startingWindowController = this.mStartingWindow;
        if (startingWindowController != null) {
            ShellExecutor shellExecutor = startingWindowController.mShellMainExecutor;
            StartingWindowController$$ExternalSyntheticLambda4 startingWindowController$$ExternalSyntheticLambda4 = new StartingWindowController$$ExternalSyntheticLambda4(0);
            startingWindowController$$ExternalSyntheticLambda4.f$0 = startingWindowController;
            startingWindowController$$ExternalSyntheticLambda4.f$1 = startingWindowInfo;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(startingWindowController$$ExternalSyntheticLambda4);
            ShellExecutor shellExecutor2 = startingWindowController.mSplashScreenExecutor;
            StartingWindowController$$ExternalSyntheticLambda4 startingWindowController$$ExternalSyntheticLambda42 = new StartingWindowController$$ExternalSyntheticLambda4(1);
            startingWindowController$$ExternalSyntheticLambda42.f$0 = startingWindowController;
            startingWindowController$$ExternalSyntheticLambda42.f$1 = startingWindowInfo;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor2).execute(startingWindowController$$ExternalSyntheticLambda42);
        }
    }

    public final void addTaskVanishedListener(TaskVanishedListener taskVanishedListener) {
        synchronized (this.mLock) {
            this.mTaskVanishedListeners.add(taskVanishedListener);
        }
    }

    public final int applySyncTransaction(WindowContainerTransaction windowContainerTransaction, WindowContainerTransactionCallback windowContainerTransactionCallback) {
        if (!windowContainerTransaction.isEmpty() && ProtoLogImpl_1322769534.Cache.WM_SHELL_TASK_ORG_NOISY_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG_NOISY, 4306359064628376430L, 0, String.valueOf(windowContainerTransaction), String.valueOf(Debug.getCallers(4)));
        }
        return super.applySyncTransaction(windowContainerTransaction, windowContainerTransactionCallback);
    }

    public final void applyTransaction(WindowContainerTransaction windowContainerTransaction) {
        if (!windowContainerTransaction.isEmpty() && ProtoLogImpl_1322769534.Cache.WM_SHELL_TASK_ORG_NOISY_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG_NOISY, 4566121869627963792L, 0, String.valueOf(windowContainerTransaction), String.valueOf(Debug.getCallers(4)));
        }
        super.applyTransaction(windowContainerTransaction);
    }

    public final void copySplashScreenView(int i) {
        StartingWindowController startingWindowController = this.mStartingWindow;
        if (startingWindowController != null) {
            ShellExecutor shellExecutor = startingWindowController.mSplashScreenExecutor;
            StartingWindowController$$ExternalSyntheticLambda0 startingWindowController$$ExternalSyntheticLambda0 = new StartingWindowController$$ExternalSyntheticLambda0(0);
            startingWindowController$$ExternalSyntheticLambda0.f$0 = startingWindowController;
            startingWindowController$$ExternalSyntheticLambda0.f$1 = i;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(startingWindowController$$ExternalSyntheticLambda0);
        }
    }

    public final void createRootTask(TaskOrganizer.CreateRootTaskRequest createRootTaskRequest, TaskListener taskListener) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, -8442159261225566629L, 5, Long.valueOf(createRootTaskRequest.displayId), Long.valueOf(createRootTaskRequest.windowingMode), String.valueOf(taskListener.toString()));
        }
        Binder binder = new Binder();
        createRootTaskRequest.setLaunchCookie(binder);
        setPendingLaunchCookieListener(binder, taskListener);
        super.createRootTask(createRootTaskRequest);
    }

    public final SurfaceControl getHomeTaskSurface(int i) {
        for (int i2 = 0; i2 < this.mTasks.size(); i2++) {
            TaskAppearedInfo taskAppearedInfo = (TaskAppearedInfo) this.mTasks.valueAt(i2);
            if (taskAppearedInfo.getTaskInfo().getActivityType() == 2 && taskAppearedInfo.getTaskInfo().displayId == i) {
                return taskAppearedInfo.getLeash();
            }
        }
        return null;
    }

    public final SurfaceControl getOrCreateOverviewOverlayContainer(int i) {
        if (i == 0) {
            return null;
        }
        if (!this.mOverviewOverlayLeashes.contains(i)) {
            SurfaceControl.Builder callsite = new SurfaceControl.Builder().setName("overview_overlay_container").setContainerLayer().setHidden(false).setCallsite("ShellTaskOrganizer.mOverviewOverlayLeashes");
            this.mRootTaskDisplayAreaOrganizer.attachToDisplayArea(i, callsite);
            this.mOverviewOverlayLeashes.put(i, callsite.build());
        }
        return (SurfaceControl) this.mOverviewOverlayLeashes.get(i);
    }

    public final ActivityManager.RunningTaskInfo getRunningTaskInfo(int i) {
        ActivityManager.RunningTaskInfo taskInfo;
        synchronized (this.mLock) {
            try {
                TaskAppearedInfo taskAppearedInfo = (TaskAppearedInfo) this.mTasks.get(i);
                taskInfo = taskAppearedInfo != null ? taskAppearedInfo.getTaskInfo() : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return taskInfo;
    }

    public final ArrayList getRunningTasks(int i) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.mTasks.size(); i2++) {
            ActivityManager.RunningTaskInfo taskInfo = ((TaskAppearedInfo) this.mTasks.valueAt(i2)).getTaskInfo();
            if (taskInfo.displayId == i) {
                arrayList.add(taskInfo);
            }
        }
        return arrayList;
    }

    public final TaskListener getTaskListener(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z) {
        TaskListener taskListener;
        TaskListener taskListener2;
        int i = runningTaskInfo.taskId;
        ArrayList arrayList = runningTaskInfo.launchCookies;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            IBinder iBinder = (IBinder) arrayList.get(size);
            TaskListener taskListener3 = (TaskListener) this.mLaunchCookieToListener.get(iBinder);
            if (taskListener3 != null) {
                if (z) {
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
                        ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, 3208743327852999704L, 1, Long.valueOf(i));
                    }
                    this.mLaunchCookieToListener.remove(iBinder);
                    if (this.mPendingTaskToListener.containsKey(Integer.valueOf(i)) && this.mPendingTaskToListener.get(Integer.valueOf(i)) != taskListener3) {
                        RecordingInputConnection$$ExternalSyntheticOutline0.m(i, "Conflicting pending task listeners reported for taskId=", "ShellTaskOrganizer");
                    }
                    this.mPendingTaskToListener.remove(Integer.valueOf(i));
                    this.mTaskListeners.put(i, taskListener3);
                }
                return taskListener3;
            }
        }
        if (!this.mPendingTaskToListener.containsKey(Integer.valueOf(i)) || (taskListener2 = (TaskListener) this.mPendingTaskToListener.get(Integer.valueOf(i))) == null) {
            TaskListener taskListener4 = (TaskListener) this.mTaskListeners.get(i);
            return taskListener4 != null ? taskListener4 : (!runningTaskInfo.hasParentTask() || (taskListener = (TaskListener) this.mTaskListeners.get(runningTaskInfo.parentTaskId)) == null) ? (TaskListener) this.mTaskListeners.get(taskInfoToTaskListenerType(runningTaskInfo)) : taskListener;
        }
        if (z) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, 200967326816482836L, 1, Long.valueOf(i));
            }
            this.mPendingTaskToListener.remove(Integer.valueOf(i));
            this.mTaskListeners.put(i, taskListener2);
        }
        return taskListener2;
    }

    public boolean hasTaskListener(int i) {
        return this.mTaskListeners.contains(i);
    }

    public final void notifyCompatUI(ActivityManager.RunningTaskInfo runningTaskInfo, TaskListener taskListener) {
        if (this.mCompatUI == null) {
            return;
        }
        if (taskListener != null && taskListener.supportCompatUI() && runningTaskInfo.appCompatTaskInfo.hasCompatUI() && runningTaskInfo.isVisible) {
            ((CompatUIController) this.mCompatUI).onCompatInfoChanged(new CompatUIInfo(runningTaskInfo, taskListener));
        } else {
            ((CompatUIController) this.mCompatUI).onCompatInfoChanged(new CompatUIInfo(runningTaskInfo, null));
        }
    }

    public final void notifyLocusIdChange(int i, LocusId locusId, boolean z) {
        Iterator it = this.mLocusIdListeners.iterator();
        while (it.hasNext()) {
            ((LocusIdListener) it.next()).onVisibilityChanged(i, locusId, z);
        }
    }

    public final void notifyLocusVisibilityIfNeeded(TaskInfo taskInfo) {
        int i = taskInfo.taskId;
        LocusId locusId = (LocusId) this.mVisibleTasksWithLocusId.get(i);
        boolean zEquals = Objects.equals(locusId, taskInfo.mTopActivityLocusId);
        if (locusId == null) {
            LocusId locusId2 = taskInfo.mTopActivityLocusId;
            if (locusId2 == null || !taskInfo.isVisible) {
                return;
            }
            this.mVisibleTasksWithLocusId.put(i, locusId2);
            notifyLocusIdChange(i, taskInfo.mTopActivityLocusId, true);
            return;
        }
        if (zEquals && !taskInfo.isVisible) {
            this.mVisibleTasksWithLocusId.remove(i);
            notifyLocusIdChange(i, taskInfo.mTopActivityLocusId, false);
        } else {
            if (zEquals) {
                return;
            }
            if (!taskInfo.isVisible) {
                this.mVisibleTasksWithLocusId.remove(taskInfo.taskId);
                notifyLocusIdChange(i, locusId, false);
            } else {
                this.mVisibleTasksWithLocusId.put(i, taskInfo.mTopActivityLocusId);
                notifyLocusIdChange(i, locusId, false);
                notifyLocusIdChange(i, taskInfo.mTopActivityLocusId, true);
            }
        }
    }

    public final void onAppSplashScreenViewRemoved(int i) {
        StartingWindowController startingWindowController = this.mStartingWindow;
        if (startingWindowController != null) {
            ShellExecutor shellExecutor = startingWindowController.mSplashScreenExecutor;
            StartingWindowController$$ExternalSyntheticLambda0 startingWindowController$$ExternalSyntheticLambda0 = new StartingWindowController$$ExternalSyntheticLambda0(2);
            startingWindowController$$ExternalSyntheticLambda0.f$0 = startingWindowController;
            startingWindowController$$ExternalSyntheticLambda0.f$1 = i;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(startingWindowController$$ExternalSyntheticLambda0);
        }
    }

    public final void onBackPressedOnTaskRoot(ActivityManager.RunningTaskInfo runningTaskInfo) {
        synchronized (this.mLock) {
            try {
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
                    ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, 6500052048103815784L, 1, Long.valueOf(runningTaskInfo.taskId));
                }
                TaskListener taskListener = getTaskListener(runningTaskInfo, false);
                if (taskListener != null) {
                    taskListener.onBackPressedOnTaskRoot(runningTaskInfo);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void onImeDrawnOnTask(int i) {
        StartingWindowController startingWindowController = this.mStartingWindow;
        if (startingWindowController != null) {
            ShellExecutor shellExecutor = startingWindowController.mSplashScreenExecutor;
            StartingWindowController$$ExternalSyntheticLambda0 startingWindowController$$ExternalSyntheticLambda0 = new StartingWindowController$$ExternalSyntheticLambda0(1);
            startingWindowController$$ExternalSyntheticLambda0.f$0 = startingWindowController;
            startingWindowController$$ExternalSyntheticLambda0.f$1 = i;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(startingWindowController$$ExternalSyntheticLambda0);
        }
    }

    public void onSizeCompatRestartButtonAppeared(CompatUIEvents.SizeCompatRestartButtonAppeared sizeCompatRestartButtonAppeared) {
        TaskAppearedInfo taskAppearedInfo;
        ActivityInfo activityInfo;
        int i = sizeCompatRestartButtonAppeared.taskId;
        synchronized (this.mLock) {
            taskAppearedInfo = (TaskAppearedInfo) this.mTasks.get(i);
        }
        if (taskAppearedInfo == null || (activityInfo = taskAppearedInfo.getTaskInfo().topActivityInfo) == null) {
            return;
        }
        FrameworkStatsLog.write(387, activityInfo.applicationInfo.uid, 1);
    }

    public void onSizeCompatRestartButtonClicked(CompatUIEvents.SizeCompatRestartButtonClicked sizeCompatRestartButtonClicked) {
        TaskAppearedInfo taskAppearedInfo;
        int i = sizeCompatRestartButtonClicked.taskId;
        synchronized (this.mLock) {
            taskAppearedInfo = (TaskAppearedInfo) this.mTasks.get(i);
        }
        if (taskAppearedInfo == null) {
            return;
        }
        ActivityManager.RunningTaskInfo taskInfo = taskAppearedInfo.getTaskInfo();
        if (taskInfo.appCompatTaskInfo.isRestartMenuEnabledForDisplayMove()) {
            ActivityInfo activityInfo = taskInfo.topActivityInfo;
            if (activityInfo != null) {
                FrameworkStatsLog.write(1134, activityInfo.applicationInfo.uid, 2);
            }
        } else {
            ActivityInfo activityInfo2 = taskInfo.topActivityInfo;
            if (activityInfo2 != null) {
                FrameworkStatsLog.write(387, activityInfo2.applicationInfo.uid, 2);
            }
        }
        restartTaskTopActivityProcessIfVisible(taskInfo.token);
    }

    public final void onTaskAppeared(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) {
        if (surfaceControl != null) {
            surfaceControl.setUnreleasedWarningCallSite("ShellTaskOrganizer.onTaskAppeared");
        }
        synchronized (this.mLock) {
            onTaskAppeared(new TaskAppearedInfo(runningTaskInfo, surfaceControl));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f2 A[Catch: all -> 0x0021, LOOP:1: B:49:0x00ec->B:51:0x00f2, LOOP_END, TryCatch #0 {all -> 0x0021, blocks: (B:4:0x0003, B:6:0x000b, B:9:0x0024, B:11:0x0028, B:12:0x002b, B:15:0x005d, B:16:0x0060, B:18:0x0065, B:21:0x0072, B:33:0x00b3, B:34:0x00c2, B:36:0x00c6, B:38:0x00cb, B:41:0x00d0, B:43:0x00d4, B:45:0x00da, B:53:0x00fe, B:54:0x0104, B:56:0x010a, B:57:0x0114, B:48:0x00e6, B:49:0x00ec, B:51:0x00f2, B:52:0x00fc, B:24:0x0081, B:27:0x008d, B:29:0x0093, B:31:0x009d, B:20:0x006f), top: B:61:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x010a A[Catch: all -> 0x0021, LOOP:0: B:54:0x0104->B:56:0x010a, LOOP_END, TryCatch #0 {all -> 0x0021, blocks: (B:4:0x0003, B:6:0x000b, B:9:0x0024, B:11:0x0028, B:12:0x002b, B:15:0x005d, B:16:0x0060, B:18:0x0065, B:21:0x0072, B:33:0x00b3, B:34:0x00c2, B:36:0x00c6, B:38:0x00cb, B:41:0x00d0, B:43:0x00d4, B:45:0x00da, B:53:0x00fe, B:54:0x0104, B:56:0x010a, B:57:0x0114, B:48:0x00e6, B:49:0x00ec, B:51:0x00f2, B:52:0x00fc, B:24:0x0081, B:27:0x008d, B:29:0x0093, B:31:0x009d, B:20:0x006f), top: B:61:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onTaskInfoChanged(android.app.ActivityManager.RunningTaskInfo r11) {
        /*
            Method dump skipped, instruction units count: 280
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.ShellTaskOrganizer.onTaskInfoChanged(android.app.ActivityManager$RunningTaskInfo):void");
    }

    public final void onTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
        synchronized (this.mLock) {
            try {
                int i = 1;
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
                    ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, 8756077958776566595L, 1, Long.valueOf(runningTaskInfo.taskId));
                }
                UnfoldAnimationController unfoldAnimationController = this.mUnfoldAnimationController;
                if (unfoldAnimationController != null) {
                    unfoldAnimationController.mTaskSurfaces.remove(runningTaskInfo.taskId);
                    UnfoldTaskAnimator unfoldTaskAnimator = (UnfoldTaskAnimator) unfoldAnimationController.mAnimatorsByTaskId.get(runningTaskInfo.taskId);
                    if (unfoldTaskAnimator != null) {
                        TransactionPool transactionPool = unfoldAnimationController.mTransactionPool;
                        if (unfoldAnimationController.mIsInStageChange) {
                            SurfaceControl.Transaction transactionAcquire = transactionPool.acquire();
                            unfoldTaskAnimator.resetSurface(runningTaskInfo, transactionAcquire);
                            transactionAcquire.apply();
                            transactionPool.release(transactionAcquire);
                        }
                        unfoldTaskAnimator.onTaskVanished(runningTaskInfo);
                        unfoldAnimationController.mAnimatorsByTaskId.remove(runningTaskInfo.taskId);
                    }
                }
                int i2 = runningTaskInfo.taskId;
                TaskListener taskListener = getTaskListener(((TaskAppearedInfo) this.mTasks.get(i2)).getTaskInfo(), false);
                this.mTasks.remove(i2);
                if (taskListener != null) {
                    taskListener.onTaskVanished(runningTaskInfo);
                }
                notifyLocusVisibilityIfNeeded(runningTaskInfo);
                notifyCompatUI(runningTaskInfo, null);
                Optional optional = this.mRecentTasks;
                ShellTaskOrganizer$$ExternalSyntheticLambda1 shellTaskOrganizer$$ExternalSyntheticLambda1 = new ShellTaskOrganizer$$ExternalSyntheticLambda1(i);
                shellTaskOrganizer$$ExternalSyntheticLambda1.f$0 = runningTaskInfo;
                VarHandle.storeStoreFence();
                optional.ifPresent(shellTaskOrganizer$$ExternalSyntheticLambda1);
                int i3 = runningTaskInfo.displayId;
                if (i3 != 0 && runningTaskInfo.getActivityType() == 2 && this.mOverviewOverlayLeashes.contains(i3)) {
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
                        ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, -693807859080545037L, 1, Long.valueOf(i3));
                    }
                    SurfaceControl surfaceControl = (SurfaceControl) this.mOverviewOverlayLeashes.removeReturnOld(i3);
                    SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
                    transaction.remove(surfaceControl);
                    transaction.apply();
                }
                if (isHomeTaskOnDefaultDisplay(runningTaskInfo)) {
                    SurfaceControl.Transaction transaction2 = new SurfaceControl.Transaction();
                    transaction2.reparent(this.mHomeTaskOverlayContainer, null);
                    transaction2.apply();
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
                        ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, 2257855729973411439L, 0, null);
                    }
                }
                Iterator it = this.mTaskVanishedListeners.iterator();
                while (it.hasNext()) {
                    ((TaskVanishedListener) it.next()).onTaskVanished(runningTaskInfo);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final List registerOrganizer() {
        List listRegisterOrganizer;
        synchronized (this.mLock) {
            try {
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
                    ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, 471160942078541602L, 0, null);
                }
                listRegisterOrganizer = super.registerOrganizer();
                for (int i = 0; i < listRegisterOrganizer.size(); i++) {
                    TaskAppearedInfo taskAppearedInfo = (TaskAppearedInfo) listRegisterOrganizer.get(i);
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TASK_ORG_NOISY_enabled[0]) {
                        ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG_NOISY, 8605986456892157962L, 1, Long.valueOf(taskAppearedInfo.getTaskInfo().taskId), String.valueOf(taskAppearedInfo.getTaskInfo().baseIntent));
                    }
                    onTaskAppeared(taskAppearedInfo);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return listRegisterOrganizer;
    }

    public final void removeStartingWindow(StartingWindowRemovalInfo startingWindowRemovalInfo) {
        StartingWindowController startingWindowController = this.mStartingWindow;
        if (startingWindowController != null) {
            startingWindowController.getClass();
            int i = startingWindowRemovalInfo.taskId;
            ShellExecutor shellExecutor = startingWindowController.mShellMainExecutor;
            StartingWindowController$$ExternalSyntheticLambda7 startingWindowController$$ExternalSyntheticLambda7 = new StartingWindowController$$ExternalSyntheticLambda7(0);
            startingWindowController$$ExternalSyntheticLambda7.f$0 = startingWindowController;
            startingWindowController$$ExternalSyntheticLambda7.f$1 = i;
            startingWindowController$$ExternalSyntheticLambda7.f$2 = startingWindowRemovalInfo;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(startingWindowController$$ExternalSyntheticLambda7);
        }
    }

    public final void reparentChildSurfaceToTask(int i, SurfaceControl.Transaction transaction, SurfaceControl surfaceControl) {
        TaskListener taskListener;
        synchronized (this.mLock) {
            try {
                taskListener = this.mTasks.contains(i) ? getTaskListener(((TaskAppearedInfo) this.mTasks.get(i)).getTaskInfo(), false) : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (taskListener != null) {
            taskListener.reparentChildSurfaceToTask(i, transaction, surfaceControl);
        } else if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TASK_ORG_enabled[3]) {
            ProtoLogImpl_1322769534.w(ShellProtoLogGroup.WM_SHELL_TASK_ORG, -2252708287258544819L, 1, Long.valueOf(i));
        }
    }

    public final void setPendingLaunchCookieListener(IBinder iBinder, TaskListener taskListener) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, 3306738549577038966L, 0, String.valueOf(iBinder), String.valueOf(taskListener));
        }
        synchronized (this.mLock) {
            this.mLaunchCookieToListener.put(iBinder, taskListener);
        }
    }

    public final void setTaskSurfaceVisibility(int i, boolean z) {
        synchronized (this.mLock) {
            try {
                TaskAppearedInfo taskAppearedInfo = (TaskAppearedInfo) this.mTasks.get(i);
                if (taskAppearedInfo != null) {
                    SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
                    transaction.setVisibility(taskAppearedInfo.getLeash(), z);
                    transaction.apply();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void unregisterOrganizer() {
        super.unregisterOrganizer();
        StartingWindowController startingWindowController = this.mStartingWindow;
        if (startingWindowController != null) {
            ShellExecutor shellExecutor = startingWindowController.mSplashScreenExecutor;
            StartingWindowController$$ExternalSyntheticLambda3 startingWindowController$$ExternalSyntheticLambda3 = new StartingWindowController$$ExternalSyntheticLambda3(1);
            startingWindowController$$ExternalSyntheticLambda3.f$0 = startingWindowController;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(startingWindowController$$ExternalSyntheticLambda3);
        }
    }

    public final void onTaskAppeared(TaskAppearedInfo taskAppearedInfo) {
        int i = taskAppearedInfo.getTaskInfo().taskId;
        this.mTasks.put(i, taskAppearedInfo);
        TaskListener taskListener = getTaskListener(taskAppearedInfo.getTaskInfo(), true);
        int i2 = 0;
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, -3692726879013162739L, 1, Long.valueOf(i), String.valueOf(taskListener));
        }
        if (taskListener != null) {
            taskListener.onTaskAppeared(taskAppearedInfo.getTaskInfo(), taskAppearedInfo.getLeash());
        }
        UnfoldAnimationController unfoldAnimationController = this.mUnfoldAnimationController;
        if (unfoldAnimationController != null) {
            ActivityManager.RunningTaskInfo taskInfo = taskAppearedInfo.getTaskInfo();
            SurfaceControl leash = taskAppearedInfo.getLeash();
            unfoldAnimationController.mTaskSurfaces.put(taskInfo.taskId, leash);
            int i3 = 0;
            while (true) {
                if (i3 >= ((ArrayList) unfoldAnimationController.mAnimators).size()) {
                    break;
                }
                UnfoldTaskAnimator unfoldTaskAnimator = (UnfoldTaskAnimator) ((ArrayList) unfoldAnimationController.mAnimators).get(i3);
                if (unfoldTaskAnimator.isApplicableTask(taskInfo)) {
                    unfoldAnimationController.mAnimatorsByTaskId.put(taskInfo.taskId, unfoldTaskAnimator);
                    unfoldTaskAnimator.onTaskAppeared(taskInfo, leash);
                    break;
                }
                i3++;
            }
        }
        int i4 = taskAppearedInfo.getTaskInfo().displayId;
        if (i4 != 0 && taskAppearedInfo.getTaskInfo().getActivityType() == 2) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, -1900506973963143967L, 1, Long.valueOf(i4));
            }
            SurfaceControl orCreateOverviewOverlayContainer = getOrCreateOverviewOverlayContainer(i4);
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            transaction.setRelativeLayer(orCreateOverviewOverlayContainer, taskAppearedInfo.getLeash(), 1);
            transaction.apply();
        }
        if (isHomeTaskOnDefaultDisplay(taskAppearedInfo.getTaskInfo())) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TASK_ORG_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TASK_ORG, 4851942932365456466L, 0, null);
            }
            SurfaceControl.Transaction transaction2 = new SurfaceControl.Transaction();
            transaction2.setLayer(this.mHomeTaskOverlayContainer, Integer.MAX_VALUE);
            transaction2.reparent(this.mHomeTaskOverlayContainer, taskAppearedInfo.getLeash());
            transaction2.apply();
        }
        notifyLocusVisibilityIfNeeded(taskAppearedInfo.getTaskInfo());
        notifyCompatUI(taskAppearedInfo.getTaskInfo(), taskListener);
        Optional optional = this.mRecentTasks;
        ShellTaskOrganizer$$ExternalSyntheticLambda0 shellTaskOrganizer$$ExternalSyntheticLambda0 = new ShellTaskOrganizer$$ExternalSyntheticLambda0(i2);
        shellTaskOrganizer$$ExternalSyntheticLambda0.f$0 = taskAppearedInfo;
        VarHandle.storeStoreFence();
        optional.ifPresent(shellTaskOrganizer$$ExternalSyntheticLambda0);
        Iterator it = this.mTaskAppearedListeners.iterator();
        while (it.hasNext()) {
            ((TaskAppearedListener) it.next()).onTaskAppeared(taskAppearedInfo.getTaskInfo(), taskAppearedInfo.getLeash());
        }
    }

    public final ArrayList getRunningTasks() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.mTasks.size(); i++) {
            arrayList.add(((TaskAppearedInfo) this.mTasks.valueAt(i)).getTaskInfo());
        }
        return arrayList;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface TaskInfoChangedListener {
        default void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface TaskListener extends TaskVanishedListener, TaskAppearedListener, TaskInfoChangedListener {
        default void attachChildSurfaceToTask(int i, SurfaceControl.Builder builder) {
            throw new IllegalStateException("This task listener doesn't support child surface attachment.");
        }

        default void reparentChildSurfaceToTask(int i, SurfaceControl.Transaction transaction, SurfaceControl surfaceControl) {
            throw new IllegalStateException("This task listener doesn't support child surface reparent.");
        }

        default boolean supportCompatUI() {
            return true;
        }

        default void onBackPressedOnTaskRoot(ActivityManager.RunningTaskInfo runningTaskInfo) {
        }

        default void dump$1(String str, PrintWriter printWriter) {
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface TaskVanishedListener {
        default void onTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface TaskAppearedListener {
        default void onTaskAppeared(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) {
        }
    }

    public final void requestStartTransition(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
    }

    public final void onTransitionReady(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
    }
}
