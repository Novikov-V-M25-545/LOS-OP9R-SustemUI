package com.android.systemui.shade;

import com.android.systemui.scene.ui.view.WindowRootView;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ShadeViewProviderModule_Companion_ProvidesNotificationShadeWindowViewFactory implements Provider {
    public static NotificationShadeWindowView providesNotificationShadeWindowView(WindowRootView windowRootView) {
        NotificationShadeWindowView notificationShadeWindowView = (NotificationShadeWindowView) windowRootView;
        notificationShadeWindowView.getClass();
        return notificationShadeWindowView;
    }
}
