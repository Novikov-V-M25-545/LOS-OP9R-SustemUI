package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class OriginalUnseenKeyguardCoordinator$markHeadsUpNotificationsAsSeen$2 implements Predicate {
    public static final OriginalUnseenKeyguardCoordinator$markHeadsUpNotificationsAsSeen$2 INSTANCE = new OriginalUnseenKeyguardCoordinator$markHeadsUpNotificationsAsSeen$2();

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return ((NotificationEntry) obj).isRowPinned();
    }
}
