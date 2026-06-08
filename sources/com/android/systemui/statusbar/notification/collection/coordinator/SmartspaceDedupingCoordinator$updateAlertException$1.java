package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SmartspaceDedupingCoordinator$updateAlertException$1 implements Runnable {
    public /* synthetic */ NotificationEntry $entry;
    public /* synthetic */ TrackedSmartspaceTarget $target;
    public /* synthetic */ SmartspaceDedupingCoordinator this$0;

    @Override // java.lang.Runnable
    public final void run() {
        TrackedSmartspaceTarget trackedSmartspaceTarget = this.$target;
        trackedSmartspaceTarget.cancelTimeoutRunnable = null;
        trackedSmartspaceTarget.shouldFilter = true;
        invalidateList("updateAlertException: " + NotificationUtils.logKey(this.$entry));
    }
}
