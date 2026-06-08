package com.android.systemui.statusbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.os.PowerManager;
import android.util.IndentingPrintWriter;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import com.android.app.animation.Interpolators;
import com.android.systemui.DisplayCutoutBaseView$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.Gefingerpoken;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.shade.QuickSettingsControllerImpl$$ExternalSyntheticLambda2;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import com.android.systemui.statusbar.notification.NotificationWakeUpCoordinator;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.phone.KeyguardBypassController;
import com.android.systemui.statusbar.phone.LSShadeTransitionLogger;
import com.android.systemui.statusbar.phone.LSShadeTransitionLogger$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.wm.shell.R;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PulseExpansionHandler implements Gefingerpoken, Dumpable {
    public boolean bouncerShowing;
    public final KeyguardBypassController bypassController;
    public final FalsingManager falsingManager;
    public final HeadsUpManager headsUpManager;
    public boolean isExpanding;
    public boolean leavingLockscreen;
    public final LockscreenShadeTransitionController lockscreenShadeTransitionController;
    public float mInitialTouchX;
    public float mInitialTouchY;
    public final PowerManager mPowerManager;
    public boolean mPulsing;
    public ExpandableView mStartingChild;
    public final int[] mTemp2 = new int[2];
    public QuickSettingsControllerImpl$$ExternalSyntheticLambda2 pulseExpandAbortListener;
    public final ShadeInteractor shadeInteractor;
    public NotificationStackScrollLayoutController stackScrollerController;
    public final StatusBarStateController statusBarStateController;
    public float touchSlop;
    public VelocityTracker velocityTracker;
    public final NotificationWakeUpCoordinator wakeUpCoordinator;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.PulseExpansionHandler$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ Context $context;
        public /* synthetic */ PulseExpansionHandler this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onConfigChanged(Configuration configuration) {
            PulseExpansionHandler pulseExpansionHandler = this.this$0;
            this.$context.getResources().getDimensionPixelSize(R.dimen.keyguard_drag_down_min_distance);
            pulseExpansionHandler.touchSlop = ViewConfiguration.get(r2).getScaledTouchSlop();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.PulseExpansionHandler$reset$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class C07821 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ ExpandableView $child;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.$child.setFinalActualHeight(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    public PulseExpansionHandler(Context context, NotificationWakeUpCoordinator notificationWakeUpCoordinator, KeyguardBypassController keyguardBypassController, HeadsUpManager headsUpManager, ConfigurationController configurationController, StatusBarStateController statusBarStateController, FalsingManager falsingManager, ShadeInteractor shadeInteractor, LockscreenShadeTransitionController lockscreenShadeTransitionController, DumpManager dumpManager) {
        this.wakeUpCoordinator = notificationWakeUpCoordinator;
        this.bypassController = keyguardBypassController;
        this.headsUpManager = headsUpManager;
        this.statusBarStateController = statusBarStateController;
        this.falsingManager = falsingManager;
        this.shadeInteractor = shadeInteractor;
        this.lockscreenShadeTransitionController = lockscreenShadeTransitionController;
        context.getResources().getDimensionPixelSize(R.dimen.keyguard_drag_down_min_distance);
        this.touchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$context = context;
        VarHandle.storeStoreFence();
        configurationController.addCallback(anonymousClass1);
        this.mPowerManager = (PowerManager) context.getSystemService(PowerManager.class);
        dumpManager.registerDumpable(this);
    }

    public final boolean canHandleMotionEvent() {
        return (!this.wakeUpCoordinator.getCanShowPulsingHuns() || ((Boolean) ((ShadeInteractorImpl) this.shadeInteractor).baseShadeInteractor.isQsExpanded().getValue()).booleanValue() || this.bouncerShowing) ? false : true;
    }

    public final void cancelExpansion() {
        setExpanding(false);
        ExpandableView expandableView = this.mStartingChild;
        if (expandableView != null) {
            expandableView.getClass();
            reset(expandableView, 375);
            this.mStartingChild = null;
        }
        this.lockscreenShadeTransitionController.finishPulseAnimation(true);
        this.wakeUpCoordinator.setNotificationsVisibleForExpansion(false, true, false);
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriter = new IndentingPrintWriter(printWriter, "  ");
        indentingPrintWriter.println("PulseExpansionHandler:");
        indentingPrintWriter.increaseIndent();
        DisplayCutoutBaseView$$ExternalSyntheticOutline0.m("isExpanding: ", this.isExpanding, indentingPrintWriter);
        DisplayCutoutBaseView$$ExternalSyntheticOutline0.m("leavingLockscreen: ", this.leavingLockscreen, indentingPrintWriter);
        DisplayCutoutBaseView$$ExternalSyntheticOutline0.m("mPulsing: ", this.mPulsing, indentingPrintWriter);
        DisplayCutoutBaseView$$ExternalSyntheticOutline0.m("bouncerShowing: ", this.bouncerShowing, indentingPrintWriter);
    }

    @Override // com.android.systemui.Gefingerpoken
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return canHandleMotionEvent() && startExpansion(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00cb  */
    @Override // com.android.systemui.Gefingerpoken
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouchEvent(android.view.MotionEvent r11) {
        /*
            Method dump skipped, instruction units count: 309
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.PulseExpansionHandler.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void reset(final ExpandableView expandableView, long j) {
        if (expandableView.mActualHeight == expandableView.getCollapsedHeight()) {
            if (expandableView instanceof ExpandableNotificationRow) {
                ((ExpandableNotificationRow) expandableView).setUserLocked(false);
                return;
            }
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(expandableView.mActualHeight, expandableView.getCollapsedHeight());
        valueAnimatorOfInt.setInterpolator(Interpolators.FAST_OUT_SLOW_IN);
        valueAnimatorOfInt.setDuration(j);
        C07821 c07821 = new C07821();
        c07821.$child = expandableView;
        VarHandle.storeStoreFence();
        valueAnimatorOfInt.addUpdateListener(c07821);
        valueAnimatorOfInt.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.statusbar.PulseExpansionHandler.reset.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                ExpandableView expandableView2 = expandableView;
                if (expandableView2 instanceof ExpandableNotificationRow) {
                    ((ExpandableNotificationRow) expandableView2).setUserLocked(false);
                }
            }
        });
        valueAnimatorOfInt.start();
    }

    public final void setExpanding(boolean z) {
        boolean z2 = this.isExpanding != z;
        this.isExpanding = z;
        KeyguardBypassController keyguardBypassController = this.bypassController;
        keyguardBypassController.isPulseExpanding = z;
        if (z2) {
            if (z) {
                LockscreenShadeTransitionController lockscreenShadeTransitionController = this.lockscreenShadeTransitionController;
                LSShadeTransitionLogger lSShadeTransitionLogger = lockscreenShadeTransitionController.logger;
                LogBuffer logBuffer = lSShadeTransitionLogger.buffer;
                logBuffer.commit(logBuffer.obtain("LockscreenShadeTransitionController", LogLevel.INFO, new LSShadeTransitionLogger$$ExternalSyntheticLambda0(0), null));
                ValueAnimator valueAnimator = lockscreenShadeTransitionController.pulseHeightAnimator;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    lSShadeTransitionLogger.logAnimationCancelled(true);
                    valueAnimator.cancel();
                }
            } else if (!this.leavingLockscreen) {
                keyguardBypassController.maybePerformPendingUnlock();
                QuickSettingsControllerImpl$$ExternalSyntheticLambda2 quickSettingsControllerImpl$$ExternalSyntheticLambda2 = this.pulseExpandAbortListener;
                if (quickSettingsControllerImpl$$ExternalSyntheticLambda2 != null) {
                    quickSettingsControllerImpl$$ExternalSyntheticLambda2.run();
                }
            }
            ((HeadsUpManagerImpl) this.headsUpManager).unpinAll();
        }
    }

    public final boolean startExpansion(MotionEvent motionEvent) {
        if (this.velocityTracker == null) {
            this.velocityTracker = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker = this.velocityTracker;
        velocityTracker.getClass();
        velocityTracker.addMovement(motionEvent);
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int actionMasked = motionEvent.getActionMasked();
        ExpandableView expandableView = null;
        if (actionMasked == 0) {
            setExpanding(false);
            this.leavingLockscreen = false;
            this.mStartingChild = null;
            this.mInitialTouchY = y;
            this.mInitialTouchX = x;
            return false;
        }
        if (actionMasked == 1) {
            VelocityTracker velocityTracker2 = this.velocityTracker;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
            }
            this.velocityTracker = null;
            setExpanding(false);
            return false;
        }
        if (actionMasked == 2) {
            float f = y - this.mInitialTouchY;
            if (f > this.touchSlop && f > Math.abs(x - this.mInitialTouchX)) {
                setExpanding(true);
                float f2 = this.mInitialTouchX;
                float f3 = this.mInitialTouchY;
                if (this.mStartingChild == null && !this.bypassController.getBypassEnabled()) {
                    NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.stackScrollerController;
                    if (notificationStackScrollLayoutController == null) {
                        notificationStackScrollLayoutController = null;
                    }
                    notificationStackScrollLayoutController.mView.getLocationOnScreen(this.mTemp2);
                    float f4 = f2 + r7[0];
                    float f5 = f3 + r7[1];
                    NotificationStackScrollLayoutController notificationStackScrollLayoutController2 = this.stackScrollerController;
                    if (notificationStackScrollLayoutController2 == null) {
                        notificationStackScrollLayoutController2 = null;
                    }
                    ExpandableView childAtRawPosition = notificationStackScrollLayoutController2.mView.getChildAtRawPosition(f4, f5);
                    if (childAtRawPosition != null && childAtRawPosition.isContentExpandable()) {
                        expandableView = childAtRawPosition;
                    }
                    this.mStartingChild = expandableView;
                    if (expandableView != null && (expandableView instanceof ExpandableNotificationRow)) {
                        ((ExpandableNotificationRow) expandableView).setUserLocked(true);
                    }
                }
                this.mInitialTouchY = y;
                this.mInitialTouchX = x;
                return true;
            }
        } else if (actionMasked == 3) {
            VelocityTracker velocityTracker3 = this.velocityTracker;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
            }
            this.velocityTracker = null;
            setExpanding(false);
            return false;
        }
        return false;
    }
}
