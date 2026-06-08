package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.tuner.TunerService;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationStackScrollLayoutController$$ExternalSyntheticLambda10 implements TunerService.Tunable {
    public /* synthetic */ NotificationStackScrollLayoutController f$0;

    @Override // com.android.systemui.tuner.TunerService.Tunable
    public final void onTuningChanged(String str, String str2) {
        NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.f$0;
        notificationStackScrollLayoutController.getClass();
        str.hashCode();
        if (str.equals("high_priority")) {
            notificationStackScrollLayoutController.mView.mHighPriorityBeforeSpeedBump = "1".equals(str2);
        }
    }
}
