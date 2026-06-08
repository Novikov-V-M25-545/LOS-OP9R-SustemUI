package com.android.systemui.statusbar.notification.headsup;

import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.shade.NotificationShadeWindowState;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StatusBarHeadsUpChangeListener$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ StatusBarHeadsUpChangeListener f$0;

    @Override // java.lang.Runnable
    public final void run() {
        StatusBarHeadsUpChangeListener statusBarHeadsUpChangeListener = this.f$0;
        HeadsUpManager headsUpManager = statusBarHeadsUpChangeListener.mHeadsUpManager;
        if (!((HeadsUpManagerImpl) headsUpManager).mHasPinnedNotification) {
            NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl = (NotificationShadeWindowControllerImpl) statusBarHeadsUpChangeListener.mNotificationShadeWindowController;
            NotificationShadeWindowState notificationShadeWindowState = notificationShadeWindowControllerImpl.mCurrentState;
            notificationShadeWindowState.headsUpNotificationShowing = false;
            notificationShadeWindowControllerImpl.apply(notificationShadeWindowState);
            ((HeadsUpManagerImpl) headsUpManager).setHeadsUpAnimatingAway(false);
        }
        statusBarHeadsUpChangeListener.mNotificationRemoteInputManager.onPanelCollapsed();
    }
}
