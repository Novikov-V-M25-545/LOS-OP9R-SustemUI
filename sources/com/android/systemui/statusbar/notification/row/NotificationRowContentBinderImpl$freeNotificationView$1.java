package com.android.systemui.statusbar.notification.row;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationRowContentBinderImpl$freeNotificationView$1 implements Runnable {
    public /* synthetic */ NotificationEntry $entry;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ExpandableNotificationRow $row;
    public /* synthetic */ NotificationRowContentBinderImpl this$0;

    public /* synthetic */ NotificationRowContentBinderImpl$freeNotificationView$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.$row.mPrivateLayout.setContractedChild(null);
                ((NotifRemoteViewCacheImpl) this.this$0.remoteViewCache).removeCachedView(this.$entry, 1);
                break;
            case 1:
                this.$row.mPrivateLayout.setExpandedChild(null);
                ((NotifRemoteViewCacheImpl) this.this$0.remoteViewCache).removeCachedView(this.$entry, 2);
                break;
            case 2:
                this.$row.mPrivateLayout.setHeadsUpChild(null);
                ((NotifRemoteViewCacheImpl) this.this$0.remoteViewCache).removeCachedView(this.$entry, 4);
                NotificationContentView notificationContentView = this.$row.mPrivateLayout;
                notificationContentView.mHeadsUpInflatedSmartReplies = null;
                notificationContentView.mHeadsUpSmartReplyView = null;
                break;
            default:
                this.$row.mPublicLayout.setContractedChild(null);
                ((NotifRemoteViewCacheImpl) this.this$0.remoteViewCache).removeCachedView(this.$entry, 8);
                break;
        }
    }
}
