package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener;
import com.android.systemui.util.concurrency.ExecutorImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SmartspaceDedupingCoordinator$collectionListener$1 implements NotifCollectionListener {
    public /* synthetic */ SmartspaceDedupingCoordinator this$0;

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onEntryAdded(NotificationEntry notificationEntry) {
        SmartspaceDedupingCoordinator smartspaceDedupingCoordinator = this.this$0;
        TrackedSmartspaceTarget trackedSmartspaceTarget = (TrackedSmartspaceTarget) smartspaceDedupingCoordinator.trackedSmartspaceTargets.get(notificationEntry.key);
        if (trackedSmartspaceTarget != null) {
            smartspaceDedupingCoordinator.updateFilterStatus(trackedSmartspaceTarget);
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onEntryRemoved(NotificationEntry notificationEntry, int i) {
        TrackedSmartspaceTarget trackedSmartspaceTarget = (TrackedSmartspaceTarget) this.this$0.trackedSmartspaceTargets.get(notificationEntry.key);
        if (trackedSmartspaceTarget != null) {
            ExecutorImpl.ExecutionToken executionToken = trackedSmartspaceTarget.cancelTimeoutRunnable;
            if (executionToken != null) {
                executionToken.run();
            }
            trackedSmartspaceTarget.cancelTimeoutRunnable = null;
            trackedSmartspaceTarget.alertExceptionExpires = 0L;
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onEntryUpdated(NotificationEntry notificationEntry) {
        SmartspaceDedupingCoordinator smartspaceDedupingCoordinator = this.this$0;
        TrackedSmartspaceTarget trackedSmartspaceTarget = (TrackedSmartspaceTarget) smartspaceDedupingCoordinator.trackedSmartspaceTargets.get(notificationEntry.key);
        if (trackedSmartspaceTarget != null) {
            smartspaceDedupingCoordinator.updateFilterStatus(trackedSmartspaceTarget);
        }
    }
}
