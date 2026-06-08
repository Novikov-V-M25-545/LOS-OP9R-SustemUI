package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeRenderListListener;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ConversationCoordinator$onBeforeRenderListListener$1 implements OnBeforeRenderListListener {
    public /* synthetic */ ConversationCoordinator this$0;

    /* JADX WARN: Removed duplicated region for block: B:7:0x0032 A[EDGE_INSN: B:7:0x0032->B:31:0x0084 BREAK  A[LOOP:1: B:26:0x0065->B:45:?]] */
    @Override // com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeRenderListListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onBeforeRenderList$1(java.util.List r8) {
        /*
            r7 = this;
            com.android.systemui.statusbar.notification.collection.coordinator.ConversationCoordinator r7 = r7.this$0
            java.util.Map r8 = r7.promotedEntriesToSummaryOfSameChannel
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Set r8 = r8.entrySet()
            java.util.Iterator r8 = r8.iterator()
        L11:
            boolean r1 = r8.hasNext()
            if (r1 == 0) goto L8a
            java.lang.Object r1 = r8.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            com.android.systemui.statusbar.notification.collection.NotificationEntry r2 = (com.android.systemui.statusbar.notification.collection.NotificationEntry) r2
            java.lang.Object r1 = r1.getValue()
            com.android.systemui.statusbar.notification.collection.NotificationEntry r1 = (com.android.systemui.statusbar.notification.collection.NotificationEntry) r1
            com.android.systemui.statusbar.notification.collection.ListAttachState r3 = r1.attachState
            java.lang.String r4 = r1.key
            com.android.systemui.statusbar.notification.collection.PipelineEntry r3 = r3.parent
            r5 = 0
            if (r3 != 0) goto L34
        L32:
            r4 = r5
            goto L84
        L34:
            com.android.systemui.statusbar.notification.collection.ListAttachState r2 = r2.attachState
            com.android.systemui.statusbar.notification.collection.PipelineEntry r2 = r2.parent
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L3f
            goto L32
        L3f:
            com.android.systemui.statusbar.notification.collection.ListAttachState r2 = r3.attachState
            com.android.systemui.statusbar.notification.collection.PipelineEntry r2 = r2.parent
            if (r2 != 0) goto L46
            goto L32
        L46:
            boolean r2 = r3 instanceof com.android.systemui.statusbar.notification.collection.GroupEntry
            if (r2 != 0) goto L4b
            goto L84
        L4b:
            com.android.systemui.statusbar.notification.collection.GroupEntry r3 = (com.android.systemui.statusbar.notification.collection.GroupEntry) r3
            com.android.systemui.statusbar.notification.collection.NotificationEntry r2 = r3.mSummary
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
            if (r2 != 0) goto L56
            goto L32
        L56:
            java.util.List r2 = r3.mUnmodifiableChildren
            if (r2 == 0) goto L61
            boolean r3 = r2.isEmpty()
            if (r3 == 0) goto L61
            goto L84
        L61:
            java.util.Iterator r2 = r2.iterator()
        L65:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L84
            java.lang.Object r3 = r2.next()
            com.android.systemui.statusbar.notification.collection.NotificationEntry r3 = (com.android.systemui.statusbar.notification.collection.NotificationEntry) r3
            android.service.notification.NotificationListenerService$Ranking r3 = r3.mRanking
            android.app.NotificationChannel r3 = r3.getChannel()
            android.service.notification.NotificationListenerService$Ranking r6 = r1.mRanking
            android.app.NotificationChannel r6 = r6.getChannel()
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r6)
            if (r3 == 0) goto L65
            goto L32
        L84:
            if (r4 == 0) goto L11
            r0.add(r4)
            goto L11
        L8a:
            com.android.systemui.statusbar.notification.icon.IconManager r8 = r7.conversationIconManager
            r8.getClass()
            java.util.Set r0 = kotlin.collections.CollectionsKt.toSet(r0)
            java.util.Set r1 = r8.unimportantConversationKeys
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r8.unimportantConversationKeys = r0
            if (r1 != 0) goto La0
            r8.recalculateForImportantConversationChange()
        La0:
            java.util.Map r7 = r7.promotedEntriesToSummaryOfSameChannel
            r7.clear()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.collection.coordinator.ConversationCoordinator$onBeforeRenderListListener$1.onBeforeRenderList$1(java.util.List):void");
    }
}
