package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener;
import com.android.systemui.statusbar.notification.stack.ui.view.NotificationStatsLogger;
import com.android.systemui.statusbar.notification.stack.ui.view.NotificationStatsLoggerImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationStatsLoggerCoordinator$collectionListener$1 implements NotifCollectionListener {
    public /* synthetic */ NotificationStatsLoggerCoordinator this$0;

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onEntryRemoved(NotificationEntry notificationEntry, int i) {
        NotificationStatsLogger notificationStatsLogger = this.this$0.logger;
        String str = notificationEntry.key;
        NotificationStatsLoggerImpl notificationStatsLoggerImpl = (NotificationStatsLoggerImpl) notificationStatsLogger;
        notificationStatsLoggerImpl.expansionStates.remove(str);
        notificationStatsLoggerImpl.lastReportedExpansionValues.remove(str);
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onEntryUpdated(NotificationEntry notificationEntry) {
        NotificationStatsLogger notificationStatsLogger = this.this$0.logger;
        ((NotificationStatsLoggerImpl) notificationStatsLogger).lastReportedExpansionValues.remove(notificationEntry.key);
    }
}
