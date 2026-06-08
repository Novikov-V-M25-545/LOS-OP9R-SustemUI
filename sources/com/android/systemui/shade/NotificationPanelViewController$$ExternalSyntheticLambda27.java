package com.android.systemui.shade;

import com.android.app.viewcapture.data.ViewNode;
import com.android.systemui.keyguard.domain.interactor.KeyguardClockInteractor;
import com.android.systemui.keyguard.shared.model.ClockSize;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.statusbar.phone.KeyguardClockPositionAlgorithm;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationPanelViewController$$ExternalSyntheticLambda27 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationPanelViewController f$0;

    public /* synthetic */ NotificationPanelViewController$$ExternalSyntheticLambda27(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        NotificationPanelViewController notificationPanelViewController = this.f$0;
        switch (i) {
            case 0:
                MediaDataManager mediaDataManager = notificationPanelViewController.mMediaDataManager;
                KeyguardClockInteractor keyguardClockInteractor = notificationPanelViewController.mKeyguardClockInteractor;
                ClockSize clockSize = notificationPanelViewController.mSplitShadeEnabled ? (!mediaDataManager.hasActiveMedia() || (notificationPanelViewController.mDozing && notificationPanelViewController.mDozeParameters.getAlwaysOn())) ? ClockSize.LARGE : ClockSize.SMALL : (notificationPanelViewController.mActiveNotificationsInteractor.getAreAnyNotificationsPresentValue() || mediaDataManager.hasActiveMedia()) ? ClockSize.SMALL : ClockSize.LARGE;
                StateFlowImpl stateFlowImpl = keyguardClockInteractor.keyguardClockRepository._clockSize;
                stateFlowImpl.getClass();
                stateFlowImpl.updateState(null, clockSize);
                notificationPanelViewController.updateKeyguardStatusViewAlignment();
                notificationPanelViewController.mScreenOffAnimationController.shouldExpandNotifications();
                KeyguardClockPositionAlgorithm keyguardClockPositionAlgorithm = notificationPanelViewController.mClockPositionAlgorithm;
                float f = notificationPanelViewController.mOverStretchAmount;
                boolean bypassEnabled = notificationPanelViewController.mKeyguardBypassController.getBypassEnabled();
                int headerHeight = notificationPanelViewController.mQsController.getHeaderHeight();
                boolean z = notificationPanelViewController.mSplitShadeEnabled;
                keyguardClockPositionAlgorithm.mOverStretchAmount = f;
                keyguardClockPositionAlgorithm.mBypassEnabled = bypassEnabled;
                keyguardClockPositionAlgorithm.mUnlockedStackScrollerPadding = headerHeight;
                keyguardClockPositionAlgorithm.mIsSplitShade = z;
                KeyguardClockPositionAlgorithm keyguardClockPositionAlgorithm2 = notificationPanelViewController.mClockPositionAlgorithm;
                KeyguardClockPositionAlgorithm.Result result = notificationPanelViewController.mClockPositionResult;
                boolean z2 = keyguardClockPositionAlgorithm2.mBypassEnabled;
                int i2 = 0;
                result.stackScrollerPadding = z2 ? (int) (keyguardClockPositionAlgorithm2.mUnlockedStackScrollerPadding + keyguardClockPositionAlgorithm2.mOverStretchAmount) : keyguardClockPositionAlgorithm2.mIsSplitShade ? keyguardClockPositionAlgorithm2.mSplitShadeTargetTopMargin - keyguardClockPositionAlgorithm2.mSplitShadeTopNotificationsMargin : 0;
                if (z2) {
                    i2 = keyguardClockPositionAlgorithm2.mUnlockedStackScrollerPadding;
                } else if (keyguardClockPositionAlgorithm2.mIsSplitShade) {
                    i2 = keyguardClockPositionAlgorithm2.mSplitShadeTargetTopMargin;
                }
                result.stackScrollerPaddingExpanded = i2;
                break;
            case 1:
                notificationPanelViewController.fling(0.0f, notificationPanelViewController.mNextCollapseSpeedUpFactor, false, false);
                break;
            case 2:
                notificationPanelViewController.mHeadsUpAnimatingAway = false;
                notificationPanelViewController.mNotificationStackScrollLayoutController.mView.setHeadsUpAnimatingAway(false);
                notificationPanelViewController.updateVisibility$3();
                notificationPanelViewController.updateExpansionAndVisibility();
                break;
            case 3:
                if (notificationPanelViewController.mExpandedFraction == 0.0f) {
                    notificationPanelViewController.mView.post(notificationPanelViewController.mHideExpandedRunnable);
                }
                break;
            case 4:
                notificationPanelViewController.collapse(1.0f, false);
                break;
            case 5:
                notificationPanelViewController.setListening$1(false);
                break;
            case 6:
                NotificationPanelView notificationPanelView = notificationPanelViewController.mView;
                notificationPanelView.getParent().invalidateChild(notificationPanelView, NotificationPanelViewController.M_DUMMY_DIRTY_RECT);
                break;
            case 7:
                StateFlowImpl stateFlowImpl2 = notificationPanelViewController.mIsBrightnessMirrorShowing;
                Boolean bool = Boolean.FALSE;
                stateFlowImpl2.getClass();
                stateFlowImpl2.updateState(null, bool);
                break;
            case 8:
                notificationPanelViewController.mLatencyTracker.onActionEnd(0);
                break;
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl = (NotificationShadeWindowControllerImpl) notificationPanelViewController.mNotificationShadeWindowController;
                NotificationShadeWindowState notificationShadeWindowState = notificationShadeWindowControllerImpl.mCurrentState;
                notificationShadeWindowState.forceWindowCollapsed = false;
                notificationShadeWindowControllerImpl.apply(notificationShadeWindowState);
                break;
            default:
                notificationPanelViewController.instantCollapse();
                break;
        }
    }
}
