package com.android.systemui.statusbar.notification.stack;

import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationStackScrollLayout$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ NotificationStackScrollLayout$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                int i2 = NotificationStackScrollLayout.$r8$clinit;
                ((NotificationStackScrollLayout) obj).animateScroll();
                break;
            case 1:
                NotificationStackScrollLayout notificationStackScrollLayout = (NotificationStackScrollLayout) obj;
                notificationStackScrollLayout.mFlingAfterUpEvent = false;
                InteractionJankMonitor.getInstance().end(2);
                notificationStackScrollLayout.mFinishScrollingCallback = null;
                break;
            default:
                ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) obj;
                expandableNotificationRow.mGroupExpansionChanging = false;
                expandableNotificationRow.updateBackgroundForGroupState();
                break;
        }
    }
}
