package com.android.systemui.shade;

import com.android.wm.shell.R;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ShadeViewProviderModule_Companion_ProvidesNotificationPanelViewFactory implements Provider {
    public static NotificationPanelView providesNotificationPanelView(NotificationShadeWindowView notificationShadeWindowView) {
        NotificationPanelView notificationPanelView = (NotificationPanelView) notificationShadeWindowView.requireViewById(R.id.notification_panel);
        notificationPanelView.getClass();
        return notificationPanelView;
    }
}
