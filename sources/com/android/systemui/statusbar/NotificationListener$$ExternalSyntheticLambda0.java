package com.android.systemui.statusbar;

import android.os.SystemClock;
import android.service.notification.NotificationListenerService;
import android.util.Log;
import com.android.systemui.statusbar.NotificationListener;
import com.android.systemui.util.time.impl.SystemClockImpl;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedDeque;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationListener$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ NotificationListener f$0;

    @Override // java.lang.Runnable
    public final void run() {
        NotificationListener notificationListener = this.f$0;
        NotificationListenerService.RankingMap rankingMap = (NotificationListenerService.RankingMap) ((ConcurrentLinkedDeque) notificationListener.mRankingMapQueue).pollFirst();
        if (rankingMap == null) {
            Log.wtf("NotificationListener", "mRankingMapQueue was empty!");
        }
        if (!notificationListener.mRankingMapQueue.isEmpty()) {
            ((SystemClockImpl) notificationListener.mSystemClock).getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (notificationListener.mSkippingRankingUpdatesSince == -1) {
                notificationListener.mSkippingRankingUpdatesSince = jElapsedRealtime;
            }
            if (jElapsedRealtime - notificationListener.mSkippingRankingUpdatesSince < 500) {
                return;
            }
        }
        notificationListener.mSkippingRankingUpdatesSince = -1L;
        Iterator it = notificationListener.mNotificationHandlers.iterator();
        while (it.hasNext()) {
            ((NotificationListener.NotificationHandler) it.next()).onNotificationRankingUpdate(rankingMap);
        }
    }
}
