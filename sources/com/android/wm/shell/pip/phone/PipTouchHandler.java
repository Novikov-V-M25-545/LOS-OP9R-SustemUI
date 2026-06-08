package com.android.wm.shell.pip.phone;

import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Size;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.common.FloatingContentCoordinator;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.pip.PhoneSizeSpecSource;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipPerfHintController;
import com.android.wm.shell.common.pip.PipSnapAlgorithm;
import com.android.wm.shell.common.pip.PipUiEventLogger;
import com.android.wm.shell.pip.PipTaskOrganizer;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.animation.PhysicsAnimator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PipTouchHandler {
    public AccessibilityManager mAccessibilityManager;
    public int mBottomOffsetBufferPx;
    public PipAccessibilityInteractionConnection mConnection;
    public Context mContext;
    public int mDeferResizeToNormalBoundsUntilRotation;
    public int mDisplayRotation;
    public boolean mEnableResize;
    public boolean mEnableStash;
    public FloatingContentCoordinator mFloatingContentCoordinator;
    public DefaultPipTouchGesture mGesture;
    public int mImeHeight;
    public int mImeOffset;
    public Rect mInsetBounds;
    public boolean mIsImeShowing;
    public boolean mIsShelfShowing;
    public ShellExecutor mMainExecutor;
    public PhonePipMenuController mMenuController;
    public int mMenuState;
    public PipMotionHelper mMotionHelper;
    public int mMovementBoundsExtraOffsets;
    public boolean mMovementWithinDismiss;
    public PipBoundsAlgorithm mPipBoundsAlgorithm;
    public PipBoundsState mPipBoundsState;
    public PipDismissTargetHandler mPipDismissTargetHandler;
    public PipPerfHintController mPipPerfHintController;
    public PipResizeGestureHandler mPipResizeGestureHandler;
    public PipTaskOrganizer mPipTaskOrganizer;
    public PipUiEventLogger mPipUiEventLogger;
    public float mSavedSnapFraction;
    public boolean mSendingHoverAccessibilityEvents;
    public int mShelfHeight;
    public PhoneSizeSpecSource mSizeSpecSource;
    public float mStashVelocityThreshold;
    public Rect mTmpBounds;
    public PipTouchState mTouchState;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DefaultPipTouchGesture {
        public PointF mDelta;
        public PipPerfHintController.PipHighPerfSession mPipHighPerfSession;
        public boolean mShouldHideMenuAfterFling;
        public Point mStartPosition;
        public /* synthetic */ PipTouchHandler this$0;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PipMenuListener {
        public /* synthetic */ PipTouchHandler this$0;
    }

    public final void animateToNormalSize(Runnable runnable) {
        PipResizeGestureHandler pipResizeGestureHandler = this.mPipResizeGestureHandler;
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        pipResizeGestureHandler.setUserResizeBounds(pipBoundsState.getBounds());
        Rect rectAdjustNormalBoundsToFitMenu = this.mPipBoundsAlgorithm.adjustNormalBoundsToFitMenu(pipBoundsState.mNormalBounds, this.mMenuController.getEstimatedMinMenuSize());
        Rect rect = new Rect();
        PipBoundsAlgorithm.getMovementBounds(rectAdjustNormalBoundsToFitMenu, this.mInsetBounds, rect, this.mIsImeShowing ? this.mImeHeight : 0);
        PipMotionHelper pipMotionHelper = this.mMotionHelper;
        float snapFraction = pipMotionHelper.mSnapAlgorithm.getSnapFraction(0, new Rect(pipMotionHelper.mPipBoundsState.getBounds()), pipBoundsState.mMovementBounds);
        PipSnapAlgorithm.applySnapFraction(rectAdjustNormalBoundsToFitMenu, rect, snapFraction);
        pipMotionHelper.mPostPipTransitionCallback = runnable;
        pipMotionHelper.resizeAndAnimatePipUnchecked$1(rectAdjustNormalBoundsToFitMenu);
        this.mSavedSnapFraction = snapFraction;
    }

    public final void animateToUnStashedState() {
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        Rect bounds = pipBoundsState.getBounds();
        boolean z = bounds.left < pipBoundsState.mPipDisplayLayoutState.getDisplayBounds().left;
        Rect rect = new Rect(0, bounds.top, 0, bounds.bottom);
        rect.left = z ? this.mInsetBounds.left : this.mInsetBounds.right - bounds.width();
        rect.right = z ? bounds.width() + this.mInsetBounds.left : this.mInsetBounds.right;
        this.mMotionHelper.resizeAndAnimatePipUnchecked$1(rect);
    }

    public final void animateToUnexpandedState(Rect rect) {
        Rect rect2 = new Rect();
        PipBoundsAlgorithm pipBoundsAlgorithm = this.mPipBoundsAlgorithm;
        Rect rect3 = this.mInsetBounds;
        int i = this.mIsImeShowing ? this.mImeHeight : 0;
        pipBoundsAlgorithm.getClass();
        PipBoundsAlgorithm.getMovementBounds(rect, rect3, rect2, i);
        this.mMotionHelper.animateToUnexpandedState(rect, this.mSavedSnapFraction, rect2, this.mPipBoundsState.mMovementBounds, false);
        this.mSavedSnapFraction = -1.0f;
    }

    public PipResizeGestureHandler getPipResizeGestureHandler() {
        return this.mPipResizeGestureHandler;
    }

    public final Rect getPossiblyMotionBounds() {
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        return pipBoundsState.mMotionBoundsState.isInMotion() ? pipBoundsState.mMotionBoundsState.mBoundsInMotion : pipBoundsState.getBounds();
    }

    public final void onRegistrationChanged(boolean z) {
        if (z) {
            this.mAccessibilityManager.setPictureInPictureActionReplacingConnection(this.mConnection.mConnectionImpl);
        } else {
            this.mAccessibilityManager.setPictureInPictureActionReplacingConnection(null);
        }
        if (z || !this.mTouchState.mIsUserInteracting) {
            return;
        }
        this.mPipDismissTargetHandler.cleanUpDismissTarget();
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

    public void setPipMotionHelper(PipMotionHelper pipMotionHelper) {
        this.mMotionHelper = pipMotionHelper;
    }

    public void setPipResizeGestureHandler(PipResizeGestureHandler pipResizeGestureHandler) {
        this.mPipResizeGestureHandler = pipResizeGestureHandler;
    }

    public final void updateMovementBounds() {
        PipBoundsAlgorithm pipBoundsAlgorithm = this.mPipBoundsAlgorithm;
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        Rect bounds = pipBoundsState.getBounds();
        Rect rect = this.mInsetBounds;
        Rect rect2 = pipBoundsState.mMovementBounds;
        int i = this.mIsImeShowing ? this.mImeHeight : 0;
        pipBoundsAlgorithm.getClass();
        PipBoundsAlgorithm.getMovementBounds(bounds, rect, rect2, i);
        PipMotionHelper pipMotionHelper = this.mMotionHelper;
        PipBoundsState pipBoundsState2 = pipMotionHelper.mPipBoundsState;
        Rect rect3 = pipBoundsState2.mMovementBounds;
        pipMotionHelper.mFlingConfigX = new PhysicsAnimator.FlingConfig(1.9f, rect3.left, rect3.right);
        pipMotionHelper.mFlingConfigY = new PhysicsAnimator.FlingConfig(1.9f, rect3.top, rect3.bottom);
        Rect rect4 = pipBoundsState2.mPipDisplayLayoutState.getDisplayLayout().mStableInsets;
        pipMotionHelper.mStashConfigX = new PhysicsAnimator.FlingConfig(1.9f, (pipBoundsState2.mStashOffset - pipBoundsState2.getBounds().width()) + rect4.left, (r0.getDisplayBounds().right - pipBoundsState2.mStashOffset) - rect4.right);
        pipMotionHelper.mFloatingAllowedArea.set(pipBoundsState2.mMovementBounds);
        Rect rect5 = pipMotionHelper.mFloatingAllowedArea;
        rect5.right = pipBoundsState2.getBounds().width() + rect5.right;
        Rect rect6 = pipMotionHelper.mFloatingAllowedArea;
        rect6.bottom = pipBoundsState2.getBounds().height() + rect6.bottom;
    }

    public final void updatePipSizeConstraints(Rect rect, float f) {
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        PipResizeGestureHandler pipResizeGestureHandler = this.mPipResizeGestureHandler;
        if (!pipResizeGestureHandler.mEnablePinchResize) {
            pipResizeGestureHandler.updateMinSize(rect.width(), rect.height());
            this.mPipResizeGestureHandler.updateMaxSize(pipBoundsState.mExpandedBounds.width(), pipBoundsState.mExpandedBounds.height());
            return;
        }
        pipBoundsState.updateMinMaxSize(f);
        PipResizeGestureHandler pipResizeGestureHandler2 = this.mPipResizeGestureHandler;
        Point point = pipBoundsState.mMinSize;
        pipResizeGestureHandler2.updateMinSize(point.x, point.y);
        PipResizeGestureHandler pipResizeGestureHandler3 = this.mPipResizeGestureHandler;
        Point point2 = pipBoundsState.mMaxSize;
        pipResizeGestureHandler3.updateMaxSize(point2.x, point2.y);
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
            ProtoLogImpl_1322769534.wtf(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 4319316146978633493L, 0, "PipTouchHandler");
        }
        return false;
    }
}
