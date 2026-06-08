package com.android.systemui.statusbar.notification.collection.coordinator;

import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.util.ArraySet;
import android.util.Log;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.NotificationRemoteInputManager;
import com.android.systemui.statusbar.RemoteInputController;
import com.android.systemui.statusbar.RemoteInputNotificationRebuilder;
import com.android.systemui.statusbar.notification.collection.NotifCollection$$ExternalSyntheticLambda12;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener;
import com.android.systemui.statusbar.notification.collection.notifcollection.UpdateSource;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RemoteInputCoordinator$mCollectionListener$1 implements NotifCollectionListener {
    public /* synthetic */ RemoteInputCoordinator this$0;

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onEntryRemoved(NotificationEntry notificationEntry, int i) {
        NotificationRemoteInputManager notificationRemoteInputManager;
        RemoteInputController remoteInputController;
        RemoteInputCoordinator remoteInputCoordinator = this.this$0;
        if (((Boolean) RemoteInputCoordinatorKt.DEBUG$delegate.getValue()).booleanValue()) {
            BluetoothUtils$$ExternalSyntheticOutline0.m("mCollectionListener.onEntryRemoved(entry=", notificationEntry.key, ")", "RemoteInputCoordinator");
        }
        remoteInputCoordinator.mSmartReplyController.stopSending(notificationEntry);
        if ((i == 1 || i == 2) && (remoteInputController = (notificationRemoteInputManager = remoteInputCoordinator.mNotificationRemoteInputManager).mRemoteInputController) != null && remoteInputController.pruneWeakThenRemoveAndContains(notificationEntry, (NotificationEntry) null, (Object) null)) {
            notificationEntry.mRemoteEditImeVisible = false;
            notificationRemoteInputManager.mRemoteInputController.removeRemoteInput(notificationEntry, (Object) null, "RemoteInputManager#cleanUpRemoteInputForUserRemoval");
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onEntryUpdated(NotificationEntry notificationEntry, UpdateSource updateSource) {
        boolean zContains;
        RemoteInputCoordinator remoteInputCoordinator = this.this$0;
        if (((Boolean) RemoteInputCoordinatorKt.DEBUG$delegate.getValue()).booleanValue()) {
            Log.d("RemoteInputCoordinator", "mCollectionListener.onEntryUpdated(entry=" + notificationEntry.key + ", source=" + updateSource + ")");
        }
        if (updateSource != UpdateSource.SystemUi) {
            if ((notificationEntry.mSbn.getNotification().flags & 65536) <= 0) {
                notificationEntry.remoteInputs = null;
                return;
            }
            NotificationRemoteInputManager notificationRemoteInputManager = remoteInputCoordinator.mNotificationRemoteInputManager;
            if (NotificationRemoteInputManager.FORCE_REMOTE_INPUT_HISTORY) {
                zContains = ((ArraySet) notificationRemoteInputManager.mSmartReplyController.mSendingKeys).contains(notificationEntry.key);
            } else {
                notificationRemoteInputManager.getClass();
                zContains = false;
            }
            if (zContains) {
                StatusBarNotification statusBarNotificationRebuildWithRemoteInputInserted = remoteInputCoordinator.mRebuilder.rebuildWithRemoteInputInserted(notificationEntry, null, false, null, null);
                remoteInputCoordinator.mSmartReplyController.stopSending(notificationEntry);
                NotifCollection$$ExternalSyntheticLambda12 notifCollection$$ExternalSyntheticLambda12 = remoteInputCoordinator.mNotifUpdater;
                (notifCollection$$ExternalSyntheticLambda12 != null ? notifCollection$$ExternalSyntheticLambda12 : null).onInternalNotificationUpdate(statusBarNotificationRebuildWithRemoteInputInserted, "Extending lifetime of notification with smart reply");
                return;
            }
            RemoteInputNotificationRebuilder remoteInputNotificationRebuilder = remoteInputCoordinator.mRebuilder;
            remoteInputNotificationRebuilder.getClass();
            CharSequence charSequence = notificationEntry.remoteInputText;
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = notificationEntry.remoteInputTextWhenReset;
            }
            StatusBarNotification statusBarNotificationRebuildWithRemoteInputInserted2 = remoteInputNotificationRebuilder.rebuildWithRemoteInputInserted(notificationEntry, charSequence, false, notificationEntry.remoteInputMimeType, notificationEntry.remoteInputUri);
            notificationEntry.lastRemoteInputSent = -2000L;
            notificationEntry.remoteInputTextWhenReset = null;
            NotifCollection$$ExternalSyntheticLambda12 notifCollection$$ExternalSyntheticLambda122 = remoteInputCoordinator.mNotifUpdater;
            (notifCollection$$ExternalSyntheticLambda122 != null ? notifCollection$$ExternalSyntheticLambda122 : null).onInternalNotificationUpdate(statusBarNotificationRebuildWithRemoteInputInserted2, "Extending lifetime of notification with remote input");
        }
    }
}
