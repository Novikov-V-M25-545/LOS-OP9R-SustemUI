package com.android.systemui.statusbar.notification.icon;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class IconManager$entryListener$1 implements NotifCollectionListener {
    public /* synthetic */ IconManager this$0;

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onEntryCleanUp(NotificationEntry notificationEntry) {
        notificationEntry.mOnSensitivityChangedListeners.remove(this.this$0.sensitivityListener);
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onEntryInit(NotificationEntry notificationEntry) {
        notificationEntry.mOnSensitivityChangedListeners.addIfAbsent(this.this$0.sensitivityListener);
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onRankingApplied() {
        this.this$0.recalculateForImportantConversationChange();
    }
}
