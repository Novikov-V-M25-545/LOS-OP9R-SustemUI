package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.NotifCollection$$ExternalSyntheticLambda12;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifLifetimeExtender;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class GutsCoordinator$mLifetimeExtender$1 implements NotifLifetimeExtender {
    public /* synthetic */ GutsCoordinator this$0;

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifLifetimeExtender
    public final void cancelLifetimeExtension$1(NotificationEntry notificationEntry) {
        this.this$0.notifsExtendingLifetime.remove(notificationEntry.key);
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifLifetimeExtender
    public final String getName() {
        return "GutsCoordinator";
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifLifetimeExtender
    public final boolean maybeExtendLifetime(NotificationEntry notificationEntry, int i) {
        GutsCoordinator gutsCoordinator = this.this$0;
        boolean zContains = gutsCoordinator.notifsWithOpenGuts.contains(notificationEntry.key);
        if (zContains) {
            gutsCoordinator.notifsExtendingLifetime.add(notificationEntry.key);
        }
        return zContains;
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifLifetimeExtender
    public final void setCallback(NotifCollection$$ExternalSyntheticLambda12 notifCollection$$ExternalSyntheticLambda12) {
        this.this$0.onEndLifetimeExtensionCallback = notifCollection$$ExternalSyntheticLambda12;
    }
}
