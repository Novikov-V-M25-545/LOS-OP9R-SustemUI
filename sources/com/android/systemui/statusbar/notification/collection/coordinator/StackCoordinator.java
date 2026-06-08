package com.android.systemui.statusbar.notification.collection.coordinator;

import android.os.Trace;
import android.util.Log;
import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnAfterRenderListListener;
import com.android.systemui.statusbar.notification.collection.render.GroupExpansionManagerImpl;
import com.android.systemui.statusbar.notification.data.model.NotifStats;
import com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor;
import com.android.systemui.statusbar.notification.domain.interactor.RenderNotificationListInteractor;
import com.android.systemui.statusbar.policy.SensitiveNotificationProtectionController;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StackCoordinator implements Coordinator {
    public ActiveNotificationsInteractor activeNotificationsInteractor;
    public GroupExpansionManagerImpl groupExpansionManagerImpl;
    public RenderNotificationListInteractor renderListInteractor;
    public SensitiveNotificationProtectionController sensitiveNotificationProtectionController;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.coordinator.StackCoordinator$attach$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final /* synthetic */ class AnonymousClass1 implements OnAfterRenderListListener {
        public /* synthetic */ StackCoordinator $tmp0;

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.OnAfterRenderListListener
        public final void onAfterRenderList(List list) {
            StackCoordinator stackCoordinator = this.$tmp0;
            boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
            if (zIsTagEnabled) {
                Trace.traceBegin(4096L, "StackCoordinator.onAfterRenderList");
            }
            try {
                NotifStats notifStatsCalculateNotifStats = stackCoordinator.calculateNotifStats(list);
                StateFlowImpl stateFlowImpl = stackCoordinator.activeNotificationsInteractor.repository.notifStats;
                stateFlowImpl.getClass();
                stateFlowImpl.updateState(null, notifStatsCalculateNotifStats);
                stackCoordinator.renderListInteractor.setRenderedList(list);
            } finally {
                if (zIsTagEnabled) {
                    Trace.traceEnd(4096L);
                }
            }
        }
    }

    public static ListBuilder getFlatNotifEntryList(List list) {
        ListBuilder listBuilderCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PipelineEntry pipelineEntry = (PipelineEntry) it.next();
            if (pipelineEntry instanceof NotificationEntry) {
                listBuilderCreateListBuilder.add(pipelineEntry);
            } else if (pipelineEntry instanceof GroupEntry) {
                GroupEntry groupEntry = (GroupEntry) pipelineEntry;
                if (groupEntry.mUnmodifiableChildren.isEmpty()) {
                    NotificationEntry notificationEntry = groupEntry.mSummary;
                    if (notificationEntry != null) {
                        listBuilderCreateListBuilder.add(notificationEntry);
                    }
                } else {
                    listBuilderCreateListBuilder.addAll(groupEntry.mUnmodifiableChildren);
                    if (groupEntry.mSummary == null) {
                        Log.w("StackCoordinator", "Group " + pipelineEntry.key + " has children but no summary");
                    }
                }
            } else if (pipelineEntry instanceof BundleEntry) {
                listBuilderCreateListBuilder.addAll(getFlatNotifEntryList(((BundleEntry) pipelineEntry).children));
            } else {
                Log.w("StackCoordinator", "Unknown PipelineEntry type: " + Reflection.getOrCreateKotlinClass(pipelineEntry.getClass()).getSimpleName() + "with key " + pipelineEntry.key);
            }
        }
        return listBuilderCreateListBuilder.build();
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public final void attach(NotifPipeline notifPipeline) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$tmp0 = this;
        VarHandle.storeStoreFence();
        notifPipeline.mRenderStageManager.onAfterRenderListListeners.add(anonymousClass1);
        GroupExpansionManagerImpl groupExpansionManagerImpl = this.groupExpansionManagerImpl;
        groupExpansionManagerImpl.mDumpManager.registerDumpable(groupExpansionManagerImpl);
        notifPipeline.addOnBeforeRenderListListener(groupExpansionManagerImpl.mNotifTracker);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0080, code lost:
    
        return new com.android.systemui.statusbar.notification.data.model.NotifStats(r1, r2, r3, r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.android.systemui.statusbar.notification.data.model.NotifStats calculateNotifStats(java.util.List r10) {
        /*
            r9 = this;
            com.android.systemui.statusbar.policy.SensitiveNotificationProtectionController r9 = r9.sensitiveNotificationProtectionController
            com.android.systemui.statusbar.policy.SensitiveNotificationProtectionControllerImpl r9 = (com.android.systemui.statusbar.policy.SensitiveNotificationProtectionControllerImpl) r9
            boolean r9 = r9.isSensitiveStateActive()
            kotlin.collections.builders.ListBuilder r10 = getFlatNotifEntryList(r10)
            r0 = 0
            java.util.ListIterator r10 = r10.listIterator(r0)
            r1 = r0
            r2 = r1
            r3 = r2
            r4 = r3
        L15:
            r5 = r10
            kotlin.collections.builders.ListBuilder$Itr r5 = (kotlin.collections.builders.ListBuilder.Itr) r5
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L7b
            java.lang.Object r5 = r5.next()
            com.android.systemui.statusbar.notification.collection.NotificationEntry r5 = (com.android.systemui.statusbar.notification.collection.NotificationEntry) r5
            if (r1 == 0) goto L2d
            if (r2 == 0) goto L2d
            if (r3 == 0) goto L2d
            if (r4 == 0) goto L2d
            goto L7b
        L2d:
            com.android.systemui.statusbar.notification.collection.ListAttachState r6 = r5.attachState
            com.android.systemui.statusbar.notification.collection.listbuilder.NotifSection r6 = r6.section
            if (r6 == 0) goto L69
            int r6 = r6.bucket
            r7 = 6
            r8 = 1
            if (r6 != r7) goto L3b
            r6 = r8
            goto L3c
        L3b:
            r6 = r0
        L3c:
            if (r9 != 0) goto L54
            boolean r7 = r5.isClearable()
            if (r7 == 0) goto L54
            kotlinx.coroutines.flow.StateFlowImpl r5 = r5.mSensitive
            java.lang.Object r5 = r5.getValue()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 != 0) goto L54
            r5 = r8
            goto L55
        L54:
            r5 = r0
        L55:
            if (r6 == 0) goto L5b
            if (r5 == 0) goto L5b
            r4 = r8
            goto L15
        L5b:
            if (r6 == 0) goto L61
            if (r5 != 0) goto L61
            r3 = r8
            goto L15
        L61:
            if (r6 != 0) goto L67
            if (r5 == 0) goto L67
            r2 = r8
            goto L15
        L67:
            r1 = r8
            goto L15
        L69:
            java.lang.String r9 = r5.key
            java.lang.String r10 = "Null section for "
            java.lang.String r9 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m(r10, r9)
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
        L7b:
            com.android.systemui.statusbar.notification.data.model.NotifStats r9 = new com.android.systemui.statusbar.notification.data.model.NotifStats
            r9.<init>(r1, r2, r3, r4)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.collection.coordinator.StackCoordinator.calculateNotifStats(java.util.List):com.android.systemui.statusbar.notification.data.model.NotifStats");
    }
}
