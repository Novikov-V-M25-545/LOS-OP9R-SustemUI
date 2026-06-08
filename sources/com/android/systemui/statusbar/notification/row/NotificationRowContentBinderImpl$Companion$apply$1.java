package com.android.systemui.statusbar.notification.row;

import android.os.CancellationSignal;
import android.os.Trace;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationRowContentBinderImpl$Companion$apply$1 implements CancellationSignal.OnCancelListener {
    public /* synthetic */ NotificationEntry $entry;
    public /* synthetic */ NotificationRowContentBinderLogger $logger;
    public /* synthetic */ ExpandableNotificationRow $row;
    public /* synthetic */ NotificationRowContentBinderImpl.InflationTaskTracker $runningInflations;

    @Override // android.os.CancellationSignal.OnCancelListener
    public final void onCancel() {
        this.$logger.logAsyncTaskProgress(NotificationUtils.logKey(this.$entry), "apply cancelled");
        Trace.endAsyncSection("NotificationRowContentBinderImpl#apply", System.identityHashCode(this.$row));
        this.$runningInflations.cancelAll();
    }
}
