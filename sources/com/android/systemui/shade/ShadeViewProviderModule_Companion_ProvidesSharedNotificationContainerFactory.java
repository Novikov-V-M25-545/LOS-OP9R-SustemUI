package com.android.systemui.shade;

import com.android.systemui.statusbar.notification.stack.ui.view.SharedNotificationContainer;
import com.android.wm.shell.R;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ShadeViewProviderModule_Companion_ProvidesSharedNotificationContainerFactory implements Provider {
    public static SharedNotificationContainer providesSharedNotificationContainer(NotificationShadeWindowView notificationShadeWindowView) {
        SharedNotificationContainer sharedNotificationContainer = (SharedNotificationContainer) notificationShadeWindowView.requireViewById(R.id.shared_notification_container);
        sharedNotificationContainer.getClass();
        return sharedNotificationContainer;
    }
}
