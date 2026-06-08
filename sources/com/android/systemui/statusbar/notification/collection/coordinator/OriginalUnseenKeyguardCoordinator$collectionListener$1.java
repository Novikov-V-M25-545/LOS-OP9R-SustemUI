package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener;
import com.android.systemui.statusbar.notification.collection.notifcollection.UpdateSource;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class OriginalUnseenKeyguardCoordinator$collectionListener$1 implements NotifCollectionListener {
    public /* synthetic */ OriginalUnseenKeyguardCoordinator this$0;

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onEntryAdded(NotificationEntry notificationEntry) {
        OriginalUnseenKeyguardCoordinator originalUnseenKeyguardCoordinator = this.this$0;
        if (originalUnseenKeyguardCoordinator.keyguardRepository.isKeyguardShowing() || !originalUnseenKeyguardCoordinator.statusBarStateController.isExpanded()) {
            KeyguardCoordinatorLogger keyguardCoordinatorLogger = originalUnseenKeyguardCoordinator.logger;
            String str = notificationEntry.key;
            long postTime = notificationEntry.mSbn.getPostTime();
            LogBuffer logBuffer = keyguardCoordinatorLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("KeyguardCoordinator", LogLevel.DEBUG, new KeyguardCoordinatorLogger$$ExternalSyntheticLambda0(11), null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.str1 = str;
            logMessageImpl.long1 = postTime;
            logBuffer.commit(logMessageObtain);
            originalUnseenKeyguardCoordinator.unseenNotifications.add(notificationEntry);
            originalUnseenKeyguardCoordinator.unseenEntryAdded.tryEmit(notificationEntry);
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onEntryRemoved(NotificationEntry notificationEntry, int i) {
        OriginalUnseenKeyguardCoordinator originalUnseenKeyguardCoordinator = this.this$0;
        if (originalUnseenKeyguardCoordinator.unseenNotifications.remove(notificationEntry)) {
            KeyguardCoordinatorLogger keyguardCoordinatorLogger = originalUnseenKeyguardCoordinator.logger;
            String str = notificationEntry.key;
            LogBuffer logBuffer = keyguardCoordinatorLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("KeyguardCoordinator", LogLevel.DEBUG, new KeyguardCoordinatorLogger$$ExternalSyntheticLambda0(3), null);
            ((LogMessageImpl) logMessageObtain).str1 = str;
            logBuffer.commit(logMessageObtain);
            originalUnseenKeyguardCoordinator.unseenEntryRemoved.tryEmit(notificationEntry);
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onEntryUpdated(NotificationEntry notificationEntry, UpdateSource updateSource) {
        OriginalUnseenKeyguardCoordinator originalUnseenKeyguardCoordinator = this.this$0;
        if (originalUnseenKeyguardCoordinator.keyguardRepository.isKeyguardShowing() || !originalUnseenKeyguardCoordinator.statusBarStateController.isExpanded()) {
            KeyguardCoordinatorLogger keyguardCoordinatorLogger = originalUnseenKeyguardCoordinator.logger;
            String str = notificationEntry.key;
            long postTime = notificationEntry.mSbn.getPostTime();
            LogBuffer logBuffer = keyguardCoordinatorLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("KeyguardCoordinator", LogLevel.DEBUG, new KeyguardCoordinatorLogger$$ExternalSyntheticLambda0(10), null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.str1 = str;
            logMessageImpl.str2 = updateSource.toString();
            logMessageImpl.long1 = postTime;
            logBuffer.commit(logMessageObtain);
            if (updateSource != UpdateSource.App) {
                return;
            }
            originalUnseenKeyguardCoordinator.unseenNotifications.add(notificationEntry);
            originalUnseenKeyguardCoordinator.unseenEntryAdded.tryEmit(notificationEntry);
        }
    }
}
