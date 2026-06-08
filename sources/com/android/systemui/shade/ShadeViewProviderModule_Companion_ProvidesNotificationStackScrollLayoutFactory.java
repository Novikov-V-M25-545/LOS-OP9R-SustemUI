package com.android.systemui.shade;

import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.wm.shell.R;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ShadeViewProviderModule_Companion_ProvidesNotificationStackScrollLayoutFactory implements Provider {
    public static NotificationStackScrollLayout providesNotificationStackScrollLayout(NotificationShadeWindowView notificationShadeWindowView) {
        NotificationStackScrollLayout notificationStackScrollLayout = (NotificationStackScrollLayout) notificationShadeWindowView.requireViewById(R.id.notification_stack_scroller);
        notificationStackScrollLayout.getClass();
        return notificationStackScrollLayout;
    }
}
