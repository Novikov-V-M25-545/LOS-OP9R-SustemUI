package com.android.systemui.statusbar.notification.stack.ui.viewbinder;

import com.android.internal.view.OneShotPreDrawListener;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HideNotificationsBinder {
    public static final HideNotificationsBinder INSTANCE = null;

    public static final void access$bindHideState(NotificationStackScrollLayoutController notificationStackScrollLayoutController, boolean z) {
        if (z) {
            notificationStackScrollLayoutController.updateNotificationsContainerVisibility(false, false);
            notificationStackScrollLayoutController.mView.mSuppressChildrenMeasureAndLayout = true;
            return;
        }
        NotificationStackScrollLayout notificationStackScrollLayout = notificationStackScrollLayoutController.mView;
        notificationStackScrollLayout.mSuppressChildrenMeasureAndLayout = false;
        notificationStackScrollLayout.requestLayout();
        HideNotificationsBinder$bindHideState$1 hideNotificationsBinder$bindHideState$1 = new HideNotificationsBinder$bindHideState$1();
        hideNotificationsBinder$bindHideState$1.$this_bindHideState = notificationStackScrollLayoutController;
        VarHandle.storeStoreFence();
        OneShotPreDrawListener.add(notificationStackScrollLayoutController.mView, hideNotificationsBinder$bindHideState$1);
    }
}
