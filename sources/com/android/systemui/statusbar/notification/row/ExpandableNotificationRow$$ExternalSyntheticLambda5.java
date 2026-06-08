package com.android.systemui.statusbar.notification.row;

import android.view.View;
import com.android.systemui.statusbar.notification.row.NotificationMenuRow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ExpandableNotificationRow$$ExternalSyntheticLambda5 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ExpandableNotificationRow f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ ExpandableNotificationRow$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                ExpandableNotificationRow expandableNotificationRow = this.f$0;
                NotificationMenuRow.NotificationMenuItem notificationMenuItem = (NotificationMenuRow.NotificationMenuItem) this.f$1;
                expandableNotificationRow.mNotificationGutsManager.closeAndSaveGuts(true, false, false, false);
                expandableNotificationRow.mNotificationGutsManager.openGuts(expandableNotificationRow, 0, 0, notificationMenuItem);
                expandableNotificationRow.mIsSnoozed = true;
                break;
            default:
                ExpandableNotificationRow.$r8$lambda$hPa1Mzj_3yJAOE5v3bdoAE38btg(this.f$0, (ExpandableNotificationRowController$$ExternalSyntheticLambda0) this.f$1, view);
                break;
        }
    }
}
