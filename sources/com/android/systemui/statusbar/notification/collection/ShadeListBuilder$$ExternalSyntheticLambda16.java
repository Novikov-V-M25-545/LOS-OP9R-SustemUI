package com.android.systemui.statusbar.notification.collection;

import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifPromoter;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ShadeListBuilder$$ExternalSyntheticLambda16 implements Predicate {
    public /* synthetic */ ShadeListBuilder f$0;
    public /* synthetic */ List f$1;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        NotifPromoter notifPromoter;
        ShadeListBuilder shadeListBuilder = this.f$0;
        List list = this.f$1;
        NotificationEntry notificationEntry = (NotificationEntry) obj;
        int i = 0;
        while (true) {
            if (i >= ((ArrayList) shadeListBuilder.mNotifPromoters).size()) {
                notifPromoter = null;
                break;
            }
            notifPromoter = (NotifPromoter) ((ArrayList) shadeListBuilder.mNotifPromoters).get(i);
            if (notifPromoter.shouldPromoteToTopLevel(notificationEntry)) {
                break;
            }
            i++;
        }
        ListAttachState listAttachState = notificationEntry.attachState;
        listAttachState.promoter = notifPromoter;
        boolean z = notifPromoter != null;
        if (z) {
            listAttachState.parent = GroupEntry.ROOT_ENTRY;
            list.add(notificationEntry);
        }
        return z;
    }
}
