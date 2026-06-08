package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShadeEventCoordinator$mNotifCollectionListener$1 implements NotifCollectionListener {
    public /* synthetic */ ShadeEventCoordinator this$0;

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onEntryRemoved(NotificationEntry notificationEntry, int i) {
        ShadeEventCoordinator shadeEventCoordinator = this.this$0;
        boolean z = true;
        shadeEventCoordinator.mEntryRemoved = true;
        if (i != 1 && i != 3 && i != 2) {
            z = false;
        }
        shadeEventCoordinator.mEntryRemovedByUser = z;
    }
}
