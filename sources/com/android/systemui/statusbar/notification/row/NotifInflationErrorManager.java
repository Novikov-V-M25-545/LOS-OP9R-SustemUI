package com.android.systemui.statusbar.notification.row;

import android.os.RemoteException;
import android.service.notification.StatusBarNotification;
import androidx.collection.ArraySet;
import com.android.systemui.statusbar.notification.CustomViewMemorySizeExceededException;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.coordinator.PreparationCoordinator;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotifInflationErrorManager {
    public final ArraySet mErroredNotifs = new ArraySet(0);
    public final List mListeners = new ArrayList();

    public final void clearInflationError(NotificationEntry notificationEntry) {
        String str = notificationEntry.key;
        ArraySet arraySet = this.mErroredNotifs;
        if (arraySet.contains(str)) {
            arraySet.remove(notificationEntry.key);
            for (int i = 0; i < ((ArrayList) this.mListeners).size(); i++) {
                ((PreparationCoordinator.AnonymousClass4) ((ArrayList) this.mListeners).get(i)).this$0.mNotifInflationErrorFilter.invalidateList("onNotifInflationErrorCleared for " + NotificationUtils.logKey(notificationEntry));
            }
        }
    }

    public final void setInflationError(NotificationEntry notificationEntry, Exception exc) {
        this.mErroredNotifs.add(notificationEntry.key);
        for (int i = 0; i < ((ArrayList) this.mListeners).size(); i++) {
            PreparationCoordinator preparationCoordinator = ((PreparationCoordinator.AnonymousClass4) ((ArrayList) this.mListeners).get(i)).this$0;
            PreparationCoordinator.AnonymousClass2 anonymousClass2 = preparationCoordinator.mNotifInflationErrorFilter;
            if ((exc instanceof CustomViewMemorySizeExceededException) && notificationEntry.mSbn.getNotification().containsCustomViews()) {
                notificationEntry.mSbn.getNotification().lightenPayload();
                preparationCoordinator.mNotifErrorManager.clearInflationError(notificationEntry);
                preparationCoordinator.mNotifCollectionListener.onEntryUpdated(notificationEntry);
                anonymousClass2.invalidateList("reinflate for MemorySizeExceeded for " + NotificationUtils.logKey(notificationEntry));
            } else {
                preparationCoordinator.mViewBarn.rowMap.remove(notificationEntry.key);
                preparationCoordinator.mInflationStates.put(notificationEntry, -1);
                try {
                    StatusBarNotification statusBarNotification = notificationEntry.mSbn;
                    preparationCoordinator.mStatusBarService.onNotificationError(statusBarNotification.getPackageName(), statusBarNotification.getTag(), statusBarNotification.getId(), statusBarNotification.getUid(), statusBarNotification.getInitialPid(), exc.getMessage(), statusBarNotification.getUser().getIdentifier());
                } catch (RemoteException unused) {
                }
                anonymousClass2.invalidateList("onNotifInflationError for " + NotificationUtils.logKey(notificationEntry));
            }
        }
    }
}
