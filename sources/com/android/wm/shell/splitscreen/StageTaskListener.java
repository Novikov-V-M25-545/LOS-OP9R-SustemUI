package com.android.wm.shell.splitscreen;

import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.app.TaskInfo;
import android.content.pm.ActivityInfo;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.util.SparseArray;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import android.view.WindowManager;
import android.window.TaskOrganizer;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.internal.util.ArrayUtils;
import com.android.keyguard.KeyguardUpdateMonitor$$ExternalSyntheticOutline0;
import com.android.launcher3.icons.IconProvider;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.back.BackAnimationController$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.SurfaceUtils;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.common.split.SplitDecorManager;
import com.android.wm.shell.common.split.SplitScreenUtils;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.split.SplitScreenConstants;
import com.android.wm.shell.splitscreen.SplitScreen;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StageTaskListener implements ShellTaskOrganizer.TaskListener {
    public final StageCoordinator mCallbacks;
    public SurfaceControl mDimLayer;
    public final IconProvider mIconProvider;
    public final int mId;
    public boolean mIsActive;
    public SurfaceControl mRootLeash;
    public ActivityManager.RunningTaskInfo mRootTaskInfo;
    public SplitDecorManager mSplitDecorManager;
    public final SyncTransactionQueue mSyncQueue;
    public final Optional mWindowDecorViewModel;
    public boolean mHasRootTask = false;
    public boolean mVisible = false;
    public boolean mHasChildren = false;
    public final SparseArray mChildrenTaskInfo = new SparseArray();
    public final SparseArray mChildrenLeashes = new SparseArray();

    public StageTaskListener(ShellTaskOrganizer shellTaskOrganizer, StageCoordinator stageCoordinator, SyncTransactionQueue syncTransactionQueue, IconProvider iconProvider, Optional optional, int i, Optional optional2) {
        this.mCallbacks = stageCoordinator;
        this.mSyncQueue = syncTransactionQueue;
        this.mIconProvider = iconProvider;
        this.mWindowDecorViewModel = optional;
        shellTaskOrganizer.createRootTask(new TaskOrganizer.CreateRootTaskRequest().setName(SplitScreen.stageTypeToString(i).toLowerCase()).setDisplayId(0).setWindowingMode(6), this);
        this.mId = i;
    }

    public static void evictChild(WindowContainerTransaction windowContainerTransaction, TaskInfo taskInfo, String str) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -3695904694340013459L, 17, Long.valueOf(taskInfo.taskId), str, Long.valueOf(taskInfo.displayId));
        }
        taskInfo.isVisible = false;
        taskInfo.isVisibleRequested = false;
        windowContainerTransaction.reparent(taskInfo.token, (WindowContainerToken) null, false);
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskListener
    public final void attachChildSurfaceToTask(int i, SurfaceControl.Builder builder) {
        builder.setParent(findTaskSurface$3(i));
    }

    public final boolean contains(Predicate predicate) {
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mRootTaskInfo;
        return (runningTaskInfo != null && predicate.test(runningTaskInfo)) || getChildTaskInfo(predicate) != null;
    }

    public final boolean containsToken(WindowContainerToken windowContainerToken) {
        StageTaskListener$$ExternalSyntheticLambda8 stageTaskListener$$ExternalSyntheticLambda8 = new StageTaskListener$$ExternalSyntheticLambda8(0);
        stageTaskListener$$ExternalSyntheticLambda8.f$0 = windowContainerToken;
        VarHandle.storeStoreFence();
        return contains(stageTaskListener$$ExternalSyntheticLambda8);
    }

    public final void doForAllChildTasks(Consumer consumer) {
        for (int size = this.mChildrenTaskInfo.size() - 1; size >= 0; size--) {
            consumer.accept(Integer.valueOf(((ActivityManager.RunningTaskInfo) this.mChildrenTaskInfo.valueAt(size)).taskId));
        }
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskListener
    public final void dump$1(String str, PrintWriter printWriter) {
        String strConcat = str.concat("  ").concat("  ");
        if (this.mChildrenTaskInfo.size() > 0) {
            printWriter.println(str.concat("Children list:"));
            for (int size = this.mChildrenTaskInfo.size() - 1; size >= 0; size += -1) {
                ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) this.mChildrenTaskInfo.valueAt(size);
                printWriter.println(strConcat + "Task#" + size + " taskID=" + runningTaskInfo.taskId + " baseActivity=" + runningTaskInfo.baseActivity);
            }
        }
        KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(PriorityGoalRow$GoalVariableAccessor$$ExternalSyntheticOutline0.m(str, "mHasRootTask="), this.mHasRootTask, printWriter, str, "mVisible="), this.mVisible, printWriter, str, "mHasChildren="), this.mHasChildren, printWriter);
    }

    public final void evictInvisibleChildren(WindowContainerTransaction windowContainerTransaction) {
        for (int size = this.mChildrenTaskInfo.size() - 1; size >= 0; size--) {
            ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) this.mChildrenTaskInfo.valueAt(size);
            if (!runningTaskInfo.isVisible) {
                evictChild(windowContainerTransaction, runningTaskInfo, "invisible");
            }
        }
    }

    public final void evictNonOpeningChildren(RemoteAnimationTarget[] remoteAnimationTargetArr, WindowContainerTransaction windowContainerTransaction) {
        SparseArray sparseArrayClone = this.mChildrenTaskInfo.clone();
        for (RemoteAnimationTarget remoteAnimationTarget : remoteAnimationTargetArr) {
            if (remoteAnimationTarget.mode == 0) {
                sparseArrayClone.remove(remoteAnimationTarget.taskId);
            }
        }
        for (int size = sparseArrayClone.size() - 1; size >= 0; size--) {
            evictChild(windowContainerTransaction, (ActivityManager.RunningTaskInfo) sparseArrayClone.valueAt(size), "non-opening");
        }
    }

    public final void evictOtherChildren(WindowContainerTransaction windowContainerTransaction, Set set) {
        for (int size = this.mChildrenTaskInfo.size() - 1; size >= 0; size--) {
            ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) this.mChildrenTaskInfo.valueAt(size);
            if (!set.contains(Integer.valueOf(runningTaskInfo.taskId))) {
                evictChild(windowContainerTransaction, runningTaskInfo, "other_".concat(SplitScreen.stageTypeToString(this.mId)));
            }
        }
    }

    public final SurfaceControl findTaskSurface$3(int i) {
        if (this.mRootTaskInfo.taskId == i) {
            return this.mRootLeash;
        }
        if (this.mChildrenLeashes.contains(i)) {
            return (SurfaceControl) this.mChildrenLeashes.get(i);
        }
        throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "There is no surface for taskId="));
    }

    public final List getAllVisibleChildTaskIds() {
        ArrayList arrayList = new ArrayList();
        for (int size = this.mChildrenTaskInfo.size() - 1; size >= 0; size--) {
            ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) this.mChildrenTaskInfo.valueAt(size);
            if (runningTaskInfo.isVisible && runningTaskInfo.isVisibleRequested && runningTaskInfo.taskId != -1) {
                arrayList.add(runningTaskInfo);
            }
        }
        return (List) arrayList.stream().map(new StageTaskListener$$ExternalSyntheticLambda7()).collect(Collectors.toList());
    }

    public final ActivityManager.RunningTaskInfo getChildTaskInfo(Predicate predicate) {
        for (int size = this.mChildrenTaskInfo.size() - 1; size >= 0; size--) {
            ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) this.mChildrenTaskInfo.valueAt(size);
            if (predicate.test(runningTaskInfo)) {
                return runningTaskInfo;
            }
        }
        return null;
    }

    public final int getTopChildTaskUid() {
        ActivityManager.RunningTaskInfo childTaskInfo = getChildTaskInfo(new StageTaskListener$$ExternalSyntheticLambda1(0));
        if (childTaskInfo != null) {
            return childTaskInfo.topActivityInfo.applicationInfo.uid;
        }
        return 0;
    }

    public final int getTopVisibleChildTaskId() {
        ActivityManager.RunningTaskInfo childTaskInfo = getChildTaskInfo(new StageTaskListener$$ExternalSyntheticLambda1(1));
        if (childTaskInfo != null) {
            return childTaskInfo.taskId;
        }
        return -1;
    }

    public final void onResizing(Rect rect, Rect rect2, Rect rect3, SurfaceControl.Transaction transaction, int i, int i2, boolean z) {
        ActivityManager.RunningTaskInfo runningTaskInfo;
        ActivityInfo activityInfo;
        ValueAnimator valueAnimator;
        SplitDecorManager splitDecorManager = this.mSplitDecorManager;
        if (splitDecorManager == null || (runningTaskInfo = this.mRootTaskInfo) == null || splitDecorManager.mVeilIconView == null) {
            return;
        }
        if (!splitDecorManager.mIsCurrentlyChanging) {
            splitDecorManager.mIsCurrentlyChanging = true;
            splitDecorManager.mOldMainBounds.set(rect);
            splitDecorManager.mOldSideBounds.set(rect2);
        }
        splitDecorManager.mInstantaneousBounds.set(rect);
        splitDecorManager.mOffsetX = i;
        splitDecorManager.mOffsetY = i2;
        boolean z2 = rect3.contains(rect) && ((splitDecorManager.mOldSideBounds.width() <= 1 || splitDecorManager.mOldSideBounds.height() <= 1) || (rect.width() > splitDecorManager.mOldMainBounds.width() || rect.height() > splitDecorManager.mOldMainBounds.height()));
        boolean z3 = z2 != splitDecorManager.mShown;
        if (z3 && (valueAnimator = splitDecorManager.mFadeAnimator) != null && valueAnimator.isRunning()) {
            splitDecorManager.mFadeAnimator.cancel();
        }
        if (splitDecorManager.mBackgroundLeash == null) {
            SurfaceControl surfaceControlMakeColorLayer = SurfaceUtils.makeColorLayer(splitDecorManager.mHostLeash, "ResizingBackground");
            splitDecorManager.mBackgroundLeash = surfaceControlMakeColorLayer;
            transaction.setColor(surfaceControlMakeColorLayer, SplitDecorManager.getResizingBackgroundColor(runningTaskInfo)).setLayer(splitDecorManager.mBackgroundLeash, 2147483646);
        }
        if (splitDecorManager.mGapBackgroundLeash == null && !z) {
            boolean z4 = rect.height() == rect2.height();
            int iWidth = z4 ? splitDecorManager.mOldMainBounds.width() : 0;
            int iHeight = z4 ? 0 : splitDecorManager.mOldMainBounds.height();
            SurfaceControl surfaceControlMakeColorLayer2 = SurfaceUtils.makeColorLayer(splitDecorManager.mHostLeash, "GapBackground");
            splitDecorManager.mGapBackgroundLeash = surfaceControlMakeColorLayer2;
            transaction.setColor(surfaceControlMakeColorLayer2, SplitDecorManager.getResizingBackgroundColor(runningTaskInfo)).setLayer(splitDecorManager.mGapBackgroundLeash, 2147483645).setPosition(splitDecorManager.mGapBackgroundLeash, iWidth, iHeight).setWindowCrop(splitDecorManager.mGapBackgroundLeash, rect2.width(), rect2.height());
        }
        if (splitDecorManager.mIcon == null && (activityInfo = runningTaskInfo.topActivityInfo) != null) {
            Drawable icon = splitDecorManager.mIconProvider.getIcon(activityInfo);
            splitDecorManager.mIcon = icon;
            splitDecorManager.mVeilIconView.setImageDrawable(icon);
            splitDecorManager.mVeilIconView.setVisibility(0);
            WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) splitDecorManager.mViewHost.getView().getLayoutParams();
            int i3 = splitDecorManager.mIconSize;
            layoutParams.width = i3;
            layoutParams.height = i3;
            splitDecorManager.mViewHost.relayout(layoutParams);
            transaction.setLayer(splitDecorManager.mIconLeash, Integer.MAX_VALUE);
        }
        transaction.setPosition(splitDecorManager.mIconLeash, (rect.width() / 2) - (splitDecorManager.mIconSize / 2), (rect.height() / 2) - (splitDecorManager.mIconSize / 2));
        if (z3) {
            if (z) {
                transaction.setAlpha(splitDecorManager.mBackgroundLeash, z2 ? 1.0f : 0.0f);
                transaction.setVisibility(splitDecorManager.mBackgroundLeash, z2);
                transaction.setAlpha(splitDecorManager.mIconLeash, z2 ? 1.0f : 0.0f);
                transaction.setVisibility(splitDecorManager.mIconLeash, z2);
            } else {
                splitDecorManager.startFadeAnimation(z2, false, null, false);
            }
            splitDecorManager.mShown = z2;
        }
    }

    public final void onSplitScreenListenerRegistered(SplitScreen.SplitScreenListener splitScreenListener, int i) {
        for (int size = this.mChildrenTaskInfo.size() - 1; size >= 0; size--) {
            int iKeyAt = this.mChildrenTaskInfo.keyAt(size);
            splitScreenListener.onTaskStageChanged(iKeyAt, i, ((ActivityManager.RunningTaskInfo) this.mChildrenTaskInfo.get(iKeyAt)).isVisible);
        }
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskAppearedListener
    public final void onTaskAppeared(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) {
        boolean z;
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 6591311030037393859L, 1045, Long.valueOf(runningTaskInfo.taskId), Long.valueOf(runningTaskInfo.parentTaskId), Long.valueOf(this.mRootTaskInfo != null ? r3.taskId : -1L), SplitScreen.stageTypeToString(this.mId), String.valueOf(runningTaskInfo.baseActivity), Long.valueOf(runningTaskInfo.displayId));
        }
        ActivityManager.RunningTaskInfo runningTaskInfo2 = this.mRootTaskInfo;
        StageCoordinator stageCoordinator = this.mCallbacks;
        boolean z2 = false;
        if (runningTaskInfo2 != null) {
            if (runningTaskInfo.parentTaskId != runningTaskInfo2.taskId) {
                throw new IllegalArgumentException(this + "\n Unknown task: " + runningTaskInfo + "\n mRootTaskInfo: " + this.mRootTaskInfo);
            }
            int i = runningTaskInfo.taskId;
            this.mChildrenLeashes.put(i, surfaceControl);
            this.mChildrenTaskInfo.put(i, runningTaskInfo);
            if (runningTaskInfo.isVisible && runningTaskInfo.isVisibleRequested) {
                z2 = true;
            }
            stageCoordinator.onChildTaskStatusChanged(this, i, true, z2);
            return;
        }
        this.mRootLeash = surfaceControl;
        this.mRootTaskInfo = runningTaskInfo;
        SplitDecorManager splitDecorManager = new SplitDecorManager(this.mRootTaskInfo.configuration, null, null);
        splitDecorManager.mOldMainBounds = new Rect();
        splitDecorManager.mOldSideBounds = new Rect();
        splitDecorManager.mInstantaneousBounds = new Rect();
        new Rect();
        splitDecorManager.mRunningAnimationCount = 0;
        splitDecorManager.mAnimFinishCallbacks = new HashMap();
        splitDecorManager.mIconProvider = this.mIconProvider;
        VarHandle.storeStoreFence();
        this.mSplitDecorManager = splitDecorManager;
        this.mHasRootTask = true;
        stageCoordinator.onRootTaskAppeared(runningTaskInfo);
        boolean z3 = this.mVisible;
        boolean z4 = this.mRootTaskInfo.isVisible;
        if (z3 != z4) {
            this.mVisible = z4;
            StageTaskListener stageTaskListener = stageCoordinator.mSideStage;
            StageTaskListener stageTaskListener2 = stageCoordinator.mMainStage;
            if (stageTaskListener2.mIsActive) {
                boolean z5 = stageTaskListener.mVisible;
                boolean z6 = stageTaskListener2.mVisible;
                if (z6 == z5) {
                    if (z6 || !stageCoordinator.mExitSplitScreenOnHide) {
                        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
                        ActivityManager.RunningTaskInfo displayRootTaskInfo = stageCoordinator.mSplitMultiDisplayHelper.getDisplayRootTaskInfo();
                        if (z6) {
                            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 4039662621566186722L, 0, null);
                            }
                            if (stageTaskListener.mVisible && (z = stageTaskListener.mHasChildren) && stageTaskListener2.mVisible && z) {
                                stageCoordinator.mSplitRequest = null;
                            }
                            windowContainerTransaction.setReparentLeafTaskIfRelaunch(displayRootTaskInfo.token, false);
                            stageCoordinator.setRootForceTranslucent(windowContainerTransaction, false);
                        } else {
                            windowContainerTransaction.setReparentLeafTaskIfRelaunch(displayRootTaskInfo.token, true);
                            stageCoordinator.setRootForceTranslucent(windowContainerTransaction, true);
                        }
                        stageCoordinator.mSyncQueue.queue(windowContainerTransaction);
                        stageCoordinator.setDividerVisibility(null, z6);
                    } else {
                        stageCoordinator.exitSplitScreen(null, 5);
                    }
                }
            }
        }
        StageTaskListener$$ExternalSyntheticLambda0 stageTaskListener$$ExternalSyntheticLambda0 = new StageTaskListener$$ExternalSyntheticLambda0(0);
        stageTaskListener$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mSyncQueue.runInSync(stageTaskListener$$ExternalSyntheticLambda0);
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskInfoChangedListener
    public final void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 3426350453786164527L, 65, Long.valueOf(runningTaskInfo.taskId), String.valueOf(runningTaskInfo.baseActivity), SplitScreen.stageTypeToString(this.mId), Long.valueOf(runningTaskInfo.displayId));
        }
        int i = this.mRootTaskInfo.taskId;
        if (i == runningTaskInfo.taskId) {
            this.mRootTaskInfo = runningTaskInfo;
        } else {
            if (runningTaskInfo.parentTaskId != i) {
                throw new IllegalArgumentException(this + "\n Unknown task: " + runningTaskInfo + "\n mRootTaskInfo: " + this.mRootTaskInfo);
            }
            boolean z = runningTaskInfo.supportsMultiWindow;
            StageCoordinator stageCoordinator = this.mCallbacks;
            if (!z || !ArrayUtils.contains(SplitScreenConstants.CONTROLLED_ACTIVITY_TYPES, runningTaskInfo.getActivityType()) || !ArrayUtils.contains(SplitScreenConstants.CONTROLLED_WINDOWING_MODES_WHEN_ACTIVE, runningTaskInfo.getWindowingMode())) {
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                    ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 7433162081713664033L, 5, Long.valueOf(runningTaskInfo.taskId), Long.valueOf(runningTaskInfo.displayId));
                }
                stageCoordinator.getClass();
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                    ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 8876191938084552299L, 0, String.valueOf(runningTaskInfo));
                }
                StageTaskListener stageTaskListener = stageCoordinator.mMainStage;
                if (stageTaskListener.mIsActive) {
                    int i2 = stageTaskListener == this ? 1 : 0;
                    boolean zIsSplitScreenVisible = stageCoordinator.isSplitScreenVisible();
                    int i3 = zIsSplitScreenVisible ? i2 ^ 1 : -1;
                    WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
                    stageCoordinator.prepareExitSplitScreen(i3, 1, windowContainerTransaction);
                    stageCoordinator.clearSplitPairedInRecents(1);
                    stageCoordinator.mSplitTransitions.startDismissTransition(windowContainerTransaction, stageCoordinator, i3, 1);
                    Log.w("StageCoordinator", SplitScreenUtils.splitFailureMessage("onNoLongerSupportMultiWindow", "app package " + runningTaskInfo.baseIntent.getComponent() + " does not support splitscreen, or is a controlled activity type"));
                    if (zIsSplitScreenVisible) {
                        stageCoordinator.handleUnsupportedSplitStart();
                        return;
                    }
                    return;
                }
                return;
            }
            this.mChildrenTaskInfo.put(runningTaskInfo.taskId, runningTaskInfo);
            stageCoordinator.onChildTaskStatusChanged(this, runningTaskInfo.taskId, true, runningTaskInfo.isVisible && runningTaskInfo.isVisibleRequested);
        }
        Optional optional = this.mWindowDecorViewModel;
        StageTaskListener$$ExternalSyntheticLambda2 stageTaskListener$$ExternalSyntheticLambda2 = new StageTaskListener$$ExternalSyntheticLambda2(0);
        stageTaskListener$$ExternalSyntheticLambda2.f$0 = runningTaskInfo;
        VarHandle.storeStoreFence();
        optional.ifPresent(stageTaskListener$$ExternalSyntheticLambda2);
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskVanishedListener
    public final void onTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -1870016419652160187L, 17, Long.valueOf(runningTaskInfo.taskId), SplitScreen.stageTypeToString(this.mId), Long.valueOf(runningTaskInfo.displayId));
        }
        int i = runningTaskInfo.taskId;
        Optional optional = this.mWindowDecorViewModel;
        StageTaskListener$$ExternalSyntheticLambda2 stageTaskListener$$ExternalSyntheticLambda2 = new StageTaskListener$$ExternalSyntheticLambda2(1);
        stageTaskListener$$ExternalSyntheticLambda2.f$0 = runningTaskInfo;
        VarHandle.storeStoreFence();
        optional.ifPresent(stageTaskListener$$ExternalSyntheticLambda2);
        int i2 = this.mRootTaskInfo.taskId;
        StageCoordinator stageCoordinator = this.mCallbacks;
        if (i2 == i) {
            this.mHasRootTask = false;
            this.mVisible = false;
            this.mHasChildren = false;
            stageCoordinator.onRootTaskVanished(runningTaskInfo);
            this.mRootTaskInfo = null;
            this.mRootLeash = null;
            StageTaskListener$$ExternalSyntheticLambda0 stageTaskListener$$ExternalSyntheticLambda0 = new StageTaskListener$$ExternalSyntheticLambda0(1);
            stageTaskListener$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            this.mSyncQueue.runInSync(stageTaskListener$$ExternalSyntheticLambda0);
            return;
        }
        if (this.mChildrenTaskInfo.contains(i)) {
            this.mChildrenTaskInfo.remove(i);
            this.mChildrenLeashes.remove(i);
            stageCoordinator.onChildTaskStatusChanged(this, i, false, runningTaskInfo.isVisible);
        } else {
            throw new IllegalArgumentException(this + "\n Unknown task: " + runningTaskInfo + "\n mRootTaskInfo: " + this.mRootTaskInfo);
        }
    }

    public final void removeAllTasks(WindowContainerTransaction windowContainerTransaction, boolean z, WindowContainerToken windowContainerToken) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 7445483628048563389L, 13, Long.valueOf(this.mChildrenTaskInfo.size()), Boolean.valueOf(z), SplitScreen.stageTypeToString(this.mId));
        }
        if (this.mChildrenTaskInfo.size() == 0) {
            return;
        }
        windowContainerTransaction.reparentTasks(this.mRootTaskInfo.token, windowContainerToken, (int[]) null, (int[]) null, z);
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskListener
    public final void reparentChildSurfaceToTask(int i, SurfaceControl.Transaction transaction, SurfaceControl surfaceControl) {
        transaction.reparent(surfaceControl, findTaskSurface$3(i));
    }

    public final void resetBounds(WindowContainerTransaction windowContainerTransaction) {
        windowContainerTransaction.setBounds(this.mRootTaskInfo.token, (Rect) null);
        windowContainerTransaction.setAppBounds(this.mRootTaskInfo.token, (Rect) null);
        windowContainerTransaction.setSmallestScreenWidthDp(this.mRootTaskInfo.token, 0);
        windowContainerTransaction.setScreenSizeDp(this.mRootTaskInfo.token, 0, 0);
    }

    public final String toString() {
        return "StageTaskListener(mId=" + SplitScreen.stageTypeToString(this.mId) + ", mVisible=" + this.mVisible + ", mActive=" + this.mIsActive + ", mHasRootTask=" + this.mHasRootTask + ", childSize=" + this.mChildrenTaskInfo.size() + ")";
    }
}
