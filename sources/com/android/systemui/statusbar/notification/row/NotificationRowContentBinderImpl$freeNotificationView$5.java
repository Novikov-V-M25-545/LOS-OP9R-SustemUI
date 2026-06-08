package com.android.systemui.statusbar.notification.row;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationRowContentBinderImpl$freeNotificationView$5 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ExpandableNotificationRow $row;

    public /* synthetic */ NotificationRowContentBinderImpl$freeNotificationView$5(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.$row.mPrivateLayout.setSingleLineView(null);
                break;
            default:
                this.$row.mPublicLayout.setSingleLineView(null);
                break;
        }
    }
}
