package com.android.wm.shell.pip2.phone;

import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.hardware.input.InputManager;
import android.os.Bundle;
import android.os.Looper;
import android.view.BatchedInputEventReceiver;
import android.view.Choreographer;
import android.view.InputChannel;
import android.view.InputEvent;
import android.view.InputMonitor;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.view.ViewConfiguration;
import com.android.internal.policy.TaskResizingAlgorithm;
import com.android.internal.util.Preconditions;
import com.android.wm.shell.R;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDesktopState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.common.pip.PipPerfHintController;
import com.android.wm.shell.common.pip.PipSnapAlgorithm;
import com.android.wm.shell.common.pip.PipUiEventLogger;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip2.animation.PipResizeAnimator;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PipResizeGestureHandler implements PipTransitionState.PipTransitionStateChangedListener, PipDisplayLayoutState.DisplayIdListener {
    public boolean mAllowGesture;
    public float mAngle;
    public Context mContext;
    public int mCtrlType;
    public Rect mDownBounds;
    public PointF mDownPoint;
    public PointF mDownSecondPoint;
    public boolean mEnableDragCornerResize;
    public boolean mEnablePinchResize;
    public PipResizeInputEventReceiver mInputEventReceiver;
    public InputManager mInputManager;
    public InputMonitor mInputMonitor;
    public boolean mIsAttached;
    public boolean mIsEnabled;
    public PointF mLastPoint;
    public Rect mLastResizeBounds;
    public PointF mLastSecondPoint;
    public ShellExecutor mMainExecutor;
    public boolean mOngoingPinchToResize;
    public PhonePipMenuController mPhonePipMenuController;
    public PipBoundsAlgorithm mPipBoundsAlgorithm;
    public PipBoundsState mPipBoundsState;
    public PipDesktopState mPipDesktopState;
    public PipDisplayLayoutState mPipDisplayLayoutState;
    public PipDragToResizeHandler mPipDragToResizeHandler;
    public PipPerfHintController.PipHighPerfSession mPipHighPerfSession;
    public PipPerfHintController mPipPerfHintController;
    public PipPinchToResizeHandler mPipPinchToResizeHandler;
    public PipScheduler mPipScheduler;
    public PipTouchState mPipTouchState;
    public PipTransitionState mPipTransitionState;
    public PipUiEventLogger mPipUiEventLogger;
    public Rect mStartBoundsAfterRelease;
    public PipSurfaceTransactionHelper mSurfaceTransactionHelper;
    public boolean mThresholdCrossed;
    public float mTouchSlop;
    public Rect mUserResizeBounds;
    public boolean mWaitingForBoundsChangeTransition;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PipResizeInputEventReceiver extends BatchedInputEventReceiver {
        public PipResizeInputEventReceiver(InputChannel inputChannel, Looper looper) {
            super(inputChannel, looper, Choreographer.getInstance());
        }

        public final void onInputEvent(InputEvent inputEvent) {
            PipResizeGestureHandler.this.onInputEvent(inputEvent);
            finishInputEvent(inputEvent, true);
        }
    }

    public final void finishResize() {
        PipUiEventLogger pipUiEventLogger = this.mPipUiEventLogger;
        PipTransitionState pipTransitionState = this.mPipTransitionState;
        PipBoundsAlgorithm pipBoundsAlgorithm = this.mPipBoundsAlgorithm;
        if (this.mLastResizeBounds.isEmpty()) {
            this.mCtrlType = 0;
            this.mAngle = 0.0f;
            this.mOngoingPinchToResize = false;
            this.mAllowGesture = false;
            this.mThresholdCrossed = false;
            return;
        }
        this.mStartBoundsAfterRelease.set(this.mLastResizeBounds);
        if (!this.mOngoingPinchToResize) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("resize_bounds_change", true);
            pipTransitionState.setState(5, bundle);
            pipUiEventLogger.log(PipUiEventLogger.PipUiEventEnum.PICTURE_IN_PICTURE_RESIZE);
            return;
        }
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        Point point = pipBoundsState.mMinSize;
        Point point2 = pipBoundsState.mMaxSize;
        if (this.mLastResizeBounds.width() >= point2.x * 0.9f || this.mLastResizeBounds.height() >= point2.y * 0.9f) {
            Rect rect = this.mLastResizeBounds;
            int i = point2.x;
            int i2 = point2.y;
            int iCenterX = rect.centerX() - (i / 2);
            int iCenterY = rect.centerY() - (i2 / 2);
            rect.set(iCenterX, iCenterY, i + iCenterX, i2 + iCenterY);
        }
        if (this.mLastResizeBounds.width() < point.x || this.mLastResizeBounds.height() < point.y) {
            Rect rect2 = this.mLastResizeBounds;
            int i3 = point.x;
            int i4 = point.y;
            int iCenterX2 = rect2.centerX() - (i3 / 2);
            int iCenterY2 = rect2.centerY() - (i4 / 2);
            rect2.set(iCenterX2, iCenterY2, i3 + iCenterX2, i4 + iCenterY2);
        }
        Rect movementBounds = pipBoundsAlgorithm.getMovementBounds(this.mLastResizeBounds);
        PipSnapAlgorithm pipSnapAlgorithm = pipBoundsAlgorithm.mSnapAlgorithm;
        Rect rect3 = this.mLastResizeBounds;
        int i5 = rect3.left;
        rect3.offsetTo(Math.abs(i5 - movementBounds.left) < Math.abs(movementBounds.right - i5) ? movementBounds.left : movementBounds.right, this.mLastResizeBounds.top);
        float snapFraction = pipSnapAlgorithm.getSnapFraction(0, this.mLastResizeBounds, movementBounds);
        Rect rect4 = this.mLastResizeBounds;
        Rect movementBounds2 = pipBoundsAlgorithm.getMovementBounds(rect4);
        pipSnapAlgorithm.getClass();
        PipSnapAlgorithm.applySnapFraction(rect4, movementBounds2, snapFraction);
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("resize_bounds_change", true);
        pipTransitionState.setState(5, bundle2);
        pipUiEventLogger.log(PipUiEventLogger.PipUiEventEnum.PICTURE_IN_PICTURE_RESIZE);
    }

    public Rect getLastResizeBounds() {
        return this.mLastResizeBounds;
    }

    @Override // com.android.wm.shell.common.pip.PipDisplayLayoutState.DisplayIdListener
    public final void onDisplayIdChanged(Context context) {
        this.mContext = context;
        reloadResources$3();
    }

    public void onInputEvent(InputEvent inputEvent) {
        Point point;
        PhonePipMenuController phonePipMenuController = this.mPhonePipMenuController;
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        if ((this.mEnableDragCornerResize || this.mEnablePinchResize) && this.mPipTouchState.mAllowInputEvents && !pipBoundsState.isStashed() && (inputEvent instanceof MotionEvent)) {
            MotionEvent motionEvent = (MotionEvent) inputEvent;
            int actionMasked = motionEvent.getActionMasked();
            Rect bounds = pipBoundsState.getBounds();
            if ((actionMasked == 1 || actionMasked == 3) && !bounds.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY()) && phonePipMenuController.isMenuVisible()) {
                phonePipMenuController.hideMenu();
            }
            Point point2 = pipBoundsState.mMinSize;
            Point point3 = pipBoundsState.mMaxSize;
            if (this.mOngoingPinchToResize) {
                this.mPipPinchToResizeHandler.onPinchResize(motionEvent, this.mDownPoint, this.mDownSecondPoint, this.mDownBounds, this.mLastPoint, this.mLastSecondPoint, this.mLastResizeBounds, this.mTouchSlop, point2, point3);
                return;
            }
            if (this.mEnableDragCornerResize) {
                PipDragToResizeHandler pipDragToResizeHandler = this.mPipDragToResizeHandler;
                Rect rect = this.mLastResizeBounds;
                PointF pointF = this.mDownPoint;
                Rect rect2 = this.mDownBounds;
                float f = this.mTouchSlop;
                PhonePipMenuController phonePipMenuController2 = pipDragToResizeHandler.mPhonePipMenuController;
                PipBoundsState pipBoundsState2 = pipDragToResizeHandler.mPipBoundsState;
                PipResizeGestureHandler pipResizeGestureHandler = pipDragToResizeHandler.mPipResizeGestureHandler;
                int actionMasked2 = motionEvent.getActionMasked();
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (actionMasked2 != 0) {
                    if (pipResizeGestureHandler.mAllowGesture) {
                        if (actionMasked2 != 1) {
                            if (actionMasked2 == 2) {
                                if (pipResizeGestureHandler.mThresholdCrossed) {
                                    point = point2;
                                } else {
                                    point = point2;
                                    if (Math.hypot(x - pointF.x, y - pointF.y) > f) {
                                        pipResizeGestureHandler.mThresholdCrossed = true;
                                        pointF.set(x, y);
                                        pipResizeGestureHandler.pilferPointers();
                                    }
                                }
                                if (pipResizeGestureHandler.mThresholdCrossed) {
                                    if (phonePipMenuController2.isMenuVisible()) {
                                        phonePipMenuController2.hideMenu(0);
                                    }
                                    Point point4 = point;
                                    rect.set(TaskResizingAlgorithm.resizeDrag(x, y, pointF.x, pointF.y, pipBoundsState2.getBounds(), pipResizeGestureHandler.mCtrlType, point4.x, point4.y, point3, true, rect2.width() > rect2.height()));
                                    pipDragToResizeHandler.mPipBoundsAlgorithm.transformBoundsToAspectRatio(rect, pipBoundsState2.mAspectRatio, false, true);
                                    PipScheduler pipScheduler = pipDragToResizeHandler.mPipScheduler;
                                    pipScheduler.scheduleUserResizePip(rect, 0.0f, pipScheduler.mPipDisplayLayoutState.mDisplayId);
                                    pipBoundsState2.setHasUserResizedPip();
                                    return;
                                }
                                return;
                            }
                            if (actionMasked2 != 3) {
                                if (actionMasked2 != 5) {
                                    return;
                                }
                                pipResizeGestureHandler.mAllowGesture = false;
                                return;
                            }
                        }
                        pipResizeGestureHandler.finishResize();
                        return;
                    }
                    return;
                }
                rect.setEmpty();
                int i = (int) x;
                int i2 = (int) y;
                boolean zIsWithinDragResizeRegion = pipDragToResizeHandler.isWithinDragResizeRegion(i, i2);
                pipResizeGestureHandler.mAllowGesture = zIsWithinDragResizeRegion;
                if (zIsWithinDragResizeRegion) {
                    Rect bounds2 = pipBoundsState2.getBounds();
                    int i3 = pipResizeGestureHandler.mCtrlType;
                    Rect movementBounds$1 = pipDragToResizeHandler.mMovementBoundsSupplier.f$0.getMovementBounds$1(bounds2);
                    pipDragToResizeHandler.mDisplayBounds.set(movementBounds$1.left, movementBounds$1.top, bounds2.width() + movementBounds$1.right, bounds2.height() + movementBounds$1.bottom);
                    if (pipDragToResizeHandler.mTmpTopLeftCorner.contains(i, i2)) {
                        int i4 = bounds2.top;
                        Rect rect3 = pipDragToResizeHandler.mDisplayBounds;
                        if (i4 != rect3.top && bounds2.left != rect3.left) {
                            i3 |= 5;
                        }
                    }
                    if (pipDragToResizeHandler.mTmpTopRightCorner.contains(i, i2)) {
                        int i5 = bounds2.top;
                        Rect rect4 = pipDragToResizeHandler.mDisplayBounds;
                        if (i5 != rect4.top && bounds2.right != rect4.right) {
                            i3 |= 6;
                        }
                    }
                    if (pipDragToResizeHandler.mTmpBottomRightCorner.contains(i, i2)) {
                        int i6 = bounds2.bottom;
                        Rect rect5 = pipDragToResizeHandler.mDisplayBounds;
                        if (i6 != rect5.bottom && bounds2.right != rect5.right) {
                            i3 |= 10;
                        }
                    }
                    if (pipDragToResizeHandler.mTmpBottomLeftCorner.contains(i, i2)) {
                        int i7 = bounds2.bottom;
                        Rect rect6 = pipDragToResizeHandler.mDisplayBounds;
                        if (i7 != rect6.bottom && bounds2.left != rect6.left) {
                            i3 |= 9;
                        }
                    }
                    pipResizeGestureHandler.mCtrlType = i3;
                    pointF.set(x, y);
                    rect2.set(pipBoundsState2.getBounds());
                }
            }
        }
    }

    @Override // com.android.wm.shell.pip2.phone.PipTransitionState.PipTransitionStateChangedListener
    public final void onPipTransitionStateChanged(int i, int i2, Bundle bundle) {
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        PipTransitionState pipTransitionState = this.mPipTransitionState;
        if (i2 == 5) {
            if (bundle.getBoolean("resize_bounds_change")) {
                if (pipBoundsState.getBounds().equals(this.mLastResizeBounds)) {
                    double snapFraction = this.mPipBoundsAlgorithm.getSnapFraction(pipBoundsState.getBounds());
                    this.mLastResizeBounds.offset(0, (snapFraction < 1.5d || snapFraction > 3.5d) ? 1 : -1);
                }
                this.mWaitingForBoundsChangeTransition = true;
                this.mPipScheduler.scheduleAnimateResizePip(this.mLastResizeBounds, true, 250);
                return;
            }
            return;
        }
        if (i2 == 6 && this.mWaitingForBoundsChangeTransition) {
            this.mWaitingForBoundsChangeTransition = false;
            SurfaceControl surfaceControl = pipTransitionState.mPinnedTaskLeash;
            Preconditions.checkState(surfaceControl != null, "No leash cached by mPipTransitionState=" + pipTransitionState);
            SurfaceControl.Transaction transaction = (SurfaceControl.Transaction) bundle.getParcelable("pip_start_tx", SurfaceControl.Transaction.class);
            SurfaceControl.Transaction transaction2 = (SurfaceControl.Transaction) bundle.getParcelable("pip_finish_tx", SurfaceControl.Transaction.class);
            Rect rect = (Rect) bundle.getParcelable("pip_dest_bounds", Rect.class);
            PipResizeAnimator pipResizeAnimator = new PipResizeAnimator(this.mSurfaceTransactionHelper, surfaceControl, transaction, transaction2, rect, this.mStartBoundsAfterRelease, rect, bundle.getInt("animating_bounds_change_duration", 0), this.mAngle);
            PipResizeGestureHandler$$ExternalSyntheticLambda2 pipResizeGestureHandler$$ExternalSyntheticLambda2 = new PipResizeGestureHandler$$ExternalSyntheticLambda2();
            pipResizeGestureHandler$$ExternalSyntheticLambda2.f$0 = this;
            pipResizeGestureHandler$$ExternalSyntheticLambda2.f$1 = rect;
            VarHandle.storeStoreFence();
            pipResizeAnimator.mAnimationEndCallback = pipResizeGestureHandler$$ExternalSyntheticLambda2;
            pipResizeAnimator.start();
        }
    }

    public void pilferPointers() {
        this.mInputManager.pilferPointers(this.mInputEventReceiver.getToken());
    }

    public final void reloadResources$3() {
        PipDragToResizeHandler pipDragToResizeHandler = this.mPipDragToResizeHandler;
        Context context = this.mContext;
        pipDragToResizeHandler.getClass();
        pipDragToResizeHandler.mDelta = context.getResources().getDimensionPixelSize(R.dimen.pip_resize_edge_size);
        this.mTouchSlop = ViewConfiguration.get(this.mContext).getScaledTouchSlop();
    }

    public final void updateIsEnabled() {
        boolean z = this.mIsAttached;
        if (z == this.mIsEnabled) {
            return;
        }
        this.mIsEnabled = z;
        PipResizeInputEventReceiver pipResizeInputEventReceiver = this.mInputEventReceiver;
        if (pipResizeInputEventReceiver != null) {
            pipResizeInputEventReceiver.dispose();
            this.mInputEventReceiver = null;
        }
        InputMonitor inputMonitor = this.mInputMonitor;
        if (inputMonitor != null) {
            inputMonitor.dispose();
            this.mInputMonitor = null;
        }
        if (this.mIsEnabled) {
            this.mInputMonitor = this.mInputManager.monitorGestureInput("pip-resize", this.mPipDisplayLayoutState.mDisplayId);
            try {
                ShellExecutor shellExecutor = this.mMainExecutor;
                PipResizeGestureHandler$$ExternalSyntheticLambda1 pipResizeGestureHandler$$ExternalSyntheticLambda1 = new PipResizeGestureHandler$$ExternalSyntheticLambda1();
                pipResizeGestureHandler$$ExternalSyntheticLambda1.f$0 = this;
                VarHandle.storeStoreFence();
                shellExecutor.executeBlocking(pipResizeGestureHandler$$ExternalSyntheticLambda1);
            } catch (InterruptedException e) {
                throw new RuntimeException("Failed to create input event receiver", e);
            }
        }
    }
}
