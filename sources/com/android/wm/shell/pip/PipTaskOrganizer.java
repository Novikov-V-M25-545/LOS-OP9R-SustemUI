package com.android.wm.shell.pip;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.app.PictureInPictureParams;
import android.app.RemoteAction;
import android.app.TaskInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.SystemProperties;
import android.util.RotationUtils;
import android.view.Choreographer;
import android.view.SurfaceControl;
import android.window.DesktopExperienceFlags;
import android.window.DisplayAreaInfo;
import android.window.TaskSnapshot;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.R;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ScreenshotUtils;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.common.pip.PipMenuController;
import com.android.wm.shell.common.pip.PipPerfHintController;
import com.android.wm.shell.common.pip.PipUiEventLogger;
import com.android.wm.shell.common.pip.PipUtils;
import com.android.wm.shell.desktopmode.DesktopModeUtils;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.pip.PipAnimationController;
import com.android.wm.shell.pip.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip.PipTransitionController;
import com.android.wm.shell.pip.phone.PhonePipMenuController;
import com.android.wm.shell.pip.phone.PipController;
import com.android.wm.shell.pip.phone.PipController$$ExternalSyntheticLambda1;
import com.android.wm.shell.pip.phone.PipResizeGestureHandler$$ExternalSyntheticLambda0;
import com.android.wm.shell.pip.phone.PipResizeGestureHandler$$ExternalSyntheticLambda2;
import com.android.wm.shell.pip.phone.PipTouchHandler;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.animation.Interpolators;
import com.android.wm.shell.shared.pip.PipContentOverlay;
import com.android.wm.shell.shared.pip.PipFlags;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.StringJoiner;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import kotlin.Lazy;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PipTaskOrganizer implements ShellTaskOrganizer.TaskListener, DisplayController.OnDisplaysChangedListener {
    public static final int EXTRA_CONTENT_OVERLAY_FADE_OUT_DELAY_MS = SystemProperties.getInt("persist.wm.debug.extra_content_overlay_fade_out_delay_ms", 400);
    public final Rect mAppBounds;
    public final Context mContext;
    public final int mCrossFadeAnimationDuration;
    public int mCurrentRotation;
    public ActivityManager.RunningTaskInfo mDeferredTaskInfo;
    public final Optional mDesktopUserRepositoriesOptional;
    public final DisplayController mDisplayController;
    public final int mEnterAnimationDuration;
    public final int mExitAnimationDuration;
    public SurfaceControl mLeash;
    public final ShellExecutor mMainExecutor;
    public int mNextRotation;
    public PipController$$ExternalSyntheticLambda1 mOnDisplayIdChangeCallback;
    public PictureInPictureParams mPictureInPictureParams;
    public final AnonymousClass1 mPipAnimationCallback;
    public final PipAnimationController mPipAnimationController;
    public final PipBoundsAlgorithm mPipBoundsAlgorithm;
    public final PipBoundsState mPipBoundsState;
    public final PipDisplayLayoutState mPipDisplayLayoutState;
    public PipResizeGestureHandler$$ExternalSyntheticLambda2 mPipFinishResizeWCTRunnable;
    public final PipMenuController mPipMenuController;
    public SurfaceControl mPipOverlay;
    public final PipParamsChangedForwarder mPipParamsChangedForwarder;
    public final PipPerfHintController mPipPerfHintController;
    public final AnonymousClass3 mPipTransactionHandler;
    final PipTransitionController.PipTransitionCallback mPipTransitionCallback;
    public final PipTransitionController mPipTransitionController;
    public final PipTransitionState mPipTransitionState;
    public final PipUiEventLogger mPipUiEventLoggerLogger;
    public final RootTaskDisplayAreaOrganizer mRootTaskDisplayAreaOrganizer;
    public final Optional mSplitScreenOptional;
    public PipSurfaceTransactionHelper.SurfaceControlTransactionFactory mSurfaceControlTransactionFactory;
    public final PipSurfaceTransactionHelper mSurfaceTransactionHelper;
    public Rect mSwipeSourceRectHint;
    public final SyncTransactionQueue mSyncTransactionQueue;
    public ActivityManager.RunningTaskInfo mTaskInfo;
    public final ShellTaskOrganizer mTaskOrganizer;
    public WindowContainerToken mToken;
    public boolean mWaitForFixedRotation;

    /* JADX INFO: renamed from: com.android.wm.shell.pip.PipTaskOrganizer$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends PipAnimationController.PipAnimationCallback {
        public boolean mIsCancelled;
        public PipPerfHintController.PipHighPerfSession mPipHighPerfSession;
        public /* synthetic */ PipTaskOrganizer this$0;

        @Override // com.android.wm.shell.pip.PipAnimationController.PipAnimationCallback
        public final void onPipAnimationCancel(PipAnimationController.PipTransitionAnimator pipTransitionAnimator) {
            SurfaceControl surfaceControl;
            PipTaskOrganizer pipTaskOrganizer = this.this$0;
            int transitionDirection = pipTransitionAnimator.getTransitionDirection();
            this.mIsCancelled = true;
            if (PipAnimationController.isInPipDirection(transitionDirection) && (surfaceControl = pipTaskOrganizer.mPipOverlay) != null) {
                pipTaskOrganizer.fadeOutAndRemoveOverlay(surfaceControl, true);
            }
            pipTaskOrganizer.mPipTransitionController.sendOnPipTransitionCancelled$1(transitionDirection);
        }

        @Override // com.android.wm.shell.pip.PipAnimationController.PipAnimationCallback
        public final void onPipAnimationEnd(TaskInfo taskInfo, SurfaceControl.Transaction transaction, PipAnimationController.PipTransitionAnimator pipTransitionAnimator) {
            SurfaceControl surfaceControl;
            PipTaskOrganizer pipTaskOrganizer = this.this$0;
            PipPerfHintController.PipHighPerfSession pipHighPerfSession = this.mPipHighPerfSession;
            if (pipHighPerfSession != null) {
                pipHighPerfSession.close();
                this.mPipHighPerfSession = null;
            }
            int transitionDirection = pipTransitionAnimator.getTransitionDirection();
            if (this.mIsCancelled) {
                pipTaskOrganizer.sendOnPipTransitionFinished(transitionDirection);
                PipResizeGestureHandler$$ExternalSyntheticLambda2 pipResizeGestureHandler$$ExternalSyntheticLambda2 = pipTaskOrganizer.mPipFinishResizeWCTRunnable;
                if (pipResizeGestureHandler$$ExternalSyntheticLambda2 != null) {
                    pipResizeGestureHandler$$ExternalSyntheticLambda2.run();
                    pipTaskOrganizer.mPipFinishResizeWCTRunnable = null;
                    return;
                }
                return;
            }
            int animationType = pipTransitionAnimator.getAnimationType();
            Rect rect = pipTransitionAnimator.mDestinationBounds;
            boolean z = true;
            if (PipAnimationController.isInPipDirection(transitionDirection) && (surfaceControl = pipTaskOrganizer.mPipOverlay) != null) {
                pipTaskOrganizer.fadeOutAndRemoveOverlay(surfaceControl, true);
            }
            if (pipTaskOrganizer.mWaitForFixedRotation && animationType == 0 && transitionDirection == 2) {
                pipTaskOrganizer.mSurfaceTransactionHelper.round(transaction, pipTaskOrganizer.mLeash, pipTaskOrganizer.isInPip());
                return;
            }
            int i = 0;
            if (!PipAnimationController.isOutPipDirection(transitionDirection) && transitionDirection != 5) {
                z = false;
            }
            if (pipTaskOrganizer.mPipTransitionState.mState != 5 || z) {
                Executor executor = pipTaskOrganizer.mMainExecutor;
                PipTaskOrganizer$1$$ExternalSyntheticLambda1 pipTaskOrganizer$1$$ExternalSyntheticLambda1 = new PipTaskOrganizer$1$$ExternalSyntheticLambda1();
                pipTaskOrganizer$1$$ExternalSyntheticLambda1.f$0 = pipTaskOrganizer;
                VarHandle.storeStoreFence();
                transaction.addTransactionCommittedListener(executor, pipTaskOrganizer$1$$ExternalSyntheticLambda1);
                PipTaskOrganizer$1$$ExternalSyntheticLambda2 pipTaskOrganizer$1$$ExternalSyntheticLambda2 = new PipTaskOrganizer$1$$ExternalSyntheticLambda2();
                pipTaskOrganizer$1$$ExternalSyntheticLambda2.f$0 = this;
                pipTaskOrganizer$1$$ExternalSyntheticLambda2.f$1 = transaction;
                pipTaskOrganizer$1$$ExternalSyntheticLambda2.f$2 = rect;
                pipTaskOrganizer$1$$ExternalSyntheticLambda2.f$3 = transitionDirection;
                pipTaskOrganizer$1$$ExternalSyntheticLambda2.f$4 = animationType;
                VarHandle.storeStoreFence();
                if (!pipTaskOrganizer.mPipMenuController.isMenuVisible()) {
                    pipTaskOrganizer$1$$ExternalSyntheticLambda2.run();
                    return;
                }
                Choreographer choreographer = Choreographer.getInstance();
                PipTaskOrganizer$$ExternalSyntheticLambda11 pipTaskOrganizer$$ExternalSyntheticLambda11 = new PipTaskOrganizer$$ExternalSyntheticLambda11(i);
                pipTaskOrganizer$$ExternalSyntheticLambda11.f$0 = pipTaskOrganizer;
                pipTaskOrganizer$$ExternalSyntheticLambda11.f$1 = pipTaskOrganizer$1$$ExternalSyntheticLambda2;
                VarHandle.storeStoreFence();
                choreographer.postCallback(4, pipTaskOrganizer$$ExternalSyntheticLambda11, null);
            }
        }

        @Override // com.android.wm.shell.pip.PipAnimationController.PipAnimationCallback
        public final void onPipAnimationStart(PipAnimationController.PipTransitionAnimator pipTransitionAnimator) {
            PipTaskOrganizer pipTaskOrganizer = this.this$0;
            PipPerfHintController pipPerfHintController = pipTaskOrganizer.mPipPerfHintController;
            if (pipPerfHintController != null) {
                PipTaskOrganizer$$ExternalSyntheticLambda2 pipTaskOrganizer$$ExternalSyntheticLambda2 = new PipTaskOrganizer$$ExternalSyntheticLambda2(1);
                pipTaskOrganizer$$ExternalSyntheticLambda2.f$0 = this;
                VarHandle.storeStoreFence();
                this.mPipHighPerfSession = pipPerfHintController.startSession(pipTaskOrganizer$$ExternalSyntheticLambda2, "PipTaskOrganizer::mPipAnimationCallback");
            }
            int transitionDirection = pipTransitionAnimator.getTransitionDirection();
            this.mIsCancelled = false;
            if (transitionDirection == 2) {
                pipTaskOrganizer.mPipTransitionState.setTransitionState(3);
            }
            pipTaskOrganizer.mPipTransitionController.sendOnPipTransitionStarted$1(transitionDirection);
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.pip.PipTaskOrganizer$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 extends PipAnimationController.PipTransactionHandler {
        public /* synthetic */ PipTaskOrganizer this$0;

        @Override // com.android.wm.shell.pip.PipAnimationController.PipTransactionHandler
        public final boolean handlePipTransaction(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, Rect rect, float f) {
            PipMenuController pipMenuController = this.this$0.mPipMenuController;
            if (!pipMenuController.isMenuVisible()) {
                return false;
            }
            pipMenuController.movePipMenu(rect, transaction, surfaceControl);
            return true;
        }
    }

    public PipTaskOrganizer(Context context, ShellInit shellInit, SyncTransactionQueue syncTransactionQueue, PipTransitionState pipTransitionState, PipBoundsState pipBoundsState, PipDisplayLayoutState pipDisplayLayoutState, PipBoundsAlgorithm pipBoundsAlgorithm, PhonePipMenuController phonePipMenuController, PipAnimationController pipAnimationController, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, PipTransitionController pipTransitionController, PipParamsChangedForwarder pipParamsChangedForwarder, Optional optional, Optional optional2, Optional optional3, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, DisplayController displayController, PipUiEventLogger pipUiEventLogger, ShellTaskOrganizer shellTaskOrganizer, ShellExecutor shellExecutor) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mPipAnimationCallback = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mPipTransitionCallback = anonymousClass2;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mPipTransactionHandler = anonymousClass3;
        this.mAppBounds = new Rect();
        this.mContext = context;
        this.mSyncTransactionQueue = syncTransactionQueue;
        this.mPipTransitionState = pipTransitionState;
        this.mPipBoundsState = pipBoundsState;
        this.mPipDisplayLayoutState = pipDisplayLayoutState;
        this.mPipBoundsAlgorithm = pipBoundsAlgorithm;
        this.mPipMenuController = phonePipMenuController;
        this.mPipTransitionController = pipTransitionController;
        this.mPipParamsChangedForwarder = pipParamsChangedForwarder;
        this.mEnterAnimationDuration = context.getResources().getInteger(R.integer.config_pipEnterAnimationDuration);
        this.mExitAnimationDuration = context.getResources().getInteger(R.integer.config_pipExitAnimationDuration);
        this.mCrossFadeAnimationDuration = context.getResources().getInteger(R.integer.config_pipCrossfadeAnimationDuration);
        this.mSurfaceTransactionHelper = pipSurfaceTransactionHelper;
        this.mPipAnimationController = pipAnimationController;
        this.mPipUiEventLoggerLogger = pipUiEventLogger;
        this.mSurfaceControlTransactionFactory = new PipSurfaceTransactionHelper.VsyncSurfaceControlTransactionFactory();
        this.mSplitScreenOptional = optional;
        this.mPipPerfHintController = (PipPerfHintController) optional2.orElse(null);
        this.mDesktopUserRepositoriesOptional = optional3;
        this.mRootTaskDisplayAreaOrganizer = rootTaskDisplayAreaOrganizer;
        this.mDisplayController = displayController;
        this.mTaskOrganizer = shellTaskOrganizer;
        this.mMainExecutor = shellExecutor;
        Lazy lazy = PipFlags.isPip2ExperimentEnabled$delegate;
        if (PipFlags.Companion.isPip2ExperimentEnabled()) {
            return;
        }
        PipTaskOrganizer$$ExternalSyntheticLambda0 pipTaskOrganizer$$ExternalSyntheticLambda0 = new PipTaskOrganizer$$ExternalSyntheticLambda0(0);
        pipTaskOrganizer$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(pipTaskOrganizer$$ExternalSyntheticLambda0, this);
    }

    public static void logRemoteActions(PictureInPictureParams pictureInPictureParams) {
        StringJoiner stringJoiner = new StringJoiner("|", "[", "]");
        if (pictureInPictureParams.hasSetActions()) {
            List<RemoteAction> actions = pictureInPictureParams.getActions();
            PipTaskOrganizer$$ExternalSyntheticLambda2 pipTaskOrganizer$$ExternalSyntheticLambda2 = new PipTaskOrganizer$$ExternalSyntheticLambda2(0);
            pipTaskOrganizer$$ExternalSyntheticLambda2.f$0 = stringJoiner;
            VarHandle.storeStoreFence();
            actions.forEach(pipTaskOrganizer$$ExternalSyntheticLambda2);
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -348090866542953596L, 0, "PipTaskOrganizer", String.valueOf(stringJoiner.toString()));
        }
    }

    public final void applyFinishBoundsResize(WindowContainerTransaction windowContainerTransaction, int i, boolean z) {
        if (i != 4) {
            this.mTaskOrganizer.applyTransaction(windowContainerTransaction);
            return;
        }
        Optional optional = this.mSplitScreenOptional;
        PipTaskOrganizer$$ExternalSyntheticLambda9 pipTaskOrganizer$$ExternalSyntheticLambda9 = new PipTaskOrganizer$$ExternalSyntheticLambda9();
        pipTaskOrganizer$$ExternalSyntheticLambda9.f$0 = this;
        pipTaskOrganizer$$ExternalSyntheticLambda9.f$1 = z;
        pipTaskOrganizer$$ExternalSyntheticLambda9.f$2 = windowContainerTransaction;
        VarHandle.storeStoreFence();
        optional.ifPresent(pipTaskOrganizer$$ExternalSyntheticLambda9);
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskListener
    public final void attachChildSurfaceToTask(int i, SurfaceControl.Builder builder) {
        builder.setParent(findTaskSurface$2(i));
    }

    public final SurfaceControl.Transaction createFinishResizeSurfaceTransaction(Rect rect) {
        SurfaceControl.Transaction transaction = ((PipSurfaceTransactionHelper.VsyncSurfaceControlTransactionFactory) this.mSurfaceControlTransactionFactory).getTransaction();
        SurfaceControl surfaceControl = this.mLeash;
        PipSurfaceTransactionHelper pipSurfaceTransactionHelper = this.mSurfaceTransactionHelper;
        pipSurfaceTransactionHelper.cropAndPosition(rect, transaction, surfaceControl);
        pipSurfaceTransactionHelper.resetScale(rect, transaction, this.mLeash);
        pipSurfaceTransactionHelper.round(transaction, this.mLeash, PipTransitionState.isInPip(this.mPipTransitionState.mState));
        return transaction;
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskListener
    public final void dump$1(String str, PrintWriter printWriter) {
        String strConcat = str.concat("  ");
        printWriter.println(str.concat("PipTaskOrganizer"));
        printWriter.println(strConcat + "mTaskInfo=" + this.mTaskInfo);
        StringBuilder sb = new StringBuilder();
        sb.append(strConcat);
        sb.append("mToken=");
        sb.append(this.mToken);
        sb.append(" binder=");
        WindowContainerToken windowContainerToken = this.mToken;
        sb.append(windowContainerToken != null ? windowContainerToken.asBinder() : null);
        printWriter.println(sb.toString());
        printWriter.println(strConcat + "mLeash=" + this.mLeash);
        printWriter.println(strConcat + "mPipOverlay=" + this.mPipOverlay);
        printWriter.println(strConcat + "mState=" + this.mPipTransitionState.mState);
        printWriter.println(strConcat + "mPictureInPictureParams=" + this.mPictureInPictureParams);
        this.mPipTransitionController.dump$1(strConcat, printWriter);
        if (this.mPipPerfHintController != null) {
            String strConcat2 = strConcat.concat("  ");
            printWriter.println(strConcat.concat("PipPerfHintController"));
            printWriter.println(strConcat2 + "activeSessionCount=" + PipPerfHintController.PipHighPerfSession.sActiveSessions.size());
        }
    }

    public void enterPipWithAlphaAnimation(Rect rect, long j) {
        SurfaceControl.Transaction transaction = ((PipSurfaceTransactionHelper.VsyncSurfaceControlTransactionFactory) this.mSurfaceControlTransactionFactory).getTransaction();
        transaction.setAlpha(this.mLeash, 0.0f);
        transaction.apply();
        SurfaceControl.Transaction transaction2 = ((PipSurfaceTransactionHelper.VsyncSurfaceControlTransactionFactory) this.mSurfaceControlTransactionFactory).getTransaction();
        SurfaceControl surfaceControl = this.mLeash;
        PipSurfaceTransactionHelper pipSurfaceTransactionHelper = this.mSurfaceTransactionHelper;
        pipSurfaceTransactionHelper.cropAndPosition(rect, transaction2, surfaceControl);
        pipSurfaceTransactionHelper.round(transaction2, this.mLeash, true);
        this.mPipTransitionState.setTransitionState(2);
        PipTaskOrganizer$$ExternalSyntheticLambda3 pipTaskOrganizer$$ExternalSyntheticLambda3 = new PipTaskOrganizer$$ExternalSyntheticLambda3();
        pipTaskOrganizer$$ExternalSyntheticLambda3.f$0 = this;
        pipTaskOrganizer$$ExternalSyntheticLambda3.f$1 = rect;
        pipTaskOrganizer$$ExternalSyntheticLambda3.f$2 = j;
        VarHandle.storeStoreFence();
        this.mPipMenuController.attach(this.mLeash);
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.setActivityWindowingMode(this.mToken, 0);
        windowContainerTransaction.setBounds(this.mToken, rect);
        windowContainerTransaction.setBoundsChangeTransaction(this.mToken, transaction2);
        SyncTransactionQueue syncTransactionQueue = this.mSyncTransactionQueue;
        syncTransactionQueue.queue(windowContainerTransaction);
        PipTaskOrganizer$$ExternalSyntheticLambda5 pipTaskOrganizer$$ExternalSyntheticLambda5 = new PipTaskOrganizer$$ExternalSyntheticLambda5(0);
        pipTaskOrganizer$$ExternalSyntheticLambda5.f$0 = pipTaskOrganizer$$ExternalSyntheticLambda3;
        VarHandle.storeStoreFence();
        syncTransactionQueue.runInSync(pipTaskOrganizer$$ExternalSyntheticLambda5);
    }

    public final void exitPip(int i, boolean z) {
        int i2;
        boolean z2;
        Rect displayBounds;
        PipTransitionState pipTransitionState = this.mPipTransitionState;
        if (!PipTransitionState.isInPip(pipTransitionState.mState) || (i2 = pipTransitionState.mState) == 5 || (z2 = pipTransitionState.mInSwipePipToHomeTransition) || this.mToken == null) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[5]) {
                ProtoLogImpl_1322769534.wtf(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 3348915206862418870L, 4, "PipTaskOrganizer", Long.valueOf(pipTransitionState.mState), String.valueOf(this.mToken));
                return;
            }
            return;
        }
        PipTransitionController pipTransitionController = this.mPipTransitionController;
        if (i2 == 3 && !z2) {
            PipTaskOrganizer$$ExternalSyntheticLambda10 pipTaskOrganizer$$ExternalSyntheticLambda10 = new PipTaskOrganizer$$ExternalSyntheticLambda10();
            pipTaskOrganizer$$ExternalSyntheticLambda10.f$0 = this;
            pipTaskOrganizer$$ExternalSyntheticLambda10.f$1 = i;
            pipTaskOrganizer$$ExternalSyntheticLambda10.f$2 = z;
            VarHandle.storeStoreFence();
            pipTransitionController.end(pipTaskOrganizer$$ExternalSyntheticLambda10);
            return;
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 782274582501407908L, 0, String.valueOf(this.mTaskInfo.topActivity), String.valueOf(pipTransitionState));
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        PictureInPictureParams pictureInPictureParams = this.mPictureInPictureParams;
        if (pictureInPictureParams != null && pictureInPictureParams.isLaunchIntoPip()) {
            windowContainerTransaction.startTask(this.mTaskInfo.launchIntoPipHostTaskId, (Bundle) null);
            this.mTaskOrganizer.applyTransaction(windowContainerTransaction);
            removePip();
            return;
        }
        if (this.mLeash == null) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 2329284483158324524L, 0, null);
                return;
            }
            return;
        }
        boolean zIsPipExitingToDesktopMode = isPipExitingToDesktopMode();
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        if (zIsPipExitingToDesktopMode) {
            displayBounds = (Rect) ((DesktopRepository) this.mDesktopUserRepositoriesOptional.map(new PipTaskOrganizer$$ExternalSyntheticLambda4()).orElse(null)).boundsBeforeMinimizeByTaskId.removeReturnOld(this.mTaskInfo.taskId);
            if (displayBounds == null) {
                displayBounds = DesktopModeUtils.calculateInitialBounds$default(this.mDisplayController.getDisplayLayout(this.mTaskInfo.displayId), this.mTaskInfo, DesktopModeUtils.DESKTOP_MODE_INITIAL_BOUNDS_SCALE, 0, null, 24);
            }
        } else {
            displayBounds = pipBoundsState.mPipDisplayLayoutState.getDisplayBounds();
        }
        Rect rect = new Rect(displayBounds);
        if (!this.mSplitScreenOptional.isEmpty()) {
            SplitScreenController splitScreenController = (SplitScreenController) this.mSplitScreenOptional.get();
            int i3 = this.mTaskInfo.lastParentTaskIdBeforePip;
            int splitPosition = i3 > 0 ? splitScreenController.getSplitPosition(i3) : -1;
            if (splitPosition != -1 || z) {
                Rect rect2 = new Rect();
                Rect rect3 = new Rect();
                splitScreenController.getStageBounds(rect2, rect3);
                if (z) {
                    if (!this.mSplitScreenOptional.isPresent() || ((SplitScreenController) this.mSplitScreenOptional.get()).getActivateSplitPosition(this.mTaskInfo) != 0) {
                        rect2 = rect3;
                    }
                    rect.set(rect2);
                } else {
                    if (splitPosition != 0) {
                        rect2 = rect3;
                    }
                    rect.set(rect2);
                }
            }
        }
        if (Transitions.SHELL_TRANSITIONS_ROTATION) {
            windowContainerTransaction.setWindowingMode(this.mToken, getOutPipWindowingMode());
            windowContainerTransaction.setBounds(this.mToken, (Rect) null);
        } else {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 7638765887972195355L, 0, String.valueOf(this.mTaskInfo.topActivity), String.valueOf(rect));
            }
            SurfaceControl.Transaction transaction = ((PipSurfaceTransactionHelper.VsyncSurfaceControlTransactionFactory) this.mSurfaceControlTransactionFactory).getTransaction();
            SurfaceControl surfaceControl = this.mLeash;
            Rect bounds = pipBoundsState.getBounds();
            PipSurfaceTransactionHelper pipSurfaceTransactionHelper = this.mSurfaceTransactionHelper;
            pipSurfaceTransactionHelper.mTmpDestinationRectF.set(bounds);
            pipSurfaceTransactionHelper.scale(transaction, surfaceControl, rect, pipSurfaceTransactionHelper.mTmpDestinationRectF, 0.0f, true);
            transaction.setWindowCrop(this.mLeash, rect.width(), rect.height());
            windowContainerTransaction.setActivityWindowingMode(this.mToken, 1);
            windowContainerTransaction.setBounds(this.mToken, rect);
            windowContainerTransaction.setBoundsChangeTransaction(this.mToken, transaction);
        }
        pipTransitionState.setTransitionState(5);
        if (z && this.mSplitScreenOptional.isPresent()) {
            windowContainerTransaction.setWindowingMode(this.mToken, 0);
            ((SplitScreenController) this.mSplitScreenOptional.get()).onPipExpandToSplit(windowContainerTransaction, this.mTaskInfo);
            pipTransitionController.startExitTransition(1002, windowContainerTransaction, rect);
        } else {
            if (this.mSplitScreenOptional.isPresent()) {
                SplitScreenController splitScreenController2 = (SplitScreenController) this.mSplitScreenOptional.get();
                if (splitScreenController2.isTaskInSplitScreen$1(this.mTaskInfo.lastParentTaskIdBeforePip)) {
                    splitScreenController2.prepareExitSplitScreen(splitScreenController2.getStageOfTask(this.mTaskInfo.lastParentTaskIdBeforePip), 2, windowContainerTransaction);
                }
            }
            pipTransitionController.startExitTransition(1001, windowContainerTransaction, rect);
        }
    }

    public final void fadeOutAndRemoveOverlay(final SurfaceControl surfaceControl, boolean z) {
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(this.mCrossFadeAnimationDuration);
        PipTaskOrganizer$$ExternalSyntheticLambda6 pipTaskOrganizer$$ExternalSyntheticLambda6 = new PipTaskOrganizer$$ExternalSyntheticLambda6();
        pipTaskOrganizer$$ExternalSyntheticLambda6.f$0 = this;
        pipTaskOrganizer$$ExternalSyntheticLambda6.f$1 = surfaceControl;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(pipTaskOrganizer$$ExternalSyntheticLambda6);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.pip.PipTaskOrganizer.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                PipTaskOrganizer.this.removeContentOverlay(surfaceControl);
            }
        });
        valueAnimatorOfFloat.setStartDelay(z ? 500L : EXTRA_CONTENT_OVERLAY_FADE_OUT_DELAY_MS);
        valueAnimatorOfFloat.start();
    }

    public final SurfaceControl findTaskSurface$2(int i) {
        SurfaceControl surfaceControl;
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskInfo;
        if (runningTaskInfo == null || (surfaceControl = this.mLeash) == null || runningTaskInfo.taskId != i) {
            throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "There is no surface for taskId="));
        }
        return surfaceControl;
    }

    public final void finishResize(SurfaceControl.Transaction transaction, Rect rect, int i, int i2) {
        PictureInPictureParams pictureInPictureParams;
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        Rect rect2 = new Rect(pipBoundsState.getBounds());
        pipBoundsState.setBounds(rect);
        int i3 = 1;
        boolean z = false;
        if (i == 5) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -2824616701459812156L, 0, String.valueOf(this.mTaskInfo.topActivity), String.valueOf(this.mPipTransitionState));
            }
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            windowContainerTransaction.setBounds(this.mToken, (Rect) null);
            windowContainerTransaction.setWindowingMode(this.mToken, getOutPipWindowingMode());
            windowContainerTransaction.reorder(this.mToken, false);
            this.mPipTransitionController.startExitTransition(1003, windowContainerTransaction, null);
            return;
        }
        if (PipAnimationController.isInPipDirection(i) && i2 == 1) {
            finishResizeForMenu(rect);
            return;
        }
        WindowContainerTransaction windowContainerTransaction2 = new WindowContainerTransaction();
        prepareFinishResizeTransaction(rect, i, transaction, windowContainerTransaction2);
        SyncTransactionQueue syncTransactionQueue = this.mSyncTransactionQueue;
        if ((i != 7 && i != 6 && i != 8) || (pictureInPictureParams = this.mPictureInPictureParams) == null || pictureInPictureParams.isSeamlessResizeEnabled()) {
            if (this.mSplitScreenOptional.isPresent() && ((SplitScreenController) this.mSplitScreenOptional.get()).getActivateSplitPosition(this.mTaskInfo) == 0) {
                z = true;
            }
            applyFinishBoundsResize(windowContainerTransaction2, i, z);
            if (i == 4) {
                PipTaskOrganizer$$ExternalSyntheticLambda5 pipTaskOrganizer$$ExternalSyntheticLambda5 = new PipTaskOrganizer$$ExternalSyntheticLambda5(i3);
                pipTaskOrganizer$$ExternalSyntheticLambda5.f$0 = transaction;
                VarHandle.storeStoreFence();
                syncTransactionQueue.runInSync(pipTaskOrganizer$$ExternalSyntheticLambda5);
            }
        } else {
            rect2.offsetTo(0, 0);
            Rect rect3 = new Rect(0, 0, rect.width(), rect.height());
            SurfaceControl.Transaction transaction2 = ((PipSurfaceTransactionHelper.VsyncSurfaceControlTransactionFactory) this.mSurfaceControlTransactionFactory).getTransaction();
            SurfaceControl surfaceControl = this.mLeash;
            SurfaceControl surfaceControlTakeScreenshot = ScreenshotUtils.takeScreenshot(transaction2, surfaceControl, surfaceControl, rect2, 2147483645);
            if (surfaceControlTakeScreenshot != null) {
                syncTransactionQueue.queue(windowContainerTransaction2);
                PipTaskOrganizer$$ExternalSyntheticLambda7 pipTaskOrganizer$$ExternalSyntheticLambda7 = new PipTaskOrganizer$$ExternalSyntheticLambda7();
                pipTaskOrganizer$$ExternalSyntheticLambda7.f$0 = this;
                pipTaskOrganizer$$ExternalSyntheticLambda7.f$1 = surfaceControlTakeScreenshot;
                pipTaskOrganizer$$ExternalSyntheticLambda7.f$2 = rect2;
                pipTaskOrganizer$$ExternalSyntheticLambda7.f$3 = rect3;
                VarHandle.storeStoreFence();
                syncTransactionQueue.runInSync(pipTaskOrganizer$$ExternalSyntheticLambda7);
            } else {
                applyFinishBoundsResize(windowContainerTransaction2, i, false);
            }
        }
        finishResizeForMenu(rect);
    }

    public final void finishResizeForMenu(Rect rect) {
        if (isInPip()) {
            PipMenuController pipMenuController = this.mPipMenuController;
            pipMenuController.movePipMenu(rect, null, null);
            pipMenuController.updateMenuBounds(rect);
        }
    }

    public final int getOutPipWindowingMode() {
        if (!isPipExitingToDesktopMode()) {
            return 0;
        }
        DisplayAreaInfo displayAreaInfo = this.mRootTaskDisplayAreaOrganizer.getDisplayAreaInfo(this.mTaskInfo.displayId);
        return (displayAreaInfo == null || displayAreaInfo.configuration.windowConfiguration.getWindowingMode() != 5) ? 5 : 0;
    }

    public final boolean isInPip() {
        return PipTransitionState.isInPip(this.mPipTransitionState.mState);
    }

    public final boolean isPipExitingToDesktopMode() {
        DesktopRepository desktopRepository = (DesktopRepository) this.mDesktopUserRepositoriesOptional.map(new PipTaskOrganizer$$ExternalSyntheticLambda4()).orElse(null);
        if (!DesktopExperienceFlags.ENABLE_DESKTOP_WINDOWING_PIP.isTrue() || desktopRepository == null) {
            return false;
        }
        if (desktopRepository.isAnyDeskActive(this.mTaskInfo.displayId)) {
            return true;
        }
        DisplayAreaInfo displayAreaInfo = this.mRootTaskDisplayAreaOrganizer.getDisplayAreaInfo(this.mTaskInfo.displayId);
        return displayAreaInfo != null && displayAreaInfo.configuration.windowConfiguration.getWindowingMode() == 5;
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public final void onDisplayConfigurationChanged(int i, Configuration configuration) {
        this.mCurrentRotation = configuration.windowConfiguration.getRotation();
    }

    public final void onExitPipFinished(TaskInfo taskInfo) {
        PipController$$ExternalSyntheticLambda1 pipController$$ExternalSyntheticLambda1;
        boolean z = ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1];
        PipTransitionState pipTransitionState = this.mPipTransitionState;
        if (z) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 7149452265929981864L, 0, String.valueOf(taskInfo.topActivity), String.valueOf(pipTransitionState), String.valueOf(this.mLeash));
        }
        if (this.mLeash == null) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[3]) {
                ProtoLogImpl_1322769534.w(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 3082465182618566532L, 0, null);
                return;
            }
            return;
        }
        this.mWaitForFixedRotation = false;
        SurfaceControl surfaceControl = this.mPipOverlay;
        if (surfaceControl != null) {
            removeContentOverlay(surfaceControl);
            this.mPipOverlay = null;
        }
        if (pipTransitionState.mState != 0) {
            SurfaceControl.Transaction transaction = ((PipSurfaceTransactionHelper.VsyncSurfaceControlTransactionFactory) this.mSurfaceControlTransactionFactory).getTransaction();
            SurfaceControl surfaceControl2 = this.mLeash;
            this.mSurfaceTransactionHelper.getClass();
            transaction.setShadowRadius(surfaceControl2, 0.0f);
            transaction.apply();
        }
        pipTransitionState.mInSwipePipToHomeTransition = false;
        this.mPictureInPictureParams = null;
        pipTransitionState.setTransitionState(0);
        this.mPipBoundsState.setBounds(new Rect());
        this.mPipUiEventLoggerLogger.setTaskInfo(null);
        this.mPipMenuController.detach();
        this.mLeash = null;
        if (taskInfo.displayId == 0 || (pipController$$ExternalSyntheticLambda1 = this.mOnDisplayIdChangeCallback) == null) {
            return;
        }
        pipController$$ExternalSyntheticLambda1.accept(0);
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public final void onFixedRotationFinished() {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 8640602037472934694L, 0, String.valueOf(this.mTaskInfo), String.valueOf(this.mPipTransitionState));
        }
        if (this.mWaitForFixedRotation) {
            this.mPipTransitionController.onFixedRotationFinished$1();
            this.mWaitForFixedRotation = false;
        }
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public final void onFixedRotationStarted(int i) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -356536982456617445L, 0, String.valueOf(this.mTaskInfo), String.valueOf(this.mPipTransitionState));
        }
        this.mNextRotation = i;
        this.mWaitForFixedRotation = true;
        this.mPipTransitionController.onFixedRotationStarted();
    }

    public void onInit() {
        PipTaskOrganizer$$ExternalSyntheticLambda0 pipTaskOrganizer$$ExternalSyntheticLambda0 = new PipTaskOrganizer$$ExternalSyntheticLambda0(1);
        pipTaskOrganizer$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        ShellExecutor shellExecutor = this.mMainExecutor;
        ((HandlerExecutor) shellExecutor).execute(pipTaskOrganizer$$ExternalSyntheticLambda0);
        PipTransitionController pipTransitionController = this.mPipTransitionController;
        pipTransitionController.mPipOrganizer = this;
        this.mDisplayController.addDisplayWindowListener(this);
        pipTransitionController.mPipTransitionCallbacks.put(this.mPipTransitionCallback, shellExecutor);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0139  */
    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskAppearedListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onTaskAppeared(android.app.ActivityManager.RunningTaskInfo r8, android.view.SurfaceControl r9) {
        /*
            Method dump skipped, instruction units count: 320
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.pip.PipTaskOrganizer.onTaskAppeared(android.app.ActivityManager$RunningTaskInfo, android.view.SurfaceControl):void");
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskInfoChangedListener
    public final void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Objects.requireNonNull(this.mToken, "onTaskInfoChanged requires valid existing mToken");
        PipTransitionState pipTransitionState = this.mPipTransitionState;
        int i = pipTransitionState.mState;
        if (i != 4 && i != 5) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 2914282123698584728L, 4, "PipTaskOrganizer", Long.valueOf(i));
            }
            this.mDeferredTaskInfo = runningTaskInfo;
            return;
        }
        ComponentName componentName = runningTaskInfo.topActivity;
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        pipBoundsState.setLastPipComponentName(componentName);
        ActivityInfo activityInfo = runningTaskInfo.topActivityInfo;
        PipBoundsAlgorithm pipBoundsAlgorithm = this.mPipBoundsAlgorithm;
        pipBoundsState.setOverrideMinSize(pipBoundsAlgorithm.getMinimalSize(activityInfo));
        PictureInPictureParams pictureInPictureParams = runningTaskInfo.pictureInPictureParams;
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 746359617845803761L, 0, String.valueOf(this.mTaskInfo.topActivity), String.valueOf(pipTransitionState), String.valueOf(this.mPictureInPictureParams), String.valueOf(pictureInPictureParams));
        }
        if (pictureInPictureParams == null || this.mPictureInPictureParams == null) {
            return;
        }
        float fAbs = Math.abs(pictureInPictureParams.getAspectRatioFloat() - this.mPictureInPictureParams.getAspectRatioFloat());
        PipParamsChangedForwarder pipParamsChangedForwarder = this.mPipParamsChangedForwarder;
        if (fAbs > 0.05f) {
            if (pipBoundsAlgorithm.isValidPictureInPictureAspectRatio(pictureInPictureParams.getAspectRatioFloat())) {
                float aspectRatioFloat = pictureInPictureParams.getAspectRatioFloat();
                for (PipController.AnonymousClass3 anonymousClass3 : pipParamsChangedForwarder.mPipParamsChangedListeners) {
                    PipController pipController = anonymousClass3.this$0;
                    PipBoundsState pipBoundsState2 = pipController.mPipBoundsState;
                    PipTouchHandler pipTouchHandler = pipController.mTouchHandler;
                    pipBoundsState2.setAspectRatio(aspectRatioFloat);
                    Rect rectTransformBoundsToAspectRatioIfValid = pipController.mPipBoundsAlgorithm.transformBoundsToAspectRatioIfValid(pipBoundsState2.getBounds(), pipBoundsState2.mAspectRatio, true, false);
                    if (rectTransformBoundsToAspectRatioIfValid.equals(pipBoundsState2.getBounds())) {
                        pipTouchHandler.updatePipSizeConstraints(pipTouchHandler.mPipBoundsState.mNormalBounds, aspectRatioFloat);
                    } else {
                        pipController.mPipTaskOrganizer.scheduleAnimateResizePip(rectTransformBoundsToAspectRatioIfValid, pipController.mEnterAnimationDuration, 0);
                        pipTouchHandler.mPipResizeGestureHandler.mUserResizeBounds.setEmpty();
                        anonymousClass3.this$0.updateMovementBounds(null, false, false, false, null);
                    }
                }
            } else if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -1532372524740561787L, 44, "PipTaskOrganizer", Boolean.valueOf(pictureInPictureParams.hasSetAspectRatio()), Double.valueOf(pictureInPictureParams.getAspectRatioFloat()));
            }
        }
        if (PipUtils.remoteActionsChanged(pictureInPictureParams.getActions(), this.mPictureInPictureParams.getActions()) || !PipUtils.remoteActionsMatch(pictureInPictureParams.getCloseAction(), this.mPictureInPictureParams.getCloseAction())) {
            List<RemoteAction> actions = pictureInPictureParams.getActions();
            RemoteAction closeAction = pictureInPictureParams.getCloseAction();
            Iterator it = pipParamsChangedForwarder.mPipParamsChangedListeners.iterator();
            while (it.hasNext()) {
                PhonePipMenuController phonePipMenuController = ((PipController.AnonymousClass3) it.next()).this$0.mMenuController;
                phonePipMenuController.mAppActions = actions;
                phonePipMenuController.mCloseAction = closeAction;
                phonePipMenuController.updateMenuActions$1();
            }
        }
        this.mPictureInPictureParams = pictureInPictureParams;
        logRemoteActions(pictureInPictureParams);
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskVanishedListener
    public final void onTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
        boolean z = ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1];
        PipTransitionState pipTransitionState = this.mPipTransitionState;
        if (z) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -1012745480904164740L, 0, String.valueOf(this.mTaskInfo.topActivity), String.valueOf(pipTransitionState));
        }
        int i = pipTransitionState.mState;
        if (i == 0 || i == 5) {
            return;
        }
        WindowContainerToken windowContainerToken = runningTaskInfo.token;
        Objects.requireNonNull(windowContainerToken, "Requires valid WindowContainerToken");
        if (windowContainerToken.asBinder() != this.mToken.asBinder()) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[5]) {
                ProtoLogImpl_1322769534.wtf(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -6968527793433002429L, 0, "PipTaskOrganizer", String.valueOf(windowContainerToken));
                return;
            }
            return;
        }
        PipAnimationController pipAnimationController = this.mPipAnimationController;
        PipAnimationController.PipTransitionAnimator pipTransitionAnimator = pipAnimationController.mCurrentAnimator;
        SurfaceControl surfaceControl = this.mPipOverlay;
        if (surfaceControl != null) {
            removeContentOverlay(surfaceControl);
        }
        if (pipTransitionAnimator != null) {
            pipTransitionAnimator.cancel();
            pipAnimationController.mCurrentAnimator = null;
        }
        onExitPipFinished(runningTaskInfo);
        this.mPipTransitionController.forceFinishTransition();
    }

    public final void prepareFinishResizeTransaction(Rect rect, int i, SurfaceControl.Transaction transaction, WindowContainerTransaction windowContainerTransaction) {
        SurfaceControl surfaceControl = this.mLeash;
        if (surfaceControl == null || !surfaceControl.isValid()) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[3]) {
                ProtoLogImpl_1322769534.w(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 5269185598020532283L, 0, "PipTaskOrganizer", String.valueOf(this.mLeash));
                return;
            }
            return;
        }
        if (PipAnimationController.isInPipDirection(i)) {
            windowContainerTransaction.setActivityWindowingMode(this.mToken, 0);
        } else if (PipAnimationController.isOutPipDirection(i)) {
            windowContainerTransaction.setWindowingMode(this.mToken, getOutPipWindowingMode());
            windowContainerTransaction.setActivityWindowingMode(this.mToken, 0);
            rect = null;
        }
        this.mSurfaceTransactionHelper.round(transaction, this.mLeash, isInPip());
        windowContainerTransaction.setBounds(this.mToken, rect);
        if (i != 4) {
            windowContainerTransaction.setBoundsChangeTransaction(this.mToken, transaction);
        }
    }

    public final void removeContentOverlay(SurfaceControl surfaceControl) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[3]) {
            ProtoLogImpl_1322769534.w(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -120396860233338433L, 0, String.valueOf(this.mTaskInfo), String.valueOf(this.mPipTransitionState), String.valueOf(surfaceControl));
        }
        SurfaceControl surfaceControl2 = this.mPipOverlay;
        if (surfaceControl2 != null) {
            if (surfaceControl2 != surfaceControl && ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[3]) {
                ProtoLogImpl_1322769534.w(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 8642786175402916205L, 0, "PipTaskOrganizer", String.valueOf(surfaceControl), String.valueOf(this.mPipOverlay));
            }
            this.mPipOverlay = null;
            this.mAppBounds.setEmpty();
        }
        if (surfaceControl != null && surfaceControl.isValid()) {
            SurfaceControl.Transaction transaction = ((PipSurfaceTransactionHelper.VsyncSurfaceControlTransactionFactory) this.mSurfaceControlTransactionFactory).getTransaction();
            transaction.remove(surfaceControl);
            transaction.apply();
        } else if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[3]) {
            ProtoLogImpl_1322769534.w(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -7547412454914050634L, 0, "PipTaskOrganizer", String.valueOf(surfaceControl));
        }
    }

    public final void removePip() {
        SurfaceControl surfaceControl;
        PipTransitionState pipTransitionState = this.mPipTransitionState;
        if (!PipTransitionState.isInPip(pipTransitionState.mState) || this.mToken == null || (surfaceControl = this.mLeash) == null) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[5]) {
                ProtoLogImpl_1322769534.wtf(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -6380143430162039061L, 4, "PipTaskOrganizer", Long.valueOf(pipTransitionState.mState), String.valueOf(this.mToken), String.valueOf(this.mLeash));
                return;
            }
            return;
        }
        PipAnimationController.PipTransitionAnimator transitionDirection = this.mPipAnimationController.getAnimator(this.mTaskInfo, surfaceControl, this.mPipBoundsState.getBounds(), 1.0f, 0.0f).setTransitionDirection(5);
        transitionDirection.mPipTransactionHandler = this.mPipTransactionHandler;
        PipAnimationController.PipTransitionAnimator pipAnimationCallback = transitionDirection.setPipAnimationCallback(this.mPipAnimationCallback);
        pipAnimationCallback.setDuration(this.mExitAnimationDuration);
        pipAnimationCallback.setInterpolator(Interpolators.ALPHA_OUT);
        pipAnimationCallback.start();
        pipTransitionState.setTransitionState(5);
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 7643269468650160002L, 0, String.valueOf(this.mTaskInfo.topActivity), String.valueOf(pipTransitionState));
        }
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskListener
    public final void reparentChildSurfaceToTask(int i, SurfaceControl.Transaction transaction, SurfaceControl surfaceControl) {
        transaction.reparent(surfaceControl, findTaskSurface$2(i));
    }

    public final void scheduleAnimateResizePip(Rect rect, int i, int i2) {
        if (!this.mWaitForFixedRotation) {
            scheduleAnimateResizePip(this.mPipBoundsState.getBounds(), rect, 0.0f, i2, i, null);
        } else if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 3575265343742099329L, 0, "PipTaskOrganizer");
        }
    }

    public final void scheduleFinishResizePip(Rect rect, int i, Consumer consumer) {
        int i2 = this.mPipTransitionState.mState;
        if (i2 < 3 || i2 == 5) {
            return;
        }
        SurfaceControl surfaceControl = this.mLeash;
        if (surfaceControl == null || !surfaceControl.isValid()) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 259530626753245214L, 4, "PipTaskOrganizer", Long.valueOf(r0.mState));
                return;
            }
            return;
        }
        finishResize(createFinishResizeSurfaceTransaction(rect), rect, i, -1);
        if (consumer != null) {
            consumer.accept(rect);
        }
    }

    public final void scheduleUserResizePip(Rect rect, Rect rect2, float f, Consumer consumer) {
        if (this.mToken == null || this.mLeash == null) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[3]) {
                ProtoLogImpl_1322769534.w(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 5014614599801648599L, 0, "PipTaskOrganizer");
                return;
            }
            return;
        }
        if (rect.isEmpty() || rect2.isEmpty()) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[3]) {
                ProtoLogImpl_1322769534.w(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -3648754248347208168L, 0, "PipTaskOrganizer");
                return;
            }
            return;
        }
        SurfaceControl.Transaction transaction = ((PipSurfaceTransactionHelper.VsyncSurfaceControlTransactionFactory) this.mSurfaceControlTransactionFactory).getTransaction();
        SurfaceControl surfaceControl = this.mLeash;
        PipSurfaceTransactionHelper pipSurfaceTransactionHelper = this.mSurfaceTransactionHelper;
        pipSurfaceTransactionHelper.mTmpDestinationRectF.set(rect2);
        pipSurfaceTransactionHelper.scale(transaction, surfaceControl, rect, pipSurfaceTransactionHelper.mTmpDestinationRectF, f, true);
        pipSurfaceTransactionHelper.round(transaction, this.mLeash, rect, rect2);
        PipMenuController pipMenuController = this.mPipMenuController;
        if (pipMenuController.isMenuVisible()) {
            pipMenuController.movePipMenu(rect2, transaction, this.mLeash);
        } else {
            transaction.apply();
        }
        if (consumer != null) {
            consumer.accept(rect2);
        }
    }

    public void sendOnPipTransitionFinished(int i) {
        if (i == 2) {
            this.mPipTransitionState.setTransitionState(4);
        }
        this.mPipTransitionController.sendOnPipTransitionFinished(i);
    }

    public final void setPipVisibility(boolean z) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskInfo;
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 1416117663524534113L, 0, String.valueOf(runningTaskInfo != null ? runningTaskInfo.topActivity : null), String.valueOf(this.mPipTransitionState), String.valueOf(z));
        }
        if (isInPip()) {
            SurfaceControl surfaceControl = this.mLeash;
            if (surfaceControl == null || !surfaceControl.isValid()) {
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[3]) {
                    ProtoLogImpl_1322769534.w(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 5221631017727243831L, 0, "PipTaskOrganizer", String.valueOf(this.mLeash));
                }
            } else {
                SurfaceControl.Transaction transaction = ((PipSurfaceTransactionHelper.VsyncSurfaceControlTransactionFactory) this.mSurfaceControlTransactionFactory).getTransaction();
                SurfaceControl surfaceControl2 = this.mLeash;
                float f = z ? 1.0f : 0.0f;
                this.mSurfaceTransactionHelper.getClass();
                transaction.setAlpha(surfaceControl2, f);
                transaction.apply();
            }
        }
    }

    public void setSurfaceControlTransactionFactory(PipSurfaceTransactionHelper.SurfaceControlTransactionFactory surfaceControlTransactionFactory) {
        this.mSurfaceControlTransactionFactory = surfaceControlTransactionFactory;
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskListener
    public final boolean supportCompatUI() {
        return false;
    }

    public final String toString() {
        int i = ShellTaskOrganizer.$r8$clinit;
        return "PipTaskOrganizer:".concat("TASK_LISTENER_TYPE_PIP");
    }

    public final void updateAnimatorBounds(Rect rect) {
        PipAnimationController.PipTransitionAnimator pipTransitionAnimator = this.mPipAnimationController.mCurrentAnimator;
        if (pipTransitionAnimator == null || !pipTransitionAnimator.isRunning()) {
            return;
        }
        if (pipTransitionAnimator.getAnimationType() == 0) {
            if (this.mWaitForFixedRotation) {
                Rect displayBounds = this.mPipBoundsState.mPipDisplayLayoutState.getDisplayBounds();
                Rect rect2 = new Rect(rect);
                RotationUtils.rotateBounds(rect2, displayBounds, this.mNextRotation, this.mCurrentRotation);
                pipTransitionAnimator.updateEndValue(rect2);
            } else {
                pipTransitionAnimator.updateEndValue(rect);
            }
        }
        pipTransitionAnimator.setDestinationBounds(rect);
    }

    public final void scheduleAnimateResizePip(Rect rect, Rect rect2, float f, int i, int i2, PipResizeGestureHandler$$ExternalSyntheticLambda0 pipResizeGestureHandler$$ExternalSyntheticLambda0) {
        Rect rect3;
        Rect validSourceHintRect;
        Rect rect4 = rect2;
        if (PipTransitionState.isInPip(this.mPipTransitionState.mState)) {
            if (this.mToken != null && this.mLeash != null) {
                if (PipAnimationController.isInPipDirection(i)) {
                    PipBoundsAlgorithm.isSourceRectHintValidForEnterPip(null, rect4);
                }
                int iDeltaRotation = this.mWaitForFixedRotation ? RotationUtils.deltaRotation(this.mCurrentRotation, this.mNextRotation) : 0;
                PipBoundsAlgorithm pipBoundsAlgorithm = this.mPipBoundsAlgorithm;
                PipBoundsState pipBoundsState = this.mPipBoundsState;
                if (iDeltaRotation != 0) {
                    if (i == 2) {
                        this.mPipDisplayLayoutState.rotateTo(this.mNextRotation);
                        Rect displayBounds = pipBoundsState.mPipDisplayLayoutState.getDisplayBounds();
                        rect4.set(pipBoundsAlgorithm.getEntryDestinationBounds());
                        RotationUtils.rotateBounds(rect4, displayBounds, this.mNextRotation, this.mCurrentRotation);
                    } else {
                        if (i == 3) {
                            Rect rect5 = new Rect(rect4);
                            RotationUtils.rotateBounds(rect5, pipBoundsState.mPipDisplayLayoutState.getDisplayBounds(), iDeltaRotation);
                            validSourceHintRect = PipBoundsAlgorithm.getValidSourceHintRect(this.mPictureInPictureParams, rect5);
                        }
                        rect3 = validSourceHintRect;
                    }
                    validSourceHintRect = null;
                    rect3 = validSourceHintRect;
                } else {
                    rect3 = null;
                }
                Rect bounds = i == 6 ? pipBoundsState.getBounds() : rect;
                PipAnimationController.PipTransitionAnimator pipTransitionAnimator = this.mPipAnimationController.mCurrentAnimator;
                boolean z = pipTransitionAnimator != null && pipTransitionAnimator.isRunning();
                PipAnimationController.PipTransitionAnimator animator = this.mPipAnimationController.getAnimator(this.mTaskInfo, this.mLeash, bounds, rect, rect4, rect3, i, f, iDeltaRotation, true);
                PipAnimationController.PipTransitionAnimator transitionDirection = animator.setTransitionDirection(i);
                transitionDirection.mPipTransactionHandler = this.mPipTransactionHandler;
                transitionDirection.setDuration(i2);
                if (!z) {
                    animator.setPipAnimationCallback(this.mPipAnimationCallback);
                }
                if (PipAnimationController.isInPipDirection(i)) {
                    if (rect3 == null) {
                        ActivityInfo activityInfo = this.mTaskInfo.topActivityInfo;
                        if (activityInfo != null) {
                            rect4 = rect2;
                            animator.setAppIconContentOverlay(this.mContext, rect, rect4, activityInfo, pipBoundsState.mLauncherState.mAppIconSizePx);
                        } else {
                            rect4 = rect2;
                            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[3]) {
                                ProtoLogImpl_1322769534.w(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 5787572776858302708L, 0, "PipTaskOrganizer");
                            }
                            animator.setColorContentOverlay(this.mContext);
                        }
                    } else {
                        rect4 = rect2;
                        TaskSnapshot taskSnapshot = PipUtils.getTaskSnapshot(this.mTaskInfo.launchIntoPipHostTaskId);
                        if (taskSnapshot != null) {
                            animator.setSnapshotContentOverlay(taskSnapshot, rect3);
                        }
                    }
                    PipContentOverlay pipContentOverlay = animator.mContentOverlay;
                    this.mPipOverlay = pipContentOverlay == null ? null : pipContentOverlay.mLeash;
                    if (iDeltaRotation != 0) {
                        animator.setDestinationBounds(pipBoundsAlgorithm.getEntryDestinationBounds());
                    }
                } else {
                    rect4 = rect2;
                }
                animator.start();
            } else if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[3]) {
                ProtoLogImpl_1322769534.w(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 5014614599801648599L, 0, "PipTaskOrganizer");
            }
            if (pipResizeGestureHandler$$ExternalSyntheticLambda0 != null) {
                pipResizeGestureHandler$$ExternalSyntheticLambda0.accept(rect4);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.pip.PipTaskOrganizer$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements PipTransitionController.PipTransitionCallback {
        public /* synthetic */ PipTaskOrganizer this$0;

        @Override // com.android.wm.shell.pip.PipTransitionController.PipTransitionCallback
        public final void onPipTransitionFinished(int i) {
            ActivityManager.RunningTaskInfo runningTaskInfo;
            PipTaskOrganizer pipTaskOrganizer = this.this$0;
            if (i != 2 || (runningTaskInfo = pipTaskOrganizer.mDeferredTaskInfo) == null) {
                return;
            }
            pipTaskOrganizer.onTaskInfoChanged(runningTaskInfo);
            pipTaskOrganizer.mDeferredTaskInfo = null;
        }

        @Override // com.android.wm.shell.pip.PipTransitionController.PipTransitionCallback
        public final void onPipTransitionCanceled(int i) {
        }

        @Override // com.android.wm.shell.pip.PipTransitionController.PipTransitionCallback
        public final void onPipTransitionStarted(int i, Rect rect) {
        }
    }
}
