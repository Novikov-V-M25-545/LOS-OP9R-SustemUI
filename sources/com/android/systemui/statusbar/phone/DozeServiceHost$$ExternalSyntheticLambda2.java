package com.android.systemui.statusbar.phone;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DozeServiceHost$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ DozeServiceHost f$0;
    public /* synthetic */ NotificationEntry f$1;

    @Override // java.lang.Runnable
    public final void run() {
        DozeServiceHost dozeServiceHost = this.f$0;
        NotificationEntry notificationEntry = this.f$1;
        ((HeadsUpManagerImpl) dozeServiceHost.mHeadsUpManager).removeNotification$1(notificationEntry.key, "fireNotificationPulse", false);
    }
}
