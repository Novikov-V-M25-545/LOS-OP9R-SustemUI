package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.phone.HeadsUpAppearanceController;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationStackScrollLayoutController$NotificationListContainerImpl$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ NotificationStackScrollLayoutController.NotificationListContainerImpl f$0;
    public /* synthetic */ ExpandableNotificationRow f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        NotificationStackScrollLayoutController.NotificationListContainerImpl notificationListContainerImpl = this.f$0;
        ExpandableNotificationRow expandableNotificationRow = this.f$1;
        NotificationStackScrollLayoutController notificationStackScrollLayoutController = notificationListContainerImpl.this$0;
        notificationStackScrollLayoutController.mHeadsUpAppearanceController.getClass();
        HeadsUpAppearanceController.updateHeader(expandableNotificationRow);
        notificationStackScrollLayoutController.mHeadsUpAppearanceController.updateHeadsUpAndPulsingRoundness(expandableNotificationRow);
        if (((Boolean) obj).booleanValue()) {
            return;
        }
        expandableNotificationRow.mEntryAdapter.onEntryAnimatingAwayEnded();
    }
}
