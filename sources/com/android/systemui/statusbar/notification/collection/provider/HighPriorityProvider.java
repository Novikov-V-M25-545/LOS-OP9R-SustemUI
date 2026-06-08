package com.android.systemui.statusbar.notification.collection.provider;

import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.render.GroupMembershipManagerImpl;
import com.android.systemui.statusbar.notification.people.PeopleNotificationIdentifierImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HighPriorityProvider {
    public final PeopleNotificationIdentifierImpl mPeopleNotificationIdentifier;

    public HighPriorityProvider(PeopleNotificationIdentifierImpl peopleNotificationIdentifierImpl, GroupMembershipManagerImpl groupMembershipManagerImpl) {
        this.mPeopleNotificationIdentifier = peopleNotificationIdentifierImpl;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean isHighPriority(com.android.systemui.statusbar.notification.collection.PipelineEntry r4, boolean r5) {
        /*
            r3 = this;
            if (r4 != 0) goto L4
            goto L9c
        L4:
            com.android.systemui.statusbar.notification.collection.ListEntry r0 = r4.asListEntry()
            if (r0 != 0) goto Lc
            goto L9c
        Lc:
            com.android.systemui.statusbar.notification.collection.NotificationEntry r0 = r0.getRepresentativeEntry()
            if (r0 != 0) goto L14
            goto L9c
        L14:
            android.service.notification.NotificationListenerService$Ranking r1 = r0.mRanking
            int r1 = r1.getImportance()
            r2 = 3
            if (r1 >= r2) goto L9e
            if (r5 == 0) goto L58
            android.service.notification.NotificationListenerService$Ranking r1 = r0.mRanking
            android.app.NotificationChannel r1 = r1.getChannel()
            if (r1 == 0) goto L34
            android.service.notification.NotificationListenerService$Ranking r1 = r0.mRanking
            android.app.NotificationChannel r1 = r1.getChannel()
            boolean r1 = r1.hasUserSetImportance()
            if (r1 == 0) goto L34
            goto L58
        L34:
            android.service.notification.StatusBarNotification r1 = r0.mSbn
            android.app.Notification r1 = r1.getNotification()
            boolean r1 = r1.isMediaNotification()
            if (r1 != 0) goto L9e
            com.android.systemui.statusbar.notification.people.PeopleNotificationIdentifierImpl r1 = r3.mPeopleNotificationIdentifier
            int r1 = r1.getPeopleNotificationType(r0)
            if (r1 == 0) goto L49
            goto L9e
        L49:
            android.service.notification.StatusBarNotification r0 = r0.mSbn
            android.app.Notification r0 = r0.getNotification()
            java.lang.Class<android.app.Notification$MessagingStyle> r1 = android.app.Notification.MessagingStyle.class
            boolean r0 = r0.isStyle(r1)
            if (r0 == 0) goto L58
            goto L9e
        L58:
            com.android.systemui.statusbar.notification.collection.ListEntry r4 = r4.asListEntry()
            if (r4 != 0) goto L5f
            goto L9c
        L5f:
            boolean r0 = r4 instanceof com.android.systemui.statusbar.notification.collection.GroupEntry
            if (r0 == 0) goto L66
            com.android.systemui.statusbar.notification.collection.GroupEntry r4 = (com.android.systemui.statusbar.notification.collection.GroupEntry) r4
            goto L81
        L66:
            boolean r0 = r4 instanceof com.android.systemui.statusbar.notification.collection.NotificationEntry
            if (r0 == 0) goto L80
            com.android.systemui.statusbar.notification.collection.NotificationEntry r4 = (com.android.systemui.statusbar.notification.collection.NotificationEntry) r4
            com.android.systemui.statusbar.notification.collection.ListAttachState r0 = r4.attachState
            com.android.systemui.statusbar.notification.collection.PipelineEntry r0 = r0.parent
            if (r0 == 0) goto L80
            boolean r1 = r0 instanceof com.android.systemui.statusbar.notification.collection.GroupEntry
            if (r1 == 0) goto L80
            com.android.systemui.statusbar.notification.collection.GroupEntry r0 = (com.android.systemui.statusbar.notification.collection.GroupEntry) r0
            com.android.systemui.statusbar.notification.collection.NotificationEntry r1 = r0.mSummary
            if (r1 == 0) goto L80
            if (r1 != r4) goto L80
            r4 = r0
            goto L81
        L80:
            r4 = 0
        L81:
            if (r4 == 0) goto L9c
            java.util.List r4 = r4.mUnmodifiableChildren
            java.util.stream.Stream r4 = r4.stream()
            com.android.systemui.statusbar.notification.collection.provider.HighPriorityProvider$$ExternalSyntheticLambda0 r0 = new com.android.systemui.statusbar.notification.collection.provider.HighPriorityProvider$$ExternalSyntheticLambda0
            r0.<init>()
            r0.f$0 = r3
            r0.f$1 = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            boolean r3 = r4.anyMatch(r0)
            if (r3 == 0) goto L9c
            goto L9e
        L9c:
            r3 = 0
            return r3
        L9e:
            r3 = 1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.collection.provider.HighPriorityProvider.isHighPriority(com.android.systemui.statusbar.notification.collection.PipelineEntry, boolean):boolean");
    }

    public final boolean isHighPriorityConversation(PipelineEntry pipelineEntry) {
        NotificationEntry representativeEntry;
        ListEntry listEntryAsListEntry = pipelineEntry.asListEntry();
        if (listEntryAsListEntry != null && (representativeEntry = listEntryAsListEntry.getRepresentativeEntry()) != null && this.mPeopleNotificationIdentifier.getPeopleNotificationType(representativeEntry) != 0) {
            if (representativeEntry.mRanking.getImportance() >= 3) {
                return true;
            }
            ListEntry listEntryAsListEntry2 = pipelineEntry.asListEntry();
            if (listEntryAsListEntry2 != null && (listEntryAsListEntry2 instanceof GroupEntry)) {
                return ((GroupEntry) listEntryAsListEntry2).mUnmodifiableChildren.stream().anyMatch(new HighPriorityProvider$$ExternalSyntheticLambda1());
            }
        }
        return false;
    }
}
