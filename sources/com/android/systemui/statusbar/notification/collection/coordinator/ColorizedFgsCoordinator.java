package com.android.systemui.statusbar.notification.collection.coordinator;

import android.app.Notification;
import android.app.NotificationChannel;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifComparator;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifPromoter;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner;
import com.android.systemui.statusbar.notification.promoted.domain.interactor.PromotedNotificationsInteractor;
import com.android.systemui.util.kotlin.JavaAdapterKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ColorizedFgsCoordinator implements Coordinator {
    public CoroutineScope mMainScope;
    public AnonymousClass2 mNotifSectioner;
    public List mOrderedPromotedNotifKeys;
    public PromotedNotificationsInteractor mPromotedNotificationsInteractor;
    public AnonymousClass1 mPromotedOngoingPromoter;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.coordinator.ColorizedFgsCoordinator$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends NotifPromoter {
        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifPromoter
        public final boolean shouldPromoteToTopLevel(NotificationEntry notificationEntry) {
            return ColorizedFgsCoordinator.isPromotedOngoing(notificationEntry);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.coordinator.ColorizedFgsCoordinator$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 extends NotifSectioner {
        public final AnonymousClass1 mOngoingComparator;

        /* JADX INFO: renamed from: -$$Nest$mgetSortKey, reason: not valid java name */
        public static int m2574$$Nest$mgetSortKey(AnonymousClass2 anonymousClass2, PipelineEntry pipelineEntry) {
            NotificationEntry representativeEntry;
            ListEntry listEntryAsListEntry = pipelineEntry.asListEntry();
            if (listEntryAsListEntry == null || (representativeEntry = listEntryAsListEntry.getRepresentativeEntry()) == null) {
                return Integer.MAX_VALUE;
            }
            int iIndexOf = ColorizedFgsCoordinator.this.mOrderedPromotedNotifKeys.indexOf(representativeEntry.key);
            return iIndexOf >= 0 ? iIndexOf : ColorizedFgsCoordinator.isPromotedOngoing(representativeEntry) ? 2147483646 : Integer.MAX_VALUE;
        }

        /* JADX WARN: Type inference failed for: r2v2, types: [com.android.systemui.statusbar.notification.collection.coordinator.ColorizedFgsCoordinator$2$1] */
        public AnonymousClass2() {
            super("ColorizedSectioner", 3);
            this.mOngoingComparator = new NotifComparator() { // from class: com.android.systemui.statusbar.notification.collection.coordinator.ColorizedFgsCoordinator.2.1
                @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifComparator
                public final int compare(PipelineEntry pipelineEntry, PipelineEntry pipelineEntry2) {
                    return Integer.compare(AnonymousClass2.m2574$$Nest$mgetSortKey(AnonymousClass2.this, pipelineEntry), AnonymousClass2.m2574$$Nest$mgetSortKey(AnonymousClass2.this, pipelineEntry2));
                }
            };
        }

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner
        public final NotifComparator getComparator() {
            return this.mOngoingComparator;
        }

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner
        public final boolean isInSection(PipelineEntry pipelineEntry) {
            NotificationEntry representativeEntry;
            ListEntry listEntryAsListEntry = pipelineEntry.asListEntry();
            if (listEntryAsListEntry == null || (representativeEntry = listEntryAsListEntry.getRepresentativeEntry()) == null) {
                return false;
            }
            if (representativeEntry.mRanking.getChannel() != null) {
                if (NotificationChannel.SYSTEM_RESERVED_IDS.contains(representativeEntry.mRanking.getChannel().getId())) {
                    return false;
                }
            }
            return ColorizedFgsCoordinator.isRichOngoing(representativeEntry) || (representativeEntry.mRanking.getImportance() > 1 && ColorizedFgsCoordinator.this.mOrderedPromotedNotifKeys.contains(representativeEntry.key));
        }
    }

    public static boolean isPromotedOngoing(NotificationEntry notificationEntry) {
        return notificationEntry != null && notificationEntry.mSbn.getNotification().isPromotedOngoing();
    }

    public static boolean isRichOngoing(NotificationEntry notificationEntry) {
        if (!isPromotedOngoing(notificationEntry)) {
            Notification notification = notificationEntry.mSbn.getNotification();
            if (!notification.isForegroundService() || !notification.isColorized() || notificationEntry.mRanking.getImportance() <= 1) {
                Notification notification2 = notificationEntry.mSbn.getNotification();
                if (notificationEntry.mRanking.getImportance() <= 1 || !notification2.isStyle(Notification.CallStyle.class)) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public final void attach(NotifPipeline notifPipeline) {
        notifPipeline.addPromoter(this.mPromotedOngoingPromoter);
        CoroutineScope coroutineScope = this.mMainScope;
        Flow flow = this.mPromotedNotificationsInteractor.orderedChipNotificationKeys;
        ColorizedFgsCoordinator$$ExternalSyntheticLambda0 colorizedFgsCoordinator$$ExternalSyntheticLambda0 = new ColorizedFgsCoordinator$$ExternalSyntheticLambda0();
        colorizedFgsCoordinator$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(coroutineScope, coroutineScope.getCoroutineContext(), flow, colorizedFgsCoordinator$$ExternalSyntheticLambda0);
    }
}
