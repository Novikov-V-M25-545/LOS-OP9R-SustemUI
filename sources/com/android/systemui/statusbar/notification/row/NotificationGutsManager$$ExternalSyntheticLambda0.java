package com.android.systemui.statusbar.notification.row;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.collection.EntryAdapter;
import com.android.systemui.statusbar.notification.collection.coordinator.GutsCoordinator;
import com.android.systemui.statusbar.notification.collection.coordinator.GutsCoordinator$mGutsListener$1;
import com.android.systemui.statusbar.notification.collection.coordinator.GutsCoordinatorLogger;
import com.android.systemui.statusbar.notification.collection.coordinator.GutsCoordinatorLogger$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.notification.row.NotificationGuts;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationGutsManager$$ExternalSyntheticLambda0 {
    public /* synthetic */ NotificationGutsManager f$0;
    public /* synthetic */ ExpandableNotificationRow f$1;

    public void onGutsClosed(NotificationGuts notificationGuts) {
        NotificationGutsManager notificationGutsManager = this.f$0;
        ExpandableNotificationRow expandableNotificationRow = this.f$1;
        expandableNotificationRow.updateContentAccessibilityImportanceForGuts(true);
        expandableNotificationRow.mIsSnoozed = false;
        NotificationGuts.GutsContent gutsContent = notificationGuts.mGutsContent;
        if (!(gutsContent != null ? gutsContent.willBeRemoved() : false) && !expandableNotificationRow.mRemoved) {
            ((NotificationStackScrollLayoutController.NotificationListContainerImpl) notificationGutsManager.mListContainer).onHeightChanged(expandableNotificationRow, true ^ notificationGutsManager.mPresenter.mPanelExpansionInteractor.isFullyCollapsed());
        }
        if (notificationGutsManager.mNotificationGutsExposed == notificationGuts) {
            notificationGutsManager.mNotificationGutsExposed = null;
        }
        GutsCoordinator$mGutsListener$1 gutsCoordinator$mGutsListener$1 = notificationGutsManager.mGutsListener;
        if (gutsCoordinator$mGutsListener$1 != null) {
            EntryAdapter entryAdapter = expandableNotificationRow.mEntryAdapter;
            GutsCoordinator gutsCoordinator = gutsCoordinator$mGutsListener$1.this$0;
            GutsCoordinatorLogger gutsCoordinatorLogger = gutsCoordinator.logger;
            String key = entryAdapter.getKey();
            LogBuffer logBuffer = gutsCoordinatorLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("GutsCoordinator", LogLevel.DEBUG, new GutsCoordinatorLogger$$ExternalSyntheticLambda0(1), null);
            ((LogMessageImpl) logMessageObtain).str1 = key;
            logBuffer.commit(logMessageObtain);
            gutsCoordinator.notifsWithOpenGuts.remove(entryAdapter.getKey());
            if (gutsCoordinator.notifsExtendingLifetime.remove(entryAdapter.getKey())) {
                entryAdapter.endLifetimeExtension(gutsCoordinator.onEndLifetimeExtensionCallback, gutsCoordinator.mLifetimeExtender);
            }
            expandableNotificationRow.updateBubbleButton();
        }
        expandableNotificationRow.mEntryAdapter.setInlineControlsShown(false);
    }
}
