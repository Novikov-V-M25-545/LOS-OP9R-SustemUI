package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.statusbar.notification.init.NotificationsController;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationStackScrollLayoutController$$ExternalSyntheticLambda5 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ NotificationStackScrollLayoutController$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                NotificationStackScrollLayoutController notificationStackScrollLayoutController = (NotificationStackScrollLayoutController) obj;
                notificationStackScrollLayoutController.getClass();
                NotificationStackScrollLayoutController$$ExternalSyntheticLambda5 notificationStackScrollLayoutController$$ExternalSyntheticLambda5 = new NotificationStackScrollLayoutController$$ExternalSyntheticLambda5(1);
                notificationStackScrollLayoutController$$ExternalSyntheticLambda5.f$0 = notificationStackScrollLayoutController;
                VarHandle.storeStoreFence();
                notificationStackScrollLayoutController.mView.postDelayed(notificationStackScrollLayoutController$$ExternalSyntheticLambda5, 200L);
                break;
            case 1:
                ((NotificationStackScrollLayoutController) obj).mShadeController.animateCollapseShade(0);
                break;
            default:
                ((NotificationsController) obj).resetUserExpandedStates();
                break;
        }
    }
}
