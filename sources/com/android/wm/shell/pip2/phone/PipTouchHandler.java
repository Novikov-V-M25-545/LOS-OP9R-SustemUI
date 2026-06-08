package com.android.wm.shell.pip2.phone;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.Region;
import android.hardware.input.InputManager;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemProperties;
import android.util.Size;
import android.view.InputChannel;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.R;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.FloatingContentCoordinator;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.pip.PhoneSizeSpecSource;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDesktopState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.common.pip.PipPerfHintController;
import com.android.wm.shell.common.pip.PipPinchResizingAlgorithm;
import com.android.wm.shell.common.pip.PipSnapAlgorithm;
import com.android.wm.shell.common.pip.PipUiEventLogger;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import com.android.wm.shell.shared.pip.PipFlags;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellInit;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import java.util.Random;
import kotlin.Lazy;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PipTouchHandler implements PipTransitionState.PipTransitionStateChangedListener, PipDisplayLayoutState.DisplayIdListener {
    public static final long PIP_KEEP_CLEAR_AREAS_DELAY = SystemProperties.getLong("persist.wm.debug.pip_keep_clear_areas_delay", 200);
    public final AccessibilityManager mAccessibilityManager;
    public Context mContext;
    public final DisplayController mDisplayController;
    public boolean mEnableResize;
    public final FloatingContentCoordinator mFloatingContentCoordinator;
    public final DefaultPipTouchGesture mGesture;
    public int mImeHeight;
    public boolean mIsImeShowing;
    public boolean mIsShelfShowing;
    public final ShellExecutor mMainExecutor;
    public final PhonePipMenuController mMenuController;
    public PipMotionHelper mMotionHelper;
    public final PipTouchHandler$$ExternalSyntheticLambda7 mMoveOnShelVisibilityChanged;
    public boolean mMovementWithinDismiss;
    public final PipBoundsAlgorithm mPipBoundsAlgorithm;
    public final PipBoundsState mPipBoundsState;
    public final PipDesktopState mPipDesktopState;
    public PipDismissTargetHandler mPipDismissTargetHandler;
    public final PipDisplayLayoutState mPipDisplayLayoutState;
    public final PipDisplayTransferHandler mPipDisplayTransferHandler;
    public PipInputConsumer mPipInputConsumer;
    public final PipPerfHintController mPipPerfHintController;
    public PipResizeGestureHandler mPipResizeGestureHandler;
    public final PipTransitionState mPipTransitionState;
    public final PipUiEventLogger mPipUiEventLogger;
    public boolean mSendingHoverAccessibilityEvents;
    public int mShelfHeight;
    public final ShellCommandHandler mShellCommandHandler;
    public final PhoneSizeSpecSource mSizeSpecSource;
    public float mStashVelocityThreshold;
    public PipTouchState mTouchState;
    public final int mUniqueCookie;
    boolean mEnableStash = true;
    public int mDeferResizeToNormalBoundsUntilRotation = -1;
    public int mMenuState = 0;
    public float mSavedSnapFraction = -1.0f;
    public final Rect mTmpBounds = new Rect();

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DefaultPipTouchGesture extends PipTouchGesture {
        public PointF mDelta;
        public int mDisplayIdOnDown;
        public PipPerfHintController.PipHighPerfSession mPipHighPerfSession;
        public PointF mPointerPositionOnDown;
        public boolean mShouldHideMenuAfterFling;
        public Rect mStartBounds;
        public /* synthetic */ PipTouchHandler this$0;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PipMenuListener {
        public /* synthetic */ PipTouchHandler this$0;
    }

    public PipTouchHandler(Context context, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, ShellInit shellInit, ShellCommandHandler shellCommandHandler, PhonePipMenuController phonePipMenuController, PipBoundsAlgorithm pipBoundsAlgorithm, PipBoundsState pipBoundsState, PipTransitionState pipTransitionState, PipScheduler pipScheduler, PhoneSizeSpecSource phoneSizeSpecSource, PipDisplayLayoutState pipDisplayLayoutState, PipDesktopState pipDesktopState, DisplayController displayController, PipMotionHelper pipMotionHelper, FloatingContentCoordinator floatingContentCoordinator, PipUiEventLogger pipUiEventLogger, ShellExecutor shellExecutor, Optional optional, PipDisplayTransferHandler pipDisplayTransferHandler) {
        int i = 1;
        this.mContext = context;
        this.mShellCommandHandler = shellCommandHandler;
        this.mMainExecutor = shellExecutor;
        PipPerfHintController pipPerfHintController = (PipPerfHintController) optional.orElse(null);
        this.mPipPerfHintController = pipPerfHintController;
        this.mAccessibilityManager = (AccessibilityManager) context.getSystemService(AccessibilityManager.class);
        this.mPipBoundsAlgorithm = pipBoundsAlgorithm;
        this.mPipBoundsState = pipBoundsState;
        this.mPipDesktopState = pipDesktopState;
        this.mDisplayController = displayController;
        this.mPipTransitionState = pipTransitionState;
        PipTouchHandler$$ExternalSyntheticLambda0 pipTouchHandler$$ExternalSyntheticLambda0 = new PipTouchHandler$$ExternalSyntheticLambda0();
        pipTouchHandler$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        pipTransitionState.addPipTransitionStateChangedListener(pipTouchHandler$$ExternalSyntheticLambda0);
        this.mSizeSpecSource = phoneSizeSpecSource;
        this.mPipDisplayLayoutState = pipDisplayLayoutState;
        pipDisplayLayoutState.addDisplayIdListener(this);
        this.mMenuController = phonePipMenuController;
        this.mPipUiEventLogger = pipUiEventLogger;
        this.mFloatingContentCoordinator = floatingContentCoordinator;
        PipMenuListener pipMenuListener = new PipMenuListener();
        pipMenuListener.this$0 = this;
        VarHandle.storeStoreFence();
        if (!phonePipMenuController.mListeners.contains(pipMenuListener)) {
            phonePipMenuController.mListeners.add(pipMenuListener);
        }
        DefaultPipTouchGesture defaultPipTouchGesture = new DefaultPipTouchGesture();
        defaultPipTouchGesture.this$0 = this;
        defaultPipTouchGesture.mDelta = new PointF();
        defaultPipTouchGesture.mPointerPositionOnDown = new PointF();
        defaultPipTouchGesture.mStartBounds = new Rect();
        VarHandle.storeStoreFence();
        this.mGesture = defaultPipTouchGesture;
        this.mMotionHelper = pipMotionHelper;
        this.mPipDisplayTransferHandler = pipDisplayTransferHandler;
        PipTouchHandler$$ExternalSyntheticLambda7 pipTouchHandler$$ExternalSyntheticLambda7 = new PipTouchHandler$$ExternalSyntheticLambda7(i);
        pipTouchHandler$$ExternalSyntheticLambda7.f$0 = this;
        VarHandle.storeStoreFence();
        pipScheduler.mUpdateMovementBoundsRunnable = pipTouchHandler$$ExternalSyntheticLambda7;
        PipDismissTargetHandler pipDismissTargetHandler = new PipDismissTargetHandler();
        pipDismissTargetHandler.mContext = context;
        pipDismissTargetHandler.mPipUiEventLogger = pipUiEventLogger;
        pipDismissTargetHandler.mMotionHelper = pipMotionHelper;
        pipDismissTargetHandler.mMainExecutor = shellExecutor;
        pipDismissTargetHandler.mWindowManager = (WindowManager) context.getSystemService(WindowManager.class);
        pipDisplayLayoutState.addDisplayIdListener(pipDismissTargetHandler);
        VarHandle.storeStoreFence();
        this.mPipDismissTargetHandler = pipDismissTargetHandler;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        PipTouchHandler$$ExternalSyntheticLambda7 pipTouchHandler$$ExternalSyntheticLambda72 = new PipTouchHandler$$ExternalSyntheticLambda7(2);
        pipTouchHandler$$ExternalSyntheticLambda72.f$0 = this;
        VarHandle.storeStoreFence();
        PipTouchHandler$$ExternalSyntheticLambda3 pipTouchHandler$$ExternalSyntheticLambda3 = new PipTouchHandler$$ExternalSyntheticLambda3(0);
        pipTouchHandler$$ExternalSyntheticLambda3.f$0 = phonePipMenuController;
        VarHandle.storeStoreFence();
        PipTouchState pipTouchState = new PipTouchState();
        pipTouchState.mDownTouchTime = 0L;
        pipTouchState.mLastDownTouchTime = 0L;
        pipTouchState.mUpTouchTime = 0L;
        pipTouchState.mDownTouch = new PointF();
        pipTouchState.mDownDelta = new PointF();
        pipTouchState.mLastTouch = new PointF();
        pipTouchState.mLastDelta = new PointF();
        pipTouchState.mVelocity = new PointF();
        pipTouchState.mAllowTouches = true;
        pipTouchState.mAllowInputEvents = true;
        pipTouchState.mIsUserInteracting = false;
        pipTouchState.mIsDoubleTap = false;
        pipTouchState.mIsWaitingForDoubleTap = false;
        pipTouchState.mIsDragging = false;
        pipTouchState.mPreviouslyDragging = false;
        pipTouchState.mStartedDragging = false;
        pipTouchState.mAllowDraggingOffscreen = false;
        pipTouchState.mLastTouchDisplayId = -1;
        pipTouchState.mViewConfig = viewConfiguration;
        pipTouchState.mDoubleTapTimeoutCallback = pipTouchHandler$$ExternalSyntheticLambda72;
        pipTouchState.mHoverExitTimeoutCallback = pipTouchHandler$$ExternalSyntheticLambda3;
        pipTouchState.mMainExecutor = shellExecutor;
        VarHandle.storeStoreFence();
        this.mTouchState = pipTouchState;
        PipTouchHandler$$ExternalSyntheticLambda4 pipTouchHandler$$ExternalSyntheticLambda4 = new PipTouchHandler$$ExternalSyntheticLambda4();
        pipTouchHandler$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        PipResizeGestureHandler pipResizeGestureHandler = new PipResizeGestureHandler();
        pipResizeGestureHandler.mDownPoint = new PointF();
        pipResizeGestureHandler.mDownSecondPoint = new PointF();
        pipResizeGestureHandler.mLastPoint = new PointF();
        pipResizeGestureHandler.mLastSecondPoint = new PointF();
        pipResizeGestureHandler.mLastResizeBounds = new Rect();
        pipResizeGestureHandler.mUserResizeBounds = new Rect();
        pipResizeGestureHandler.mDownBounds = new Rect();
        pipResizeGestureHandler.mStartBoundsAfterRelease = new Rect();
        pipResizeGestureHandler.mOngoingPinchToResize = false;
        pipResizeGestureHandler.mWaitingForBoundsChangeTransition = false;
        pipResizeGestureHandler.mAngle = 0.0f;
        pipResizeGestureHandler.mContext = context;
        pipResizeGestureHandler.mInputManager = (InputManager) context.getSystemService(InputManager.class);
        pipResizeGestureHandler.mSurfaceTransactionHelper = pipSurfaceTransactionHelper;
        pipResizeGestureHandler.mMainExecutor = shellExecutor;
        pipResizeGestureHandler.mPipPerfHintController = pipPerfHintController;
        pipResizeGestureHandler.mPipBoundsAlgorithm = pipBoundsAlgorithm;
        pipResizeGestureHandler.mPipBoundsState = pipBoundsState;
        pipResizeGestureHandler.mPipTouchState = pipTouchState;
        pipResizeGestureHandler.mPipScheduler = pipScheduler;
        pipResizeGestureHandler.mPipTransitionState = pipTransitionState;
        pipTransitionState.addPipTransitionStateChangedListener(pipResizeGestureHandler);
        pipResizeGestureHandler.mPhonePipMenuController = phonePipMenuController;
        pipResizeGestureHandler.mPipDisplayLayoutState = pipDisplayLayoutState;
        pipDisplayLayoutState.addDisplayIdListener(pipResizeGestureHandler);
        pipResizeGestureHandler.mPipDesktopState = pipDesktopState;
        pipResizeGestureHandler.mPipUiEventLogger = pipUiEventLogger;
        PipDragToResizeHandler pipDragToResizeHandler = new PipDragToResizeHandler();
        pipDragToResizeHandler.mTmpRegion = new Region();
        pipDragToResizeHandler.mDragCornerSize = new Rect();
        pipDragToResizeHandler.mTmpTopLeftCorner = new Rect();
        pipDragToResizeHandler.mTmpTopRightCorner = new Rect();
        pipDragToResizeHandler.mTmpBottomLeftCorner = new Rect();
        pipDragToResizeHandler.mTmpBottomRightCorner = new Rect();
        pipDragToResizeHandler.mDisplayBounds = new Rect();
        pipDragToResizeHandler.mPipResizeGestureHandler = pipResizeGestureHandler;
        pipDragToResizeHandler.mPipBoundsState = pipBoundsState;
        pipDragToResizeHandler.mPhonePipMenuController = phonePipMenuController;
        pipDragToResizeHandler.mPipBoundsAlgorithm = pipBoundsAlgorithm;
        pipDragToResizeHandler.mPipScheduler = pipScheduler;
        pipDragToResizeHandler.mMovementBoundsSupplier = pipTouchHandler$$ExternalSyntheticLambda4;
        VarHandle.storeStoreFence();
        pipResizeGestureHandler.mPipDragToResizeHandler = pipDragToResizeHandler;
        PipPinchToResizeHandler pipPinchToResizeHandler = new PipPinchToResizeHandler();
        pipPinchToResizeHandler.mFirstIndex = -1;
        pipPinchToResizeHandler.mSecondIndex = -1;
        pipPinchToResizeHandler.mPipResizeGestureHandler = pipResizeGestureHandler;
        pipPinchToResizeHandler.mPipBoundsState = pipBoundsState;
        pipPinchToResizeHandler.mPhonePipMenuController = phonePipMenuController;
        pipPinchToResizeHandler.mPipScheduler = pipScheduler;
        pipPinchToResizeHandler.mPinchResizingAlgorithm = new PipPinchResizingAlgorithm();
        VarHandle.storeStoreFence();
        pipResizeGestureHandler.mPipPinchToResizeHandler = pipPinchToResizeHandler;
        VarHandle.storeStoreFence();
        this.mPipResizeGestureHandler = pipResizeGestureHandler;
        PipTouchHandler$$ExternalSyntheticLambda5 pipTouchHandler$$ExternalSyntheticLambda5 = new PipTouchHandler$$ExternalSyntheticLambda5(0);
        pipTouchHandler$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        if (!pipBoundsState.mOnAspectRatioChangedCallbacks.contains(pipTouchHandler$$ExternalSyntheticLambda5)) {
            pipBoundsState.mOnAspectRatioChangedCallbacks.add(pipTouchHandler$$ExternalSyntheticLambda5);
            pipTouchHandler$$ExternalSyntheticLambda5.accept(Float.valueOf(pipBoundsState.mAspectRatio));
        }
        PipTouchHandler$$ExternalSyntheticLambda7 pipTouchHandler$$ExternalSyntheticLambda73 = new PipTouchHandler$$ExternalSyntheticLambda7(3);
        pipTouchHandler$$ExternalSyntheticLambda73.f$0 = this;
        VarHandle.storeStoreFence();
        this.mMoveOnShelVisibilityChanged = pipTouchHandler$$ExternalSyntheticLambda73;
        Lazy lazy = PipFlags.isPip2ExperimentEnabled$delegate;
        if (PipFlags.Companion.isPip2ExperimentEnabled()) {
            PipTouchHandler$$ExternalSyntheticLambda7 pipTouchHandler$$ExternalSyntheticLambda74 = new PipTouchHandler$$ExternalSyntheticLambda7(0);
            pipTouchHandler$$ExternalSyntheticLambda74.f$0 = this;
            VarHandle.storeStoreFence();
            shellInit.addInitCallback(pipTouchHandler$$ExternalSyntheticLambda74, this);
        }
        this.mUniqueCookie = new Random().nextInt();
    }

    public final void animateToNormalSize(Runnable runnable) {
        PipResizeGestureHandler pipResizeGestureHandler = this.mPipResizeGestureHandler;
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        pipResizeGestureHandler.mUserResizeBounds.set(pipBoundsState.getBounds());
        Rect adjustedNormalBounds = getAdjustedNormalBounds();
        PipMotionHelper pipMotionHelper = this.mMotionHelper;
        Rect movementBounds$1 = getMovementBounds$1(pipBoundsState.getBounds());
        Rect movementBounds$12 = getMovementBounds$1(adjustedNormalBounds);
        float snapFraction = pipMotionHelper.mSnapAlgorithm.getSnapFraction(0, new Rect(pipMotionHelper.mPipBoundsState.getBounds()), movementBounds$1);
        PipSnapAlgorithm.applySnapFraction(adjustedNormalBounds, movementBounds$12, snapFraction);
        pipMotionHelper.mPostPipTransitionCallback = runnable;
        pipMotionHelper.resizeAndAnimatePipUnchecked(adjustedNormalBounds);
        this.mSavedSnapFraction = snapFraction;
    }

    public final void animateToUnexpandedState(Rect rect) {
        PipMotionHelper pipMotionHelper = this.mMotionHelper;
        float snapFraction = this.mSavedSnapFraction;
        Rect movementBounds$1 = getMovementBounds$1(rect);
        Rect movementBounds$12 = getMovementBounds$1(this.mPipBoundsState.getBounds());
        PipBoundsState pipBoundsState = pipMotionHelper.mPipBoundsState;
        PipSnapAlgorithm pipSnapAlgorithm = pipMotionHelper.mSnapAlgorithm;
        if (snapFraction < 0.0f) {
            snapFraction = pipSnapAlgorithm.getSnapFraction(pipBoundsState.mStashedState, new Rect(pipBoundsState.getBounds()), movementBounds$12);
        }
        int i = pipBoundsState.mStashedState;
        PipDisplayLayoutState pipDisplayLayoutState = pipBoundsState.mPipDisplayLayoutState;
        int i2 = pipBoundsState.mStashOffset;
        Rect displayBounds = pipDisplayLayoutState.getDisplayBounds();
        Rect rect2 = pipDisplayLayoutState.getDisplayLayout().mStableInsets;
        pipSnapAlgorithm.getClass();
        PipSnapAlgorithm.applySnapFraction(rect, movementBounds$1, snapFraction, i, i2, displayBounds, rect2);
        pipMotionHelper.resizeAndAnimatePipUnchecked(rect);
        this.mSavedSnapFraction = -1.0f;
    }

    public final Rect getAdjustedNormalBounds() {
        Size estimatedMinMenuSize = this.mMenuController.getEstimatedMinMenuSize();
        Size defaultSize = this.mSizeSpecSource.getDefaultSize(this.mPipBoundsState.mAspectRatio);
        return this.mPipBoundsAlgorithm.adjustNormalBoundsToFitMenu(new Rect(0, 0, defaultSize.getWidth(), defaultSize.getHeight()), estimatedMinMenuSize);
    }

    public final Rect getMovementBounds$1(Rect rect) {
        Rect rect2 = new Rect();
        Rect rect3 = new Rect();
        this.mPipBoundsAlgorithm.getInsetBounds(rect3);
        PipBoundsAlgorithm.getMovementBounds(rect, rect3, rect2, this.mIsImeShowing ? this.mImeHeight : 0);
        return rect2;
    }

    public PipDismissTargetHandler getPipDismissTargetHandler() {
        return this.mPipDismissTargetHandler;
    }

    public PipResizeGestureHandler getPipResizeGestureHandler() {
        return this.mPipResizeGestureHandler;
    }

    public final Rect getPossiblyMotionBounds() {
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        return pipBoundsState.mMotionBoundsState.isInMotion() ? pipBoundsState.mMotionBoundsState.mBoundsInMotion : pipBoundsState.getBounds();
    }

    public PipTouchGesture getTouchGesture() {
        return this.mGesture;
    }

    @Override // com.android.wm.shell.common.pip.PipDisplayLayoutState.DisplayIdListener
    public final void onDisplayIdChanged(Context context) {
        this.mContext = context;
        reloadResources$4();
    }

    @Override // com.android.wm.shell.pip2.phone.PipTransitionState.PipTransitionStateChangedListener
    public final void onPipTransitionStateChanged(int i, int i2, Bundle bundle) {
        FloatingContentCoordinator floatingContentCoordinator = this.mFloatingContentCoordinator;
        int i3 = 1;
        if (i2 == 4) {
            this.mPipDismissTargetHandler.createOrUpdateDismissTarget();
            PipResizeGestureHandler pipResizeGestureHandler = this.mPipResizeGestureHandler;
            pipResizeGestureHandler.mIsAttached = true;
            pipResizeGestureHandler.updateIsEnabled();
            pipResizeGestureHandler.mEnableDragCornerResize = pipResizeGestureHandler.mPipDesktopState.isPipInDesktopMode();
            PipMotionHelper pipMotionHelper = this.mMotionHelper;
            floatingContentCoordinator.updateContentBounds();
            floatingContentCoordinator.allContentBounds.put(pipMotionHelper, pipMotionHelper.getFloatingBoundsOnScreen());
            floatingContentCoordinator.maybeMoveConflictingContent(pipMotionHelper);
            PipInputConsumer pipInputConsumer = this.mPipInputConsumer;
            if (pipInputConsumer.mInputEventReceiver == null) {
                InputChannel inputChannel = new InputChannel();
                try {
                    int i4 = pipInputConsumer.mPipDisplayLayoutState.mDisplayId;
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                        ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -5821894337681084304L, 4, "PipInputConsumer", Long.valueOf(i4));
                    }
                    pipInputConsumer.mWindowManager.destroyInputConsumer(pipInputConsumer.mToken, i4);
                    pipInputConsumer.mWindowManager.createInputConsumer(pipInputConsumer.mToken, pipInputConsumer.mName, i4, inputChannel);
                } catch (RemoteException e) {
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[4]) {
                        ProtoLogImpl_1322769534.e(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -2700829650412097031L, 0, "PipInputConsumer", String.valueOf(e));
                    }
                }
                ShellExecutor shellExecutor = pipInputConsumer.mMainExecutor;
                PipInputConsumer$$ExternalSyntheticLambda0 pipInputConsumer$$ExternalSyntheticLambda0 = new PipInputConsumer$$ExternalSyntheticLambda0();
                pipInputConsumer$$ExternalSyntheticLambda0.f$0 = pipInputConsumer;
                pipInputConsumer$$ExternalSyntheticLambda0.f$1 = inputChannel;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor).execute(pipInputConsumer$$ExternalSyntheticLambda0);
            }
            updateMovementBounds();
            PipTouchState pipTouchState = this.mTouchState;
            pipTouchState.mAllowInputEvents = true;
            pipTouchState.reset();
            return;
        }
        if (i2 == 5) {
            this.mTouchState.mAllowInputEvents = false;
            return;
        }
        if (i2 == 7) {
            PipTouchState pipTouchState2 = this.mTouchState;
            pipTouchState2.mAllowInputEvents = true;
            pipTouchState2.reset();
            return;
        }
        if (i2 != 9) {
            return;
        }
        this.mTouchState.mAllowInputEvents = false;
        this.mPipDismissTargetHandler.cleanUpDismissTarget();
        floatingContentCoordinator.allContentBounds.remove(this.mMotionHelper);
        PipResizeGestureHandler pipResizeGestureHandler2 = this.mPipResizeGestureHandler;
        pipResizeGestureHandler2.mIsAttached = false;
        pipResizeGestureHandler2.mUserResizeBounds.setEmpty();
        pipResizeGestureHandler2.updateIsEnabled();
        PipInputConsumer pipInputConsumer2 = this.mPipInputConsumer;
        if (pipInputConsumer2.mInputEventReceiver != null) {
            try {
                int i5 = pipInputConsumer2.mPipDisplayLayoutState.mDisplayId;
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                    ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -2823073750670755889L, 4, "PipInputConsumer", Long.valueOf(i5));
                }
                pipInputConsumer2.mWindowManager.destroyInputConsumer(pipInputConsumer2.mToken, i5);
            } catch (RemoteException e2) {
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[4]) {
                    ProtoLogImpl_1322769534.e(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 3552531324387735237L, 0, "PipInputConsumer", String.valueOf(e2));
                }
            }
            pipInputConsumer2.mInputEventReceiver.dispose();
            pipInputConsumer2.mInputEventReceiver = null;
            ShellExecutor shellExecutor2 = pipInputConsumer2.mMainExecutor;
            PipInputConsumer$$ExternalSyntheticLambda1 pipInputConsumer$$ExternalSyntheticLambda1 = new PipInputConsumer$$ExternalSyntheticLambda1(i3);
            pipInputConsumer$$ExternalSyntheticLambda1.f$0 = pipInputConsumer2;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor2).execute(pipInputConsumer$$ExternalSyntheticLambda1);
        }
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        pipBoundsState.mHasUserMovedPip = false;
        pipBoundsState.mHasUserResizedPip = false;
    }

    public final void reloadResources$4() {
        Resources resources = this.mContext.getResources();
        resources.getDimensionPixelSize(R.dimen.pip_bottom_offset_buffer);
        resources.getDimensionPixelSize(R.dimen.pip_ime_offset);
        this.mPipDismissTargetHandler.updateMagneticTargetSize();
    }

    public final void sendAccessibilityHoverEvent(int i) {
        if (this.mAccessibilityManager.isEnabled()) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i);
            accessibilityEventObtain.setImportantForAccessibility(true);
            accessibilityEventObtain.setSourceNodeId(AccessibilityNodeInfo.ROOT_NODE_ID);
            accessibilityEventObtain.setWindowId(-3);
            this.mAccessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
        }
    }

    public void setPipDismissTargetHandler(PipDismissTargetHandler pipDismissTargetHandler) {
        this.mPipDismissTargetHandler = pipDismissTargetHandler;
    }

    public void setPipMotionHelper(PipMotionHelper pipMotionHelper) {
        this.mMotionHelper = pipMotionHelper;
    }

    public void setPipResizeGestureHandler(PipResizeGestureHandler pipResizeGestureHandler) {
        this.mPipResizeGestureHandler = pipResizeGestureHandler;
    }

    public void setPipTouchState(PipTouchState pipTouchState) {
        this.mTouchState = pipTouchState;
    }

    public final void updateMovementBounds() {
        Rect rect = new Rect();
        boolean z = this.mIsImeShowing;
        int i = z ? this.mImeHeight : 0;
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        pipBoundsState.mIsImeShowing = z;
        pipBoundsState.mImeHeight = i;
        if (z) {
            pipBoundsState.mRestoreBounds.set(pipBoundsState.getBounds());
        }
        this.mPipBoundsAlgorithm.getInsetBounds(rect);
        PipBoundsAlgorithm.getMovementBounds(pipBoundsState.getBounds(), rect, pipBoundsState.mMovementBounds, this.mIsImeShowing ? this.mImeHeight : 0);
        PipMotionHelper pipMotionHelper = this.mMotionHelper;
        PipBoundsState pipBoundsState2 = pipMotionHelper.mPipBoundsState;
        Rect rect2 = pipBoundsState2.mMovementBounds;
        pipMotionHelper.mFlingConfigX = new PhysicsAnimator.FlingConfig(1.9f, rect2.left, rect2.right);
        pipMotionHelper.mFlingConfigY = new PhysicsAnimator.FlingConfig(1.9f, rect2.top, rect2.bottom);
        Rect rect3 = pipBoundsState2.mPipDisplayLayoutState.getDisplayLayout().mStableInsets;
        pipMotionHelper.mStashConfigX = new PhysicsAnimator.FlingConfig(1.9f, (pipBoundsState2.mStashOffset - pipBoundsState2.getBounds().width()) + rect3.left, (r1.getDisplayBounds().right - pipBoundsState2.mStashOffset) - rect3.right);
        pipMotionHelper.mFloatingAllowedArea.set(pipBoundsState2.mMovementBounds);
        Rect rect4 = pipMotionHelper.mFloatingAllowedArea;
        rect4.right = pipBoundsState2.getBounds().width() + rect4.right;
        Rect rect5 = pipMotionHelper.mFloatingAllowedArea;
        rect5.bottom = pipBoundsState2.getBounds().height() + rect5.bottom;
        if (this.mPipResizeGestureHandler.mUserResizeBounds.isEmpty()) {
            this.mPipResizeGestureHandler.mUserResizeBounds.set(getAdjustedNormalBounds());
        }
    }

    public final boolean willResizeMenu() {
        if (!this.mEnableResize) {
            return false;
        }
        Size estimatedMinMenuSize = this.mMenuController.getEstimatedMinMenuSize();
        if (estimatedMinMenuSize != null) {
            Rect bounds = this.mPipBoundsState.getBounds();
            return bounds.width() < estimatedMinMenuSize.getWidth() || bounds.height() < estimatedMinMenuSize.getHeight();
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[5]) {
            ProtoLogImpl_1322769534.wtf(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 3285037411188224571L, 0, "PipTouchHandler");
        }
        return false;
    }
}
