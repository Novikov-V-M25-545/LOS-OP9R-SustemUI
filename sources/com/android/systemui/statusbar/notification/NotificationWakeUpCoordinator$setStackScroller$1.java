package com.android.systemui.statusbar.notification;

import com.android.systemui.statusbar.notification.NotificationWakeUpCoordinator;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationWakeUpCoordinator$setStackScroller$1 implements Runnable {
    public /* synthetic */ NotificationWakeUpCoordinator this$0;

    @Override // java.lang.Runnable
    public final void run() {
        NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.this$0.stackScrollerController;
        if (notificationStackScrollLayoutController == null) {
            notificationStackScrollLayoutController = null;
        }
        boolean zIsPulseExpanding = notificationStackScrollLayoutController.mView.mAmbientState.isPulseExpanding();
        NotificationWakeUpCoordinator notificationWakeUpCoordinator = this.this$0;
        int i = 0;
        boolean z = zIsPulseExpanding != notificationWakeUpCoordinator.pulseExpanding;
        notificationWakeUpCoordinator.pulseExpanding = zIsPulseExpanding;
        if (z) {
            ArrayList arrayList = notificationWakeUpCoordinator.wakeUpListeners;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((NotificationWakeUpCoordinator.WakeUpListener) obj).getClass();
            }
            NotificationWakeUpCoordinator notificationWakeUpCoordinator2 = this.this$0;
            notificationWakeUpCoordinator2.pulseExpansionInteractor.repository.isPulseExpanding.setValue(Boolean.valueOf(notificationWakeUpCoordinator2.pulseExpanding));
        }
    }
}
