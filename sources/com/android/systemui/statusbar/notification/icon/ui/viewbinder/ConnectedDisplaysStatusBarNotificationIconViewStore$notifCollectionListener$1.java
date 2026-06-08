package com.android.systemui.statusbar.notification.icon.ui.viewbinder;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ConnectedDisplaysStatusBarNotificationIconViewStore$notifCollectionListener$1 implements NotifCollectionListener {
    public /* synthetic */ ConnectedDisplaysStatusBarNotificationIconViewStore this$0;

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onEntryRemoved(NotificationEntry notificationEntry, int i) {
        this.this$0.cachedIcons.remove(notificationEntry.key);
    }
}
