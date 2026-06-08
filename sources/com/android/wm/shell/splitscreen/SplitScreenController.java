package com.android.wm.shell.splitscreen;

import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.app.ActivityTaskManager;
import android.app.IActivityTaskManager;
import android.app.PendingIntent;
import android.app.TaskInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.LauncherApps;
import android.content.pm.ShortcutInfo;
import android.graphics.Rect;
import android.hardware.devicestate.DeviceStateManager;
import android.hardware.display.DisplayManager;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.ArrayMap;
import android.util.Log;
import android.util.Slog;
import android.view.IRemoteAnimationFinishedCallback;
import android.view.IRemoteAnimationRunner;
import android.view.RemoteAnimationAdapter;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import android.widget.Toast;
import android.window.RemoteTransition;
import android.window.TaskOrganizer;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import com.android.app.viewcapture.data.ViewNode;
import com.android.internal.logging.InstanceId;
import com.android.internal.policy.FoldLockSettingsObserver;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.launcher3.icons.IconProvider;
import com.android.wm.shell.R;
import com.android.wm.shell.RootDisplayAreaOrganizer;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.ComponentUtils;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayImeController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.ExternalInterfaceBinder;
import com.android.wm.shell.common.LaunchAdjacentController;
import com.android.wm.shell.common.MultiInstanceHelper;
import com.android.wm.shell.common.RemoteCallable;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SingleInstanceRemoteListener;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.common.split.SplitLayout;
import com.android.wm.shell.common.split.SplitScreenUtils;
import com.android.wm.shell.common.split.SplitState;
import com.android.wm.shell.draganddrop.DragAndDropController;
import com.android.wm.shell.draganddrop.SplitDragPolicy;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.splitscreen.SplitScreen;
import com.android.wm.shell.splitscreen.StageCoordinator;
import com.android.wm.shell.splitscreen.StageCoordinator.AnonymousClass1;
import com.android.wm.shell.splitscreen.StageCoordinator.AnonymousClass2;
import com.android.wm.shell.sysui.KeyguardChangeListener;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.DefaultMixedHandler;
import com.android.wm.shell.transition.Transitions;
import com.google.android.msdl.domain.MSDLPlayer;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.Executor;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SplitScreenController implements SplitDragPolicy.Starter, RemoteCallable, KeyguardChangeListener {
    public final IActivityTaskManager mActivityTaskManager;
    public final Optional mBubbleController;
    public final Context mContext;
    public final DesktopState mDesktopState;
    public final Optional mDesktopTasksController;
    public final Optional mDesktopUserRepositories;
    public final DisplayController mDisplayController;
    public final DisplayImeController mDisplayImeController;
    public final DisplayInsetsController mDisplayInsetsController;
    public final DragAndDropController mDragAndDropController;
    public final IconProvider mIconProvider;
    public final SplitScreenImpl mImpl;
    public final LaunchAdjacentController mLaunchAdjacentController;
    public final LauncherApps mLauncherApps;
    public final MSDLPlayer mMSDLPlayer;
    public final ShellExecutor mMainExecutor;
    public final Handler mMainHandler;
    public final MultiInstanceHelper mMultiInstanceHelpher;
    public final Optional mRecentTasksOptional;
    public final RootDisplayAreaOrganizer mRootDisplayAreaOrganizer;
    public final RootTaskDisplayAreaOrganizer mRootTDAOrganizer;
    public final ShellCommandHandler mShellCommandHandler;
    public final ShellController mShellController;
    public final SplitScreenShellCommandHandler mSplitScreenShellCommandHandler;
    public final SplitState mSplitState;
    StageCoordinator mStageCoordinator;
    public final SyncTransactionQueue mSyncQueue;
    public final ShellTaskOrganizer mTaskOrganizer;
    public final TransactionPool mTransactionPool;
    public final Transitions mTransitions;
    public final Optional mWindowDecorViewModel;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SplitScreenImpl implements SplitScreen {
        public ArrayMap mExecutors;
        public AnonymousClass1 mListener;
        public /* synthetic */ SplitScreenController this$0;

        /* JADX INFO: renamed from: com.android.wm.shell.splitscreen.SplitScreenController$SplitScreenImpl$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements SplitScreen.SplitScreenListener {
            public /* synthetic */ SplitScreenImpl this$1;

            @Override // com.android.wm.shell.splitscreen.SplitScreen.SplitScreenListener
            public final void onSplitBoundsChanged(Rect rect, Rect rect2, Rect rect3) {
                SplitScreenImpl splitScreenImpl = this.this$1;
                for (int i = 0; i < splitScreenImpl.mExecutors.size(); i++) {
                    Executor executor = (Executor) splitScreenImpl.mExecutors.valueAt(i);
                    SplitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda1 splitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda1 = new SplitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda1();
                    splitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda1.f$0 = this;
                    splitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda1.f$1 = i;
                    splitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda1.f$2 = rect;
                    splitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda1.f$3 = rect2;
                    splitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda1.f$4 = rect3;
                    VarHandle.storeStoreFence();
                    executor.execute(splitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda1);
                }
            }

            @Override // com.android.wm.shell.splitscreen.SplitScreen.SplitScreenListener
            public final void onSplitVisibilityChanged(boolean z) {
                SplitScreenImpl splitScreenImpl = this.this$1;
                for (int i = 0; i < splitScreenImpl.mExecutors.size(); i++) {
                    Executor executor = (Executor) splitScreenImpl.mExecutors.valueAt(i);
                    SplitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda0 splitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda0 = new SplitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda0();
                    splitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda0.f$0 = this;
                    splitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda0.f$1 = i;
                    splitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda0.f$2 = z;
                    VarHandle.storeStoreFence();
                    executor.execute(splitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda0);
                }
            }

            @Override // com.android.wm.shell.splitscreen.SplitScreen.SplitScreenListener
            public final void onStagePositionChanged(int i, int i2) {
                SplitScreenImpl splitScreenImpl = this.this$1;
                for (int i3 = 0; i3 < splitScreenImpl.mExecutors.size(); i3++) {
                    Executor executor = (Executor) splitScreenImpl.mExecutors.valueAt(i3);
                    SplitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda2 splitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda2 = new SplitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda2();
                    splitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda2.f$0 = this;
                    splitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda2.f$1 = i3;
                    splitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda2.f$2 = i;
                    splitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda2.f$3 = i2;
                    VarHandle.storeStoreFence();
                    executor.execute(splitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda2);
                }
            }

            @Override // com.android.wm.shell.splitscreen.SplitScreen.SplitScreenListener
            public final void onTaskStageChanged(int i, int i2, boolean z) {
                SplitScreenImpl splitScreenImpl = this.this$1;
                for (int i3 = 0; i3 < splitScreenImpl.mExecutors.size(); i3++) {
                    Executor executor = (Executor) splitScreenImpl.mExecutors.valueAt(i3);
                    SplitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda3 splitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda3 = new SplitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda3();
                    splitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda3.f$0 = this;
                    splitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda3.f$1 = i3;
                    splitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda3.f$2 = i;
                    splitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda3.f$3 = i2;
                    splitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda3.f$4 = z;
                    VarHandle.storeStoreFence();
                    executor.execute(splitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda3);
                }
            }
        }
    }

    public SplitScreenController(Context context, ShellInit shellInit, ShellCommandHandler shellCommandHandler, ShellController shellController, ShellTaskOrganizer shellTaskOrganizer, SyncTransactionQueue syncTransactionQueue, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, DisplayController displayController, DisplayImeController displayImeController, DisplayInsetsController displayInsetsController, DragAndDropController dragAndDropController, Transitions transitions, TransactionPool transactionPool, IconProvider iconProvider, Optional optional, LaunchAdjacentController launchAdjacentController, Optional optional2, Optional optional3, Optional optional4, MultiInstanceHelper multiInstanceHelper, SplitState splitState, ShellExecutor shellExecutor, Handler handler, RootDisplayAreaOrganizer rootDisplayAreaOrganizer, DesktopState desktopState, IActivityTaskManager iActivityTaskManager, MSDLPlayer mSDLPlayer, Optional optional5) {
        SplitScreenImpl splitScreenImpl = new SplitScreenImpl();
        splitScreenImpl.this$0 = this;
        splitScreenImpl.mExecutors = new ArrayMap();
        SplitScreenImpl.AnonymousClass1 anonymousClass1 = new SplitScreenImpl.AnonymousClass1();
        anonymousClass1.this$1 = splitScreenImpl;
        VarHandle.storeStoreFence();
        splitScreenImpl.mListener = anonymousClass1;
        VarHandle.storeStoreFence();
        this.mImpl = splitScreenImpl;
        this.mShellCommandHandler = shellCommandHandler;
        this.mShellController = shellController;
        this.mTaskOrganizer = shellTaskOrganizer;
        this.mSyncQueue = syncTransactionQueue;
        this.mContext = context;
        this.mLauncherApps = (LauncherApps) context.getSystemService(LauncherApps.class);
        this.mRootTDAOrganizer = rootTaskDisplayAreaOrganizer;
        this.mMainExecutor = shellExecutor;
        this.mMainHandler = handler;
        this.mDisplayController = displayController;
        this.mDisplayImeController = displayImeController;
        this.mDisplayInsetsController = displayInsetsController;
        this.mDragAndDropController = dragAndDropController;
        this.mTransitions = transitions;
        this.mTransactionPool = transactionPool;
        this.mIconProvider = iconProvider;
        this.mRecentTasksOptional = optional;
        this.mLaunchAdjacentController = launchAdjacentController;
        this.mWindowDecorViewModel = optional2;
        this.mDesktopTasksController = optional3;
        this.mDesktopUserRepositories = optional4;
        this.mStageCoordinator = null;
        this.mMultiInstanceHelpher = multiInstanceHelper;
        this.mSplitState = splitState;
        this.mRootDisplayAreaOrganizer = rootDisplayAreaOrganizer;
        this.mActivityTaskManager = iActivityTaskManager;
        SplitScreenShellCommandHandler splitScreenShellCommandHandler = new SplitScreenShellCommandHandler();
        splitScreenShellCommandHandler.mController = this;
        VarHandle.storeStoreFence();
        this.mSplitScreenShellCommandHandler = splitScreenShellCommandHandler;
        this.mDesktopState = desktopState;
        this.mMSDLPlayer = mSDLPlayer;
        this.mBubbleController = optional5;
        if (ActivityTaskManager.supportsSplitScreenMultiWindow(context)) {
            SplitScreenController$$ExternalSyntheticLambda7 splitScreenController$$ExternalSyntheticLambda7 = new SplitScreenController$$ExternalSyntheticLambda7(0);
            splitScreenController$$ExternalSyntheticLambda7.f$0 = this;
            VarHandle.storeStoreFence();
            shellInit.addInitCallback(splitScreenController$$ExternalSyntheticLambda7, this);
        }
    }

    public static String exitReasonToString(int i) {
        switch (i) {
            case 0:
                return "UNKNOWN_EXIT";
            case 1:
                return "APP_DOES_NOT_SUPPORT_MULTIWINDOW";
            case 2:
                return "APP_FINISHED";
            case 3:
                return "DEVICE_FOLDED";
            case 4:
                return "DRAG_DIVIDER";
            case 5:
                return "RETURN_HOME";
            case 6:
                return "ROOT_TASK_VANISHED";
            case 7:
                return "SCREEN_LOCKED";
            case 8:
                return "SCREEN_LOCKED_SHOW_ON_TOP";
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                return "CHILD_TASK_ENTER_PIP";
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                return "RECREATE_SPLIT";
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
            default:
                return SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "unknown reason, reason int = ");
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                return "DESKTOP_MODE";
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                return "FULLSCREEN_REQUEST";
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                return "CHILD_TASK_ENTER_BUBBLE";
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                return "EXIT_REASON_DRAG_TO_FULLSCREEN";
        }
    }

    public final int determineNewInstancePosition(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (runningTaskInfo.getWindowingMode() != 1) {
            if (this.mStageCoordinator.getSplitPosition(runningTaskInfo.taskId) != 0) {
                return 0;
            }
        }
        return 1;
    }

    public final void finishEnterSplitScreen(SurfaceControl.Transaction transaction) {
        this.mStageCoordinator.finishEnterSplitScreen(transaction);
    }

    public final int getActivateSplitPosition(TaskInfo taskInfo) {
        return this.mStageCoordinator.getActivateSplitPosition(taskInfo);
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public final Context getContext() {
        return this.mContext;
    }

    public final StageCoordinator getMultiDisplayProvider() {
        return this.mStageCoordinator;
    }

    public final String getPackageName(int i, WindowContainerToken windowContainerToken) {
        ActivityManager.RunningTaskInfo taskInfo;
        if (!this.mStageCoordinator.isSplitScreenVisible()) {
            Optional optional = this.mRecentTasksOptional;
            SplitScreenController$$ExternalSyntheticLambda5 splitScreenController$$ExternalSyntheticLambda5 = new SplitScreenController$$ExternalSyntheticLambda5(0);
            splitScreenController$$ExternalSyntheticLambda5.f$0 = windowContainerToken;
            VarHandle.storeStoreFence();
            taskInfo = (ActivityManager.RunningTaskInfo) optional.map(splitScreenController$$ExternalSyntheticLambda5).orElse(null);
            if (SplitScreenUtils.isValidToSplit(taskInfo)) {
            }
            return null;
        }
        taskInfo = getTaskInfo(i);
        if (taskInfo != null) {
            return ComponentUtils.getPackageName(taskInfo.baseIntent);
        }
        return null;
    }

    public final void getRefStageBounds(Rect rect, Rect rect2) {
        StageCoordinator stageCoordinator = this.mStageCoordinator;
        SplitLayout splitLayout = stageCoordinator.mSplitLayout;
        Rect topLeftBounds = splitLayout.getTopLeftBounds();
        Rect rect3 = splitLayout.mRootBounds;
        topLeftBounds.offset(-rect3.left, -rect3.top);
        rect.set(topLeftBounds);
        SplitLayout splitLayout2 = stageCoordinator.mSplitLayout;
        Rect bottomRightBounds = splitLayout2.getBottomRightBounds();
        Rect rect4 = splitLayout2.mRootBounds;
        bottomRightBounds.offset(-rect4.left, -rect4.top);
        rect2.set(bottomRightBounds);
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public final ShellExecutor getRemoteCallExecutor() {
        return this.mMainExecutor;
    }

    public final int getSplitPosition(int i) {
        return this.mStageCoordinator.getSplitPosition(i);
    }

    public final void getStageBounds(Rect rect, Rect rect2) {
        StageCoordinator stageCoordinator = this.mStageCoordinator;
        rect.set(stageCoordinator.mSplitLayout.getTopLeftBounds());
        rect2.set(stageCoordinator.mSplitLayout.getBottomRightBounds());
    }

    public final int getStageOfTask(int i) {
        return this.mStageCoordinator.getStageOfTask(i);
    }

    public final ActivityManager.RunningTaskInfo getTaskInfo(int i) {
        if (!this.mStageCoordinator.isSplitScreenVisible()) {
            return null;
        }
        int topVisibleChildTaskId = -1;
        if (i == -1) {
            return null;
        }
        StageCoordinator stageCoordinator = this.mStageCoordinator;
        if (i == -1) {
            stageCoordinator.getClass();
        } else {
            topVisibleChildTaskId = stageCoordinator.mSideStagePosition == i ? stageCoordinator.mSideStage.getTopVisibleChildTaskId() : stageCoordinator.mMainStage.getTopVisibleChildTaskId();
        }
        return this.mTaskOrganizer.getRunningTaskInfo(topVisibleChildTaskId);
    }

    public final StageCoordinator getTransitionHandler() {
        return this.mStageCoordinator;
    }

    public final int getUserId(int i, WindowContainerToken windowContainerToken) {
        ActivityManager.RunningTaskInfo taskInfo;
        if (this.mStageCoordinator.isSplitScreenVisible()) {
            taskInfo = getTaskInfo(i);
        } else {
            Optional optional = this.mRecentTasksOptional;
            SplitScreenController$$ExternalSyntheticLambda5 splitScreenController$$ExternalSyntheticLambda5 = new SplitScreenController$$ExternalSyntheticLambda5(1);
            splitScreenController$$ExternalSyntheticLambda5.f$0 = windowContainerToken;
            VarHandle.storeStoreFence();
            taskInfo = (ActivityManager.RunningTaskInfo) optional.map(splitScreenController$$ExternalSyntheticLambda5).orElse(null);
            if (!SplitScreenUtils.isValidToSplit(taskInfo)) {
                return -1;
            }
        }
        if (taskInfo != null) {
            return taskInfo.userId;
        }
        return -1;
    }

    public final void goToFullscreenFromSplit() {
        StageCoordinator stageCoordinator = this.mStageCoordinator;
        if (stageCoordinator.mMainStage.mIsActive) {
            boolean z = true;
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -2439376142264352980L, 0, null);
            }
            StageTaskListener stageTaskListener = stageCoordinator.mMainStage;
            stageTaskListener.getClass();
            if (!stageTaskListener.contains(new StageTaskListener$$ExternalSyntheticLambda1(2)) ? stageCoordinator.mSideStagePosition != 0 : stageCoordinator.mSideStagePosition != 1) {
                z = false;
            }
            stageCoordinator.mSplitLayout.flingDividerToDismiss(11, z);
        }
    }

    public final boolean isLaunchToSplit(TaskInfo taskInfo) {
        return this.mStageCoordinator.getActivateSplitPosition(taskInfo) != -1;
    }

    public final boolean isLeftRightSplit() {
        return this.mStageCoordinator.isLeftRightSplit();
    }

    public final boolean isSplitScreenVisible() {
        return this.mStageCoordinator.isSplitScreenVisible();
    }

    public final boolean isStatusBarImmersive() {
        return this.mStageCoordinator.mStatusBarHider.statusBarImmersiveForSplit;
    }

    public final boolean isTaskInSplitScreen$1(int i) {
        return this.mStageCoordinator.getStageOfTask(i) != -1;
    }

    public final boolean isTaskRootOrStageRoot(int i) {
        StageCoordinator stageCoordinator = this.mStageCoordinator;
        ActivityManager.RunningTaskInfo displayRootTaskInfo = stageCoordinator.mSplitMultiDisplayHelper.getDisplayRootTaskInfo();
        if (displayRootTaskInfo != null && displayRootTaskInfo.taskId == i) {
            return true;
        }
        ActivityManager.RunningTaskInfo runningTaskInfo = stageCoordinator.mMainStage.mRootTaskInfo;
        if (runningTaskInfo != null && runningTaskInfo.taskId == i) {
            return true;
        }
        ActivityManager.RunningTaskInfo runningTaskInfo2 = stageCoordinator.mSideStage.mRootTaskInfo;
        return runningTaskInfo2 != null && runningTaskInfo2.taskId == i;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void moveTaskToFullscreen(int r7, int r8) {
        /*
            r6 = this;
            com.android.wm.shell.splitscreen.StageCoordinator r6 = r6.mStageCoordinator
            r6.getClass()
            boolean[] r0 = com.android.internal.protolog.ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled
            r1 = 1
            boolean r0 = r0[r1]
            r2 = 0
            if (r0 == 0) goto L18
            com.android.wm.shell.protolog.ShellProtoLogGroup r0 = com.android.wm.shell.protolog.ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN
            r3 = -4495304678011028405(0xc19d783666003c4b, double:-1.2360437750023E8)
            r5 = 0
            com.android.internal.protolog.ProtoLogImpl_1322769534.d(r0, r3, r2, r5)
        L18:
            com.android.wm.shell.splitscreen.StageTaskListener r0 = r6.mMainStage
            android.util.SparseArray r0 = r0.mChildrenTaskInfo
            boolean r0 = r0.contains(r7)
            if (r0 == 0) goto L28
            int r7 = r6.mSideStagePosition
            if (r7 != 0) goto L37
        L26:
            r2 = r1
            goto L37
        L28:
            com.android.wm.shell.splitscreen.StageTaskListener r0 = r6.mSideStage
            android.util.SparseArray r0 = r0.mChildrenTaskInfo
            boolean r7 = r0.contains(r7)
            if (r7 == 0) goto L3e
            int r7 = r6.mSideStagePosition
            if (r7 != r1) goto L37
            goto L26
        L37:
            com.android.wm.shell.common.split.SplitLayout r6 = r6.mSplitLayout
            r7 = r2 ^ 1
            r6.flingDividerToDismiss(r8, r7)
        L3e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.splitscreen.SplitScreenController.moveTaskToFullscreen(int, int):void");
    }

    public final void moveToStage(int i, int i2, WindowContainerTransaction windowContainerTransaction) {
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskOrganizer.getRunningTaskInfo(i);
        if (runningTaskInfo == null) {
            throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "Unknown taskId"));
        }
        if (isTaskInSplitScreen$1(i)) {
            throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "taskId is in split"));
        }
        StageCoordinator stageCoordinator = this.mStageCoordinator;
        stageCoordinator.getClass();
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 6885829087230506992L, 21, Long.valueOf(runningTaskInfo.taskId), Long.valueOf(i2), Long.valueOf(runningTaskInfo.displayId));
        }
        stageCoordinator.prepareEnterSplitScreen(windowContainerTransaction, runningTaskInfo, i2, false);
        stageCoordinator.mSplitTransitions.startEnterTransition(windowContainerTransaction, null, stageCoordinator, stageCoordinator.isSplitScreenVisible() ? 1005 : 1004, !stageCoordinator.mIsDropEnteringSplitInvisible, 1);
        stageCoordinator.mIsDropEnteringSplitInvisible = false;
        stageCoordinator.mSkipEvictingMainStageChildren = false;
    }

    public final void onDroppedToSplit(int i, InstanceId instanceId) {
        StageCoordinator stageCoordinator = this.mStageCoordinator;
        stageCoordinator.getClass();
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 3250015241683482964L, 1, Long.valueOf(i));
        }
        if (stageCoordinator.isSplitScreenVisible()) {
            stageCoordinator.mIsDropEnteringSplitVisible = true;
        } else {
            stageCoordinator.mIsDropEnteringSplitInvisible = true;
            stageCoordinator.mSkipEvictingMainStageChildren = true;
        }
        SplitscreenEventLogger splitscreenEventLogger = stageCoordinator.mLogger;
        splitscreenEventLogger.mDragEnterPosition = i;
        splitscreenEventLogger.mEnterSessionId = instanceId;
        splitscreenEventLogger.mEnterReason = 2;
    }

    public void onInit() {
        StageCoordinator stageCoordinator;
        SplitScreenController$$ExternalSyntheticLambda0 splitScreenController$$ExternalSyntheticLambda0 = new SplitScreenController$$ExternalSyntheticLambda0();
        splitScreenController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        ShellCommandHandler shellCommandHandler = this.mShellCommandHandler;
        shellCommandHandler.addDumpCallback(splitScreenController$$ExternalSyntheticLambda0, this);
        shellCommandHandler.addCommandCallback("splitscreen", this.mSplitScreenShellCommandHandler, this);
        ShellController shellController = this.mShellController;
        shellController.addKeyguardChangeListener(this);
        SplitScreenController$$ExternalSyntheticLambda1 splitScreenController$$ExternalSyntheticLambda1 = new SplitScreenController$$ExternalSyntheticLambda1();
        splitScreenController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        shellController.addExternalInterface("com.android.wm.shell.splitscreen.ISplitScreen", splitScreenController$$ExternalSyntheticLambda1, this);
        int i = 1;
        int i2 = 0;
        if (this.mStageCoordinator == null) {
            Context context = this.mContext;
            Optional optional = this.mRecentTasksOptional;
            Optional optional2 = this.mWindowDecorViewModel;
            Optional optional3 = this.mDesktopTasksController;
            Optional optional4 = this.mDesktopUserRepositories;
            IActivityTaskManager iActivityTaskManager = this.mActivityTaskManager;
            Optional optional5 = this.mBubbleController;
            StageCoordinator stageCoordinator2 = new StageCoordinator();
            stageCoordinator2.mSideStagePosition = 1;
            stageCoordinator2.mListeners = new ArrayList();
            stageCoordinator2.mSelectListeners = new HashSet();
            stageCoordinator2.mPausingTasks = new ArrayList();
            stageCoordinator2.mTempRect1 = new Rect();
            stageCoordinator2.mTempRect2 = new Rect();
            stageCoordinator2.mShouldUpdateRecents = true;
            StageCoordinator$$ExternalSyntheticLambda7 stageCoordinator$$ExternalSyntheticLambda7 = new StageCoordinator$$ExternalSyntheticLambda7(0);
            stageCoordinator$$ExternalSyntheticLambda7.f$0 = stageCoordinator2;
            VarHandle.storeStoreFence();
            stageCoordinator2.mReEnableLaunchAdjacentOnRoot = stageCoordinator$$ExternalSyntheticLambda7;
            stageCoordinator2.mParentContainerCallbacks = stageCoordinator2.new AnonymousClass1();
            stageCoordinator2.mContext = context;
            stageCoordinator2.mDisplayId = 0;
            SyncTransactionQueue syncTransactionQueue = this.mSyncQueue;
            stageCoordinator2.mSyncQueue = syncTransactionQueue;
            ShellTaskOrganizer shellTaskOrganizer = this.mTaskOrganizer;
            stageCoordinator2.mTaskOrganizer = shellTaskOrganizer;
            stageCoordinator2.mLogger = new SplitscreenEventLogger();
            stageCoordinator2.mMainExecutor = this.mMainExecutor;
            Handler handler = this.mMainHandler;
            stageCoordinator2.mMainHandler = handler;
            stageCoordinator2.mRecentTasks = optional;
            stageCoordinator2.mLaunchAdjacentController = this.mLaunchAdjacentController;
            stageCoordinator2.mWindowDecorViewModel = optional2;
            SplitState splitState = this.mSplitState;
            stageCoordinator2.mSplitState = splitState;
            stageCoordinator2.mDesktopTasksController = optional3;
            stageCoordinator2.mDesktopUserRepositories = optional4;
            stageCoordinator2.mRootTDAOrganizer = this.mRootTDAOrganizer;
            stageCoordinator2.mDesktopState = this.mDesktopState;
            stageCoordinator2.mMSDLPlayer = this.mMSDLPlayer;
            stageCoordinator2.mBubbleController = optional5;
            DisplayManager displayManager = (DisplayManager) context.getSystemService(DisplayManager.class);
            Objects.requireNonNull(displayManager);
            stageCoordinator2.mSplitMultiDisplayHelper = new SplitMultiDisplayHelper(displayManager);
            shellTaskOrganizer.createRootTask(new TaskOrganizer.CreateRootTaskRequest().setName("SplitRoot").setDisplayId(0).setWindowingMode(1), stageCoordinator2);
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                stageCoordinator = stageCoordinator2;
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 1564738155237815538L, 0, null);
            } else {
                stageCoordinator = stageCoordinator2;
            }
            StageCoordinator stageCoordinator3 = stageCoordinator;
            IconProvider iconProvider = this.mIconProvider;
            stageCoordinator3.mMainStage = new StageTaskListener(shellTaskOrganizer, stageCoordinator3, syncTransactionQueue, iconProvider, optional2, 0, optional5);
            stageCoordinator3.mSideStage = new StageTaskListener(shellTaskOrganizer, stageCoordinator3, syncTransactionQueue, iconProvider, optional2, 1, optional5);
            Transitions transitions = this.mTransitions;
            stageCoordinator3.mTransitions = transitions;
            DisplayController displayController = this.mDisplayController;
            stageCoordinator3.mDisplayController = displayController;
            stageCoordinator3.mDisplayImeController = this.mDisplayImeController;
            stageCoordinator3.mDisplayInsetsController = this.mDisplayInsetsController;
            TransactionPool transactionPool = this.mTransactionPool;
            stageCoordinator3.mTransactionPool = transactionPool;
            DeviceStateManager deviceStateManager = (DeviceStateManager) context.getSystemService(DeviceStateManager.class);
            Executor executor = shellTaskOrganizer.getExecutor();
            StageCoordinator$$ExternalSyntheticLambda0 stageCoordinator$$ExternalSyntheticLambda0 = new StageCoordinator$$ExternalSyntheticLambda0(i);
            stageCoordinator$$ExternalSyntheticLambda0.f$0 = stageCoordinator3;
            VarHandle.storeStoreFence();
            deviceStateManager.registerCallback(executor, new DeviceStateManager.FoldStateListener(context, stageCoordinator$$ExternalSyntheticLambda0));
            StageCoordinator$$ExternalSyntheticLambda7 stageCoordinator$$ExternalSyntheticLambda72 = new StageCoordinator$$ExternalSyntheticLambda7(2);
            stageCoordinator$$ExternalSyntheticLambda72.f$0 = stageCoordinator3;
            VarHandle.storeStoreFence();
            stageCoordinator3.mSplitTransitions = new SplitScreenTransitions(transactionPool, transitions, stageCoordinator$$ExternalSyntheticLambda72, stageCoordinator3);
            displayController.addDisplayWindowListener(stageCoordinator3);
            displayController.addDisplayChangingController(stageCoordinator3);
            transitions.addHandler(stageCoordinator3);
            stageCoordinator3.mSplitUnsupportedToast = stageCoordinator3.createSplitUnsupportedToast();
            FoldLockSettingsObserver foldLockSettingsObserver = new FoldLockSettingsObserver(handler, context);
            stageCoordinator3.mFoldLockSettingsObserver = foldLockSettingsObserver;
            foldLockSettingsObserver.register();
            stageCoordinator3.mStatusBarHider = new SplitStatusBarHider(shellTaskOrganizer, splitState, this.mRootDisplayAreaOrganizer);
            stageCoordinator3.mSplitTransitionModifier = new SplitTransitionModifier();
            stageCoordinator3.mActivityTaskManager = iActivityTaskManager;
            VarHandle.storeStoreFence();
            this.mStageCoordinator = stageCoordinator3;
        }
        DragAndDropController dragAndDropController = this.mDragAndDropController;
        if (dragAndDropController != null) {
            dragAndDropController.mSplitScreen = this;
        }
        Optional optional6 = this.mWindowDecorViewModel;
        SplitScreenController$$ExternalSyntheticLambda2 splitScreenController$$ExternalSyntheticLambda2 = new SplitScreenController$$ExternalSyntheticLambda2(i2);
        splitScreenController$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        optional6.ifPresent(splitScreenController$$ExternalSyntheticLambda2);
        Optional optional7 = this.mDesktopTasksController;
        SplitScreenController$$ExternalSyntheticLambda2 splitScreenController$$ExternalSyntheticLambda22 = new SplitScreenController$$ExternalSyntheticLambda2(i);
        splitScreenController$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        optional7.ifPresent(splitScreenController$$ExternalSyntheticLambda22);
    }

    @Override // com.android.wm.shell.sysui.KeyguardChangeListener
    public final void onKeyguardVisibilityChanged(boolean z, boolean z2, boolean z3) {
        StageCoordinator stageCoordinator = this.mStageCoordinator;
        stageCoordinator.mKeyguardActive = z;
        if (stageCoordinator.mMainStage.mIsActive) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -468740076483298004L, 15, Boolean.valueOf(z), Boolean.valueOf(z2));
            }
            stageCoordinator.setDividerVisibility(null, !stageCoordinator.mKeyguardActive);
        }
    }

    public final void onPipExpandToSplit(WindowContainerTransaction windowContainerTransaction, ActivityManager.RunningTaskInfo runningTaskInfo) {
        StageCoordinator stageCoordinator = this.mStageCoordinator;
        stageCoordinator.getClass();
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 241889366381180208L, 0, String.valueOf(runningTaskInfo));
        }
        stageCoordinator.prepareEnterSplitScreen(windowContainerTransaction, runningTaskInfo, stageCoordinator.getActivateSplitPosition(runningTaskInfo), false);
        if (!stageCoordinator.isSplitScreenVisible() || stageCoordinator.mSplitRequest == null) {
            return;
        }
        (SplitScreenUtils.reverseSplitPosition(stageCoordinator.mSideStagePosition) == stageCoordinator.mSplitRequest.mActivatePosition ? stageCoordinator.mMainStage : stageCoordinator.mSideStage).evictOtherChildren(windowContainerTransaction, Set.of(Integer.valueOf(runningTaskInfo.taskId)));
    }

    public final void prepareEnterSplitScreen(WindowContainerTransaction windowContainerTransaction) {
        this.mStageCoordinator.prepareEnterSplitScreen(windowContainerTransaction, null, -1, false);
    }

    public final void prepareExitSplitScreen(int i, int i2, WindowContainerTransaction windowContainerTransaction) {
        this.mStageCoordinator.prepareExitSplitScreen(i, i2, windowContainerTransaction);
        this.mStageCoordinator.setDividerVisibility(null, false);
        this.mStageCoordinator.clearSplitPairedInRecents(i2);
    }

    public final void requestEnterSplitSelect(ActivityManager.RunningTaskInfo runningTaskInfo, int i, Rect rect, boolean z, WindowContainerTransaction windowContainerTransaction) {
        if (!z && windowContainerTransaction != null) {
            throw new IllegalArgumentException("Must be starting recents to include a wct");
        }
        this.mStageCoordinator.requestEnterSplitSelect(runningTaskInfo, i, rect, z, windowContainerTransaction);
    }

    @Override // com.android.wm.shell.draganddrop.SplitDragPolicy.Starter
    public final void startIntent(PendingIntent pendingIntent, int i, Intent intent, int i2, Bundle bundle, WindowContainerToken windowContainerToken, int i3) {
        startIntent(pendingIntent, i, intent, i2, bundle, windowContainerToken, null, false, i3);
    }

    @Override // com.android.wm.shell.draganddrop.SplitDragPolicy.Starter
    public final void startShortcut(String str, String str2, int i, Bundle bundle, UserHandle userHandle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        ActivityOptions activityOptionsFromBundle = ActivityOptions.fromBundle(bundle);
        int identifier = userHandle.getIdentifier();
        if (MultiInstanceHelper.samePackage(str, identifier, getUserId(SplitScreenUtils.reverseSplitPosition(i), null), getPackageName(SplitScreenUtils.reverseSplitPosition(i), null))) {
            LauncherApps launcherApps = this.mLauncherApps;
            LauncherApps.ShortcutQuery shortcutQuery = new LauncherApps.ShortcutQuery();
            shortcutQuery.setPackage(str);
            shortcutQuery.setShortcutIds(Arrays.asList(str2));
            shortcutQuery.setQueryFlags(1051);
            List<ShortcutInfo> shortcuts = launcherApps.getShortcuts(shortcutQuery, userHandle);
            ShortcutInfo shortcutInfo = (shortcuts == null || shortcuts.size() <= 0) ? null : shortcuts.get(0);
            if (!this.mMultiInstanceHelpher.supportsMultiInstanceSplit(identifier, shortcutInfo != null ? shortcutInfo.getActivity() : null)) {
                if (this.mStageCoordinator.isSplitScreenVisible()) {
                    this.mStageCoordinator.switchSplitPosition("startShortcut");
                    return;
                }
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[0]) {
                    ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 2175723388761225132L, 0, null);
                }
                Log.w("SplitScreenController", SplitScreenUtils.splitFailureMessage("startShortcut", "app package " + str + " does not support multi-instance"));
                Toast.makeText(this.mContext, R.string.dock_multi_instances_not_supported_text, 0).show();
                return;
            }
            activityOptionsFromBundle.setApplyMultipleTaskFlagForShortcut(true);
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 2564351321352908886L, 0, null);
            }
        }
        StageCoordinator stageCoordinator = this.mStageCoordinator;
        Bundle bundle2 = activityOptionsFromBundle.toBundle();
        stageCoordinator.getClass();
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -5167067216468757684L, 80, String.valueOf(str), String.valueOf(str2), Long.valueOf(i), Long.valueOf(userHandle.getIdentifier()));
        }
        StageCoordinator.AnonymousClass2 anonymousClass2 = stageCoordinator.new AnonymousClass2(!stageCoordinator.mMainStage.mIsActive, i);
        Bundle bundleResolveStartStage = stageCoordinator.resolveStartStage(-1, i, bundle2, null);
        RemoteAnimationAdapter remoteAnimationAdapter = new RemoteAnimationAdapter(anonymousClass2, 0L, 0L);
        ActivityOptions activityOptionsFromBundle2 = ActivityOptions.fromBundle(bundleResolveStartStage);
        activityOptionsFromBundle2.setApplyNoUserActionFlagForShortcut(true);
        activityOptionsFromBundle2.update(ActivityOptions.makeRemoteAnimation(remoteAnimationAdapter));
        try {
            ((LauncherApps) stageCoordinator.mContext.getSystemService(LauncherApps.class)).startShortcut(str, str2, null, activityOptionsFromBundle2.toBundle(), userHandle);
        } catch (ActivityNotFoundException e) {
            Slog.e("StageCoordinator", "Failed to launch shortcut", e);
        }
    }

    @Override // com.android.wm.shell.draganddrop.SplitDragPolicy.Starter
    public final void startTask(int i, final int i2, Bundle bundle, WindowContainerToken windowContainerToken) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_DRAG_AND_DROP_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_DRAG_AND_DROP, 3393513473091973382L, 0, null);
        }
        if (isTaskInSplitScreen$1(i) && this.mStageCoordinator.isSplitScreenVisible()) {
            return;
        }
        final int[] iArr = new int[1];
        IRemoteAnimationRunner.Stub stub = new IRemoteAnimationRunner.Stub() { // from class: com.android.wm.shell.splitscreen.SplitScreenController.1
            public final void onAnimationCancelled() {
                WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
                StageCoordinator stageCoordinator = SplitScreenController.this.mStageCoordinator;
                stageCoordinator.mMainStage.evictInvisibleChildren(windowContainerTransaction);
                stageCoordinator.mSideStage.evictInvisibleChildren(windowContainerTransaction);
                SplitScreenController.this.mSyncQueue.queue(windowContainerTransaction);
            }

            public final void onAnimationStart(int i3, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
                try {
                    iRemoteAnimationFinishedCallback.onAnimationFinished();
                } catch (RemoteException e) {
                    Slog.e("SplitScreenController", "Failed to invoke onAnimationFinished", e);
                }
                int i4 = iArr[0];
                if (i4 == 0 || i4 == 2) {
                    WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
                    StageCoordinator stageCoordinator = SplitScreenController.this.mStageCoordinator;
                    if (i2 == stageCoordinator.mSideStagePosition) {
                        stageCoordinator.mSideStage.evictNonOpeningChildren(remoteAnimationTargetArr, windowContainerTransaction);
                    } else {
                        stageCoordinator.mMainStage.evictNonOpeningChildren(remoteAnimationTargetArr, windowContainerTransaction);
                    }
                    SplitScreenController.this.mSyncQueue.queue(windowContainerTransaction);
                }
            }
        };
        Bundle bundleResolveStartStage = this.mStageCoordinator.resolveStartStage(-1, i2, bundle, null);
        RemoteAnimationAdapter remoteAnimationAdapter = new RemoteAnimationAdapter(stub, 0L, 0L);
        ActivityOptions activityOptionsFromBundle = ActivityOptions.fromBundle(bundleResolveStartStage);
        activityOptionsFromBundle.update(ActivityOptions.makeRemoteAnimation(remoteAnimationAdapter));
        try {
            iArr[0] = ActivityTaskManager.getService().startActivityFromRecents(i, activityOptionsFromBundle.toBundle());
        } catch (RemoteException e) {
            Slog.e("SplitScreenController", "Failed to launch task", e);
        }
    }

    public final void startIntent(PendingIntent pendingIntent, int i, Intent intent, int i2, Bundle bundle, WindowContainerToken windowContainerToken, WindowContainerTransaction windowContainerTransaction, boolean z, int i3) {
        ActivityManager.RecentTaskInfo recentTaskInfo;
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 7397366169021201346L, 68, String.valueOf(pendingIntent), Long.valueOf(i), String.valueOf(intent), Long.valueOf(i2));
        }
        Intent intent2 = intent == null ? new Intent() : intent;
        intent2.addFlags(LineageHardwareManager.FEATURE_PICTURE_ADJUSTMENT);
        String packageName = ComponentUtils.getPackageName(pendingIntent != null ? pendingIntent.getIntent() : null);
        String packageName2 = getPackageName(SplitScreenUtils.reverseSplitPosition(i2), windowContainerToken);
        int userId = getUserId(SplitScreenUtils.reverseSplitPosition(i2), windowContainerToken);
        ComponentName component = pendingIntent.getIntent().getComponent();
        if (z) {
            recentTaskInfo = null;
        } else {
            Optional optional = this.mRecentTasksOptional;
            SplitScreenController$$ExternalSyntheticLambda4 splitScreenController$$ExternalSyntheticLambda4 = new SplitScreenController$$ExternalSyntheticLambda4();
            splitScreenController$$ExternalSyntheticLambda4.f$0 = component;
            splitScreenController$$ExternalSyntheticLambda4.f$1 = i;
            splitScreenController$$ExternalSyntheticLambda4.f$2 = windowContainerToken;
            VarHandle.storeStoreFence();
            recentTaskInfo = (ActivityManager.RecentTaskInfo) optional.map(splitScreenController$$ExternalSyntheticLambda4).orElse(null);
        }
        if (recentTaskInfo != null) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 499723348482210341L, 0, String.valueOf(recentTaskInfo));
            }
            this.mStageCoordinator.startTask(recentTaskInfo.taskId, i2, bundle, windowContainerToken, i3);
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 4518717401423163906L, 0, null);
                return;
            }
            return;
        }
        if (MultiInstanceHelper.samePackage(packageName, i, userId, packageName2)) {
            Intent intent3 = pendingIntent.getIntent();
            if (!this.mMultiInstanceHelpher.supportsMultiInstanceSplit(i, intent3 != null ? intent3.getComponent() : null)) {
                if (this.mStageCoordinator.isSplitScreenVisible()) {
                    this.mStageCoordinator.switchSplitPosition("startIntent");
                    return;
                }
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[0]) {
                    ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 2175723388761225132L, 0, null);
                }
                Log.w("SplitScreenController", SplitScreenUtils.splitFailureMessage("startIntent", "app package " + packageName + " does not support multi-instance"));
                Toast.makeText(this.mContext, R.string.dock_multi_instances_not_supported_text, 0).show();
                return;
            }
            intent2.addFlags(134217728);
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 2564351321352908886L, 0, null);
            }
        }
        StageCoordinator stageCoordinator = this.mStageCoordinator;
        stageCoordinator.getClass();
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 5549206730724687003L, 4, String.valueOf(pendingIntent.getIntent()), Long.valueOf(i2));
        }
        Intent intent4 = pendingIntent.getIntent();
        StageCoordinator.SplitRequest splitRequest = new StageCoordinator.SplitRequest();
        splitRequest.mStartIntent = intent4;
        splitRequest.mActivatePosition = i2;
        stageCoordinator.mSplitRequest = splitRequest;
        WindowContainerTransaction windowContainerTransaction2 = new WindowContainerTransaction();
        if (windowContainerTransaction != null) {
            windowContainerTransaction2.merge(windowContainerTransaction, true);
        }
        Bundle bundleResolveStartStage = stageCoordinator.resolveStartStage(-1, i2, bundle, null);
        if (windowContainerToken != null) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 1580296436628468854L, 0, null);
            }
            windowContainerTransaction2.reorder(windowContainerToken, false);
        }
        windowContainerTransaction2.sendPendingIntent(pendingIntent, intent2, bundleResolveStartStage);
        DefaultMixedHandler defaultMixedHandler = stageCoordinator.mMixedHandler;
        if (defaultMixedHandler != null && defaultMixedHandler.isIntentInPip(pendingIntent)) {
            stageCoordinator.mTaskOrganizer.applyTransaction(windowContainerTransaction2);
            return;
        }
        if (!stageCoordinator.isSplitScreenVisible()) {
            stageCoordinator.mSkipEvictingMainStageChildren = true;
            stageCoordinator.setDividerVisibility(null, false);
        }
        int i4 = stageCoordinator.mMainStage.mIsActive ? 1005 : 1004;
        boolean zShouldPlayResizeAnimation = stageCoordinator.shouldPlayResizeAnimation(i2);
        stageCoordinator.prepareEnterSplitScreen(windowContainerTransaction2, null, i2, zShouldPlayResizeAnimation);
        stageCoordinator.mSplitTransitions.startEnterTransition(windowContainerTransaction2, null, stageCoordinator, i4, zShouldPlayResizeAnimation, stageCoordinator.mIsDropEnteringSplitVisible ? stageCoordinator.mSplitLayout.calculateCurrentSnapPosition() : 1);
    }

    public final void startTask(int i, int i2, Bundle bundle, WindowContainerToken windowContainerToken, int i3) {
        this.mStageCoordinator.startTask(i, i2, bundle, null, -1);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ISplitScreenImpl extends Binder implements ExternalInterfaceBinder, IInterface {
        public SplitScreenController mController;
        public SingleInstanceRemoteListener mListener;
        public SingleInstanceRemoteListener mSelectListener;
        public AnonymousClass1 mSplitScreenListener;
        public AnonymousClass2 mSplitSelectListener;

        /* JADX INFO: renamed from: com.android.wm.shell.splitscreen.SplitScreenController$ISplitScreenImpl$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements SplitScreen.SplitScreenListener {
            public /* synthetic */ ISplitScreenImpl this$0;

            @Override // com.android.wm.shell.splitscreen.SplitScreen.SplitScreenListener
            public final void onStagePositionChanged(int i, int i2) {
                SingleInstanceRemoteListener singleInstanceRemoteListener = this.this$0.mListener;
                SplitScreenController$ISplitScreenImpl$1$$ExternalSyntheticLambda0 splitScreenController$ISplitScreenImpl$1$$ExternalSyntheticLambda0 = new SplitScreenController$ISplitScreenImpl$1$$ExternalSyntheticLambda0();
                splitScreenController$ISplitScreenImpl$1$$ExternalSyntheticLambda0.f$0 = i;
                splitScreenController$ISplitScreenImpl$1$$ExternalSyntheticLambda0.f$1 = i2;
                VarHandle.storeStoreFence();
                singleInstanceRemoteListener.call(splitScreenController$ISplitScreenImpl$1$$ExternalSyntheticLambda0);
            }

            @Override // com.android.wm.shell.splitscreen.SplitScreen.SplitScreenListener
            public final void onTaskStageChanged(int i, int i2, boolean z) {
                SingleInstanceRemoteListener singleInstanceRemoteListener = this.this$0.mListener;
                SplitScreenController$ISplitScreenImpl$1$$ExternalSyntheticLambda1 splitScreenController$ISplitScreenImpl$1$$ExternalSyntheticLambda1 = new SplitScreenController$ISplitScreenImpl$1$$ExternalSyntheticLambda1();
                splitScreenController$ISplitScreenImpl$1$$ExternalSyntheticLambda1.f$0 = i;
                splitScreenController$ISplitScreenImpl$1$$ExternalSyntheticLambda1.f$1 = i2;
                splitScreenController$ISplitScreenImpl$1$$ExternalSyntheticLambda1.f$2 = z;
                VarHandle.storeStoreFence();
                singleInstanceRemoteListener.call(splitScreenController$ISplitScreenImpl$1$$ExternalSyntheticLambda1);
            }
        }

        /* JADX INFO: renamed from: com.android.wm.shell.splitscreen.SplitScreenController$ISplitScreenImpl$2, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass2 {
            public /* synthetic */ ISplitScreenImpl this$0;
        }

        @Override // com.android.wm.shell.common.ExternalInterfaceBinder
        public final void invalidate() {
            this.mController = null;
            this.mListener.unregister();
            this.mSelectListener.unregister();
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            IInterface iInterfaceQueryLocalInterface;
            IInterface iInterfaceQueryLocalInterface2;
            int i3 = 1;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface("com.android.wm.shell.splitscreen.ISplitScreen");
            }
            if (i == 1598968902) {
                parcel2.writeString("com.android.wm.shell.splitscreen.ISplitScreen");
                return true;
            }
            ISplitScreenListener$Stub$Proxy iSplitScreenListener$Stub$Proxy = null;
            ISplitSelectListener$Stub$Proxy iSplitSelectListener$Stub$Proxy = null;
            int i4 = 0;
            if (i == 2) {
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder.queryLocalInterface("com.android.wm.shell.splitscreen.ISplitScreenListener");
                    if (iInterfaceQueryLocalInterface3 == null || !(iInterfaceQueryLocalInterface3 instanceof ISplitScreenListener$Stub$Proxy)) {
                        iSplitScreenListener$Stub$Proxy = new ISplitScreenListener$Stub$Proxy();
                        iSplitScreenListener$Stub$Proxy.mRemote = strongBinder;
                    } else {
                        iSplitScreenListener$Stub$Proxy = (ISplitScreenListener$Stub$Proxy) iInterfaceQueryLocalInterface3;
                    }
                }
                parcel.enforceNoDataAvail();
                SplitScreenController splitScreenController = this.mController;
                SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda1 splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda1 = new SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda1(i3);
                splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda1.f$0 = this;
                splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda1.f$1 = iSplitScreenListener$Stub$Proxy;
                VarHandle.storeStoreFence();
                ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(splitScreenController, "registerSplitScreenListener", splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda1, false);
                return true;
            }
            if (i == 3) {
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null && (iInterfaceQueryLocalInterface = strongBinder2.queryLocalInterface("com.android.wm.shell.splitscreen.ISplitScreenListener")) != null && (iInterfaceQueryLocalInterface instanceof ISplitScreenListener$Stub$Proxy)) {
                }
                parcel.enforceNoDataAvail();
                SplitScreenController splitScreenController2 = this.mController;
                SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda3 splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda3 = new SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda3(4);
                splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda3.f$0 = this;
                VarHandle.storeStoreFence();
                ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(splitScreenController2, "unregisterSplitScreenListener", splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda3, false);
                return true;
            }
            if (i == 17) {
                PendingIntent pendingIntent = (PendingIntent) parcel.readTypedObject(PendingIntent.CREATOR);
                int i5 = parcel.readInt();
                Parcelable.Creator creator = Bundle.CREATOR;
                Bundle bundle = (Bundle) parcel.readTypedObject(creator);
                int i6 = parcel.readInt();
                Bundle bundle2 = (Bundle) parcel.readTypedObject(creator);
                int i7 = parcel.readInt();
                int i8 = parcel.readInt();
                RemoteTransition remoteTransition = (RemoteTransition) parcel.readTypedObject(RemoteTransition.CREATOR);
                InstanceId instanceId = (InstanceId) parcel.readTypedObject(InstanceId.CREATOR);
                parcel.enforceNoDataAvail();
                SplitScreenController splitScreenController3 = this.mController;
                SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda17 splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda17 = new SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda17();
                splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda17.f$0 = pendingIntent;
                splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda17.f$1 = i5;
                splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda17.f$2 = bundle;
                splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda17.f$3 = i6;
                splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda17.f$4 = bundle2;
                splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda17.f$5 = i7;
                splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda17.f$6 = i8;
                splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda17.f$7 = remoteTransition;
                splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda17.f$8 = instanceId;
                VarHandle.storeStoreFence();
                ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(splitScreenController3, "startIntentAndTask", splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda17, false);
                return true;
            }
            if (i == 18) {
                ShortcutInfo shortcutInfo = (ShortcutInfo) parcel.readTypedObject(ShortcutInfo.CREATOR);
                Parcelable.Creator creator2 = Bundle.CREATOR;
                Bundle bundle3 = (Bundle) parcel.readTypedObject(creator2);
                int i9 = parcel.readInt();
                Bundle bundle4 = (Bundle) parcel.readTypedObject(creator2);
                int i10 = parcel.readInt();
                int i11 = parcel.readInt();
                RemoteTransition remoteTransition2 = (RemoteTransition) parcel.readTypedObject(RemoteTransition.CREATOR);
                InstanceId instanceId2 = (InstanceId) parcel.readTypedObject(InstanceId.CREATOR);
                parcel.enforceNoDataAvail();
                SplitScreenController splitScreenController4 = this.mController;
                SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda7 splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda7 = new SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda7();
                splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda7.f$0 = shortcutInfo;
                splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda7.f$1 = bundle3;
                splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda7.f$2 = i9;
                splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda7.f$3 = bundle4;
                splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda7.f$4 = i10;
                splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda7.f$5 = i11;
                splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda7.f$6 = remoteTransition2;
                splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda7.f$7 = instanceId2;
                VarHandle.storeStoreFence();
                ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(splitScreenController4, "startShortcutAndTask", splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda7, false);
                return true;
            }
            switch (i) {
                case 6:
                    int i12 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    SplitScreenController splitScreenController5 = this.mController;
                    SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda10 splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda10 = new SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda10();
                    splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda10.f$0 = i12;
                    VarHandle.storeStoreFence();
                    ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(splitScreenController5, "exitSplitScreen", splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda10, false);
                    return true;
                case 7:
                    boolean z = parcel.readBoolean();
                    parcel.enforceNoDataAvail();
                    SplitScreenController splitScreenController6 = this.mController;
                    SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda9 splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda9 = new SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda9();
                    splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda9.f$0 = z;
                    VarHandle.storeStoreFence();
                    ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(splitScreenController6, "exitSplitScreenOnHide", splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda9, false);
                    return true;
                case 8:
                    int i13 = parcel.readInt();
                    int i14 = parcel.readInt();
                    Bundle bundle5 = (Bundle) parcel.readTypedObject(Bundle.CREATOR);
                    parcel.enforceNoDataAvail();
                    SplitScreenController splitScreenController7 = this.mController;
                    SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda15 splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda15 = new SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda15();
                    splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda15.f$0 = i13;
                    splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda15.f$1 = i14;
                    splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda15.f$2 = bundle5;
                    VarHandle.storeStoreFence();
                    ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(splitScreenController7, "startTask", splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda15, false);
                    return true;
                case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                    String string = parcel.readString();
                    String string2 = parcel.readString();
                    int i15 = parcel.readInt();
                    Bundle bundle6 = (Bundle) parcel.readTypedObject(Bundle.CREATOR);
                    UserHandle userHandle = (UserHandle) parcel.readTypedObject(UserHandle.CREATOR);
                    InstanceId instanceId3 = (InstanceId) parcel.readTypedObject(InstanceId.CREATOR);
                    parcel.enforceNoDataAvail();
                    SplitScreenController splitScreenController8 = this.mController;
                    SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda16 splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda16 = new SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda16();
                    splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda16.f$0 = string;
                    splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda16.f$1 = string2;
                    splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda16.f$2 = i15;
                    splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda16.f$3 = bundle6;
                    splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda16.f$4 = userHandle;
                    splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda16.f$5 = instanceId3;
                    VarHandle.storeStoreFence();
                    ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(splitScreenController8, "startShortcut", splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda16, false);
                    return true;
                case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                    PendingIntent pendingIntent2 = (PendingIntent) parcel.readTypedObject(PendingIntent.CREATOR);
                    int i16 = parcel.readInt();
                    Intent intent = (Intent) parcel.readTypedObject(Intent.CREATOR);
                    int i17 = parcel.readInt();
                    Bundle bundle7 = (Bundle) parcel.readTypedObject(Bundle.CREATOR);
                    InstanceId instanceId4 = (InstanceId) parcel.readTypedObject(InstanceId.CREATOR);
                    parcel.enforceNoDataAvail();
                    SplitScreenController splitScreenController9 = this.mController;
                    SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda2 splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda2 = new SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda2();
                    splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda2.f$0 = pendingIntent2;
                    splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda2.f$1 = i16;
                    splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda2.f$2 = intent;
                    splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda2.f$3 = i17;
                    splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda2.f$4 = bundle7;
                    splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda2.f$5 = instanceId4;
                    VarHandle.storeStoreFence();
                    ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(splitScreenController9, "startIntent", splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda2, false);
                    return true;
                case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                    int i18 = parcel.readInt();
                    Parcelable.Creator creator3 = Bundle.CREATOR;
                    Bundle bundle8 = (Bundle) parcel.readTypedObject(creator3);
                    int i19 = parcel.readInt();
                    Bundle bundle9 = (Bundle) parcel.readTypedObject(creator3);
                    int i20 = parcel.readInt();
                    int i21 = parcel.readInt();
                    RemoteTransition remoteTransition3 = (RemoteTransition) parcel.readTypedObject(RemoteTransition.CREATOR);
                    InstanceId instanceId5 = (InstanceId) parcel.readTypedObject(InstanceId.CREATOR);
                    parcel.enforceNoDataAvail();
                    SplitScreenController splitScreenController10 = this.mController;
                    SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda8 splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda8 = new SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda8();
                    splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda8.f$0 = i18;
                    splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda8.f$1 = bundle8;
                    splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda8.f$2 = i19;
                    splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda8.f$3 = bundle9;
                    splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda8.f$4 = i20;
                    splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda8.f$5 = i21;
                    splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda8.f$6 = remoteTransition3;
                    splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda8.f$7 = instanceId5;
                    VarHandle.storeStoreFence();
                    ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(splitScreenController10, "startTasks", splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda8, false);
                    return true;
                default:
                    switch (i) {
                        case 20:
                            Parcelable.Creator creator4 = PendingIntent.CREATOR;
                            PendingIntent pendingIntent3 = (PendingIntent) parcel.readTypedObject(creator4);
                            int i22 = parcel.readInt();
                            Parcelable.Creator creator5 = ShortcutInfo.CREATOR;
                            ShortcutInfo shortcutInfo2 = (ShortcutInfo) parcel.readTypedObject(creator5);
                            Parcelable.Creator creator6 = Bundle.CREATOR;
                            Bundle bundle10 = (Bundle) parcel.readTypedObject(creator6);
                            PendingIntent pendingIntent4 = (PendingIntent) parcel.readTypedObject(creator4);
                            int i23 = parcel.readInt();
                            ShortcutInfo shortcutInfo3 = (ShortcutInfo) parcel.readTypedObject(creator5);
                            Bundle bundle11 = (Bundle) parcel.readTypedObject(creator6);
                            int i24 = parcel.readInt();
                            int i25 = parcel.readInt();
                            RemoteTransition remoteTransition4 = (RemoteTransition) parcel.readTypedObject(RemoteTransition.CREATOR);
                            InstanceId instanceId6 = (InstanceId) parcel.readTypedObject(InstanceId.CREATOR);
                            parcel.enforceNoDataAvail();
                            SplitScreenController splitScreenController11 = this.mController;
                            SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda13 splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda13 = new SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda13();
                            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda13.f$0 = pendingIntent3;
                            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda13.f$1 = i22;
                            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda13.f$2 = shortcutInfo2;
                            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda13.f$3 = bundle10;
                            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda13.f$4 = pendingIntent4;
                            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda13.f$5 = i23;
                            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda13.f$6 = shortcutInfo3;
                            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda13.f$7 = bundle11;
                            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda13.f$8 = i24;
                            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda13.f$9 = i25;
                            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda13.f$10 = remoteTransition4;
                            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda13.f$11 = instanceId6;
                            VarHandle.storeStoreFence();
                            ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(splitScreenController11, "startIntents", splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda13, false);
                            return true;
                        case 21:
                            IBinder strongBinder3 = parcel.readStrongBinder();
                            if (strongBinder3 != null) {
                                IInterface iInterfaceQueryLocalInterface4 = strongBinder3.queryLocalInterface("com.android.wm.shell.splitscreen.ISplitSelectListener");
                                if (iInterfaceQueryLocalInterface4 == null || !(iInterfaceQueryLocalInterface4 instanceof ISplitSelectListener$Stub$Proxy)) {
                                    iSplitSelectListener$Stub$Proxy = new ISplitSelectListener$Stub$Proxy();
                                    iSplitSelectListener$Stub$Proxy.mRemote = strongBinder3;
                                } else {
                                    iSplitSelectListener$Stub$Proxy = (ISplitSelectListener$Stub$Proxy) iInterfaceQueryLocalInterface4;
                                }
                            }
                            parcel.enforceNoDataAvail();
                            SplitScreenController splitScreenController12 = this.mController;
                            SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda1 splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda12 = new SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda1(i4);
                            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda12.f$0 = this;
                            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda12.f$1 = iSplitSelectListener$Stub$Proxy;
                            VarHandle.storeStoreFence();
                            ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(splitScreenController12, "registerSplitSelectListener", splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda12, false);
                            return true;
                        case 22:
                            IBinder strongBinder4 = parcel.readStrongBinder();
                            if (strongBinder4 != null && (iInterfaceQueryLocalInterface2 = strongBinder4.queryLocalInterface("com.android.wm.shell.splitscreen.ISplitSelectListener")) != null && (iInterfaceQueryLocalInterface2 instanceof ISplitSelectListener$Stub$Proxy)) {
                            }
                            parcel.enforceNoDataAvail();
                            SplitScreenController splitScreenController13 = this.mController;
                            SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda3 splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda32 = new SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda3(5);
                            splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda32.f$0 = this;
                            VarHandle.storeStoreFence();
                            ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(splitScreenController13, "unregisterSplitSelectListener", splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda32, false);
                            return true;
                        case 23:
                            ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(this.mController, "switchSplitPosition", new SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda11(), false);
                            return true;
                        default:
                            return super.onTransact(i, parcel, parcel2, i2);
                    }
            }
        }

        @Override // com.android.wm.shell.common.ExternalInterfaceBinder, android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }
    }
}
