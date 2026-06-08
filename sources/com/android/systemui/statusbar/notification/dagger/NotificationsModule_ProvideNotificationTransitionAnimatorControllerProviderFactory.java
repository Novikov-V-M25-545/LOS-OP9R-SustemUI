package com.android.systemui.statusbar.notification.dagger;

import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.statusbar.notification.NotificationLaunchAnimatorControllerProvider;
import com.android.systemui.statusbar.notification.domain.interactor.NotificationLaunchAnimationInteractor;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.stack.NotificationListContainer;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class NotificationsModule_ProvideNotificationTransitionAnimatorControllerProviderFactory implements Provider {
    public static NotificationLaunchAnimatorControllerProvider provideNotificationTransitionAnimatorControllerProvider(NotificationLaunchAnimationInteractor notificationLaunchAnimationInteractor, NotificationListContainer notificationListContainer, HeadsUpManager headsUpManager, InteractionJankMonitor interactionJankMonitor) {
        NotificationLaunchAnimatorControllerProvider notificationLaunchAnimatorControllerProvider = new NotificationLaunchAnimatorControllerProvider();
        notificationLaunchAnimatorControllerProvider.notificationLaunchAnimationInteractor = notificationLaunchAnimationInteractor;
        notificationLaunchAnimatorControllerProvider.notificationListContainer = notificationListContainer;
        notificationLaunchAnimatorControllerProvider.headsUpManager = headsUpManager;
        notificationLaunchAnimatorControllerProvider.jankMonitor = interactionJankMonitor;
        VarHandle.storeStoreFence();
        return notificationLaunchAnimatorControllerProvider;
    }
}
