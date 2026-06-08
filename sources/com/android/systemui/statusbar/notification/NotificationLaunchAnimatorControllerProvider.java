package com.android.systemui.statusbar.notification;

import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.statusbar.notification.domain.interactor.NotificationLaunchAnimationInteractor;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.stack.NotificationListContainer;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationLaunchAnimatorControllerProvider {
    public HeadsUpManager headsUpManager;
    public InteractionJankMonitor jankMonitor;
    public NotificationLaunchAnimationInteractor notificationLaunchAnimationInteractor;
    public NotificationListContainer notificationListContainer;

    public final NotificationTransitionAnimatorController getAnimatorController(ExpandableNotificationRow expandableNotificationRow) {
        NotificationLaunchAnimationInteractor notificationLaunchAnimationInteractor = this.notificationLaunchAnimationInteractor;
        NotificationListContainer notificationListContainer = this.notificationListContainer;
        HeadsUpManager headsUpManager = this.headsUpManager;
        InteractionJankMonitor interactionJankMonitor = this.jankMonitor;
        NotificationTransitionAnimatorController notificationTransitionAnimatorController = new NotificationTransitionAnimatorController();
        notificationTransitionAnimatorController.notificationLaunchAnimationInteractor = notificationLaunchAnimationInteractor;
        notificationTransitionAnimatorController.notificationListContainer = notificationListContainer;
        notificationTransitionAnimatorController.headsUpManager = headsUpManager;
        notificationTransitionAnimatorController.notification = expandableNotificationRow;
        notificationTransitionAnimatorController.jankMonitor = interactionJankMonitor;
        notificationTransitionAnimatorController.notificationKey = expandableNotificationRow.mKey;
        VarHandle.storeStoreFence();
        return notificationTransitionAnimatorController;
    }
}
