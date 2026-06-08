package com.android.wm.shell.bubbles;

import android.R;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.bubbles.BubbleStackView;
import com.android.wm.shell.protolog.ShellProtoLogGroup;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BubblesNavBarMotionEventHandler {
    public boolean mInterceptingTouches;
    public BubbleStackView.AnonymousClass4 mMotionEventListener;
    public BubblesNavBarGestureTracker$$ExternalSyntheticLambda0 mOnInterceptTouch;
    public BubblePositioner mPositioner;
    public PointF mTouchDown;
    public int mTouchSlop;
    public boolean mTrackingTouches;
    public VelocityTracker mVelocityTracker;

    public final boolean onMotionEvent(MotionEvent motionEvent) {
        BubbleStackView.AnonymousClass4 anonymousClass4 = this.mMotionEventListener;
        float x = motionEvent.getX() - this.mTouchDown.x;
        float y = motionEvent.getY() - this.mTouchDown.y;
        int action = motionEvent.getAction();
        if (action == 0) {
            BubblePositioner bubblePositioner = this.mPositioner;
            int dimensionPixelSize = bubblePositioner.mContext.getResources().getDimensionPixelSize(R.dimen.notification_2025_badge_size);
            Rect rect = bubblePositioner.mScreenRect;
            int i = rect.left;
            int i2 = rect.bottom;
            if (new Rect(i, i2 - dimensionPixelSize, rect.right, i2).contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[1]) {
                    long x2 = (int) motionEvent.getX();
                    long y2 = (int) motionEvent.getY();
                    int dimensionPixelSize2 = bubblePositioner.mContext.getResources().getDimensionPixelSize(R.dimen.notification_2025_badge_size);
                    Rect rect2 = bubblePositioner.mScreenRect;
                    int i3 = rect2.left;
                    int i4 = rect2.bottom;
                    ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, -3823162406471254633L, 5, Long.valueOf(x2), Long.valueOf(y2), String.valueOf(new Rect(i3, i4 - dimensionPixelSize2, rect2.right, i4)));
                }
                this.mTouchDown.set(motionEvent.getX(), motionEvent.getY());
                motionEvent.getX();
                motionEvent.getY();
                anonymousClass4.getClass();
                this.mTrackingTouches = true;
                return true;
            }
        } else if (action != 1) {
            if (action != 2) {
                if (action == 3 && this.mTrackingTouches) {
                    anonymousClass4.this$0.mExpandedViewAnimationController.animateBackToExpanded();
                    this.mTouchDown.set(0.0f, 0.0f);
                    this.mTrackingTouches = false;
                    this.mInterceptingTouches = false;
                    VelocityTracker velocityTracker = this.mVelocityTracker;
                    if (velocityTracker != null) {
                        velocityTracker.recycle();
                        this.mVelocityTracker = null;
                        return true;
                    }
                    return true;
                }
            } else if (this.mTrackingTouches) {
                if (!this.mInterceptingTouches && Math.hypot(x, y) > this.mTouchSlop) {
                    this.mInterceptingTouches = true;
                    this.mOnInterceptTouch.run();
                }
                if (this.mInterceptingTouches) {
                    if (this.mVelocityTracker == null) {
                        this.mVelocityTracker = VelocityTracker.obtain();
                    }
                    this.mVelocityTracker.addMovement(motionEvent);
                    anonymousClass4.onMove(y);
                    return true;
                }
                return true;
            }
        } else if (this.mTrackingTouches) {
            if (this.mInterceptingTouches) {
                if (this.mVelocityTracker == null) {
                    this.mVelocityTracker = VelocityTracker.obtain();
                }
                this.mVelocityTracker.computeCurrentVelocity(1000);
                if (this.mVelocityTracker == null) {
                    this.mVelocityTracker = VelocityTracker.obtain();
                }
                this.mVelocityTracker.getXVelocity();
                if (this.mVelocityTracker == null) {
                    this.mVelocityTracker = VelocityTracker.obtain();
                }
                anonymousClass4.onUp(this.mVelocityTracker.getYVelocity());
            }
            this.mTouchDown.set(0.0f, 0.0f);
            this.mTrackingTouches = false;
            this.mInterceptingTouches = false;
            VelocityTracker velocityTracker2 = this.mVelocityTracker;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.mVelocityTracker = null;
            }
            return true;
        }
        return false;
    }
}
