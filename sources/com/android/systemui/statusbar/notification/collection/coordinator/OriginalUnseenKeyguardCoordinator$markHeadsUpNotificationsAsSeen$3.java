package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class OriginalUnseenKeyguardCoordinator$markHeadsUpNotificationsAsSeen$3 implements Consumer {
    public /* synthetic */ OriginalUnseenKeyguardCoordinator this$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.this$0.unseenNotifications.remove((NotificationEntry) obj);
    }
}
