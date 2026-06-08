package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.coordinator.HeadsUpCoordinator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HeadsUpCoordinator$onPromotedNotificationChipTapEvent$1 implements Runnable {
    public /* synthetic */ NotificationEntry $entry;
    public /* synthetic */ HeadsUpCoordinator.PostedEntry $posted;
    public /* synthetic */ HeadsUpCoordinator this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.mPostedEntries.put(this.$entry.key, this.$posted);
        invalidateList("onPromotedNotificationChipTapEvent: " + NotificationUtils.logKey(this.$entry));
    }
}
