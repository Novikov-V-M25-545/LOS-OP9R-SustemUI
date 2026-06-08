package com.android.systemui.wmshell;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.coordinator.BubbleCoordinator;
import com.android.systemui.statusbar.notification.collection.notifcollection.DismissedByUserStats;
import com.android.systemui.statusbar.notification.collection.provider.NotificationVisibilityProviderImpl;
import com.android.systemui.statusbar.notification.collection.render.NotificationVisibilityProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.IntConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubblesManager$$ExternalSyntheticLambda2 implements IntConsumer {
    public /* synthetic */ BubblesManager f$0;
    public /* synthetic */ List f$1;
    public /* synthetic */ NotificationEntry f$2;

    @Override // java.util.function.IntConsumer
    public final void accept(int i) {
        BubblesManager bubblesManager = this.f$0;
        NotificationVisibilityProvider notificationVisibilityProvider = bubblesManager.mVisibilityProvider;
        List list = this.f$1;
        NotificationEntry notificationEntry = this.f$2;
        if (i < 0) {
            Iterator it = bubblesManager.mCallbacks.iterator();
            while (it.hasNext()) {
                ((BubbleCoordinator.AnonymousClass3) it.next()).removeNotification(notificationEntry, new DismissedByUserStats(4, ((NotificationVisibilityProviderImpl) notificationVisibilityProvider).obtain(notificationEntry)));
            }
        } else {
            Iterator it2 = bubblesManager.mCallbacks.iterator();
            while (it2.hasNext()) {
                ArrayList arrayList = (ArrayList) list;
                ((BubbleCoordinator.AnonymousClass3) it2.next()).removeNotification((NotificationEntry) arrayList.get(i), new DismissedByUserStats(4, ((NotificationVisibilityProviderImpl) notificationVisibilityProvider).obtain((NotificationEntry) arrayList.get(i))));
            }
        }
    }
}
