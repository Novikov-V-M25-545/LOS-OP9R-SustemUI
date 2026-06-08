package com.android.systemui.statusbar.notification;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ConversationNotificationManager$onEntryViewBound$1 {
    public /* synthetic */ NotificationEntry $entry;
    public /* synthetic */ ConversationNotificationManager this$0;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.ConversationNotificationManager$onEntryViewBound$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ NotificationEntry $entry;
        public /* synthetic */ boolean $isExpanded;
        public /* synthetic */ ConversationNotificationManager this$0;

        @Override // java.lang.Runnable
        public final void run() {
            ConversationNotificationManager.onEntryViewBound$updateCount(this.this$0, this.$entry, this.$isExpanded);
        }
    }

    public final void onExpansionChanged(boolean z) {
        ConversationNotificationManager conversationNotificationManager = this.this$0;
        NotificationEntry notificationEntry = this.$entry;
        ExpandableNotificationRow expandableNotificationRow = notificationEntry.row;
        if (expandableNotificationRow == null || !expandableNotificationRow.isShown() || !z) {
            ConversationNotificationManager.onEntryViewBound$updateCount(conversationNotificationManager, notificationEntry, z);
            return;
        }
        ExpandableNotificationRow expandableNotificationRow2 = notificationEntry.row;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$isExpanded = z;
        anonymousClass1.this$0 = conversationNotificationManager;
        anonymousClass1.$entry = notificationEntry;
        VarHandle.storeStoreFence();
        expandableNotificationRow2.mOnIntrinsicHeightReachedRunnable = anonymousClass1;
        if (expandableNotificationRow2.mActualHeight == expandableNotificationRow2.getIntrinsicHeight()) {
            expandableNotificationRow2.mOnIntrinsicHeightReachedRunnable.run();
            expandableNotificationRow2.mOnIntrinsicHeightReachedRunnable = null;
        }
    }
}
