package com.android.systemui.statusbar.notification.row;

import android.net.Uri;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRowController;
import com.android.systemui.statusbar.notification.row.NotificationSettingsController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationSettingsController$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationSettingsController.Listener f$0;
    public /* synthetic */ Uri f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ String f$3;

    public /* synthetic */ NotificationSettingsController$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((ExpandableNotificationRowController.AnonymousClass1) this.f$0).onSettingChanged(this.f$1, this.f$2, this.f$3);
                break;
            default:
                ((ExpandableNotificationRowController.AnonymousClass1) this.f$0).onSettingChanged(this.f$1, this.f$2, this.f$3);
                break;
        }
    }
}
