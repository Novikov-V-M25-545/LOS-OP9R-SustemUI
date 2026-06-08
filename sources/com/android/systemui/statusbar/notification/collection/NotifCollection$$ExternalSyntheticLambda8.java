package com.android.systemui.statusbar.notification.collection;

import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotifCollection$$ExternalSyntheticLambda8 implements Predicate {
    public final /* synthetic */ int $r8$classId;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        NotificationEntry notificationEntry = (NotificationEntry) obj;
        switch (this.$r8$classId) {
            case 0:
                return !notificationEntry.mSbn.getNotification().isGroupSummary();
            default:
                return notificationEntry.mSbn.getNotification().isGroupSummary();
        }
    }
}
