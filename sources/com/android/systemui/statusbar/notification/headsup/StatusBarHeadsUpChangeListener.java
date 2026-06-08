package com.android.systemui.statusbar.notification.headsup;

import com.android.systemui.CoreStartable;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.shade.NotificationShadeWindowState;
import com.android.systemui.shade.ShadeViewController;
import com.android.systemui.shade.domain.interactor.PanelExpansionInteractor;
import com.android.systemui.statusbar.NotificationRemoteInputManager;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.phone.KeyguardBypassController;
import com.android.systemui.statusbar.window.StatusBarWindowController;
import com.android.systemui.statusbar.window.StatusBarWindowControllerImpl;
import com.android.systemui.statusbar.window.StatusBarWindowControllerStore;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarHeadsUpChangeListener implements OnHeadsUpChangedListener, CoreStartable {
    public HeadsUpManager mHeadsUpManager;
    public KeyguardBypassController mKeyguardBypassController;
    public NotificationRemoteInputManager mNotificationRemoteInputManager;
    public NotificationShadeWindowController mNotificationShadeWindowController;
    public NotificationStackScrollLayoutController mNsslController;
    public PanelExpansionInteractor mPanelExpansionInteractor;
    public ShadeViewController mShadeViewController;
    public StatusBarStateController mStatusBarStateController;
    public StatusBarWindowControllerStore mStatusBarWindowControllerStore;

    @Override // com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener
    public final void onHeadsUpPinnedModeChanged(boolean z) {
        StatusBarWindowControllerStore statusBarWindowControllerStore = this.mStatusBarWindowControllerStore;
        NotificationShadeWindowController notificationShadeWindowController = this.mNotificationShadeWindowController;
        PanelExpansionInteractor panelExpansionInteractor = this.mPanelExpansionInteractor;
        if (z) {
            NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl = (NotificationShadeWindowControllerImpl) notificationShadeWindowController;
            NotificationShadeWindowState notificationShadeWindowState = notificationShadeWindowControllerImpl.mCurrentState;
            notificationShadeWindowState.headsUpNotificationShowing = true;
            notificationShadeWindowControllerImpl.apply(notificationShadeWindowState);
            ((StatusBarWindowControllerImpl) ((StatusBarWindowController) statusBarWindowControllerStore.getDefaultDisplay())).setForceStatusBarVisible("HeadsUpChangeListener#onHeadsUpPinnedModeChanged", true);
            if (panelExpansionInteractor.isFullyCollapsed()) {
                this.mShadeViewController.updateTouchableRegion();
                return;
            }
            return;
        }
        boolean z2 = this.mKeyguardBypassController.getBypassEnabled() && this.mStatusBarStateController.getState() == 1;
        if (panelExpansionInteractor.isFullyCollapsed() && !panelExpansionInteractor.isTracking() && !z2) {
            ((HeadsUpManagerImpl) this.mHeadsUpManager).setHeadsUpAnimatingAway(true);
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.mNsslController;
            StatusBarHeadsUpChangeListener$$ExternalSyntheticLambda0 statusBarHeadsUpChangeListener$$ExternalSyntheticLambda0 = new StatusBarHeadsUpChangeListener$$ExternalSyntheticLambda0();
            statusBarHeadsUpChangeListener$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            notificationStackScrollLayoutController.mView.mAnimationFinishedRunnables.add(statusBarHeadsUpChangeListener$$ExternalSyntheticLambda0);
            return;
        }
        NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl2 = (NotificationShadeWindowControllerImpl) notificationShadeWindowController;
        NotificationShadeWindowState notificationShadeWindowState2 = notificationShadeWindowControllerImpl2.mCurrentState;
        notificationShadeWindowState2.headsUpNotificationShowing = false;
        notificationShadeWindowControllerImpl2.apply(notificationShadeWindowState2);
        if (z2) {
            ((StatusBarWindowControllerImpl) ((StatusBarWindowController) statusBarWindowControllerStore.getDefaultDisplay())).setForceStatusBarVisible("HeadsUpChangeListener#onHeadsUpPinnedModeChanged", false);
        }
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        ((HeadsUpManagerImpl) this.mHeadsUpManager).addListener(this);
    }
}
