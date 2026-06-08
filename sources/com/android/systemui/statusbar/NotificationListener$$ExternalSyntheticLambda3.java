package com.android.systemui.statusbar;

import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import com.android.systemui.statusbar.NotificationListener;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationListener$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ NotificationListener f$0;
    public /* synthetic */ StatusBarNotification f$1;
    public /* synthetic */ NotificationListenerService.RankingMap f$2;
    public /* synthetic */ int f$3;

    @Override // java.lang.Runnable
    public final void run() {
        NotificationListener notificationListener = this.f$0;
        StatusBarNotification statusBarNotification = this.f$1;
        NotificationListenerService.RankingMap rankingMap = this.f$2;
        int i = this.f$3;
        Iterator it = notificationListener.mNotificationHandlers.iterator();
        while (it.hasNext()) {
            ((NotificationListener.NotificationHandler) it.next()).onNotificationRemoved(statusBarNotification, rankingMap, i);
        }
    }
}
