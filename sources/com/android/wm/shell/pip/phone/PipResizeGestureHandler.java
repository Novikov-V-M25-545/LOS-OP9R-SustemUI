package com.android.wm.shell.pip.phone;

import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.Region;
import android.hardware.input.InputManager;
import android.os.Looper;
import android.view.BatchedInputEventReceiver;
import android.view.Choreographer;
import android.view.InputChannel;
import android.view.InputEvent;
import android.view.InputMonitor;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.window.DesktopExperienceFlags;
import com.android.internal.policy.TaskResizingAlgorithm;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.R;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipPerfHintController;
import com.android.wm.shell.common.pip.PipPinchResizingAlgorithm;
import com.android.wm.shell.common.pip.PipSnapAlgorithm;
import com.android.wm.shell.common.pip.PipUiEventLogger;
import com.android.wm.shell.pip.PipTaskOrganizer;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PipResizeGestureHandler {
    public boolean mAllowGesture;
    public float mAngle;
    public Context mContext;
    public int mCtrlType;
    public int mDelta;
    public Rect mDisplayBounds;
    public int mDisplayId;
    public Rect mDownBounds;
    public PointF mDownPoint;
    public PointF mDownSecondPoint;
    public Rect mDragCornerSize;
    public boolean mEnableDragCornerResize;
    public boolean mEnablePinchResize;
    public int mFirstIndex;
    public PipResizeInputEventReceiver mInputEventReceiver;
    public InputManager mInputManager;
    public InputMonitor mInputMonitor;
    public boolean mIsAttached;
    public boolean mIsEnabled;
    public boolean mIsSysUiStateValid;
    public PointF mLastPoint;
    public Rect mLastResizeBounds;
    public PointF mLastSecondPoint;
    public ShellExecutor mMainExecutor;
    public Point mMaxSize;
    public Point mMinSize;
    public PipMotionHelper mMotionHelper;
    public PipTouchHandler$$ExternalSyntheticLambda2 mMovementBoundsSupplier;
    public int mOhmOffset;
    public boolean mOngoingPinchToResize;
    public PhonePipMenuController mPhonePipMenuController;
    public PipPinchResizingAlgorithm mPinchResizingAlgorithm;
    public PipBoundsAlgorithm mPipBoundsAlgorithm;
    public PipBoundsState mPipBoundsState;
    public PipDismissTargetHandler mPipDismissTargetHandler;
    public PipPerfHintController.PipHighPerfSession mPipHighPerfSession;
    public PipPerfHintController mPipPerfHintController;
    public PipTaskOrganizer mPipTaskOrganizer;
    public PipTouchState mPipTouchState;
    public PipUiEventLogger mPipUiEventLogger;
    public int mSecondIndex;
    public boolean mThresholdCrossed;
    public Rect mTmpBottomLeftCorner;
    public Rect mTmpBottomRightCorner;
    public Region mTmpRegion;
    public Rect mTmpTopLeftCorner;
    public Rect mTmpTopRightCorner;
    public float mTouchSlop;
    public PipTouchHandler$$ExternalSyntheticLambda0 mUpdateMovementBoundsRunnable;
    public PipResizeGestureHandler$$ExternalSyntheticLambda0 mUpdateResizeBoundsCallback;
    public Rect mUserResizeBounds;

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
        PipTaskOrganizer pipTaskOrganizer = this.mPipTaskOrganizer;
        PipBoundsAlgorithm pipBoundsAlgorithm = this.mPipBoundsAlgorithm;
        if (this.mLastResizeBounds.isEmpty()) {
            this.mCtrlType = 0;
            this.mAngle = 0.0f;
            this.mOngoingPinchToResize = false;
            this.mAllowGesture = false;
            this.mThresholdCrossed = false;
            return;
        }
        if (this.mOngoingPinchToResize) {
            Rect rect = new Rect(this.mLastResizeBounds);
            if (this.mLastResizeBounds.width() >= this.mMaxSize.x * 0.9f || this.mLastResizeBounds.height() >= this.mMaxSize.y * 0.9f) {
                Rect rect2 = this.mLastResizeBounds;
                Point point = this.mMaxSize;
                int i = point.x;
                int i2 = point.y;
                int iCenterX = rect2.centerX() - (i / 2);
                int iCenterY = rect2.centerY() - (i2 / 2);
                rect2.set(iCenterX, iCenterY, i + iCenterX, i2 + iCenterY);
            }
            if (this.mLastResizeBounds.width() < this.mMinSize.x || this.mLastResizeBounds.height() < this.mMinSize.y) {
                Rect rect3 = this.mLastResizeBounds;
                Point point2 = this.mMinSize;
                int i3 = point2.x;
                int i4 = point2.y;
                int iCenterX2 = rect3.centerX() - (i3 / 2);
                int iCenterY2 = rect3.centerY() - (i4 / 2);
                rect3.set(iCenterX2, iCenterY2, i3 + iCenterX2, i4 + iCenterY2);
            }
            pipBoundsAlgorithm.snapToMovementBoundsEdge(this.mLastResizeBounds, pipBoundsAlgorithm.mPipDisplayLayoutState.getDisplayLayout());
            float snapFraction = pipBoundsAlgorithm.getSnapFraction(this.mLastResizeBounds);
            Rect rect4 = this.mLastResizeBounds;
            Rect movementBounds = pipBoundsAlgorithm.getMovementBounds(rect4);
            pipBoundsAlgorithm.mSnapAlgorithm.getClass();
            PipSnapAlgorithm.applySnapFraction(rect4, movementBounds, snapFraction);
            this.mPipTouchState.mAllowInputEvents = false;
            Rect rect5 = this.mLastResizeBounds;
            float f = this.mAngle;
            PipResizeGestureHandler$$ExternalSyntheticLambda0 pipResizeGestureHandler$$ExternalSyntheticLambda0 = this.mUpdateResizeBoundsCallback;
            PipResizeGestureHandler$$ExternalSyntheticLambda2 pipResizeGestureHandler$$ExternalSyntheticLambda2 = new PipResizeGestureHandler$$ExternalSyntheticLambda2(0);
            pipResizeGestureHandler$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            pipTaskOrganizer.mPipFinishResizeWCTRunnable = pipResizeGestureHandler$$ExternalSyntheticLambda2;
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -8534472667399376535L, 0, null);
            }
            if (!pipTaskOrganizer.mWaitForFixedRotation) {
                pipTaskOrganizer.scheduleAnimateResizePip(rect, rect5, f, 6, 250, pipResizeGestureHandler$$ExternalSyntheticLambda0);
            } else if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 3575265343742099329L, 0, "PipTaskOrganizer");
            }
        } else {
            pipTaskOrganizer.scheduleFinishResizePip(this.mLastResizeBounds, 7, this.mUpdateResizeBoundsCallback);
        }
        float fWidth = (this.mLastResizeBounds.width() / this.mMinSize.x) / 2.0f;
        PipDismissTargetHandler pipDismissTargetHandler = this.mPipDismissTargetHandler;
        pipDismissTargetHandler.mMagneticFieldRadiusPercent = fWidth;
        pipDismissTargetHandler.mMagneticTarget.magneticFieldRadiusPx = (int) (fWidth * pipDismissTargetHandler.mTargetSize * 1.25f);
        this.mPipUiEventLogger.log(PipUiEventLogger.PipUiEventEnum.PICTURE_IN_PICTURE_RESIZE);
    }

    public Rect getLastResizeBounds() {
        return this.mLastResizeBounds;
    }

    public final boolean isWithinDragResizeRegion(int i, int i2) {
        if (!this.mEnableDragCornerResize) {
            return false;
        }
        Rect bounds = this.mPipBoundsState.getBounds();
        Rect rect = this.mDragCornerSize;
        int i3 = this.mDelta;
        rect.set(0, 0, i3, i3);
        this.mTmpTopLeftCorner.set(this.mDragCornerSize);
        this.mTmpTopRightCorner.set(this.mDragCornerSize);
        this.mTmpBottomLeftCorner.set(this.mDragCornerSize);
        this.mTmpBottomRightCorner.set(this.mDragCornerSize);
        Rect rect2 = this.mTmpTopLeftCorner;
        int i4 = bounds.left;
        int i5 = this.mDelta;
        rect2.offset(i4 - (i5 / 2), bounds.top - (i5 / 2));
        Rect rect3 = this.mTmpTopRightCorner;
        int i6 = bounds.right;
        int i7 = this.mDelta;
        rect3.offset(i6 - (i7 / 2), bounds.top - (i7 / 2));
        Rect rect4 = this.mTmpBottomLeftCorner;
        int i8 = bounds.left;
        int i9 = this.mDelta;
        rect4.offset(i8 - (i9 / 2), bounds.bottom - (i9 / 2));
        Rect rect5 = this.mTmpBottomRightCorner;
        int i10 = bounds.right;
        int i11 = this.mDelta;
        rect5.offset(i10 - (i11 / 2), bounds.bottom - (i11 / 2));
        this.mTmpRegion.setEmpty();
        Region region = this.mTmpRegion;
        Rect rect6 = this.mTmpTopLeftCorner;
        Region.Op op = Region.Op.UNION;
        region.op(rect6, op);
        this.mTmpRegion.op(this.mTmpTopRightCorner, op);
        this.mTmpRegion.op(this.mTmpBottomLeftCorner, op);
        this.mTmpRegion.op(this.mTmpBottomRightCorner, op);
        return this.mTmpRegion.contains(i, i2);
    }

    public void onInputEvent(InputEvent inputEvent) {
        PhonePipMenuController phonePipMenuController = this.mPhonePipMenuController;
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        if ((this.mEnableDragCornerResize || this.mEnablePinchResize) && this.mPipTouchState.mAllowInputEvents && !pipBoundsState.isStashed() && (inputEvent instanceof MotionEvent)) {
            MotionEvent motionEvent = (MotionEvent) inputEvent;
            int actionMasked = motionEvent.getActionMasked();
            Rect bounds = pipBoundsState.getBounds();
            if ((actionMasked == 1 || actionMasked == 3) && !bounds.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY()) && phonePipMenuController.isMenuVisible()) {
                phonePipMenuController.hideMenu();
            }
            if (this.mEnablePinchResize && this.mOngoingPinchToResize) {
                onPinchResize(motionEvent);
                return;
            }
            if (this.mEnableDragCornerResize) {
                int actionMasked2 = motionEvent.getActionMasked();
                float x = motionEvent.getX();
                float y = motionEvent.getY() - this.mOhmOffset;
                if (actionMasked2 != 0) {
                    if (this.mAllowGesture) {
                        if (actionMasked2 != 1) {
                            if (actionMasked2 == 2) {
                                if (!this.mThresholdCrossed) {
                                    PointF pointF = this.mDownPoint;
                                    if (Math.hypot(x - pointF.x, y - pointF.y) > this.mTouchSlop) {
                                        this.mThresholdCrossed = true;
                                        this.mDownPoint.set(x, y);
                                        this.mInputManager.pilferPointers(this.mInputEventReceiver.getToken());
                                    }
                                }
                                if (this.mThresholdCrossed) {
                                    if (phonePipMenuController.isMenuVisible()) {
                                        phonePipMenuController.hideMenu(0);
                                    }
                                    Rect bounds2 = pipBoundsState.getBounds();
                                    Rect rect = this.mLastResizeBounds;
                                    PointF pointF2 = this.mDownPoint;
                                    float f = pointF2.x;
                                    float f2 = pointF2.y;
                                    int i = this.mCtrlType;
                                    Point point = this.mMinSize;
                                    rect.set(TaskResizingAlgorithm.resizeDrag(x, y, f, f2, bounds2, i, point.x, point.y, this.mMaxSize, true, this.mDownBounds.width() > this.mDownBounds.height()));
                                    this.mPipBoundsAlgorithm.transformBoundsToAspectRatio(this.mLastResizeBounds, pipBoundsState.mAspectRatio, false, true);
                                    this.mPipTaskOrganizer.scheduleUserResizePip(this.mDownBounds, this.mLastResizeBounds, 0.0f, null);
                                    pipBoundsState.setHasUserResizedPip();
                                    return;
                                }
                                return;
                            }
                            if (actionMasked2 != 3) {
                                if (actionMasked2 != 5) {
                                    return;
                                }
                                this.mAllowGesture = false;
                                return;
                            }
                        }
                        finishResize();
                        return;
                    }
                    return;
                }
                this.mLastResizeBounds.setEmpty();
                boolean z = this.mIsSysUiStateValid && isWithinDragResizeRegion((int) x, (int) y);
                this.mAllowGesture = z;
                if (z) {
                    int i2 = (int) x;
                    int i3 = (int) y;
                    Rect bounds3 = pipBoundsState.getBounds();
                    Rect rect2 = (Rect) this.mMovementBoundsSupplier.apply(bounds3);
                    this.mDisplayBounds.set(rect2.left, rect2.top, bounds3.width() + rect2.right, bounds3.height() + rect2.bottom);
                    if (this.mTmpTopLeftCorner.contains(i2, i3)) {
                        int i4 = bounds3.top;
                        Rect rect3 = this.mDisplayBounds;
                        if (i4 != rect3.top && bounds3.left != rect3.left) {
                            this.mCtrlType = 5 | this.mCtrlType;
                        }
                    }
                    if (this.mTmpTopRightCorner.contains(i2, i3)) {
                        int i5 = bounds3.top;
                        Rect rect4 = this.mDisplayBounds;
                        if (i5 != rect4.top && bounds3.right != rect4.right) {
                            this.mCtrlType |= 6;
                        }
                    }
                    if (this.mTmpBottomRightCorner.contains(i2, i3)) {
                        int i6 = bounds3.bottom;
                        Rect rect5 = this.mDisplayBounds;
                        if (i6 != rect5.bottom && bounds3.right != rect5.right) {
                            this.mCtrlType |= 10;
                        }
                    }
                    if (this.mTmpBottomLeftCorner.contains(i2, i3)) {
                        int i7 = bounds3.bottom;
                        Rect rect6 = this.mDisplayBounds;
                        if (i7 != rect6.bottom && bounds3.left != rect6.left) {
                            this.mCtrlType |= 9;
                        }
                    }
                    this.mDownPoint.set(x, y);
                    this.mDownBounds.set(pipBoundsState.getBounds());
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onPinchResize(android.view.MotionEvent r14) {
        /*
            Method dump skipped, instruction units count: 346
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.pip.phone.PipResizeGestureHandler.onPinchResize(android.view.MotionEvent):void");
    }

    public void pilferPointers() {
        this.mInputManager.pilferPointers(this.mInputEventReceiver.getToken());
    }

    public final void reloadResources() {
        this.mDelta = this.mContext.getResources().getDimensionPixelSize(R.dimen.pip_resize_edge_size);
        this.mEnableDragCornerResize = DesktopExperienceFlags.ENABLE_DESKTOP_WINDOWING_PIP.isTrue();
        this.mTouchSlop = ViewConfiguration.get(this.mContext).getScaledTouchSlop();
    }

    public final void setUserResizeBounds(Rect rect) {
        this.mUserResizeBounds.set(rect);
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
            this.mInputMonitor = this.mInputManager.monitorGestureInput("pip-resize", this.mDisplayId);
            try {
                ShellExecutor shellExecutor = this.mMainExecutor;
                PipResizeGestureHandler$$ExternalSyntheticLambda2 pipResizeGestureHandler$$ExternalSyntheticLambda2 = new PipResizeGestureHandler$$ExternalSyntheticLambda2(1);
                pipResizeGestureHandler$$ExternalSyntheticLambda2.f$0 = this;
                VarHandle.storeStoreFence();
                shellExecutor.executeBlocking(pipResizeGestureHandler$$ExternalSyntheticLambda2);
            } catch (InterruptedException e) {
                throw new RuntimeException("Failed to create input event receiver", e);
            }
        }
    }

    public void updateMaxSize(int i, int i2) {
        this.mMaxSize.set(i, i2);
    }

    public void updateMinSize(int i, int i2) {
        this.mMinSize.set(i, i2);
    }
}
