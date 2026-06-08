package com.android.systemui.statusbar.phone;

import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StatusBarNotificationPresenter$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StatusBarNotificationPresenter f$0;

    public /* synthetic */ StatusBarNotificationPresenter$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        StatusBarNotificationPresenter statusBarNotificationPresenter = this.f$0;
        switch (i) {
            case 0:
                if (!statusBarNotificationPresenter.mPanelExpansionInteractor.isTracking() && !statusBarNotificationPresenter.mQsController.getExpanded()) {
                    int i2 = 2;
                    if (statusBarNotificationPresenter.mStatusBarStateController.mState == 2 && !statusBarNotificationPresenter.isCollapsing()) {
                        NotificationStackScrollLayoutController notificationStackScrollLayoutController = statusBarNotificationPresenter.mNsslController;
                        StatusBarNotificationPresenter$$ExternalSyntheticLambda1 statusBarNotificationPresenter$$ExternalSyntheticLambda1 = new StatusBarNotificationPresenter$$ExternalSyntheticLambda1(i2);
                        statusBarNotificationPresenter$$ExternalSyntheticLambda1.f$0 = statusBarNotificationPresenter;
                        VarHandle.storeStoreFence();
                        notificationStackScrollLayoutController.mView.mAnimationFinishedRunnables.add(statusBarNotificationPresenter$$ExternalSyntheticLambda1);
                        break;
                    }
                }
                break;
            case 1:
                if (statusBarNotificationPresenter.mNsslController.mNotificationListContainer.this$0.mView.mPulsing && !((HeadsUpManagerImpl) statusBarNotificationPresenter.mHeadsUpManager).hasNotifications()) {
                    statusBarNotificationPresenter.mDozeScrimController.mPulseOut.run();
                    break;
                }
                break;
            default:
                statusBarNotificationPresenter.mStatusBarStateController.setState(1, false);
                break;
        }
    }
}
