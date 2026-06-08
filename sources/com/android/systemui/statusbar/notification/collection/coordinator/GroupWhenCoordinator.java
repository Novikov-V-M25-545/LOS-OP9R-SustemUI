package com.android.systemui.statusbar.notification.collection.coordinator;

import android.util.ArrayMap;
import android.util.Log;
import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnAfterRenderGroupListener;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeFinalizeFilterListener;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRowController;
import com.android.systemui.statusbar.notification.row.NotificationContentView;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.impl.SystemClockImpl;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.sequences.FilteringSequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class GroupWhenCoordinator implements Coordinator {
    public ExecutorImpl.ExecutionToken cancelInvalidateListRunnable;
    public DelayableExecutor delayableExecutor;
    public GroupWhenCoordinator$invalidateListRunnable$1 invalidateListRunnable;
    public GroupWhenCoordinator$invalidator$1 invalidator;
    public ArrayMap notificationGroupTimes;
    public SystemClock systemClock;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.coordinator.GroupWhenCoordinator$attach$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final /* synthetic */ class AnonymousClass1 implements OnBeforeFinalizeFilterListener {
        public /* synthetic */ GroupWhenCoordinator $tmp0;

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeFinalizeFilterListener
        public final void onBeforeFinalizeFilter(List list) {
            GroupWhenCoordinator groupWhenCoordinator = this.$tmp0;
            ExecutorImpl.ExecutionToken executionToken = groupWhenCoordinator.cancelInvalidateListRunnable;
            if (executionToken != null) {
                executionToken.run();
            }
            groupWhenCoordinator.cancelInvalidateListRunnable = null;
            groupWhenCoordinator.notificationGroupTimes.clear();
            ((SystemClockImpl) groupWhenCoordinator.systemClock).getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            Iterator it = list.iterator();
            long jMin = Long.MAX_VALUE;
            while (it.hasNext()) {
                PipelineEntry pipelineEntry = (PipelineEntry) it.next();
                if (pipelineEntry instanceof GroupEntry) {
                    GroupEntry groupEntry = (GroupEntry) pipelineEntry;
                    long jCalculateGroupNotificationTime = GroupWhenCoordinator.calculateGroupNotificationTime(groupEntry, jCurrentTimeMillis);
                    groupWhenCoordinator.notificationGroupTimes.put(groupEntry, Long.valueOf(jCalculateGroupNotificationTime));
                    if (jCalculateGroupNotificationTime > jCurrentTimeMillis) {
                        jMin = Math.min(jMin, jCalculateGroupNotificationTime);
                    }
                } else if (pipelineEntry instanceof BundleEntry) {
                    for (ListEntry listEntry : ((BundleEntry) pipelineEntry).children) {
                        if (listEntry instanceof GroupEntry) {
                            GroupEntry groupEntry2 = (GroupEntry) listEntry;
                            long jCalculateGroupNotificationTime2 = GroupWhenCoordinator.calculateGroupNotificationTime(groupEntry2, jCurrentTimeMillis);
                            groupWhenCoordinator.notificationGroupTimes.put(groupEntry2, Long.valueOf(jCalculateGroupNotificationTime2));
                            if (jCalculateGroupNotificationTime2 > jCurrentTimeMillis) {
                                jMin = Math.min(jMin, jCalculateGroupNotificationTime2);
                            }
                        }
                    }
                }
            }
            if (jMin != Long.MAX_VALUE) {
                groupWhenCoordinator.cancelInvalidateListRunnable = groupWhenCoordinator.delayableExecutor.executeDelayed(groupWhenCoordinator.invalidateListRunnable, jMin - jCurrentTimeMillis);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.coordinator.GroupWhenCoordinator$attach$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final /* synthetic */ class AnonymousClass2 implements OnAfterRenderGroupListener {
        public /* synthetic */ GroupWhenCoordinator $tmp0;

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.OnAfterRenderGroupListener
        public final void onAfterRenderGroup(GroupEntry groupEntry, ExpandableNotificationRowController expandableNotificationRowController) {
            NotificationViewWrapper notificationViewWrapper;
            Long l = (Long) this.$tmp0.notificationGroupTimes.get(groupEntry);
            if (l != null) {
                long jLongValue = l.longValue();
                ExpandableNotificationRow expandableNotificationRow = expandableNotificationRowController.mView;
                boolean z = expandableNotificationRow.mIsSummaryWithChildren;
                if (!z) {
                    Log.w("NotifRowController", "Called setNotificationTime(" + jLongValue + ") on a leaf row");
                    return;
                }
                if (!z) {
                    Log.w("ExpandableNotifRow", "setNotificationGroupWhen( whenMillis: " + jLongValue + ") mIsSummaryWithChildren: false mChildrenContainer has not been inflated yet.");
                    return;
                }
                NotificationChildrenContainer notificationChildrenContainer = expandableNotificationRow.mChildrenContainer;
                NotificationHeaderViewWrapper notificationHeaderViewWrapper = notificationChildrenContainer.mGroupHeaderWrapper;
                if (notificationHeaderViewWrapper != null) {
                    notificationHeaderViewWrapper.setNotificationWhen(jLongValue);
                }
                NotificationHeaderViewWrapper notificationHeaderViewWrapper2 = notificationChildrenContainer.mMinimizedGroupHeaderWrapper;
                if (notificationHeaderViewWrapper2 != null) {
                    notificationHeaderViewWrapper2.setNotificationWhen(jLongValue);
                }
                NotificationContentView notificationContentView = expandableNotificationRow.mPublicLayout;
                if ((notificationContentView.mContractedChild == null || (notificationViewWrapper = notificationContentView.mContractedWrapper) == null) && ((notificationContentView.mExpandedChild == null || (notificationViewWrapper = notificationContentView.mExpandedWrapper) == null) && (notificationContentView.mHeadsUpChild == null || (notificationViewWrapper = notificationContentView.mHeadsUpWrapper) == null))) {
                    notificationViewWrapper = null;
                }
                if (notificationViewWrapper instanceof NotificationHeaderViewWrapper) {
                    ((NotificationHeaderViewWrapper) notificationViewWrapper).setNotificationWhen(jLongValue);
                }
            }
        }
    }

    public static long calculateGroupNotificationTime(GroupEntry groupEntry, long j) {
        Iterator it = SequencesKt.mapNotNull(CollectionsKt.asSequence(groupEntry.mUnmodifiableChildren), new GroupWhenCoordinator$$ExternalSyntheticLambda0()).iterator();
        long jMax = Long.MIN_VALUE;
        long jMin = Long.MAX_VALUE;
        while (true) {
            FilteringSequence.AnonymousClass1 anonymousClass1 = (FilteringSequence.AnonymousClass1) it;
            if (!anonymousClass1.hasNext()) {
                break;
            }
            long jLongValue = ((Number) anonymousClass1.next()).longValue();
            if (j - jLongValue > 0) {
                jMax = Math.max(jMax, jLongValue);
            } else {
                jMin = Math.min(jMin, jLongValue);
            }
        }
        if (jMax != Long.MIN_VALUE || jMin != Long.MAX_VALUE) {
            return jMin != Long.MAX_VALUE ? jMin : jMax;
        }
        NotificationEntry notificationEntry = groupEntry.mSummary;
        if (notificationEntry != null) {
            return notificationEntry.creationTime;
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
        notifPipeline.mRenderStageManager.onAfterRenderGroupListeners.add(anonymousClass2);
        notifPipeline.addPreRenderInvalidator(this.invalidator);
    }
}
