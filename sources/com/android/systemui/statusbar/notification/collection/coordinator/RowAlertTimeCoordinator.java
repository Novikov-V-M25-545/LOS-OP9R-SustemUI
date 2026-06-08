package com.android.systemui.statusbar.notification.collection.coordinator;

import android.util.ArrayMap;
import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnAfterRenderEntryListener;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeFinalizeFilterListener;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRowController;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RowAlertTimeCoordinator implements Coordinator {
    public ArrayMap latestAlertTimeBySummary;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.coordinator.RowAlertTimeCoordinator$attach$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final /* synthetic */ class AnonymousClass1 implements OnBeforeFinalizeFilterListener {
        public /* synthetic */ RowAlertTimeCoordinator $tmp0;

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeFinalizeFilterListener
        public final void onBeforeFinalizeFilter(List list) {
            RowAlertTimeCoordinator rowAlertTimeCoordinator = this.$tmp0;
            rowAlertTimeCoordinator.latestAlertTimeBySummary.clear();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                PipelineEntry pipelineEntry = (PipelineEntry) it.next();
                if (pipelineEntry instanceof GroupEntry) {
                    GroupEntry groupEntry = (GroupEntry) pipelineEntry;
                    NotificationEntry notificationEntry = groupEntry.mSummary;
                    if (notificationEntry == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    rowAlertTimeCoordinator.latestAlertTimeBySummary.put(notificationEntry, Long.valueOf(RowAlertTimeCoordinator.calculateLatestAlertTime(groupEntry)));
                } else if (pipelineEntry instanceof BundleEntry) {
                    for (ListEntry listEntry : ((BundleEntry) pipelineEntry).children) {
                        if (listEntry instanceof GroupEntry) {
                            GroupEntry groupEntry2 = (GroupEntry) listEntry;
                            NotificationEntry notificationEntry2 = groupEntry2.mSummary;
                            if (notificationEntry2 == null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            rowAlertTimeCoordinator.latestAlertTimeBySummary.put(notificationEntry2, Long.valueOf(RowAlertTimeCoordinator.calculateLatestAlertTime(groupEntry2)));
                        }
                    }
                } else {
                    continue;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.coordinator.RowAlertTimeCoordinator$attach$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final /* synthetic */ class AnonymousClass2 implements OnAfterRenderEntryListener {
        public /* synthetic */ RowAlertTimeCoordinator $tmp0;

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.OnAfterRenderEntryListener
        public final void onAfterRenderEntry(NotificationEntry notificationEntry, ExpandableNotificationRowController expandableNotificationRowController) {
            Long l = (Long) this.$tmp0.latestAlertTimeBySummary.get(notificationEntry);
            long jLongValue = l != null ? l.longValue() : notificationEntry.mRanking.getLastAudiblyAlertedMillis();
            ExpandableNotificationRow expandableNotificationRow = expandableNotificationRowController.mView;
            expandableNotificationRow.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
            long j = ExpandableNotificationRow.RECENTLY_ALERTED_THRESHOLD_MS;
            boolean z = jCurrentTimeMillis < j;
            expandableNotificationRow.applyAudiblyAlertedRecently(z);
            expandableNotificationRow.removeCallbacks(expandableNotificationRow.mExpireRecentlyAlertedFlag);
            if (z) {
                expandableNotificationRow.postDelayed(expandableNotificationRow.mExpireRecentlyAlertedFlag, j - jCurrentTimeMillis);
            }
        }
    }

    public static long calculateLatestAlertTime(GroupEntry groupEntry) {
        Long l;
        Iterator it = groupEntry.mUnmodifiableChildren.iterator();
        if (it.hasNext()) {
            Long lValueOf = Long.valueOf(((NotificationEntry) it.next()).mRanking.getLastAudiblyAlertedMillis());
            while (it.hasNext()) {
                Long lValueOf2 = Long.valueOf(((NotificationEntry) it.next()).mRanking.getLastAudiblyAlertedMillis());
                if (lValueOf.compareTo(lValueOf2) < 0) {
                    lValueOf = lValueOf2;
                }
            }
            l = lValueOf;
        } else {
            l = null;
        }
        long jLongValue = l != null ? l.longValue() : 0L;
        NotificationEntry notificationEntry = groupEntry.mSummary;
        if (notificationEntry != null) {
            return Math.max(jLongValue, notificationEntry.mRanking.getLastAudiblyAlertedMillis());
        }
        throw new IllegalStateException("Required value was null.");
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public final void attach(NotifPipeline notifPipeline) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$tmp0 = this;
        VarHandle.storeStoreFence();
        notifPipeline.addOnBeforeFinalizeFilterListener(anonymousClass1);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$tmp0 = this;
        VarHandle.storeStoreFence();
        notifPipeline.mRenderStageManager.onAfterRenderEntryListeners.add(anonymousClass2);
    }
}
