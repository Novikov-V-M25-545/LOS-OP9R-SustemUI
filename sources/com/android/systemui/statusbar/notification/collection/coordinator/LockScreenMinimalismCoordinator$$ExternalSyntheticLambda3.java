package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.domain.interactor.SeenNotificationsInteractor;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class LockScreenMinimalismCoordinator$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LockScreenMinimalismCoordinator f$0;

    public /* synthetic */ LockScreenMinimalismCoordinator$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        LockScreenMinimalismCoordinator lockScreenMinimalismCoordinator = this.f$0;
        NotificationEntry notificationEntry = (NotificationEntry) obj;
        switch (i) {
            case 0:
                return Boolean.valueOf(!ColorizedFgsCoordinator.isRichOngoing(notificationEntry) && lockScreenMinimalismCoordinator.unseenNotifications.contains(notificationEntry));
            case 1:
                return Boolean.valueOf(lockScreenMinimalismCoordinator.seenNotificationsInteractor.isTopOngoingNotification(notificationEntry));
            default:
                SeenNotificationsInteractor seenNotificationsInteractor = lockScreenMinimalismCoordinator.seenNotificationsInteractor;
                if (notificationEntry != null) {
                    boolean z = Intrinsics.areEqual(seenNotificationsInteractor.notificationListRepository.topUnseenNotificationKey.getValue(), notificationEntry.key);
                    return Boolean.valueOf(z);
                }
                seenNotificationsInteractor.getClass();
                return Boolean.valueOf(z);
        }
    }
}
