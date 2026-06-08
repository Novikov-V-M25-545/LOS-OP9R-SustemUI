package com.android.systemui.statusbar.notification.collection;

import com.android.systemui.statusbar.notification.NotificationActivityStarter;
import com.android.systemui.statusbar.notification.collection.coordinator.VisualStabilityCoordinator;
import com.android.systemui.statusbar.notification.collection.inflation.OnUserInteractionCallbackImpl;
import com.android.systemui.statusbar.notification.collection.provider.HighPriorityProvider;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.people.PeopleNotificationIdentifierImpl;
import com.android.systemui.statusbar.notification.row.NotificationActionClickManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class EntryAdapterFactoryImpl {
    public HeadsUpManager headsUpManager;
    public HighPriorityProvider highPriorityProvider;
    public NotifPipeline notifPipeline;
    public NotificationActionClickManager notificationActionClickManager;
    public NotificationActivityStarter notificationActivityStarter;
    public OnUserInteractionCallbackImpl onUserInteractionCallback;
    public PeopleNotificationIdentifierImpl peopleNotificationIdentifier;
    public VisualStabilityCoordinator visualStabilityCoordinator;
}
