package com.android.systemui.media;

import com.android.systemui.media.NotificationMediaManager;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.DismissedByUserStats;
import com.android.systemui.statusbar.notification.collection.provider.NotificationVisibilityProviderImpl;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationMediaManager$3$$ExternalSyntheticLambda1 implements Consumer {
    public /* synthetic */ NotificationMediaManager.AnonymousClass3 f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        NotificationEntry notificationEntry = (NotificationEntry) obj;
        NotificationMediaManager notificationMediaManager = this.f$0.this$0;
        notificationMediaManager.mNotifCollection.dismissNotification(notificationEntry, new DismissedByUserStats(3, ((NotificationVisibilityProviderImpl) notificationMediaManager.mVisibilityProvider).obtain(notificationEntry)));
    }
}
