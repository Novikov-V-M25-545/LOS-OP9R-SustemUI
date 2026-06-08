package com.android.systemui.statusbar.notification.dagger;

import android.content.Context;
import com.android.systemui.statusbar.notification.init.NotificationsController;
import com.android.wm.shell.R;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class NotificationsModule_ProvideNotificationsControllerFactory implements Provider {
    public static NotificationsController provideNotificationsController(Context context, Provider provider, Provider provider2) {
        NotificationsController notificationsController = context.getResources().getBoolean(R.bool.config_renderNotifications) ? (NotificationsController) provider.get() : (NotificationsController) provider2.get();
        notificationsController.getClass();
        return notificationsController;
    }
}
