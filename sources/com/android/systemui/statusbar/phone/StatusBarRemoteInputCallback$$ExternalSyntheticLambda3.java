package com.android.systemui.statusbar.phone;

import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StatusBarRemoteInputCallback$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ StatusBarRemoteInputCallback f$0;
    public /* synthetic */ NotificationStackScrollLayout f$1;
    public /* synthetic */ ExpandableNotificationRow f$2;

    @Override // java.lang.Runnable
    public final void run() {
        StatusBarRemoteInputCallback statusBarRemoteInputCallback = this.f$0;
        NotificationStackScrollLayout notificationStackScrollLayout = this.f$1;
        ExpandableNotificationRow expandableNotificationRow = this.f$2;
        StatusBarRemoteInputCallback$$ExternalSyntheticLambda4 statusBarRemoteInputCallback$$ExternalSyntheticLambda4 = new StatusBarRemoteInputCallback$$ExternalSyntheticLambda4();
        statusBarRemoteInputCallback$$ExternalSyntheticLambda4.f$0 = statusBarRemoteInputCallback;
        statusBarRemoteInputCallback$$ExternalSyntheticLambda4.f$1 = notificationStackScrollLayout;
        VarHandle.storeStoreFence();
        if (notificationStackScrollLayout.scrollTo(expandableNotificationRow)) {
            notificationStackScrollLayout.mFinishScrollingCallback = statusBarRemoteInputCallback$$ExternalSyntheticLambda4;
        } else {
            statusBarRemoteInputCallback$$ExternalSyntheticLambda4.run();
        }
    }
}
