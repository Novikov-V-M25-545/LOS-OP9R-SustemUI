package com.android.systemui.statusbar.phone;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;
import com.android.systemui.wmshell.BubblesManager;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StatusBarNotificationActivityStarter$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StatusBarNotificationActivityStarter f$0;
    public /* synthetic */ NotificationEntry f$1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                StatusBarNotificationActivityStarter statusBarNotificationActivityStarter = this.f$0;
                NotificationEntry notificationEntry = this.f$1;
                Optional optional = statusBarNotificationActivityStarter.mBubblesManagerOptional;
                StatusBarNotificationActivityStarter$$ExternalSyntheticLambda4 statusBarNotificationActivityStarter$$ExternalSyntheticLambda4 = new StatusBarNotificationActivityStarter$$ExternalSyntheticLambda4();
                statusBarNotificationActivityStarter$$ExternalSyntheticLambda4.f$0 = notificationEntry;
                VarHandle.storeStoreFence();
                optional.ifPresent(statusBarNotificationActivityStarter$$ExternalSyntheticLambda4);
                ((HeadsUpManagerImpl) statusBarNotificationActivityStarter.mHeadsUpManager).removeNotification(notificationEntry.key, "onNotificationBubbleIconClicked", true);
                break;
            default:
                StatusBarNotificationActivityStarter statusBarNotificationActivityStarter2 = this.f$0;
                ((BubblesManager) statusBarNotificationActivityStarter2.mBubblesManagerOptional.get()).expandStackAndSelectBubble(this.f$1);
                statusBarNotificationActivityStarter2.mShadeController.collapseShade();
                break;
        }
    }
}
