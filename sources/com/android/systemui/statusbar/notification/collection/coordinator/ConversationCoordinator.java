package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.provider.HighPriorityProvider;
import com.android.systemui.statusbar.notification.icon.IconManager;
import com.android.systemui.statusbar.notification.people.PeopleNotificationIdentifierImpl;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ConversationCoordinator implements Coordinator {
    public IconManager conversationIconManager;
    public HighPriorityProvider highPriorityProvider;
    public ConversationCoordinator$notificationPromoter$1 notificationPromoter;
    public ConversationCoordinator$onBeforeRenderListListener$1 onBeforeRenderListListener;
    public ConversationCoordinator$peopleAlertingSectioner$1 peopleAlertingSectioner;
    public PeopleNotificationIdentifierImpl peopleNotificationIdentifier;
    public ConversationCoordinator$peopleAlertingSectioner$1 priorityPeopleSectioner;
    public Map promotedEntriesToSummaryOfSameChannel;

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public final void attach(NotifPipeline notifPipeline) {
        notifPipeline.addPromoter(this.notificationPromoter);
        notifPipeline.addOnBeforeRenderListListener(this.onBeforeRenderListListener);
    }

    public final int getPeopleType(PipelineEntry pipelineEntry) {
        NotificationEntry representativeEntry;
        ListEntry listEntryAsListEntry = pipelineEntry.asListEntry();
        if (listEntryAsListEntry == null || (representativeEntry = listEntryAsListEntry.getRepresentativeEntry()) == null) {
            return 0;
        }
        return this.peopleNotificationIdentifier.getPeopleNotificationType(representativeEntry);
    }
}
