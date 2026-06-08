package com.android.systemui.statusbar.notification.collection.render;

import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRowController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShadeViewManager$viewRenderer$1 {
    public /* synthetic */ ShadeViewManager this$0;

    public final ExpandableNotificationRowController getGroupController(GroupEntry groupEntry) {
        NotifViewBarn notifViewBarn = this.this$0.viewBarn;
        NotificationEntry notificationEntry = groupEntry.mSummary;
        if (notificationEntry == null) {
            throw new IllegalStateException(("No Summary: " + groupEntry).toString());
        }
        String str = notificationEntry.key;
        ExpandableNotificationRowController expandableNotificationRowController = (ExpandableNotificationRowController) notifViewBarn.rowMap.get(str);
        if (expandableNotificationRowController != null) {
            return expandableNotificationRowController;
        }
        throw new IllegalStateException(("No view has been registered for entry: " + str).toString());
    }

    public final ExpandableNotificationRowController getRowController(NotificationEntry notificationEntry) {
        ExpandableNotificationRowController expandableNotificationRowController = (ExpandableNotificationRowController) this.this$0.viewBarn.rowMap.get(notificationEntry.key);
        if (expandableNotificationRowController != null) {
            return expandableNotificationRowController;
        }
        throw new IllegalStateException(("No view has been registered for entry: " + notificationEntry.key).toString());
    }
}
