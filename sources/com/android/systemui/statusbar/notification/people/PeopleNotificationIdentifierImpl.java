package com.android.systemui.statusbar.notification.people;

import android.app.NotificationChannel;
import android.service.notification.NotificationListenerService;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.render.GroupMembershipManagerImpl;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.TransformingSequence;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PeopleNotificationIdentifierImpl {
    public PeopleNotificationIdentifierImpl(GroupMembershipManagerImpl groupMembershipManagerImpl) {
    }

    public final int getPeopleNotificationType(NotificationEntry notificationEntry) {
        int i;
        List list;
        NotificationListenerService.Ranking ranking = notificationEntry.mRanking;
        int iMax = 0;
        if (ranking.isConversation()) {
            i = 1;
            if (ranking.getConversationShortcutInfo() != null) {
                NotificationChannel channel = ranking.getChannel();
                i = (channel == null || !channel.isImportantConversation()) ? 2 : 3;
            }
        } else {
            i = 0;
        }
        if (i == 3) {
            return 3;
        }
        PipelineEntry pipelineEntry = notificationEntry.attachState.parent;
        GroupEntry groupEntry = pipelineEntry instanceof GroupEntry ? (GroupEntry) pipelineEntry : null;
        if (notificationEntry.mSbn.getNotification().isGroupSummary()) {
            if (Intrinsics.areEqual(groupEntry != null ? groupEntry.mSummary : null, notificationEntry) && (list = groupEntry.mUnmodifiableChildren) != null) {
                CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1 collectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1AsSequence = CollectionsKt.asSequence(list);
                PeopleNotificationIdentifierImpl$$ExternalSyntheticLambda0 peopleNotificationIdentifierImpl$$ExternalSyntheticLambda0 = new PeopleNotificationIdentifierImpl$$ExternalSyntheticLambda0();
                peopleNotificationIdentifierImpl$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                Iterator it = new TransformingSequence(collectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1AsSequence, peopleNotificationIdentifierImpl$$ExternalSyntheticLambda0).iterator();
                do {
                    TransformingSequence.AnonymousClass1 anonymousClass1 = (TransformingSequence.AnonymousClass1) it;
                    if (!anonymousClass1.iterator.hasNext()) {
                        break;
                    }
                    iMax = Math.max(iMax, ((Number) anonymousClass1.next()).intValue());
                } while (iMax != 3);
            }
        }
        return Math.max(i, iMax);
    }
}
