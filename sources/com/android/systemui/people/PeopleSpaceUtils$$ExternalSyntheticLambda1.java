package com.android.systemui.people;

import android.app.Notification;
import android.content.pm.PackageManager;
import android.service.notification.StatusBarNotification;
import com.android.systemui.people.NotificationHelper;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import java.util.Objects;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PeopleSpaceUtils$$ExternalSyntheticLambda1 implements Predicate {
    public /* synthetic */ PackageManager f$0;
    public /* synthetic */ String f$1;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        PackageManager packageManager = this.f$0;
        String str = this.f$1;
        NotificationEntry notificationEntry = (NotificationEntry) obj;
        StatusBarNotification statusBarNotification = notificationEntry.mSbn;
        NotificationHelper.AnonymousClass1 anonymousClass1 = NotificationHelper.notificationEntryComparator;
        if (packageManager.checkPermission("android.permission.READ_CONTACTS", statusBarNotification.getPackageName()) == 0) {
            Notification notification = notificationEntry.mSbn.getNotification();
            if ((notification == null ? false : NotificationHelper.isMissedCall(notification)) && Objects.equals(str, NotificationHelper.getContactUri(notificationEntry.mSbn))) {
                return true;
            }
        }
        return false;
    }
}
