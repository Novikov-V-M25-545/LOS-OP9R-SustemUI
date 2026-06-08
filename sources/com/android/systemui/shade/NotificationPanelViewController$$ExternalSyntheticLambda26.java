package com.android.systemui.shade;

import android.animation.ValueAnimator;
import com.android.keyguard.ClockEventController$$ExternalSyntheticOutline0;
import com.android.systemui.DejankUtils;
import com.android.systemui.shade.data.repository.ShadeRepositoryImpl;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationPanelViewController$$ExternalSyntheticLambda26 implements Runnable {
    public /* synthetic */ NotificationPanelViewController f$0;
    public /* synthetic */ float f$1;

    @Override // java.lang.Runnable
    public final void run() {
        NotificationPanelViewController notificationPanelViewController = this.f$0;
        QuickSettingsControllerImpl quickSettingsControllerImpl = notificationPanelViewController.mQsController;
        float f = this.f$1;
        if (notificationPanelViewController.mExpandLatencyTracking && f != 0.0f) {
            NotificationPanelViewController$$ExternalSyntheticLambda27 notificationPanelViewController$$ExternalSyntheticLambda27 = new NotificationPanelViewController$$ExternalSyntheticLambda27(8);
            notificationPanelViewController$$ExternalSyntheticLambda27.f$0 = notificationPanelViewController;
            VarHandle.storeStoreFence();
            DejankUtils.postAfterTraversal(notificationPanelViewController$$ExternalSyntheticLambda27);
            notificationPanelViewController.mExpandLatencyTracking = false;
        }
        float maxPanelTransitionDistance = notificationPanelViewController.getMaxPanelTransitionDistance();
        float fMin = Math.min(f, maxPanelTransitionDistance);
        notificationPanelViewController.mExpandedHeight = fMin;
        float fCalculatePanelHeightExpanded = 1.0f;
        if (fMin < 1.0f && fMin != 0.0f && notificationPanelViewController.isClosing()) {
            notificationPanelViewController.mExpandedHeight = 0.0f;
            ValueAnimator valueAnimator = notificationPanelViewController.mHeightAnimator;
            if (valueAnimator != null) {
                valueAnimator.end();
            }
        }
        float fMin2 = Math.min(1.0f, maxPanelTransitionDistance == 0.0f ? 0.0f : notificationPanelViewController.mExpandedHeight / maxPanelTransitionDistance);
        notificationPanelViewController.mExpandedFraction = fMin2;
        if (fMin2 > 0.0f && notificationPanelViewController.mExpectingSynthesizedDown) {
            notificationPanelViewController.mExpectingSynthesizedDown = false;
        }
        ClockEventController$$ExternalSyntheticOutline0.m(fMin2, ((ShadeRepositoryImpl) notificationPanelViewController.mShadeRepository)._legacyShadeExpansion, (Object) null);
        float f2 = notificationPanelViewController.mExpandedHeight;
        float f3 = notificationPanelViewController.mExpandedFraction;
        quickSettingsControllerImpl.mShadeExpandedHeight = f2;
        quickSettingsControllerImpl.mShadeExpandedFraction = f3;
        quickSettingsControllerImpl.mMediaHierarchyManager.shadeExpandedFraction = f3;
        notificationPanelViewController.mExpansionDragDownAmountPx = f;
        notificationPanelViewController.mAmbientState.mExpansionFraction = f3;
        if (f2 <= 0.0f) {
            notificationPanelViewController.mShadeLog.logExpansionChanged("onHeightUpdated: fully collapsed.", f3, notificationPanelViewController.isExpanded(), notificationPanelViewController.isTracking(), notificationPanelViewController.mExpansionDragDownAmountPx);
        } else if (notificationPanelViewController.isFullyExpanded()) {
            notificationPanelViewController.mShadeLog.logExpansionChanged("onHeightUpdated: fully expanded.", notificationPanelViewController.mExpandedFraction, notificationPanelViewController.isExpanded(), notificationPanelViewController.isTracking(), notificationPanelViewController.mExpansionDragDownAmountPx);
        }
        if (!quickSettingsControllerImpl.getExpanded() || quickSettingsControllerImpl.isExpandImmediate() || (notificationPanelViewController.mIsExpandingOrCollapsing && quickSettingsControllerImpl.mExpandedWhenExpandingStarted)) {
            if (notificationPanelViewController.mStackScrollerMeasuringPass > 2) {
                notificationPanelViewController.debugLog("Unstable notification panel height. Aborting.", new Object[0]);
            } else {
                notificationPanelViewController.positionClockAndNotifications(false);
            }
        }
        boolean z = quickSettingsControllerImpl.isExpandImmediate() || (quickSettingsControllerImpl.getExpanded() && !quickSettingsControllerImpl.isTracking() && quickSettingsControllerImpl.mExpansionAnimator == null && !quickSettingsControllerImpl.mExpansionFromOverscroll);
        boolean z2 = (notificationPanelViewController.mSplitShadeEnabled && ((Boolean) ((HeadsUpManagerImpl) notificationPanelViewController.mHeadsUpManager).mTrackingHeadsUp.getValue()).booleanValue() && f2 <= ((float) notificationPanelViewController.mHeadsUpStartHeight)) ? false : true;
        if (z && z2) {
            if (!notificationPanelViewController.mSplitShadeEnabled) {
                if (notificationPanelViewController.isKeyguardShowing$1()) {
                    fCalculatePanelHeightExpanded = f2 / notificationPanelViewController.getMaxPanelHeight();
                } else {
                    NotificationStackScrollLayout notificationStackScrollLayout = notificationPanelViewController.mNotificationStackScrollLayoutController.mView;
                    float layoutMinHeightInternal = notificationStackScrollLayout.getLayoutMinHeightInternal() + notificationStackScrollLayout.mIntrinsicPadding;
                    fCalculatePanelHeightExpanded = (f2 - layoutMinHeightInternal) / (quickSettingsControllerImpl.calculatePanelHeightExpanded(notificationPanelViewController.mClockPositionResult.stackScrollerPadding) - layoutMinHeightInternal);
                }
            }
            quickSettingsControllerImpl.setExpansionHeight((fCalculatePanelHeightExpanded * (quickSettingsControllerImpl.mMaxExpansionHeight - r13)) + quickSettingsControllerImpl.mMinExpansionHeight);
        }
        notificationPanelViewController.updateExpandedHeight(f2);
        if (notificationPanelViewController.mBarState == 1) {
            notificationPanelViewController.mKeyguardStatusBarViewController.updateViewState();
        }
        quickSettingsControllerImpl.updateExpansion();
        notificationPanelViewController.updatePanelExpanded();
        notificationPanelViewController.updateGestureExclusionRect();
        notificationPanelViewController.updateExpansionAndVisibility();
    }
}
