package com.android.systemui.statusbar.notification.collection.provider;

import com.android.internal.statusbar.NotificationVisibility;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.CommonNotifCollection;
import com.android.systemui.statusbar.notification.collection.render.NotificationVisibilityProvider;
import com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor;
import com.android.systemui.statusbar.notification.stack.shared.NotificationLocationHelperKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationVisibilityProviderImpl implements NotificationVisibilityProvider {
    public final ActiveNotificationsInteractor activeNotificationsInteractor;
    public final CommonNotifCollection notifCollection;

    public NotificationVisibilityProviderImpl(ActiveNotificationsInteractor activeNotificationsInteractor, CommonNotifCollection commonNotifCollection) {
        this.activeNotificationsInteractor = activeNotificationsInteractor;
        this.notifCollection = commonNotifCollection;
    }

    public final NotificationVisibility obtain(String str) {
        NotificationEntry entry = ((NotifPipeline) this.notifCollection).mNotifCollection.getEntry(str);
        return entry != null ? obtain(entry) : NotificationVisibility.obtain(str, -1, this.activeNotificationsInteractor.getAllNotificationsCountValue(), false);
    }

    public final NotificationVisibility obtain(NotificationEntry notificationEntry) {
        return NotificationVisibility.obtain(notificationEntry.key, notificationEntry.mRanking.getRank(), this.activeNotificationsInteractor.getAllNotificationsCountValue(), notificationEntry.row != null, NotificationLocationHelperKt.getNotificationLocation(notificationEntry));
    }
}
