package com.android.systemui;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Trace;
import android.util.ArrayMap;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.flags.FeatureFlagsClassicDebug;
import com.android.systemui.flags.Flags;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.stack.MagneticNotificationRowManagerImpl;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.notification.stack.NotificationSwipeHelper;
import com.android.wm.shell.animation.FlingAnimationUtils;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SwipeHelper implements Gefingerpoken, Dumpable {
    public NotificationSwipeHelper.NotificationCallback mCallback;
    public boolean mCanCurrViewBeDimissed;
    public float mDensityScale;
    public ArrayMap mDismissPendingMap;
    public float[] mDownLocation;
    public boolean mFadeDependingOnAmountSwiped;
    public FalsingManager mFalsingManager;
    public int mFalsingThreshold;
    public FeatureFlags mFeatureFlags;
    public FlingAnimationUtils mFlingAnimationUtils;
    public Handler mHandler;
    public float mInitialTouchPos;
    public boolean mIsSwiping;
    public boolean mLongPressSent;
    public long mLongPressTimeout;
    public boolean mMenuRowIntercepting;
    public float mPagingTouchSlop;
    public AnonymousClass1 mPerformLongPress;
    public float mPerpendicularInitialTouchPos;
    public float mSlopMultiplier;
    public float mSnapBackDirection;
    public PhysicsAnimator.SpringConfig mSnapBackSpringConfig;
    public boolean mSnappingChild;
    public boolean mTouchAboveFalsingThreshold;
    public int mTouchSlop;
    public float mTouchSlopMultiplier;
    public ExpandableView mTouchedView;
    public float mTranslation;
    public VelocityTracker mVelocityTracker;

    /* JADX INFO: renamed from: com.android.systemui.SwipeHelper$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public int[] mViewOffset;
        public /* synthetic */ NotificationSwipeHelper this$0;

        @Override // java.lang.Runnable
        public final void run() {
            NotificationSwipeHelper notificationSwipeHelper = this.this$0;
            ExpandableView expandableView = notificationSwipeHelper.mTouchedView;
            if (expandableView == null || notificationSwipeHelper.mLongPressSent) {
                return;
            }
            notificationSwipeHelper.mLongPressSent = true;
            if (expandableView instanceof ExpandableNotificationRow) {
                expandableView.getLocationOnScreen(this.mViewOffset);
                NotificationSwipeHelper notificationSwipeHelper2 = this.this$0;
                float[] fArr = notificationSwipeHelper2.mDownLocation;
                boolean zCanDragAndDrop = false;
                int i = (int) fArr[0];
                int[] iArr = this.mViewOffset;
                int i2 = i - iArr[0];
                int i3 = ((int) fArr[1]) - iArr[1];
                notificationSwipeHelper2.mTouchedView.sendAccessibilityEvent(2);
                ((ExpandableNotificationRow) this.this$0.mTouchedView).doLongClickCallback(i2, i3);
                NotificationSwipeHelper notificationSwipeHelper3 = this.this$0;
                ExpandableView expandableView2 = notificationSwipeHelper3.mTouchedView;
                if (((FeatureFlagsClassicDebug) notificationSwipeHelper3.mFeatureFlags).isEnabled(Flags.NOTIFICATION_DRAG_TO_CONTENTS) && (expandableView2 instanceof ExpandableNotificationRow)) {
                    zCanDragAndDrop = ((ExpandableNotificationRow) expandableView2).mEntryAdapter.canDragAndDrop();
                }
                if (zCanDragAndDrop) {
                    NotificationSwipeHelper notificationSwipeHelper4 = this.this$0;
                    ((NotificationStackScrollLayoutController.AnonymousClass8) ((SwipeHelper) notificationSwipeHelper4).mCallback).this$0.mLongPressedView = notificationSwipeHelper4.mTouchedView;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.SwipeHelper$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ SwipeHelper this$0;
        public /* synthetic */ View val$animView;
        public /* synthetic */ boolean val$canBeDismissed;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.this$0.updateSwipeProgressFromOffset(this.val$animView, ((Float) valueAnimator.getAnimatedValue()).floatValue(), this.val$canBeDismissed);
        }
    }

    public final void cancelLongPress() {
        this.mHandler.removeCallbacks(this.mPerformLongPress);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void dismissChild(final android.view.View r18, float r19, final com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout$$ExternalSyntheticLambda9 r20, long r21, boolean r23, long r24, boolean r26) {
        /*
            Method dump skipped, instruction units count: 363
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.SwipeHelper.dismissChild(android.view.View, float, com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout$$ExternalSyntheticLambda9, long, boolean, long, boolean):void");
    }

    public abstract void dismissChild(View view, float f, boolean z);

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.append("mTouchedView=").print(this.mTouchedView);
        if (this.mTouchedView instanceof ExpandableNotificationRow) {
            PrintWriter printWriterAppend = printWriter.append(" key=");
            ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) this.mTouchedView;
            printWriterAppend.println(expandableNotificationRow == null ? "null" : expandableNotificationRow.mLoggingKey);
        } else {
            printWriter.println();
        }
        printWriter.append("mIsSwiping=").println(this.mIsSwiping);
        printWriter.append("mSnappingChild=").println(this.mSnappingChild);
        printWriter.append("mLongPressSent=").println(this.mLongPressSent);
        printWriter.append("mInitialTouchPos=").println(this.mInitialTouchPos);
        printWriter.append("mTranslation=").println(this.mTranslation);
        printWriter.append("mCanCurrViewBeDimissed=").println(this.mCanCurrViewBeDimissed);
        printWriter.append("mMenuRowIntercepting=").println(this.mMenuRowIntercepting);
        printWriter.append("mDismissPendingMap: ").println(this.mDismissPendingMap.size());
        if (this.mDismissPendingMap.isEmpty()) {
            return;
        }
        ArrayMap arrayMap = this.mDismissPendingMap;
        SwipeHelper$$ExternalSyntheticLambda0 swipeHelper$$ExternalSyntheticLambda0 = new SwipeHelper$$ExternalSyntheticLambda0();
        swipeHelper$$ExternalSyntheticLambda0.f$0 = printWriter;
        VarHandle.storeStoreFence();
        arrayMap.forEach(swipeHelper$$ExternalSyntheticLambda0);
    }

    public abstract float getEscapeVelocity();

    public float getMinDismissVelocity() {
        return getEscapeVelocity();
    }

    public float getSwipeAlpha(float f) {
        return this.mFadeDependingOnAmountSwiped ? Math.max(1.0f - f, 0.0f) : 1.0f - Math.max(0.0f, Math.min(1.0f, f / 0.6f));
    }

    public abstract float getTranslation(View view);

    public abstract Animator getViewTranslationAnimator(View view, float f, ValueAnimator.AnimatorUpdateListener animatorUpdateListener);

    public final boolean isDismissGesture(MotionEvent motionEvent) {
        getTranslation(this.mTouchedView);
        if (motionEvent.getActionMasked() != 1 || this.mFalsingManager.isUnlockingDisabled() || isFalseGesture() || !isSwipeDismissible()) {
            return false;
        }
        return ((NotificationStackScrollLayoutController.AnonymousClass8) this.mCallback).canChildBeDismissed(this.mTouchedView);
    }

    public final boolean isFalseGesture() {
        boolean zOnKeyguard = ((NotificationStackScrollLayoutController.AnonymousClass8) this.mCallback).this$0.mView.onKeyguard();
        FalsingManager falsingManager = this.mFalsingManager;
        if (falsingManager.isClassifierEnabled()) {
            if (!zOnKeyguard || !falsingManager.isFalseTouch(1)) {
                return false;
            }
        } else if (!zOnKeyguard || this.mTouchAboveFalsingThreshold) {
            return false;
        }
        return true;
    }

    public final boolean isSwipeDismissible() {
        float xVelocity = this.mVelocityTracker.getXVelocity();
        NotificationSwipeHelper.NotificationCallback notificationCallback = this.mCallback;
        ExpandableView expandableView = this.mTouchedView;
        NotificationStackScrollLayoutController.AnonymousClass8 anonymousClass8 = (NotificationStackScrollLayoutController.AnonymousClass8) notificationCallback;
        anonymousClass8.getClass();
        if (!(expandableView instanceof ExpandableNotificationRow)) {
            return false;
        }
        MagneticNotificationRowManagerImpl magneticNotificationRowManagerImpl = anonymousClass8.this$0.mMagneticNotificationRowManager;
        magneticNotificationRowManagerImpl.getClass();
        if (!Intrinsics.areEqual(((ExpandableNotificationRow) expandableView).mMagneticRowListener, MagneticNotificationRowManagerImpl.swipedListener(magneticNotificationRowManagerImpl.currentMagneticListeners))) {
            return false;
        }
        boolean z = Math.abs(xVelocity) >= magneticNotificationRowManagerImpl.dismissVelocity;
        boolean z2 = z && magneticNotificationRowManagerImpl.detachDirectionEstimator.direction != Math.signum(xVelocity);
        int iOrdinal = magneticNotificationRowManagerImpl.currentState.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
            return z;
        }
        if (iOrdinal == 3) {
            return !z2;
        }
        throw new NoWhenBranchMatchedException();
    }

    public abstract void onChildSnappedBack(View view, float f);

    @Override // com.android.systemui.Gefingerpoken
    public abstract boolean onInterceptTouchEvent(MotionEvent motionEvent);

    /* JADX WARN: Removed duplicated region for block: B:23:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0129  */
    @Override // com.android.systemui.Gefingerpoken
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouchEvent(android.view.MotionEvent r9) {
        /*
            Method dump skipped, instruction units count: 380
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.SwipeHelper.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void resetSwipeStates(boolean z) {
        Animator animator;
        ExpandableView expandableView = this.mTouchedView;
        boolean z2 = this.mSnappingChild;
        boolean z3 = this.mIsSwiping;
        this.mTouchedView = null;
        this.mIsSwiping = false;
        boolean z4 = z | z3;
        if (z4) {
            this.mSnappingChild = false;
        }
        if (expandableView == null) {
            return;
        }
        boolean z5 = z4 && z2;
        if (z5) {
            if ((expandableView instanceof ExpandableNotificationRow) && (animator = ((ExpandableNotificationRow) expandableView).mTranslateAnim) != null) {
                animator.cancel();
            }
            PhysicsAnimator.Companion.getInstance(expandableView).cancel();
        }
        if (z4) {
            snapChildIfNeeded(expandableView, 0.0f, false);
        }
        if (z3 || z5) {
            onChildSnappedBack(expandableView, 0.0f);
        }
    }

    public abstract void setTranslation(View view, float f);

    public abstract void snapChild(View view, float f, float f2);

    public final void snapChildIfNeeded(View view, float f, boolean z) {
        if ((this.mIsSwiping && this.mTouchedView == view) || this.mSnappingChild) {
            return;
        }
        Animator animator = (Animator) this.mDismissPendingMap.get(view);
        if (animator != null) {
            animator.cancel();
        } else if (getTranslation(view) == 0.0f) {
            return;
        }
        if (z) {
            snapChild(view, f, 0.0f);
            return;
        }
        boolean zCanChildBeDismissed = ((NotificationStackScrollLayoutController.AnonymousClass8) this.mCallback).canChildBeDismissed(view);
        setTranslation(view, 0.0f);
        updateSwipeProgressFromOffset(view, getTranslation(view), zCanChildBeDismissed);
    }

    public abstract boolean swipedFastEnough();

    public final void updateSwipeProgressFromOffset(View view, float f, boolean z) {
        float fMin = f == 0.0f ? 0.0f : Math.min(Math.max(0.0f, Math.abs(f / view.getMeasuredWidth())), 1.0f);
        this.mCallback.getClass();
        if (z || f == 0.0f) {
            if (fMin == 0.0f || fMin == 1.0f) {
                view.setLayerType(0, null);
            } else {
                view.setLayerType(2, null);
            }
            float swipeAlpha = getSwipeAlpha(fMin);
            if (view instanceof ExpandableNotificationRow) {
                ((ExpandableNotificationRow) view).setContentAlpha(swipeAlpha);
            }
        }
        Trace.beginSection("SwipeHelper.invalidateGlobalRegion");
        RectF rectF = new RectF(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        while (view.getParent() != null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
            view.getMatrix().mapRect(rectF);
            view.invalidate((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
        }
        Trace.endSection();
    }
}
