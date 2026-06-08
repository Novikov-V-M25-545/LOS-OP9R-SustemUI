package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LockScreenMinimalismCoordinator$collectionListener$1 implements NotifCollectionListener {
    public /* synthetic */ LockScreenMinimalismCoordinator this$0;

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onEntryAdded(NotificationEntry notificationEntry) {
        LockScreenMinimalismCoordinator lockScreenMinimalismCoordinator = this.this$0;
        if (!lockScreenMinimalismCoordinator.minimalismEnabled || lockScreenMinimalismCoordinator.isShadeVisible) {
            return;
        }
        LockScreenMinimalismCoordinatorLogger lockScreenMinimalismCoordinatorLogger = lockScreenMinimalismCoordinator.logger;
        String str = notificationEntry.key;
        LogBuffer logBuffer = lockScreenMinimalismCoordinatorLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("LockScreenMinimalismCoordinator", LogLevel.DEBUG, new LockScreenMinimalismCoordinatorLogger$$ExternalSyntheticLambda0(0), null);
        ((LogMessageImpl) logMessageObtain).str1 = str;
        logBuffer.commit(logMessageObtain);
        lockScreenMinimalismCoordinator.unseenNotifications.add(notificationEntry);
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onEntryRemoved(NotificationEntry notificationEntry, int i) {
        LockScreenMinimalismCoordinator lockScreenMinimalismCoordinator = this.this$0;
        if (lockScreenMinimalismCoordinator.minimalismEnabled && lockScreenMinimalismCoordinator.unseenNotifications.remove(notificationEntry)) {
            LockScreenMinimalismCoordinatorLogger lockScreenMinimalismCoordinatorLogger = lockScreenMinimalismCoordinator.logger;
            String str = notificationEntry.key;
            LogBuffer logBuffer = lockScreenMinimalismCoordinatorLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("LockScreenMinimalismCoordinator", LogLevel.DEBUG, new LockScreenMinimalismCoordinatorLogger$$ExternalSyntheticLambda0(1), null);
            ((LogMessageImpl) logMessageObtain).str1 = str;
            logBuffer.commit(logMessageObtain);
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onEntryUpdated(NotificationEntry notificationEntry) {
        LockScreenMinimalismCoordinator lockScreenMinimalismCoordinator = this.this$0;
        if (!lockScreenMinimalismCoordinator.minimalismEnabled || lockScreenMinimalismCoordinator.isShadeVisible) {
            return;
        }
        LockScreenMinimalismCoordinatorLogger lockScreenMinimalismCoordinatorLogger = lockScreenMinimalismCoordinator.logger;
        String str = notificationEntry.key;
        LogBuffer logBuffer = lockScreenMinimalismCoordinatorLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("LockScreenMinimalismCoordinator", LogLevel.DEBUG, new LockScreenMinimalismCoordinatorLogger$$ExternalSyntheticLambda0(2), null);
        ((LogMessageImpl) logMessageObtain).str1 = str;
        logBuffer.commit(logMessageObtain);
        lockScreenMinimalismCoordinator.unseenNotifications.add(notificationEntry);
    }
}
