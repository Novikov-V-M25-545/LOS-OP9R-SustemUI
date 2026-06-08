package com.android.systemui.statusbar.notification.stack.ui.viewbinder;

import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HideNotificationsBinder$bindHideState$1 implements Runnable {
    public /* synthetic */ NotificationStackScrollLayoutController $this_bindHideState;

    @Override // java.lang.Runnable
    public final void run() {
        this.$this_bindHideState.updateNotificationsContainerVisibility(true, true);
    }
}
