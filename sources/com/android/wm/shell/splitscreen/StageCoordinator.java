package com.android.wm.shell.splitscreen;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.app.IActivityTaskManager;
import android.app.TaskInfo;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.os.Bundle;
import android.os.Debug;
import android.os.Handler;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.ArrayMap;
import android.util.IntArray;
import android.util.Log;
import android.util.Slog;
import android.view.Choreographer;
import android.view.IRemoteAnimationFinishedCallback;
import android.view.IRemoteAnimationRunner;
import android.view.InsetsState;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import android.widget.Toast;
import android.window.DesktopExperienceFlags;
import android.window.DisplayAreaInfo;
import android.window.RemoteTransition;
import android.window.TransitionInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextUndoManager$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor$$ExternalSyntheticOutline0;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.logging.InstanceId;
import com.android.internal.policy.FoldLockSettingsObserver;
import com.android.internal.protolog.ProtoLog;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.internal.util.FrameworkStatsLog;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.systemui.wmshell.WMShell;
import com.android.wm.shell.R;
import com.android.wm.shell.RootDisplayAreaOrganizer;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.back.BackAnimationController$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.ComponentUtils;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayImeController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.LaunchAdjacentController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SingleInstanceRemoteListener;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.common.split.DividerView;
import com.android.wm.shell.common.split.FlexHybridParallaxSpec;
import com.android.wm.shell.common.split.ResizingEffectPolicy;
import com.android.wm.shell.common.split.SplitDecorManager;
import com.android.wm.shell.common.split.SplitLayout;
import com.android.wm.shell.common.split.SplitScreenUtils;
import com.android.wm.shell.common.split.SplitState;
import com.android.wm.shell.common.split.SplitWindowManager;
import com.android.wm.shell.common.split.TouchInterceptLayer;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.pip.PipTaskOrganizer$$ExternalSyntheticLambda4;
import com.android.wm.shell.pip.PipTransitionController;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.recents.RecentTasksController;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.shared.split.SplitScreenConstants;
import com.android.wm.shell.splitscreen.SplitMultiDisplayHelper;
import com.android.wm.shell.splitscreen.SplitScreen;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.splitscreen.SplitScreenTransitions;
import com.android.wm.shell.transition.DefaultMixedHandler;
import com.android.wm.shell.transition.OneShotRemoteHandler;
import com.android.wm.shell.transition.Transitions;
import com.google.android.msdl.domain.MSDLPlayer;
import dalvik.annotation.optimization.NeverCompile;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class StageCoordinator extends StageCoordinatorAbstract {
    public IActivityTaskManager mActivityTaskManager;
    public boolean mBreakOnNextWake;
    public Optional mBubbleController;
    public Context mContext;
    public DesktopState mDesktopState;
    public Optional mDesktopTasksController;
    public Optional mDesktopUserRepositories;
    public DisplayController mDisplayController;
    public int mDisplayId;
    public DisplayImeController mDisplayImeController;
    public DisplayInsetsController mDisplayInsetsController;
    public ValueAnimator mDividerFadeInAnimator;
    public boolean mDividerVisible;
    public boolean mExitSplitScreenOnHide;
    public FoldLockSettingsObserver mFoldLockSettingsObserver;
    public boolean mIsDropEnteringSplitInvisible;
    public boolean mIsDropEnteringSplitVisible;
    public boolean mIsExiting;
    public boolean mIsRootTranslucent;
    public boolean mKeyguardActive;
    public int mLastActiveStage;
    public LaunchAdjacentController mLaunchAdjacentController;
    public SplitscreenEventLogger mLogger;
    public MSDLPlayer mMSDLPlayer;
    public ShellExecutor mMainExecutor;
    public Handler mMainHandler;
    public StageTaskListener mMainStage;
    public DefaultMixedHandler mMixedHandler;
    public AnonymousClass1 mParentContainerCallbacks;
    public Runnable mReEnableLaunchAdjacentOnRoot;
    public Optional mRecentTasks;
    public RootTaskDisplayAreaOrganizer mRootTDAOrganizer;
    public boolean mShowDecorImmediately;
    public StageTaskListener mSideStage;
    public boolean mSkipEvictingMainStageChildren;
    public WMShell.AnonymousClass10 mSplitInvocationListener;
    public Executor mSplitInvocationListenerExecutor;
    public SplitLayout mSplitLayout;
    public SplitMultiDisplayHelper mSplitMultiDisplayHelper;
    public SplitRequest mSplitRequest;
    public SplitState mSplitState;
    public SplitTransitionModifier mSplitTransitionModifier;
    public SplitScreenTransitions mSplitTransitions;
    public Toast mSplitUnsupportedToast;
    public SplitStatusBarHider mStatusBarHider;
    public SyncTransactionQueue mSyncQueue;
    public ShellTaskOrganizer mTaskOrganizer;
    public TransactionPool mTransactionPool;
    public Transitions mTransitions;
    public Optional mWindowDecorViewModel;
    public int mSideStagePosition = 1;
    public List mListeners = new ArrayList();
    public Set mSelectListeners = new HashSet();
    public ArrayList mPausingTasks = new ArrayList();
    public Rect mTempRect1 = new Rect();
    public Rect mTempRect2 = new Rect();
    public boolean mShouldUpdateRecents = true;

    /* JADX INFO: renamed from: com.android.wm.shell.splitscreen.StageCoordinator$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 {
        public AnonymousClass1() {
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.splitscreen.StageCoordinator$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 extends IRemoteAnimationRunner.Stub {
        public final /* synthetic */ boolean val$isEnteringSplit;
        public final /* synthetic */ int val$position;

        public AnonymousClass2(boolean z, int i) {
            this.val$isEnteringSplit = z;
            this.val$position = i;
        }

        public final void onAnimationCancelled() {
            if (this.val$isEnteringSplit) {
                ShellExecutor shellExecutor = StageCoordinator.this.mMainExecutor;
                StageCoordinator$2$$ExternalSyntheticLambda0 stageCoordinator$2$$ExternalSyntheticLambda0 = new StageCoordinator$2$$ExternalSyntheticLambda0(0);
                stageCoordinator$2$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor).execute(stageCoordinator$2$$ExternalSyntheticLambda0);
            }
        }

        public final void onAnimationStart(int i, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
            if (this.val$isEnteringSplit && StageCoordinator.this.mSideStage.mChildrenTaskInfo.size() == 0) {
                ShellExecutor shellExecutor = StageCoordinator.this.mMainExecutor;
                StageCoordinator$2$$ExternalSyntheticLambda0 stageCoordinator$2$$ExternalSyntheticLambda0 = new StageCoordinator$2$$ExternalSyntheticLambda0(1);
                stageCoordinator$2$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor).execute(stageCoordinator$2$$ExternalSyntheticLambda0);
                Log.w("StageCoordinator", SplitScreenUtils.splitFailureMessage("startShortcut", "side stage was not populated"));
                StageCoordinator.this.handleUnsupportedSplitStart();
            }
            if (iRemoteAnimationFinishedCallback != null) {
                try {
                    iRemoteAnimationFinishedCallback.onAnimationFinished();
                } catch (RemoteException e) {
                    Slog.e("StageCoordinator", "Error finishing legacy transition: ", e);
                }
            }
            if (this.val$isEnteringSplit || remoteAnimationTargetArr == null) {
                return;
            }
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            StageCoordinator stageCoordinator = StageCoordinator.this;
            if (this.val$position == stageCoordinator.mSideStagePosition) {
                stageCoordinator.mSideStage.evictNonOpeningChildren(remoteAnimationTargetArr, windowContainerTransaction);
            } else {
                stageCoordinator.mMainStage.evictNonOpeningChildren(remoteAnimationTargetArr, windowContainerTransaction);
            }
            StageCoordinator.this.mSyncQueue.queue(windowContainerTransaction);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SplitRequest {
        public int mActivatePosition;
        public int mActivateTaskId;
        public Intent mStartIntent;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class StageChangeRecord {
        public ArrayMap mChanges;
        public boolean mContainShowFullscreenChange;

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class StageChange {
            public IntArray mAddedTaskId;
            public IntArray mRemovedTaskId;
            public StageTaskListener mStageTaskListener;
        }

        public final void addRecord(StageTaskListener stageTaskListener, boolean z, int i) {
            StageChange stageChange;
            if (this.mChanges.containsKey(stageTaskListener)) {
                stageChange = (StageChange) this.mChanges.get(stageTaskListener);
            } else {
                stageChange = new StageChange();
                stageChange.mAddedTaskId = new IntArray();
                stageChange.mRemovedTaskId = new IntArray();
                stageChange.mStageTaskListener = stageTaskListener;
                VarHandle.storeStoreFence();
                this.mChanges.put(stageTaskListener, stageChange);
            }
            if (z) {
                stageChange.mAddedTaskId.add(i);
            } else {
                stageChange.mRemovedTaskId.add(i);
            }
        }
    }

    public StageCoordinator(Context context, int i, SyncTransactionQueue syncTransactionQueue, ShellTaskOrganizer shellTaskOrganizer, StageTaskListener stageTaskListener, StageTaskListener stageTaskListener2, DisplayController displayController, DisplayImeController displayImeController, DisplayInsetsController displayInsetsController, SplitLayout splitLayout, Transitions transitions, TransactionPool transactionPool, ShellExecutor shellExecutor, Handler handler, Optional optional, LaunchAdjacentController launchAdjacentController, Optional optional2, SplitState splitState, Optional optional3, Optional optional4, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, RootDisplayAreaOrganizer rootDisplayAreaOrganizer, DesktopState desktopState, IActivityTaskManager iActivityTaskManager, MSDLPlayer mSDLPlayer, Optional optional5) {
        StageCoordinator$$ExternalSyntheticLambda7 stageCoordinator$$ExternalSyntheticLambda7 = new StageCoordinator$$ExternalSyntheticLambda7(0);
        stageCoordinator$$ExternalSyntheticLambda7.f$0 = this;
        VarHandle.storeStoreFence();
        this.mReEnableLaunchAdjacentOnRoot = stageCoordinator$$ExternalSyntheticLambda7;
        this.mParentContainerCallbacks = new AnonymousClass1();
        this.mContext = context;
        this.mDisplayId = i;
        this.mSyncQueue = syncTransactionQueue;
        this.mTaskOrganizer = shellTaskOrganizer;
        this.mMainStage = stageTaskListener;
        this.mSideStage = stageTaskListener2;
        this.mTransitions = transitions;
        this.mDisplayController = displayController;
        this.mDisplayImeController = displayImeController;
        this.mDisplayInsetsController = displayInsetsController;
        this.mTransactionPool = transactionPool;
        this.mSplitLayout = splitLayout;
        this.mActivityTaskManager = iActivityTaskManager;
        StageCoordinator$$ExternalSyntheticLambda7 stageCoordinator$$ExternalSyntheticLambda72 = new StageCoordinator$$ExternalSyntheticLambda7(2);
        stageCoordinator$$ExternalSyntheticLambda72.f$0 = this;
        VarHandle.storeStoreFence();
        this.mSplitTransitions = new SplitScreenTransitions(transactionPool, transitions, stageCoordinator$$ExternalSyntheticLambda72, this);
        this.mLogger = new SplitscreenEventLogger();
        this.mMainExecutor = shellExecutor;
        this.mMainHandler = handler;
        this.mRecentTasks = optional;
        this.mLaunchAdjacentController = launchAdjacentController;
        this.mWindowDecorViewModel = optional2;
        this.mSplitState = splitState;
        this.mDesktopTasksController = optional3;
        this.mDesktopUserRepositories = optional4;
        this.mRootTDAOrganizer = rootTaskDisplayAreaOrganizer;
        this.mDesktopState = desktopState;
        this.mMSDLPlayer = mSDLPlayer;
        this.mBubbleController = optional5;
        displayController.addDisplayWindowListener(this);
        transitions.addHandler(this);
        this.mSplitUnsupportedToast = createSplitUnsupportedToast();
        FoldLockSettingsObserver foldLockSettingsObserver = new FoldLockSettingsObserver(context.getMainThreadHandler(), context);
        this.mFoldLockSettingsObserver = foldLockSettingsObserver;
        foldLockSettingsObserver.register();
        DisplayManager displayManager = (DisplayManager) context.getSystemService(DisplayManager.class);
        Objects.requireNonNull(displayManager);
        this.mSplitMultiDisplayHelper = new SplitMultiDisplayHelper(displayManager);
        this.mStatusBarHider = new SplitStatusBarHider(shellTaskOrganizer, splitState, rootDisplayAreaOrganizer);
        this.mSplitTransitionModifier = new SplitTransitionModifier();
    }

    public static boolean shouldBreakPairedTaskInRecents(int i) {
        return i == 0 || i == 1 || i == 2 || i == 3 || i == 4 || i == 8 || i == 9 || i == 11 || i == 12;
    }

    public final void addActivityOptions(Bundle bundle, StageTaskListener stageTaskListener) {
        ActivityOptions activityOptionsFromBundle = ActivityOptions.fromBundle(bundle);
        int i = 0;
        if (stageTaskListener != null) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -1218188467398233829L, 0, SplitScreen.stageTypeToString(stageTaskListener.mId));
            }
            activityOptionsFromBundle.setLaunchRootTask(stageTaskListener.mRootTaskInfo.token);
        }
        activityOptionsFromBundle.setPendingIntentBackgroundActivityStartMode(3);
        activityOptionsFromBundle.setDisallowEnterPictureInPictureWhileLaunching(true);
        Optional optional = this.mBubbleController;
        StageCoordinator$$ExternalSyntheticLambda6 stageCoordinator$$ExternalSyntheticLambda6 = new StageCoordinator$$ExternalSyntheticLambda6(i);
        stageCoordinator$$ExternalSyntheticLambda6.f$0 = activityOptionsFromBundle;
        VarHandle.storeStoreFence();
        optional.ifPresent(stageCoordinator$$ExternalSyntheticLambda6);
        bundle.putAll(activityOptionsFromBundle.toBundle());
    }

    public final void addAllDimLayersToTransition(TransitionInfo transitionInfo, boolean z) {
        SplitTransitionModifier splitTransitionModifier = this.mSplitTransitionModifier;
        TransactionPool transactionPool = this.mTransactionPool;
        SplitState splitState = this.mSplitState;
        if (splitState.currentStateHasOffscreenApps()) {
            SurfaceControl.Transaction transactionAcquire = transactionPool.acquire();
            int i = splitState.mState;
            if (i == 4) {
                StageTaskListener topLeftStage = getTopLeftStage();
                Rect topLeftBounds = this.mSplitLayout.getTopLeftBounds();
                splitTransitionModifier.getClass();
                SplitTransitionModifier.addDimLayerToTransition(transitionInfo, z, topLeftStage, topLeftBounds, transactionAcquire);
            } else if (i == 3) {
                StageTaskListener bottomRightStage = getBottomRightStage();
                Rect bottomRightBounds = this.mSplitLayout.getBottomRightBounds();
                splitTransitionModifier.getClass();
                SplitTransitionModifier.addDimLayerToTransition(transitionInfo, z, bottomRightStage, bottomRightBounds, transactionAcquire);
            }
            transactionAcquire.apply();
            transactionPool.release(transactionAcquire);
        }
    }

    public final void addDividerBarToTransition(TransitionInfo transitionInfo, boolean z) {
        SurfaceControl dividerLeash = this.mSplitLayout.getDividerLeash();
        if (dividerLeash == null || !dividerLeash.isValid()) {
            Slog.w("StageCoordinator", "addDividerBarToTransition but leash was released or not be created");
            return;
        }
        TransitionInfo.Change change = new TransitionInfo.Change((WindowContainerToken) null, new SurfaceControl(dividerLeash, "addDividerBarToTransition"));
        SplitLayout splitLayout = this.mSplitLayout;
        Rect rect = this.mTempRect1;
        rect.set(splitLayout.mDividerBounds);
        Rect rect2 = splitLayout.mRootBounds;
        rect.offset(-rect2.left, -rect2.top);
        change.setParent(this.mSplitMultiDisplayHelper.getDisplayRootTaskInfo().token);
        change.setStartAbsBounds(this.mTempRect1);
        change.setEndAbsBounds(this.mTempRect1);
        change.setMode(z ? 3 : 4);
        change.setFlags(16777216);
        transitionInfo.addChange(change);
    }

    public final void applyDividerVisibility(SurfaceControl.Transaction transaction) {
        TransactionPool transactionPool = this.mTransactionPool;
        final SurfaceControl dividerLeash = this.mSplitLayout.getDividerLeash();
        if (dividerLeash == null) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -2891277396196116082L, 0, null);
                return;
            }
            return;
        }
        ValueAnimator valueAnimator = this.mDividerFadeInAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.mDividerFadeInAnimator.cancel();
        }
        if (transaction != null) {
            updateSurfaceBounds(this.mSplitLayout, transaction, false);
            transaction.setVisibility(dividerLeash, this.mDividerVisible);
            return;
        }
        if (!this.mDividerVisible) {
            SurfaceControl.Transaction transactionAcquire = transactionPool.acquire();
            transactionAcquire.hide(dividerLeash);
            transactionAcquire.apply();
            transactionPool.release(transactionAcquire);
            return;
        }
        final SurfaceControl.Transaction transactionAcquire2 = transactionPool.acquire();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mDividerFadeInAnimator = valueAnimatorOfFloat;
        StageCoordinator$$ExternalSyntheticLambda5 stageCoordinator$$ExternalSyntheticLambda5 = new StageCoordinator$$ExternalSyntheticLambda5();
        stageCoordinator$$ExternalSyntheticLambda5.f$0 = this;
        stageCoordinator$$ExternalSyntheticLambda5.f$1 = dividerLeash;
        stageCoordinator$$ExternalSyntheticLambda5.f$2 = transactionAcquire2;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(stageCoordinator$$ExternalSyntheticLambda5);
        this.mDividerFadeInAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.splitscreen.StageCoordinator.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                SurfaceControl surfaceControl = dividerLeash;
                if (surfaceControl != null && surfaceControl.isValid()) {
                    transactionAcquire2.setAlpha(dividerLeash, 1.0f);
                    transactionAcquire2.apply();
                }
                StageCoordinator.this.mTransactionPool.release(transactionAcquire2);
                StageCoordinator.this.mDividerFadeInAnimator = null;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                SurfaceControl surfaceControl = dividerLeash;
                if (surfaceControl == null || !surfaceControl.isValid()) {
                    StageCoordinator.this.mDividerFadeInAnimator.cancel();
                    return;
                }
                StageCoordinator stageCoordinator = StageCoordinator.this;
                stageCoordinator.updateSurfaceBounds(stageCoordinator.mSplitLayout, transactionAcquire2, false);
                transactionAcquire2.show(dividerLeash);
                transactionAcquire2.setAlpha(dividerLeash, 0.0f);
                transactionAcquire2.apply();
            }
        });
        this.mDividerFadeInAnimator.start();
    }

    public final void applyExitSplitScreen(StageTaskListener stageTaskListener, WindowContainerTransaction windowContainerTransaction, int i) {
        SyncTransactionQueue syncTransactionQueue = this.mSyncQueue;
        StageTaskListener stageTaskListener2 = this.mSideStage;
        StageTaskListener stageTaskListener3 = this.mMainStage;
        int i2 = 0;
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -8832527832122182701L, 0, SplitScreenController.exitReasonToString(i));
        }
        if (!stageTaskListener3.mIsActive || this.mIsExiting) {
            return;
        }
        this.mSplitState.set(-1);
        clearSplitPairedInRecents(i);
        this.mShouldUpdateRecents = false;
        this.mSplitRequest = null;
        this.mTempRect1.set(this.mSplitLayout.mInvisibleBounds);
        ActivityManager.RunningTaskInfo displayRootTaskInfo = this.mSplitMultiDisplayHelper.getDisplayRootTaskInfo();
        if (stageTaskListener == null || stageTaskListener.getTopVisibleChildTaskId() == -1) {
            stageTaskListener2.removeAllTasks(windowContainerTransaction, false, SplitScreenUtils.getNewParentTokenForStage(stageTaskListener2, this.mRootTDAOrganizer));
            deactivateSplit(-1, windowContainerTransaction);
            windowContainerTransaction.reorder(displayRootTaskInfo.token, false);
            setRootForceTranslucent(windowContainerTransaction, true);
            windowContainerTransaction.setBounds(stageTaskListener2.mRootTaskInfo.token, this.mTempRect1);
            onTransitionAnimationComplete();
        } else {
            this.mIsExiting = true;
            stageTaskListener.resetBounds(windowContainerTransaction);
            windowContainerTransaction.reorder(stageTaskListener.mRootTaskInfo.token, true);
        }
        windowContainerTransaction.setReparentLeafTaskIfRelaunch(displayRootTaskInfo.token, false);
        syncTransactionQueue.queue(windowContainerTransaction);
        StageCoordinator$$ExternalSyntheticLambda2 stageCoordinator$$ExternalSyntheticLambda2 = new StageCoordinator$$ExternalSyntheticLambda2(i2);
        stageCoordinator$$ExternalSyntheticLambda2.f$0 = this;
        stageCoordinator$$ExternalSyntheticLambda2.f$1 = stageTaskListener;
        stageCoordinator$$ExternalSyntheticLambda2.f$2 = displayRootTaskInfo;
        VarHandle.storeStoreFence();
        syncTransactionQueue.runInSync(stageCoordinator$$ExternalSyntheticLambda2);
        if (stageTaskListener != null) {
            logExitToStage(i, stageTaskListener == stageTaskListener3);
        } else {
            logExit(i);
        }
    }

    public final void clearSplitPairedInRecents(int i) {
        int i2 = 0;
        if (!shouldBreakPairedTaskInRecents(i) || !this.mShouldUpdateRecents) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 2584929832216640845L, 0, !this.mShouldUpdateRecents ? "shouldn't update" : SplitScreenController.exitReasonToString(i));
                return;
            }
            return;
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 6140256617638804326L, 0, SplitScreenController.exitReasonToString(i));
        }
        Optional optional = this.mRecentTasks;
        StageCoordinator$$ExternalSyntheticLambda0 stageCoordinator$$ExternalSyntheticLambda0 = new StageCoordinator$$ExternalSyntheticLambda0(i2);
        stageCoordinator$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        optional.ifPresent(stageCoordinator$$ExternalSyntheticLambda0);
        logExit(i);
    }

    public final Toast createSplitUnsupportedToast() {
        try {
            return Toast.makeText(this.mContext, R.string.dock_non_resizeble_failed_to_dock_text, 0);
        } catch (Exception e) {
            if (!ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[4]) {
                return null;
            }
            ProtoLogImpl_1322769534.e(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 2377110222110995097L, 0, String.valueOf(e.getMessage()));
            return null;
        }
    }

    public final void deactivateSplit(int i, WindowContainerTransaction windowContainerTransaction) {
        StageTaskListener stageTaskListener = this.mMainStage;
        boolean z = i == 0;
        WindowContainerToken newParentTokenForStage = SplitScreenUtils.getNewParentTokenForStage(stageTaskListener, this.mRootTDAOrganizer);
        if (stageTaskListener.mIsActive) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 3842565199568450392L, 3, Boolean.valueOf(z), String.valueOf(stageTaskListener.mRootTaskInfo), SplitScreen.stageTypeToString(stageTaskListener.mId));
            }
            stageTaskListener.mIsActive = false;
            ActivityManager.RunningTaskInfo runningTaskInfo = stageTaskListener.mRootTaskInfo;
            if (runningTaskInfo == null) {
                return;
            }
            windowContainerTransaction.reparentTasks(runningTaskInfo.token, newParentTokenForStage, (int[]) null, (int[]) null, z);
        }
    }

    public void dismissSplit(int i, int i2) {
        if (this.mMainStage.mIsActive) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 3937840824344131371L, 0, SplitScreen.stageTypeToString(i), SplitScreenController.exitReasonToString(i2));
            }
            clearSplitPairedInRecents(i2);
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            prepareExitSplitScreen(i, i2, windowContainerTransaction);
            this.mSplitTransitions.startDismissTransition(windowContainerTransaction, this, i, i2);
            setSplitsVisible(false);
            logExit(i2);
        }
    }

    public final void dismissSplitScreen(int i, int i2) {
        if (this.mMainStage.mIsActive) {
            int stageOfTask = getStageOfTask(i);
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            prepareExitSplitScreen(stageOfTask, i2, windowContainerTransaction);
            this.mSplitTransitions.startDismissTransition(windowContainerTransaction, this, stageOfTask, i2);
            setSideStagePosition(1, null);
            logExit(i2);
        }
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskListener
    @NeverCompile
    public final void dump$1(String str, PrintWriter printWriter) {
        StageTaskListener stageTaskListener = this.mSideStage;
        String strM = TextUndoManager$$ExternalSyntheticOutline0.m(str, "  ");
        String strConcat = strM.concat("  ");
        StringBuilder sbM = PriorityGoalRow$GoalVariableAccessor$$ExternalSyntheticOutline0.m(str, "StageCoordinator mDisplayId=");
        sbM.append(this.mDisplayId);
        printWriter.println(sbM.toString());
        StringBuilder sb = new StringBuilder();
        sb.append(strM);
        sb.append("mDividerVisible=");
        StringBuilder sbM2 = BackAnimationController$$ExternalSyntheticOutline0.m(sb, this.mDividerVisible, printWriter, strM, "isSplitActive=");
        StageTaskListener stageTaskListener2 = this.mMainStage;
        StringBuilder sbM3 = BackAnimationController$$ExternalSyntheticOutline0.m(sbM2, stageTaskListener2.mIsActive, printWriter, strM, "mLastActiveStage=");
        sbM3.append(this.mLastActiveStage);
        printWriter.println(sbM3.toString());
        printWriter.println(strM + "isSplitVisible=" + isSplitScreenVisible());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(strM);
        sb2.append("isLeftRightSplit=");
        sb2.append(this.mSplitLayout != null ? Boolean.valueOf(isLeftRightSplit()) : "null");
        printWriter.println(sb2.toString());
        printWriter.println(strConcat + "isActive=" + stageTaskListener2.mIsActive);
        printWriter.println(strM.concat("MainStage"));
        StringBuilder sb3 = new StringBuilder();
        sb3.append(strConcat);
        sb3.append("stagePosition=");
        int iReverseSplitPosition = SplitScreenUtils.reverseSplitPosition(this.mSideStagePosition);
        sb3.append(iReverseSplitPosition != -1 ? iReverseSplitPosition != 0 ? iReverseSplitPosition != 1 ? "UNKNOWN" : "SPLIT_POSITION_BOTTOM_OR_RIGHT" : "SPLIT_POSITION_TOP_OR_LEFT" : "SPLIT_POSITION_UNDEFINED");
        printWriter.println(sb3.toString());
        stageTaskListener2.dump$1(strConcat, printWriter);
        if (stageTaskListener != null) {
            printWriter.println(strM.concat("SideStage"));
            StringBuilder sb4 = new StringBuilder();
            sb4.append(strConcat);
            sb4.append("stagePosition=");
            int i = this.mSideStagePosition;
            sb4.append(i != -1 ? i != 0 ? i != 1 ? "UNKNOWN" : "SPLIT_POSITION_BOTTOM_OR_RIGHT" : "SPLIT_POSITION_TOP_OR_LEFT" : "SPLIT_POSITION_UNDEFINED");
            printWriter.println(sb4.toString());
            stageTaskListener.dump$1(strConcat, printWriter);
        }
        SplitLayout splitLayout = this.mSplitLayout;
        if (splitLayout != null) {
            String strConcat2 = strConcat.concat("\t");
            printWriter.println(strConcat.concat("SplitLayout:"));
            StringBuilder sb5 = new StringBuilder();
            sb5.append(strConcat2);
            sb5.append("mAllowLeftRightSplitInPortrait=");
            StringBuilder sbM4 = BackAnimationController$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(sb5, splitLayout.mAllowLeftRightSplitInPortrait, printWriter, strConcat2, "mIsLeftRightSplit="), splitLayout.mIsLeftRightSplit, printWriter, strConcat2, "mFreezeDividerWindow="), splitLayout.mFreezeDividerWindow, printWriter, strConcat2, "mDimNonImeSide="), splitLayout.mDimNonImeSide, printWriter, strConcat2, "mDividerPosition=");
            sbM4.append(splitLayout.mDividerPosition);
            printWriter.println(sbM4.toString());
            printWriter.println(strConcat2 + "bounds1=" + splitLayout.getTopLeftBounds().toShortString());
            printWriter.println(strConcat2 + "dividerBounds=" + splitLayout.mDividerBounds.toShortString());
            printWriter.println(strConcat2 + "bounds2=" + splitLayout.getBottomRightBounds().toShortString());
        }
        if (this.mPausingTasks.isEmpty()) {
            return;
        }
        StringBuilder sbM5 = PriorityGoalRow$GoalVariableAccessor$$ExternalSyntheticOutline0.m(strConcat, "mPausingTasks=");
        sbM5.append(this.mPausingTasks);
        printWriter.println(sbM5.toString());
    }

    public final void exitSplitScreen(StageTaskListener stageTaskListener, int i) {
        StageTaskListener stageTaskListener2 = this.mMainStage;
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 153037047750734517L, 51, Boolean.valueOf(stageTaskListener == stageTaskListener2), SplitScreenController.exitReasonToString(i), Boolean.valueOf(stageTaskListener2.mIsActive));
        }
        if (stageTaskListener2.mIsActive) {
            applyExitSplitScreen(stageTaskListener, new WindowContainerTransaction(), i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x015f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void finishEnterSplitScreen(android.view.SurfaceControl.Transaction r31) {
        /*
            Method dump skipped, instruction units count: 371
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.splitscreen.StageCoordinator.finishEnterSplitScreen(android.view.SurfaceControl$Transaction):void");
    }

    public final int getActivateSplitPosition(TaskInfo taskInfo) {
        SplitRequest splitRequest = this.mSplitRequest;
        if (splitRequest != null && taskInfo != null) {
            int i = splitRequest.mActivateTaskId;
            if (i != 0 && taskInfo.taskId == 0) {
                return splitRequest.mActivatePosition;
            }
            if (i == taskInfo.taskId) {
                return splitRequest.mActivatePosition;
            }
            String packageName = ComponentUtils.getPackageName(splitRequest.mStartIntent);
            String packageName2 = ComponentUtils.getPackageName(taskInfo.baseIntent);
            if (packageName != null && packageName.equals(packageName2)) {
                return this.mSplitRequest.mActivatePosition;
            }
            this.mSplitRequest.getClass();
        }
        return -1;
    }

    public final StageTaskListener getBottomRightStage() {
        return this.mSideStagePosition == 0 ? this.mMainStage : this.mSideStage;
    }

    public final int getSplitItemPosition(WindowContainerToken windowContainerToken) {
        if (windowContainerToken == null) {
            return -1;
        }
        if (this.mMainStage.containsToken(windowContainerToken)) {
            return SplitScreenUtils.reverseSplitPosition(this.mSideStagePosition);
        }
        if (this.mSideStage.containsToken(windowContainerToken)) {
            return this.mSideStagePosition;
        }
        return -1;
    }

    public final int getSplitItemStage(WindowContainerToken windowContainerToken) {
        if (windowContainerToken == null) {
            return -1;
        }
        if (this.mMainStage.containsToken(windowContainerToken)) {
            return 0;
        }
        return this.mSideStage.containsToken(windowContainerToken) ? 1 : -1;
    }

    public final int getSplitPosition(int i) {
        if (this.mSideStage.getTopVisibleChildTaskId() == i) {
            return this.mSideStagePosition;
        }
        if (this.mMainStage.getTopVisibleChildTaskId() == i) {
            return SplitScreenUtils.reverseSplitPosition(this.mSideStagePosition);
        }
        return -1;
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public SplitScreenTransitions getSplitTransitions() {
        return this.mSplitTransitions;
    }

    public final int getStageOfTask(int i) {
        if (this.mMainStage.mChildrenTaskInfo.contains(i)) {
            return 0;
        }
        return this.mSideStage.mChildrenTaskInfo.contains(i) ? 1 : -1;
    }

    public final StageTaskListener getTopLeftStage() {
        return this.mSideStagePosition == 0 ? this.mSideStage : this.mMainStage;
    }

    public final void grantFocusToPosition(boolean z) {
        int iReverseSplitPosition = this.mSideStagePosition;
        if (iReverseSplitPosition == 1) {
            if (z) {
                iReverseSplitPosition = SplitScreenUtils.reverseSplitPosition(iReverseSplitPosition);
            }
        } else if (!z) {
            iReverseSplitPosition = SplitScreenUtils.reverseSplitPosition(iReverseSplitPosition);
        }
        try {
            IActivityTaskManager iActivityTaskManager = this.mActivityTaskManager;
            int topVisibleChildTaskId = -1;
            if (iReverseSplitPosition != -1) {
                topVisibleChildTaskId = this.mSideStagePosition == iReverseSplitPosition ? this.mSideStage.getTopVisibleChildTaskId() : this.mMainStage.getTopVisibleChildTaskId();
            }
            iActivityTaskManager.setFocusedTask(topVisibleChildTaskId);
        } catch (RemoteException | NullPointerException e) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[4]) {
                ProtoLogImpl_1322769534.e(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -7228576009982558496L, 0, String.valueOf(e.getMessage()));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d9  */
    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.window.WindowContainerTransaction handleRequest(android.os.IBinder r21, android.window.TransitionRequestInfo r22) {
        /*
            Method dump skipped, instruction units count: 810
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.splitscreen.StageCoordinator.handleRequest(android.os.IBinder, android.window.TransitionRequestInfo):android.window.WindowContainerTransaction");
    }

    public final void handleUnsupportedSplitStart() {
        Toast toast = this.mSplitUnsupportedToast;
        if (toast != null) {
            toast.show();
        } else if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[3]) {
            ProtoLogImpl_1322769534.w(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 5800016089034275528L, 0, null);
        }
        notifySplitAnimationStatus(false);
    }

    public final boolean isLastTaskInAnyStage(int i) {
        StageTaskListener stageTaskListener = this.mSideStage;
        StageTaskListener stageTaskListener2 = this.mMainStage;
        return (stageTaskListener2.mChildrenTaskInfo.contains(i) && stageTaskListener2.mChildrenTaskInfo.size() == 1) || (stageTaskListener.mChildrenTaskInfo.contains(i) && stageTaskListener.mChildrenTaskInfo.size() == 1);
    }

    public final boolean isLeftRightSplit() {
        SplitLayout splitLayout = this.mSplitLayout;
        return splitLayout != null && splitLayout.mIsLeftRightSplit;
    }

    public final boolean isSplitScreenVisible() {
        return this.mSideStage.mVisible && this.mMainStage.mVisible;
    }

    public final void logExit(int i) {
        this.mLogger.logExit(i, -1, 0, -1, 0, isLeftRightSplit());
    }

    public final void logExitToStage(int i, boolean z) {
        this.mLogger.logExit(i, z ? SplitScreenUtils.reverseSplitPosition(this.mSideStagePosition) : -1, z ? this.mMainStage.getTopChildTaskUid() : 0, z ? -1 : this.mSideStagePosition, z ? 0 : this.mSideStage.getTopChildTaskUid(), isLeftRightSplit());
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, IBinder iBinder2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -7527927886439366740L, 1, Long.valueOf(transitionInfo.getDebugId()));
        }
        SplitScreenTransitions splitScreenTransitions = this.mSplitTransitions;
        if (iBinder2 != splitScreenTransitions.mAnimatingTransition) {
            return;
        }
        OneShotRemoteHandler oneShotRemoteHandler = splitScreenTransitions.mActiveRemoteHandler;
        if (oneShotRemoteHandler != null) {
            oneShotRemoteHandler.mergeAnimation(iBinder, transitionInfo, transaction, transaction2, iBinder2, transitionFinishCallback);
            return;
        }
        for (int size = splitScreenTransitions.mAnimations.size() - 1; size >= 0; size--) {
            Animator animator = (Animator) splitScreenTransitions.mAnimations.get(size);
            ShellExecutor shellExecutor = splitScreenTransitions.mTransitions.mAnimExecutor;
            Objects.requireNonNull(animator);
            SplitScreenTransitions$$ExternalSyntheticLambda0 splitScreenTransitions$$ExternalSyntheticLambda0 = new SplitScreenTransitions$$ExternalSyntheticLambda0(3);
            splitScreenTransitions$$ExternalSyntheticLambda0.f$0 = animator;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(splitScreenTransitions$$ExternalSyntheticLambda0);
        }
    }

    public final void notifySplitAnimationStatus(boolean z) {
        Executor executor;
        if (this.mSplitInvocationListener == null || (executor = this.mSplitInvocationListenerExecutor) == null) {
            return;
        }
        StageCoordinator$$ExternalSyntheticLambda18 stageCoordinator$$ExternalSyntheticLambda18 = new StageCoordinator$$ExternalSyntheticLambda18();
        stageCoordinator$$ExternalSyntheticLambda18.f$0 = this;
        stageCoordinator$$ExternalSyntheticLambda18.f$1 = z;
        VarHandle.storeStoreFence();
        executor.execute(stageCoordinator$$ExternalSyntheticLambda18);
    }

    public final void onChildTaskStatusChanged(StageTaskListener stageTaskListener, int i, boolean z, boolean z2) {
        StageTaskListener stageTaskListener2 = this.mMainStage;
        SplitscreenEventLogger splitscreenEventLogger = this.mLogger;
        StageTaskListener stageTaskListener3 = this.mSideStage;
        int i2 = 1;
        int i3 = z ? stageTaskListener == stageTaskListener3 ? 1 : 0 : -1;
        if (i3 == 0) {
            int iReverseSplitPosition = SplitScreenUtils.reverseSplitPosition(this.mSideStagePosition);
            int topChildTaskUid = stageTaskListener2.getTopChildTaskUid();
            boolean zIsLeftRightSplit = isLeftRightSplit();
            if (splitscreenEventLogger.mLoggerSessionId != null && splitscreenEventLogger.updateMainStageState(SplitscreenEventLogger.getMainStagePositionFromSplitPosition(iReverseSplitPosition, zIsLeftRightSplit), topChildTaskUid)) {
                FrameworkStatsLog.write(388, 3, 0, 0, 0.0f, splitscreenEventLogger.mLastMainStagePosition, splitscreenEventLogger.mLastMainStageUid, 0, 0, 0, splitscreenEventLogger.mLoggerSessionId.getId());
            }
        } else if (i3 == 1) {
            int i4 = this.mSideStagePosition;
            int topChildTaskUid2 = stageTaskListener3.getTopChildTaskUid();
            boolean zIsLeftRightSplit2 = isLeftRightSplit();
            if (splitscreenEventLogger.mLoggerSessionId != null && splitscreenEventLogger.updateSideStageState(SplitscreenEventLogger.getSideStagePositionFromSplitPosition(i4, zIsLeftRightSplit2), topChildTaskUid2)) {
                FrameworkStatsLog.write(388, 3, 0, 0, 0.0f, 0, 0, splitscreenEventLogger.mLastSideStagePosition, splitscreenEventLogger.mLastSideStageUid, 0, splitscreenEventLogger.mLoggerSessionId.getId());
            }
        }
        if (z) {
            updateRecentTasksSplitPair();
        } else if (stageTaskListener2.mChildrenTaskInfo.size() == 0 && stageTaskListener3.mChildrenTaskInfo.size() == 0) {
            Optional optional = this.mRecentTasks;
            StageCoordinator$$ExternalSyntheticLambda22 stageCoordinator$$ExternalSyntheticLambda22 = new StageCoordinator$$ExternalSyntheticLambda22(i2);
            stageCoordinator$$ExternalSyntheticLambda22.f$0 = i;
            VarHandle.storeStoreFence();
            optional.ifPresent(stageCoordinator$$ExternalSyntheticLambda22);
            dismissSplitScreen(-1, 6);
        }
        for (int size = ((ArrayList) this.mListeners).size() - 1; size >= 0; size--) {
            ((SplitScreen.SplitScreenListener) ((ArrayList) this.mListeners).get(size)).onTaskStageChanged(i, i3, z2);
        }
    }

    @Override // com.android.wm.shell.common.DisplayChangeController.OnDisplayChangingListener
    public final void onDisplayChange(int i, int i2, int i3, DisplayAreaInfo displayAreaInfo, WindowContainerTransaction windowContainerTransaction) {
        if (i == 0 && this.mMainStage.mIsActive) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -6802425196666471292L, 21, Long.valueOf(i), Long.valueOf(i2), Long.valueOf(i3), String.valueOf(displayAreaInfo != null ? displayAreaInfo.configuration : null));
            }
            if (displayAreaInfo != null) {
                this.mSplitLayout.updateConfiguration(i, displayAreaInfo.configuration);
            } else {
                SplitLayout splitLayout = this.mSplitLayout;
                boolean z = splitLayout.mAllowLeftRightSplitInPortrait;
                boolean z2 = (((i3 - splitLayout.mRotation) + 4) % 4) % 2 != 0;
                splitLayout.mRotation = i3;
                Rect rect = new Rect(splitLayout.mRootBounds);
                if (z2) {
                    Rect rect2 = splitLayout.mRootBounds;
                    rect.set(rect2.top, rect2.left, rect2.bottom, rect2.right);
                }
                boolean zIsLeftRightSplit = SplitScreenUtils.isLeftRightSplit(0, z, splitLayout.mIsLargeScreen, splitLayout.mRootBounds.width() >= splitLayout.mRootBounds.height());
                splitLayout.mTempRect.set(splitLayout.mRootBounds);
                splitLayout.mRootBounds.set(rect);
                boolean zIsLeftRightSplit2 = SplitScreenUtils.isLeftRightSplit(0, z, splitLayout.mIsLargeScreen, splitLayout.mRootBounds.width() >= splitLayout.mRootBounds.height());
                splitLayout.mIsLeftRightSplit = zIsLeftRightSplit2;
                SplitStatusBarHider splitStatusBarHider = splitLayout.mStatusBarHider;
                splitStatusBarHider.updateStatusBarBehavior(splitStatusBarHider.currentSplitState, zIsLeftRightSplit2, splitStatusBarHider.isSplitVisible);
                splitLayout.updateLayouts();
                splitLayout.initDividerPosition(splitLayout.mTempRect, zIsLeftRightSplit);
            }
            updateWindowBounds(this.mSplitLayout, windowContainerTransaction);
            sendOnBoundsChanged();
        }
    }

    public void onFoldedStateChanged(boolean z) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -665186314396288994L, 3, Boolean.valueOf(z));
        }
        if (!z) {
            this.mBreakOnNextWake = false;
        } else {
            recordLastActiveStage();
            this.mBreakOnNextWake = willSleepOnFold();
        }
    }

    public final void onLayoutPositionChanging(SplitLayout splitLayout) {
        TransactionPool transactionPool = this.mTransactionPool;
        SurfaceControl.Transaction transactionAcquire = transactionPool.acquire();
        transactionAcquire.setFrameTimelineVsync(Choreographer.getInstance().getVsyncId());
        updateSurfaceBounds(splitLayout, transactionAcquire, false);
        transactionAcquire.apply();
        transactionPool.release(transactionAcquire);
    }

    public final void onLayoutSizeChanged(SplitLayout splitLayout) {
        StageTaskListener stageTaskListener = this.mSideStage;
        StageTaskListener stageTaskListener2 = this.mMainStage;
        TransactionPool transactionPool = this.mTransactionPool;
        int i = 0;
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 4982149234074334951L, 0, null);
        }
        this.mShowDecorImmediately = false;
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        if (!updateWindowBounds(splitLayout, windowContainerTransaction)) {
            SurfaceControl.Transaction transactionAcquire = transactionPool.acquire();
            SplitDecorManager splitDecorManager = stageTaskListener2.mSplitDecorManager;
            if (splitDecorManager != null) {
                splitDecorManager.onResized(transactionAcquire, null);
            }
            SplitDecorManager splitDecorManager2 = stageTaskListener.mSplitDecorManager;
            if (splitDecorManager2 != null) {
                splitDecorManager2.onResized(transactionAcquire, null);
            }
            transactionPool.release(transactionAcquire);
            return;
        }
        ArrayList arrayList = new ArrayList();
        SplitDecorManager splitDecorManager3 = stageTaskListener2.mSplitDecorManager;
        SplitDecorManager splitDecorManager4 = stageTaskListener.mSplitDecorManager;
        if (splitDecorManager3 != null) {
            arrayList.add(splitDecorManager3);
        }
        if (splitDecorManager4 != null) {
            arrayList.add(splitDecorManager4);
        }
        sendOnBoundsChanged();
        DividerView dividerView = this.mSplitLayout.mSplitWindowManager.mDividerView;
        if (dividerView != null) {
            dividerView.setInteractive(false, "onSplitResizeStart", false);
        }
        SplitScreenTransitions splitScreenTransitions = this.mSplitTransitions;
        StageCoordinator$$ExternalSyntheticLambda9 stageCoordinator$$ExternalSyntheticLambda9 = new StageCoordinator$$ExternalSyntheticLambda9();
        stageCoordinator$$ExternalSyntheticLambda9.f$0 = this;
        stageCoordinator$$ExternalSyntheticLambda9.f$1 = arrayList;
        VarHandle.storeStoreFence();
        StageCoordinator$$ExternalSyntheticLambda10 stageCoordinator$$ExternalSyntheticLambda10 = new StageCoordinator$$ExternalSyntheticLambda10(i);
        stageCoordinator$$ExternalSyntheticLambda10.f$0 = this;
        VarHandle.storeStoreFence();
        splitScreenTransitions.getClass();
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 4324715850741661479L, 0, null);
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 8318624295462056497L, 3, Boolean.valueOf(splitScreenTransitions.mPendingResize != null));
        }
        SplitScreenTransitions.TransitSession transitSession = splitScreenTransitions.mPendingResize;
        if (transitSession != null) {
            transitSession.mCanceled = true;
            transitSession.mFinishedCallback = null;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ((SplitDecorManager) obj).cancelRunningAnimations();
            }
            splitScreenTransitions.mAnimations.clear();
            splitScreenTransitions.onFinish(null);
        }
        splitScreenTransitions.mPendingResize = new SplitScreenTransitions.TransitSession(splitScreenTransitions, splitScreenTransitions.mTransitions.startTransition(6, windowContainerTransaction, this), stageCoordinator$$ExternalSyntheticLambda9, stageCoordinator$$ExternalSyntheticLambda10);
        int iCalculateCurrentSnapPosition = splitLayout.calculateCurrentSnapPosition();
        if (iCalculateCurrentSnapPosition == 3) {
            grantFocusToPosition(true);
        } else if (iCalculateCurrentSnapPosition == 4) {
            grantFocusToPosition(false);
        }
        SplitscreenEventLogger splitscreenEventLogger = this.mLogger;
        float dividerPositionAsFraction = this.mSplitLayout.getDividerPositionAsFraction();
        if (splitscreenEventLogger.mLoggerSessionId == null) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -4109533377578191407L, 0, null);
                return;
            }
            return;
        }
        if (dividerPositionAsFraction <= 0.0f || dividerPositionAsFraction >= 1.0f) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -1401793980569207330L, 0, null);
            }
        } else if (Float.compare(splitscreenEventLogger.mLastSplitRatio, dividerPositionAsFraction) == 0) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -4749391843597404276L, 0, null);
            }
        } else {
            splitscreenEventLogger.mLastSplitRatio = dividerPositionAsFraction;
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -3839017821800023881L, 6, Double.valueOf(dividerPositionAsFraction), Long.valueOf(splitscreenEventLogger.mLoggerSessionId.getId()));
            }
            FrameworkStatsLog.write(388, 4, 0, 0, splitscreenEventLogger.mLastSplitRatio, splitscreenEventLogger.mLastMainStagePosition, splitscreenEventLogger.mLastMainStageUid, splitscreenEventLogger.mLastSideStagePosition, splitscreenEventLogger.mLastSideStageUid, 0, splitscreenEventLogger.mLoggerSessionId.getId());
        }
    }

    public final void onRecentsInSplitAnimationFinishing(boolean z, WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction) {
        SplitMultiDisplayHelper splitMultiDisplayHelper = this.mSplitMultiDisplayHelper;
        StageTaskListener stageTaskListener = this.mSideStage;
        StageTaskListener stageTaskListener2 = this.mMainStage;
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -7098334258329928429L, 3, Boolean.valueOf(z));
        }
        this.mPausingTasks.clear();
        if (!z) {
            setSplitsVisible(false);
            windowContainerTransaction.setReparentLeafTaskIfRelaunch(splitMultiDisplayHelper.getDisplayRootTaskInfo().token, true);
            return;
        }
        transaction.reparent(stageTaskListener2.mDimLayer, stageTaskListener2.mRootLeash);
        transaction.reparent(stageTaskListener.mDimLayer, stageTaskListener.mRootLeash);
        transaction.setLayer(stageTaskListener2.mDimLayer, 2147483646);
        transaction.setLayer(stageTaskListener.mDimLayer, 2147483646);
        updateSurfaceBounds(this.mSplitLayout, transaction, false);
        SurfaceControl dividerLeash = this.mSplitLayout.getDividerLeash();
        if (dividerLeash == null || !dividerLeash.isValid()) {
            Slog.w("StageCoordinator", "divider leash was released or not be created!");
            return;
        }
        transaction.reparent(dividerLeash, splitMultiDisplayHelper.getDisplayRootTaskLeash());
        setDividerVisibility(transaction, true);
        this.mSplitLayout.populateTouchZones();
    }

    public void onRootTaskAppeared(ActivityManager.RunningTaskInfo runningTaskInfo) {
        SyncTransactionQueue syncTransactionQueue = this.mSyncQueue;
        StageTaskListener stageTaskListener = this.mMainStage;
        StageTaskListener stageTaskListener2 = this.mSideStage;
        SplitMultiDisplayHelper splitMultiDisplayHelper = this.mSplitMultiDisplayHelper;
        int i = runningTaskInfo.displayId;
        ActivityManager.RunningTaskInfo displayRootTaskInfo = splitMultiDisplayHelper.getDisplayRootTaskInfo();
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 3196764427582911387L, 60, String.valueOf(displayRootTaskInfo), Boolean.valueOf(stageTaskListener.mHasRootTask), Boolean.valueOf(stageTaskListener2.mHasRootTask));
        }
        int i2 = 0;
        boolean z = (stageTaskListener.mHasRootTask && stageTaskListener2.mHasRootTask) ? false : true;
        if (displayRootTaskInfo == null || z) {
            return;
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.reparent(stageTaskListener.mRootTaskInfo.token, displayRootTaskInfo.token, true);
        windowContainerTransaction.reparent(stageTaskListener2.mRootTaskInfo.token, displayRootTaskInfo.token, true);
        windowContainerTransaction.setDisallowOverrideBoundsForChildren(stageTaskListener.mRootTaskInfo.token, true);
        windowContainerTransaction.setDisallowOverrideBoundsForChildren(stageTaskListener2.mRootTaskInfo.token, true);
        setRootForceTranslucent(windowContainerTransaction, true);
        windowContainerTransaction.setAdjacentRoots(new WindowContainerToken[]{stageTaskListener.mRootTaskInfo.token, stageTaskListener2.mRootTaskInfo.token});
        this.mTempRect1.set(this.mSplitLayout.mInvisibleBounds);
        windowContainerTransaction.setBounds(stageTaskListener2.mRootTaskInfo.token, this.mTempRect1);
        syncTransactionQueue.queue(windowContainerTransaction);
        StageCoordinator$$ExternalSyntheticLambda1 stageCoordinator$$ExternalSyntheticLambda1 = new StageCoordinator$$ExternalSyntheticLambda1(i2);
        stageCoordinator$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        syncTransactionQueue.runInSync(stageCoordinator$$ExternalSyntheticLambda1);
        LaunchAdjacentController launchAdjacentController = this.mLaunchAdjacentController;
        WindowContainerToken windowContainerToken = stageTaskListener2.mRootTaskInfo.token;
        launchAdjacentController.getClass();
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_TASK_ORG;
        ProtoLog.d(shellProtoLogGroup, "set new launch adjacent flag root container", new Object[0]);
        launchAdjacentController.container = windowContainerToken;
        if (launchAdjacentController.launchAdjacentEnabled) {
            ProtoLog.v(shellProtoLogGroup, "enable launch adjacent flag root container", new Object[0]);
            WindowContainerTransaction windowContainerTransaction2 = new WindowContainerTransaction();
            windowContainerTransaction2.setLaunchAdjacentFlagRoot(windowContainerToken);
            launchAdjacentController.syncQueue.queue(windowContainerTransaction2);
        }
    }

    public final void onRootTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -8718789868823431286L, 0, null);
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        LaunchAdjacentController launchAdjacentController = this.mLaunchAdjacentController;
        launchAdjacentController.getClass();
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_TASK_ORG;
        ProtoLog.d(shellProtoLogGroup, "clear launch adjacent flag root container", new Object[0]);
        WindowContainerToken windowContainerToken = launchAdjacentController.container;
        if (windowContainerToken != null) {
            ProtoLog.v(shellProtoLogGroup, "disable launch adjacent flag root container", new Object[0]);
            WindowContainerTransaction windowContainerTransaction2 = new WindowContainerTransaction();
            windowContainerTransaction2.clearLaunchAdjacentFlagRoot(windowContainerToken);
            launchAdjacentController.syncQueue.queue(windowContainerTransaction2);
            launchAdjacentController.container = null;
        }
        applyExitSplitScreen(null, windowContainerTransaction, 6);
        this.mDisplayInsetsController.removeInsetsChangedListener(runningTaskInfo.displayId, this.mSplitLayout);
    }

    public final void onSnappedToDismiss(int i, boolean z) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -5678120486275894442L, 3, Boolean.valueOf(z), SplitScreenController.exitReasonToString(i));
        }
        int i2 = 0;
        if (!z ? this.mSideStagePosition == 0 : this.mSideStagePosition == 1) {
            i2 = 1;
        }
        StageTaskListener stageTaskListener = i2 != 0 ? this.mMainStage : this.mSideStage;
        int i3 = i2 ^ 1;
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        stageTaskListener.resetBounds(windowContainerTransaction);
        prepareExitSplitScreen(i3, 4, windowContainerTransaction);
        ActivityManager.RunningTaskInfo displayRootTaskInfo = this.mSplitMultiDisplayHelper.getDisplayRootTaskInfo();
        if (displayRootTaskInfo != null) {
            windowContainerTransaction.setDoNotPip(displayRootTaskInfo.token);
        }
        this.mSplitTransitions.startDismissTransition(windowContainerTransaction, this, i3, 4);
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskAppearedListener
    public final void onTaskAppeared(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) {
        SplitMultiDisplayHelper splitMultiDisplayHelper = this.mSplitMultiDisplayHelper;
        int i = runningTaskInfo.displayId;
        if (splitMultiDisplayHelper.getDisplayRootTaskInfo() != null || runningTaskInfo.hasParentTask()) {
            throw new IllegalArgumentException(this + "\n Unknown task appeared: " + runningTaskInfo);
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 141305615486892765L, 0, String.valueOf(runningTaskInfo));
        }
        ((SplitMultiDisplayHelper.SplitTaskHierarchy) splitMultiDisplayHelper.displayTaskMap.computeIfAbsent(0, SplitMultiDisplayHelper$setDisplayRootTaskInfo$hierarchy$1.INSTANCE)).rootTaskInfo = runningTaskInfo;
        ((SplitMultiDisplayHelper.SplitTaskHierarchy) splitMultiDisplayHelper.displayTaskMap.computeIfAbsent(0, SplitMultiDisplayHelper$setDisplayRootTaskLeash$hierarchy$1.INSTANCE)).rootTaskLeash = surfaceControl;
        if (this.mSplitLayout == null) {
            Context context = this.mContext;
            Configuration configuration = runningTaskInfo.configuration;
            AnonymousClass1 anonymousClass1 = this.mParentContainerCallbacks;
            DisplayController displayController = this.mDisplayController;
            DisplayImeController displayImeController = this.mDisplayImeController;
            ShellTaskOrganizer shellTaskOrganizer = this.mTaskOrganizer;
            SplitState splitState = this.mSplitState;
            Handler handler = this.mMainHandler;
            SplitStatusBarHider splitStatusBarHider = this.mStatusBarHider;
            DesktopState desktopState = this.mDesktopState;
            MSDLPlayer mSDLPlayer = this.mMSDLPlayer;
            SplitLayout splitLayout = new SplitLayout();
            splitLayout.mTempRect = new Rect();
            new Rect();
            Rect rect = new Rect();
            splitLayout.mRootBounds = rect;
            splitLayout.mDividerBounds = new Rect();
            splitLayout.mStageBounds = List.of(new Rect(), new Rect());
            splitLayout.mContentBounds = List.of(new Rect(), new Rect());
            splitLayout.mInvisibleBounds = new Rect();
            splitLayout.mOffscreenTouchZones = new ArrayList();
            splitLayout.mInsetsState = new InsetsState();
            splitLayout.mPinnedTaskbarInsets = Insets.NONE;
            splitLayout.mInitialized = false;
            splitLayout.mFreezeDividerWindow = false;
            splitLayout.mIsLargeScreen = false;
            splitLayout.mHandler = handler;
            splitLayout.mStatusBarHider = splitStatusBarHider;
            splitLayout.mContext = context.createConfigurationContext(configuration);
            splitLayout.mOrientation = configuration.orientation;
            splitLayout.mRotation = configuration.windowConfiguration.getRotation();
            splitLayout.mDensity = configuration.densityDpi;
            splitLayout.mIsLargeScreen = configuration.smallestScreenWidthDp >= 600;
            splitLayout.mSplitLayoutHandler = this;
            splitLayout.mDisplayController = displayController;
            splitLayout.mDisplayImeController = displayImeController;
            splitLayout.mParentContainerCallbacks = anonymousClass1;
            Context context2 = splitLayout.mContext;
            SplitWindowManager splitWindowManager = new SplitWindowManager(configuration, null, null);
            splitWindowManager.mSyncTransaction = null;
            splitWindowManager.mLastDividerInteractive = true;
            splitWindowManager.mContext = context2.createConfigurationContext(configuration);
            splitWindowManager.mParentContainerCallbacks = anonymousClass1;
            splitWindowManager.mWindowName = "StageCoordinatorSplitDivider";
            VarHandle.storeStoreFence();
            splitLayout.mSplitWindowManager = splitWindowManager;
            splitLayout.mTaskOrganizer = shellTaskOrganizer;
            int displayId = splitLayout.mContext.getDisplayId();
            SplitLayout.ImePositionProcessor imePositionProcessor = new SplitLayout.ImePositionProcessor();
            imePositionProcessor.this$0 = splitLayout;
            imePositionProcessor.mDisplayId = displayId;
            VarHandle.storeStoreFence();
            splitLayout.mImePositionProcessor = imePositionProcessor;
            ResizingEffectPolicy resizingEffectPolicy = new ResizingEffectPolicy();
            resizingEffectPolicy.mShrinkSide = -1;
            resizingEffectPolicy.mDimmingSide = -1;
            resizingEffectPolicy.mRetreatingSideParallax = new Point();
            resizingEffectPolicy.mAdvancingSideParallax = new Point();
            resizingEffectPolicy.mDimValue = 0.0f;
            resizingEffectPolicy.mRetreatingContent = new Rect();
            resizingEffectPolicy.mRetreatingSurface = new Rect();
            resizingEffectPolicy.mAdvancingContent = new Rect();
            resizingEffectPolicy.mAdvancingSurface = new Rect();
            resizingEffectPolicy.mTempRect = new Rect();
            resizingEffectPolicy.mTempRect2 = new Rect();
            resizingEffectPolicy.mParallaxType = 4;
            resizingEffectPolicy.mSplitLayout = splitLayout;
            resizingEffectPolicy.mParallaxSpec = new FlexHybridParallaxSpec();
            VarHandle.storeStoreFence();
            splitLayout.mSurfaceEffectPolicy = resizingEffectPolicy;
            splitLayout.mSplitState = splitState;
            splitLayout.mDesktopState = desktopState;
            splitLayout.mMSDLPlayer = mSDLPlayer;
            Resources resources = splitLayout.mContext.getResources();
            splitLayout.mDimNonImeSide = resources.getBoolean(R.bool.config_dimNonImeAttachedSide);
            boolean z = resources.getBoolean(android.R.bool.config_lockUiMode);
            splitLayout.mAllowLeftRightSplitInPortrait = z;
            boolean zIsLeftRightSplit = SplitScreenUtils.isLeftRightSplit(0, configuration, z);
            splitLayout.mIsLeftRightSplit = zIsLeftRightSplit;
            splitStatusBarHider.updateStatusBarBehavior(splitStatusBarHider.currentSplitState, zIsLeftRightSplit, splitStatusBarHider.isSplitVisible);
            splitLayout.updateDividerConfig(splitLayout.mContext);
            rect.set(configuration.windowConfiguration.getBounds());
            splitLayout.updateLayouts();
            splitLayout.mInteractionJankMonitor = InteractionJankMonitor.getInstance();
            splitLayout.resetDividerPosition();
            splitLayout.updateInvisibleRect();
            VarHandle.storeStoreFence();
            this.mSplitLayout = splitLayout;
            this.mDisplayInsetsController.addInsetsChangedListener(this.mDisplayId, splitLayout);
        }
        onRootTaskAppeared(runningTaskInfo);
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskInfoChangedListener
    public final void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        SplitMultiDisplayHelper splitMultiDisplayHelper = this.mSplitMultiDisplayHelper;
        ActivityManager.RunningTaskInfo displayRootTaskInfo = splitMultiDisplayHelper.getDisplayRootTaskInfo();
        if (displayRootTaskInfo == null || displayRootTaskInfo.taskId != runningTaskInfo.taskId) {
            throw new IllegalArgumentException(this + "\n Unknown task info changed: " + runningTaskInfo);
        }
        ((SplitMultiDisplayHelper.SplitTaskHierarchy) splitMultiDisplayHelper.displayTaskMap.computeIfAbsent(0, SplitMultiDisplayHelper$setDisplayRootTaskInfo$hierarchy$1.INSTANCE)).rootTaskInfo = runningTaskInfo;
        SplitLayout splitLayout = this.mSplitLayout;
        if (splitLayout != null) {
            if (splitLayout.updateConfiguration(runningTaskInfo.displayId, runningTaskInfo.configuration) && this.mMainStage.mIsActive) {
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                    ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 808996695524260386L, 1, Long.valueOf(runningTaskInfo.taskId));
                }
                this.mSplitLayout.update(null, false);
                onLayoutSizeChanged(this.mSplitLayout);
            }
        }
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskVanishedListener
    public final void onTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
        SplitMultiDisplayHelper splitMultiDisplayHelper = this.mSplitMultiDisplayHelper;
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 6301854730259805020L, 0, String.valueOf(runningTaskInfo));
        }
        int i = runningTaskInfo.displayId;
        if (splitMultiDisplayHelper.getDisplayRootTaskInfo() == null) {
            throw new IllegalArgumentException(this + "\n Unknown task vanished: " + runningTaskInfo);
        }
        onRootTaskVanished(runningTaskInfo);
        SplitLayout splitLayout = this.mSplitLayout;
        if (splitLayout != null) {
            splitLayout.release(null);
            this.mSplitLayout = null;
        }
        ((SplitMultiDisplayHelper.SplitTaskHierarchy) splitMultiDisplayHelper.displayTaskMap.computeIfAbsent(0, SplitMultiDisplayHelper$setDisplayRootTaskInfo$hierarchy$1.INSTANCE)).rootTaskInfo = null;
        ((SplitMultiDisplayHelper.SplitTaskHierarchy) splitMultiDisplayHelper.displayTaskMap.computeIfAbsent(0, SplitMultiDisplayHelper$setDisplayRootTaskLeash$hierarchy$1.INSTANCE)).rootTaskLeash = null;
        this.mIsRootTranslucent = false;
    }

    public final void onTransitionAnimationComplete() {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 3546642264633455342L, 0, null);
        }
        if (this.mMainStage.mIsActive || this.mIsExiting) {
            return;
        }
        this.mSplitLayout.release(null);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final void onTransitionConsumed(IBinder iBinder, boolean z, SurfaceControl.Transaction transaction) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 5115115808305329563L, 0, null);
        }
        SplitScreenTransitions splitScreenTransitions = this.mSplitTransitions;
        StageCoordinator stageCoordinator = splitScreenTransitions.mStageCoordinator;
        if (splitScreenTransitions.isPendingEnter(iBinder)) {
            if (!z) {
                stageCoordinator.finishEnterSplitScreen(transaction);
            }
            splitScreenTransitions.mPendingEnter.onConsumed(transaction);
            splitScreenTransitions.mPendingEnter = null;
            stageCoordinator.notifySplitAnimationStatus(false);
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -6820546117650467136L, 0, null);
            }
        } else if (splitScreenTransitions.isPendingDismiss(iBinder)) {
            splitScreenTransitions.mPendingDismiss.onConsumed(transaction);
            splitScreenTransitions.mPendingDismiss = null;
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 5648275469297727409L, 0, null);
            }
        } else if (splitScreenTransitions.isPendingResize(iBinder)) {
            splitScreenTransitions.mPendingResize.onConsumed(transaction);
            splitScreenTransitions.mPendingResize = null;
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -555665995816094727L, 0, null);
            }
        } else {
            SplitScreenTransitions.TransitSession transitSession = splitScreenTransitions.mPendingRemotePassthrough;
            if (transitSession != null && transitSession.mTransition == iBinder) {
                transitSession.onConsumed(transaction);
                splitScreenTransitions.mPendingRemotePassthrough.mRemoteHandler.onTransitionConsumed(iBinder, z, transaction);
                splitScreenTransitions.mPendingRemotePassthrough = null;
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                    ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 3690820204750712967L, 0, null);
                }
            }
        }
        OneShotRemoteHandler oneShotRemoteHandler = splitScreenTransitions.mActiveRemoteHandler;
        if (oneShotRemoteHandler != null) {
            oneShotRemoteHandler.onTransitionConsumed(iBinder, z, transaction);
        }
    }

    public final void prepareDismissAnimation(int i, int i2, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        StageTaskListener stageTaskListener = this.mSideStage;
        StageTaskListener stageTaskListener2 = this.mMainStage;
        boolean z = true;
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -1807079196441233509L, 5, Long.valueOf(transitionInfo.getDebugId()), Long.valueOf(i), SplitScreenController.exitReasonToString(i2));
        }
        if (i == -1) {
            if (stageTaskListener2.mChildrenTaskInfo.size() != 0) {
                StringBuilder sb = new StringBuilder();
                int i3 = 0;
                while (i3 < stageTaskListener2.mChildrenTaskInfo.size()) {
                    sb.append(i3 != 0 ? ", " : "");
                    sb.append(stageTaskListener2.mChildrenTaskInfo.keyAt(i3));
                    i3++;
                }
                Log.w("StageCoordinator", "Expected onTaskVanished on " + stageTaskListener2 + " to have been called with [" + sb.toString() + "] before startAnimation().");
            }
            if (stageTaskListener.mChildrenTaskInfo.size() != 0) {
                StringBuilder sb2 = new StringBuilder();
                int i4 = 0;
                while (i4 < stageTaskListener.mChildrenTaskInfo.size()) {
                    sb2.append(i4 != 0 ? ", " : "");
                    sb2.append(stageTaskListener.mChildrenTaskInfo.keyAt(i4));
                    i4++;
                }
                Log.w("StageCoordinator", "Expected onTaskVanished on " + stageTaskListener + " to have been called with [" + sb2.toString() + "] before startAnimation().");
            }
        }
        ArrayMap arrayMap = new ArrayMap();
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
            if (taskInfo != null && (getStageOfTask(taskInfo) != null || getSplitItemPosition(change.getLastParent()) != -1)) {
                arrayMap.put(Integer.valueOf(taskInfo.taskId), change.getLeash());
            }
        }
        if (shouldBreakPairedTaskInRecents(i2)) {
            Optional optional = this.mRecentTasks;
            StageCoordinator$$ExternalSyntheticLambda6 stageCoordinator$$ExternalSyntheticLambda6 = new StageCoordinator$$ExternalSyntheticLambda6(z ? 1 : 0);
            stageCoordinator$$ExternalSyntheticLambda6.f$0 = arrayMap;
            VarHandle.storeStoreFence();
            optional.ifPresent(stageCoordinator$$ExternalSyntheticLambda6);
        }
        this.mSplitRequest = null;
        setSplitsVisible(false);
        transaction.setCrop(stageTaskListener2.mRootLeash, null);
        transaction.setCrop(stageTaskListener.mRootLeash, null);
        if (i != -1) {
            transaction.hide(i == 0 ? stageTaskListener.mRootLeash : stageTaskListener2.mRootLeash);
            transaction.setPosition(i == 0 ? stageTaskListener2.mRootLeash : stageTaskListener.mRootLeash, 0.0f, 0.0f);
        } else {
            for (int size = arrayMap.keySet().size() - 1; size >= 0; size--) {
                transaction2.hide((SurfaceControl) arrayMap.valueAt(size));
            }
        }
        if (i == -1) {
            logExit(i2);
        } else {
            logExitToStage(i2, i == 0);
        }
        setDividerVisibility(transaction, false);
        transaction2.hide(stageTaskListener2.mDimLayer);
        transaction2.hide(stageTaskListener.mDimLayer);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v2 */
    public final void prepareEnterSplitScreen(WindowContainerTransaction windowContainerTransaction, ActivityManager.RunningTaskInfo runningTaskInfo, int i, boolean z) {
        ?? r8;
        boolean z2;
        boolean z3;
        long j;
        StageTaskListener stageTaskListener = this.mMainStage;
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -6530163913509030546L, 29, Long.valueOf(i), Boolean.valueOf(z), Long.valueOf(runningTaskInfo != null ? runningTaskInfo.displayId : -1L));
        }
        windowContainerTransaction.setReparentLeafTaskIfRelaunch(this.mSplitMultiDisplayHelper.getDisplayRootTaskInfo().token, false);
        boolean z4 = stageTaskListener.mIsActive;
        int[] iArr = SplitScreenConstants.CONTROLLED_ACTIVITY_TYPES;
        int[] iArr2 = SplitScreenConstants.CONTROLLED_WINDOWING_MODES;
        if (z4) {
            boolean z5 = runningTaskInfo != null;
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                long j2 = z5 ? runningTaskInfo.taskId : -1L;
                boolean zIsSplitScreenVisible = isSplitScreenVisible();
                if (z5) {
                    z3 = z5;
                    j = runningTaskInfo.displayId;
                } else {
                    z3 = z5;
                    j = -1;
                }
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -6166879228188478708L, 29, Long.valueOf(j2), Boolean.valueOf(zIsSplitScreenVisible), Long.valueOf(j));
            } else {
                z3 = z5;
            }
            if (z3) {
                windowContainerTransaction.startTask(runningTaskInfo.taskId, resolveStartStage(-1, i, null, windowContainerTransaction));
            }
            if (isSplitScreenVisible()) {
                return;
            }
            if (!this.mSkipEvictingMainStageChildren) {
                for (int size = stageTaskListener.mChildrenTaskInfo.size() - 1; size >= 0; size--) {
                    StageTaskListener.evictChild(windowContainerTransaction, (ActivityManager.RunningTaskInfo) stageTaskListener.mChildrenTaskInfo.valueAt(size), "all");
                }
            }
            windowContainerTransaction.reparentTasks((WindowContainerToken) null, stageTaskListener.mRootTaskInfo.token, iArr2, iArr, true, true);
            prepareSplitLayout(windowContainerTransaction, z);
            return;
        }
        boolean z6 = runningTaskInfo != null;
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -140824539907932688L, 29, Long.valueOf(z6 ? runningTaskInfo.taskId : -1L), Boolean.valueOf(isSplitScreenVisible()), Long.valueOf(z6 ? runningTaskInfo.displayId : -1L));
        }
        setSplitsVisible(false);
        if (z6) {
            setSideStagePosition(i, windowContainerTransaction);
            StageTaskListener stageTaskListener2 = this.mSideStage;
            stageTaskListener2.getClass();
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                z2 = true;
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 5914549992674768572L, 1, Long.valueOf(runningTaskInfo.taskId));
            } else {
                z2 = true;
            }
            windowContainerTransaction.setWindowingMode(runningTaskInfo.token, 0).setBounds(runningTaskInfo.token, (Rect) null);
            windowContainerTransaction.reparent(runningTaskInfo.token, stageTaskListener2.mRootTaskInfo.token, z2);
            r8 = z2;
        } else {
            r8 = 1;
        }
        if (!stageTaskListener.mIsActive) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[r8]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 1229395835454307803L, 3, Boolean.TRUE, SplitScreen.stageTypeToString(stageTaskListener.mId));
            }
            windowContainerTransaction.reparentTasks((WindowContainerToken) null, stageTaskListener.mRootTaskInfo.token, iArr2, iArr, true, true);
            stageTaskListener.mIsActive = true;
        }
        prepareSplitLayout(windowContainerTransaction, z);
    }

    public final void prepareExitSplitScreen(int i, int i2, WindowContainerTransaction windowContainerTransaction) {
        DisplayAreaInfo displayAreaInfo;
        StageTaskListener stageTaskListener = this.mSideStage;
        RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer = this.mRootTDAOrganizer;
        StageTaskListener stageTaskListener2 = this.mMainStage;
        if (stageTaskListener2.mIsActive) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 6292194992427381667L, 0, SplitScreen.stageTypeToString(i), SplitScreenController.exitReasonToString(i2));
            }
            stageTaskListener.removeAllTasks(windowContainerTransaction, i == 1, SplitScreenUtils.getNewParentTokenForStage(stageTaskListener, rootTaskDisplayAreaOrganizer));
            if (i2 != 12) {
                if (i == 0) {
                    stageTaskListener = stageTaskListener2;
                }
                DisplayAreaInfo displayAreaInfo2 = rootTaskDisplayAreaOrganizer.getDisplayAreaInfo(this.mDisplayId);
                Objects.requireNonNull(displayAreaInfo2);
                int i3 = displayAreaInfo2.configuration.windowConfiguration.getWindowingMode() == 5 ? 1 : 0;
                for (int size = stageTaskListener.mChildrenTaskInfo.size() - 1; size >= 0; size--) {
                    windowContainerTransaction.setWindowingMode(((ActivityManager.RunningTaskInfo) stageTaskListener.mChildrenTaskInfo.valueAt(size)).token, i3);
                }
            }
            ActivityManager.RunningTaskInfo displayRootTaskInfo = this.mSplitMultiDisplayHelper.getDisplayRootTaskInfo();
            if (DesktopExperienceFlags.ENABLE_NON_DEFAULT_DISPLAY_SPLIT.isTrue() && displayRootTaskInfo.displayId != 0 && (displayAreaInfo = rootTaskDisplayAreaOrganizer.getDisplayAreaInfo(0)) != null) {
                windowContainerTransaction.reparent(displayRootTaskInfo.token, displayAreaInfo.token, false);
            }
            deactivateSplit(i, windowContainerTransaction);
            this.mSplitState.set(-1);
        }
    }

    public final void prepareSplitLayout(WindowContainerTransaction windowContainerTransaction, boolean z) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 4545601228927874522L, 3, Boolean.valueOf(z));
        }
        if (z) {
            this.mSplitLayout.setDividerAtBorder(this.mSideStagePosition == 0);
        } else {
            this.mSplitLayout.resetDividerPosition();
        }
        updateWindowBounds(this.mSplitLayout, windowContainerTransaction);
        if (z) {
            windowContainerTransaction.setSmallestScreenWidthDp(this.mMainStage.mRootTaskInfo.token, 0);
            this.mTempRect1.set(this.mSplitLayout.mInvisibleBounds);
            this.mSplitLayout.setTaskBounds(windowContainerTransaction, this.mSideStage.mRootTaskInfo, this.mTempRect1);
        }
        windowContainerTransaction.reorder(this.mSplitMultiDisplayHelper.getDisplayRootTaskInfo().token, true);
        setRootForceTranslucent(windowContainerTransaction, false);
    }

    public final void prepareTasksForSplitScreen(int[] iArr, WindowContainerTransaction windowContainerTransaction, Bundle[] bundleArr) {
        if (iArr.length != bundleArr.length) {
            Slog.w("StageCoordinator", "The length of taskIds and bundles are not the same.");
            return;
        }
        for (int i = 0; i < iArr.length; i++) {
            ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskOrganizer.getRunningTaskInfo(iArr[i]);
            if (runningTaskInfo != null) {
                windowContainerTransaction.setWindowingMode(runningTaskInfo.getToken(), 0).setBounds(runningTaskInfo.getToken(), (Rect) null);
            } else {
                ActivityOptions activityOptionsFromBundle = ActivityOptions.fromBundle(bundleArr[i]);
                if (activityOptionsFromBundle == null) {
                    activityOptionsFromBundle = ActivityOptions.makeBasic();
                }
                activityOptionsFromBundle.setLaunchBounds(new Rect());
                bundleArr[i] = activityOptionsFromBundle.toBundle();
            }
        }
    }

    public final void recordLastActiveStage() {
        StageTaskListener stageTaskListener = this.mMainStage;
        if (!stageTaskListener.mIsActive || !isSplitScreenVisible()) {
            this.mLastActiveStage = -1;
            return;
        }
        if (stageTaskListener.contains(new StageTaskListener$$ExternalSyntheticLambda1(2))) {
            this.mLastActiveStage = 0;
            return;
        }
        StageTaskListener stageTaskListener2 = this.mSideStage;
        stageTaskListener2.getClass();
        if (stageTaskListener2.contains(new StageTaskListener$$ExternalSyntheticLambda1(2))) {
            this.mLastActiveStage = 1;
        }
    }

    public final void requestEnterSplitSelect(ActivityManager.RunningTaskInfo runningTaskInfo, int i, Rect rect, boolean z, WindowContainerTransaction windowContainerTransaction) {
        for (SplitScreenController.ISplitScreenImpl.AnonymousClass2 anonymousClass2 : this.mSelectListeners) {
            anonymousClass2.getClass();
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            SingleInstanceRemoteListener singleInstanceRemoteListener = anonymousClass2.this$0.mSelectListener;
            SplitScreenController$ISplitScreenImpl$2$$ExternalSyntheticLambda0 splitScreenController$ISplitScreenImpl$2$$ExternalSyntheticLambda0 = new SplitScreenController$ISplitScreenImpl$2$$ExternalSyntheticLambda0();
            splitScreenController$ISplitScreenImpl$2$$ExternalSyntheticLambda0.f$0 = atomicBoolean;
            splitScreenController$ISplitScreenImpl$2$$ExternalSyntheticLambda0.f$1 = runningTaskInfo;
            splitScreenController$ISplitScreenImpl$2$$ExternalSyntheticLambda0.f$2 = i;
            splitScreenController$ISplitScreenImpl$2$$ExternalSyntheticLambda0.f$3 = rect;
            splitScreenController$ISplitScreenImpl$2$$ExternalSyntheticLambda0.f$4 = z;
            splitScreenController$ISplitScreenImpl$2$$ExternalSyntheticLambda0.f$5 = windowContainerTransaction;
            VarHandle.storeStoreFence();
            singleInstanceRemoteListener.call(splitScreenController$ISplitScreenImpl$2$$ExternalSyntheticLambda0);
            atomicBoolean.get();
        }
    }

    public final Bundle resolveStartStage(int i, int i2, Bundle bundle, WindowContainerTransaction windowContainerTransaction) {
        StageTaskListener stageTaskListener = this.mMainStage;
        StageTaskListener stageTaskListener2 = this.mSideStage;
        if (i == -1) {
            if (i2 == -1) {
                Slog.w("StageCoordinator", "No stage type nor split position specified to resolve start stage");
                return bundle;
            }
            if (isSplitScreenVisible()) {
                return resolveStartStage(i2 != this.mSideStagePosition ? 0 : 1, i2, bundle, windowContainerTransaction);
            }
            return resolveStartStage(1, i2, bundle, windowContainerTransaction);
        }
        if (i == 0) {
            if (i2 != -1) {
                setSideStagePosition(SplitScreenUtils.reverseSplitPosition(i2), windowContainerTransaction);
            } else {
                i2 = SplitScreenUtils.reverseSplitPosition(this.mSideStagePosition);
            }
            if (bundle == null) {
                bundle = new Bundle();
            }
            if (i2 == this.mSideStagePosition) {
                stageTaskListener = stageTaskListener2;
            }
            addActivityOptions(bundle, stageTaskListener);
            return bundle;
        }
        if (i != 1) {
            throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "Unknown stage="));
        }
        if (i2 != -1) {
            setSideStagePosition(i2, windowContainerTransaction);
        } else {
            i2 = this.mSideStagePosition;
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (i2 == this.mSideStagePosition) {
            stageTaskListener = stageTaskListener2;
        }
        addActivityOptions(bundle, stageTaskListener);
        return bundle;
    }

    public final void sendOnBoundsChanged() {
        if (this.mSplitLayout == null) {
            return;
        }
        for (int size = ((ArrayList) this.mListeners).size() - 1; size >= 0; size--) {
            SplitScreen.SplitScreenListener splitScreenListener = (SplitScreen.SplitScreenListener) ((ArrayList) this.mListeners).get(size);
            SplitLayout splitLayout = this.mSplitLayout;
            splitLayout.getClass();
            splitScreenListener.onSplitBoundsChanged(new Rect(splitLayout.mRootBounds), this.mSideStagePosition == 0 ? this.mSplitLayout.getBottomRightBounds() : this.mSplitLayout.getTopLeftBounds(), this.mSideStagePosition == 0 ? this.mSplitLayout.getTopLeftBounds() : this.mSplitLayout.getBottomRightBounds());
        }
    }

    public final void sendStatusToListener(SplitScreen.SplitScreenListener splitScreenListener) {
        splitScreenListener.onStagePositionChanged(0, SplitScreenUtils.reverseSplitPosition(this.mSideStagePosition));
        splitScreenListener.onStagePositionChanged(1, this.mSideStagePosition);
        splitScreenListener.onSplitVisibilityChanged(isSplitScreenVisible());
        SplitLayout splitLayout = this.mSplitLayout;
        if (splitLayout != null) {
            splitScreenListener.onSplitBoundsChanged(new Rect(splitLayout.mRootBounds), this.mSideStagePosition == 0 ? this.mSplitLayout.getBottomRightBounds() : this.mSplitLayout.getTopLeftBounds(), this.mSideStagePosition == 0 ? this.mSplitLayout.getTopLeftBounds() : this.mSplitLayout.getBottomRightBounds());
        }
        this.mSideStage.onSplitScreenListenerRegistered(splitScreenListener, 1);
        this.mMainStage.onSplitScreenListenerRegistered(splitScreenListener, 0);
    }

    public final void setDividerVisibility(SurfaceControl.Transaction transaction, boolean z) {
        if (z == this.mDividerVisible) {
            return;
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            boolean z2 = this.mKeyguardActive;
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -4204423971804924690L, 63, Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.FALSE, String.valueOf(Debug.getCaller()));
        }
        if (!z || !this.mKeyguardActive) {
            this.mDividerVisible = z;
            applyDividerVisibility(transaction);
        } else if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 4019041459758970273L, 0, null);
        }
    }

    public final void setExcludeImeInsets(boolean z) {
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        ActivityManager.RunningTaskInfo displayRootTaskInfo = this.mSplitMultiDisplayHelper.getDisplayRootTaskInfo();
        if (displayRootTaskInfo == null) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[4]) {
                ProtoLogImpl_1322769534.e(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 4198412715397103084L, 0, null);
            }
        } else {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 8184076608760067502L, 0, String.valueOf(displayRootTaskInfo.taskId), String.valueOf(z));
            }
            windowContainerTransaction.setExcludeImeInsets(displayRootTaskInfo.token, z);
            this.mTaskOrganizer.applyTransaction(windowContainerTransaction);
        }
    }

    public final void setLaunchAdjacentDisabled(boolean z) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -4543435650501889644L, 3, Boolean.valueOf(z));
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.setDisableLaunchAdjacent(this.mSplitMultiDisplayHelper.getDisplayRootTaskInfo().token, z);
        this.mTaskOrganizer.applyTransaction(windowContainerTransaction);
    }

    public final void setLayoutOffsetTarget(int i, SplitLayout splitLayout) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 786816716454508474L, 5, Long.valueOf(0), Long.valueOf(i));
        }
        StageTaskListener topLeftStage = getTopLeftStage();
        StageTaskListener bottomRightStage = getBottomRightStage();
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        ActivityManager.RunningTaskInfo runningTaskInfo = topLeftStage.mRootTaskInfo;
        ActivityManager.RunningTaskInfo runningTaskInfo2 = bottomRightStage.mRootTaskInfo;
        if (i == 0) {
            windowContainerTransaction.setBounds(runningTaskInfo.token, splitLayout.getTopLeftBounds());
            windowContainerTransaction.setScreenSizeDp(runningTaskInfo.token, 0, 0);
            windowContainerTransaction.setBounds(runningTaskInfo2.token, splitLayout.getBottomRightBounds());
            windowContainerTransaction.setScreenSizeDp(runningTaskInfo2.token, 0, 0);
        } else {
            splitLayout.mTempRect.set(splitLayout.getTopLeftBounds());
            splitLayout.mTempRect.offset(0, i);
            windowContainerTransaction.setBounds(runningTaskInfo.token, splitLayout.mTempRect);
            WindowContainerToken windowContainerToken = runningTaskInfo.token;
            Configuration configuration = runningTaskInfo.configuration;
            windowContainerTransaction.setScreenSizeDp(windowContainerToken, configuration.screenWidthDp, configuration.screenHeightDp);
            splitLayout.mTempRect.set(splitLayout.getBottomRightBounds());
            splitLayout.mTempRect.offset(0, i);
            windowContainerTransaction.setBounds(runningTaskInfo2.token, splitLayout.mTempRect);
            WindowContainerToken windowContainerToken2 = runningTaskInfo2.token;
            Configuration configuration2 = runningTaskInfo2.configuration;
            windowContainerTransaction.setScreenSizeDp(windowContainerToken2, configuration2.screenWidthDp, configuration2.screenHeightDp);
        }
        this.mTaskOrganizer.applyTransaction(windowContainerTransaction);
    }

    public final void setRootForceTranslucent(WindowContainerTransaction windowContainerTransaction, boolean z) {
        if (this.mIsRootTranslucent == z) {
            return;
        }
        this.mIsRootTranslucent = z;
        windowContainerTransaction.setForceTranslucent(this.mSplitMultiDisplayHelper.getDisplayRootTaskInfo().token, z);
    }

    public final void setSideStagePosition(int i, WindowContainerTransaction windowContainerTransaction) {
        if (this.mSideStagePosition == i) {
            return;
        }
        this.mSideStagePosition = i;
        for (int size = ((ArrayList) this.mListeners).size() - 1; size >= 0; size--) {
            SplitScreen.SplitScreenListener splitScreenListener = (SplitScreen.SplitScreenListener) ((ArrayList) this.mListeners).get(size);
            splitScreenListener.onStagePositionChanged(0, SplitScreenUtils.reverseSplitPosition(this.mSideStagePosition));
            splitScreenListener.onStagePositionChanged(1, this.mSideStagePosition);
        }
        if (this.mSideStage.mVisible) {
            if (windowContainerTransaction == null) {
                onLayoutSizeChanged(this.mSplitLayout);
            } else {
                updateWindowBounds(this.mSplitLayout, windowContainerTransaction);
                sendOnBoundsChanged();
            }
        }
    }

    @Override // com.android.wm.shell.splitscreen.StageCoordinatorAbstract
    public void setSplitTransitions(SplitScreenTransitions splitScreenTransitions) {
        this.mSplitTransitions = splitScreenTransitions;
    }

    public final void setSplitsVisible(boolean z) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -7171744665051645980L, 3, Boolean.valueOf(z));
        }
        StageTaskListener stageTaskListener = this.mMainStage;
        StageTaskListener stageTaskListener2 = this.mSideStage;
        stageTaskListener2.mVisible = z;
        stageTaskListener.mVisible = z;
        stageTaskListener2.mHasChildren = z;
        stageTaskListener.mHasChildren = z;
        SplitStatusBarHider splitStatusBarHider = this.mStatusBarHider;
        splitStatusBarHider.updateStatusBarBehavior(splitStatusBarHider.currentSplitState, splitStatusBarHider.isLeftRightSplit, z);
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -1023677597576446492L, 3, Boolean.valueOf(this.mDividerVisible));
        }
        for (int size = ((ArrayList) this.mListeners).size() - 1; size >= 0; size--) {
            ((SplitScreen.SplitScreenListener) ((ArrayList) this.mListeners).get(size)).onSplitVisibilityChanged(z);
        }
        sendOnBoundsChanged();
    }

    public final boolean shouldPlayResizeAnimation(int i) {
        if (!this.mIsDropEnteringSplitVisible) {
            return !this.mIsDropEnteringSplitInvisible;
        }
        if (i == -1) {
            return false;
        }
        int iCalculateCurrentSnapPosition = this.mSplitLayout.calculateCurrentSnapPosition();
        if (iCalculateCurrentSnapPosition == 4 || iCalculateCurrentSnapPosition == 3) {
            return (i == 0 && iCalculateCurrentSnapPosition == 4) || (i == 1 && iCalculateCurrentSnapPosition == 3);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:185:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0452  */
    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean startAnimation(android.os.IBinder r23, android.window.TransitionInfo r24, android.view.SurfaceControl.Transaction r25, android.view.SurfaceControl.Transaction r26, com.android.wm.shell.transition.Transitions.TransitionFinishCallback r27) {
        /*
            Method dump skipped, instruction units count: 1386
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.splitscreen.StageCoordinator.startAnimation(android.os.IBinder, android.window.TransitionInfo, android.view.SurfaceControl$Transaction, android.view.SurfaceControl$Transaction, com.android.wm.shell.transition.Transitions$TransitionFinishCallback):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x06bc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:244:0x06bf  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0886  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean startPendingAnimation(android.os.IBinder r31, android.window.TransitionInfo r32, android.view.SurfaceControl.Transaction r33, android.view.SurfaceControl.Transaction r34, com.android.wm.shell.transition.Transitions.TransitionFinishCallback r35) {
        /*
            Method dump skipped, instruction units count: 2328
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.splitscreen.StageCoordinator.startPendingAnimation(android.os.IBinder, android.window.TransitionInfo, android.view.SurfaceControl$Transaction, android.view.SurfaceControl$Transaction, com.android.wm.shell.transition.Transitions$TransitionFinishCallback):boolean");
    }

    public final void startSingleTask(int i, Bundle bundle, WindowContainerTransaction windowContainerTransaction, RemoteTransition remoteTransition) {
        DesktopRepository desktopRepository;
        ShellTaskOrganizer shellTaskOrganizer = this.mTaskOrganizer;
        if (this.mMainStage.mChildrenTaskInfo.contains(i) || this.mSideStage.mChildrenTaskInfo.contains(i)) {
            prepareExitSplitScreen(-1, 13, windowContainerTransaction);
        }
        if (this.mRecentTasks.isPresent()) {
            ((RecentTasksController) this.mRecentTasks.get()).removeSplitPair(i);
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        addActivityOptions(bundle, null);
        Bundle[] bundleArr = {bundle};
        ActivityManager.RunningTaskInfo runningTaskInfo = shellTaskOrganizer.getRunningTaskInfo(i);
        if (runningTaskInfo != null && runningTaskInfo.getWindowingMode() == 5) {
            ActivityManager.RunningTaskInfo runningTaskInfo2 = shellTaskOrganizer.getRunningTaskInfo(i);
            prepareTasksForSplitScreen(new int[]{i}, windowContainerTransaction, bundleArr);
            if (DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue() && (desktopRepository = (DesktopRepository) this.mDesktopUserRepositories.map(new PipTaskOrganizer$$ExternalSyntheticLambda4()).orElse(null)) != null && desktopRepository.isActiveTask(i)) {
                windowContainerTransaction.reparent(runningTaskInfo2.getToken(), (WindowContainerToken) null, true);
            }
        }
        windowContainerTransaction.startTask(i, bundleArr[0]);
        this.mSplitTransitions.startFullscreenTransition(windowContainerTransaction, remoteTransition);
    }

    public final void startTask(int i, int i2, Bundle bundle, WindowContainerToken windowContainerToken, int i3) {
        boolean zIsPackageActiveInPip;
        ShellTaskOrganizer shellTaskOrganizer = this.mTaskOrganizer;
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -5985507751851902320L, 21, Long.valueOf(i), Long.valueOf(i2), Long.valueOf(i3));
        }
        SplitRequest splitRequest = new SplitRequest();
        splitRequest.mActivateTaskId = i;
        splitRequest.mActivatePosition = i2;
        this.mSplitRequest = splitRequest;
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        Bundle bundleResolveStartStage = resolveStartStage(-1, i2, bundle, null);
        if (windowContainerToken != null) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 1580296436628468854L, 0, null);
            }
            windowContainerTransaction.reorder(windowContainerToken, false);
        }
        Bundle[] bundleArr = {bundleResolveStartStage};
        prepareTasksForSplitScreen(new int[]{i}, windowContainerTransaction, bundleArr);
        windowContainerTransaction.startTask(i, bundleArr[0]);
        DefaultMixedHandler defaultMixedHandler = this.mMixedHandler;
        if (defaultMixedHandler != null) {
            PipTransitionController pipTransitionController = defaultMixedHandler.mPipHandler;
            if (pipTransitionController != null) {
                ActivityManager.RunningTaskInfo runningTaskInfo = shellTaskOrganizer.getRunningTaskInfo(i);
                zIsPackageActiveInPip = pipTransitionController.isPackageActiveInPip(ComponentUtils.getPackageName(runningTaskInfo != null ? ((TaskInfo) runningTaskInfo).baseIntent : null));
            } else {
                zIsPackageActiveInPip = false;
            }
            if (zIsPackageActiveInPip) {
                shellTaskOrganizer.applyTransaction(windowContainerTransaction);
                return;
            }
        }
        if (!isSplitScreenVisible()) {
            this.mSkipEvictingMainStageChildren = true;
            setDividerVisibility(null, false);
        }
        int i4 = this.mMainStage.mIsActive ? 1005 : 1004;
        boolean zShouldPlayResizeAnimation = shouldPlayResizeAnimation(i2);
        prepareEnterSplitScreen(windowContainerTransaction, null, i2, zShouldPlayResizeAnimation);
        this.mSplitTransitions.startEnterTransition(windowContainerTransaction, null, this, i4, zShouldPlayResizeAnimation, this.mIsDropEnteringSplitVisible ? this.mSplitLayout.calculateCurrentSnapPosition() : 1);
    }

    public final void startTasks(int i, Bundle bundle, int i2, Bundle bundle2, int i3, int i4, RemoteTransition remoteTransition, InstanceId instanceId) {
        int i5;
        int i6;
        Bundle bundle3 = bundle;
        StageTaskListener stageTaskListener = this.mSideStage;
        ShellTaskOrganizer shellTaskOrganizer = this.mTaskOrganizer;
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            i5 = i4;
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -6325240002302691464L, 85, Long.valueOf(i), Long.valueOf(i2), Long.valueOf(i3), Long.valueOf(i5));
        } else {
            i5 = i4;
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        if (DesktopExperienceFlags.ENABLE_NON_DEFAULT_DISPLAY_SPLIT.isTrue()) {
            DisplayAreaInfo displayAreaInfo = this.mRootTDAOrganizer.getDisplayAreaInfo(0);
            ActivityManager.RunningTaskInfo runningTaskInfo = shellTaskOrganizer.getRunningTaskInfo(i);
            ActivityManager.RunningTaskInfo runningTaskInfo2 = shellTaskOrganizer.getRunningTaskInfo(i2);
            if (displayAreaInfo != null && runningTaskInfo != null && runningTaskInfo2 != null && getStageOfTask(i) != -1 && getStageOfTask(i2) != -1 && (i6 = runningTaskInfo.displayId) != 0 && i6 == runningTaskInfo2.displayId) {
                windowContainerTransaction.reparent(this.mSplitMultiDisplayHelper.getDisplayRootTaskInfo().token, displayAreaInfo.token, true);
                shellTaskOrganizer.applyTransaction(windowContainerTransaction);
                return;
            }
        }
        if (i2 == -1) {
            startSingleTask(i, bundle3, windowContainerTransaction, remoteTransition);
            return;
        }
        if (!this.mMainStage.mIsActive || !stageTaskListener.mIsActive || !isSplitScreenVisible()) {
            setDividerVisibility(null, false);
        }
        setSideStagePosition(i3, windowContainerTransaction);
        if (bundle3 == null) {
            bundle3 = new Bundle();
        }
        addActivityOptions(bundle3, stageTaskListener);
        Bundle[] bundleArr = {bundle3, bundle2};
        prepareTasksForSplitScreen(new int[]{i, i2}, windowContainerTransaction, bundleArr);
        windowContainerTransaction.startTask(i, bundleArr[0]);
        startWithTask(windowContainerTransaction, i2, bundleArr[1], i5, remoteTransition, instanceId);
    }

    public final void startWithTask(WindowContainerTransaction windowContainerTransaction, int i, Bundle bundle, int i2, RemoteTransition remoteTransition, InstanceId instanceId) {
        ShellTaskOrganizer shellTaskOrganizer = this.mTaskOrganizer;
        StageTaskListener stageTaskListener = this.mMainStage;
        boolean z = stageTaskListener.mIsActive;
        if (!z && !z) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 1229395835454307803L, 3, Boolean.FALSE, SplitScreen.stageTypeToString(stageTaskListener.mId));
            }
            stageTaskListener.mIsActive = true;
        }
        this.mSplitLayout.setDivideRatio(i2);
        updateWindowBounds(this.mSplitLayout, windowContainerTransaction);
        if (shellTaskOrganizer.getRunningTaskInfo(i) != null) {
            int i3 = shellTaskOrganizer.getRunningTaskInfo(i).displayId;
        }
        ActivityManager.RunningTaskInfo displayRootTaskInfo = this.mSplitMultiDisplayHelper.getDisplayRootTaskInfo();
        windowContainerTransaction.reorder(displayRootTaskInfo.token, true);
        windowContainerTransaction.setReparentLeafTaskIfRelaunch(displayRootTaskInfo.token, false);
        setRootForceTranslucent(windowContainerTransaction, false);
        Bundle bundle2 = bundle != null ? bundle : new Bundle();
        addActivityOptions(bundle2, stageTaskListener);
        windowContainerTransaction.startTask(i, bundle2);
        if (this.mPausingTasks.contains(Integer.valueOf(i))) {
            this.mPausingTasks.clear();
        }
        this.mSplitTransitions.startEnterTransition(windowContainerTransaction, remoteTransition, this, 1004, false, i2);
        if (instanceId != null) {
            SplitscreenEventLogger splitscreenEventLogger = this.mLogger;
            splitscreenEventLogger.mEnterSessionId = instanceId;
            splitscreenEventLogger.mEnterReason = 3;
        }
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskListener
    public final boolean supportCompatUI() {
        return false;
    }

    public final void switchSplitPosition(String str) {
        SplitMultiDisplayHelper splitMultiDisplayHelper = this.mSplitMultiDisplayHelper;
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 1399060535595712440L, 0, null);
        }
        SurfaceControl.Transaction transactionAcquire = this.mTransactionPool.acquire();
        this.mTempRect1.setEmpty();
        StageTaskListener topLeftStage = getTopLeftStage();
        StageTaskListener bottomRightStage = getBottomRightStage();
        TouchInterceptLayer touchInterceptLayer = new TouchInterceptLayer("TouchInterceptLayer");
        touchInterceptLayer.inflate(splitMultiDisplayHelper.getDisplayRootTaskInfo(), splitMultiDisplayHelper.getDisplayRootTaskLeash());
        this.mSplitLayout.removeTouchZones();
        notifySplitAnimationStatus(true);
        SplitLayout splitLayout = this.mSplitLayout;
        StageCoordinator$$ExternalSyntheticLambda11 stageCoordinator$$ExternalSyntheticLambda11 = new StageCoordinator$$ExternalSyntheticLambda11();
        stageCoordinator$$ExternalSyntheticLambda11.f$0 = this;
        stageCoordinator$$ExternalSyntheticLambda11.f$1 = topLeftStage;
        stageCoordinator$$ExternalSyntheticLambda11.f$2 = bottomRightStage;
        stageCoordinator$$ExternalSyntheticLambda11.f$3 = touchInterceptLayer;
        VarHandle.storeStoreFence();
        splitLayout.playSwapAnimation(transactionAcquire, topLeftStage, bottomRightStage, stageCoordinator$$ExternalSyntheticLambda11);
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 8065000900149852489L, 0, str);
        }
        SplitscreenEventLogger splitscreenEventLogger = this.mLogger;
        int iReverseSplitPosition = SplitScreenUtils.reverseSplitPosition(this.mSideStagePosition);
        int topChildTaskUid = this.mMainStage.getTopChildTaskUid();
        int i = this.mSideStagePosition;
        int topChildTaskUid2 = this.mSideStage.getTopChildTaskUid();
        boolean zIsLeftRightSplit = isLeftRightSplit();
        if (splitscreenEventLogger.mLoggerSessionId == null) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 7942520113985172790L, 0, null);
                return;
            }
            return;
        }
        splitscreenEventLogger.updateMainStageState(SplitscreenEventLogger.getMainStagePositionFromSplitPosition(iReverseSplitPosition, zIsLeftRightSplit), topChildTaskUid);
        splitscreenEventLogger.updateSideStageState(SplitscreenEventLogger.getSideStagePositionFromSplitPosition(i, zIsLeftRightSplit), topChildTaskUid2);
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 7611404824230378646L, 341, Long.valueOf(splitscreenEventLogger.mLastMainStagePosition), Long.valueOf(splitscreenEventLogger.mLastMainStageUid), Long.valueOf(splitscreenEventLogger.mLastSideStagePosition), Long.valueOf(splitscreenEventLogger.mLastSideStageUid), Long.valueOf(splitscreenEventLogger.mLoggerSessionId.getId()));
        }
        FrameworkStatsLog.write(388, 5, 0, 0, 0.0f, splitscreenEventLogger.mLastMainStagePosition, splitscreenEventLogger.mLastMainStageUid, splitscreenEventLogger.mLastSideStagePosition, splitscreenEventLogger.mLastSideStageUid, 0, splitscreenEventLogger.mLoggerSessionId.getId());
    }

    public final void updateRecentTasksSplitPair() {
        if (!this.mShouldUpdateRecents || !this.mPausingTasks.isEmpty()) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 1621558214698676699L, 0, !this.mShouldUpdateRecents ? "shouldn't update" : "no pausing tasks");
            }
        } else {
            Optional optional = this.mRecentTasks;
            StageCoordinator$$ExternalSyntheticLambda0 stageCoordinator$$ExternalSyntheticLambda0 = new StageCoordinator$$ExternalSyntheticLambda0(2);
            stageCoordinator$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            optional.ifPresent(stageCoordinator$$ExternalSyntheticLambda0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void updateSurfaceBounds(com.android.wm.shell.common.split.SplitLayout r18, android.view.SurfaceControl.Transaction r19, boolean r20) {
        /*
            Method dump skipped, instruction units count: 658
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.splitscreen.StageCoordinator.updateSurfaceBounds(com.android.wm.shell.common.split.SplitLayout, android.view.SurfaceControl$Transaction, boolean):void");
    }

    public final boolean updateWindowBounds(SplitLayout splitLayout, WindowContainerTransaction windowContainerTransaction) {
        boolean z;
        StageTaskListener topLeftStage = getTopLeftStage();
        StageTaskListener bottomRightStage = getBottomRightStage();
        ActivityManager.RunningTaskInfo runningTaskInfo = topLeftStage.mRootTaskInfo;
        ActivityManager.RunningTaskInfo runningTaskInfo2 = bottomRightStage.mRootTaskInfo;
        if (splitLayout.getTopLeftBounds().equals(splitLayout.getTopLeftContentBounds()) && runningTaskInfo.token.equals(splitLayout.mWinToken1)) {
            z = false;
        } else {
            splitLayout.setTaskBounds(windowContainerTransaction, runningTaskInfo, splitLayout.getTopLeftBounds());
            splitLayout.getTopLeftContentBounds().set(splitLayout.getTopLeftBounds());
            splitLayout.mWinToken1 = runningTaskInfo.token;
            z = true;
        }
        if (!splitLayout.getBottomRightBounds().equals((Rect) splitLayout.mContentBounds.getLast()) || !runningTaskInfo2.token.equals(splitLayout.mWinToken2)) {
            splitLayout.setTaskBounds(windowContainerTransaction, runningTaskInfo2, splitLayout.getBottomRightBounds());
            ((Rect) splitLayout.mContentBounds.getLast()).set(splitLayout.getBottomRightBounds());
            splitLayout.mWinToken2 = runningTaskInfo2.token;
            z = true;
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -2337050910502079842L, 0, String.valueOf(splitLayout.getTopLeftBounds()), String.valueOf(splitLayout.getBottomRightBounds()));
        }
        return z;
    }

    public boolean willSleepOnFold() {
        FoldLockSettingsObserver foldLockSettingsObserver = this.mFoldLockSettingsObserver;
        return foldLockSettingsObserver != null && foldLockSettingsObserver.isSleepOnFold();
    }

    public final StageTaskListener getStageOfTask(ActivityManager.RunningTaskInfo runningTaskInfo) {
        StageTaskListener stageTaskListener = this.mMainStage;
        ActivityManager.RunningTaskInfo runningTaskInfo2 = stageTaskListener.mRootTaskInfo;
        if (runningTaskInfo2 != null && runningTaskInfo.parentTaskId == runningTaskInfo2.taskId) {
            return stageTaskListener;
        }
        StageTaskListener stageTaskListener2 = this.mSideStage;
        ActivityManager.RunningTaskInfo runningTaskInfo3 = stageTaskListener2.mRootTaskInfo;
        if (runningTaskInfo3 == null || runningTaskInfo.parentTaskId != runningTaskInfo3.taskId) {
            return null;
        }
        return stageTaskListener2;
    }
}
