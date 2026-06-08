package com.android.systemui.statusbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.MotionEvent;
import com.android.internal.logging.UiEventLoggerImpl;
import com.android.systemui.Gefingerpoken;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.shade.data.repository.ShadeRepository;
import com.android.systemui.shade.data.repository.ShadeRepositoryImpl;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.phone.LSShadeTransitionLogger;
import com.android.systemui.statusbar.phone.LSShadeTransitionLogger$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.phone.LockscreenGestureLogger;
import com.android.wm.shell.shared.animation.Interpolators;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DragDownHelper implements Gefingerpoken {
    public float dragDownAmountOnStart;
    public LockscreenShadeTransitionController dragDownCallback;
    public boolean draggedFarEnough;
    public NotificationStackScrollLayout.AnonymousClass6 expandCallback;
    public FalsingManager falsingManager;
    public float initialTouchX;
    public float initialTouchY;
    public boolean isDraggingDown;
    public float lastHeight;
    public int minDragDistance;
    public ShadeRepository shadeRepository;
    public float slopMultiplier;
    public ExpandableView startingChild;
    public float touchSlop;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.DragDownHelper$cancelChildExpansion$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ ExpandableView $child;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.$child.setFinalActualHeight(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    public final void cancelChildExpansion(final ExpandableView expandableView, long j) {
        if (expandableView.mActualHeight == expandableView.getCollapsedHeight()) {
            NotificationStackScrollLayout.AnonymousClass6 anonymousClass6 = this.expandCallback;
            if (anonymousClass6 == null) {
                anonymousClass6 = null;
            }
            anonymousClass6.setUserLockedChild(expandableView, false);
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(expandableView.mActualHeight, expandableView.getCollapsedHeight());
        valueAnimatorOfInt.setInterpolator(Interpolators.FAST_OUT_SLOW_IN);
        valueAnimatorOfInt.setDuration(j);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$child = expandableView;
        VarHandle.storeStoreFence();
        valueAnimatorOfInt.addUpdateListener(anonymousClass1);
        valueAnimatorOfInt.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.statusbar.DragDownHelper.cancelChildExpansion.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                NotificationStackScrollLayout.AnonymousClass6 anonymousClass62 = DragDownHelper.this.expandCallback;
                if (anonymousClass62 == null) {
                    anonymousClass62 = null;
                }
                anonymousClass62.setUserLockedChild(expandableView, false);
            }
        });
        valueAnimatorOfInt.start();
    }

    public final void captureStartingChild$1(float f, float f2) {
        if (this.startingChild == null) {
            NotificationStackScrollLayout.AnonymousClass6 anonymousClass6 = this.expandCallback;
            if (anonymousClass6 == null) {
                anonymousClass6 = null;
            }
            ExpandableView childAtRawPosition = anonymousClass6.this$0.getChildAtRawPosition(f, f2);
            this.startingChild = childAtRawPosition;
            if (childAtRawPosition != null) {
                if (!this.dragDownCallback.isDragDownEnabledForView$frameworks__base__packages__SystemUI__android_common__SystemUI_core(childAtRawPosition)) {
                    this.startingChild = null;
                } else {
                    NotificationStackScrollLayout.AnonymousClass6 anonymousClass62 = this.expandCallback;
                    (anonymousClass62 != null ? anonymousClass62 : null).setUserLockedChild(this.startingChild, true);
                }
            }
        }
    }

    @Override // com.android.systemui.Gefingerpoken
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        String str;
        LockscreenShadeTransitionController lockscreenShadeTransitionController = this.dragDownCallback;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.draggedFarEnough = false;
            this.isDraggingDown = false;
            this.startingChild = null;
            this.initialTouchY = y;
            this.initialTouchX = x;
            return false;
        }
        if (actionMasked == 2) {
            float f = y - this.initialTouchY;
            if (f > (motionEvent.getClassification() == 1 ? this.touchSlop * this.slopMultiplier : this.touchSlop) && f > Math.abs(x - this.initialTouchX)) {
                this.isDraggingDown = true;
                captureStartingChild$1(this.initialTouchX, this.initialTouchY);
                this.initialTouchY = y;
                this.initialTouchX = x;
                ExpandableView expandableView = this.startingChild;
                LSShadeTransitionLogger lSShadeTransitionLogger = lockscreenShadeTransitionController.logger;
                LogBuffer logBuffer = lSShadeTransitionLogger.buffer;
                LogMessage logMessageObtain = logBuffer.obtain("LockscreenShadeTransitionController", LogLevel.INFO, new LSShadeTransitionLogger$$ExternalSyntheticLambda0(7), null);
                ExpandableNotificationRow expandableNotificationRow = expandableView instanceof ExpandableNotificationRow ? (ExpandableNotificationRow) expandableView : null;
                if (expandableNotificationRow == null || (str = expandableNotificationRow.mLoggingKey) == null) {
                    str = "no entry";
                }
                ((LogMessageImpl) logMessageObtain).str1 = str;
                logBuffer.commit(logMessageObtain);
                NotificationStackScrollLayoutController notificationStackScrollLayoutController = lockscreenShadeTransitionController.nsslController;
                if (notificationStackScrollLayoutController == null) {
                    notificationStackScrollLayoutController = null;
                }
                notificationStackScrollLayoutController.mView.cancelLongPress();
                NotificationStackScrollLayoutController notificationStackScrollLayoutController2 = lockscreenShadeTransitionController.nsslController;
                if (notificationStackScrollLayoutController2 == null) {
                    notificationStackScrollLayoutController2 = null;
                }
                notificationStackScrollLayoutController2.checkSnoozeLeavebehind();
                ValueAnimator valueAnimator = lockscreenShadeTransitionController.dragDownAnimator;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    lSShadeTransitionLogger.logAnimationCancelled(false);
                    valueAnimator.cancel();
                }
                this.dragDownAmountOnStart = lockscreenShadeTransitionController.dragDownAmount;
                z = this.startingChild != null || lockscreenShadeTransitionController.isDragDownAnywhereEnabled$frameworks__base__packages__SystemUI__android_common__SystemUI_core();
                if (z) {
                    StateFlowImpl stateFlowImpl = ((ShadeRepositoryImpl) this.shadeRepository).legacyLockscreenShadeTracking;
                    Boolean bool = Boolean.TRUE;
                    stateFlowImpl.getClass();
                    stateFlowImpl.updateState(null, bool);
                }
            }
        }
        return z;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.android.systemui.Gefingerpoken
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        String str;
        String str2;
        String str3;
        FalsingManager falsingManager = this.falsingManager;
        LockscreenShadeTransitionController lockscreenShadeTransitionController = this.dragDownCallback;
        StatusBarStateControllerImpl statusBarStateControllerImpl = lockscreenShadeTransitionController.statusBarStateController;
        if (this.isDraggingDown) {
            float y = motionEvent.getY();
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 1) {
                if (falsingManager.isUnlockingDisabled() || ((statusBarStateControllerImpl.mState == 1 && (falsingManager.isFalseTouch(2) || !this.draggedFarEnough)) || !lockscreenShadeTransitionController.canDragDown$frameworks__base__packages__SystemUI__android_common__SystemUI_core())) {
                    stopDragging();
                    return false;
                }
                float f = y - this.initialTouchY;
                ExpandableView expandableView = this.startingChild;
                int i = (int) f;
                LSShadeTransitionLogger lSShadeTransitionLogger = lockscreenShadeTransitionController.logger;
                LogBuffer logBuffer = lSShadeTransitionLogger.buffer;
                String str4 = "no entry";
                if (lockscreenShadeTransitionController.canDragDown$frameworks__base__packages__SystemUI__android_common__SystemUI_core()) {
                    LockscreenShadeTransitionController$onDraggedDown$cancelRunnable$1 lockscreenShadeTransitionController$onDraggedDown$cancelRunnable$1 = new LockscreenShadeTransitionController$onDraggedDown$cancelRunnable$1();
                    lockscreenShadeTransitionController$onDraggedDown$cancelRunnable$1.this$0 = lockscreenShadeTransitionController;
                    VarHandle.storeStoreFence();
                    NotificationStackScrollLayoutController notificationStackScrollLayoutController = lockscreenShadeTransitionController.nsslController;
                    if (notificationStackScrollLayoutController == null) {
                        notificationStackScrollLayoutController = null;
                    }
                    if (notificationStackScrollLayoutController.mDynamicPrivacyController.isInLockedDownShade()) {
                        LogMessage logMessageObtain = logBuffer.obtain("LockscreenShadeTransitionController", LogLevel.INFO, new LSShadeTransitionLogger$$ExternalSyntheticLambda0(9), null);
                        ExpandableNotificationRow expandableNotificationRow = expandableView instanceof ExpandableNotificationRow ? (ExpandableNotificationRow) expandableView : null;
                        if (expandableNotificationRow != null && (str3 = expandableNotificationRow.mLoggingKey) != null) {
                            str4 = str3;
                        }
                        ((LogMessageImpl) logMessageObtain).str1 = str4;
                        logBuffer.commit(logMessageObtain);
                        statusBarStateControllerImpl.mLeaveOpenOnKeyguardHide = true;
                        ActivityStarter activityStarter = lockscreenShadeTransitionController.activityStarter;
                        LockscreenShadeTransitionController$onDraggedDown$1 lockscreenShadeTransitionController$onDraggedDown$1 = new LockscreenShadeTransitionController$onDraggedDown$1();
                        lockscreenShadeTransitionController$onDraggedDown$1.this$0 = lockscreenShadeTransitionController;
                        VarHandle.storeStoreFence();
                        activityStarter.dismissKeyguardThenExecute(lockscreenShadeTransitionController$onDraggedDown$1, lockscreenShadeTransitionController$onDraggedDown$cancelRunnable$1, false);
                    } else {
                        LockscreenGestureLogger lockscreenGestureLogger = lSShadeTransitionLogger.lockscreenGestureLogger;
                        LogMessage logMessageObtain2 = logBuffer.obtain("LockscreenShadeTransitionController", LogLevel.INFO, new LSShadeTransitionLogger$$ExternalSyntheticLambda0(8), null);
                        ExpandableNotificationRow expandableNotificationRow2 = expandableView instanceof ExpandableNotificationRow ? (ExpandableNotificationRow) expandableView : null;
                        if (expandableNotificationRow2 != null && (str2 = expandableNotificationRow2.mLoggingKey) != null) {
                            str4 = str2;
                        }
                        ((LogMessageImpl) logMessageObtain2).str1 = str4;
                        logBuffer.commit(logMessageObtain2);
                        lockscreenGestureLogger.write(187, (int) (i / lSShadeTransitionLogger.displayMetrics.density), 0);
                        new UiEventLoggerImpl().log(LockscreenGestureLogger.LockscreenUiEvent.LOCKSCREEN_PULL_SHADE_OPEN);
                        if (!lockscreenShadeTransitionController.ambientState.mDozing || expandableView != null) {
                            LockscreenShadeTransitionController$$ExternalSyntheticLambda8 lockscreenShadeTransitionController$$ExternalSyntheticLambda8 = new LockscreenShadeTransitionController$$ExternalSyntheticLambda8();
                            lockscreenShadeTransitionController$$ExternalSyntheticLambda8.f$0 = expandableView;
                            lockscreenShadeTransitionController$$ExternalSyntheticLambda8.f$1 = lockscreenShadeTransitionController;
                            VarHandle.storeStoreFence();
                            lockscreenShadeTransitionController.goToLockedShadeInternal(expandableView, lockscreenShadeTransitionController$$ExternalSyntheticLambda8, lockscreenShadeTransitionController$onDraggedDown$cancelRunnable$1);
                        }
                    }
                } else {
                    LogMessage logMessageObtain3 = logBuffer.obtain("LockscreenShadeTransitionController", LogLevel.INFO, new LSShadeTransitionLogger$$ExternalSyntheticLambda0(10), null);
                    ExpandableNotificationRow expandableNotificationRow3 = expandableView instanceof ExpandableNotificationRow ? (ExpandableNotificationRow) expandableView : null;
                    if (expandableNotificationRow3 != null && (str = expandableNotificationRow3.mLoggingKey) != null) {
                        str4 = str;
                    }
                    ((LogMessageImpl) logMessageObtain3).str1 = str4;
                    logBuffer.commit(logMessageObtain3);
                    lockscreenShadeTransitionController.setDragDownAmountAnimated(0.0f, 0L, null);
                }
                ExpandableView expandableView2 = this.startingChild;
                if (expandableView2 != null) {
                    NotificationStackScrollLayout.AnonymousClass6 anonymousClass6 = this.expandCallback;
                    if (anonymousClass6 == null) {
                        anonymousClass6 = null;
                    }
                    anonymousClass6.setUserLockedChild(expandableView2, false);
                    this.startingChild = null;
                }
                this.isDraggingDown = false;
                StateFlowImpl stateFlowImpl = ((ShadeRepositoryImpl) this.shadeRepository).legacyLockscreenShadeTracking;
                Boolean bool = Boolean.FALSE;
                stateFlowImpl.getClass();
                stateFlowImpl.updateState(null, bool);
                return true;
            }
            if (actionMasked == 2) {
                float f2 = this.initialTouchY;
                this.lastHeight = y - f2;
                captureStartingChild$1(this.initialTouchX, f2);
                lockscreenShadeTransitionController.setDragDownAmount$frameworks__base__packages__SystemUI__android_common__SystemUI_core(this.lastHeight + this.dragDownAmountOnStart);
                ExpandableView expandableView3 = this.startingChild;
                if (expandableView3 != null) {
                    float f3 = this.lastHeight;
                    float f4 = f3 >= 0.0f ? f3 : 0.0f;
                    boolean zIsContentExpandable = expandableView3.isContentExpandable();
                    float collapsedHeight = f4 * (zIsContentExpandable ? 0.5f : 0.15f);
                    if (zIsContentExpandable && expandableView3.getCollapsedHeight() + collapsedHeight > expandableView3.getMaxContentHeight()) {
                        collapsedHeight -= ((expandableView3.getCollapsedHeight() + collapsedHeight) - expandableView3.getMaxContentHeight()) * 0.85f;
                    }
                    expandableView3.setFinalActualHeight((int) (expandableView3.getCollapsedHeight() + collapsedHeight));
                }
                if (this.lastHeight > this.minDragDistance) {
                    if (!this.draggedFarEnough) {
                        this.draggedFarEnough = true;
                        return true;
                    }
                } else if (this.draggedFarEnough) {
                    this.draggedFarEnough = false;
                }
                return true;
            }
            if (actionMasked == 3) {
                stopDragging();
                return false;
            }
        }
        return false;
    }

    public final void stopDragging() {
        ExpandableView expandableView = this.startingChild;
        if (expandableView != null) {
            cancelChildExpansion(expandableView, 375L);
            this.startingChild = null;
        }
        this.isDraggingDown = false;
        StateFlowImpl stateFlowImpl = ((ShadeRepositoryImpl) this.shadeRepository).legacyLockscreenShadeTracking;
        Boolean bool = Boolean.FALSE;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, bool);
        LockscreenShadeTransitionController lockscreenShadeTransitionController = this.dragDownCallback;
        LogBuffer logBuffer = lockscreenShadeTransitionController.logger.buffer;
        logBuffer.commit(logBuffer.obtain("LockscreenShadeTransitionController", LogLevel.INFO, new LSShadeTransitionLogger$$ExternalSyntheticLambda0(4), null));
        NotificationStackScrollLayoutController notificationStackScrollLayoutController = lockscreenShadeTransitionController.nsslController;
        if (notificationStackScrollLayoutController == null) {
            notificationStackScrollLayoutController = null;
        }
        NotificationStackScrollLayout notificationStackScrollLayout = notificationStackScrollLayoutController.mView;
        notificationStackScrollLayout.mScroller.delegate.abortAnimation();
        notificationStackScrollLayout.setOwnScrollY(0);
        NotificationStackScrollLayoutController notificationStackScrollLayoutController2 = lockscreenShadeTransitionController.nsslController;
        if (notificationStackScrollLayoutController2 == null) {
            notificationStackScrollLayoutController2 = null;
        }
        notificationStackScrollLayoutController2.mView.mCheckForLeavebehind = true;
        lockscreenShadeTransitionController.setDragDownAmountAnimated(0.0f, 0L, null);
    }
}
